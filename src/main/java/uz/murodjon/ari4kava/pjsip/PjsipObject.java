package uz.murodjon.ari4kava.pjsip;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * One PJSIP object as ARI takes it: a type, an id and its fields. Fields are the {@code pjsip.conf} option names
 * and values; the {@code type} option is implied by {@link #type()} and must not be among them.
 *
 * <p>Field order is kept: Asterisk applies the fields in the order they are sent, and some options depend on
 * it ({@code disallow = all} must come before {@code allow}). Equality ignores the order.
 */
public record PjsipObject(PjsipObjectType type, String id, Map<String, String> fields) {

    public PjsipObject {
        if (type == null || id == null || id.isBlank()) {
            throw new IllegalArgumentException("a PJSIP object needs a type and an id");
        }
        fields = Collections.unmodifiableMap(new LinkedHashMap<>(fields));
    }

    /** Leaves the field values out: an auth object carries a password. */
    @Override
    public String toString() {
        return "PjsipObject[" + type + " " + id + ", fields=" + fields.keySet() + "]";
    }
}
