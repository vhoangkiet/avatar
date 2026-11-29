package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class dp
extends dF
implements cP {
    public static int ez;
    private G N;
    public static byte bb;
    public static byte T;
    public static boolean aC;
    public static int eA;
    public static Vector ai;
    public static byte bc;
    public static int eC;
    public static int ew;
    public static Vector am;
    private byte ba;
    public static String J;
    public static Vector var_java_util_Vector_al;
    public static i i;
    public static Vector aj;
    private int ex;
    public static Vector ak;
    public static boolean var_boolean_al;
    public static i var_i_h;
    public static byte var_byte_O;
    private int ey;
    private G var_G_h;
    public static byte f_aY;
    public boolean aG;
    private G var_G_O;
    public static int eB;
    private byte aZ = (byte)0;
    private Vector an;
    static byte[] var_byte_arr_v;
    public static Image var_javax_microedition_lcdui_Image_v;
    public static boolean aD;
    public static boolean aF;
    public static Image w;
    public static int f_dk;
    public static boolean aE;
    public static dp g;
    public static byte aX;
    public static short[] b;
    public G L;
    public G M;

    public dp() {
        this.ba = (byte)-1;
        this.an = new Vector();
        this.ey = 60;
        this.aG = true;
        this.o();
    }

    static {
        aX = (byte)-1;
        f_aY = (byte)-1;
        ai = new Vector();
        ew = -1;
        aC = false;
        aD = false;
        aE = false;
        var_boolean_al = false;
        f_dk = -1;
        byte[] byArray = new byte[4];
        byArray[0] = 10;
        byArray[1] = 4;
        byArray[2] = 3;
        byArray[3] = 5;
        var_byte_arr_v = byArray;
        aF = false;
        ez = -1;
        eC = -1;
    }

    public final void g(Vector vector) {
        GameMidlet.aK = vector;
        if (dm.a().az) {
            dm.a();
            dm.cD();
            return;
        }
        this.cP();
    }

    protected static void cF() {
        dw.a().a(fd.var_dF_e);
    }

    public final void b(String string, int n2) {
        Vector<df> vector = new Vector<df>();
        for (int i2 = 0; i2 < j.var_java_util_Vector_e.size(); ++i2) {
            df df2 = (df)j.var_java_util_Vector_e.elementAt(i2);
            if (df2.aQ != n2) continue;
            vector.addElement(df2);
        }
        Vector<S> vector2 = new Vector<S>();
        for (int i3 = 0; i3 < vector.size(); ++i3) {
            df df3 = (df)vector.elementAt(i3);
            S s2 = new S(this, et.ba, new bN(this, df3), df3, i3);
            vector2.addElement(s2);
        }
        eb.a().S();
        String[] stringArray = new String[1];
        stringArray[0] = string;
        Vector[] vectorArray = new Vector[1];
        vectorArray[0] = vector2;
        eb.a().a(stringArray, vectorArray, null);
    }

    private static void r(int n2, int n3) {
        if (n2 != n3) {
            fd.a((n3 - n2 > 0 ? "+" : "") + (n3 - n2), GameMidlet.l.H, ((dE)GameMidlet.l).I - 40, -1, 0, -1);
        }
    }

    public final void a(int n2, int n3, String string, String[] stringArray) {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            vector.addElement(new G(stringArray[i2], new eD(this, n2, n3, i2)));
        }
        fd.a(string, vector);
    }

    @Override
    public final void void_b() {
        Object object;
        i i2;
        i i3;
        fd.var_dk_a.ck();
        if (fd.ii == 0 && dk.var_dE_a != null) {
            ((g)this).b = var_i_h != null && dk.var_dE_a.bi != 5 && dp.var_i_h.ag > 2000000000 ? this.var_G_O : null;
            this.c = dk.F;
            if (dk.var_dE_a.bi == 0) {
                this.c.k = ((i)dk.var_dE_a).var_java_lang_String_a;
                if (this.c.k.length() > 8) {
                    this.c.k = this.c.k.substring(0, 8) + "..";
                }
            }
        }
        if (dk.var_dE_a == null && this.c == dk.F) {
            this.c = null;
            ((g)this).b = null;
        }
        if (aE) {
            if (this.aZ == 1 && fd.cfr_renamed_1 == -1) {
                System.out.println("updateWedding1111111111111: " + this.aZ);
                this.aZ = (byte)2;
                i3 = dk.b(-100);
                i2 = dk.b(eA);
                object = dk.b(eB);
                if (i2 != null && object != null) {
                    f.a().var_n_a = i3;
                    System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
                    i3.a(150, et.G[0] + i2.var_java_lang_String_a + et.G[1] + ((n)object).var_java_lang_String_a + et.G[2], (byte)1);
                } else {
                    this.cK();
                }
            }
            if (this.aZ == 2 && fd.ia % 4 == 2 && dk.b((int)-100).var_D_a == null) {
                this.aZ = (byte)3;
                i2 = dk.b(eA);
                object = dk.b(eB);
                if (i2 != null && object != null) {
                    ((n)object).ai = 26 * dk.C - dk.C;
                    ((i)object).P = -5;
                    i2.ai = 26 * dk.C - (dk.C << 1);
                    i2.P = -5;
                    f.a().var_n_a = i2;
                } else {
                    this.cK();
                }
            }
            if (this.aZ == 3) {
                i3 = dk.b(eA);
                i2 = dk.b(eB);
                if (i3 != null && i2 != null && i3.P == 0 && i2.P == 0) {
                    this.aZ = (byte)4;
                    f.a().var_n_a = (n)(object = dk.b(-100));
                    ((n)object).a(200, et.H[0] + i3.var_java_lang_String_a + et.G[1] + i2.var_java_lang_String_a, (byte)1);
                    ((n)object).a(200, et.H[1], (byte)1);
                    ((n)object).a(150, et.H[2], (byte)1);
                    ((n)object).a(100, et.H[3], (byte)1);
                }
            }
            if (this.aZ == 4) {
                i3 = dk.b(eA);
                i2 = dk.b(eB);
                i3.am = 4;
                i2.am = 4;
                object = dk.b(-100);
                if (((n)object).var_D_a == null && ((n)object).var_java_util_Vector_q.size() == 0) {
                    if (eA == GameMidlet.l.ag) {
                        dP.a().O(eB, 101);
                    }
                    this.ba = (byte)0;
                    this.aZ = (byte)5;
                }
            }
        }
        if (this.aZ == 5 && this.ba >= 0) {
            this.ba = (byte)(this.ba + 1);
            if (this.ba > 20) {
                if (this.ba == 21) {
                    object = new e(2, 0);
                    fd.aG.addElement(object);
                    f.a().var_n_a = GameMidlet.l;
                    GameMidlet.l.am = 4;
                }
                if (GameMidlet.l.ag != eA) {
                    aE = false;
                    this.ba = (byte)-1;
                }
                if (GameMidlet.l.P == 0 && GameMidlet.l.ag == eA) {
                    aE = false;
                    i3 = dk.b(eA);
                    i2 = dk.b(eB);
                    if (i3 != null && i2 != null) {
                        i3.am = 4;
                        i2.am = 4;
                    }
                    this.aZ = (byte)6;
                    this.ba = (byte)-1;
                    dP.a().O(eB, 102);
                }
            }
        }
        if (((g)this).b == null && fd.ii == 0 && fd.var_eB_b == null) {
            ((g)this).b = this.L;
        } else if (fd.var_eB_b != null) {
            ((g)this).b = null;
        }
        if (ai.size() > 0) {
            for (int i4 = 0; i4 < ai.size(); ++i4) {
                ((aM)ai.elementAt(i4)).bC();
            }
        }
        if (this.ex > 0) {
            this.ex -= 1;
            if (this.ex == 0) {
                if (this.an.size() > 0) {
                    this.an.removeElementAt(0);
                }
                if (this.an.size() > 0) {
                    this.ex = this.ey;
                }
            }
        }
        fB.c(System.currentTimeMillis());
    }

    public final void void_a(dc dc2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(this.G_a(dc2));
        eb.a().be = true;
        String[] stringArray = new String[1];
        stringArray[0] = et.cv;
        eb.a().a(stringArray, new Vector[1], vector);
        if (fd.var_dF_e != eb.a()) {
            eb.a().S();
        }
    }

    private void void_a(i i2, int n2) {
        byte[] byArray;
        String[] stringArray;
        Vector[] vectorArray;
        dp.i(i2);
        byte[] byArray2 = null;
        byte[] byArray3 = new byte[2];
        if (aX == 3) {
            byArray3[0] = 3;
            byArray3[1] = 8;
        }
        System.out.println("typeJoin: " + aX);
        switch (aX) {
            case 1: 
            case 6: {
                byte[] byArray4 = new byte[2];
                byArray4[0] = 10;
                byArray4[1] = 20;
                byArray2 = byArray4;
                Vector[] vectorArray2 = new Vector[2];
                vectorArray = vectorArray2;
                vectorArray2[0] = new Vector();
                vectorArray[1] = new Vector();
                String[] stringArray2 = new String[2];
                stringArray = stringArray2;
                stringArray2[0] = et.bC;
                stringArray[1] = et.bD;
                byArray3[0] = 1;
                byArray3[1] = 6;
                byArray = new byte[2];
                break;
            }
            case 2: 
            case 7: {
                byte[] byArray5 = new byte[2];
                byArray5[0] = 40;
                byArray5[1] = 50;
                byArray2 = byArray5;
                Vector[] vectorArray3 = new Vector[2];
                vectorArray = vectorArray3;
                vectorArray3[0] = new Vector();
                vectorArray[1] = new Vector();
                String[] stringArray3 = new String[2];
                stringArray = stringArray3;
                stringArray3[0] = et.bF;
                stringArray[1] = et.bE;
                byArray = new byte[2];
                byArray3[0] = 2;
                byArray3[1] = 7;
                break;
            }
            default: {
                Vector[] vectorArray4 = new Vector[1];
                vectorArray = vectorArray4;
                vectorArray4[0] = new Vector();
                String[] stringArray4 = new String[1];
                stringArray = stringArray4;
                stringArray4[0] = et.el;
                byArray = new byte[1];
            }
        }
        for (int i3 = 0; i3 < j.var_dQ_arr_a.length; ++i3) {
            byte by2;
            if (j.var_dQ_arr_a[i3].G == -2) continue;
            dQ dQ2 = j.var_dQ_arr_a[i3];
            int n3 = dQ2.G >= 0 ? ((a)j.var_dQ_arr_a[dQ2.G]).var_byte_b : ((a)dQ2).var_byte_b;
            if (dQ2 == null || dQ2.var_int_arr_a[0] <= 0 && dQ2.var_int_arr_a[1] <= 0 || i2.var_byte_b != n3 && n3 != 0 || byArray3[0] != dQ2.bl && byArray3[1] != dQ2.bl || dQ2.G <= -2) continue;
            if (byArray2 == null) {
                by2 = byArray[0];
                vectorArray[0].addElement(new ak(this, et.aP, new cy(this, dQ2), dQ2, by2));
                int n4 = 0;
                byArray[n4] = (byte)(byArray[n4] + 1);
                continue;
            }
            for (n3 = 0; n3 < vectorArray.length; ++n3) {
                if (byArray2[n3] != dQ2.bk) continue;
                by2 = byArray[n3];
                vectorArray[n3].addElement(new al(this, et.aP, new cz(this, dQ2), dQ2, by2));
                int n5 = n3;
                byArray[n5] = (byte)(byArray[n5] + 1);
            }
        }
        eb.a().S();
        eb.bg = true;
        eb.a().a(stringArray, vectorArray, null);
        eb.f_fd = n2;
        eb.a().dD();
        fd.eu();
        if (dk.dR == 57 && fd.bQ) {
            fd.var_eB_b = new eB();
            fd.var_eB_b.e(eb.var_eb_a);
        }
    }

    public final void K(int n2, int n3) {
        Object object;
        int n4;
        Object object2;
        int n5;
        if (fd.var_dF_e == eb.var_eb_a) {
            eb.a().i();
        }
        System.out.println("onWeddingStart 1111111111111");
        fd.cfr_renamed_1 = 1;
        eA = n2;
        eB = n3;
        aE = true;
        this.aZ = (byte)0;
        for (n5 = 0; n5 < var_java_util_Vector_al.size() - 1; ++n5) {
            object2 = (h)var_java_util_Vector_al.elementAt(n5);
            for (n4 = n5 + 1; n4 < var_java_util_Vector_al.size(); ++n4) {
                object = (h)var_java_util_Vector_al.elementAt(n4);
                if (((h)object2).f <= ((h)object).f) continue;
                var_java_util_Vector_al.setElementAt(object, n5);
                var_java_util_Vector_al.setElementAt(object2, n4);
                object2 = object;
            }
        }
        for (n5 = 0; n5 < dk.Y.size() - 1; ++n5) {
            object2 = (dE)dk.Y.elementAt(n5);
            if (((dE)object2).bi != 0) continue;
            for (n4 = n5 + 1; n4 < dk.Y.size(); ++n4) {
                object = (dE)dk.Y.elementAt(n4);
                if (((dE)object).bi != 0 || ((i)object2).ag <= ((i)object).ag) continue;
                dk.Y.setElementAt(object, n5);
                dk.Y.setElementAt(object2, n4);
                object2 = object;
            }
        }
        for (n5 = 0; n5 < dk.Y.size(); ++n5) {
            object2 = (dE)dk.Y.elementAt(n5);
            if (((dE)object2).bi != 0) continue;
            object = (i)object2;
            ((i)object).var_java_util_Vector_d.removeAllElements();
            if (((n)object).ag == n3) {
                Object object3 = object;
                ((dE)object3).H = ((n)object3).ai = 0;
                Object object4 = object;
                ((dE)object4).I = ((n)object4).aj = 8 * dk.C + dk.C / 2 - dk.C / 2;
                ((n)object).am = 2;
                this.aZ = (byte)1;
                ((i)object).g(2475, 20);
                ((i)object).g(2476, 10);
                ((i)object).g(300, 60);
                ((i)object).g(302, 70);
                ((i)object).v();
                continue;
            }
            if (((n)object).ag != n2) continue;
            Object object5 = object;
            ((dE)object5).H = ((n)object5).ai = 0;
            Object object6 = object;
            ((dE)object6).I = ((n)object6).aj = 8 * dk.C + dk.C / 2 + dk.C / 2;
            ((n)object).am = 2;
            this.aZ = (byte)1;
            ((i)object).g(2477, 20);
            ((i)object).g(2478, 10);
            ((i)object).v();
        }
        object = dk.b(n2);
        i i2 = dk.b(n3);
        dk.Y.removeElement(object);
        dk.Y.removeElement(i2);
        n4 = 0;
        for (int i3 = 0; i3 < dk.Y.size(); ++i3) {
            dE dE2 = (dE)dk.Y.elementAt(i3);
            if (dE2.bi != 0) continue;
            i i4 = (i)dE2;
            if (i4.ag == -100) continue;
            h h2 = (h)var_java_util_Vector_al.elementAt(n4 / 2);
            fd.hX = fd.hZ = h2.H - f.a().r + dk.C / 2;
            fd.hY = fd.eU = h2.I - f.a().s + dk.C / 2 + i3 % 2 * (dk.C - 5);
            ++n4;
            i4.i(fd.hX + f.a().r, fd.hY + f.a().s);
        }
        dk.Y.addElement(object);
        dk.Y.addElement(i2);
        dk.a(dk.Y);
        fd.eu();
        System.out.println("onWeddingStart 2222222222222222222: " + aE + "     " + this.aZ);
    }

    @Override
    public final void S() {
        this.o();
        super.S();
    }

    public static void b(short s2, int n2) {
        fd.eu();
        eb.bf = true;
        df df2 = df.a(j.var_java_util_Vector_e, s2);
        if (df2 != null) {
            if (df2.aQ == 5) {
                l.a().p(GameMidlet.l.ag);
            }
            GameMidlet.l.e(n2);
        }
    }

    public final void cM() {
        dp.a(GameMidlet.l.H, ((dE)GameMidlet.l).I, ((n)GameMidlet.l).N, GameMidlet.l.D);
    }

    public static void c(boolean bl2, String string) {
        if (bl2) {
            dj.a();
            dj.ci();
        }
        fd.w(string);
    }

    @Override
    public final void b(Graphics graphics) {
        int n2;
        fd.N(graphics);
        fd.var_dk_a.w(graphics);
        if (ai.size() > 0) {
            for (n2 = 0; n2 < ai.size(); ++n2) {
                ((aM)ai.elementAt(n2)).p(graphics);
            }
        }
        fd.var_dk_a.y(graphics);
        fd.N(graphics);
        if (this.an.size() != 0) {
            String string = (String)this.an.elementAt(0);
            n2 = this.ey - this.ex;
            if (n2 > 10) {
                n2 = 10;
            }
            int n3 = fd.var_int_C;
            for (int i2 = 0; i2 < n2; ++i2) {
                n3 >>= 1;
            }
            fd.var_fc_b.a(graphics, string, n3 + 3, 2, 0);
        }
        fd.N(graphics);
        fz.paint(graphics);
    }

    public static dp a() {
        if (g == null) {
            g = new dp();
        }
        return g;
    }

    @Override
    public final void o() {
        this.a = this.var_G_h = new G(et.ad, 0, this);
        this.M = dm.a().a(et.cK, new eT(this), 15);
        this.L = new G(fd.var_boolean_bP ? (fd.ii == 0 ? et.aP : et.ad) : "", 1, this);
        if (fd.ii > 0 && fd.var_eB_b == null) {
            this.a = this.L;
        }
        this.N = new G(et.ay, 2, this);
        this.var_G_O = new G(et.cS, 2);
    }

    public static void h(i i2) {
        if (i2 != null) {
            dP.a().aA(i2.ag);
            fd.w(et.ac + " " + i2.var_java_lang_String_a + "  " + et.af);
        }
    }

    private void o(String string) {
        this.an.addElement(string);
        if (this.ex == 0) {
            this.ex = this.ey;
        }
    }

    public static void a(short s2, String string, int n2, int n3, int n4) {
        fd.w(string);
        GameMidlet.l.e(n2);
        GameMidlet.l.g(n3);
        GameMidlet.l.K = n4;
        dQ dQ2 = j.dQ_a(s2);
        if (dQ2.G != -2) {
            el el2 = j.a(dQ2.bk, GameMidlet.l.var_java_util_Vector_b);
            if (el2 != null) {
                el2.P = s2;
            } else if (dQ2.bk == -1 && GameMidlet.l.var_short_n != -1) {
                GameMidlet.l.a(s2);
                l.a().p(GameMidlet.l.ag);
            } else {
                GameMidlet.l.a(new el(s2));
                GameMidlet.l.v();
            }
            GameMidlet.l.i(11);
            if (dQ2.bk == -1 && GameMidlet.l.var_short_n == -1) {
                GameMidlet.l.x();
                l.a().p(GameMidlet.l.ag);
            }
        }
        GameMidlet.aK = null;
    }

    public static void f(int n2, String string) {
        i i2;
        if (dk.dR != 24 && dk.dR != 53 && (i2 = dk.b(n2)) != null) {
            i2.var_D_a = null;
            i2.a(100, string, (byte)(n2 >= 2000000000 ? 1 : 0));
            if (n2 < 2000000000) {
                dw dw2 = dw.a();
                string = i2.var_java_lang_String_a + ": " + string;
                dw2.var_eA_a.v(string);
            }
        }
    }

    public static void b(Graphics graphics, String string, int n2, int n3, int n4) {
        graphics.drawImage(w, n2, n3 + 2, 17);
        int n5 = w.getWidth() - 4 * app.g.D;
        int n6 = n4 * n5 / 100;
        if (n6 > n5) {
            n6 = n5;
        }
        if (n6 < 0) {
            n6 = 0;
        }
        fd.d.a(graphics, string, n2 - 32 * app.g.D, n3 + 4 * app.g.D - app.g.f_j / 2, 1);
        n5 = n2 - 27 * app.g.D;
        dM.c(n5, n3 + 4 * app.g.D - 1, n6, 4 * app.g.D, 47084, graphics);
        dM.c(n5, n3 + 5 * app.g.D - 1, n6, 1 * app.g.D, 8575990, graphics);
        dM.c(n5 + n6, n3 + 4 * app.g.D - 1, 1, 4 * app.g.D, 13379, graphics);
        if (!string.equals("")) {
            fd.d.a(graphics, String.valueOf(n4), n2 + 29 * app.g.D + fd.d.a("100"), n3 + 4 * app.g.D - app.g.f_j / 2, 1);
        }
    }

    protected static void cO() {
        if (var_i_h != null) {
            fd.y(et.ac);
            dP.a().aB(dp.var_i_h.ag);
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                fI.fE();
                return;
            }
            case 2: {
                aY.a().X(dp.var_i_h.ag);
                return;
            }
            case 52: {
                if (fd.var_dF_e != dx.b || dk.dR != -1) break;
                fd.ev();
                aY.a().T(8);
            }
        }
    }

    public final void cQ() {
        if (this.aG) {
            this.aG = true;
            fd.ev();
            if (dx.a().aS == 2) {
                aY.a().m((byte)-1);
                return;
            }
            byte[] byArray = new byte[7];
            byArray[0] = 0;
            byArray[1] = 13;
            byArray[2] = 20;
            byArray[3] = 9;
            byArray[4] = 23;
            byArray[5] = 11;
            byArray[6] = 17;
            byte[] byArray2 = byArray;
            dP.a().N(byArray2[dx.a().aS], -1);
        }
    }

    public static void a(byte[] byArray, byte by2, byte by3, byte by4, Image image, short[] sArray, Vector vector, Vector vector2) {
        b = sArray;
        fd.cfr_renamed_1 = 0;
        T = by2;
        dk.af = vector;
        dk.ag = vector2;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        dk.q = new short[byArray.length];
        dk.aB = by4;
        dk.aC = (short)(byArray.length / by4);
        dk.t = image;
        if (image != null) {
            int[] nArray = new int[4];
            image.getRGB(nArray, 0, 2, 0, 0, 2, 2);
            dk.cO = nArray[0];
        }
        try {
            for (int i2 = 0; i2 < dk.q.length; ++i2) {
                dk.q[i2] = (short)byteArrayInputStream.read();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (by3 != dk.dV) {
            aY.a().n(by3);
            return;
        }
        fd.var_dk_a.cp();
    }

    protected final void cI() {
        dw.a().g(dp.var_i_h.ag, dp.var_i_h.var_java_lang_String_a);
        dw.a().a(this);
    }

    protected static void cH() {
        if (var_i_h != null) {
            dP.a().P(0, dp.var_i_h.ag);
        }
    }

    @Override
    public final void void_c(int n2) {
        E.a().a(n2, this);
        super.void_c(n2);
    }

    public static void ap(int n2) {
        ez = n2;
        eC = dk.dR;
        dp.a().cM();
        aY.a().T(8);
        fd.ev();
    }

    public static void a(dQ dQ2) {
        i = new i();
        ((n)new i()).N = (byte)0;
        dp.i.var_java_util_Vector_b = new Vector();
        int n2 = 0;
        for (int i2 = 0; i2 < GameMidlet.l.var_java_util_Vector_b.size(); ++i2) {
            el el2 = new el();
            new el().P = ((el)GameMidlet.l.var_java_util_Vector_b.elementAt((int)i2)).P;
            if (j.dQ_a((short)el2.P).bk == dQ2.bk) {
                el2.P = dQ2.aH;
                n2 = 1;
            }
            i.a(el2);
        }
        if (n2 == 0) {
            el el3 = new el();
            new el().P = dQ2.aH;
            i.a(el3);
            i.v();
        }
    }

    public final void a(byte by2, byte by3, short s2, short s3, Vector vector, Vector vector2, Vector vector3) {
        if (by3 == -1) {
            fd.b(et.bV, 52, null);
        } else {
            if (dk.dV == -1) {
                dk.af = vector2;
                dk.ag = vector3;
            }
            fd.et();
            T = by2;
            var_byte_O = by3;
            var_i_h = null;
            dk.var_dE_a = null;
            GameMidlet.l.P = 0;
            if (fd.bQ || by2 != dk.dR || by2 == dk.dR && dk.dV == -1 || dk.dV == -1 && (dk.dR == 14 || dk.dR == 15 || dk.dR == 16)) {
                GameMidlet.l.var_boolean_q = false;
                if (by2 != dk.dR) {
                    GameMidlet.l.H = s2;
                    ((dE)GameMidlet.l).I = s3;
                }
                dk.X.removeAllElements();
                fd.var_dk_a.ah(by2 + 1);
            } else {
                ai.removeAllElements();
                dk.Y.removeAllElements();
                dk.Z.removeAllElements();
                fd.aG.removeAllElements();
                dk.c(GameMidlet.l);
            }
            if (vector2 != null) {
                dk.cm();
            }
            if (dk.ea != -1) {
                GameMidlet.l.i(dk.ea, dk.dn);
                dk.dn = -1;
                dk.ea = -1;
            }
            if (dk.eh != -1) {
                GameMidlet.l.H = dk.eh;
                ((dE)GameMidlet.l).I = dk.ei;
                dk.ei = -1;
                dk.eh = -1;
                dp.a(GameMidlet.l.H, ((dE)GameMidlet.l).I, ((n)GameMidlet.l).N, 0);
            }
            fd.var_fd_b.eo();
            if (fd.var_dF_e != this) {
                if (dI.ad == 0) {
                    dp.a().S();
                } else {
                    dI.ad = 2;
                    ep.a().S();
                }
            }
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                n n2;
                dE dE2 = (dE)vector.elementAt(i2);
                if (dE2.bi == 0) {
                    n2 = (i)dE2;
                    n2.ai = n2.H;
                    n2.aj = ((dE)n2).I;
                    ((i)n2).var_byte_t = n2.N;
                    ((i)n2).v();
                    if (n2.ag == GameMidlet.l.ag) continue;
                    dp.f((i)n2);
                    dk.c((i)n2);
                    continue;
                }
                if (dE2.bi != 5) continue;
                n2 = (az)dE2;
                ((az)n2).bM = n2.H;
                ((az)n2).bN = ((dE)n2).I;
                dk.Y.addElement(n2);
            }
            if (t.x) {
                dp.a(t.c.H, t.c.I, ((n)GameMidlet.l).N, GameMidlet.l.D);
            } else {
                ((dE)GameMidlet.l).I += 1;
                this.cM();
            }
            dp.aj(GameMidlet.l.var_short_i);
            if (fd.ii == 0 && fd.var_eB_b == null) {
                this.a = this.var_G_h;
            }
            var_i_h = null;
            if (dk.dR != 25) {
                fd.eu();
            }
            fd.var_fd_b.sizeChanged(0, 0);
            if (fd.bQ) {
                if (dk.dR == 9 && app.eB.hH != 0) {
                    fd.var_eB_b = new eB();
                    fd.var_eB_b.ef();
                } else if (!t.x && dk.dR == 23) {
                    fd.var_eB_b = new eB();
                    fd.var_eB_b.eg();
                } else if (dk.dR == 25 && app.eB.hJ > 0) {
                    fd.var_eB_b = new eB();
                    fd.var_eB_b.d(g);
                }
                this.a = null;
                ((g)this).b = null;
            }
            ((n)GameMidlet.l).r = false;
            GameMidlet.l.D = (short)0;
            GameMidlet.l.am = 4;
            aC = false;
            aE = false;
            fd.var_aF_a = null;
            if (dk.dR == 108) {
                f.a().m();
                f.a().k();
            }
            if (fd.cfr_renamed_1 == 0) {
                fd.cfr_renamed_1 = 1;
            }
        }
        fH.a.fR();
        fF.ad(dk.dR, fv.a.B());
    }

    private static void f(i i2) {
        a a2;
        if ((a2 = j.a_a(i2.var_java_util_Vector_b, 50)) != null) {
            i2.var_byte_b = a2.var_byte_b;
        }
    }

    public static void b(int n2, short s2) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            i2.var_short_p = s2;
        }
    }

    public static void a(int n2, short s2) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            if (j.dQ_a((short)s2).bk == -1) {
                if (i2.var_short_n == s2) {
                    dT dT2 = dk.dT_a(i2.ag);
                    if (dT2 != null) {
                        dk.Y.removeElement(dT2);
                        i2.var_short_n = (short)-1;
                    }
                } else {
                    i2.a(s2);
                    l.a().p(i2.ag);
                }
            } else {
                el el2 = j.el_a(i2.var_java_util_Vector_b, s2);
                if (el2 != null) {
                    i2.var_java_util_Vector_b.removeElement(el2);
                } else {
                    i2.b(new el(s2));
                    i2.v();
                }
            }
            if (n2 == GameMidlet.l.ag) {
                if (fd.var_dF_e == eb.a()) {
                    eb.a().i();
                }
                GameMidlet.aK = null;
                fd.eu();
            }
            aC = false;
        }
    }

    public static void aj(int n2) {
        GameMidlet.l.i(n2);
        GameMidlet.l.var_short_k = GameMidlet.l.var_short_i;
        GameMidlet.l.var_short_j = (short)0;
        l.a().l(n2 + 100);
    }

    public static void cV() {
        dP.a().N(T, -1);
        aX = (byte)-1;
    }

    private void cK() {
        aE = false;
        this.aZ = (byte)0;
        for (int i2 = 0; i2 < dk.Y.size(); ++i2) {
            dE dE2 = (dE)dk.Y.elementAt(i2);
            if (dE2.bi != 0) continue;
            ((i)dE2).am = 4;
        }
    }

    @Override
    public final void i() {
        this.N.aT();
    }

    protected static void cN() {
        if (var_i_h != null && dp.var_i_h.P == 0) {
            dP.a().O(dp.var_i_h.ag, 101);
        }
    }

    public final void a(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        if (n4 == -1) {
            fd.w(string);
            return;
        }
        if (n2 == GameMidlet.l.ag) {
            System.out.println("onGiftGiving: ".concat(String.valueOf(n5)));
            GameMidlet.l.a(n6, n7, n8);
        }
        this.a(0, n2, n3, n4, 0);
    }

    public final void h(Vector vector) {
        if (vector.size() != 0) {
            Vector<ab> vector2 = new Vector<ab>();
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                er er2 = (er)vector.elementAt(i2);
                vector2.addElement(new ab(this, er2.O, new bD(this, er2), er2));
            }
            dm.a().f(vector2);
        }
    }

    public static boolean a(eu[] euArray) {
        int n2 = -1;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (!euArray[i2].g().equals("")) continue;
            n2 = i2;
        }
        if (!euArray[1].g().equals(euArray[2].g())) {
            n2 = 3;
        }
        if (euArray[0].g().equals(euArray[1].g())) {
            n2 = 4;
        }
        if (n2 != -1) {
            fd.w(et.w[n2]);
            return false;
        }
        return true;
    }

    public final void cE() {
        fd.ev();
        aX = (byte)-1;
        f_aY = (byte)-1;
        if (GameMidlet.im == 8) {
            this.cR();
            return;
        }
        aY.a().T(8);
    }

    public final void cT() {
        fd.a(et.aQ, new bE(this));
    }

    public static void a(byte by2) {
        GameMidlet.l.a(by2);
        l.a().l(by2);
    }

    public final void a(byte by2, int n2, String string, short[] sArray, int n3, String[] stringArray) {
        if (fd.var_dF_e != eb.a()) {
            dp.i(GameMidlet.l);
            if (n2 == 26) {
                if (var_i_h == null) {
                    return;
                }
                dp.i(var_i_h);
            } else {
                dp.i(GameMidlet.l);
            }
            Vector<dQ> vector = new Vector<dQ>();
            if (by2 == 0) {
                block28: {
                    Object object;
                    int n4;
                    if (sArray != null && sArray.length != 0) {
                        for (n4 = 0; n4 < sArray.length; ++n4) {
                            vector.addElement(j.dQ_a(sArray[n4]));
                        }
                    } else {
                        for (n4 = 0; n4 < j.var_dQ_arr_a.length; ++n4) {
                            object = j.var_dQ_arr_a[n4];
                            if (object == null || ((dQ)object).var_int_arr_a[0] <= 0 && ((dQ)object).var_int_arr_a[1] <= 0 || n2 != ((dQ)object).bl) continue;
                            vector.addElement((dQ)object);
                        }
                    }
                    if (n2 == 26) {
                        int n5;
                        Vector[] vectorArray = new Vector[6];
                        for (n4 = 0; n4 < 6; ++n4) {
                            vectorArray[n4] = new Vector();
                        }
                        int[] nArray = new int[6];
                        for (n5 = 0; n5 < vector.size(); ++n5) {
                            int n6;
                            dQ dQ2 = (dQ)vector.elementAt(n5);
                            object = "";
                            if (stringArray != null && stringArray.length > 0) {
                                object = stringArray[n5];
                            }
                            string = "T\u1eb7ng";
                            if (dQ2.bk == 20) {
                                vectorArray[0].addElement(new ah(this, string, new ci(this, dQ2, sArray != null ? sArray[n5] : -1, n2, (String)object, n3, nArray[0]), dQ2, sArray != null ? sArray[n5] : -1, nArray[0], n3, n2));
                                n6 = nArray[0];
                                int cfr_ignored_0 = nArray[0];
                                nArray[0] = n6 + 1;
                                continue;
                            }
                            if (dQ2.bk == 10) {
                                vectorArray[1].addElement(new ah(this, string, new ci(this, dQ2, sArray != null ? sArray[n5] : -1, n2, (String)object, n3, nArray[1]), dQ2, sArray != null ? sArray[n5] : -1, nArray[1], n3, n2));
                                n6 = nArray[1];
                                int cfr_ignored_1 = nArray[1];
                                nArray[1] = n6 + 1;
                                continue;
                            }
                            if (dQ2.bk != 52 && dQ2.bk != 53 && dQ2.bk != 5) {
                                if (dQ2.bk == 60) {
                                    vectorArray[3].addElement(new ah(this, string, new ci(this, dQ2, sArray != null ? sArray[n5] : -1, n2, (String)object, n3, nArray[3]), dQ2, sArray != null ? sArray[n5] : -1, nArray[3], n3, n2));
                                    n6 = nArray[3];
                                    int cfr_ignored_2 = nArray[3];
                                    nArray[3] = n6 + 1;
                                    continue;
                                }
                                if (dQ2.bk == 70) {
                                    vectorArray[4].addElement(new ah(this, string, new ci(this, dQ2, sArray != null ? sArray[n5] : -1, n2, (String)object, n3, nArray[4]), dQ2, sArray != null ? sArray[n5] : -1, nArray[4], n3, n2));
                                    n6 = nArray[4];
                                    int cfr_ignored_3 = nArray[4];
                                    nArray[4] = n6 + 1;
                                    continue;
                                }
                                vectorArray[5].addElement(new ah(this, string, new ci(this, dQ2, sArray != null ? sArray[n5] : -1, n2, (String)object, n3, nArray[5]), dQ2, sArray != null ? sArray[n5] : -1, nArray[5], n3, n2));
                                n6 = nArray[5];
                                int cfr_ignored_4 = nArray[5];
                                nArray[5] = n6 + 1;
                                continue;
                            }
                            vectorArray[2].addElement(new ah(this, string, new ci(this, dQ2, sArray != null ? sArray[n5] : -1, n2, (String)object, n3, nArray[2]), dQ2, sArray != null ? sArray[n5] : -1, nArray[2], n3, n2));
                            n6 = nArray[2];
                            int cfr_ignored_5 = nArray[2];
                            nArray[2] = n6 + 1;
                        }
                        n5 = 0;
                        for (int i2 = 0; i2 < vectorArray.length; ++i2) {
                            if (vectorArray[i2].size() <= 0) continue;
                            ++n5;
                        }
                        String[] stringArray2 = new String[6];
                        stringArray2[0] = "\u00c1o";
                        stringArray2[1] = "Qu\u1ea7n";
                        stringArray2[2] = "Trang s\u1ee9c";
                        stringArray2[3] = "N\u00f3n";
                        stringArray2[4] = "C\u1ea7m tay";
                        stringArray2[5] = "Kh\u00e1c";
                        String[] stringArray3 = stringArray2;
                        byte[] byArray = new byte[6];
                        byArray[0] = 0;
                        byArray[1] = 1;
                        byArray[2] = 2;
                        byArray[3] = 3;
                        byArray[4] = 4;
                        byArray[5] = 5;
                        byte[] byArray2 = byArray;
                        Vector[] vectorArray2 = new Vector[n5];
                        byte[] byArray3 = new byte[n5];
                        String[] stringArray4 = new String[n5];
                        n3 = 0;
                        int n7 = 0;
                        while (true) {
                            if (n7 >= vectorArray.length) {
                                eb.a().S();
                                eb.bg = true;
                                eb.a().a(stringArray4, vectorArray2, null);
                                break block28;
                            }
                            if (vectorArray[n7].size() > 0 || n7 == 5) {
                                if (n7 == 5) {
                                    int n8 = vectorArray[5].size();
                                    for (n4 = 0; n4 < am.size(); ++n4) {
                                        dg dg2 = (dg)am.elementAt(n4);
                                        vectorArray[5].addElement(new O(this, et.cL, new bJ(this, n4, dg2.U), n4, dg2, n8));
                                    }
                                }
                                vectorArray2[n3] = vectorArray[n7];
                                byArray3[n3] = byArray2[n7];
                                stringArray4[n3] = stringArray3[n7];
                                ++n3;
                            }
                            ++n7;
                        }
                    }
                    Vector<ah> vector2 = new Vector<ah>();
                    for (n4 = 0; n4 < vector.size(); ++n4) {
                        dQ dQ3 = (dQ)vector.elementAt(n4);
                        String string2 = "";
                        if (stringArray != null && stringArray.length > 0) {
                            string2 = stringArray[n4];
                        }
                        object = n2 == 100 ? et.dE : (n2 == 26 ? "T\u1eb7ng" : et.ba);
                        vector2.addElement(new ah(this, (String)object, new ci(this, dQ3, sArray != null ? sArray[n4] : -1, n2, string2, n3, n4), dQ3, sArray != null ? sArray[n4] : -1, n4, n3, n2));
                    }
                    if (vector2.size() > 0) {
                        eb.a().S();
                        eb.bg = true;
                        String[] stringArray5 = new String[1];
                        stringArray5[0] = string;
                        Vector[] vectorArray = new Vector[1];
                        vectorArray[0] = vector2;
                        eb.a().a(stringArray5, vectorArray, null);
                    }
                }
                fd.eu();
            }
        }
    }

    public static void a(int n2, int n3, int n4, int n5, short s2) {
        i i2 = dk.b(n2);
        if (n2 != GameMidlet.l.ag && !aE && i2 != null) {
            if (i2.var_boolean_q && i2.P == 0) {
                i2.var_boolean_q = false;
                i2.i(n3, n4);
                i2.D = s2;
            }
            if (((n)i2).L == -3) {
                ((n)i2).L = (byte)0;
            }
            i2.Q = -1;
            if (i2.P == 0) {
                h h2 = new h(n3, n4, n5);
                new h(n3, n4, n5).e = s2;
                i2.var_java_util_Vector_d.addElement(h2);
            }
        }
    }

    public static void i(i i2) {
        i = new i();
        new i().var_java_util_Vector_b = new Vector();
        ((n)dp.i).N = (byte)0;
        dp.i.var_byte_b = i2.var_byte_b;
        dp.i.var_short_h = i2.var_short_h;
        for (int i3 = 0; i3 < i2.var_java_util_Vector_b.size(); ++i3) {
            el el2 = new el();
            new el().P = ((el)i2.var_java_util_Vector_b.elementAt((int)i3)).P;
            i.a(el2);
        }
    }

    protected final void cP() {
        i i2 = GameMidlet.l;
        if (fd.var_dF_e != dm.var_dm_a) {
            eb.a().be = true;
            String[] stringArray = new String[2];
            stringArray[0] = et.dh;
            stringArray[1] = et.am;
            Vector[] vectorArray = new Vector[2];
            vectorArray[0] = this.a(GameMidlet.aK, i2.ag, 1);
            vectorArray[1] = this.java_util_Vector_a(i2, 0);
            eb.a().a(stringArray, vectorArray, null);
            eb.a().a(this.a(i2.var_java_util_Vector_b, 0, 0, false), 1);
            eb.a().a(this.a(GameMidlet.aK, 1, 0, true), 0);
            if (fd.var_dF_e != eb.a()) {
                eb.a().S();
            }
        }
    }

    public static void a(byte by2, int n2, short s2, int n3, short s3, short s4) {
        az az2 = new az(by2, s2, n3);
        az2.a(n2, s3, s4);
        dk.Y.addElement(az2);
        dk.a(dk.X);
    }

    public final void a(int n2, int n3, int n4, String string, int n5) {
        if (n4 == -1) {
            fd.w(string);
            return;
        }
        this.a(1, n2, n3, n4, n5);
    }

    public final void cR() {
        if (GameMidlet.l.var_byte_b == 0) {
            if (!aW.al) {
                ef.a().S();
                fd.eu();
                return;
            }
        } else {
            if (fd.var_dF_e != dw.var_dw_a && fd.var_dF_e != dK.var_dK_a) {
                fd.cfr_renamed_1 = 0;
            }
            if (!this.aG) {
                aY.a().T(9);
                aY.a().m((byte)0);
                return;
            }
            int n2 = 16 * app.g.D;
            dk.dV = -1;
            aL.i(et.bx);
            int n3 = n2;
            aT aT2 = aT.a("ct", n3, n3);
            aL.h();
            Vector<ec> vector = new Vector<ec>();
            byte[] byArray = new byte[884];
            int n4 = 0;
            InputStream inputStream = v.java_io_InputStream_a(et.java_lang_String_d() + "/citiMap");
            try {
                for (int i2 = 0; i2 < 26; ++i2) {
                    for (int i3 = 0; i3 < 34; ++i3) {
                        byArray[i2 * 34 + i3] = (byte)inputStream.read();
                        if (byArray[i2 * 34 + i3] != 69) continue;
                        ec ec2 = new ec();
                        new ec().bu = (byte)i3;
                        ec2.bv = (byte)i2;
                        ec2.aM = (short)(n4 + 819);
                        ec2.u = et.E[n4];
                        vector.addElement(ec2);
                        ++n4;
                    }
                }
                inputStream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            dk.dR = -1;
            dx.f_aL = true;
            dx.a().a(aT2, byArray, vector, (byte)34, 16 * app.g.D, new G(et.aP, new cU(this)));
            dx.a().a = new cd(this);
            dx.a().aS = 3;
            dx.a().S();
            fd.eu();
            if (dx.var_be_d != null && dx.bh == 0 && !fd.bQ) {
                dx.var_be_d.aT();
                dx.bh = (byte)1;
            }
        }
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 0: {
                l.a().m(GameMidlet.l.ag);
                fd.ev();
                return;
            }
            case 1: {
                app.bb.bb_a().bR();
                return;
            }
            case 2: {
                aY.a().X(n3);
                return;
            }
            case 3: {
                dp.a().void_a(GameMidlet.l, 0);
                return;
            }
            case 4: {
                dp.a().void_a(GameMidlet.l, 1);
            }
        }
    }

    public static void a(int n2, Vector vector) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            i2.var_java_util_Vector_c = vector;
            i2.C = (short)0;
        }
    }

    public static void d(int n2, byte by2) {
        if (n2 == GameMidlet.l.ag) {
            GameMidlet.l.var_short_o = by2;
            return;
        }
        i i2 = dk.b(n2);
        if (i2 != null) {
            i2.var_short_o = by2;
        }
    }

    public static String c() {
        return et.bI + ": " + fd.a(GameMidlet.l.var_int_arr_b[0]) + et.aU;
    }

    public static void an(int n2) {
        app.bb.bb_a().var_byte_p = (byte)n2;
        if (GameMidlet.l.var_byte_p != n2 && GameMidlet.l.var_byte_p != -1) {
            app.bb.bb_a().bR();
            return;
        }
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.dU, 0));
        vector.addElement(new G(et.dV, 1));
        dr.a().a(vector, 2);
    }

    public final void e(i i2) {
        dp.f(i2);
        i2.v();
        i2.var_boolean_q = true;
        i i3 = dk.b(i2.ag);
        if (i3 != null) {
            dk.Y.removeElement(i3);
        }
        dk.c(i2);
    }

    public final void a(i i2, String string) {
        if (hS.W(i2.ag)) {
            return;
        }
        eA eA2 = new eA(et.az, -2, new G(et.af, new bg(this, i2)), new G(et.cV, new bh(this, i2)), false);
        eA2.v(string);
        dw dw2 = dw.a();
        eA2.var_boolean_bC = true;
        dw2.b(eA2);
        if (fd.var_dF_e != dw.a()) {
            dF.fo += 1;
        }
    }

    protected final void cJ() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < 4; ++i2) {
            G g2 = dm.a().a(et.D[i2], new co(this, i2), i2 + 7);
            vector.addElement(g2);
        }
        dm.a().t = null;
        dm.a().f(vector);
    }

    public final void a(int n2, dc dc2, i i2, String string, short s2, byte by2, byte by3, String string2, short s3, String string3) {
        if (n2 == GameMidlet.l.ag) {
            dp.r(GameMidlet.var_dc_b.Q, dc2.Q);
            dp.r(GameMidlet.var_dc_b.aE, dc2.aE);
            dp.r(GameMidlet.var_dc_b.aI, dc2.aI);
            dp.r(GameMidlet.var_dc_b.aO, dc2.aO);
            dp.r(GameMidlet.var_dc_b.aH, dc2.aH);
            dp.r(GameMidlet.var_dc_b.aN, dc2.aN);
            GameMidlet.var_dc_b = dc2;
        }
        fd.eu();
        i i3 = dk.b(n2);
        if (i3 != null && aF) {
            aF = false;
            Vector vector = new Vector();
            if (i3.ag != GameMidlet.l.ag) {
                vector = this.java_util_Vector_a(i3, 0);
            }
            Vector<G> vector2 = new Vector<G>();
            String string4 = et.bI + ": " + fd.a(GameMidlet.l.var_int_arr_b[0], GameMidlet.l.var_int_arr_b[2], GameMidlet.l.K, 1);
            er er2 = new er(string4, fd.d.a(string4));
            dT dT2 = dk.dT_a(i3.ag);
            eN eN2 = new eN(null, null, i3, dT2, er2);
            ((n)i3).N = (byte)0;
            vector2.addElement(eN2);
            if (i2 != null) {
                i2.var_short_s = i3.var_short_s;
                u u2 = new u(this, "", null, string, i3, i2, s2, by2, by3, string2);
                vector2.addElement(u2);
            }
            if (GameMidlet.l.ag != i3.ag) {
                vector2.addElement(this.G_a(dc2));
            }
            if (fd.var_dF_e != dm.var_dm_a) {
                eb.a().be = true;
                if (GameMidlet.l.ag == i3.ag) {
                    if (i2 != null) {
                        String[] stringArray = new String[2];
                        stringArray[0] = et.cv;
                        stringArray[1] = et.ab;
                        eb.a().a(stringArray, new Vector[2], vector2);
                        if (s3 != -1) {
                            eb.a().a(new G(string3, new eQ(this, s3)), 1);
                        }
                    } else {
                        String[] stringArray = new String[1];
                        stringArray[0] = et.cv;
                        eb.a().a(stringArray, new Vector[1], vector2);
                    }
                } else if (i2 != null) {
                    String[] stringArray = new String[4];
                    stringArray[0] = et.cv;
                    stringArray[1] = et.ab;
                    stringArray[2] = et.cW;
                    stringArray[3] = et.cv;
                    Vector[] vectorArray = new Vector[4];
                    vectorArray[0] = null;
                    vectorArray[1] = null;
                    vectorArray[2] = null;
                    vectorArray[3] = vector;
                    eb.a().a(stringArray, vectorArray, vector2);
                    if (s3 != -1) {
                        eb.a().a(new G(string3, new eP(this, s3)), 1);
                    }
                } else {
                    String[] stringArray = new String[3];
                    stringArray[0] = et.cv;
                    stringArray[1] = et.cW;
                    stringArray[2] = et.cv;
                    Vector[] vectorArray = new Vector[3];
                    vectorArray[0] = null;
                    vectorArray[1] = null;
                    vectorArray[2] = vector;
                    eb.a().a(stringArray, vectorArray, vector2);
                }
                if (fd.var_dF_e != eb.a()) {
                    eb.a().S();
                }
            }
        }
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                fI.fE();
                return;
            }
            case 1: {
                if (aE) break;
                dm.a().cC();
                return;
            }
            case 2: {
                this.cE();
                return;
            }
            case 3: {
                dp.cU();
            }
        }
    }

    public static void a(aC aC2) {
        if (dk.var_java_util_Vector_ae == null) {
            dk.var_java_util_Vector_ae = new Vector();
        }
        dk.var_java_util_Vector_ae.addElement(aC2);
    }

    public static void ak(int n2) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            i2.s();
            i2.var_boolean_h = true;
            aM aM2 = aO.a(n2);
            if (aM2 != null) {
                ai.removeElement(aM2);
            }
        }
    }

    public final void a(byte by2, Vector vector, Vector vector2, Vector vector3) {
        byte[] byArray = new byte[7];
        byArray[0] = 59;
        byArray[1] = 60;
        byArray[2] = 58;
        byArray[3] = 104;
        byArray[4] = 105;
        byArray[5] = 101;
        byArray[6] = 102;
        byte[] byArray2 = byArray;
        dk.af = vector2;
        dk.ag = vector3;
        fd.var_dk_a.ah(byArray2[by2]);
        if (vector2 != null) {
            dk.cm();
        }
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            n n2;
            dE dE2 = (dE)vector.elementAt(i2);
            if (dE2.bi == 0) {
                n2 = (i)dE2;
                n2.ai = n2.H;
                n2.aj = ((dE)n2).I;
                ((i)n2).var_byte_t = n2.N;
                ((i)n2).v();
                if (n2.ag == GameMidlet.l.ag) continue;
                dp.f((i)n2);
                dk.c((i)n2);
                continue;
            }
            if (dE2.bi != 5) continue;
            n2 = (az)dE2;
            ((az)n2).bM = n2.H;
            ((az)n2).bN = ((dE)n2).I;
            dk.Y.addElement(n2);
        }
        if (t.x) {
            dp.a(t.c.H, t.c.I, ((n)GameMidlet.l).N, GameMidlet.l.D);
        } else {
            ((dE)GameMidlet.l).I += 1;
            this.cM();
        }
        dp.aj(GameMidlet.l.var_short_i);
        if (fd.bQ && byArray2[by2] == 101) {
            fd.var_eB_b = new eB();
            fd.var_eB_b.eh();
        }
    }

    protected final void cS() {
        eu[] euArray = new eu[3];
        for (int i2 = 0; i2 < 3; ++i2) {
            euArray[i2] = new eu();
            euArray[i2].aQ(2);
        }
        euArray[0].g(true);
        G g2 = new G(et.dr, new bs(this, euArray));
        de.a().a(euArray, et.dq, et.b, g2);
        fd.var_aF_a = de.a();
    }

    public final void q(byte by2) {
        if (aX == -1) {
            this.cM();
            System.out.println("doJoinShop: ".concat(String.valueOf(by2)));
            fd.ev();
            aX = by2;
            aY.a().T(8);
        }
    }

    public static void a(int n2, int n3, int n4, int n5) {
        if (!(GameMidlet.im != 9 && GameMidlet.im != 11 || aE)) {
            GameMidlet.l.ai = n2;
            GameMidlet.l.aj = n3;
            dP.a().b(n2, n3, n4, n5);
        }
    }

    public static void J(int n2, int n3) {
        az az2;
        int n4 = 0;
        while (true) {
            if (n4 >= dk.Y.size()) {
                az2 = null;
                break;
            }
            dE dE2 = (dE)dk.Y.elementAt(n4);
            if (dE2.bi == 5) {
                az az3 = (az)dE2;
                if (az3.ck == n2) {
                    az2 = az3;
                    break;
                }
            }
            ++n4;
        }
        if (az2 != null) {
            az2.A(n3);
        }
    }

    public final Vector java_util_Vector_a(i i2, int n2) {
        i i3 = new i();
        new i().var_java_lang_String_a = i2.var_java_lang_String_a;
        i3.e(i2.a());
        i3.ag = i2.ag;
        i3.var_short_n = i2.var_short_n;
        i3.var_short_o = i2.var_short_o;
        for (int i4 = 0; i4 < i2.var_java_util_Vector_b.size(); ++i4) {
            el el2 = (el)i2.var_java_util_Vector_b.elementAt(i4);
            dQ dQ2 = j.dQ_a(el2.P);
            if (dQ2 == null || dQ2.bk == 30 || dQ2.bk == 40) continue;
            i3.a(el2);
        }
        if (i3.var_short_n != -1) {
            el el3 = new el(i3.var_short_n);
            new el(i3.var_short_n).bI = (byte)(100 - i3.var_short_o);
            i3.var_java_util_Vector_b.addElement(el3);
        }
        new Vector();
        return this.a(i3.var_java_util_Vector_b, i3.ag, 0);
    }

    public final void al(int n2) {
        if (var_i_h != null) {
            a a2 = (a)j.dQ_a((short)n2);
            fd.a(a2.var_int_arr_a[0], a2.var_int_arr_a[1], new bK(this, a2), new bL(this, a2), null);
        }
    }

    public final void cW() {
        this.void_c(3, -1);
    }

    public final Vector a(Vector vector, int n2, int n3) {
        Vector<an> vector2 = new Vector<an>();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            el el2 = (el)vector.elementAt(i2);
            dQ dQ2 = j.dQ_a(el2.P);
            String string = null;
            if (!(n2 != GameMidlet.l.ag || j.boolean_a((int)dQ2.bk) && n3 == 0)) {
                string = n3 == 1 ? et.dl : et.dj;
            }
            an an2 = new an(this, string, new ao(this, el2, n2, n3, i2), el2, i2, n3);
            vector2.addElement(an2);
        }
        return vector2;
    }

    private void a(int n2, int n3, int n4, int n5, int n6) {
        block12: {
            i i2;
            i i3;
            block14: {
                block13: {
                    i3 = dk.b(n3);
                    i2 = dk.b(n4);
                    if (i3 == null || i2 == null || i3.P != 0 || i2.P != 0) break block12;
                    i3.M = i2.ag;
                    i3.L = i3.ag;
                    i2.L = i3.ag;
                    i2.M = i2.ag;
                    if (n3 == GameMidlet.l.ag) {
                        GameMidlet.l.aj = ((dE)i2).I;
                        n3 = GameMidlet.l.H < i2.H ? i2.H - 15 : i2.H + 15;
                        GameMidlet.l.ai = n3;
                        dp.a(n3, ((dE)i2).I, ((n)GameMidlet.l).N, GameMidlet.l.D);
                    }
                    if (n4 == GameMidlet.l.ag) {
                        dp.a(GameMidlet.l.H, ((dE)GameMidlet.l).I, ((n)i3).N == 0 ? n.M : 0, GameMidlet.l.D);
                    }
                    if (n2 != 1) break block13;
                    i2.Q = -1;
                    switch (n5) {
                        case 0: {
                            i2.P = i3.P = -3;
                            this.o(i3.var_java_lang_String_a + " " + et.cT + i2.var_java_lang_String_a);
                            break;
                        }
                        case 100: {
                            if (i2.P == 0) {
                                i3.P = -2;
                                i2.P = -2;
                                i3.var_java_util_Vector_d.removeAllElements();
                                i2.var_java_util_Vector_d.removeAllElements();
                                i3.var_i_a = i2;
                                i3.void_e(i2.H, ((dE)i2).I + 5);
                                break;
                            }
                            break block14;
                        }
                        case 101: {
                            if (i2.P == 0) {
                                i3.P = 11;
                                i2.P = 11;
                                i3.var_java_util_Vector_d.removeAllElements();
                                i2.var_java_util_Vector_d.removeAllElements();
                                i3.var_i_a = i2;
                                if (i3.H < i2.H) {
                                    i3.void_e(i2.H - 20, ((dE)i2).I + 2);
                                    break;
                                }
                                i3.void_e(i2.H + 20, ((dE)i2).I + 2);
                                break;
                            }
                            break block14;
                        }
                        case 102: 
                        case 103: {
                            i2.P = i3.P = 12;
                            i2.var_short_q = i3.var_short_q = (short)n6;
                            this.o(i3.var_java_lang_String_a + " " + et.cL + " " + i2.var_java_lang_String_a);
                            break;
                        }
                        default: {
                            this.o(i3.var_java_lang_String_a + " t\u1eb7ng qu\u00e0 " + i2.var_java_lang_String_a);
                            break;
                        }
                    }
                    break block14;
                }
                i3.P = 9;
                i2.P = 8;
                i2.Q = -1;
                i2.N = n5;
                dQ dQ2 = j.dQ_a((short)n5);
                this.o(i3.var_java_lang_String_a + " " + et.dX + " " + dQ2.var_java_lang_String_a + " " + et.dW + " " + i2.var_java_lang_String_a);
            }
            i2.var_short_k = i2.var_short_i;
            i2.var_short_j = (short)0;
            i3.var_short_k = i3.var_short_i;
            i3.var_short_j = (short)0;
        }
    }

    private G G_a(dc dc2) {
        return new eO(this, null, null, dc2);
    }

    protected final void cG() {
        if (var_i_h != null) {
            dp.am(100);
        }
    }

    protected final void b(df df2) {
        fd.a(et.bG, new bl(this, df2));
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        fA.paint(graphics);
        if (fd.var_eB_b == null || !app.eB.bE) {
            super.paint(graphics);
        }
        fd.L(graphics);
    }

    public static void cL() {
        int n2 = 0;
        switch (f_aY) {
            case 0: {
                n2 = 3;
                break;
            }
            case 1: {
                n2 = 7;
                break;
            }
            case 2: {
                n2 = 21;
                break;
            }
            case 3: {
                n2 = 22;
                break;
            }
            case 4: {
                n2 = 21;
                break;
            }
            case 5: {
                n2 = 22;
            }
        }
        aY.a().R(n2);
    }

    public final G a(Vector vector, int n2, int n3, boolean bl2) {
        G g2 = new G(et.cD, new bx(this, vector, n2, n3));
        if (bl2) {
            return new G(et.ad, new by(this, g2, vector));
        }
        return g2;
    }

    public static void g(i i2) {
        el el2;
        if ((el2 = j.a(((a)j.dQ_a((short)((short)i2.N))).bk, i2.var_java_util_Vector_b)) == null) {
            i2.a(new el((short)i2.N));
            i2.v();
            return;
        }
        el2.P = (short)i2.N;
    }

    public static void ao(int n2) {
        dp.b(j.dQ_a((short)n2));
    }

    public final void c(int[] nArray) {
        if (fH.c(nArray)) {
            return;
        }
        dN.a().d(nArray);
        dN.a().c(this);
    }

    public final void b(byte by2, int n2) {
        fd.eu();
        i i2 = dk.b(n2);
        if (i2 != null) {
            if (by2 == 0) {
                fd.a(et.ed + i2.var_java_lang_String_a + ". " + et.ee, new bO(this, n2));
                return;
            }
            if (by2 == 1) {
                f_dk = n2;
                aY.a().T(11);
                fd.ev();
            }
        }
    }

    public static void am(int n2) {
        dP.a().O(dp.var_i_h.ag, n2);
    }

    public static void c(int n2, byte by2) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            if (by2 >= 100) {
                i2.i(by2 - 100);
                i2.var_short_k = i2.var_short_i;
                i2.var_short_j = (short)0;
                return;
            }
            i2.a(by2);
        }
    }

    public static void b(dQ dQ2) {
        fd.a(dQ2.var_int_arr_a[0], dQ2.var_int_arr_a[1], new cp(dQ2), new cq(dQ2), null);
    }

    public static void I(int n2, int n3) {
        el el2;
        i i2;
        if (n2 != GameMidlet.l.ag && (i2 = dk.b(n2)) != null && (el2 = j.el_a(i2.var_java_util_Vector_b, n3)) != null) {
            i2.var_java_util_Vector_b.removeElement(el2);
        }
    }

    public static void cU() {
        if (GameMidlet.l.var_java_util_Vector_b != null) {
            GameMidlet.l.var_java_util_Vector_b.removeAllElements();
        }
        dk.dT = -1;
        dk.o = null;
        dk.C = 24;
        en.a().dO();
        dl.a().S();
        dl.a().cq();
        dI.aQ = false;
        dI.ad = 0;
        dj.W = null;
        dk.Y.removeAllElements();
        GameMidlet.l = new i();
        GameMidlet.var_dc_b = new dc();
        fd.aH.removeAllElements();
        app.aX.a().var_cS_a = null;
    }

    @Override
    public final void p() {
        fA.b();
        if (fd.aj && fd.a(0, 0, fd.var_int_C, 0)) {
            fd.aj = false;
            aY.a().S(GameMidlet.l.ag);
        }
        if (fd.var_eB_b == null || !app.eB.bE) {
            super.p();
        }
        fd.var_dk_a.cj();
        GameMidlet.l.r();
    }

    @Override
    public final void d(String string) {
        if (!string.trim().equals("")) {
            if (string.indexOf("dmw") != -1) {
                if (var_i_h != null) {
                    aY.a().e(dp.var_i_h.ag, string);
                    return;
                }
            } else {
                if (string.indexOf("ptw") == 0 && var_i_h != null && dp.var_i_h.var_D_a != null && dp.var_i_h.var_D_a.var_java_lang_String_arr_b != null) {
                    String string2 = string + " (";
                    for (int i2 = 0; i2 < dp.var_i_h.var_D_a.var_java_lang_String_arr_b.length; ++i2) {
                        string2 = string2 + " " + dp.var_i_h.var_D_a.var_java_lang_String_arr_b[i2];
                    }
                    string2 = string2 + ").";
                    aY.a().e(dp.var_i_h.ag, string2);
                    return;
                }
                dP.a().p(string);
            }
        }
    }
}

