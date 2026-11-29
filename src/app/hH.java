package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hH
implements Runnable {
    private static long U;
    private static Thread c;
    private static volatile boolean bT;
    private final int mz;
    private final int my;

    private hH(int n2, int n3) {
        this.my = n2;
        this.mz = n3;
    }

    static {
        U = 500L;
    }

    static int l(String string) {
        if (string == null || string.length() == 0) {
            return -1;
        }
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    static void a(int n2, int n3, be be2) {
        if (n3 <= 0) {
            fL.K("Vui lòng nhập số lần lớn hơn 0!");
            return;
        }
        if (n3 == 1) {
            be2.aT();
            return;
        }
        hH.B(n2, n3);
    }

    public static boolean aH() {
        return bT;
    }

    public static void iV() {
        bT = false;
        Thread thread = c;
        if (thread != null) {
            thread.interrupt();
        }
    }

    public static void a(int n2, be be2) {
        fd.var_dd_a.a("Nhập số lần dùng vật phẩm này", new a(n2, be2), 1);
        fd.var_dd_a.m("1");
    }

    static int m(int n2, int n3) {
        int n4 = 0;
        while (n4 < n3 && bT && hE.a.V()) {
            hE.a.bC(n2);
            if (++n4 >= n3) continue;
            fU.f(U);
        }
        return n4;
    }

    static synchronized boolean B(int n2, int n3) {
        if (bT) {
            fL.K("Đang dùng vật phẩm, chờ xong lượt trước!");
            return false;
        }
        bT = true;
        c = new Thread((Runnable)new hH(n2, n3), "Auto Mở Item");
        c.start();
        return true;
    }

    @Override
    public void run() {
        int n2 = 0;
        try {
            n2 = hH.m(this.my, this.mz);
        }
        catch (Throwable throwable) {}
        bT = false;
        fL.K("Đã dùng xong: " + n2 + "/" + this.mz + " lần");
    }

    static final class a
    implements be {
        private final int mA;
        private final be k;

        a(int n2, be be2) {
            this.mA = n2;
            this.k = be2;
        }

        @Override
        public void aT() {
            String string = fd.var_dd_a.java_lang_String_b().trim();
            fd.var_av_a = null;
            hH.a(this.mA, hH.l(string), this.k);
        }
    }
}

