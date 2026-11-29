package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fT {
    private static final String[] T;
    private static int hr;
    private static final String[] S;
    private static boolean bS;
    private static int iY;
    static {
        String[] stringArray = new String[2];
        stringArray[0] = "sfrxj";
        stringArray[1] = "12345";
        S = stringArray;
        String[] stringArray2 = new String[2];
        stringArray2[0] = "waeowwdWAEOWWD";
        stringArray2[1] = "86667798666779";
        T = stringArray2;
        hr = -1;
    }

    public static void bk(int n2) {
        bS = true;
        hr = n2;
        byte[] byArray = new byte[1];
        byArray[0] = (byte)n2;
        fK.b("Unicode", byArray);
    }

    private static int a(char c2) {
        return "aeoiyu\u0103\u00e2\u00ea\u00f4\u01a1\u01b0AEOIYU\u0102\u00c2\u00ca\u00d4\u01a0\u01af".indexOf(c2);
    }

    public static void b(eu eu2) {
        String string;
        String string2;
        int n2;
        if (!((n2 = fT.G()) != 1 && n2 != 2 || (string2 = fT.b(string = eu2.g(), n2)).equals(string))) {
            eu2.t(string2);
        }
    }

    public static int G() {
        if (!bS) {
            bS = true;
            byte[] byArray = fK.c("Unicode");
            hr = byArray != null && byArray.length > 0 ? byArray[0] : -1;
        }
        return hr;
    }

    public static String c(String string, int n2) {
        int n3;
        if ((n3 = string.length()) < 2) {
            return string;
        }
        int n4 = string.lastIndexOf(32);
        int n5 = n4 >= 0 ? n4 + 1 : 0;
        if (n5 >= n3) {
            return string;
        }
        String string2 = string.substring(n5, n3);
        int n6 = string2.length();
        if (n6 < 2) {
            return string;
        }
        int n7 = n6 - 1;
        int n8 = S[n2].indexOf(string2.charAt(n7));
        if (n8 >= 0) {
            int n9 = fT.a(string2, n7);
            if (n9 < 0) {
                return string;
            }
            char c2 = string2.charAt(n9);
            char c3 = "\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00ed\u00ec\u1ec9\u0129\u1ecb\u00fd\u1ef3\u1ef7\u1ef9\u1ef5\u00fa\u00f9\u1ee7\u0169\u1ee5\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u1edb\u1edd\u1edf\u1ee1\u1ee3\u1ee9\u1eeb\u1eed\u1eef\u1ef1\u00c1\u00c0\u1ea2\u00c3\u1ea0\u00c9\u00c8\u1eba\u1ebc\u1eb8\u00d3\u00d2\u1ece\u00d5\u1ecc\u00cd\u00cc\u1ec8\u0128\u1eca\u00dd\u1ef2\u1ef6\u1ef8\u1ef4\u00da\u00d9\u1ee6\u0168\u1ee4\u1eae\u1eb0\u1eb2\u1eb4\u1eb6\u1ea4\u1ea6\u1ea8\u1eaa\u1eac\u1ebe\u1ec0\u1ec2\u1ec4\u1ec6\u1ed0\u1ed2\u1ed4\u1ed6\u1ed8\u1eda\u1edc\u1ede\u1ee0\u1ee2\u1ee8\u1eea\u1eec\u1eee\u1ef0".charAt(fT.a(c2) * 5 + n8);
            return string.substring(0, n5) + string2.substring(0, n7).replace(c2, c3);
        }
        String string3 = string2.substring(n6 - 2, n6);
        for (int i2 = 0; i2 < 14; ++i2) {
            if (!string3.equals("" + "aaeooudAAEOOUD".charAt(i2) + T[n2].charAt(i2))) continue;
            String string4 = String.valueOf("\u0103\u00e2\u00ea\u00f4\u01a1\u01b0\u0111\u0102\u00c2\u00ca\u00d4\u01a0\u01af\u0110".charAt(i2));
            if (n3 == 2) {
                return string4;
            }
            return string.substring(0, n3 - 2) + string4;
        }
        return string;
    }

    private static int a(String string, int n2) {
        if (n2 < 2) {
            if (fT.a(string.charAt(0)) >= 0) {
                return 0;
            }
            return -1;
        }
        if (fT.a(string.charAt(n2 - 1)) >= 0 && n2 <= 2) {
            for (int i2 = 0; i2 < n2; ++i2) {
                if (fT.a(string.charAt(i2)) < 0) continue;
                return i2;
            }
            return -1;
        }
        for (int i3 = n2 - 2; i3 >= 0; --i3) {
            if (fT.a(string.charAt(i3)) < 0) continue;
            return i3;
        }
        return -1;
    }

    public static String b(String string, int n2) {
        if (n2 != 1 && n2 != 2) {
            return string;
        }
        int n3 = string.length();
        if (iY == n3) {
            return string;
        }
        iY = n3;
        return fT.c(string, n2 - 1);
    }
}

