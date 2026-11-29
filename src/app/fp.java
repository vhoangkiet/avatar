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
        stringArray[1] = "Bot hôn mình số lần";
        stringArray[2] = "hontoi5";
        stringArrayArray[0] = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "ah + sl";
        stringArray2[1] = "Hôn người đang chọn số lần";
        stringArray2[2] = "ah10";
        stringArrayArray[1] = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[0] = "ad + sl";
        stringArray3[1] = "Đánh người đang chọn số lần";
        stringArray3[2] = "ad10";
        stringArrayArray[2] = stringArray3;
        String[] stringArray4 = new String[3];
        stringArray4[0] = "k + khu";
        stringArray4[1] = "Chuyển khu trong map đang đứng";
        stringArray4[2] = "k5";
        stringArrayArray[3] = stringArray4;
        String[] stringArray5 = new String[3];
        stringArray5[0] = "m + id map";
        stringArray5[1] = "Chuyển map (id xem ở Chuyển map)";
        stringArray5[2] = "m21";
        stringArrayArray[4] = stringArray5;
        String[] stringArray6 = new String[3];
        stringArray6[0] = "sp + số";
        stringArray6[1] = "Tốc độ game, số nhỏ là nhanh";
        stringArray6[2] = "sp30";
        stringArrayArray[5] = stringArray6;
        String[] stringArray7 = new String[3];
        stringArray7[0] = "s";
        stringArray7[1] = "Trả tốc độ game về mặc định";
        stringArray7[2] = "s";
        stringArrayArray[6] = stringArray7;
        String[] stringArray8 = new String[3];
        stringArray8[0] = "id";
        stringArray8[1] = "Xem ID và tọa độ đang đứng";
        stringArray8[2] = "id";
        stringArrayArray[7] = stringArray8;
        String[] stringArray9 = new String[3];
        stringArray9[0] = "bot";
        stringArray9[1] = "Bật/tắt treo bot hỗ trợ nhiệm vụ ở Khu ngoại ô";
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
        fL.J("Đang tìm bot: " + n3 + " lần");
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
            fL.K("ID của bạn là: " + hO.a.y() + " - map " + fv2.w() + ", x=" + fv2.z() + ", y=" + fv2.A());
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

