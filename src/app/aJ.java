package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class aJ
extends dF {
    public static int cA;
    private G y;
    public static int cE;
    public static byte ay;
    private static Vector E;
    private int cC;
    private static G s;
    public static int cy;
    public String var_java_lang_String_r;
    public static h var_h_k;
    public static Vector B;
    private static G t;
    public static int cD;
    public static int cp;
    private int cr;
    public static aT var_aT_j;
    public static int co;
    public static boolean Y;
    private static G u;
    public static byte var_byte_L;
    public static aT var_aT_i;
    private static G var_G_r;
    private int cw;
    private static G w;
    private static G f_v;
    private long var_long_l;
    b var_b_a;
    private boolean ad;
    public static h var_h_l;
    public static byte ax;
    public static boolean ac;
    public static String f_f;
    public static Vector[] var_java_util_Vector_arr_a;
    private Vector N;
    public static boolean var_boolean_I;
    private boolean ab;
    public static Image o;
    private long var_long_m;
    private boolean O;
    private byte[] var_byte_arr_h;
    public static int cq;
    private boolean aa;
    public static boolean X;
    public static aT var_aT_k;
    public static Vector D;
    private static int cx;
    public static Image[] var_javax_microedition_lcdui_Image_arr_d;
    public static Image n;
    public Vector M;
    public static Vector J;
    private h var_h_m;
    public static aT var_aT_l;
    public static int cu;
    private static int cs;
    private long var_long_k;
    private static final byte[][] var_byte_arr_arr_d;
    public static Vector F;
    public static int cz;
    public static h var_h_j;
    private Vector var_java_util_Vector_L;
    public static aT var_aT_m;
    public static Vector G;
    public static Vector var_java_util_Vector_I;
    public static h var_h_i;
    public h[] c;
    public static int cv;
    public static Vector H;
    public static short ah;
    public static eq var_eq_a;
    private int aV;
    public static byte az;
    private Vector K;
    private G x;
    public static aJ var_aJ_a;
    private static int ct;
    public static int cB;
    public static Image p;
    public static aT var_aT_h;
    private boolean Z;
    public static byte g;
    private byte[] var_byte_arr_i;
    public aJ() {
        byte[] byArray = new byte[5];
        byArray[0] = 33;
        byArray[1] = 34;
        byArray[2] = 35;
        byArray[3] = 36;
        byArray[4] = 37;
        this.var_byte_arr_h = byArray;
        byte[] byArray2 = new byte[5];
        byArray2[0] = 33;
        byArray2[1] = 120;
        byArray2[2] = 121;
        byArray2[3] = 122;
        byArray2[4] = 123;
        this.var_byte_arr_i = byArray2;
        this.var_java_util_Vector_L = new Vector();
        this.M = new Vector();
        this.Z = false;
        this.aa = false;
        this.var_long_m = -1L;
        this.N = new Vector();
        this.ab = false;
        this.aV = 0;
        this.ad = true;
        this.cC = 0;
        aJ.var_java_util_Vector_arr_a[0] = new Vector();
        aJ.var_java_util_Vector_arr_a[1] = new Vector();
        this.o();
        aL.i(et.bv);
        o = aL.a("coin");
        var_aT_m = aT.a("iB", 9 * app.g.D, 13 * app.g.D);
        aL.h();
        this.bh();
        aJ.bf();
        f_v = new G(et.dr, 8);
        w = new G(et.cw, 9);
        this.x = new G(et.cw, 16, this);
        this.y = new G(et.ae, 18, this);
    }

    static {
        E = new Vector();
        B = new Vector();
        F = new Vector();
        J = new Vector();
        var_java_util_Vector_arr_a = new Vector[2];
        X = false;
        Y = false;
        var_byte_L = (byte)-1;
        cs = 12;
        ct = 4;
        cu = -1;
        cv = -1;
        cx = 0;
        byte[][] byArrayArray = new byte[5][];
        byte[] byArray = new byte[10];
        byArray[0] = 0;
        byArray[1] = 0;
        byArray[2] = 0;
        byArray[3] = 0;
        byArray[4] = 0;
        byArray[5] = 1;
        byArray[6] = 1;
        byArray[7] = 1;
        byArray[8] = 1;
        byArray[9] = 1;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[10];
        byArray2[0] = 2;
        byArray2[1] = 2;
        byArray2[2] = 2;
        byArray2[3] = 2;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = 3;
        byArray2[7] = 3;
        byArray2[8] = 3;
        byArray2[9] = 3;
        byArrayArray[1] = byArray2;
        byte[] byArray3 = new byte[10];
        byArray3[0] = 4;
        byArray3[1] = 4;
        byArray3[2] = 4;
        byArray3[3] = 4;
        byArray3[4] = 4;
        byArray3[5] = 5;
        byArray3[6] = 5;
        byArray3[7] = 5;
        byArray3[8] = 5;
        byArray3[9] = 5;
        byArrayArray[2] = byArray3;
        byte[] byArray4 = new byte[10];
        byArray4[0] = 6;
        byArray4[1] = 6;
        byArray4[2] = 6;
        byArray4[3] = 6;
        byArray4[4] = 6;
        byArray4[5] = 7;
        byArray4[6] = 7;
        byArray4[7] = 7;
        byArray4[8] = 7;
        byArray4[9] = 7;
        byArrayArray[3] = byArray4;
        byte[] byArray5 = new byte[10];
        byArray5[0] = 8;
        byArray5[1] = 8;
        byArray5[2] = 8;
        byArray5[3] = 8;
        byArray5[4] = 8;
        byArray5[5] = 9;
        byArray5[6] = 9;
        byArray5[7] = 9;
        byArray5[8] = 9;
        byArray5[9] = 9;
        byArrayArray[4] = byArray5;
        var_byte_arr_arr_d = byArrayArray;
        cy = -1;
        var_boolean_I = false;
        ac = false;
        cz = -1;
        cA = -1;
        ah = (short)0;
    }

    public final void bt() {
        app.B.J = (short)-1;
        app.ay.J = (short)-1;
        this.K = null;
        ((g)this).c = null;
        dP.a().N(25, 0);
    }

    private static void a(b b2) {
        aK.a().v(co, b2.ag);
    }

    private static h a(Vector vector, int n2) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            h h2 = (h)vector.elementAt(i2);
            if (h2.J != n2) continue;
            return h2;
        }
        return null;
    }

    public static df df_c(int n2) {
        for (int i2 = 0; i2 < G.size(); ++i2) {
            df df2 = (df)G.elementAt(i2);
            if (df2.V != n2) continue;
            return df2;
        }
        return null;
    }

    static void a(aJ aJ2) {
        aJ2.bo();
    }

    private void bl() {
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            for (int i3 = 0; i3 < cs; ++i3) {
                int n2 = this.c[i2].H + i3 / ct;
                int n3 = this.c[i2].I + i3 % ct;
                if (i2 * cs + i3 < D.size()) {
                    app.dk.a(n2, n3, (byte)51);
                    C c2 = (C)D.elementAt(i2 * cs + i3);
                    ((C)D.elementAt(i2 * cs + i3)).L = (short)(i2 * cs + i3);
                    c2.bf = n2;
                    c2.bg = n3;
                    ((dE)c2).H = n2 * app.dk.C + app.dk.C / 2;
                    ((dE)c2).I = n3 * app.dk.C + 18;
                    this.C(i2 * cs + i3);
                    dk.X.addElement(c2);
                    continue;
                }
                if (i2 * cs + i3 == D.size()) {
                    dk.X.addElement(new es(-3, n2 * app.dk.C + 20, n3 * app.dk.C + 20, n.getWidth()));
                    app.dk.a(n2, n3, (byte)51);
                    dk.a(dk.X);
                }
                if (dk.q[n3 * dk.aB + n2] == this.var_byte_arr_h[0]) {
                    dk.a(dk.X);
                    return;
                }
                if (n2 != this.c[i2].H || n3 != this.c[i2].I) continue;
                dk.q[n3 * dk.aB + n2] = 4;
            }
        }
        dk.a(dk.X);
    }

    public static void bs() {
        if (dk.dR == 24 || dk.dR == 53) {
            fd.var_ds_a = null;
            fd.b(et.cs, 54, null);
        }
    }

    private void a(be be2) {
        if (var_byte_L != -1) {
            this.var_java_util_Vector_L.addElement(be2);
            return;
        }
        be2.aT();
    }

    private void y() {
        int n2;
        for (n2 = 0; n2 < dk.X.size(); ++n2) {
            if (((es)dk.X.elementAt((int)n2)).fc != -2) continue;
            dk.X.removeElementAt(n2);
            if (n2 <= 0) continue;
            --n2;
        }
        this.var_long_m = -1L;
        n2 = -1;
        if (this.var_h_m != null) {
            int n3;
            int n4 = this.var_h_m.I;
            n2 = this.var_h_m.H;
            int n5 = D.size();
            int n6 = 0;
            while (true) {
                if (n6 >= n5) {
                    n3 = -1;
                    break;
                }
                C c2 = (C)D.elementAt(n6);
                if (c2.bf == n2 && c2.bg == n4) {
                    n3 = n6;
                    break;
                }
                ++n6;
            }
            n2 = n3;
        }
        if (n2 == -1) {
            var_byte_L = (byte)-1;
            ((n)GameMidlet.l).L = (byte)0;
            GameMidlet.l.P = 0;
            this.bm();
            return;
        }
        if (cu == -1) {
            C c3 = (C)D.elementAt(n2);
            switch (var_byte_L) {
                case 0: {
                    this.a(c3, 1);
                    c3.bi = 0;
                    dk.q[c3.bg * dk.aB + c3.bf] = c3.ae;
                    if (c3.bh != -1) {
                        aK.a().e(co, n2, -1);
                    }
                    c3.bh = -1;
                    if (!fd.bQ) break;
                    eB.el();
                    break;
                }
                case 1: {
                    this.a(c3, 4);
                    c3.F = false;
                    dk.q[c3.bg * dk.aB + c3.bf] = c3.ae;
                    aK.a().f(co, n2, 100);
                }
            }
        }
        cu = -1;
        this.var_h_m = null;
        var_byte_L = (byte)-1;
        GameMidlet.l.P = 0;
        ((n)GameMidlet.l).L = (byte)0;
        this.bm();
    }

    public final void a(byte by2, String string) {
        fd.a(string, new ck(this, by2));
    }

    @Override
    public final void o() {
        var_G_r = new G(et.aP, 0);
        s = new G(et.ad, 7);
        t = new G(null, 2);
        u = new G(null, 3);
        ((g)this).a = s;
    }

    public static void bf() {
        if (var_aT_l == null) {
            aL.i(et.bv);
            n = aL.a("buyLand");
            var_aT_l = aT.a("cut", 24 * app.g.D, 24 * app.g.D);
            var_aT_h = aT.a("vp", 16 * app.g.D, 16 * app.g.D);
            Image[] imageArray = new Image[2];
            var_javax_microedition_lcdui_Image_arr_d = imageArray;
            imageArray[0] = aL.a("w");
            aJ.var_javax_microedition_lcdui_Image_arr_d[1] = aL.a("g");
            var_aT_i = aT.a("wg", 13 * app.g.D, 9 * app.g.D);
            var_aT_j = aT.a("m", 27 * app.g.D, 17 * app.g.D);
            var_aT_k = aT.a("tc", 13 * app.g.D, 13 * app.g.D);
            p = aL.a("focus");
            aL.h();
        }
    }

    @Override
    public final void b(Graphics graphics) {
        fd.var_dk_a.w(graphics);
        fd.var_dk_a.y(graphics);
        if (cv >= 0) {
            if (this.aV >= 8) {
                this.aV = 0;
            }
            C c2 = (C)D.elementAt(cv);
            graphics.drawImage(dp.var_javax_microedition_lcdui_Image_v, ((dE)c2).H * app.g.D, (((dE)c2).I - 24 + this.aV / 2) * app.g.D, 3);
            this.aV += 1;
        } else if (fd.ii == 0 && var_h_i != null && aJ.var_h_i.H != -1 && dk.dR != 25) {
            if (this.aV >= 8) {
                this.aV = 0;
            }
            graphics.drawImage(dp.var_javax_microedition_lcdui_Image_v, (aJ.var_h_i.H * app.dk.C + app.dk.C / 2) * app.g.D, (aJ.var_h_i.I * app.dk.C - 4 + this.aV / 2) * app.g.D, 3);
            this.aV += 1;
        }
        if (dk.dR != 25) {
            fd.d.a(graphics, this.var_java_lang_String_r, (aJ.var_h_j.H + 26) * app.g.D, (aJ.var_h_j.I - 14) * app.g.D + (app.g.D - 1) * 7, 2);
        }
        fd.N(graphics);
        dk.v(graphics);
        fz.paint(graphics);
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        if (fd.var_eB_b == null || !eB.bE) {
            super.paint(graphics);
        }
        fd.L(graphics);
    }

    private void bi() {
        Vector<X> vector = new Vector<X>();
        for (int i2 = 0; i2 < E.size(); ++i2) {
            df df2 = (df)E.elementAt(i2);
            if (aG.ez_a((int)df2.V) == null) continue;
            vector.addElement(new X(this, df2.var_java_lang_String_a + "(" + df2.l + ")", 7, i2, df2));
        }
        aJ.e(vector);
    }

    protected final void a(df df2, int n2) {
        int n3 = ((n)GameMidlet.l).N == 0 ? 1 : -1;
        int n4 = var_java_util_Vector_arr_a[n2].size();
        if (df2.l - n4 <= 0) {
            fd.w(et.ct);
            return;
        }
        for (int i2 = 0; i2 < 3 && i2 < df2.l - n4; ++i2) {
            int n5;
            dZ dZ2 = new dZ(GameMidlet.l.H, ((dE)GameMidlet.l).I - 40);
            aH aH2 = aJ.aH_a(df2.V);
            dZ2.J = df2.V;
            dZ dZ3 = dZ2;
            dZ3.C = dZ3.aF = 2;
            dZ2.aC = -(4 + v.g(3));
            dZ2.am = n3 * (2 + v.g(3));
            dZ2.gc = ((dE)GameMidlet.l).I - 20 + v.g(4) * 5;
            if (aH2.i == 4 && dk.q[n5 = dk.e(GameMidlet.l.H, ((dE)GameMidlet.l).I + 23)] == 14) {
                dZ2.gc = 50 + v.g(50);
                dZ2.am = n3 * v.g(3);
            }
            dZ2.a = new dY(this, dZ2);
            var_java_util_Vector_arr_a[n2].addElement(dZ2);
            dk.Z.addElement(dZ2);
        }
    }

    private void a(aH aH2, short s2, b b2) {
        this.a(new cv(this, aH2, s2, b2));
    }

    public static void a(int n2, int n3, C c2, b b2) {
        if (dk.dR != 25 && n2 != n3) {
            int n4;
            int n5;
            String string = "";
            if (n3 - n2 > 0) {
                string = string + "+";
            }
            if (c2 != null) {
                n5 = c2.bf * app.dk.C + app.dk.C / 2;
                n4 = c2.bg * app.dk.C - app.dk.C / 2;
            } else {
                n5 = b2.H;
                n4 = ((dE)b2).I - 30;
            }
            fd.a(string + (n3 - n2), n5, n4, -1, 0, -1);
        }
    }

    public static void bp() {
        Vector<h> vector = new Vector<h>();
        for (int i2 = 0; i2 < J.size(); ++i2) {
            int n2;
            b b2 = (b)J.elementAt(i2);
            d d2 = aG.d_a((int)b2.var_byte_c);
            if (b2 instanceof c) {
                n2 = 0;
                for (int i3 = 0; i3 < vector.size(); ++i3) {
                    h h2 = (h)vector.elementAt(i3);
                    if (h2.J != b2.var_byte_c) continue;
                    ((c)b2).j = h2.H;
                    n2 = 1;
                    break;
                }
                if (n2 == 0) {
                    ((c)b2).j = b2.ag;
                    vector.addElement(new h(b2.ag, 0, b2.var_byte_c));
                }
            }
            if ((n2 = d2.k * 60 / 3) > 0) {
                b2.var_int_d = b2.f / n2;
            }
            if (b2.var_int_d > 2) {
                b2.var_int_d = 2;
            }
            if (b2.f != -1 && d2.h != 3) continue;
            b2.var_int_d = 0;
        }
    }

    private void bj() {
        int n2;
        if ((n2 = this.int_c(aJ.var_h_i.H, aJ.var_h_i.I)) - D.size() == 0) {
            fd.ev();
            aK.a().G(co);
            return;
        }
        if (n2 >= 0 && n2 < D.size()) {
            C c2 = (C)D.elementAt(n2);
            if (c2.bi == 5) {
                this.bk();
                return;
            }
            if (c2.bh == -1 && (c2.a == 1 && c2.ae == this.var_byte_arr_h[1] || c2.a == 2 && c2.ae == this.var_byte_arr_i[1])) {
                aJ aJ2 = this;
                if (E.size() != 0) {
                    if (var_byte_L == -1) {
                        Vector<G> vector = new Vector<G>();
                        int n3 = this.int_c(aJ.var_h_i.H, aJ.var_h_i.I);
                        C c3 = (C)D.elementAt(n3);
                        C c4 = null;
                        if (n3 > 0) {
                            c4 = (C)D.elementAt(n3 - 1);
                        }
                        for (int i2 = 0; i2 < E.size(); ++i2) {
                            df df2 = (df)E.elementAt(i2);
                            if (aG.ez_a((int)df2.V) == null) continue;
                            vector.addElement(new eH(aJ2, df2.var_java_lang_String_a + "(" + df2.l + ")", 5, i2, df2));
                        }
                        if (co == GameMidlet.l.ag && (c3.a == 1 && n3 == 0 || n3 > 0 && c3.a < c4.a)) {
                            vector.addElement(new eI(aJ2, et.ah, 11));
                        }
                        aJ.e(vector);
                    }
                    return;
                }
                fd.w(et.es);
                return;
            }
            this.a(c2);
        }
    }

    public final void c(int n2, boolean bl2) {
        this.ad = bl2;
        aK.a().F(n2);
    }

    private static void a(int n2, h h2, byte by2, int n3, Vector vector) {
        int n4 = 0;
        for (int i2 = 0; i2 < J.size(); ++i2) {
            int n5;
            b b2 = (b)J.elementAt(i2);
            d d2 = aG.d_a((int)b2.var_byte_c);
            if (d2.h != n2 || d2.var_short_c == -1) continue;
            int n6 = 0;
            for (n5 = 0; n5 < vector.size(); ++n5) {
                if (((h)vector.elementAt((int)n5)).J != b2.var_byte_c) continue;
                n6 = 1;
                break;
            }
            if (n6 != 0) continue;
            n5 = h2.H + n4 * 24;
            vector.addElement(new h(n5, h2.I, b2.var_byte_c));
            int n7 = dk.e(n5, h2.I);
            dk.r[n7] = by2;
            dk.g(n3, n5, h2.I);
            ++n4;
        }
    }

    private int int_c(int n2, int n3) {
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            for (int i3 = 0; i3 < cs; ++i3) {
                int n4 = this.c[i2].H + i3 / ct;
                int n5 = this.c[i2].I + i3 % ct;
                if (n2 != n4 || n3 != n5) continue;
                return i2 * cs + i3;
            }
        }
        return -1;
    }

    public static df b(int n2) {
        for (int i2 = 0; i2 < F.size(); ++i2) {
            df df2 = (df)F.elementAt(i2);
            if (df2.V != n2) continue;
            return df2;
        }
        return null;
    }

    public static void a(int n2, int n3, byte by2, String string, int n4, int n5, int n6) {
        if (n2 == co) {
            System.out.println("onOpenLand: " + n3 + "    " + by2);
            GameMidlet.l.a(n4, n5, n6);
            fd.w(string);
        }
    }

    public static boolean a(short s2, int n2) {
        if (df.a(B, s2) == null) {
            return false;
        }
        aK.a().f(co, n2, s2);
        return false;
    }

    public final void D(int n2) {
        C c2 = (C)D.elementAt(n2);
        this.a(c2, 1);
        c2.bi = 0;
        dk.q[c2.bg * dk.aB + c2.bf] = c2.ae;
        if (c2.bh != -1) {
            aK.a().e(co, n2, -1);
        }
        c2.bh = -1;
    }

    public final void o(int n2, int n3) {
        df df2;
        if ((dk.dR == 24 || dk.dR == 53) && (df2 = df.a(E, n3)) != null) {
            C c2 = (C)D.elementAt(n2);
            ((C)D.elementAt(n2)).bh = n3;
            this.a(c2, 4);
            dk.q[c2.bg * dk.aB + c2.bf] = c2.ae;
            c2.bi = 0;
            c2.H = false;
            c2.G = false;
            c2.K = (short)0;
            c2.g = 0L;
            c2.ad = (byte)100;
            c2.ac = (byte)0;
            df2.l -= 1;
            if (df2.l <= 0) {
                E.removeElement(df2);
            }
        }
    }

    private void a(byte by2, int n2) {
        cu = n2;
        var_byte_L = by2;
        GameMidlet.l.P = -1;
        GameMidlet.l.L = -1;
        GameMidlet.l.M = -1;
        this.var_h_m = var_byte_L == 4 ? new h(dk.var_dE_a.H / app.dk.C, dk.var_dE_a.I / app.dk.C) : new h(aJ.var_h_i.H, aJ.var_h_i.I);
        GameMidlet.l.aj = this.var_h_m.I * app.dk.C + app.dk.C / 2;
        GameMidlet.l.ai = this.var_h_m.H * app.dk.C;
        if (((n)GameMidlet.l).N == app.n.M) {
            GameMidlet.l.ai += app.dk.C;
        }
    }

    static void a(aJ aJ2, C c2) {
        if (c2.bh != -1 && c2.bi < 6) {
            fd.d(et.cg, 53);
            return;
        }
        aJ2.a((byte)0, -1);
        fd.eu();
    }

    public final void a(d d2) {
        fd.a(d2.var_int_arr_a[0], d2.var_int_arr_a[1], new bk(this, d2), new bj(this, d2), null);
    }

    static void a(aJ aJ2, byte by2, int n2) {
        aJ2.a(by2, n2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void p() {
        h var2_1 = null;
        C var1_9 = null;
        int var3_10 = 0;
        block45: {
            block47: {
                block51: {
                    block50: {
                        block49: {
                            block48: {
                                block46: {
                                    block39: {
                                        block40: {
                                            block43: {
                                                block41: {
                                                    block44: {
                                                        block42: {
                                                            if (!this.O || GameMidlet.l.L != 0 || GameMidlet.l.P != 0 || GameMidlet.l.H != GameMidlet.l.ai || GameMidlet.l.I != GameMidlet.l.aj) break block39;
                                                            this.O = false;
                                                            GameMidlet.l.N = (byte)0;
                                                            this.bn();
                                                            if (aJ.var_byte_L != -1) break block39;
                                                            if (aJ.cy == -1) break block40;
                                                            if (this.N.size() <= 0 || aJ.cy == -1) break block39;
                                                            var2_1 = (h)this.N.elementAt(0);
                                                            var1_9 = (C)aJ.D.elementAt(var2_1.J);
                                                            ((C)aJ.D.elementAt(var2_1.J)).I = false;
                                                            aJ.var_h_i.H = ((dE)var1_9).H / app.dk.C;
                                                            aJ.var_h_i.I = ((dE)var1_9).I / app.dk.C;
                                                            if (!this.aa) break block41;
                                                            if (var1_9.bi != 5) break block42;
                                                            this.bk();
                                                            this.bo();
                                                            break block43;
                                                        }
                                                        var3_10 = 0;
                                                        if (var1_9.bh != -1 && var1_9.bi < 6 && var1_9.ae == 36) {
                                                            this.a(new cu(this, var1_9));
                                                            var3_10 = 1;
                                                        }
                                                        if (var1_9.bh == -1 || var1_9.bi >= 6) break block44;
                                                        if (var2_1.J >= aJ.D.size()) break block39;
                                                        if (var1_9.G && this.g(var2_1.J, 7)) {
                                                            var3_10 = 1;
                                                        }
                                                        if (var1_9.H && this.g(var2_1.J, 3)) {
                                                            var3_10 = 1;
                                                        }
                                                        if (var1_9.ad < 80) {
                                                            int var4_11 = 0;
                                                            for (int var5_12 = 0; var5_12 < aJ.B.size(); ++var5_12) {
                                                                aH var6_15 = aJ.aH_a(((df)aJ.B.elementAt((int)var5_12)).V);
                                                                if (var6_15.L != 2 || var6_15.V != 111 && var6_15.V != 112) continue;
                                                                var4_11 = 1;
                                                                aK.a().f(aJ.co, var2_1.J, var6_15.V);
                                                                break;
                                                            }
                                                            if (var4_11 == 0) {
                                                                fd.w(et.ez);
                                                            }
                                                        }
                                                    }
                                                    if (var3_10 == 0) {
                                                        this.bo();
                                                    }
                                                    break block43;
                                                }
                                                if (var1_9.bi == 5) {
                                                    this.bk();
                                                    this.bo();
                                                } else {
                                                    this.a(new ct(this, var1_9));
                                                    this.a(new cI(this, var2_1));
                                                }
                                            }
                                            this.N.removeElement(var2_1);
                                            break block39;
                                        }
                                        aJ.cy = -1;
                                        this.bj();
                                    }
                                    if (aJ.cv == -1) break block45;
                                    if (!fd.k(2)) break block46;
                                    fd.i[2] = false;
                                    int var2_2 = aJ.cv;
                                    if (var2_2 % 12 % 4 != 0) {
                                        --var2_2;
                                    }
                                    if (var2_2 >= 0) {
                                        aJ.cv = var2_2;
                                    }
                                    break block47;
                                }
                                if (!fd.k(4)) break block48;
                                fd.i[4] = false;
                                int var2_3 = aJ.cv;
                                if ((var2_3 -= 4) >= 0) {
                                    aJ.cv = var2_3;
                                }
                                break block47;
                            }
                            if (!fd.k(6)) break block49;
                            fd.i[6] = false;
                            int var2_4 = aJ.cv;
                            if ((var2_4 += 4) < aJ.D.size()) {
                                aJ.cv = var2_4;
                            }
                            break block47;
                        }
                        if (!fd.k(8)) break block50;
                        fd.i[8] = false;
                        int var2_5 = aJ.cv;
                        if (var2_5 % 12 % 4 != 3) {
                            ++var2_5;
                        }
                        if (var2_5 < aJ.D.size()) {
                            aJ.cv = var2_5;
                        }
                        break block47;
                    }
                    if (!fd.k(5)) break block47;
                    int var2_6 = app.dk.C;
                    var1_9 = (C)aJ.D.elementAt(aJ.cv);
                    if (var1_9.bh == -1 || var1_9.bi >= 6) break block51;
                    if (!this.aa) {
                        fd.w(et.ew);
                        break block47;
                    }
                    if (!var1_9.I) {
                        this.N.addElement(new h(((dE)var1_9).H / var2_6, ((dE)var1_9).I / var2_6, aJ.cv));
                    }
                    var1_9.I = true;
                    this.bo();
                    break block47;
                }
                if (!this.aa) {
                    if (!var1_9.I) {
                        this.N.addElement(new h(((dE)var1_9).H / app.dk.C, ((dE)var1_9).I / app.dk.C, aJ.cv));
                    }
                    var1_9.I = true;
                    this.bo();
                } else {
                    fd.w(et.ew);
                }
            }
            if (fd.ii == 0) {
                var1_9 = (C)aJ.D.elementAt(aJ.cv);
                f.a().a(((dE)var1_9).H, ((dE)var1_9).I);
            }
        }
        int var2_7;
                int var4_11;
        if (fd.aj && (var3_10 = fd.hY + f.a().s) / (var4_11 = app.dk.C * app.g.D) * dk.aB + (var2_7 = fd.hX + f.a().r) / var4_11 >= 0 && var3_10 / var4_11 * dk.aB + var2_7 / var4_11 <= dk.r.length && dk.r[var3_10 / var4_11 * dk.aB + var2_7 / var4_11] == 51) {
            this.ab = true;
            aJ.var_boolean_I = true;
            var4_11 = this.int_c(var2_7 / var4_11, var3_10 / var4_11);
            C var5_13 = (C)aJ.D.elementAt(var4_11);
            aJ.var_h_i.H = ((dE)var5_13).H / app.dk.C;
            aJ.var_h_i.I = ((dE)var5_13).I / app.dk.C;
        }
        if (this.ab && fd.bJ) {
            this.ab = false;
            aJ.var_boolean_I = false;
            int var2_8 = fd.hX + f.a().r;
            var3_10 = fd.hY + f.a().s;
            var4_11 = app.dk.C * app.g.D;
            if (!this.Z && this.b != null && aJ.var_h_i != null && var2_8 / var4_11 == aJ.var_h_i.H && var3_10 / var4_11 == aJ.var_h_i.I) {
                this.b.aT();
            } else if (var3_10 / var4_11 * dk.aB + var2_8 / var4_11 >= 0 && var3_10 / var4_11 * dk.aB + var2_8 / var4_11 <= dk.r.length && dk.r[var3_10 / var4_11 * dk.aB + var2_8 / var4_11] == 51) {
                var4_11 = this.int_c(var2_8 / var4_11, var3_10 / var4_11);
                C var5_14 = (C)aJ.D.elementAt(var4_11);
                aJ.var_h_i.H = ((dE)var5_14).H / app.dk.C;
                aJ.var_h_i.I = ((dE)var5_14).I / app.dk.C;
                if (this.Z && var4_11 >= 0 && var4_11 < aJ.D.size()) {
                    aJ.cv = var4_11;
                    if (var5_14.bh != -1 && var5_14.bi != 5 && var5_14.bi < 6) {
                        fd.bJ = false;
                        if (this.aa) {
                            if (!var5_14.I) {
                                this.N.addElement(new h(var2_8 / app.dk.C, var3_10 / app.dk.C, var4_11));
                            }
                            var5_14.I = true;
                            this.bo();
                        } else if (var5_14.bi != 5) {
                            fd.w(et.ey);
                        }
                    } else {
                        fd.bJ = false;
                        if (this.aa && var5_14.bi != 5) {
                            fd.w(et.ex);
                        } else {
                            if (!var5_14.I) {
                                this.N.addElement(new h(var2_8 / app.dk.C, var3_10 / app.dk.C, var4_11));
                            }
                            var5_14.I = true;
                            this.bo();
                        }
                    }
                } else {
                    fd.hZ = fd.hX -= app.dk.C * app.g.D;
                    this.O = true;
                }
            }
        }
        if (fd.var_boolean_arr_g[5] && (dk.dR == 24 || dk.dR == 53) && this.a != null && this.b == null) {
            this.a.aT();
        }
        super.p();
        fd.var_dk_a.cj();
        if (aJ.var_byte_L == -1) {
            GameMidlet.l.r();
        }
    }

    public static void s(int n2, int n3) {
        b b2;
        if ((b2 = aJ.b_a(n2)) != null) {
            int n4 = n3 - GameMidlet.l.var_int_arr_b[0];
            dk.var_dE_a = null;
            cZ cZ2 = j.b(aG.d_a((int)b2.var_byte_c).var_short_arr_b[b2.var_int_d]);
            Image image = cZ2 != null ? cZ2.b : null;
            if (image != null) {
                try {
                    fd.a(n4, b2.H, ((dE)b2).I - 7, -1, v.a(0, b2.var_byte_e * b2.aG, image.getWidth(), b2.aG, image), -1);
                }
                catch (RuntimeException runtimeException) {}
            }
            J.removeElement(b2);
            dk.Y.removeElement(b2);
        }
        eb.bf = true;
        GameMidlet.l.var_int_arr_b[0] = n3;
    }

    public final void b(byte by2, byte by3) {
        Vector<am> vector = new Vector<am>();
        for (int i2 = 0; i2 < B.size(); ++i2) {
            df df2 = (df)B.elementAt(i2);
            aH aH2 = aJ.aH_a(df2.V);
            if (aH2.i != by2 && aH2.i != 101 || aH2.L != 5) continue;
            vector.addElement(new am(this, aH2.b + "(" + df2.l + ")", new bp(this, by2, df2), aH2));
        }
        dr.a().a(vector, fd.ib, app.dk.C * app.g.D, app.dk.C * app.g.D);
    }

    public static void a(df df2, int n2, int n3, int n4) {
        GameMidlet.l.a(n2, n3, n4);
        eb.bf = true;
        if (df2.V >= 50 && df2.V <= 100) {
            D = null;
        }
        if (df2.l > 0) {
            if (df2.V >= 111) {
                df df3 = df.a(B, df2.V);
                if (df3 != null) {
                    df3.l += df2.l;
                    return;
                }
                aH aH2 = aJ.aH_a(df2.V);
                df2.var_java_lang_String_a = aH2.b;
                B.addElement(df2);
                return;
            }
            if (df2.V <= 100 && df2.V < 50) {
                df df4 = df.a(E, df2.V);
                if (df4 != null) {
                    df4.l += df2.l;
                } else {
                    E.addElement(df2);
                    df2.var_java_lang_String_a = aG.ez_a((int)df2.V).var_java_lang_String_a;
                }
                if (E.size() == 0) {
                    E.addElement(df2);
                }
            }
        }
    }

    public final void bu() {
        if (GameMidlet.l.ag == co) {
            Vector<G> vector = new Vector<G>();
            if (aJ.var_eq_a.aT > 0) {
                vector.addElement(new ac(this, et.fa + "(" + aJ.var_eq_a.aT + ")", 12));
            }
            vector.addElement(new ad(this, aJ.var_eq_a.ha > 0 ? et.eZ : et.ah, 13));
            vector.addElement(new ae(this, et.dp, 14));
            aJ.e(vector);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final void void_b() {
        this.cr += 2;
        if (this.cr >= 10) {
            this.cr = 0;
        }
        if (aJ.var_byte_L != -1) {
            aJ.g = aJ.var_byte_arr_arr_d[aJ.var_byte_L][this.cr];
            this.cw += 1;
            if (this.cw > 10) {
                this.cw = 0;
                this.y();
            }
        }
        if (dk.dR == 24 && dk.dR == 53 && (System.currentTimeMillis() - this.var_long_k) / 1000L > 300L) {
            this.var_long_k = System.currentTimeMillis();
            this.c(aJ.co, true);
        }
        fd.var_dk_a.ck();
        if (!aJ.X && !aJ.var_boolean_I && aJ.cy == -1) {
            this.bn();
        }
        if (aJ.var_byte_L != -1 && this.var_long_m == -1L && GameMidlet.l.L == 0) {
        this.var_long_m = System.currentTimeMillis() / 100L;
        int var1_1 = -1;
        if (this.var_h_m != null) {
            aJ v0 = this;
            var1_1 = v0.int_c(v0.var_h_m.H, this.var_h_m.I);
        }
        if (aJ.var_byte_L == 4) {
            var1_1 = 0;
        }
        GameMidlet.l.N = this.var_h_m.H * app.dk.C < GameMidlet.l.H ? app.n.M : (byte)0;
        GameMidlet.l.var_byte_t = (byte)GameMidlet.l.N;
        if (this.var_b_a != null) {
            this.var_b_a.var_boolean_c = false;
            this.var_b_a = null;
        }
        if (var1_1 == -1) {
            this.y();
        } else {
            es var2_2 /* !! */  = new es(-2, GameMidlet.l.H, GameMidlet.l.I - 5, aJ.var_aT_l.cW);
            dk.X.addElement(var2_2 /* !! */ );
            int var3_4 = 0;
            if (aJ.var_byte_L == 0) {
                var3_4 = 5;
                var2_2 /* !! */ .I = GameMidlet.l.I - 8;
            }
            var2_2 /* !! */ .H = GameMidlet.l.N == 0 ? GameMidlet.l.H + 10 + var3_4 : GameMidlet.l.H - 10 - var3_4;
        }

            if (this.var_long_m != -1L && (aJ.var_byte_L == 1 || aJ.var_byte_L == 0 || aJ.var_byte_L == 2) && System.currentTimeMillis() / 100L - this.var_long_m > 2L) {
                this.var_long_m = System.currentTimeMillis() / 100L;
                if (GameMidlet.l.L == 6) {
                    GameMidlet.l.b((byte)0);
                } else {
                    GameMidlet.l.b((byte)6);
                }
            }
        }
        if ((dk.dR == 24 || dk.dR == 53) && aJ.J.size() > 0 && (aJ.cx += 1) > 250) {
            aJ.cx = 0;
            int var1_1 = v.g(aJ.J.size());
            b var2_2 /* !! */  = (b)aJ.J.elementAt(var1_1);
            String var3_5 = "";
            if (var2_2 /* !! */ .var_boolean_arr_a[0]) {
                var3_5 = var3_5 + et.ch;
            }
            if (var2_2 /* !! */ .var_boolean_arr_a[1]) {
                if (!var3_5.equals("")) {
                    var3_5 = var3_5 + ", ";
                }
                var3_5 = var3_5 + et.ci;
            }
            if (var2_2 /* !! */ .var_boolean_b) {
                if (!var3_5.equals("")) {
                    var3_5 = var3_5 + ", ";
                }
                var3_5 = var3_5 + et.cj;
            }
            if (var2_2 /* !! */ .g < 20) {
                if (!var3_5.equals("")) {
                    var3_5 = var3_5 + ", ";
                }
                var3_5 = var3_5 + et.ck;
            }
            if (!var3_5.equals("")) {
                var2_2 /* !! */ .var_D_a = new D(25, var3_5, (byte)0);
                var2_2 /* !! */ .var_D_a.l(var2_2 /* !! */ .H, var2_2 /* !! */ .I - 45);
            }
        }
        if (System.currentTimeMillis() / 1000L - this.var_long_l / 1000L >= 1L) {
            if (aJ.cB > 0) {
                aJ.cB -= 1;
            }
            this.var_long_l = System.currentTimeMillis();
            for (int var2_3 = 0; var2_3 < aJ.D.size(); ++var2_3) {
                C var3_6 = (C)aJ.D.elementAt(var2_3);
                if (var3_6.bh == -1 || var3_6.bi >= 5) continue;
                ++var3_6.g;
                if ((long)(aG.ez_a((int)var3_6.bh).aU * 60 * 60) - var3_6.g > 0L) continue;
                var3_6.bi = 5;
            }
        }
    }

    public static void e(Vector vector) {
        int n2 = app.dk.C * app.g.D;
        if (fd.var_boolean_bP) {
            int n3 = n2;
            n2 = n3 + n3 / 3;
        }
        int n4 = n2;
        dr.a().a(vector, fd.ib, n4, n4);
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                fd.a(et.eT, 1, this);
                return;
            }
            case 1: {
                aK.a().h((short)-1);
                eb.a().i();
                return;
            }
            case 2: {
                eb.a().i();
                if (cB == 0) {
                    aK aK2 = aK.a();
                    aK2.o((byte)92);
                    aK2.cd();
                    return;
                }
                aK.a().J(0);
                return;
            }
            case 3: {
                aK.a().y(1, 0);
                return;
            }
            case 4: {
                aK.a().y(1, 1);
                return;
            }
            case 5: {
                aK.a().z(1, 0);
                return;
            }
            case 6: {
                aK.a().z(1, 1);
                return;
            }
            case 7: {
                aK.a().H(1);
                return;
            }
            case 8: {
                aK.a().I(1);
                return;
            }
            case 9: {
                aK.a().A(1, 1);
                return;
            }
            case 10: {
                aK.a().A(1, 2);
                return;
            }
            case 11: {
                aK.a().J(1);
                return;
            }
            case 12: {
                fd.a(et.eu, new cX(this));
                return;
            }
            case 13: {
                aK.a().B(1, 1);
                return;
            }
            case 14: {
                aK.a().B(1, 2);
                return;
            }
            case 15: {
                dj.a().c(true);
                return;
            }
            case 16: {
                aK.a().K(0);
                return;
            }
            case 17: {
                aK aK3 = aK.a();
                aK3.o((byte)95);
                aK3.cd();
                return;
            }
            case 18: {
                aJ.aJ_a().bt();
                return;
            }
            case 19: {
                aK aK4 = aK.a();
                aK4.o((byte)98);
                aK4.cd();
                return;
            }
            case 20: {
                ((g)this).a = null;
            }
        }
    }

    public final void bq() {
        int n2;
        Vector<G> vector = new Vector<G>();
        for (n2 = 0; n2 < aG.var_ez_arr_a.length; ++n2) {
            J j2 = new J(this, et.aP, 7, aG.var_ez_arr_a[n2].V, n2);
            vector.addElement(j2);
        }
        n2 = aG.A.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            d d2 = (d)aG.A.elementAt(i2);
            I i3 = new I(this, et.aP, 8, i2, d2, i2);
            vector.addElement(i3);
        }
        eb.a().S();
        String[] stringArray = new String[3];
        stringArray[0] = et.co;
        stringArray[1] = et.cp;
        stringArray[2] = et.bM;
        Vector[] vectorArray = new Vector[3];
        vectorArray[0] = vector;
        vectorArray[1] = this.java_util_Vector_a();
        vectorArray[2] = this.java_util_Vector_b();
        eb.a().a(stringArray, vectorArray, null);
        if (fd.bQ && !eB.bF) {
            fd.var_eB_b = new eB();
            fd.var_eB_b.d(eb.var_eb_a);
        }
    }

    public final void a(int n2, int n3, short s2) {
        GameMidlet.l.var_int_arr_b[0] = n3;
        eb.bf = true;
        fd.w(et.cu + n2 + et.aU);
        df df2 = df.a(G, s2);
        if (df2 == null) {
            df2 = df.a(F, s2);
            F.removeElement(df2);
        } else {
            G.removeElement(df2);
        }
        if (fd.var_dF_e == eb.a()) {
            eb.a().i();
            if (dk.dR == 25) {
                this.bq();
                eb.a().aE(2);
            } else {
                this.br();
            }
        }
        fd.eu();
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.bj();
                return;
            }
            case 1: {
                if (fd.var_eB_b != null && !eB.bE) break;
                dr.a().a(this.M, 0);
                return;
            }
            case 2: {
                aH aH2;
                df df2;
                int n4;
                aJ aJ2 = this;
                Vector<G> vector = new Vector<G>();
                b b2 = aJ.b_a(((n)dk.var_dE_a).ag);
                d d2 = aG.d_a((int)b2.var_byte_c);
                for (n4 = 0; n4 < B.size(); ++n4) {
                    df2 = (df)B.elementAt(n4);
                    aH2 = aJ.aH_a(df2.V);
                    if (aH2.i != d2.h || aH2.L != 5 || d2.h != 4 && d2.h != 1) continue;
                    int n5 = df2.l;
                    if (d2.h == 4) {
                        n5 -= var_java_util_Vector_arr_a[1].size();
                    } else if (d2.h == 1) {
                        n5 -= var_java_util_Vector_arr_a[0].size();
                    }
                    vector.addElement(new W(aJ2, aH2.b + "(" + n5 + ")", new bS(aJ2, df2, d2), aH2));
                }
                for (n4 = 0; n4 < B.size(); ++n4) {
                    df2 = (df)B.elementAt(n4);
                    aH2 = aJ.aH_a(df2.V);
                    if (aH2.L == 5 || aH2.i == 0 || aH2.i != d2.h && aH2.i != 101 && (aH2.i != 100 || d2.h == 4) || aH2.L == 4 && !b2.var_boolean_arr_a[0] && !b2.var_boolean_arr_a[1] || aH2.L == 6 && b2.g >= 100) continue;
                    vector.addElement(new V(aJ2, aH2.b + "(" + df2.l + ")", new bR(aJ2, aH2, df2), aH2));
                }
                if (co == GameMidlet.l.ag) {
                    vector.addElement(new ai(aJ2, et.cf, 2));
                }
                aJ.e(vector);
                return;
            }
            case 3: {
                this.bg();
                return;
            }
            case 4: {
                this.bh();
                return;
            }
            case 5: {
                ((g)this).a = s;
                ((g)this).c = null;
                this.Z = false;
                f.e = false;
                this.aa = false;
                this.N.removeAllElements();
                for (n2 = 0; n2 < D.size(); ++n2) {
                    ((C)aJ.D.elementAt((int)n2)).I = false;
                }
                cv = -1;
                cy = -1;
                var_boolean_I = false;
                return;
            }
            case 6: {
                this.bi();
                return;
            }
            case 7: {
                gz.eQ();
                return;
            }
            case 8: {
                X = false;
                ((g)this).c = null;
                this.b = null;
                ((g)this).a = s;
                this.cC = 0;
                f.e = false;
                return;
            }
            case 9: {
                this.cC += 1;
                this.void_c(10, -1);
                return;
            }
            default: {
                return;
            }
            case 51: {
                aK.a().u(co, 1);
                this.var_long_k = System.currentTimeMillis();
                this.c(co, true);
                return;
            }
            case 52: {
                aK.a().u(co, 2);
                this.var_long_k = System.currentTimeMillis();
                this.c(co, true);
                return;
            }
            case 53: {
                this.a((byte)0, -1);
                fd.eu();
                return;
            }
            case 54: {
                this.bt();
            }
        }
    }

    public final void br() {
        Object object;
        int n2;
        if (GameMidlet.l.ag != co) {
            fd.w(et.cq);
            return;
        }
        Vector<Object> vector = new Vector<Object>();
        for (n2 = 0; n2 < E.size(); ++n2) {
            object = (df)E.elementAt(n2);
            if (aG.ez_a((int)((df)object).V) == null) continue;
            af af2 = new af(this, "", 12, n2, (df)object, n2);
            vector.addElement(af2);
        }
        n2 = 0;
        while (n2 < B.size()) {
            int n3 = n2++;
            object = new ag(this, "", 13, n3, n3);
            vector.addElement(object);
        }
        eb.a().S();
        String[] stringArray = new String[2];
        stringArray[0] = et.bM;
        stringArray[1] = et.cr;
        Vector[] vectorArray = new Vector[2];
        vectorArray[0] = this.java_util_Vector_b();
        vectorArray[1] = vector;
        eb.a().a(stringArray, vectorArray, null);
        for (int i2 = 0; i2 < G.size(); ++i2) {
            G.elementAt(i2);
        }
    }

    public final void C(int n2) {
        C c2 = (C)D.elementAt(n2);
        if (c2.bh == -1) {
            this.a(c2, 2);
        } else {
            ez ez2 = aG.b(c2.bh);
            int n3 = ez2.aU * 60 / 5;
            c2.bi = c2.K / n3;
            if (c2.bi >= 5) {
                c2.bi = 5;
            }
            if (c2.K < 0 || ez2.aV != -1 && c2.K - ez2.aU * 60 > ez2.aV * 60 || c2.ac == 100 || c2.bi < 0) {
                c2.bi = 6;
            }
            if (c2.F) {
                this.a(c2, 3);
            } else {
                this.a(c2, 4);
            }
        }
        dk.q[c2.bg * dk.aB + c2.bf] = c2.ae;
    }

    static void a(aJ aJ2, aH aH2, short s2, b b2) {
        aJ2.a(aH2, s2, b2);
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 1: {
                this.a((byte)1, cu);
                return;
            }
            case 2: {
                if (dk.var_dE_a == null) break;
                fd.eu();
                aK.a().w(co, ((n)dk.var_dE_a).ag);
                return;
            }
            case 3: {
                if (dk.var_dE_a == null) break;
                d d2 = aG.d_a((int)aJ.b_a((int)((n)dk.var_dE_a).ag).var_byte_c);
                for (int i2 = 0; i2 < B.size(); ++i2) {
                    if (n3 != i2) continue;
                    df df2 = (df)B.elementAt(i2);
                    this.a(df2, d2.h == 1 ? 0 : 1);
                }
                return;
            }
            case 4: {
                if (dk.var_dE_a == null) break;
                for (n2 = 0; n2 < B.size(); ++n2) {
                    if (n3 != n2) continue;
                    df df3 = (df)B.elementAt(n2);
                    aH aH2 = aJ.aH_a(df3.V);
                    this.a(aH2, df3.V, (b)dk.var_dE_a);
                }
                return;
            }
            case 5: {
                for (n2 = 0; n2 < E.size(); ++n2) {
                    if (n2 != n3) continue;
                    int n4 = this.int_c(aJ.var_h_i.H, aJ.var_h_i.I);
                    if (n4 >= D.size()) {
                        return;
                    }
                    aJ.n(n2, n4);
                }
                return;
            }
            case 6: {
                for (n2 = 0; n2 < B.size(); ++n2) {
                    if (n2 != n3) continue;
                    df df4 = (df)B.elementAt(n2);
                    if (df4.l > 0) {
                        int n5 = this.int_c(aJ.var_h_i.H, aJ.var_h_i.I);
                        if (n5 >= D.size() || B.size() == 0) continue;
                        aH aH3 = aJ.aH_a(df4.V);
                        byte by2 = aH3.L;
                        if (by2 != 7) {
                            if (by2 == 1) {
                                this.a((byte)2, (int)aH3.V);
                            } else {
                                this.a(by2, (int)aH3.V);
                            }
                        }
                        aK.a().f(co, n5, aH3.V);
                        continue;
                    }
                    fd.w(et.ce + df4.var_java_lang_String_a);
                }
                return;
            }
            case 7: {
                this.B(n3);
                return;
            }
            case 8: {
                this.d(5, -1);
                this.bi();
                return;
            }
            case 9: {
                this.aa = true;
                this.B(0);
                return;
            }
            case 10: {
                X = true;
                for (n2 = this.cC; n2 < J.size(); ++n2) {
                    int n6;
                    b b2 = (b)J.elementAt(n2);
                    if (b2.var_boolean_arr_a[1]) {
                        dk.var_dE_a = b2;
                        f.a().a(b2.H * app.g.D, ((dE)b2).I * app.g.D);
                        f.e = true;
                        this.b = new G(et.eG, new cE(this, b2));
                        ((g)this).a = f_v;
                        ((g)this).c = w;
                        n6 = 1;
                    } else if (b2.var_boolean_arr_a[0]) {
                        dk.var_dE_a = b2;
                        f.a().a(b2.H * app.g.D, ((dE)b2).I * app.g.D);
                        f.e = true;
                        this.b = new G(et.eG, new cF(this, b2));
                        ((g)this).a = f_v;
                        ((g)this).c = w;
                        n6 = 1;
                    } else if (b2.var_boolean_b && !(b2 instanceof ay) && !(b2 instanceof B)) {
                        dk.var_dE_a = b2;
                        f.a().a(b2.H * app.g.D, ((dE)b2).I * app.g.D);
                        f.e = true;
                        this.b = new G(et.eJ, new cG(this, b2));
                        ((g)this).a = f_v;
                        ((g)this).c = w;
                        n6 = 1;
                    } else if (b2.g < 50) {
                        dk.var_dE_a = b2;
                        f.a().a(b2.H * app.g.D, ((dE)b2).I * app.g.D);
                        f.e = true;
                        this.b = new G(et.eK, new fa(this, b2));
                        ((g)this).a = f_v;
                        ((g)this).c = w;
                        n6 = 1;
                    } else {
                        n6 = 0;
                    }
                    if (n6 != 0) {
                        return;
                    }
                    this.cC += 1;
                }
                this.d(8, -1);
                fd.w(et.ev);
                return;
            }
            case 11: {
                aK.a().A(0, 0);
                return;
            }
            case 12: {
                aK aK2 = aK.a();
                aK2.o((byte)85);
                aK2.cd();
                return;
            }
            case 13: {
                if (aJ.var_eq_a.ha > 0) {
                    aK.a().I(0);
                    return;
                }
                aK.a().H(0);
                return;
            }
            case 14: {
                aK aK3 = aK.a();
                aK3.o((byte)87);
                aK3.cd();
                return;
            }
            default: {
                return;
            }
            case 20: {
                this.i();
            }
        }
    }

    private void bh() {
        this.M.addElement(dp.a().M);
        G g2 = new G(et.ay, 20);
        this.M.addElement(g2);
    }

    private boolean g(int n2, int n3) {
        int n4 = 0;
        for (int i2 = 0; i2 < B.size(); ++i2) {
            aH aH2 = aJ.aH_a(((df)aJ.B.elementAt((int)i2)).V);
            if (aH2.i != 0 || aH2.L != n3) continue;
            this.a(new bi(this, aH2, n2));
            n4 = 1;
            break;
        }
        if (n4 == 0) {
            fd.w(et.et);
        }
        return n4 != 0;
    }

    public final void r(int n2, int n3) {
        if (n3 != 3 && !eb.boolean_m()) {
            eb.ch();
            if (fd.bQ) {
                fd.var_eB_b = new eB();
                if (eB.hJ > 2) {
                    eB.hJ -= 1;
                }
                fd.var_eB_b.d(eb.var_eb_a);
                return;
            }
        } else {
            aH aH2;
            int n4 = eb.l();
            int n5 = 0;
            int n6 = 0;
            if (n3 == 0) {
                ez ez2 = aG.b(n2);
                n5 = ez2.v[0];
                n6 = ez2.v[1];
            } else if (n3 == 2) {
                n5 = aG.df_a((int)n2).var_int_arr_a[0];
                n6 = aG.df_a((int)n2).var_int_arr_a[1];
            } else if (n3 == 4 && (aH2 = aJ.aH_a(n2)) != null) {
                n5 = aH2.cm;
                n6 = aH2.cn;
            }
            fd.a(n5 * n4, n6 * n4, new cN(this, n2, n4, n5), new bC(this, n2, n4, n6), null);
        }
    }

    private void a(C c2, int n2) {
        if (c2.a == 2) {
            c2.ae = this.var_byte_arr_i[n2];
            return;
        }
        c2.ae = this.var_byte_arr_h[n2];
    }

    public final void a(int n2, Vector vector, Vector vector2, byte by2, byte by3, short s2, int n3) {
        ay = by2;
        az = by3;
        ah = s2;
        cB = n3;
        co = n2;
        if (n2 != GameMidlet.l.ag) {
            i i2 = dj.b(n2);
            if (i2 == null) {
                this.var_java_lang_String_r = "DEBUG TO DEATH";
            }
            if (i2.var_java_lang_String_d == null) {
                i i3 = i2;
                i3.a(i3.var_java_lang_String_a);
            }
            this.var_java_lang_String_r = i2.var_java_lang_String_d;
            var_java_util_Vector_arr_a[0].removeAllElements();
            var_java_util_Vector_arr_a[1].removeAllElements();
        } else {
            this.var_java_lang_String_r = GameMidlet.l.var_java_lang_String_d;
        }
        D = vector;
        if (dk.dR != 24 && dk.dR != 53 && J.size() == 0) {
            J = vector2;
        }
        aJ.bp();
        if (this.ad) {
            if (ac || dk.dR != 24 && dk.dR != 53) {
                Object object;
                ac = false;
                var_h_i = new h();
                var_byte_L = (byte)-1;
                this.cw = 0;
                app.B.J = (short)-1;
                app.ay.J = (short)-1;
                this.c = new h[4];
                fd.var_dk_a.ah(25);
                fd.cfr_renamed_1 = 0;
                try {
                    cq = aN.cQ;
                    cp = app.B.ab;
                    int cfr_ignored_0 = aJ.var_h_l.H / 24;
                    int cfr_ignored_1 = aJ.var_h_k.H / 24;
                    object = dk.java_io_InputStream_a(25);
                    dk.q = new short[((InputStream)object).available()];
                    for (int i4 = 0; i4 < dk.q.length; ++i4) {
                        dk.q[i4] = (short)((InputStream)object).read();
                    }
                    short[] sArray = new short[dk.q.length];
                    int n4 = 0;
                    for (int i5 = 0; i5 < dk.q.length; ++i5) {
                        sArray[n4] = dk.q[i5];
                        ++n4;
                        int cfr_ignored_2 = i5 % dk.aB;
                        int cfr_ignored_3 = i5 % dk.aB;
                    }
                    dk.aB = dk.aB;
                    dk.q = sArray;
                    dk.X.removeAllElements();
                    fd.var_dk_a.a(null, dk.dR + 1, true);
                    GameMidlet.l.H = GameMidlet.l.H;
                    dk.g(849, aJ.var_h_l.H + 12 + v.g(cq - 2) * 24, aJ.var_h_l.I + 12 + v.g(3) * 24);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                H = new Vector();
                var_java_util_Vector_I = new Vector();
                aJ.a(1, app.F.f, (byte)87, -8, H);
                aJ.a(2, app.B.e, (byte)86, -7, var_java_util_Vector_I);
                int n5 = J.size();
                for (int i6 = 0; i6 < n5; ++i6) {
                    object = (b)J.elementAt(i6);
                    if (object instanceof aN) {
                        ((aN)object).void_a();
                    } else if (object instanceof F) {
                        ((F)object).void_a();
                    } else if (object instanceof ay) {
                        ((ay)object).void_a();
                    } else if (object instanceof B) {
                        ((B)object).void_a();
                    } else {
                        ((b)object).void_a();
                    }
                    dk.Y.addElement(object);
                }
                fd.cfr_renamed_1 = 1;
                fd.eu();
            }
            for (int i7 = 0; i7 < dk.X.size(); ++i7) {
                es es2 = (es)dk.X.elementAt(i7);
                if ((es2.fc >= 800 || es2.fc < 100) && es2.fc != -3 && !(es2 instanceof C)) continue;
                dk.X.removeElement(es2);
                --i7;
            }
            this.bl();
            this.var_long_k = System.currentTimeMillis();
            this.var_long_l = System.currentTimeMillis();
            if (fd.var_dF_e != this) {
                this.S();
            }
            if (fd.bQ) {
                eB.el();
            }
            GameMidlet.l.ai = GameMidlet.l.H;
            GameMidlet.l.aj = ((dE)GameMidlet.l).I;
        }
        this.ad = true;
        if (cz != -1) {
            i i8 = GameMidlet.l;
            i8.H = i8.ai = cz;
            i i9 = GameMidlet.l;
            ((dE)i9).I = i9.aj = cA;
            cz = -1;
            cA = -1;
        }
        ((g)this).a = s;
        ((g)this).c = null;
        this.b = null;
    }

    private void bo() {
        if (this.N.size() > 0 && cy != -1) {
            this.O = true;
            h h2 = (h)this.N.elementAt(0);
            if (GameMidlet.l.var_boolean_arr_arr_a == null) {
                dk.var_h_b = new h();
                GameMidlet.l.C();
            }
            dk.var_h_b.H = h2.H * 24 - 24;
            dk.var_h_b.I = h2.I * 24 + 12;
            GameMidlet.l.P = -5;
            GameMidlet.l.Q = -1;
            GameMidlet.l.ai = GameMidlet.l.H;
            GameMidlet.l.aj = ((dE)GameMidlet.l).I;
            GameMidlet.l.var_h_b = dk.var_h_b;
            GameMidlet.l.B();
        }
    }

    public static aH aH_a(int n2) {
        for (int i2 = 0; i2 < aG.B.size(); ++i2) {
            aH aH2 = (aH)aG.B.elementAt(i2);
            if (aH2.V != n2) continue;
            return aH2;
        }
        return null;
    }

    private void bg() {
        Vector<am> vector = new Vector<am>();
        for (int i2 = 0; i2 < B.size(); ++i2) {
            df df2 = (df)B.elementAt(i2);
            aH aH2 = aJ.aH_a(df2.V);
            if (aH2.L != 5 || aH2.i != 4 && aH2.i != 101) continue;
            vector.addElement(new am(this, aH2.b, new cB(this, df2), aH2));
        }
        aJ.e(vector);
    }

    @Override
    public final void i() {
        fd.ev();
        aY.a().T(8);
    }

    public static void h(String string) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.aD, 51));
        vector.addElement(new G(et.aE, 52));
        vector.addElement(fd.ah);
        fd.a(string, vector);
    }

    public static void bw() {
        dj.a().c(true);
    }

    private static void a(df df2) {
        if (df2.V < 50) {
            df2.var_int_arr_a[0] = aG.ez_a((int)df2.V).var_short_a;
            df2.var_java_lang_String_a = aG.ez_a((int)df2.V).var_java_lang_String_a;
            return;
        }
        if (df2.V < 100) {
            df2.var_int_arr_a[0] = aG.d_a((int)df2.V).var_short_a;
            if (aG.d_a((int)df2.V).h == 1) {
                df2.var_java_lang_String_a = et.cm + " " + aG.d_a((int)df2.V).var_java_lang_String_a;
                return;
            }
            if (aG.d_a((int)df2.V).h == 2) {
                if (df2.V == 55) {
                    df2.var_java_lang_String_a = et.eA + " " + aG.d_a((int)df2.V).var_java_lang_String_a;
                    return;
                }
                df2.var_java_lang_String_a = et.cl + " " + aG.d_a((int)df2.V).var_java_lang_String_a;
            }
        }
    }

    public final void c(int n2, String string) {
        fd.a(et.cn + " " + string + "?", new cs(this, n2));
    }

    public static void q(int n2, int n3) {
        b b2 = aJ.b_a(n2);
        if (n3 > 0 && b2 != null) {
            d d2;
            d d3 = d2 = aG.d_a((int)b2.var_byte_c);
            df df2 = df.a(G, d3.var_byte_c);
            if (df2 != null) {
                df2.l += n3;
            } else {
                df2 = new df();
                new df().V = d3.var_byte_c;
                df2.l = n3;
                df2.var_java_lang_String_a = d3.var_java_lang_String_a;
                df2.var_int_arr_a[0] = d3.var_short_a;
                aJ.a(df2);
                G.addElement(df2);
            }
            if (j.b(d2.var_short_c) != null) {
                h h2 = null;
                if (d2.h == 1) {
                    h2 = aJ.a(H, (int)b2.var_byte_c);
                } else if (d2.h == 2) {
                    h2 = aJ.a(var_java_util_Vector_I, (int)b2.var_byte_c);
                }
                if (h2 != null) {
                    fd.a(n3, h2.H, h2.I - 25, -1, j.b((short)d2.var_short_c).b, -1);
                }
            }
        }
    }

    private Vector java_util_Vector_a() {
        Vector<R> vector = new Vector<R>();
        for (int i2 = 0; i2 < aG.B.size(); ++i2) {
            aH aH2 = (aH)aG.B.elementAt(i2);
            if (!aH2.W || aH2.cn <= 0 && aH2.cm <= 0) continue;
            vector.addElement(new R(this, et.aP, 9, i2, aH2, i2));
        }
        return vector;
    }

    private Vector java_util_Vector_b() {
        Object object;
        df df2;
        int n2;
        Vector<Object> vector = new Vector<Object>();
        int n3 = G.size();
        for (n2 = 0; n2 < n3; ++n2) {
            df2 = (df)G.elementAt(n2);
            if (aG.ez_a((int)df2.V) == null && df2.V < 50) continue;
            object = new P(this, et.cf, new bM(this, n2), n2, df2);
            vector.addElement(object);
        }
        for (n2 = 0; n2 < F.size(); ++n2) {
            df2 = (df)F.elementAt(n2);
            object = aJ.aH_a(df2.V);
            System.out.println("aaaaaaaaaa: " + object + "    " + df2.V);
            vector.addElement(new Q(this, "", 11, n2, (aH)object, n2, df2));
        }
        return vector;
    }

    private void bm() {
        if (X) {
            this.void_c(10, -1);
            return;
        }
        if (this.var_java_util_Vector_L.size() > 0) {
            be be2 = (be)this.var_java_util_Vector_L.elementAt(0);
            be2.aT();
            this.var_java_util_Vector_L.removeElement(be2);
            return;
        }
        if (this.aa) {
            this.bo();
        }
    }

    public static void a(Vector vector, Vector vector2, Vector vector3, Vector vector4, byte by2, int n2, boolean bl2) {
        int n3;
        E = vector;
        Y = bl2;
        ax = by2;
        int n4 = E.size();
        for (n3 = 0; n3 < n4; ++n3) {
            df df2 = (df)E.elementAt(n3);
            ez ez2 = aG.ez_a((int)df2.V);
            if (ez2 == null) continue;
            df2.var_java_lang_String_a = ez2.var_java_lang_String_a;
        }
        G = vector2;
        for (n3 = 0; n3 < G.size(); ++n3) {
            aJ.a((df)G.elementAt(n3));
        }
        B = vector3;
        F = vector4;
    }

    public final void b(int n2, int n3, Vector vector) {
        if (GameMidlet.l.ag == co && n3 >= 0 && n3 < vector.size()) {
            h h2 = (h)vector.elementAt(n3);
            for (int i2 = 0; i2 < J.size(); ++i2) {
                b b2 = (b)J.elementAt(i2);
                d d2 = aG.d_a((int)b2.var_byte_c);
                if (b2.h <= 0 || h2.J != b2.var_byte_c) continue;
                b2.h = 0;
                if (n2 == 1 && d2.h == n2) {
                    aJ.a(b2);
                    aJ.E(-50);
                }
                if (n2 != 2 || d2.h != n2) continue;
                aJ.a(b2);
                aJ.E(-51);
            }
        }
    }

    private static void n(int n2, int n3) {
        if (fd.bQ) {
            eB.el();
        }
        df df2 = (df)E.elementAt(n2);
        aK.a().e(co, n3, df2.V);
    }

    public static Vector c() {
        return E;
    }

    @Override
    public final void S() {
        super.S();
    }

    public static void p(int n2, int n3) {
        Object object;
        ez ez2;
        C c2 = (C)D.elementAt(n2);
        if (n3 > 0) {
            ez2 = aG.ez_a(c2.bh);
            if (ez2.bB) {
                fd.a(n3, c2.bf * app.dk.C + 11, c2.bg * app.dk.C, -1, 0, ez2.b[c2.bi], -1);
            } else {
                object = aG.var_da_arr_a[ez2.b[c2.bi]];
                fd.a(n3, c2.bf * app.dk.C + 11, c2.bg * app.dk.C, -1, v.a(((da)object).ax * app.g.D, ((da)object).ay * app.g.D, ((da)object).au * app.g.D, ((da)object).av * app.g.D, aG.var_javax_microedition_lcdui_Image_arr_c[((da)object).aw]), -1);
            }
        }
        if (co == GameMidlet.l.ag) {
            c2.bi = 6;
            c2.ac = (byte)100;
            c2.H = false;
            c2.G = false;
            gr.gr();
        }
        ez2 = aG.ez_a(c2.bh);
        if (ez2.bB) {
            object = aJ.b(ez2.al);
            if (object != null) {
                ((df)object).l += n3;
                return;
            }
            object = new df();
            new df().V = ez2.al;
            ((df)object).l = n3;
            ((df)object).var_int_arr_a[0] = ez2.var_short_a;
            ((df)object).var_java_lang_String_a = ez2.var_java_lang_String_a;
            F.addElement(object);
            return;
        }
        object = df.a(G, ez2.V);
        if (object != null) {
            ((df)object).l += n3;
            return;
        }
        object = new df();
        new df().V = ez2.V;
        ((df)object).l = n3;
        ((df)object).var_int_arr_a[0] = aG.ez_a((int)ez2.V).var_short_a;
        ((df)object).var_java_lang_String_a = aG.ez_a((int)ez2.V).var_java_lang_String_a;
        G.addElement(object);
    }

    static void a(aJ aJ2, int n2, int n3) {
        aJ.n(n2, n3);
    }

    private static void E(int n2) {
        for (int i2 = 0; i2 < dk.X.size(); ++i2) {
            es es2 = (es)dk.X.elementAt(i2);
            if (es2.bi != 8 || es2.fc != n2) continue;
            dk.X.removeElement(es2);
            return;
        }
    }

    private void B(int n2) {
        cv = 0;
        ((g)this).a = new G(et.dr, 5);
        ((g)this).c = null;
        f.e = true;
        this.b = null;
        this.Z = true;
        cy = n2;
    }

    public static aJ aJ_a() {
        if (var_aJ_a == null) {
            var_aJ_a = new aJ();
        }
        return var_aJ_a;
    }

    public static b b_a(int n2) {
        for (int i2 = 0; i2 < J.size(); ++i2) {
            b b2 = (b)J.elementAt(i2);
            if (b2.ag != n2) continue;
            return b2;
        }
        return null;
    }

    public final void bv() {
        if (co == GameMidlet.l.ag) {
            Object object;
            Vector<K> vector = new Vector<K>();
            for (int i2 = 0; i2 < aG.C.size(); ++i2) {
                object = (aR)aG.C.elementAt(i2);
                vector.addElement(new K(this, et.an, new bv(this, (aR)object), (aR)object, i2));
            }
            Vector<Object> vector2 = new Vector<Object>();
            if (ah > 0) {
                vector2.addElement(null);
                object = new L(this, cB == 0 ? et.eX : et.ai, 2, this);
                vector2.addElement(object);
            }
            eb.a().S();
            eb.a().be = true;
            if (ah > 0) {
                String[] stringArray = new String[2];
                stringArray[0] = et.an;
                stringArray[1] = et.eq;
                Vector[] vectorArray = new Vector[2];
                vectorArray[0] = vector;
                vectorArray[1] = null;
                eb.a().a(stringArray, vectorArray, vector2);
                eb.a().a(new G(et.df, 0, this), 1);
                eb.f_fd = 1;
                eb.a().dD();
                eb.a().dF();
                return;
            }
            String[] stringArray = new String[1];
            stringArray[0] = et.an;
            Vector[] vectorArray = new Vector[1];
            vectorArray[0] = vector;
            eb.a().a(stringArray, vectorArray, null);
        }
    }

    private void bk() {
        if (GameMidlet.l.ag == co) {
            int n2 = this.int_c(aJ.var_h_i.H, aJ.var_h_i.I);
            GameMidlet.l.getClass();
            aK.a().t(co, n2);
        }
    }

    private void a(C c2) {
        Object object;
        int n2 = this.int_c(aJ.var_h_i.H, aJ.var_h_i.I);
        C c3 = (C)D.elementAt(n2);
        C c4 = null;
        if (n2 > 0) {
            c4 = (C)D.elementAt(n2 - 1);
        }
        H h2 = null;
        if (co == GameMidlet.l.ag && (c3.a == 1 && n2 == 0 || n2 > 0 && c3.a < c4.a)) {
            h2 = new H(this, et.ah, 11);
        }
        if (c2.bh != -1 && c2.bi < 6 && c2.ae == 36) {
            this.a(new cH(this));
        }
        if (c2.bh == -1 || c2.bi >= 6) {
            object = new cJ(this, c2);
            if (h2 != null) {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new aq(this, et.cd, (be)object));
                vector.addElement(h2);
                aJ.e(vector);
                return;
            }
            this.a((be)object);
        }
        if (c2.bh != -1 && c2.bi < 6 && n2 < D.size() && B.size() > 0) {
            if (c2.G) {
                this.g(n2, 7);
            } else if (c2.H) {
                this.g(n2, 3);
            } else if (c2.ad < 80) {
                this.g(n2, 2);
            }
        }
        if (var_byte_L == -1) {
            object = new Vector();
            ar ar2 = new ar(this, et.cc, 1);
            ((Vector)object).addElement(ar2);
            if (co == GameMidlet.l.ag) {
                ((Vector)object).addElement(new as(this, et.cd, new cK(this, c2)));
            }
            if (h2 != null) {
                ((Vector)object).addElement(h2);
            }
            for (n2 = 0; n2 < B.size(); ++n2) {
                df df2 = (df)B.elementAt(n2);
                aH aH2 = aJ.aH_a(df2.V);
                if (aH2.i != 0 || !(aH2.L == 3 && c2.H || aH2.L == 7 && c2.G) && (aH2.L == 3 || aH2.L == 7)) continue;
                String string = aH2.b + "(" + df2.l + ")";
                ((Vector)object).addElement(new am(this, string, 6, n2, aH2));
            }
            aJ.e((Vector)object);
        }
    }

    private void bn() {
        if (dk.dR != 25) {
            int n2 = ((n)GameMidlet.l).N == app.n.M ? GameMidlet.l.H - 23 : GameMidlet.l.H + 23;
            int n3 = ((dE)GameMidlet.l).I / app.dk.C;
            int n4 = dk.r[n3 * dk.aB + (n2 /= app.dk.C)];
            int n5 = this.int_c(n2, n3);
            if (n4 == 51 && n5 <= D.size()) {
                aJ.var_h_i.H = n2;
                aJ.var_h_i.I = n3;
                if (var_byte_L != 0 && var_byte_L != 1) {
                    this.b = var_G_r;
                    return;
                }
                this.b = null;
                return;
            }
            if (this.b == var_G_r || this.b == u) {
                this.b = null;
            }
            aJ.var_h_i.H = -1;
            aJ.var_h_i.I = -1;
            if (dk.var_dE_a == null) {
                int n6;
                n3 = dk.e(GameMidlet.l.H + 12, ((dE)GameMidlet.l).I);
                n4 = dk.e(GameMidlet.l.H, ((dE)GameMidlet.l).I + 12);
                if ((dk.q[n3] != 100 || ((n)GameMidlet.l).N != 0) && dk.q[n4] != 14) {
                    this.b = null;
                    n6 = 0;
                } else {
                    this.b = u;
                    n6 = 1;
                }
                if (n6 != 0) {
                    return;
                }
            }
            if (dk.var_dE_a != null && this.b == null) {
                if (((g)this).c == null) {
                    ((g)this).c = dk.F;
                }
                this.b = t;
            }
            if (dk.var_dE_a == null) {
                ((g)this).c = null;
            }
            if (dk.var_dE_a == null && this.b == t) {
                this.b = null;
            }
        }
    }

    public static void a(short s2, short s3) {
        for (int i2 = 0; i2 < aJ.var_eq_a.A.length; ++i2) {
            fd.a(0, aJ.var_eq_a.H + aJ.var_eq_a.A[i2], aJ.var_eq_a.I - 45 + aJ.var_eq_a.B[i2], -1, 0, aJ.var_eq_a.aS, -1);
        }
        fd.b(s3, GameMidlet.l.H, ((dE)GameMidlet.l).I - GameMidlet.l.aG, -1, 10);
        aJ.var_eq_a.aT = (short)0;
        df df2 = aJ.b(s2);
        if (df2 != null) {
            df2.l += s3;
        } else {
            df2 = new df();
            new df().V = s2;
            df2.l = s3;
            F.addElement(df2);
        }
        fd.eu();
    }
}

