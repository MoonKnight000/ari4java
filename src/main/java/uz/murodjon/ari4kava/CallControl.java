package uz.murodjon.ari4kava;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uz.murodjon.ari4kava.generated.models.Endpoint;
import uz.murodjon.ari4kava.tools.RestException;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Shared channel and bridge operations. Call routing stays with the caller. */
public final class CallControl {

    private static final Logger log = LoggerFactory.getLogger(CallControl.class);

    /** Tone length in ms. Carrier IVRs stop recognising anything much shorter than this. */
    private static final int DTMF_TONE_MS = 100;
    /** Silence between tones in ms — without a gap a repeated digit reads as one long press. */
    private static final int DTMF_GAP_MS = 100;
    /** The non-X headers Retell also passes on in custom_sip_headers. */
    private static final List<String> NAMED_SIP_HEADERS =
            List.of("User-to-User", "Diversion", "History-Info", "P-Asserted-Identity");

    private final ARI ari;

    public CallControl(ARI ari) {
        this.ari = ari;
    }

    public String createMixingBridge() throws RestException {
        return ari.bridges().create().setType("mixing").execute().getId();
    }

    public void addToBridge(String bridgeId, String channelId) throws RestException {
        ari.bridges().addChannel(bridgeId, channelId).execute();
    }

    public void removeFromBridge(String bridgeId, String channelId) throws RestException {
        ari.bridges().removeChannel(bridgeId, channelId).execute();
    }

    public void destroyBridge(String bridgeId) throws RestException {
        ari.bridges().destroy(bridgeId).execute();
    }

    /** Hangs the channel up with an ARI reason such as {@code busy} or {@code no_answer}. */
    public void hangupWithReason(String channelId, String reason) throws RestException {
        ari.channels().hangup(channelId).setReason(reason).execute();
    }

    /** Ringback to a channel that is waiting for someone to pick up. */
    public void ring(String channelId) throws RestException {
        ari.channels().ring(channelId).execute();
    }

    /**
     * Sends already-validated keypad tones ({@code 0-9}, {@code *}, {@code #}) at 100 ms per tone with
     * 100 ms of silence between, which is what carrier IVRs expect.
     */
    public void sendDtmf(String channelId, String digits) throws RestException {
        ari.channels().sendDTMF(channelId)
                .setDtmf(digits)
                .setDuration(DTMF_TONE_MS)
                .setBetween(DTMF_GAP_MS)
                .execute();
        log.info("[{}] sent DTMF '{}'", channelId, digits);
    }

    /**
     * Asks the far end of {@code channelId} to call {@code destination} itself ({@code res_pjsip_refer}).
     * A plain number goes to the host the channel came from; a {@code sip:} URI as it is.
     */
    public void referChannel(String channelId, String destination) throws RestException {
        String lower = destination.toLowerCase(Locale.ROOT);
        String uri = destination;
        if (!lower.startsWith("sip:") && !lower.startsWith("sips:")) {
            String remote = readChannelVar(channelId, "CHANNEL(pjsip,remote_addr)");
            String host = remote == null || remote.isBlank() ? null : remote.trim();
            uri = host == null ? destination : "sip:" + destination + "@" + host;
        }
        ari.channels().redirect(channelId, "PJSIP/" + uri).execute();
    }

    /**
     * The custom headers of an inbound channel's INVITE: every {@code X-*} header plus
     * {@code User-to-User}, {@code Diversion}, {@code History-Info} and {@code P-Asserted-Identity},
     * names in lower case. Empty when none could be read. One ARI request per header.
     */
    public Map<String, String> readSipHeaders(String channelId) {
        Map<String, String> headers = new LinkedHashMap<>();
        try {
            Set<String> names = new LinkedHashSet<>(NAMED_SIP_HEADERS);
            // PJSIP_HEADERS(prefix) lists the INVITE's header names that start with the prefix, comma separated.
            String custom = readChannelVar(channelId, "PJSIP_HEADERS(X-)");
            if (custom != null) {
                for (String name : custom.split(",")) {
                    if (!name.isBlank()) {
                        names.add(name.trim());
                    }
                }
            }
            for (String name : names) {
                String value = readChannelVar(channelId, "PJSIP_HEADER(read," + name + ")");
                if (value != null && !value.isEmpty()) {
                    headers.putIfAbsent(name.toLowerCase(Locale.ROOT), value);
                }
            }
        } catch (Exception e) {
            log.debug("SIP headers of {} could not be read: {}", channelId, e.getMessage());
        }
        return headers;
    }

    /** A channel variable or dialplan function; null when the channel has none (ARI answers 404). */
    private String readChannelVar(String channelId, String variable) {
        try {
            return ari.channels().getChannelVar(channelId, variable).execute().getValue();
        } catch (Exception e) {
            return null;
        }
    }

    /** Whether a PJSIP endpoint has a registered, reachable contact. */
    public boolean isEndpointOnline(String endpointName) throws RestException {
        Endpoint endpoint = ari.endpoints().get().setTech("PJSIP").setResource(endpointName).execute();
        return endpoint != null && "online".equalsIgnoreCase(endpoint.getState());
    }

    /** Every PJSIP endpoint with a registered, reachable contact — one request. */
    public List<String> findOnlineEndpointNames() throws RestException {
        List<Endpoint> endpoints = ari.endpoints().listByTech().setTech("PJSIP").execute();
        return endpoints.stream()
                .filter(endpoint -> "online".equalsIgnoreCase(endpoint.getState()))
                .map(Endpoint::getResource)
                .toList();
    }

    /** A snoop on {@code channelId} into Stasis app {@code appName}; returns the snoop channel id. */
    public String snoop(String channelId, String appName, String spy, String whisper) throws RestException {
        return ari.channels().snoopChannel(channelId, appName)
                .setSpy(spy).setWhisper(whisper).setAppArgs("snoop").execute().getId();
    }

    /** Originates {@code dial} into Stasis app {@code appName} with {@code appArgs}; returns the new channel id. */
    public String originateToStasis(String dial, String appName, String appArgs, int timeoutSec, String callerId)
            throws RestException {
        var request = ari.channels()
                .originate(dial)
                .setApp(appName)
                .setAppArgs(appArgs)
                .setTimeout(timeoutSec);
        if (callerId != null && !callerId.isBlank()) {
            request.setCallerId(callerId);
        }
        return request.execute().getId();
    }

    /** Puts Asterisk's jitter buffer of the given kind on the channel. */
    public void enableJitterBuffer(String channelId, String kind) throws RestException {
        ari.channels().setChannelVar(channelId, "JITTERBUFFER(" + kind.trim() + ")")
                .setValue("default")
                .execute();
    }
}
