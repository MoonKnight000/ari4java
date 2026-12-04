package uz.murodjon.ari4kava.ami;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Minimal Asterisk Manager Interface client over a raw TCP socket. Each call opens a connection, logs in,
 * runs one action and logs off. Failures never throw: they are logged and reported as {@code false} / {@code null}.
 */
public final class AmiClient {

    private static final Logger log = LoggerFactory.getLogger(AmiClient.class);
    private static final int TIMEOUT_MS = 5000;

    private final String host;
    private final int port;
    private final String username;
    private final String password;

    public AmiClient(String host, int port, String username, String password) {
        this.host = host;
        this.port = port;
        this.username = username;
        this.password = password;
    }

    /** Reloads one module, e.g. {@code res_pjsip.so}. Returns true when Asterisk answered {@code Success}. */
    public boolean reload(String module) {
        if (hasLineBreak(module)) {
            log.warn("AMI reload refused — the module name contains a line break");
            return false;
        }
        Boolean ok = session("reload", (io) -> {
            io.send("Action: Reload\r\nModule: " + module + "\r\n\r\n");
            String response = io.readResponse();
            boolean success = response.contains("Response: Success");
            if (!success) {
                log.warn("AMI {}:{} — reload of {} failed: {}", host, port, module, response.replace('\n', ' '));
            }
            return success;
        });
        return Boolean.TRUE.equals(ok);
    }

    /**
     * Runs a CLI command ({@code Action: Command}) and returns its output lines, or null when the command
     * contains a line break (AMI actions are framed by CRLF, so one would append an action of the caller's
     * choosing) or the connection or login failed.
     */
    public String executeCommand(String command) {
        if (hasLineBreak(command)) {
            log.warn("AMI command refused — it contains a line break");
            return null;
        }
        return session("executeCommand", (io) -> {
            io.send("Action: Command\r\nCommand: " + command + "\r\n\r\n");
            return io.readCommandResponse();
        });
    }

    private <T> T session(String what, Function<Wire, T> action) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), TIMEOUT_MS);
            socket.setSoTimeout(TIMEOUT_MS);
            Wire wire = new Wire(
                    new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)),
                    socket.getOutputStream());

            String banner = wire.in.readLine();
            if (banner == null || !banner.startsWith("Asterisk Call Manager")) {
                log.warn("AMI {}:{} — unexpected banner '{}'", host, port, banner);
                return null;
            }
            wire.send("Action: Login\r\nUsername: " + username + "\r\nSecret: " + password + "\r\nEvents: off\r\n\r\n");
            if (!wire.readResponse().contains("Response: Success")) {
                log.warn("AMI {}:{} — login failed", host, port);
                return null;
            }
            T result = action.apply(wire);
            wire.send("Action: Logoff\r\n\r\n");
            return result;
        } catch (IOException | UncheckedIOException e) {
            log.warn("AMI {}:{} {} failed: {}", host, port, what, e.getMessage());
            return null;
        }
    }

    private static boolean hasLineBreak(String value) {
        return value.indexOf('\r') >= 0 || value.indexOf('\n') >= 0;
    }

    /** One open AMI connection: write an action, read its response block. */
    private static final class Wire {
        private final BufferedReader in;
        private final OutputStream out;

        private Wire(BufferedReader in, OutputStream out) {
            this.in = in;
            this.out = out;
        }

        private void send(String message) {
            try {
                out.write(message.getBytes(StandardCharsets.US_ASCII));
                out.flush();
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }

        /** One AMI response block ends at the first blank line. */
        private String readResponse() {
            try {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null && !line.isEmpty()) {
                    sb.append(line).append('\n');
                }
                return sb.toString();
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }

        private String readCommandResponse() {
            try {
                StringBuilder sb = new StringBuilder();
                String line;
                boolean inFollows = false;
                while ((line = in.readLine()) != null) {
                    if (line.startsWith("Response: Follows")) {
                        inFollows = true;
                        continue;
                    }
                    if (line.startsWith("Output:")) {
                        // Asterisk 20 answers "Response: Success" with one "Output: <line>" per CLI line (no "Follows" form).
                        sb.append(line.length() > 8 ? line.substring(8) : "").append('\n');
                        continue;
                    }
                    if (line.startsWith("--END COMMAND--")) {
                        break;
                    }
                    if (!inFollows && line.isEmpty()) {
                        break;
                    }
                    if (inFollows && !line.startsWith("Privilege: Command")) {
                        sb.append(line).append('\n');
                    }
                }
                return sb.toString();
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
    }
}
