package uz.murodjon.ari4kava;

import uz.murodjon.ari4kava.tools.RestException;

/** Shared channel and bridge operations. Call routing stays with the caller. */
public final class CallControl {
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
}
