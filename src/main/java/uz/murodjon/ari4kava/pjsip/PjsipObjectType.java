package uz.murodjon.ari4kava.pjsip;

/**
 * PJSIP object types ARI can create, read and delete once their sorcery wizard is writable (astdb). Declaration
 * order is the order they must be created in; deleting goes the other way round.
 */
public enum PjsipObjectType {
    AUTH("auth"),
    AOR("aor"),
    ENDPOINT("endpoint"),
    IDENTIFY("identify"),
    REGISTRATION("registration");

    /** Every type above lives in the {@code res_pjsip} configuration class (verified on Asterisk 22). */
    static final String CONFIG_CLASS = "res_pjsip";

    private final String objectType;

    PjsipObjectType(String objectType) {
        this.objectType = objectType;
    }

    public String objectType() {
        return objectType;
    }
}
