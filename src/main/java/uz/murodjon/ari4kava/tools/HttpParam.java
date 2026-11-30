
package uz.murodjon.ari4kava.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author lenz
 */
public class HttpParam {
    private String name;
    private String value;

    public static HttpParam build(String n, String v) {
        HttpParam p = new HttpParam();
        p.setName(n);
        p.setValue(v);
        return p;
    }

    public static List<uz.murodjon.ari4kava.tools.HttpParam> build(String key, Map<String,String> variables) {
        ArrayList<uz.murodjon.ari4kava.tools.HttpParam> vars = new ArrayList<>();
        vars.add(build("key", key));
        if (variables != null) {
            for (Map.Entry<String, String> entry : variables.entrySet()) {
                vars.add(build(entry.getKey(), entry.getValue()));
            }
        }
        return vars;
    }

    public static HttpParam build(String n, Integer v) {
        if (null == v)
            return build(n, (String)null);
        return build(n, Integer.toString(v));
    }

    public static HttpParam build(String n, Long v) {
        if (null == v)
            return build(n, (String)null);
        return build(n, Long.toString(v));
    }

    public static HttpParam build(String n, Boolean v) {
        if (null == v)
            return build(n, (String)null);
        return build(n, Boolean.TRUE.equals(v) ? "true" : "false");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

// $Log$
//
