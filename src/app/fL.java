package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

public final class fL {
    static {
    }

    public static String j(String string) {
        if (string != null && string.toLowerCase().indexOf("vào trang đăng k") != -1) {
            return "Đây là bản gốc, đăng ký nick soạn: go reg tàikhoản mậtkhẩu gửi 6020";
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

