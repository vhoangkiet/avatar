package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class fp {
    private static String[][] p;
    static {
        String[][] stringArrayArray = new String[9][];
        String[] stringArray = new String[3];
        stringArray[0] = "hontoi + sl";
        stringArray[1] = "Bot h\u00f4n m\u00ecnh s\u1ed1 l\u1ea7n";
        stringArray[2] = "hontoi5";
        stringArrayArray[0] = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "ah + sl";
        stringArray2[1] = "H\u00f4n ng\u01b0\u1eddi \u0111ang ch\u1ecdn s\u1ed1 l\u1ea7n";
        stringArray2[2] = "ah10";
        stringArrayArray[1] = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[0] = "ad + sl";
        stringArray3[1] = "\u0110\u00e1nh ng\u01b0\u1eddi \u0111ang ch\u1ecdn s\u1ed1 l\u1ea7n";
        stringArray3[2] = "ad10";
        stringArrayArray[2] = stringArray3;
        String[] stringArray4 = new String[3];
        stringArray4[0] = "k + khu";
        stringArray4[1] = "Chuy\u1ec3n khu trong map \u0111ang \u0111\u1ee9ng";
        stringArray4[2] = "k5";
        stringArrayArray[3] = stringArray4;
        String[] stringArray5 = new String[3];
        stringArray5[0] = "m + id map";
        stringArray5[1] = "Chuy\u1ec3n map (id xem \u1edf Chuy\u1ec3n map)";
        stringArray5[2] = "m21";
        stringArrayArray[4] = stringArray5;
        String[] stringArray6 = new String[3];
        stringArray6[0] = "sp + s\u1ed1";
        stringArray6[1] = "T\u1ed1c \u0111\u1ed9 game, s\u1ed1 nh\u1ecf l\u00e0 nhanh";
        stringArray6[2] = "sp30";
        stringArrayArray[5] = stringArray6;
        String[] stringArray7 = new String[3];
        stringArray7[0] = "s";
        stringArray7[1] = "Tr\u1ea3 t\u1ed1c \u0111\u1ed9 game v\u1ec1 m\u1eb7c \u0111\u1ecbnh";
        stringArray7[2] = "s";
        stringArrayArray[6] = stringArray7;
        String[] stringArray8 = new String[3];
        stringArray8[0] = "id";
        stringArray8[1] = "Xem ID v\u00e0 t\u1ecda \u0111\u1ed9 \u0111ang \u0111\u1ee9ng";
        stringArray8[2] = "id";
        stringArrayArray[7] = stringArray8;
        String[] stringArray9 = new String[3];
        stringArray9[0] = "bot";
        stringArray9[1] = "B\u1eadt/t\u1eaft treo bot h\u1ed7 tr\u1ee3 nhi\u1ec7m v\u1ee5 \u1edf Khu ngo\u1ea1i \u00f4";
        stringArray9[2] = "bot";
        stringArrayArray[8] = stringArray9;
        p = stringArrayArray;
    }

    static int a(String string, String string2, int n2) {
        if (string.length() > n2 || string.length() <= string2.length() || !string.startsWith(string2)) {
            return -1;
        }
        for (int i2 = string2.length(); i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 >= 48 && c2 <= 57) continue;
            return -1;
        }
        return Integer.parseInt(string.substring(string2.length()));
    }

    static boolean n(int n2, int n3) {
        hF.av(n2, n3);
        return true;
    }

    public static void eY() {
        Vector<G> vector = new Vector<G>();
        be be2 = new be(){
            @Override
            public void aT() {
            }
        };
        for (int i2 = 0; i2 < p.length; ++i2) {
            vector.addElement(new G(p[i2][0] + " - " + p[i2][1] + " (VD: " + p[i2][2] + ")", be2));
        }
        dr.a().a(vector, 2);
    }

    static boolean m(int n2, int n3) {
        fi.eL();
        fi.void_a(new hS.b(n2, n3));
        fL.J("\u0110ang t\u00ecm bot: " + n3 + " l\u1ea7n");
        return true;
    }

    public static boolean c(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.trim().toLowerCase();
        if (hS.d(string2)) {
            return true;
        }
        if (string2.equals("id")) {
            fv fv2 = fv.a;
            fL.K("ID c\u1ee7a b\u1ea1n l\u00e0: " + hO.a.y() + " - map " + fv2.w() + ", x=" + fv2.z() + ", y=" + fv2.A());
            return true;
        }
        int n2 = fp.a(string2, "hontoi", 10);
        if (n2 > 0) {
            return fp.m(2, n2);
        }
        n2 = fp.a(string2, "ah", 5);
        if (n2 > 0) {
            return fp.n(101, n2);
        }
        n2 = fp.a(string2, "ad", 5);
        if (n2 > 0) {
            return fp.n(100, n2);
        }
        n2 = fp.a(string2, "k", 3);
        if (n2 >= 0) {
            fv fv3 = fv.a;
            fv3.V(fv3.z(), fv3.A());
            fv fv4 = fv3;
            fv4.W(fv4.w(), n2);
            return true;
        }
        n2 = fp.a(string2, "m", 3);
        if (n2 >= 0) {
            new fE(n2).aT();
            return true;
        }
        return false;
    }

}

