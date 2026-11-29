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
        hy.B("bật: món " + gi + ", NPC " + jm + ", shop " + ms + ", ô " + mt + ", số lần " + (n2 == 2147483647 ? "vô hạn" : String.valueOf(n2)));
        c = new Thread((Runnable)new hy(), "Auto Nâng cấp");
        c.start();
        return true;
    }

    public static void ah(String string) {
        int n2;
        if ((n2 = hy.y(string)) == 2147483647) {
            fL.J("Nâng cấp đến khi thành công " + gi);
        } else {
            fL.J("Nâng cấp " + gi + " " + n2 + " lần");
        }
        hy.S(n2);
    }

    static void B(String string) {
        fr.B("[NANG] ".concat(String.valueOf(string)));
    }

    public static void a(String string, int n2, int n3, int n4, String string2, be be2) {
        gi = string2;
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Nâng cấp tự động", new e(n2, n3, n4)));
        vector.addElement(new G("Nâng cấp thủ công", new c(string, be2)));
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
        stringArray2[0] = "Số";
        stringArray2[1] = "lần";
        stringArray[0] = stringArray2;
        de2.a(euArray2, "Nâng cấp tự động", stringArray, new G("Nâng cấp", new b(euArray2[0])));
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
                    String string = "Nâng cấp thành công: " + gi + ". Số lần: " + aD;
                    hy.B("dừng vì thành công: ".concat(String.valueOf(string)));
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
                    hy.B("đã gửi " + aD + " lần");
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
                hy.B("dừng vì đủ " + aD + " lần");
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
            hy.B("dừng vì mất kết nối");
        }
        hy.iV();
    }

    public static boolean a(int n2, String string) {
        if (n2 == 57 || string == null) {
            return false;
        }
        String string2 = hy.v(string);
        if (string2.indexOf(hy.v("Bạn có muốn nâng cấp")) != -1 || string2.indexOf(hy.v("Bạn có muốn ghép")) != -1) {
            return true;
        }
        return false;
    }

    public static boolean s(String string) {
        if (bT && string != null && string.equalsIgnoreCase("Chúc mừng bạn đã ghép đồ thành công")) {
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
            fd.w("Bạn cần bật chức năng tự động mua đá khi nâng cấp ở Thợ kim hoàn");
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
            fz.a(graphics, "Lần Nâng cấp: " + aD, n2);
        }

        @Override
        public String toString() {
            return "Auto Nâng cấp";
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

