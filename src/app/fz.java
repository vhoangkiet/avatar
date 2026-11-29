package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class fz {
    public static boolean cc;
    static {
    }

    public static void a(Graphics graphics, String string, int n2) {
        fd.var_fc_b.a(graphics, string, 4, n2, 0);
    }

    public static String a(String string, String[][][] stringArray, String[][][] stringArray2) {
        int n2;
        String string2;
        int n3;
        if ((n3 = (string2 = string == null ? "" : string).indexOf("://")) >= 0) {
            string2 = string2.substring(n3 + 3);
        }
        if ((n2 = string2.indexOf(58)) >= 0) {
            string2 = string2.substring(0, n2);
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            for (int i3 = 0; i3 < stringArray[i2].length; ++i3) {
                for (int i4 = 0; i4 < stringArray[i2][i3].length; ++i4) {
                    if (!string2.equals(stringArray[i2][i3][i4]) || i4 + 1 >= stringArray2[i2][i3].length) continue;
                    return fz.g(stringArray2[i2][i3][i4 + 1]);
                }
            }
        }
        return "";
    }

    public static String a(int n2, int n3, int n4) {
        return "TK: " + fd.a(n2) + "xu" + (n3 > 0 ? " - " + fd.a(n3) + "L" : "") + (n4 > 0 ? " - " + fd.a(n4) + "LK" : "");
    }

    public static String f(int n2) {
        if (n2 > 0) {
            return fd.a(n2);
        }
        if (n2 < 0) {
            return "-" + fd.a(Math.abs(n2));
        }
        return "0";
    }

    public static String g(String string) {
        if (string == null) {
            return "";
        }
        if (string.indexOf("Dieu Ky") >= 0) {
            return "Di\u1ec7u K\u1ef3";
        }
        if (string.indexOf("Hoan My") >= 0) {
            return "Ho\u00e0n M\u1ef9";
        }
        if (string.startsWith("Thanh Pho ")) {
            return string.substring(10);
        }
        return string;
    }

    public static void paint(Graphics graphics) {
        try {
            fz.O(graphics);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    static String l() {
        try {
            return fz.a(en.Z, GameMidlet.var_java_lang_String_arr_arr_arr_b, GameMidlet.var_java_lang_String_arr_arr_arr_a);
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    private static void O(Graphics graphics) {
        Object object;
        fd.N(graphics);
        boolean bl2 = fd.var_dF_e instanceof ax;
        int n2 = fP.a(graphics, bl2, cc);
        int n3 = bl2 ? 15 : Math.max(35, n2 + 4);
        fh fh2 = fi.b();
        if (fh2 != null && !bl2 && (object = fh2.toString()) != null && ((String)object).length() > 0) {
            int n4 = Math.max(15, n2 + 1);
            (fd.ia % 20 < 15 ? fd.var_fc_b : fd.var_fc_a).a(graphics, "( " + (String)object + " )", fd.var_int_C / 2, n4, 2);
            n3 = Math.max(n3, n4 + g.k + 4);
        }
        if (!cc) {
            object = GameMidlet.l;
            String string = fz.l();
            fz.a(graphics, "ID: " + ((n)object).var_java_lang_String_a + (string.length() > 0 ? " - ".concat(String.valueOf(string)) : ""), n3);
            fz.a(graphics, fz.a(((i)object).var_int_arr_b[0], ((i)object).var_int_arr_b[2], ((i)object).K), n3 += 14);
            if (fS.iP > 0) {
                fz.a(graphics, "Ng\u00e0y h\u1ebft h\u1ea1n: " + fS.fr, n3 += 14);
            }
            if (fS.iQ > 0) {
                fz.a(graphics, "Xu c\u1ea7n up: " + fd.a(fS.iQ), n3 += 14);
            }
            fz.a(graphics, "Xu up \u0111\u01b0\u1ee3c: " + fz.f(fS.iR), n3 += 14);
            if (((i)object).var_short_s != -1 && gr.cK) {
                fz.a(graphics, "Tim thu \u0111\u01b0\u1ee3c: " + (fS.iV > 0 ? fd.a(fS.iV) : "0"), n3 += 14);
            }
            n3 += 20;
            n3 = hN.b(graphics, n3);
            n3 = gA.int_a(graphics, n3);
            n3 = fV.int_a(graphics, n3);
            if (fh2 != null) {
                if (!(fh2 instanceof gd)) {
                    n3 = gd.int_a(graphics, n3);
                }
                fh2.void_a(graphics, n3);
            }
        }
    }
}

