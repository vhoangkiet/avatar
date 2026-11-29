package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hy
implements Runnable {
    private static volatile boolean cr;
    private static String gi;
    public static volatile int aD;
    private static int gS;
    public static int mt;
    private static long U;
    private static Thread c;
    private static volatile boolean bT;
    public static int jm;
    public static int ms;
    static {
        U = 800L;
        jm = -1;
        ms = -1;
        mt = -1;
    }

    public static synchronized boolean S(int n2) {
        if (bT) {
            return false;
        }
        cr = false;
        gS = n2;
        bT = true;
        aD = 0;
        hy.B("b\u1eadt: m\u00f3n " + gi + ", NPC " + jm + ", shop " + ms + ", \u00f4 " + mt + ", s\u1ed1 l\u1ea7n " + (n2 == 2147483647 ? "v\u00f4 h\u1ea1n" : String.valueOf(n2)));
        c = new Thread((Runnable)new hy(), "Auto N\u00e2ng c\u1ea5p");
        c.start();
        return true;
    }

    public static void ah(String string) {
        int n2;
        if ((n2 = hy.y(string)) == 2147483647) {
            fL.J("N\u00e2ng c\u1ea5p \u0111\u1ebfn khi th\u00e0nh c\u00f4ng " + gi);
        } else {
            fL.J("N\u00e2ng c\u1ea5p " + gi + " " + n2 + " l\u1ea7n");
        }
        hy.S(n2);
    }

    static void B(String string) {
        fr.B("[NANG] ".concat(String.valueOf(string)));
    }

    public static void a(String string, int n2, int n3, int n4, String string2, be be2) {
        gi = string2;
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("N\u00e2ng c\u1ea5p t\u1ef1 \u0111\u1ed9ng", new e(n2, n3, n4)));
        vector.addElement(new G("N\u00e2ng c\u1ea5p th\u1ee7 c\u00f4ng", new c(string, be2)));
        dr.a().a(vector, 0);
    }

    static String v(String string) {
        return string.toLowerCase().replace((char)10, (char)32).replace((char)13, (char)32).replace((char)46, (char)32).trim();
    }

    static void iW() {
        eu[] euArray = new eu[1];
        euArray[0] = new eu();
        eu[] euArray2 = euArray;
        euArray[0].aP(40);
        euArray2[0].aQ(3);
        euArray2[0].g(false);
        de de2 = de.a();
        String[][] stringArray = new String[1][];
        String[] stringArray2 = new String[2];
        stringArray2[0] = "S\u1ed1";
        stringArray2[1] = "l\u1ea7n";
        stringArray[0] = stringArray2;
        de2.a(euArray2, "N\u00e2ng c\u1ea5p t\u1ef1 \u0111\u1ed9ng", stringArray, new G("N\u00e2ng c\u1ea5p", new b(euArray2[0])));
        ((g)de2).a = new G(et.ae, new a());
        fd.var_aF_a = de2;
    }

    @Override
    public void run() {
        if (fi.b() == null) {
            fi.void_a(new d());
        }
        try {
            int n2;
            for (n2 = 0; n2 < gS && bT && hy.aF(); ++n2) {
                if (cr) {
                    String string = "N\u00e2ng c\u1ea5p th\u00e0nh c\u00f4ng: " + gi + ". S\u1ed1 l\u1ea7n: " + aD;
                    hy.B("d\u1eebng v\u00ec th\u00e0nh c\u00f4ng: ".concat(String.valueOf(string)));
                    hE.a.al(string);
                    Class<hy> clazz = hy.class;
                    synchronized (hy.class) {
                        if (hy.aF()) {
                            bT = false;
                        }
                        // ** MonitorExit[var3_5] (shouldn't be in output)
                        return;
                    }
                }
                aD += 1;
                hE.a.s(jm, ms, mt);
                if ((n2 + 1) % 50 == 0) {
                    hE.a.jd();
                }
                if (aD % 10 == 0) {
                    hy.B("\u0111\u00e3 g\u1eedi " + aD + " l\u1ea7n");
                }
                try {
                    Thread.sleep(U);
                    continue;
                }
                catch (InterruptedException interruptedException) {
                    break;
                }
            }
            if (n2 >= gS) {
                hy.B("d\u1eebng v\u00ec \u0111\u1ee7 " + aD + " l\u1ea7n");
            }
        }
        catch (Throwable throwable) {
            fr.a("[NANG] run", throwable);
        }
        Class<hy> clazz = hy.class;
        synchronized (hy.class) {
            if (hy.aF()) {
                bT = false;
            }
            // ** MonitorExit[var2_4] (shouldn't be in output)
            return;
        }
    }

    public static void iV() {
        bT = false;
        Thread thread = c;
        if (thread != null) {
            try {
                thread.interrupt();
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static int y(String string) {
        try {
            return Integer.parseInt(string);
        }
        catch (Exception exception) {
            return 2147483647;
        }
    }

    private static boolean aF() {
        if (c == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static void iX() {
        if (bT) {
            hy.B("d\u1eebng v\u00ec m\u1ea5t k\u1ebft n\u1ed1i");
        }
        hy.iV();
    }

    public static boolean a(int n2, String string) {
        if (n2 == 57 || string == null) {
            return false;
        }
        String string2 = hy.v(string);
        if (string2.indexOf(hy.v("B\u1ea1n c\u00f3 mu\u1ed1n n\u00e2ng c\u1ea5p")) != -1 || string2.indexOf(hy.v("B\u1ea1n c\u00f3 mu\u1ed1n gh\u00e9p")) != -1) {
            return true;
        }
        return false;
    }

    public static boolean s(String string) {
        if (bT && string != null && string.equalsIgnoreCase("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 gh\u00e9p \u0111\u1ed3 th\u00e0nh c\u00f4ng")) {
            cr = true;
            return true;
        }
        return false;
    }

    static final class e
    implements be {
        private final int mv;
        private final int mw;
        private final int mu;
        e(int n2, int n3, int n4) {
            this.mu = n2;
            this.mv = n3;
            this.mw = n4;
        }

        static {
        }

        @Override
        public void aT() {
            fd.w("B\u1ea1n c\u1ea7n b\u1eadt ch\u1ee9c n\u0103ng t\u1ef1 \u0111\u1ed9ng mua \u0111\u00e1 khi n\u00e2ng c\u1ea5p \u1edf Th\u1ee3 kim ho\u00e0n");
            jm = this.mu;
            ms = this.mv;
            mt = this.mw;
            hy.iW();
        }

    }

    static final class c
    implements be {
        private final String gk;
        private final be j;

        c(String string, be be2) {
            this.gk = string;
            this.j = be2;
        }

        @Override
        public void aT() {
            fd.a(this.gk, this.j);
        }
    }

    static final class b
    implements be {
        private final eu j;

        b(eu eu2) {
            this.j = eu2;
        }

        @Override
        public void aT() {
            hy.ah(this.j.g());
            fd.var_aF_a = null;
        }
    }

    static final class a
    implements be {
        a() {
        }

        @Override
        public void aT() {
            fd.var_aF_a = null;
        }
    }

    public static final class d
    extends fh {
        static {
        }

        @Override
        protected void void_a(Graphics graphics, int n2) {
            fz.a(graphics, "L\u1ea7n N\u00e2ng c\u1ea5p: " + aD, n2);
        }

        @Override
        public String toString() {
            return "Auto N\u00e2ng c\u1ea5p";
        }

        @Override
        protected void eB() {
        }

        @Override
        protected void eC() {
            hy.iV();
        }
    }
}

