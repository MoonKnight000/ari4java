package uz.murodjon.ari4kava.pjsip;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import uz.murodjon.ari4kava.ARI;
import uz.murodjon.ari4kava.generated.models.ConfigTuple;
import uz.murodjon.ari4kava.tools.RestException;

/**
 * Creates, reads and deletes PJSIP objects over ARI's dynamic configuration API. Needs a writable sorcery wizard
 * (astdb) behind each type; without one Asterisk answers 403. Changes apply at once, no module reload.
 */
public final class PjsipDynamicConfig {

    private static final int NOT_FOUND = 404;

    private final ARI ari;

    public PjsipDynamicConfig(ARI ari) {
        this.ari = ari;
    }

    /** Creates the object, or replaces it when its id already exists. */
    public void put(PjsipObject object) throws RestException {
        ari.asterisk()
                .updateObject(PjsipObjectType.CONFIG_CLASS, object.type().objectType(), object.id())
                .setFields(object.fields())
                .execute();
    }

    /** Puts every object in dependency order: auth, aor, endpoint, identify, registration. */
    public void putAll(Collection<PjsipObject> objects) throws RestException {
        for (PjsipObject object : sorted(objects, false)) {
            put(object);
        }
    }

    /** Deletes the object; an object that is already gone is not an error. */
    public void delete(PjsipObjectType type, String id) throws RestException {
        try {
            ari.asterisk().deleteObject(PjsipObjectType.CONFIG_CLASS, type.objectType(), id).execute();
        } catch (RestException e) {
            if (e.getCode() != NOT_FOUND) {
                throw e;
            }
        }
    }

    /** Deletes in reverse dependency order: registration, identify, endpoint, aor, auth. */
    public void deleteAll(Collection<PjsipObject> objects) throws RestException {
        for (PjsipObject object : sorted(objects, true)) {
            delete(object.type(), object.id());
        }
    }

    /** The object's current fields, or empty when it does not exist. */
    public Optional<Map<String, String>> find(PjsipObjectType type, String id) throws RestException {
        try {
            List<ConfigTuple> tuples = ari.asterisk()
                    .getObject(PjsipObjectType.CONFIG_CLASS, type.objectType(), id)
                    .execute();
            Map<String, String> fields = new TreeMap<>();
            for (ConfigTuple tuple : tuples) {
                fields.put(tuple.getAttribute(), tuple.getValue());
            }
            return Optional.of(fields);
        } catch (RestException e) {
            if (e.getCode() == NOT_FOUND) {
                return Optional.empty();
            }
            throw e;
        }
    }

    private static List<PjsipObject> sorted(Collection<PjsipObject> objects, boolean reverse) {
        List<PjsipObject> ordered = new ArrayList<>(objects);
        Comparator<PjsipObject> byType = Comparator.comparing(object -> object.type().ordinal());
        ordered.sort(reverse ? byType.reversed() : byType);
        return ordered;
    }
}
