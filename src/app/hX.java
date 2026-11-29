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
        stringArray[0] = "trứng gà";
        stringArray[1] = "sữa bò";
        stringArray[2] = null;
        stringArray[3] = null;
        stringArray[4] = null;
        stringArray[5] = "lông cừu";
        stringArray[6] = "trứng vịt";
        stringArray[7] = null;
        stringArray[8] = null;
        stringArray[9] = "sữa dê";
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
        stringArray2[0] = "bịch phân bón trung cấp";
        stringArray2[1] = "bịch phân bón siêu cấp";
        stringArray2[2] = "viên thuốc bổ";
        ay = stringArray2;
        a[] aArray = new a[27];
        aArray[0] = new a("Thu hoạch", 0, true);
        aArray[1] = new a("Trả lời cô giáo tiếng anh", 6, true);
        aArray[2] = new a("Trả lời cô giáo tiếng việt", 8, false);
        aArray[3] = new a("Câu con cá", 2, true);
        aArray[4] = new a("Giúp đỡ nông trại bạn bè", 9, true);
        aArray[5] = new a("Mua tờ vé số", 4, true);
        aArray[6] = new a("Hôn người", 12, true);
        aArray[7] = new a("Câu cá", 2, false);
        aArray[8] = new a("Quay số", 3, false);
        aArray[9] = new a("Mua vật phẩm", 4, false);
        aArray[10] = new a("Cho tiền ăn xin", 5, true);
        aArray[11] = new a("Cho ăn xin", 5, false);
        aArray[12] = new a("Trả lời Tiếng Anh", 6, false);
        aArray[13] = new a("Trả lời Tiếng Việt", 8, false);
        aArray[14] = new a("Giúp bạn bè", 9, false);
        aArray[15] = new a("Diệt sâu cỏ", 11, false);
        aArray[16] = new a("Được người khác hôn", 15, true);
        aArray[17] = new a("Hôn người khác", 12, false);
        aArray[18] = new a("Đánh người khác", 14, false);
        aArray[19] = new a("Đánh người", 14, true);
        aArray[20] = new a("Kết bạn", 17, false);
        aArray[21] = new a("Kết thêm người bạn", 17, true);
        aArray[22] = new a("Tặng quà", 24, false);
        aArray[23] = new a("Xếp kim cương", 21, false);
        aArray[24] = new a("Trồng cây", 18, false);
        aArray[25] = new a("Bán nông sản", 19, false);
        aArray[26] = new a("Nấu ăn", 25, false);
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
        stringArray3[0] = "gà";
        stringArray3[1] = "bò";
        stringArray3[2] = "heo";
        stringArray3[3] = "cá";
        stringArray3[4] = "cừu";
        stringArray3[5] = "vịt";
        stringArray3[6] = "trâu";
        stringArray3[7] = "rùa";
        stringArray3[8] = "dê";
        stringArray3[9] = "thỏ";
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
        if (hX.h(string2, "Hướng dương") && !hX.h(string2, "Hoa hướng dương")) {
            return "Hoa hướng dương";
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
                int n3 = "àáạảãâầấậẩẫăằắặẳẵèéẹẻẽêềếệểễìíịỉĩòóọỏõôồốộổỗơờớợởỡùúụủũưừứựửữỳýỵỷỹđ".indexOf(c2);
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

