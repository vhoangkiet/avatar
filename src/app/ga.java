package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.Date;

public final class ga {
    public static int jz;
    public static final String[] Y;
    public static boolean cw;
    public static boolean cv;
    public static int jB;
    public static int jy;
    public static int jA;
    static {
        String[] stringArray = new String[8];
        stringArray[0] = "C\u00e2u c\u00e1 - N\u00f4ng tr\u1ea1i";
        stringArray[1] = "Kim c\u01b0\u01a1ng - N\u00f4ng tr\u1ea1i";
        stringArray[2] = "\u0110\u1ee3i \u1edf khu nh\u00e0 \u1edf";
        stringArray[3] = "Auto Nhi\u1ec7m v\u1ee5 th\u00e1ng";
        stringArray[4] = "Auto Nhi\u1ec7m v\u1ee5 nh\u00e0 n\u00f4ng";
        stringArray[5] = "Auto NV Th\u00e1ng - Nh\u00e0 n\u00f4ng";
        stringArray[6] = "Auto Nhi\u1ec7m v\u1ee5 th\u1ee7y t\u1ed5";
        stringArray[7] = "Auto Nhi\u1ec7m v\u1ee5 c\u00e1 nh\u00e2n";
        Y = stringArray;
        jy = 6;
        jz = 0;
        jA = 6;
        jB = 0;
    }

    public static String c(String string, String string2, String string3) {
        int n2 = ga.l(string);
        int n3 = ga.l(string2);
        int n4 = ga.l(string3);
        if (n2 <= 0 || n2 > 18) {
            return "Gi\u1edd b\u1eaft \u0111\u1ea7u ph\u1ea3i t\u1eeb 1 \u0111\u1ebfn 18";
        }
        if (n3 < 0 || n3 > 2) {
            return "S\u1ed1 l\u1ea7n l\u00e0m m\u1edbi ph\u1ea3i l\u00e0 0, 1 ho\u1eb7c 2";
        }
        if (n4 <= 0) {
            return "S\u1ed1 nhi\u1ec7m v\u1ee5 l\u00e0m ph\u1ea3i l\u1edbn h\u01a1n 0";
        }
        return null;
    }

    public static boolean h(String string) {
        return fK.e("Couple_".concat(String.valueOf(string)), jy + ";" + jz + ";" + jA + ";" + (cv ? 1 : 0) + ";" + (cw ? 1 : 0) + ";" + jB + ";");
    }

    static int l(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static long a(long l2, int n2, boolean bl2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(l2));
        calendar.set(11, n2);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long l3 = calendar.getTime().getTime();
        if (!bl2 && l2 >= l3) {
            return 0L;
        }
        if (l3 <= l2) {
            l3 += 86400000L;
        }
        return l3 - l2;
    }

    static int a(String[] stringArray, int n2, int n3) {
        try {
            if (n2 < stringArray.length) {
                return Integer.parseInt(stringArray[n2].trim());
            }
            return n3;
        }
        catch (Exception exception) {
            return n3;
        }
    }

    public static void U(String string) {
        jy = 6;
        jz = 0;
        jA = 6;
        cv = false;
        cw = false;
        jB = 0;
        String string2 = fK.i("Couple_".concat(String.valueOf(string)));
        if (string2 != null) {
            String[] stringArray = ff.java_lang_String_arr_a(string2, ";");
            jy = ga.a(stringArray, 0, jy);
            jz = ga.a(stringArray, 1, jz);
            jA = ga.a(stringArray, 2, jA);
            cv = ga.a(stringArray, 3, 0) == 1 ? true : false;
            cw = ga.a(stringArray, 4, 0) == 1 ? true : false;
            if ((jB = ga.a(stringArray, 5, jB)) < 0 || jB >= Y.length) {
                jB = 0;
            }
        }
    }

    public static int t(int n2) {
        int n3;
        if ((n3 = n2 - 3) >= 0 && n3 < hN.al.length) {
            return hN.al[n3];
        }
        return -1;
    }

}

