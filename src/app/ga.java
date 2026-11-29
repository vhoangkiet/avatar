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
        stringArray[0] = "Câu cá - Nông trại";
        stringArray[1] = "Kim cương - Nông trại";
        stringArray[2] = "Đợi ở khu nhà ở";
        stringArray[3] = "Auto Nhiệm vụ tháng";
        stringArray[4] = "Auto Nhiệm vụ nhà nông";
        stringArray[5] = "Auto NV Tháng - Nhà nông";
        stringArray[6] = "Auto Nhiệm vụ thủy tổ";
        stringArray[7] = "Auto Nhiệm vụ cá nhân";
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
            return "Giờ bắt đầu phải từ 1 đến 18";
        }
        if (n3 < 0 || n3 > 2) {
            return "Số lần làm mới phải là 0, 1 hoặc 2";
        }
        if (n4 <= 0) {
            return "Số nhiệm vụ làm phải lớn hơn 0";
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

