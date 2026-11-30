package uz.murodjon.ari4kava;

import java.util.List;
import java.util.Map;
import uz.murodjon.ari4kava.generated.models.ConfigTuple;
import uz.murodjon.ari4kava.tools.RestException;

/** ARI operations for PJSIP objects backed by writable Sorcery storage. */
public final class PjsipConfigClient {
    private final ARI ari;

    public PjsipConfigClient(ARI ari) {
        this.ari = ari;
    }

    public enum ObjectType {
        ENDPOINT("res_pjsip", "endpoint"),
        AUTH("res_pjsip", "auth"),
        AOR("res_pjsip", "aor"),
        IDENTIFY("res_pjsip_endpoint_identifier_ip", "identify");

        private final String module;
        private final String type;

        ObjectType(String module, String type) {
            this.module = module;
            this.type = type;
        }
    }

    public List<ConfigTuple> read(ObjectType type, String id) throws RestException {
        return ari.asterisk().getObject(type.module, type.type, id).execute();
    }

    public List<ConfigTuple> save(ObjectType type, String id, Map<String, String> fields) throws RestException {
        ari.asterisk().updateObject(type.module, type.type, id).setFields(fields).execute();
        return read(type, id);
    }

    public void delete(ObjectType type, String id) throws RestException {
        ari.asterisk().deleteObject(type.module, type.type, id).execute();
    }
}
