package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hX {
    private static final a[] a;
    private static final String[] ay;
    private static final int[] aw;
    private static final String[] ax;
    private static int[] at;
    private static final int[] au;
    private static final String[] az;
    private static final int[] av;
    static {
        int[] nArray = new int[11];
        nArray[0] = 50;
        nArray[1] = 51;
        nArray[2] = 52;
        nArray[3] = 53;
        nArray[4] = 54;
        nArray[5] = 55;
        nArray[6] = 56;
        nArray[7] = 58;
        nArray[8] = 59;
        nArray[9] = 60;
        nArray[10] = 61;
        at = nArray;
        String[] stringArray = new String[11];
        stringArray[0] = "tr\u1ee9ng g\u00e0";
        stringArray[1] = "s\u1eefa b\u00f2";
        stringArray[2] = null;
        stringArray[3] = null;
        stringArray[4] = null;
        stringArray[5] = "l\u00f4ng c\u1eebu";
        stringArray[6] = "tr\u1ee9ng v\u1ecbt";
        stringArray[7] = null;
        stringArray[8] = null;
        stringArray[9] = "s\u1eefa d\u00ea";
        stringArray[10] = null;
        ax = stringArray;
        int[] nArray2 = new int[5];
        nArray2[0] = 50;
        nArray2[1] = 51;
        nArray2[2] = 55;
        nArray2[3] = 56;
        nArray2[4] = 60;
        au = nArray2;
        int[] nArray3 = new int[5];
        nArray3[0] = 20;
        nArray3[1] = 7;
        nArray3[2] = 7;
        nArray3[3] = 20;
        nArray3[4] = 10;
        av = nArray3;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "b\u1ecbch ph\u00e2n b\u00f3n trung c\u1ea5p";
        stringArray2[1] = "b\u1ecbch ph\u00e2n b\u00f3n si\u00eau c\u1ea5p";
        stringArray2[2] = "vi\u00ean thu\u1ed1c b\u1ed5";
        ay = stringArray2;
        a[] aArray = new a[27];
        aArray[0] = new a("Thu ho\u1ea1ch", 0, true);
        aArray[1] = new a("Tr\u1ea3 l\u1eddi c\u00f4 gi\u00e1o ti\u1ebfng anh", 6, true);
        aArray[2] = new a("Tr\u1ea3 l\u1eddi c\u00f4 gi\u00e1o ti\u1ebfng vi\u1ec7t", 8, false);
        aArray[3] = new a("C\u00e2u con c\u00e1", 2, true);
        aArray[4] = new a("Gi\u00fap \u0111\u1ee1 n\u00f4ng tr\u1ea1i b\u1ea1n b\u00e8", 9, true);
        aArray[5] = new a("Mua t\u1edd v\u00e9 s\u1ed1", 4, true);
        aArray[6] = new a("H\u00f4n ng\u01b0\u1eddi", 12, true);
        aArray[7] = new a("C\u00e2u c\u00e1", 2, false);
        aArray[8] = new a("Quay s\u1ed1", 3, false);
        aArray[9] = new a("Mua v\u1eadt ph\u1ea9m", 4, false);
        aArray[10] = new a("Cho ti\u1ec1n \u0103n xin", 5, true);
        aArray[11] = new a("Cho \u0103n xin", 5, false);
        aArray[12] = new a("Tr\u1ea3 l\u1eddi Ti\u1ebfng Anh", 6, false);
        aArray[13] = new a("Tr\u1ea3 l\u1eddi Ti\u1ebfng Vi\u1ec7t", 8, false);
        aArray[14] = new a("Gi\u00fap b\u1ea1n b\u00e8", 9, false);
        aArray[15] = new a("Di\u1ec7t s\u00e2u c\u1ecf", 11, false);
        aArray[16] = new a("\u0110\u01b0\u1ee3c ng\u01b0\u1eddi kh\u00e1c h\u00f4n", 15, true);
        aArray[17] = new a("H\u00f4n ng\u01b0\u1eddi kh\u00e1c", 12, false);
        aArray[18] = new a("\u0110\u00e1nh ng\u01b0\u1eddi kh\u00e1c", 14, false);
        aArray[19] = new a("\u0110\u00e1nh ng\u01b0\u1eddi", 14, true);
        aArray[20] = new a("K\u1ebft b\u1ea1n", 17, false);
        aArray[21] = new a("K\u1ebft th\u00eam ng\u01b0\u1eddi b\u1ea1n", 17, true);
        aArray[22] = new a("T\u1eb7ng qu\u00e0", 24, false);
        aArray[23] = new a("X\u1ebfp kim c\u01b0\u01a1ng", 21, false);
        aArray[24] = new a("Tr\u1ed3ng c\u00e2y", 18, false);
        aArray[25] = new a("B\u00e1n n\u00f4ng s\u1ea3n", 19, false);
        aArray[26] = new a("N\u1ea5u \u0103n", 25, false);
        a = aArray;
        for (int i2 = 1; i2 < a.length; ++i2) {
            a a2 = a[i2];
            int i3;
            for (i3 = i2 - 1; i3 >= 0 && hX.a[i3].gA.length() < a2.gA.length(); --i3) {
                hX.a[i3 + 1] = a[i3];
            }
            hX.a[i3 + 1] = a2;
        }
        int[] nArray4 = new int[10];
        nArray4[0] = 50;
        nArray4[1] = 51;
        nArray4[2] = 52;
        nArray4[3] = 54;
        nArray4[4] = 55;
        nArray4[5] = 56;
        nArray4[6] = 58;
        nArray4[7] = 59;
        nArray4[8] = 60;
        nArray4[9] = 61;
        aw = nArray4;
        String[] stringArray3 = new String[10];
        stringArray3[0] = "g\u00e0";
        stringArray3[1] = "b\u00f2";
        stringArray3[2] = "heo";
        stringArray3[3] = "c\u00e1";
        stringArray3[4] = "c\u1eebu";
        stringArray3[5] = "v\u1ecbt";
        stringArray3[6] = "tr\u00e2u";
        stringArray3[7] = "r\u00f9a";
        stringArray3[8] = "d\u00ea";
        stringArray3[9] = "th\u1ecf";
        az = stringArray3;
    }

    public static int F(String string) {
        String string2 = hX.x(string);
        for (int i2 = 0; i2 < at.length; ++i2) {
            if (ax[i2] == null || !string2.equals(hX.x(ax[i2]))) continue;
            return at[i2];
        }
        return -1;
    }

    public static int G(String string) {
        String string2;
        if ((string2 = hX.x(string)).startsWith("con ")) {
            string2 = string2.substring(4).trim();
        }
        for (int i2 = 0; i2 < aw.length; ++i2) {
            if (!string2.equals(hX.x(az[i2]))) continue;
            return aw[i2];
        }
        return -1;
    }

    public static boolean h(String string, String string2) {
        if (hX.x(string).indexOf(hX.x(string2)) >= 0) {
            return true;
        }
        return false;
    }

    public static int am(int n2) {
        for (int i2 = 0; i2 < au.length; ++i2) {
            if (au[i2] != n2) continue;
            return av[i2];
        }
        return 0;
    }

    public static String y(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.trim();
        if (hX.h(string2, "Hoa Tullip")) {
            return "Hoa Tulip";
        }
        if (hX.h(string2, "H\u01b0\u1edbng d\u01b0\u01a1ng") && !hX.h(string2, "Hoa h\u01b0\u1edbng d\u01b0\u01a1ng")) {
            return "Hoa h\u01b0\u1edbng d\u01b0\u01a1ng";
        }
        return string2;
    }

    public static int B(String string) {
        int n2;
        String string2;
        if ((string2 = hX.x(string)).length() == 0) {
            return -1;
        }
        for (n2 = 0; n2 < a.length; ++n2) {
            if (string2.indexOf(hX.a[n2].gA) < 0) continue;
            return hX.a[n2].nE;
        }
        n2 = hX.E(string2);
        if (n2 >= 0) {
            return n2;
        }
        int n3 = hX.C(string2);
        if (n3 >= 0) {
            return n3;
        }
        return hX.D(string2);
    }

    public static String z(String string) {
        String string2;
        if (hX.x(string2 = hX.y(string)).startsWith("cay ")) {
            string2 = string2.substring(4).trim();
        }
        return string2;
    }

    public static int ak(int n2) {
        switch (n2) {
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return -1;
            }
            case 5: {
                return 4;
            }
            case 6: 
            case 7: {
                return 5;
            }
            case 8: {
                return 6;
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 17: 
            case 24: {
                return 7;
            }
            case 16: {
                return -1;
            }
        }
        if (n2 >= 0 && n2 < 27) {
            return 0;
        }
        return -1;
    }

    static int E(String string) {
        if (!string.startsWith("diet ")) {
            return -1;
        }
        String string2 = " " + string + " ";
        if (string2.indexOf(" sau ") >= 0) {
            return 11;
        }
        if (string2.indexOf(" co ") >= 0) {
            return 10;
        }
        return -1;
    }

    static int D(String string) {
        String string2;
        if ((string2 = " " + string + " ").indexOf(" nguoi ") < 0) {
            return -1;
        }
        if (string.startsWith("duoc ") && string2.indexOf(" hon ") >= 0) {
            return 15;
        }
        if (string.startsWith("hon ")) {
            return 12;
        }
        if (string.startsWith("danh ")) {
            return 14;
        }
        if (string.startsWith("ket ") && string2.indexOf(" ban ") >= 0) {
            return 17;
        }
        return -1;
    }

    public static int al(int n2) {
        switch (n2) {
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            case 6: 
            case 7: 
            case 8: {
                return 5;
            }
            case 9: {
                return 7;
            }
            case 10: {
                return 8;
            }
            case 11: {
                return 9;
            }
            case 12: 
            case 13: {
                return 10;
            }
            case 14: {
                return 11;
            }
            case 15: {
                return 12;
            }
            case 17: {
                return 13;
            }
            case 19: {
                return 14;
            }
            case 24: {
                return 15;
            }
        }
        return -1;
    }

    static int C(String string) {
        String string2 = " " + string + " ";
        if (string.startsWith("cau ") && (string2.indexOf(" ca ") >= 0 || string2.indexOf(" cua ") >= 0)) {
            return 2;
        }
        if (string.startsWith("tra loi ") && (string2.indexOf(" co giao ") >= 0 || string2.indexOf(" cau hoi ") >= 0 || string2.indexOf(" cau ") >= 0)) {
            if (string2.indexOf(" tieng viet ") >= 0) {
                return 8;
            }
            return 6;
        }
        return -1;
    }

    public static boolean A(String string) {
        String string2 = hX.x(string);
        for (int i2 = 0; i2 < ay.length; ++i2) {
            if (!string2.equals(hX.x(ay[i2]))) continue;
            return true;
        }
        return false;
    }

    public static String x(String string) {
        if (string == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = Character.toLowerCase(string.charAt(i2));
            if (c2 != 32 && c2 != 9 && c2 != 10 && c2 != 13) {
                if (n2 != 0 && stringBuffer.length() > 0) {
                    stringBuffer.append(32);
                }
                n2 = 0;
                int n3 = "\u00e0\u00e1\u1ea1\u1ea3\u00e3\u00e2\u1ea7\u1ea5\u1ead\u1ea9\u1eab\u0103\u1eb1\u1eaf\u1eb7\u1eb3\u1eb5\u00e8\u00e9\u1eb9\u1ebb\u1ebd\u00ea\u1ec1\u1ebf\u1ec7\u1ec3\u1ec5\u00ec\u00ed\u1ecb\u1ec9\u0129\u00f2\u00f3\u1ecd\u1ecf\u00f5\u00f4\u1ed3\u1ed1\u1ed9\u1ed5\u1ed7\u01a1\u1edd\u1edb\u1ee3\u1edf\u1ee1\u00f9\u00fa\u1ee5\u1ee7\u0169\u01b0\u1eeb\u1ee9\u1ef1\u1eed\u1eef\u1ef3\u00fd\u1ef5\u1ef7\u1ef9\u0111".indexOf(c2);
                stringBuffer.append(n3 >= 0 ? "aaaaaaaaaaaaaaaaaeeeeeeeeeeeiiiiiooooooooooooooooouuuuuuuuuuuyyyyyd".charAt(n3) : c2);
                continue;
            }
            n2 = 1;
        }
        return stringBuffer.toString();
    }

    public static int a(hR hR2) {
        return hX.B(hR2.gv + " " + hR2.gw);
    }

    public static final class a {
        public final int nE;
        private String gf;
        public final String gA;
        private boolean fs;

        a(String string, int n2, boolean bl2) {
            this.gf = string;
            this.gA = hX.x(string);
            this.nE = n2;
            this.fs = bl2;
        }
    }
}

