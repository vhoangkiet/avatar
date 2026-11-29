package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

public final class fL {
    static {
    }

    public static String j(String string) {
        if (string != null && string.toLowerCase().indexOf("v\u00e0o trang \u0111\u0103ng k") != -1) {
            return "\u0110\u00e2y l\u00e0 b\u1ea3n g\u1ed1c, \u0111\u0103ng k\u00fd nick so\u1ea1n: go reg t\u00e0ikho\u1ea3n m\u1eadtkh\u1ea9u g\u1eedi 6020";
        }
        return string;
    }

    public static void J(String string) {
        fL.j(300, string);
    }

    public static void j(int n2, String string) {
        i i2;
        if ((i2 = GameMidlet.l) != null) {
            i2.var_D_a = null;
            i2.a(n2, string, (byte)1);
        }
    }

    public static void K(String string) {
        if (fd.var_dD_a != null) {
            fd.var_dD_a.b(string, new G(et.aA, -1), null);
        }
    }
}

