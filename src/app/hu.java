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
            fL.J("Quay đến khi ra " + gi);
        } else {
            fL.J("Quay " + gi + " " + n2 + " lần");
        }
        hu.B(n2, hr);
    }

    public static void a(int n2, String string, be be2) {
        gi = string;
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Quay tự động", new d(0, n2, be2)));
        vector.addElement(new G("Quay cần VIP", new d(1, n2, be2)));
        vector.addElement(new G("Quay thủ công", be2));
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
        stringArray2[0] = "Số";
        stringArray2[1] = "lần";
        stringArray[0] = stringArray2;
        de2.a(euArray2, "Quay số tự động", stringArray, new G("Quay", new b(euArray2[0])));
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
                        object = hr == 1 ? "Quay thành công: Cần câu VIP. Số lần: " + aD : "Quay thành công: " + gi + " (Vĩnh viễn). Số lần: " + aD;
                        hu.B("dừng vì trúng: ".concat(String.valueOf(object)));
                        hE.a.al((String)object);
                        return;
                    }
                }
                if (aD >= gS) {
                    hu.B("dừng vì đủ " + aD + "/" + gS + " lần");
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
        if (string.equalsIgnoreCase("Bạn không có đủ tiền")) {
            hu.ai(string);
            return -1;
        }
        if (string.equalsIgnoreCase("Bạn cần thẻ quay số miễn phí. Liên hệ lái buôn nông trại để báo danh nhận thẻ mỗi ngày")) {
            hu.ai(string);
            return 0;
        }
        if (string.equalsIgnoreCase("Bạn phải có ít nhất 3 ô trống trong rương để có thể quay số")) {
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
            hu.B("dừng vì mất kết nối (vào lại không quay tiếp, như demo2)");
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
        hu.B("bật: " + (n3 == 1 ? "cần VIP" : "tự động") + ", món " + mj + " (" + gi + "), số lần " + (n2 == 2147483647 ? "vô hạn" : String.valueOf(n2)));
        c = new Thread((Runnable)new hu(), "Auto Quay số");
        c.start();
        return true;
    }

    public static void t(int n2, int n3, int n4) {
        if (bT && n2 == hE.a.y()) {
            if (hr == 0) {
                if (n4 == -1 && n3 == mj) {
                    eC = true;
                    hu.B("lần " + aD + ": ra món " + n3 + " vĩnh viễn, trúng");
                    return;
                }
                hu.B("lần " + aD + ": ra món " + n3 + " hạn " + n4 + ", quay tiếp");
                return;
            }
            if (hr == 1) {
                if (n3 == 446) {
                    eC = true;
                    hu.B("lần " + aD + ": ra Cần câu VIP hạn " + n4 + ", trúng");
                    return;
                }
                hE.a.bS(n3);
                hu.B("lần " + aD + ": ra món " + n3 + ", bỏ món (gói -36)");
            }
        }
    }

    private static void ai(String string) {
        if (bT) {
            hu.B("dừng vì máy chủ báo: ".concat(String.valueOf(string)));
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
                fd.w("Lưu ý không được bật bỏ vật phẩm có hạn!");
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
            fz.a(graphics, "Lần Quay: " + aD, n2);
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
            return "Auto Quay số";
        }

    }
}

