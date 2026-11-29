package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

public class gf {
    public static gf a;
    static {
        a = new gf();
    }

    public int x(int n2) {
        d d2;
        if ((d2 = aG.d_a(n2)) == null) {
            return -1;
        }
        return d2.h;
    }

    public int O() {
        return aJ.ay;
    }

    public String q() {
        if (GameMidlet.l == null || GameMidlet.l.var_java_lang_String_a == null) {
            return "";
        }
        return GameMidlet.l.var_java_lang_String_a;
    }

    public int w(int n2) {
        if (n2 >= 0 && aG.var_ez_arr_a != null) {
            ez ez2 = aG.ez_a(n2);
            if (ez2 == null) {
                return -1;
            }
            return ez2.aW;
        }
        return -1;
    }

    public int P() {
        return aJ.az;
    }

    public int o(String string) {
        if (string != null && aG.var_ez_arr_a != null) {
            String string2 = gn.o(string);
            if (string2.length() == 0) {
                return -1;
            }
            for (int i2 = 0; i2 < aG.var_ez_arr_a.length; ++i2) {
                ez ez2 = aG.var_ez_arr_a[i2];
                if (ez2 == null || !gn.o(ez2.var_java_lang_String_a).equals(string2) && !gn.o(ez2.fh).equals(string2)) continue;
                return ez2.V;
            }
            return -1;
        }
        return -1;
    }
}

