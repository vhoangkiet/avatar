package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class gd
extends fh {
    private int iu;
    public volatile boolean cB;
    private int jN = 0;
    private volatile String fF = "";
    private static int[][] n;
    private static gd var_gd_a;
    private gh var_gh_a = new gh();
    private int jc;
    public volatile long ar;
    public volatile boolean cy;
    private static ge var_ge_a;
    private int jP;
    private volatile boolean cz;
    private int jO;
    private static int[][] o;
    private final fF var_gd$1_a = new fF(){
        @Override
        public boolean a(byte by2, int n2, byte by3, String string, short[] sArray, String[] stringArray) {
            if (n2 == 6) {
                gd.this.c(stringArray);
                if (fi.b() == gd.this) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override
        public void ac(int n2, int n3) {
            if (n2 == 25) {
                gd.this.ar = 0L;
                gd.this.cy = false;
            }
        }

        @Override
        public boolean g(String string) {
            gd.this.V(string);
            return false;
        }

    };
    private volatile boolean cx;
    public volatile boolean cA;

    static {
        var_ge_a = new ge();
        int[][] nArrayArray = new int[5][];
        int[] nArray = new int[3];
        nArray[0] = 28;
        nArray[1] = 0;
        nArray[2] = 0;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 28;
        nArray2[1] = 3;
        nArray2[2] = 0;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[3];
        nArray3[0] = 28;
        nArray3[1] = 3;
        nArray3[2] = 1;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[3];
        nArray4[0] = 28;
        nArray4[1] = 3;
        nArray4[2] = 2;
        nArrayArray[3] = nArray4;
        int[] nArray5 = new int[3];
        nArray5[0] = 28;
        nArray5[1] = 4;
        nArray5[2] = 1;
        nArrayArray[4] = nArray5;
        n = nArrayArray;
        int[][] nArrayArray2 = new int[13][];
        int[] nArray6 = new int[3];
        nArray6[0] = 28;
        nArray6[1] = 0;
        nArray6[2] = 1;
        nArrayArray2[0] = nArray6;
        int[] nArray7 = new int[3];
        nArray7[0] = 28;
        nArray7[1] = 15;
        nArray7[2] = 0;
        nArrayArray2[1] = nArray7;
        int[] nArray8 = new int[3];
        nArray8[0] = 28;
        nArray8[1] = 15;
        nArray8[2] = 1;
        nArrayArray2[2] = nArray8;
        int[] nArray9 = new int[3];
        nArray9[0] = 28;
        nArray9[1] = 15;
        nArray9[2] = 2;
        nArrayArray2[3] = nArray9;
        int[] nArray10 = new int[3];
        nArray10[0] = -1;
        nArray10[1] = 0;
        nArray10[2] = 0;
        nArrayArray2[4] = nArray10;
        int[] nArray11 = new int[3];
        nArray11[0] = 28;
        nArray11[1] = 16;
        nArray11[2] = 0;
        nArrayArray2[5] = nArray11;
        int[] nArray12 = new int[3];
        nArray12[0] = 28;
        nArray12[1] = 16;
        nArray12[2] = 1;
        nArrayArray2[6] = nArray12;
        int[] nArray13 = new int[3];
        nArray13[0] = 28;
        nArray13[1] = 16;
        nArray13[2] = 2;
        nArrayArray2[7] = nArray13;
        int[] nArray14 = new int[3];
        nArray14[0] = -1;
        nArray14[1] = 0;
        nArray14[2] = 0;
        nArrayArray2[8] = nArray14;
        int[] nArray15 = new int[3];
        nArray15[0] = 28;
        nArray15[1] = 17;
        nArray15[2] = 0;
        nArrayArray2[9] = nArray15;
        int[] nArray16 = new int[3];
        nArray16[0] = 28;
        nArray16[1] = 17;
        nArray16[2] = 1;
        nArrayArray2[10] = nArray16;
        int[] nArray17 = new int[3];
        nArray17[0] = 28;
        nArray17[1] = 17;
        nArray17[2] = 2;
        nArrayArray2[11] = nArray17;
        int[] nArray18 = new int[3];
        nArray18[0] = -1;
        nArray18[1] = 0;
        nArray18[2] = 0;
        nArrayArray2[12] = nArray18;
        o = nArrayArray2;
    }

    void a(fv fv2, gu gu2) {
        if (gm.k[4] && gg.k("luyenrong")) {
            if (this.jO == 0) {
                this.cx = false;
                fL.J("Luy\u1ec7n r\u1ed3ng");
            }
            if (this.cx) {
                gg.W("luyenrong");
                this.gd();
                return;
            }
            if (this.jO < o.length) {
                int n2 = this.jO;
                this.jO = n2 + 1;
                int[] nArray = o[n2];
                if (nArray[0] == -1) {
                    gu2.n(25, 5, 0);
                    gd.t(500L);
                    if (this.jO >= o.length) {
                        gg.W("luyenrong");
                        gd.t(1000L);
                        this.gd();
                        return;
                    }
                } else {
                    fv2.k(nArray[0], nArray[1], nArray[2]);
                    gd.t(1000L);
                }
                return;
            }
        }
        this.gd();
    }

    public void u(long l2) {
        long l3;
        long l4 = 1800000L;
        this.cy = false;
        if (!gk.O() && (l3 = gr.f()) > 0L && l3 < 1800000L) {
            l4 = l3 + 60000L;
            this.cy = true;
        }
        this.ar = l2 + l4;
    }

    void a(fv fv2) {
        if (gm.kc <= 0) {
            this.gd();
            return;
        }
        if (this.jO == 0) {
            this.jO = 1;
            fv2.k(43, 0, 0);
            gd.t(1000L);
            return;
        }
        if (this.jO == 1) {
            this.jO = 2;
            fv2.k(51, 0, 0);
            gd.t(1000L);
            return;
        }
        this.gd();
    }

    public void fZ() {
        this.cA = true;
        this.cB = true;
        this.jN = 0;
        this.iu = 0;
        this.jO = 0;
    }

    public static synchronized gd gd_a() {
        return var_gd_a;
    }

    void b(fv fv2) {
        if (gf.a.O() + 10 >= 20 && gf.a.P() + 2 >= 10) {
            fv2.k(46, 0, 0);
            gd.t(1000L);
        }
        this.gd();
    }

    public static void aD() {
        gm.U(gf.a.q());
        gp.dl();
        gd gd2 = new gd();
        Class<gd> clazz = gd.class;
        synchronized (gd.class) {
            var_gd_a = gd2;
            // ** MonitorExit[var1_1] (shouldn't be in output)
            app.fF.a(gd2.var_gd$1_a);
            var_ge_a = new ge();
            gq.fL();
            fi.void_a(gd2);
            gd2.fT();
            fL.J("B\u1eadt Auto: S\u1ef1 ki\u1ec7n");
            return;
        }
    }

    public void V(String string) {
        if (string != null && string.length() != 0) {
            this.fF = string;
            if (gk.O()) {
                gj.a(string, fv.a.w(), System.currentTimeMillis());
            }
            if (gn.h(string, "Luy\u1ec7n r\u1ed3ng th\u00e0nh c\u00f4ng")) {
                this.cx = true;
            }
            if (string.trim().equalsIgnoreCase("B\u1ea1n \u0111\u00e3 nh\u1eadn qu\u00e0 b\u00e1o danh ng\u00e0y h\u00f4m nay") && fv.a.w() == 25) {
                gg.W("diemdanhhangngay");
            }
            gk.Y(string);
        }
    }

    @Override
    public String toString() {
        return "Auto S\u1ef1 ki\u1ec7n";
    }

    @Override
    protected boolean boolean_u() {
        return true;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        gd.int_a(graphics, n2);
    }

    public void cZ() {
        fv fv2;
        if ((fv2 = fv.a).H()) {
            fv2.fj();
        }
        if (fv2.G()) {
            fv2.fi();
        }
        if (fv2.J()) {
            fv2.aN();
            long l2 = System.currentTimeMillis() + 10000L;
            while (fv2.J() && System.currentTimeMillis() < l2) {
                fU.f(200L);
            }
            gd.t(1000L);
        }
        if (fE.r(fv2.w()) && (fv2.x() == 2 || fv2.x() == 13)) {
            fv2.ff();
            gd.t(1000L);
        }
        gH.dn = false;
    }

    void gg() {
        fv fv2 = fv.a;
        gu gu2 = gu.a;
        this.eG();
        if (fv2.w() != 110) {
            int n2 = this.jP;
            this.jP = n2 + 1;
            if (n2 > 5) {
                this.gh();
                return;
            }
            gu2.ad();
            gd.t(1000L);
            return;
        }
        if (this.jO == 0) {
            this.jO = 1;
            this.jP = 0;
            gd.t(2000L);
            if (gm.k[0]) {
                gu2.bv(0);
                gd.t(1000L);
                return;
            }
        } else if (this.jO == 1) {
            this.jO = 2;
            if (gm.k[2]) {
                fv2.k(29, 1, 4);
                gd.t(50L);
                fv2.k(29, 2, 4);
                gd.t(1000L);
                return;
            }
        } else {
            if (this.jO == 2) {
                if (gm.k[1] && this.jP < 10) {
                    this.jP += 1;
                    fv2.k(31, 0, 0);
                    fv2.k(31, 1, 0);
                    gd.t(100L);
                    return;
                }
                this.gh();
                return;
            }
            this.gh();
        }
    }

    public void g(long l2) {
        if (!fi.boolean_a(this)) {
            gd.fS();
            return;
        }
        if (gk.O()) {
            if (this.ar > 0L && l2 >= this.ar) {
                this.ar = l2 + 1800000L;
                return;
            }
        } else if (gm.X() && gq.j(l2) && !this.cz) {
            gq.y(l2);
            if (!gj.h(l2)) {
                this.cz = true;
                this.cB = true;
                fi.c(this);
                return;
            }
        } else if (this.ar > 0L && l2 >= this.ar) {
            this.ar = 0L;
            this.cA = true;
            this.cB = true;
            fi.c(this);
        }
    }

    void gh() {
        this.jN = 3;
        this.jO = 0;
        this.jP = 0;
    }

    public static int int_a(Graphics graphics, int n2) {
        gd gd2;
        if ((gd2 = gd.gd_a()) == null) {
            return n2;
        }
        long l2 = System.currentTimeMillis();
        fz.a(graphics, "V\u1ec1 Farm: " + gd2.b(l2), n2);
        int n3 = n2 + 13;
        if (gm.X()) {
            fz.a(graphics, "T\u00ecm NPC: " + gq.g(l2), n3);
            n3 += 13;
        }
        fz.a(graphics, "Qu\u00e0 FARM: " + gj.d(l2), n3);
        fz.a(graphics, "Qu\u00e0 FISH: " + gj.e(l2) + (gj.i(l2) ? " (Xong)" : ""), n3 += 13);
        n3 += 13;
        if (gm.X()) {
            fz.a(graphics, "Qu\u00e0 NPC: " + gj.c(l2) + (gj.h(l2) ? " (Xong)" : ""), n3);
            n3 += 13;
        }
        if (gg.boolean_a("ddsk", l2)) {
            fz.a(graphics, "\u0110i\u1ec3m danh: \u0110\u00e3 th\u1ef1c hi\u1ec7n", n3);
        } else {
            fz.a(graphics, "Daily event reset sau: " + gq.f(gg.long_b("ddsk", l2)), n3);
        }
        return n3 + 20;
    }

    void a(gu gu2) {
        if (gm.k[1] && gg.k("muasua")) {
            fL.J("Mua s\u1eefa dinh d\u01b0\u1ee1ng");
            gu2.bw(0);
            gg.W("muasua");
            gd.t(1000L);
        }
        this.gd();
    }

    public static fh g() {
        return new a();
    }

    static /* synthetic */ int a(gd gd2) {
        return gd2.jc;
    }

    void c(fv fv2) {
        if (gg.k("diemdanhhangngay")) {
            fL.J("\u0110i\u1ec3m danh");
            fv2.k(43, 2, 0);
            gd.t(1000L);
        }
        this.gd();
    }

    void gf() {
        long l2;
        long l3 = l2 = this.ar > 0L ? this.ar : System.currentTimeMillis() + 1800000L;
        if (gm.ki == 1 && gj.i(System.currentTimeMillis())) {
            fh fh2 = hk.i();
            hk.hk_a().be = l2;
            fi.b(fh2);
            return;
        }
        gK gK2 = gK.gK_a();
        gK2.h();
        gK2.ap = l2;
        fi.b(gK2);
    }

    void gb() {
        gu gu2;
        if ((gu2 = gu.a).w() == 25) {
            this.ar = 0L;
            this.cy = false;
            this.jN = 1;
            this.iu = 0;
            this.jO = 0;
            this.jP = 0;
            var_ge_a = new ge();
            this.var_gh_a.h();
            this.eG();
            return;
        }
        if (gu2.Q()) {
            gd.t(3000L);
        }
    }

    @Override
    public void eE() {
        super.eE();
        this.jN = 0;
        this.iu = 0;
        this.jO = 0;
        this.jP = 0;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (this.var_gh_a.cD && string.startsWith("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 b\u00e1n") && string.indexOf("B\u1ea1n c\u00f2n l\u1ea1i") != -1) {
            gw.o.fR();
            return true;
        }
        return super.boolean_b(string);
    }

    @Override
    protected void eB() throws Exception {
        this.v();
        if (!fJ.L()) {
            if (this.a(300000L)) {
                fr.B("S\u1ef0 KI\u1ec6N 5 ph\u00fat kh\u00f4ng ti\u1ebfn tri\u1ec3n \u1edf b\u01b0\u1edbc " + this.jN + "/" + this.iu);
                gd.eI();
                return;
            }
            if (this.cB) {
                this.cB = false;
                this.cZ();
            }
            if (this.cz) {
                this.cz = false;
                this.cA = false;
                this.ga();
                return;
            }
            if (this.cA) {
                this.cA = false;
                this.jN = 0;
                this.iu = 0;
                this.jO = 0;
            }
            switch (this.jN) {
                case 0: {
                    this.gb();
                    return;
                }
                case 1: {
                    this.gc();
                    return;
                }
                case 2: {
                    if (!this.var_gh_a.boolean_a(gu.a, var_ge_a)) break;
                    this.jN = 3;
                    this.iu = 0;
                    this.jO = 0;
                    return;
                }
                case 4: {
                    this.gg();
                    return;
                }
                case 5: {
                    this.gi();
                    return;
                }
                case 3: {
                    this.ge();
                    return;
                }
                default: {
                    this.jN = 3;
                    this.iu = 2;
                }
            }
        }
    }

    public static void fS() {
        Class<gd> clazz = gd.class;
        synchronized (gd.class) {
            gd gd2 = var_gd_a;
            var_gd_a = null;
            // ** MonitorExit[var1] (shouldn't be in output)
            gq.fL();
            if (gd2 != null) {
                gd2.jc += 1;
                gd2.ar = 0L;
                app.fF.b(gd2.var_gd$1_a);
            }
            return;
        }
    }

    @Override
    protected boolean a(int n2, byte by2, String string) {
        if (this.var_gh_a.cD) {
            gw.r.fR();
            return true;
        }
        return super.a(n2, by2, string);
    }

    void gd() {
        this.iu += 1;
        this.jO = 0;
        this.jP = 0;
    }

    void ge() {
        long l2 = System.currentTimeMillis();
        this.eG();
        if (this.iu == 0) {
            this.iu = 1;
            if (gm.k[0] || gm.k[1] || gm.k[2]) {
                this.jN = 4;
                this.jO = 0;
                this.jP = 0;
                return;
            }
            gd.t(3000L);
            return;
        }
        if (this.iu == 1) {
            this.iu = 2;
            if (gm.fM.length() > 0 && gg.k("ddsk")) {
                this.jN = 5;
                this.jO = 0;
                this.jP = 0;
                return;
            }
        } else {
            if (gm.X()) {
                gq.x(l2);
            }
            this.u(l2);
            this.jN = 6;
            this.gf();
        }
    }

    void d(gu gu2) {
        if (gg.k("doinlsk")) {
            fL.J("\u0110\u1ed5i nguy\u00ean li\u1ec7u s\u1ef1 ki\u1ec7n");
            if (gm.kd > 0) {
                gu2.b(22, (byte)1, "" + gm.kd);
            }
            if (gm.ke > 0) {
                gu2.b(22, (byte)2, "" + gm.ke);
            }
            if (gm.kf > 0) {
                gu2.b(22, (byte)3, "" + gm.kf);
            }
            if (gm.kg > 0) {
                gu2.b(22, (byte)4, "" + gm.kg);
            }
            gg.W("doinlsk");
            gd.t(1000L);
        }
        this.gd();
    }

    public String b(long l2) {
        if (this.ar <= 0L) {
            return "\u0110ang v\u1ec1 Farm";
        }
        long l3 = this.ar - l2;
        if (l3 < 0L) {
            l3 = 0L;
        }
        return gq.f(l3) + (this.cy ? " (Thu ho\u1ea1ch)" : "");
    }

    public static boolean O() {
        Class<gd> clazz = gd.class;
        synchronized (gd.class) {
            gd gd2 = var_gd_a;
            // ** MonitorExit[var1] (shouldn't be in output)
            if (gd2 == null) {
                return false;
            }
            if (!fi.boolean_a(gd2)) {
                gd.fS();
                return false;
            }
            return true;
        }
    }

    public static void t(long l2) {
        fU.f(l2);
    }

    public void c(String[] stringArray) {
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                var_ge_a.n(stringArray[i2]);
            }
        }
    }

    void c(gu gu2) {
        if (gm.k[6] && gg.k("dotlo")) {
            fL.J("Ch\u00e2m l\u1eeda");
            gu2.n(35, 0, 0);
            gg.W("dotlo");
            gd.t(1000L);
        }
        this.gd();
    }

    void gi() {
        fv fv2 = fv.a;
        this.eG();
        if (fv2.w() != 0) {
            int n2 = this.jP;
            this.jP = n2 + 1;
            if (n2 > 5) {
                this.gh();
                return;
            }
            fE.t(0);
            gd.t(1000L);
            return;
        }
        String[] stringArray = gm.a(gm.fM, (char)47);
        if (this.jO == 0) {
            this.jO = 1;
            gd.t(10000L);
            return;
        }
        if (this.jO - 1 < stringArray.length) {
            int n3 = this.jO;
            this.jO = n3 + 1;
            String string = stringArray[n3 - 1].trim();
            if (string.length() > 0) {
                fv2.e(string);
                gd.t(1000L);
            }
            return;
        }
        gg.W("ddsk");
        this.gh();
    }

    @Override
    protected void eC() {
        gd.fS();
    }

    void gc() {
        fv fv2 = fv.a;
        gu gu2 = gu.a;
        this.eG();
        switch (this.iu) {
            case 0: {
                this.a(fv2);
                return;
            }
            case 1: {
                this.b(fv2);
                return;
            }
            case 2: {
                this.c(fv2);
                return;
            }
            case 3: {
                this.a(gu2);
                return;
            }
            case 4: {
                this.d(fv2);
                return;
            }
            case 5: {
                this.a(fv2, gu2);
                return;
            }
            case 6: {
                this.b(gu2);
                return;
            }
            case 7: {
                this.c(gu2);
                return;
            }
            case 8: {
                this.d(gu2);
                return;
            }
        }
        this.jN = 2;
        this.var_gh_a.h();
    }

    void d(fv fv2) {
        if (gm.k[3] && gg.k("aprong")) {
            if (this.jO == 0) {
                fL.J("\u1ea4p r\u1ed3ng");
            }
            if (this.jO < n.length) {
                int n2 = this.jO;
                this.jO = n2 + 1;
                int[] nArray = n[n2];
                fv2.k(nArray[0], nArray[1], nArray[2]);
                gd.t(1000L);
                return;
            }
            gg.W("aprong");
            gd.t(1000L);
        }
        this.gd();
    }

    void b(gu gu2) {
        if (gm.k[5] && gg.k("giaohang")) {
            if (this.jO == 0) {
                fL.J("Giao \u0111\u01a1n h\u00e0ng");
            }
            if (this.jO < 5) {
                int n2 = this.jO;
                this.jO = n2 + 1;
                gu2.n(37, n2, 0);
                gd.t(1000L);
                return;
            }
            gg.W("giaohang");
            gd.t(1000L);
        }
        this.gd();
    }

    void fT() {
        int n2 = this.jc += 1;
        new Thread(new Runnable(){
            private /* synthetic */ gd b;
            private /* synthetic */ int jw;
            {
                                this.jw = n2;
            }

            @Override
            public void run() {
                while (gd.a(this.b) == this.jw && gd.gd_a() == this.b) {
                    gd.this.g(System.currentTimeMillis());
                    fU.f(1000L);
                }
            }
        }, "AutoEventClock").start();
    }

    void ga() {
        this.jN = 6;
        fi.b(new gk(this));
    }

    static final class a
    extends fh {
        a() {
        }

        static {
        }

        @Override
        protected void eB() {
            gd gd2;
            if ((gd2 = gd.gd_a()) != null && fi.b() != null) {
                gd2.cA = true;
                gd2.cB = true;
                fi.c(gd2);
                return;
            }
            fi.eJ();
        }

        @Override
        public String toString() {
            return "V\u1ec1 ch\u0103m farm";
        }

    }
}

