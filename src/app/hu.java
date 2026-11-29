package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hu
implements Runnable {
    private static volatile boolean bT;
    private static long U;
    private static volatile boolean eC;
    public static int mj;
    public static int hr;
    private static String gi;
    public static volatile int aD;
    private static Thread c;
    private static int gS;
    private static final Random i;
    static {
        U = 200L;
        i = new Random();
        mj = -1;
    }

    public static void ah(String string) {
        int n2;
        if ((n2 = hu.y(string)) == 2147483647) {
            fL.J("Quay \u0111\u1ebfn khi ra " + gi);
        } else {
            fL.J("Quay " + gi + " " + n2 + " l\u1ea7n");
        }
        hu.B(n2, hr);
    }

    public static void a(int n2, String string, be be2) {
        gi = string;
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Quay t\u1ef1 \u0111\u1ed9ng", new d(0, n2, be2)));
        vector.addElement(new G("Quay c\u1ea7n VIP", new d(1, n2, be2)));
        vector.addElement(new G("Quay th\u1ee7 c\u00f4ng", be2));
        dr.a().a(vector, 0);
    }

    private static boolean aF() {
        if (c == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static int y(String string) {
        try {
            return Integer.parseInt(string);
        }
        catch (Exception exception) {
            return 2147483647;
        }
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
        de2.a(euArray2, "Quay s\u1ed1 t\u1ef1 \u0111\u1ed9ng", stringArray, new G("Quay", new b(euArray2[0])));
        ((g)de2).a = new G(et.ae, new a());
        fd.var_aF_a = de2;
    }

    @Override
    public void run() {
        if (fi.b() == null) {
            fi.void_a(new c());
        }
        try {
            while (bT && hu.aF()) {
                if (eC) {
                    Object object = hu.class;
                    synchronized (hu.class) {
                        if (hu.aF()) {
                            bT = false;
                        }
                        // ** MonitorExit[var1_1] (shouldn't be in output)
                        object = hr == 1 ? "Quay th\u00e0nh c\u00f4ng: C\u1ea7n c\u00e2u VIP. S\u1ed1 l\u1ea7n: " + aD : "Quay th\u00e0nh c\u00f4ng: " + gi + " (V\u0129nh vi\u1ec5n). S\u1ed1 l\u1ea7n: " + aD;
                        hu.B("d\u1eebng v\u00ec tr\u00fang: ".concat(String.valueOf(object)));
                        hE.a.al((String)object);
                        return;
                    }
                }
                if (aD >= gS) {
                    hu.B("d\u1eebng v\u00ec \u0111\u1ee7 " + aD + "/" + gS + " l\u1ea7n");
                    break;
                }
                hE.a.au(mj, hu.k(10, 180));
                hE.a.jc();
                try {
                    Thread.sleep(U);
                }
                catch (InterruptedException interruptedException) {
                    break;
                }
            }
        }
        catch (Throwable throwable) {
            fr.a("[QUAY] run", throwable);
        }
        Class<hu> clazz = hu.class;
        synchronized (hu.class) {
            if (hu.aF()) {
                bT = false;
            }
            // ** MonitorExit[var1_3] (shouldn't be in output)
            return;
        }
    }

    public static int z(String string) {
        if (string == null) {
            return -1;
        }
        if (string.equalsIgnoreCase("B\u1ea1n kh\u00f4ng c\u00f3 \u0111\u1ee7 ti\u1ec1n")) {
            hu.ai(string);
            return -1;
        }
        if (string.equalsIgnoreCase("B\u1ea1n c\u1ea7n th\u1ebb quay s\u1ed1 mi\u1ec5n ph\u00ed. Li\u00ean h\u1ec7 l\u00e1i bu\u00f4n n\u00f4ng tr\u1ea1i \u0111\u1ec3 b\u00e1o danh nh\u1eadn th\u1ebb m\u1ed7i ng\u00e0y")) {
            hu.ai(string);
            return 0;
        }
        if (string.equalsIgnoreCase("B\u1ea1n ph\u1ea3i c\u00f3 \u00edt nh\u1ea5t 3 \u00f4 tr\u1ed1ng trong r\u01b0\u01a1ng \u0111\u1ec3 c\u00f3 th\u1ec3 quay s\u1ed1")) {
            hu.ai(string);
            return 1;
        }
        return -1;
    }

    public static void bN(int n2) {
        if (n2 == hE.a.y()) {
            aD += 1;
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

    static int k(int n2, int n3) {
        if (n2 >= n3) {
            return n2;
        }
        return n2 + i.nextInt(n3 - n2 + 1);
    }

    public static void iX() {
        if (bT) {
            hu.B("d\u1eebng v\u00ec m\u1ea5t k\u1ebft n\u1ed1i (v\u00e0o l\u1ea1i kh\u00f4ng quay ti\u1ebfp, nh\u01b0 demo2)");
        }
        hu.iV();
    }

    static void B(String string) {
        fr.B("[QUAY] ".concat(String.valueOf(string)));
    }

    public static synchronized boolean B(int n2, int n3) {
        if (bT) {
            return false;
        }
        hr = n3;
        eC = false;
        gS = n2;
        bT = true;
        aD = 0;
        hu.B("b\u1eadt: " + (n3 == 1 ? "c\u1ea7n VIP" : "t\u1ef1 \u0111\u1ed9ng") + ", m\u00f3n " + mj + " (" + gi + "), s\u1ed1 l\u1ea7n " + (n2 == 2147483647 ? "v\u00f4 h\u1ea1n" : String.valueOf(n2)));
        c = new Thread((Runnable)new hu(), "Auto Quay s\u1ed1");
        c.start();
        return true;
    }

    public static void t(int n2, int n3, int n4) {
        if (bT && n2 == hE.a.y()) {
            if (hr == 0) {
                if (n4 == -1 && n3 == mj) {
                    eC = true;
                    hu.B("l\u1ea7n " + aD + ": ra m\u00f3n " + n3 + " v\u0129nh vi\u1ec5n, tr\u00fang");
                    return;
                }
                hu.B("l\u1ea7n " + aD + ": ra m\u00f3n " + n3 + " h\u1ea1n " + n4 + ", quay ti\u1ebfp");
                return;
            }
            if (hr == 1) {
                if (n3 == 446) {
                    eC = true;
                    hu.B("l\u1ea7n " + aD + ": ra C\u1ea7n c\u00e2u VIP h\u1ea1n " + n4 + ", tr\u00fang");
                    return;
                }
                hE.a.bS(n3);
                hu.B("l\u1ea7n " + aD + ": ra m\u00f3n " + n3 + ", b\u1ecf m\u00f3n (g\u00f3i -36)");
            }
        }
    }

    private static void ai(String string) {
        if (bT) {
            hu.B("d\u1eebng v\u00ec m\u00e1y ch\u1ee7 b\u00e1o: ".concat(String.valueOf(string)));
        }
        hu.iV();
    }

    static final class d
    implements be {
        private final int ml;
        private final be i;
        private final int mk;

        d(int n2, int n3, be be2) {
            this.mk = n2;
            this.ml = n3;
            this.i = be2;
        }

        static {
        }

        @Override
        public void aT() {
            if (this.mk == 1) {
                fd.w("L\u01b0u \u00fd kh\u00f4ng \u0111\u01b0\u1ee3c b\u1eadt b\u1ecf v\u1eadt ph\u1ea9m c\u00f3 h\u1ea1n!");
            }
            this.i.aT();
            mj = this.ml;
            hr = this.mk;
            hu.iW();
        }

    }

    static final class b
    implements be {
        private final eu i;
        b(eu eu2) {
            this.i = eu2;
        }

        @Override
        public void aT() {
            hu.ah(this.i.g());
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

    public static final class c
    extends fh {
        static {
        }

        @Override
        protected boolean boolean_b(String string) {
            int n2;
            if ((n2 = hu.z(string)) == -1) {
                return super.boolean_b(string);
            }
            if (n2 == 1) {
                return true;
            }
            return false;
        }

        @Override
        protected void void_a(Graphics graphics, int n2) {
            fz.a(graphics, "L\u1ea7n Quay: " + aD, n2);
        }

        @Override
        protected void eB() {
        }

        @Override
        protected void eC() {
            hu.iV();
        }

        @Override
        public String toString() {
            return "Auto Quay s\u1ed1";
        }

    }
}

