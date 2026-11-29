package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hi
implements be {
    private final int lP;
    private final boolean ef;

    private hi(int n2, boolean bl2) {
        this.lP = n2;
        this.ef = bl2;
    }

    static {
    }

    public static void ip() {
        hb.eQ();
    }

    public static void ij() {
        ha.ha_a().gV();
    }

    public static void im() {
        hd.eQ();
    }

    @Override
    public final void aT() {
        if (this.ef) {
            if (this.lP == 1) {
                hi.in();
                return;
            }
            hi.il();
            return;
        }
        int n2 = hi.l(fd.var_dd_a == null ? null : fd.var_dd_a.java_lang_String_b());
        if (n2 >= 0) {
            if (this.lP == 1) {
                gZ.jF = n2;
                gZ.aD();
                return;
            }
            gY.jF = n2;
            gY.aD();
            return;
        }
        if (fd.var_dD_a != null) {
            fd.var_dD_a.b("Nhập số lần farm hoặc để trống để farm không giới hạn!", new G("OK", new hi(this.lP, true)), null);
        }
    }

    public static int l(String string) {
        if (string == null) {
            return 0;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return 0;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    static void q(int n2, String string) {
        dd dd2;
        if ((dd2 = fd.var_dd_a) != null) {
            dd2.a("Nhập số lần (để trống: KGH)", new hi(n2, false), 1);
            if (string != null) {
                dd2.m(string);
            }
        }
    }

    public static void il() {
        hi.q(0, null);
    }

    public static boolean l(int n2) {
        switch (n2) {
            case 23: {
                hi.ij();
                return true;
            }
            case 24: {
                hi.ik();
                return true;
            }
            case 25: {
                hi.il();
                return true;
            }
            case 26: {
                hi.im();
                return true;
            }
            case 27: {
                hi.in();
                return true;
            }
            case 28: {
                hi.io();
                return true;
            }
            case 29: {
                hi.ip();
                return true;
            }
        }
        return false;
    }

    public static void ik() {
        hf.eQ();
    }

    public static void in() {
        if (hg.a.al() != -1) {
            hi.q(1, String.valueOf(gZ.jF));
            return;
        }
        fL.K("Bạn chưa kết hôn!");
    }

    public static void io() {
        gX.aD();
    }
}

