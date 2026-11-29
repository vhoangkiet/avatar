package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fQ
implements Runnable {
    public static volatile boolean cq;
    private static volatile boolean cr;
    public static volatile boolean bT;
    private static long Q;
    private static long R;
    private static long P;

    static {
        R = -1L;
    }

    public static void fL() {
        R = -1L;
        fi.eL();
        if (cq) {
            cr = true;
        }
        bT = false;
    }

    public static void eZ() {
        R = -1L;
        if (cq) {
            cr = true;
        }
    }

    @Override
    public final void run() {
        fU.f(2000L);
        if (!fJ.L() || en.a().o()) {
            fJ.fI();
            fU.f(2000L);
        }
        fd.eu();
        Q = System.currentTimeMillis();
        while (bT) {
            if (System.currentTimeMillis() - Q > P) {
                cq = true;
                fL.K("\u0110ang \u0111\u0103ng nh\u1eadp");
                dl.a().cz();
                long l2 = System.currentTimeMillis();
                do {
                    if (cr) {
                        bT = false;
                        cq = false;
                        cr = false;
                        return;
                    }
                    fU.f(100L);
                } while (cq && System.currentTimeMillis() - l2 <= 60000L);
                if (!cq) {
                    fU.f(2000L);
                } else {
                    cq = false;
                }
                if (bT) {
                    bT = false;
                    fJ.fI();
                    fQ.e(fQ.b());
                }
                return;
            }
            fU.f(100L);
        }
    }

    public static void b(long l2) {
        R = l2;
        if (cq) {
            cq = false;
            return;
        }
        if (!bT) {
            fQ.e(l2);
        }
    }

    public static String h(int n2) {
        int n3 = n2 % 60;
        int n4 = n2 / 60 % 60;
        int n5 = n2 / 3600 % 24;
        String string = (n5 < 10 ? "0" : "") + n5;
        String string2 = (n4 < 10 ? "0" : "") + n4;
        String string3 = (n3 < 10 ? "0" : "") + n3;
        if (n5 > 0) {
            return string + ":" + string2 + ":" + string3;
        }
        if (n4 > 0) {
            return string2 + ":" + string3;
        }
        return string3;
    }

    public static String o() {
        int n2;
        if (bT && Q > 0L && (n2 = (int)((P - (System.currentTimeMillis() - Q)) / 1000L)) > 0) {
            return "\u0110\u0103ng nh\u1eadp l\u1ea1i sau: " + fQ.h(n2);
        }
        return null;
    }

    static void e(long l2) {
        P = l2;
        if (fi.b() != null && !bT) {
            Q = 0L;
            bT = true;
            cr = false;
            new Thread(new fQ()).start();
        }
    }

    public static void d(long l2) {
        if (cq) {
            cq = false;
            return;
        }
        fQ.e(l2);
    }

    public static long b() {
        long l2 = R >= 0L ? R : 15000L;
        R = -1L;
        return l2;
    }

}

