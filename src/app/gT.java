package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Displayable
 */
import java.util.Vector;
import javax.microedition.lcdui.Displayable;

public final class gT {
    static Vector be;
    public static int lF;
    static boolean dH;
    static final fU v;
    public static int jm;
    public static long aF;
    public static int lE;
    public static final Vector bd;
    static b a;
    private static String[] al;
    static {
        bd = new Vector();
        jm = -1;
        lE = 685;
        lF = 56;
        v = new fU();
        gT.p(2382, "Kirby bông gòn");
        gT.p(2415, "Kirby phù thủy");
        gT.p(2416, "Kirby băng giá");
        gT.p(3468, "Kirby Lửa");
        gT.p(3469, "Kirby Lửa Thần Thánh");
        gT.p(4203, "Kirby ông mật");
        gT.p(4205, "Kirby vũ trụ");
        gT.p(4396, "Kirby Robot");
        gT.p(4881, "Kirby Phi Hành Gia");
        gT.p(5874, "Kirby phi hành gia");
        gT.p(6041, "Kirby Satan");
        gT.p(6268, "Kriby mưa buồn");
        gT.p(6418, "Kirby phù thủy huyền diệu");
        gT.p(7463, "Kirby Thần Tình Yêu");
        String[] stringArray = new String[2];
        stringArray[0] = "Kirby phù thủy ngôi sao";
        stringArray[1] = "Kirby mặt trăng";
        al = stringArray;
    }

    public static String u(String string) {
        if (string.endsWith("(30 ngày)")) {
            return string.substring(0, string.length() - 9);
        }
        return string;
    }

    public static void hY() {
        gT.hW();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < bd.size(); ++i2) {
            c c2 = (c)bd.elementAt(i2);
            if (i2 > 0) {
                stringBuffer.append(10);
            }
            stringBuffer.append("ID: ").append(c2.lH > 0 ? String.valueOf(c2.lH) : "?").append(" - ").append(c2.a);
        }
        fL.K(stringBuffer.toString());
    }

    static b a(Vector vector, String string) {
        if (vector != null) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                b b2 = (b)vector.elementAt(i2);
                if (!b2.q(string)) continue;
                return b2;
            }
        }
        return null;
    }

    static void g(int[] nArray) {
        fi.void_a(new gO(nArray));
    }

    public static String g(int n2) {
        if (n2 >= 0 && n2 < bd.size()) {
            return ((c)gT.bd.elementAt((int)n2)).a;
        }
        return null;
    }

    public static boolean p(String string) {
        int n2;
        for (n2 = 0; n2 < bd.size(); ++n2) {
            if (!((c)gT.bd.elementAt((int)n2)).a.equalsIgnoreCase(string)) continue;
            return true;
        }
        for (n2 = 0; n2 < al.length; ++n2) {
            if (!al[n2].equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    static Vector b(long l2) {
        int n2 = v.H();
        be = null;
        dH = true;
        v.b(n2, l2);
        dH = false;
        return be;
    }

    public static void hX() {
        fM.a((Displayable)new gU().a());
    }

    public static void hW() {
        for (int i2 = 0; i2 < bd.size(); ++i2) {
            String string;
            c c2 = (c)bd.elementAt(i2);
            if (c2.lH <= 0 || (string = hE.a.o(c2.lH)) == null || string.length() <= 0 || string.equals("tròn") || c2.a.equals(string = gT.u(string))) continue;
            c2.a = string;
        }
    }

    public static boolean a(int n2, int n3, String[] stringArray) {
        if (dH && fi.a(gO.class) && fv.a.w() == 23 && stringArray != null) {
            Vector<b> vector = new Vector<b>();
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                vector.addElement(new b(stringArray[i2], n2, n3, i2, false));
            }
            be = vector;
            dH = false;
            v.fR();
            return true;
        }
        return false;
    }

    private static void p(int n2, String string) {
        bd.addElement(new c(n2, string));
    }

    public static void hZ() {
        gS.a.a("Quãng nghỉ (ms):", new a(), String.valueOf(aF));
    }

    public static int a(String[] stringArray) {
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                String string = stringArray[i2].toLowerCase().trim();
                if (!string.equals("có") && !string.equals("đồng ý") && !string.equals("ok")) continue;
                return i2;
            }
        }
        return 0;
    }

    public static boolean a(int n2, int n3, String string, String[] stringArray) {
        if (dH && fi.a(gO.class)) {
            a = new b("Biến hình Kirby", n2, n3, gT.a(stringArray), true);
            dH = false;
            v.fR();
            return true;
        }
        return false;
    }

    public static final class c {
        public final int lH;
        public String a;

        c(int n2, String string) {
            this.lH = n2;
            this.a = string;
        }
    }

    static final class a
    implements be {
        a() {
        }

        @Override
        public final void aT() {
            long l2 = 0L;
            String string = gS.a.x();
            if (string != null && string.trim().length() > 0) {
                try {
                    l2 = Integer.parseInt(string.trim());
                }
                catch (NumberFormatException numberFormatException) {
                    l2 = 0L;
                }
            }
            aF = l2 > 0L ? l2 : 0L;
            fj.eT();
        }
    }

    public static final class b {
        private boolean dI;
        private int bj;
        private String gf;
        private int fc;
        private int lG;

        b(String string, int n2, int n3, int n4, boolean bl2) {
            this.gf = string;
            this.lG = n2;
            this.fc = n3;
            this.bj = n4;
            this.dI = bl2;
        }

        void aT() {
            if (this.dI) {
                gS.a.n(this.lG, this.fc, this.bj);
                return;
            }
            gS.a.k(this.lG, this.fc, this.bj);
        }

        boolean q(String string) {
            return this.gf.toLowerCase().trim().startsWith(string.toLowerCase().trim());
        }
    }
}

