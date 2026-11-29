package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class gE
extends fh {
    public static d a;
    private final int lf;
    public static int lc;
    private final int le;
    public static int ld;
    gE(int n2) {
        this.le = n2;
        d d2 = a;
        this.lf = d2.w() == 53 && d2.S() != d2.y() ? d2.S() : -1;
    }

    static {
        lc = -1;
        a = new d();
    }

    public static void ha() {
        new gE(14).gV();
    }

    @Override
    public String toString() {
        return "Farm gi\u00fap b\u1ea1n";
    }

    public static void gZ() {
        new gE(4).gV();
    }

    private void hl() {
        d d2 = a;
        int n2 = 0;
        app.b[] bArray = d2.b_arr_a();
        block0: for (int i2 = 0; i2 < bArray.length && this.T(); ++i2) {
            app.b b2 = bArray[i2];
            if (b2 == null || b2.g >= 100) continue;
            ++n2;
            if (d2.U(122) <= 0) {
                this.bz(122);
            }
            for (int i3 = 0; b2.g < 100 && i3 < 10 && d2.V(); ++i3) {
                if (this.u(b2.ag, 122)) {
                    d2.f(500L);
                    continue;
                }
                if (!d2.V() || d2.U(122) > 0) continue block0;
                this.bz(122);
            }
        }
        this.ac(n2 > 0 ? "\u0110\u00e3 b\u01a1m thu\u1ed1c b\u1ed5 xong!" : "V\u1eadt nu\u00f4i kh\u00f4ng c\u1ea7n thu\u1ed1c b\u1ed5!");
    }

    private void hj() {
        d d2 = a;
        int n2 = 0;
        C[] cArray = d2.C_arr_a();
        for (int i2 = 0; i2 < cArray.length && this.T(); ++i2) {
            C c2 = cArray[i2];
            if (!gE.a(c2) || !c2.H) continue;
            if (d2.U(123) <= 0) {
                this.bz(123);
            }
            if (!this.t(i2, 123)) continue;
            ++n2;
            d2.f(500L);
        }
        this.ac("\u0110\u00e3 di\u1ec7t " + n2 + " c\u1ecf!");
    }

    void gV() {
        if (this.lf == -1) {
            a.K("B\u1ea1n c\u1ea7n \u0111\u1ee9ng trong farm b\u1ea1n b\u00e8 \u0111\u1ec3 s\u1eed d\u1ee5ng ch\u1ee9c n\u0103ng n\u00e0y!");
            return;
        }
        fi.void_a(this);
    }

    private boolean t(int n2, int n3) {
        d d2 = a;
        int n4 = d2.aa();
        d2.am(n2, n3);
        return d2.e(n4, 5000L);
    }

    public static void hc() {
        d d2 = a;
        df[] dfArray = d2.df_arr_a();
        Vector<e> vector = new Vector<e>();
        for (int i2 = 0; i2 < dfArray.length; ++i2) {
            df df2 = dfArray[i2];
            if (df2 == null) continue;
            vector.addElement(new e(df2.var_java_lang_String_a + "(" + df2.l + ")", new b(df2.V), (int)df2.V));
        }
        if (vector.size() > 0) {
            d2.e(vector);
            return;
        }
        d2.d("Kho \u0111\u00e3 h\u1ebft gi\u1ed1ng!\nV\u00e0o c\u1eeda h\u00e0ng mua th\u00eam?", new c());
    }

    public static void gJ() {
        new gE(1).gV();
    }

    public static void gY() {
        new gE(13).gV();
    }

    static int T(int n2) {
        switch (n2) {
            case 50: 
            case 56: {
                return 117;
            }
            case 51: 
            case 52: 
            case 55: 
            case 58: 
            case 60: 
            case 61: {
                return 118;
            }
            case 53: {
                return 119;
            }
            case 54: 
            case 59: {
                return 116;
            }
        }
        return -1;
    }

    private void hd() {
        int n2;
        d d2;
        if (!(d2 = a).af()) {
            n2 = d2.Z();
            d2.aK();
            if (d2.d(n2, 15000L)) {
                d2.f(1000L);
            }
        }
        if (d2.ag()) {
            d2.ho();
        }
        n2 = -1;
        if (d2.af()) {
            int[] nArray = d2.f();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (nArray[i2] != this.lf) continue;
                n2 = nArray[i2];
                break;
            }
        }
        if (n2 == -1) {
            d2.hp();
            d2.K("C\u00f3 l\u1ed7i x\u1ea3y ra. Kh\u00f4ng t\u00ecm th\u1ea5y b\u1ea1n b\u00e8!");
            fi.eL();
            return;
        }
        d2.bp(n2);
        if (d2.c(53, 30000L)) {
            d2.eu();
            d2.f(1000L);
        }
    }

    private void ac(String string) {
        if (this.T()) {
            a.K(string);
        }
    }

    static String f(String string) {
        if (string == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 < 48 || c2 > 57) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }

    private void hn() {
        d d2 = a;
        int n2 = 0;
        app.b[] bArray = d2.b_arr_a();
        for (int i2 = 0; i2 < bArray.length && this.T(); ++i2) {
            app.b b2 = bArray[i2];
            if (b2 == null || !b2.var_boolean_arr_a[0]) continue;
            ++n2;
            if (d2.U(121) <= 0) {
                this.bz(121);
            }
            if (!this.u(b2.ag, 121)) continue;
            d2.a(b2, "Kh\u1ecfi ti\u00eau ch\u1ea3y");
            d2.f(500L);
        }
        this.ac(n2 > 0 ? "\u0110\u00e3 ch\u1eefa b\u1ec7nh ti\u00eau ch\u1ea3y xong!" : "V\u1eadt nu\u00f4i kh\u00f4ng b\u1ecb ti\u00eau ch\u1ea3y!");
    }

    public static void gN() {
        new gE(9).gV();
    }

    private void hg() {
        d d2 = a;
        if (lc != -1 && ld > 0) {
            int n2 = 0;
            C[] cArray = d2.C_arr_a();
            for (int i2 = 0; i2 < cArray.length && this.T(); ++i2) {
                C c2 = cArray[i2];
                if (c2 == null || c2.bh != -1 && c2.bi != 6) continue;
                c2.ae = (byte)(c2.a == 2 ? 120 : 34);
                d2.q(c2.bf, c2.bg, c2.ae);
                d2.ao(i2, -1);
                c2.bh = -1;
                d2.ao(i2, lc);
                if (++n2 >= ld) break;
            }
            this.ac(n2 > 0 ? "\u0110\u00e3 gieo h\u1ea1t xong!" : "C\u1ea7n ch\u1ee7 farm l\u00e0m \u0111\u1ea5t m\u1edbi c\u00f3 th\u1ec3 gieo h\u1ea1t!");
        }
    }

    @Override
    protected synchronized void eB() throws Exception {
        d d2;
        if (!(d2 = a).L()) {
            if (this.lf == -1) {
                fi.eL();
                return;
            }
            if (d2.w() != 53) {
                if (d2.w() != 25) {
                    long l2 = System.currentTimeMillis() - this.F;
                    if (d2.F() && l2 < 2000L) {
                        d2.f(2000L - l2);
                    }
                    if (d2.ae()) {
                        d2.f(3000L);
                    }
                    return;
                }
                this.hd();
                return;
            }
            if (d2.E()) {
                d2.eu();
            }
            try {
                switch (this.le) {
                    case 1: {
                        this.hf();
                        break;
                    }
                    case 3: {
                        this.hg();
                        break;
                    }
                    case 4: {
                        this.hh();
                        break;
                    }
                    case 7: {
                        this.hk();
                        break;
                    }
                    case 9: {
                        this.hl();
                        break;
                    }
                    case 12: {
                        this.hi();
                        break;
                    }
                    case 13: {
                        this.hj();
                        break;
                    }
                    case 14: {
                        this.hm();
                        break;
                    }
                    case 15: {
                        this.hn();
                        break;
                    }
                    default: {
                        this.he();
                        break;
                    }
                }
            }
            catch (Exception exception) {}
            fi.eL();
        }
    }

    private void bz(int n2) {
        d d2;
        int n3;
        if ((n3 = (d2 = a).U(n2)) < 99 && d2.H(n2)) {
            int n4 = 99 - n3;
            int n5 = d2.V(n2);
            if (n5 > 0) {
                if (d2.K() >= n5 * n4) {
                    int n6 = d2.aa();
                    d2.p(n2, n4, 1);
                    if (d2.e(n6, 5000L)) {
                        d2.f(500L);
                    }
                    return;
                }
            } else {
                int n7 = d2.W(n2);
                if (n7 > 0 && (d2.T() >= n7 * n4 || d2.M() >= n7 * n4)) {
                    int n8 = d2.aa();
                    d2.p(n2, n4, 2);
                    if (d2.e(n8, 5000L)) {
                        d2.f(500L);
                    }
                }
            }
        }
    }

    private void hi() {
        d d2 = a;
        int n2 = 0;
        C[] cArray = d2.C_arr_a();
        for (int i2 = 0; i2 < cArray.length && this.T(); ++i2) {
            C c2 = cArray[i2];
            if (!gE.a(c2) || !c2.G) continue;
            if (d2.U(124) <= 0) {
                this.bz(124);
            }
            if (!this.t(i2, 124)) continue;
            ++n2;
            d2.f(500L);
        }
        this.ac("\u0110\u00e3 di\u1ec7t " + n2 + " s\u00e2u!");
    }

    private static boolean a(C c2) {
        if (c2 != null && c2.bi < 5 && c2.bh != -1) {
            return true;
        }
        return false;
    }

    private void he() {
        d d2 = a;
        d2.J("\u0110ang ch\u0103m s\u00f3c. Xin h\u00e3y ch\u1edd...");
        C[] cArray = d2.C_arr_a();
        for (int i2 = 0; i2 < cArray.length && this.T(); ++i2) {
            C c2 = cArray[i2];
            if (!gE.a(c2)) continue;
            if (c2.ad > 0 && c2.ad < 100) {
                if (d2.U(111) <= 0) {
                    this.bz(111);
                }
                for (int i3 = 0; c2.ad < 100 && i3 < 10 && d2.V(); ++i3) {
                    if (!this.t(i2, 111)) {
                        if (!d2.V() || d2.U(111) > 0) break;
                        if (i2 > 0) {
                            --i2;
                        }
                        this.bz(111);
                        break;
                    }
                    d2.f(500L);
                }
            }
            if (c2.H) {
                if (d2.U(123) <= 0) {
                    this.bz(123);
                }
                if (this.t(i2, 123)) {
                    d2.f(500L);
                }
            }
            if (c2.G) {
                if (d2.U(124) <= 0) {
                    this.bz(124);
                }
                if (this.t(i2, 124)) {
                    d2.f(500L);
                }
            }
            if (c2.ae == 37 || c2.ae == 123) continue;
            this.b(c2);
            if (!this.t(i2, 100)) continue;
            d2.f(500L);
        }
        app.b[] bArray = d2.b_arr_a();
        for (int i4 = 0; i4 < bArray.length && this.T(); ++i4) {
            int n2;
            app.b b2 = bArray[i4];
            if (b2 == null) continue;
            if (b2.g < 100) {
                if (d2.U(122) <= 0) {
                    this.bz(122);
                }
                for (int i5 = 0; b2.g < 100 && i5 < 10 && d2.V(); ++i5) {
                    if (!this.u(b2.ag, 122)) {
                        if (!d2.V() || d2.U(122) > 0) break;
                        if (i4 > 0) {
                            --i4;
                        }
                        this.bz(122);
                        break;
                    }
                    d2.f(500L);
                }
            }
            String string = "";
            if (b2.var_boolean_b && (n2 = gE.T(b2.var_byte_c)) != -1) {
                if (d2.U(n2) <= 0) {
                    this.bz(n2);
                }
                if (this.u(b2.ag, n2)) {
                    string = string + "No b\u1ee5ng";
                    d2.f(500L);
                }
            }
            if (b2.var_boolean_arr_a[1]) {
                if (d2.U(120) <= 0) {
                    this.bz(120);
                }
                if (this.u(b2.ag, 120)) {
                    if (!string.equals("")) {
                        string = string + ", ";
                    }
                    string = string + "kh\u1ecfi c\u00fam";
                    d2.f(500L);
                }
            }
            if (b2.var_boolean_arr_a[0]) {
                if (d2.U(121) <= 0) {
                    this.bz(121);
                }
                if (this.u(b2.ag, 121)) {
                    if (!string.equals("")) {
                        string = string + ", ";
                    }
                    string = string + "kh\u1ecfi ti\u00eau ch\u1ea3y";
                    d2.f(500L);
                }
            }
            if (string.equals("")) continue;
            d2.a(b2, string);
        }
        this.ac("\u0110\u00e3 ch\u0103m s\u00f3c xong!");
    }

    private void hm() {
        d d2 = a;
        int n2 = 0;
        app.b[] bArray = d2.b_arr_a();
        for (int i2 = 0; i2 < bArray.length && this.T(); ++i2) {
            app.b b2 = bArray[i2];
            if (b2 == null || !b2.var_boolean_arr_a[1]) continue;
            ++n2;
            if (d2.U(120) <= 0) {
                this.bz(120);
            }
            if (!this.u(b2.ag, 120)) continue;
            d2.a(b2, "Kh\u1ecfi c\u00fam");
            d2.f(500L);
        }
        this.ac(n2 > 0 ? "\u0110\u00e3 ch\u1eefa b\u1ec7nh c\u00fam xong!" : "V\u1eadt nu\u00f4i kh\u00f4ng b\u1ecb c\u00fam!");
    }

    private boolean u(int n2, int n3) {
        d d2 = a;
        int n4 = d2.ab();
        d2.an(n2, n3);
        return d2.f(n4, 5000L);
    }

    public static void gW() {
        new gE(0).gV();
    }

    private void hf() {
        C c2;
        int n2;
        d d2 = a;
        d2.J("\u0110ang t\u01b0\u1edbi n\u01b0\u1edbc. Xin h\u00e3y ch\u1edd...");
        C[] cArray = d2.C_arr_a();
        for (n2 = 0; n2 < cArray.length; ++n2) {
            c2 = cArray[n2];
            if (!gE.a(c2)) continue;
            c2.ae = (byte)(c2.a == 2 ? 122 : 36);
            d2.q(c2.bf, c2.bg, c2.ae);
        }
        for (n2 = 0; n2 < cArray.length && this.T(); ++n2) {
            c2 = cArray[n2];
            if (!gE.a(c2)) continue;
            this.b(c2);
            if (!this.t(n2, 100)) continue;
            d2.f(500L);
        }
        this.ac("\u0110\u00e3 t\u01b0\u1edbi n\u01b0\u1edbc xong!");
    }

    public static void gL() {
        new gE(7).gV();
    }

    private void hh() {
        d d2 = a;
        int n2 = 0;
        C[] cArray = d2.C_arr_a();
        block0: for (int i2 = 0; i2 < cArray.length && this.T(); ++i2) {
            C c2 = cArray[i2];
            if (!gE.a(c2) || c2.ad <= 0 || c2.ad >= 100) continue;
            ++n2;
            if (d2.U(111) <= 0) {
                this.bz(111);
            }
            for (int i3 = 0; c2.ad < 100 && i3 < 10 && d2.V(); ++i3) {
                if (!this.t(i2, 111)) {
                    if (!d2.V() || d2.U(111) > 0) continue block0;
                    if (i2 > 0) {
                        --i2;
                    }
                    this.bz(111);
                    continue block0;
                }
                d2.f(500L);
            }
        }
        this.ac(n2 > 0 ? "\u0110\u00e3 b\u00f3n ph\u00e2n xong!" : "C\u00e2y tr\u1ed3ng kh\u00f4ng c\u1ea7n ph\u00e2n b\u00f3n!");
    }

    public static void gX() {
        new gE(12).gV();
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("B\u1ea1n ch\u1ec9 c\u00f3 th\u1ec3 mua t\u1ed1i \u0111a") || string.startsWith("B\u1ea1n \u0111\u00e3 mua v\u1eadt ph\u1ea9m th\u00e0nh c\u00f4ng")) {
            gw.m.fR();
            return true;
        }
        if (!string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 mua th\u00eam") && !string.equals("H\u1ed3 c\u00e1 \u0111\u00e3 \u0111\u1ea7y")) {
            return super.boolean_b(string);
        }
        gw.n.fR();
        return true;
    }

    public static void hb() {
        new gE(15).gV();
    }

    private void hk() {
        d d2 = a;
        int n2 = 0;
        app.b[] bArray = d2.b_arr_a();
        for (int i2 = 0; i2 < bArray.length && this.T(); ++i2) {
            app.b b2 = bArray[i2];
            if (b2 == null) continue;
            if (b2.var_boolean_b) {
                ++n2;
                int n3 = gE.T(b2.var_byte_c);
                if (n3 != -1) {
                    if (d2.U(n3) <= 0) {
                        this.bz(n3);
                    }
                    if (!this.u(b2.ag, n3)) continue;
                    d2.a(b2, "No b\u1ee5ng");
                    d2.f(500L);
                    continue;
                }
                d2.a(b2, "Ch\u01b0a h\u1ed7 tr\u1ee3");
                continue;
            }
            d2.a(b2, "Kh\u00f4ng \u0111\u00f3i");
        }
        this.ac(n2 > 0 ? "\u0110\u00e3 cho \u0103n xong!" : "V\u1eadt nu\u00f4i kh\u00f4ng \u0111\u00f3i!");
    }

    private void b(C c2) {
        c2.ae = (byte)(c2.a == 2 ? 123 : 37);
        c2.F = false;
        a.q(c2.bf, c2.bg, c2.ae);
    }

    private boolean T() {
        if (fi.b() == this) {
            return true;
        }
        return false;
    }

    public static interface a {
        public int M();

        public int w();

        public boolean af();

        public int y();

        public C[] C_arr_a();

        public void eu();

        public void am(int var1, int var2);

        public int ab();

        public void c(String var1, be var2);

        public boolean f(int var1, long var2);

        public df[] df_arr_a();

        public String v();

        public void ao(int var1, int var2);

        public app.b[] b_arr_a();

        public void a(app.b var1, String var2);

        public void hq();

        public void f(long var1);

        public boolean ag();

        public boolean F();

        public void e(Vector var1);

        public int aa();

        public boolean d(int var1, long var2);

        public void hp();

        public void ho();

        public int W(int var1);

        public void p(int var1, int var2, int var3);

        public void aK();

        public void q(int var1, int var2, int var3);

        public boolean V();

        public int K();

        public int T();

        public int Z();

        public boolean e(int var1, long var2);

        public boolean E();

        public boolean ae();

        public int V(int var1);

        public int S();

        public void K(String var1);

        public void d(String var1, be var2);

        public boolean c(int var1, long var2);

        public boolean H(int var1);

        public void bp(int var1);

        public boolean L();

        public void an(int var1, int var2);

        public void J(String var1);

        public int U(int var1);

        public int[] f();
    }

    static final class e
    extends G {
        private final int lh;
        e(String string, be be2, int n2) {
            super(string, be2);
            this.lh = n2;
        }

        static {
        }

        @Override
        public void b(Graphics graphics, int n2, int n3) {
            ez ez2;
            if ((ez2 = aG.var_ez_arr_a == null ? null : aG.ez_a(this.lh)) == null) {
                super.b(graphics, n2, n3);
                return;
            }
            ez2.o(graphics, 7, n2, n3, 3);
        }
    }

    static final class b
    implements be {
        private final int lg;

        b(int n2) {
            this.lg = n2;
        }

        static {
        }

        @Override
        public void aT() {
            lc = this.lg;
            ld = 0;
            a.c("Nh\u1eadp s\u1ed1 l\u01b0\u1ee3ng:", new f());
        }

    }

    static final class c
    implements be {
        c() {
        }

        @Override
        public void aT() {
            a.hq();
        }
    }

    public static final class d
    implements a {
        static {
        }

        @Override
        public int y() {
            return GameMidlet.l.ag;
        }

        @Override
        public boolean c(int n2, long l2) {
            long l3 = System.currentTimeMillis() + l2;
            int n3 = fH.a.H();
            while (this.w() != n2) {
                if (System.currentTimeMillis() >= l3 || fi.b() == null || fH.a.H() != n3) {
                    return false;
                }
                fU.f(100L);
            }
            return true;
        }

        @Override
        public int T() {
            return GameMidlet.l.var_int_arr_b[2];
        }

        @Override
        public void ao(int n2, int n3) {
            aK.a().e(aJ.co, n2, n3);
        }

        @Override
        public boolean V() {
            return en.a().o();
        }

        @Override
        public boolean af() {
            if (dj.W != null) {
                return true;
            }
            return false;
        }

        @Override
        public int Z() {
            return hh.y.H();
        }

        @Override
        public void aK() {
            A.a().aK();
        }

        @Override
        public int w() {
            return dk.dR;
        }

        @Override
        public void K(String string) {
            fL.K(string);
        }

        @Override
        public int S() {
            return aJ.co;
        }

        @Override
        public void ho() {
            if (dj.a().b != null) {
                dj.a().b.S();
            }
        }

        @Override
        public void hp() {
            dj.ci();
        }

        @Override
        public int W(int n2) {
            aH aH2;
            if ((aH2 = aJ.aH_a(n2)) == null) {
                return 0;
            }
            return aH2.cn;
        }

        @Override
        public boolean f(int n2, long l2) {
            return gw.n.b(n2, l2);
        }

        @Override
        public boolean d(int n2, long l2) {
            return hh.y.b(n2, l2);
        }

        @Override
        public void hq() {
            aJ.aJ_a().bq();
        }

        @Override
        public void eu() {
            fv.a.eu();
        }

        @Override
        public void a(app.b b2, String string) {
            if (b2 != null && string != null && !string.equals("")) {
                b2.var_D_a = null;
                b2.a(50, string, (byte)0);
            }
        }

        @Override
        public app.b[] b_arr_a() {
            Object[] objectArray = d.a(aJ.J);
            app.b[] bArray = new app.b[objectArray.length];
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                bArray[i2] = (app.b)objectArray[i2];
            }
            return bArray;
        }

        @Override
        public int aa() {
            return gw.m.H();
        }

        @Override
        public boolean e(int n2, long l2) {
            return gw.m.b(n2, l2);
        }

        @Override
        public int V(int n2) {
            aH aH2;
            if ((aH2 = aJ.aH_a(n2)) == null) {
                return 0;
            }
            return aH2.cm;
        }

        @Override
        public int K() {
            return GameMidlet.l.var_int_arr_b[0];
        }

        @Override
        public void am(int n2, int n3) {
            aK.a().f(aJ.co, n2, n3);
        }

        @Override
        public int U(int n2) {
            Object[] objectArray = d.a(aJ.B);
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                df df2 = (df)objectArray[i2];
                if (df2 == null || df2.V != n2) continue;
                return df2.l;
            }
            return 0;
        }

        @Override
        public String v() {
            if (fd.var_dd_a == null) {
                return "";
            }
            return fd.var_dd_a.java_lang_String_b();
        }

        @Override
        public C[] C_arr_a() {
            Object[] objectArray = d.a(aJ.D);
            C[] cArray = new C[objectArray.length];
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                cArray[i2] = (C)objectArray[i2];
            }
            return cArray;
        }

        @Override
        public void p(int n2, int n3, int n4) {
            aK.a().a((short)n2, (byte)n3, n4);
        }

        @Override
        public void bp(int n2) {
            aJ.aJ_a().c(n2, true);
        }

        @Override
        public void J(String string) {
            fL.J(string);
        }

        @Override
        public boolean E() {
            return fv.a.E();
        }

        static Object[] a(Vector vector) {
            if (vector == null) {
                return new Object[0];
            }
            Vector vector2 = vector;
            synchronized (vector2) {
                Object[] objectArray = new Object[vector.size()];
                vector.copyInto(objectArray);
                return objectArray;
            }
        }

        @Override
        public void q(int n2, int n3, int n4) {
            short[] sArray = dk.q;
            int n5 = n3 * dk.aB + n2;
            if (sArray != null && n5 >= 0 && n5 < sArray.length) {
                sArray[n5] = (short)n4;
            }
        }

        @Override
        public void f(long l2) {
            fU.f(l2);
        }

        @Override
        public boolean L() {
            return fv.a.L();
        }

        @Override
        public int[] f() {
            Object[] objectArray = d.a(dj.W);
            int[] nArray = new int[objectArray.length];
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                i i3 = (i)objectArray[i2];
                nArray[i2] = i3 == null ? -1 : i3.ag;
            }
            return nArray;
        }

        @Override
        public void d(String string, be be2) {
            fd.a(string, be2);
        }

        @Override
        public boolean ae() {
            return fE.t(25);
        }

        @Override
        public boolean F() {
            return fv.a.F();
        }

        @Override
        public void e(Vector vector) {
            aJ.e(vector);
        }

        @Override
        public int M() {
            return GameMidlet.l.K;
        }

        @Override
        public df[] df_arr_a() {
            Object[] objectArray = d.a(aJ.c());
            df[] dfArray = new df[objectArray.length];
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                dfArray[i2] = (df)objectArray[i2];
            }
            return dfArray;
        }

        @Override
        public void c(String string, be be2) {
            if (fd.var_dd_a != null) {
                fd.var_dd_a.a(string, be2, 1);
            }
        }

        @Override
        public int ab() {
            return gw.n.H();
        }

        @Override
        public boolean H(int n2) {
            if (aJ.aH_a(n2) != null) {
                return true;
            }
            return false;
        }

        @Override
        public void an(int n2, int n3) {
            aK.a().f(aJ.co, n2, n3);
        }

        @Override
        public boolean ag() {
            if (fd.var_dF_e == dj.a()) {
                return true;
            }
            return false;
        }
    }

    static final class f
    implements be {
        f() {
        }

        static {
        }

        @Override
        public void aT() {
            String string;
            if ((string = gE.f(a.v())).length() > 0) {
                try {
                    ld = Integer.parseInt(string);
                }
                catch (NumberFormatException numberFormatException) {
                    return;
                }
                if (ld > 0) {
                    fi.void_a(new gE(3));
                    return;
                }
            } else {
                ld = a.C_arr_a().length;
                fi.void_a(new gE(3));
            }
        }

    }
}

