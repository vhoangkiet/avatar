package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fi
implements Runnable {
    private static fh b;
    private final int io;
    private static fh c;
    private static int in;
    static boolean bT;

    private fi(int n2) {
        this.io = n2;
    }

    static {
    }

    public static void eJ() {
        Class<fi> clazz = fi.class;
        synchronized (fi.class) {
            if (b != null) {
                fr.B("AUTO xong: " + b + ", tr\u1ea3 v\u1ec1 " + fi.b.var_fh_a);
                b = fi.b.var_fh_a;
                if (b != null) {
                    b.eF();
                }
            }
            // ** MonitorExit[var0] (shouldn't be in output)
            fH.fA();
            return;
        }
    }

    public static synchronized void c(fh fh2) {
        c = fh2;
    }

    public static synchronized boolean a(Class clazz) {
        if (b != null && clazz.isInstance(b)) {
            return true;
        }
        return false;
    }

    public static void eN() {
        Class<fi> clazz = fi.class;
        synchronized (fi.class) {
            bT = false;
            in += 1;
            // ** MonitorExit[var0] (shouldn't be in output)
            fH.fA();
            return;
        }
    }

    public static synchronized boolean boolean_a(fh fh2) {
        fh fh3 = b;
        while (fh3 != null) {
            if (fh3 == fh2) {
                return true;
            }
            fh3 = fh3.var_fh_a;
        }
        return false;
    }

    public static synchronized void b(fh fh2) {
        fr.B("AUTO b\u1eadt: " + fh2 + (b != null ? " (tr\u00ean " + b + ")" : ""));
        if (b != null) {
            b.eG();
        }
        fh2.var_fh_a = b;
        fh2.eF();
        b = fh2;
    }

    public static void eK() {
        Class<fi> clazz = fi.class;
        synchronized (fi.class) {
            fh fh2 = c;
            c = null;
            // ** MonitorExit[var1] (shouldn't be in output)
            if (fh2 != null && fi.boolean_a(fh2)) {
                while (fi.b() != null && fi.b() != fh2) {
                    fi.eJ();
                }
            }
            return;
        }
    }

    @Override
    public final void run() {
        while (bT && this.io == in) {
            long l2 = System.currentTimeMillis();
            try {
                fi.eK();
                fi.eO();
                fx.fq();
            }
            catch (Throwable throwable) {
                fr.a("tick " + fi.b(), throwable);
                throwable.printStackTrace();
            }
            fh fh2 = fi.b();
            long l3 = fh2 != null ? fh2.E : 100L;
            long l4 = System.currentTimeMillis() - l2;
            fU.f(l4 < l3 ? l3 - l4 : 1L);
        }
    }

    public static void eO() throws Exception {
        fh fh2;
        if ((fh2 = fi.b()) != null && !fJ.L()) {
            if (fS.d(System.currentTimeMillis())) {
                fi.eP();
                return;
            }
            fh2.eB();
        }
    }

    static void eP() {
        String string = fS.fq;
        fU.f(1000L);
        fi.eL();
        fJ.eA();
        fL.K("T\u00e0i kho\u1ea3n (" + string + ") \u0111\u00e3 \u0111\u1ea1t y\u00eau c\u1ea7u up xup theo c\u00e0i \u0111\u1eb7t!");
    }

    public static synchronized fh b() {
        return b;
    }

    public static void eL() {
        Class<fi> clazz = fi.class;
        synchronized (fi.class) {
            fh fh2 = b;
            b = null;
            c = null;
            // ** MonitorExit[var1] (shouldn't be in output)
            if (fh2 != null) {
                fr.B("AUTO d\u1eebng: ".concat(String.valueOf(fh2)));
                fh2.eC();
            }
            fH.fA();
            hh.fA();
            return;
        }
    }

    public static void eM() {
        Object object = fi.class;
        synchronized (fi.class) {
            if (bT) {
                // ** MonitorExit[var1] (shouldn't be in output)
                return;
            }
            bT = true;
            int n2 = in += 1;
            // ** MonitorExit[var1] (shouldn't be in output)
            object = fi.b();
            if (object != null) {
                ((fh)object).eE();
            }
            new Thread(new fi(n2)).start();
            return;
        }
    }

    public static void void_a(fh fh2) {
        fi.b(fh2);
        fh2.eE();
    }

}

