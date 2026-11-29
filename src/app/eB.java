package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class eB
extends g {
    public static int hJ;
    private int H;
    private static short[] w;
    private static dF a;
    public static int hE;
    public byte av = (byte)0;
    private int hD;
    private String[][] m;
    private static byte[] G;
    private static int hF;
    private String[][] j;
    private String[][] f_f;
    private static int hG;
    private static int hI;
    private static byte[] F;
    public static int hH;
    private static int hL;
    public static boolean bF;
    private String[][] f_g;
    private int I;
    private static short[] x;
    private String[][] k;
    private String[][] e;
    public static boolean bE;
    private String[][] i;
    private static int hK;
    private int gs;
    private String[][] h;
    private String[][] l;

    public eB() {
        bF = false;
        bE = true;
        this.H = 10;
        this.hD = 0;
        this.b = new G("", new bu(this));
        ((g)this).a = new G(et.en, new bW(this));
    }

    static {
        hE = 0;
        hF = 0;
        bE = false;
        hG = 0;
        hH = 0;
        hI = 0;
        hJ = 0;
        hK = 0;
        hL = 0;
        bF = false;
        byte[] byArray = new byte[5];
        byArray[0] = 3;
        byArray[1] = 7;
        byArray[2] = 4;
        byArray[3] = 1;
        byArray[4] = 5;
        G = byArray;
    }

    public static void em() {
        fd.bQ = true;
        hL = 0;
        hJ = 0;
        hE = 0;
        hH = 0;
        hG = 0;
        hF = 0;
        bF = false;
        bE = false;
    }

    private void ed() {
        this.gs = this.e[this.hD].length * g.f_j + (g.f_E << 1);
        if (this.gs < (g.f_j << 1) + (g.f_E << 1)) {
            this.gs = (g.f_j << 1) + (g.f_E << 1);
        }
        this.I = 5;
    }

    public static boolean j(int n2) {
        if (bF) {
            return true;
        }
        switch (dk.dR) {
            case 9: {
                if (hH - 1 >= F.length || n2 != F[hH - 1]) break;
                return true;
            }
            case 23: {
                if (hI - 1 >= F.length || n2 != F[hI - 1]) break;
                return true;
            }
            case 25: {
                if (hJ > F.length || n2 != F[hJ - 1]) break;
                return true;
            }
            case 57: {
                if (hF > F.length || n2 != F[hF - 1]) break;
                return true;
            }
        }
        return false;
    }

    public final void eh() {
        if (this.l == null) {
            this.l = et.java_lang_String_arr_arr_d();
        }
        fd.var_eB_b.a(this.l[hK]);
        hK += 1;
    }

    public final void ee() {
        if (hG == G.length + 1) {
            fd.var_eB_b = null;
            fd.bQ = false;
            return;
        }
        if (this.h == null) {
            this.h = et.java_lang_String_arr_arr_a();
        }
        a = dx.b;
        bE = true;
        if (hG < G.length) {
            dx.a().aS = G[hG];
        }
        fd.var_eB_b.a(this.h[hG]);
        hG += 1;
    }

    public static void el() {
        int n2;
        if ((n2 = hL) < 3) {
            n2 = 0;
        } else if (n2 == 3) {
            n2 = 1;
        } else if (n2 == 4) {
            n2 = 2;
        }
        if (n2 < w.length) {
            fd.var_eB_b = new eB();
            fd.var_eB_b.ei();
        }
    }

    private void a(String[] stringArray) {
        this.e = new String[stringArray.length][];
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            this.e[i2] = fd.d.java_lang_String_arr_a(stringArray[i2], fd.var_int_C - (this.H << 1) - 35 * g.D);
        }
        this.ed();
        bE = true;
    }

    public final void eg() {
        if (this.j == null) {
            this.j = et.c();
        }
        a = dp.g;
        short[] sArray = new short[3];
        w = sArray;
        sArray[0] = 865;
        eB.w[1] = 445;
        eB.w[2] = 95;
        byte[] byArray = new byte[5];
        byArray[0] = 57;
        byArray[1] = 104;
        byArray[2] = 58;
        byArray[3] = 100;
        byArray[4] = 107;
        F = byArray;
        if (hI != 0) {
            if (hI == w.length) {
                this.T(640, 150);
                return;
            }
            f.a().a(w[hI] * g.D, 20 * g.D);
            f.e = true;
            es es2 = new es(-9, w[hI], 50, 20);
            dk.X.addElement(es2);
            dk.a(dk.X);
        }
        fd.var_eB_b.a(this.j[hI]);
        hI += 1;
    }

    @Override
    public final void p() {
        if (bE) {
            super.p();
        }
        if (bE && a == fd.var_dF_e && fd.var_ds_a == null && fd.var_av_a == null) {
            if (this.e != null) {
                boolean n2 = false;
                fd.i[8] = n2;
                fd.i[6] = n2;
                fd.i[4] = n2;
                fd.i[2] = n2;
            }
            if (this.e != null && this.hD < this.e.length - 1 && fd.var_dF_e != eb.a()) {
                fd.bJ = false;
                fd.bI = false;
                fd.aj = false;
            }
        }
    }

    public final void ef() {
        if (this.i == null) {
            this.i = et.b();
        }
        a = dp.g;
        short[] sArray = new short[3];
        w = sArray;
        sArray[0] = 180;
        eB.w[1] = 312;
        eB.w[2] = 720;
        byte[] byArray = new byte[3];
        byArray[0] = 108;
        byArray[1] = 100;
        byArray[2] = 107;
        F = byArray;
        if (hH != 0) {
            if (hH == w.length) {
                this.T(288, 150);
                return;
            }
            f.a().a(w[hH] * g.D, 20 * g.D);
            f.e = true;
        }
        if (hH != 0) {
            es es2 = new es(-9, w[hH], 50, 20);
            dk.X.addElement(es2);
            dk.a(dk.X);
        }
        fd.var_eB_b.a(this.i[hH]);
        hH += 1;
    }

    public final void ej() {
        if (this.f_f == null) {
            this.f_f = et.h();
        }
        a = dp.g;
        if (hE == 0) {
            byte[] byArray = new byte[1];
            byArray[0] = 56;
            F = byArray;
        } else {
            if (hE == this.f_f.length) {
                this.T(170, 170);
                return;
            }
            if (hE < 4) {
                short[] sArray = new short[3];
                sArray[0] = 12;
                sArray[1] = 480;
                sArray[2] = 230;
                w = sArray;
                short[] sArray2 = new short[3];
                sArray2[0] = 110;
                sArray2[1] = 110;
                sArray2[2] = 12;
                x = sArray2;
                f.a().a(w[hE - 1] * g.D, x[hE - 1] * g.D);
                f.e = true;
                es es2 = new es(-9, w[hE - 1], x[hE - 1], 20);
                dk.X.addElement(es2);
                dk.a(dk.X);
            } else {
                f.e = false;
            }
        }
        fd.var_eB_b.a(this.f_f[hE]);
        hE += 1;
    }

    static void a(eB eB2) {
        if (eB2.hD < eB2.e.length - 1) {
            eB2.hD += 1;
            bE = true;
            eB2.ed();
            if (dk.dR == 23) {
                if (hI == 1 && eB2.hD == eB2.e.length - 1) {
                    f.a().a(w[0], 20);
                    f.e = true;
                    es es2 = new es(-9, w[hI - 1], 50, 20);
                    dk.X.addElement(es2);
                    dk.a(dk.X);
                    return;
                }
            } else if (dk.dR == 9 && hH == 1 && eB2.hD == eB2.e.length - 1) {
                eB2.ef();
                return;
            }
        } else if (eB2.hD == eB2.e.length - 1) {
            f.e = false;
            if (100 == dk.dR) {
                fd.var_eB_b = null;
                return;
            }
            if (fd.var_dF_e == dx.b && eB2.h != null && hG == eB2.h.length) {
                eB2.ee();
                return;
            }
            if (dk.dR == 24) {
                if (hL == 3 || hL == 4 || hL == 5 || hL == 6) {
                    eB.ek();
                    fd.var_eB_b = new eB();
                    fd.var_eB_b.ei();
                    bE = true;
                    return;
                }
                if (hL == 7 && bE && !bF) {
                    eB2.T(470, 168);
                    return;
                }
            } else if (dk.dR == 25) {
                if (hJ == eB2.k.length - 1) {
                    fd.var_eB_b = null;
                }
            } else if (dk.dR == 13) {
                eB2.hD = 0;
                if (!bF) {
                    eB2.ej();
                    return;
                }
            }
            eB2.I = 5;
            bE = false;
        }
    }

    public final void d(dF dF2) {
        if (this.k == null) {
            this.k = et.java_lang_String_arr_arr_e();
        }
        a = dF2;
        if (hJ == 0) {
            short[] sArray = new short[4];
            sArray[0] = 372;
            sArray[1] = -1;
            sArray[2] = -1;
            sArray[3] = 220;
            w = sArray;
            short[] sArray2 = new short[4];
            sArray2[0] = 25;
            sArray2[1] = -1;
            sArray2[2] = -1;
            sArray2[3] = 25;
            x = sArray2;
            byte[] byArray = new byte[4];
            byArray[0] = 52;
            byArray[1] = -1;
            byArray[2] = -1;
            byArray[3] = 24;
            F = byArray;
        } else if (hJ == this.k.length) {
            this.T(170, 150);
            return;
        }
        if (hJ == 1) {
            eB.ek();
        }
        es es2 = new es(-9, w[hJ], x[hJ], 20);
        dk.X.addElement(es2);
        dk.a(dk.X);
        f.a().a(w[hJ] * g.D, 20 * g.D);
        f.e = true;
        fd.var_eB_b.a(this.k[hJ]);
        hJ += 1;
    }

    private void ei() {
        int n2;
        if (this.m == null) {
            this.m = et.java_lang_String_arr_arr_f();
        }
        a = aJ.var_aJ_a;
        if (hL == 0) {
            short[] sArray = new short[5];
            sArray[0] = (short)(aJ.aJ_a().c[0].H * dk.C + 12);
            sArray[1] = (short)(aJ.var_h_k.H + 12);
            sArray[2] = (short)aJ.cD;
            sArray[3] = (short)aJ.var_eq_a.H;
            sArray[4] = (short)(aJ.var_h_l.H + 12);
            w = sArray;
            short[] sArray2 = new short[5];
            sArray2[0] = 36;
            sArray2[1] = 36;
            sArray2[2] = (short)(aJ.cE + 15);
            sArray2[3] = 36;
            sArray2[4] = 36;
            x = sArray2;
        }
        if ((n2 = hL) < 3) {
            n2 = 0;
        } else if (n2 == 3) {
            n2 = 1;
        } else if (n2 == 4) {
            n2 = 2;
        } else if (n2 == 5) {
            n2 = 3;
        } else if (n2 == 6) {
            n2 = 4;
        }
        if (hL < 3 || hL == 4 || hL == 5) {
            es es2 = new es(-9, w[n2], x[n2], 20);
            dk.X.addElement(es2);
            dk.a(dk.X);
        }
        f.a().a(w[n2] * g.D, 36 * g.D);
        f.e = true;
        fd.var_eB_b.a(this.m[hL]);
        hL += 1;
        ((g)aJ.aJ_a()).a = null;
    }

    private void T(int n2, int n3) {
        this.hD = 0;
        bF = true;
        eB.ek();
        es es2 = new es(-9, n2, n3, 20);
        dk.X.addElement(es2);
        dk.a(dk.X);
        f.a().a(n2 * g.D, n3 * g.D);
        f.e = true;
        String[] stringArray = et.java_lang_String_arr_a();
        fd.var_eB_b.a(stringArray);
    }

    public final void e(dF dF2) {
        if (this.f_g == null) {
            this.f_g = et.g();
        }
        a = dF2;
        if (hF == 0) {
            short[] sArray = new short[1];
            sArray[0] = 192;
            w = sArray;
            byte[] byArray = new byte[1];
            byArray[0] = 56;
            F = byArray;
            es es2 = new es(-9, w[hF] + 12, 135, 20);
            dk.X.addElement(es2);
            dk.a(dk.X);
            f.a().a(w[hF] + 12, 130 * g.D);
        } else {
            if (hF == this.f_g.length) {
                this.T(180, 240);
                return;
            }
            f.e = true;
        }
        fd.var_eB_b.a(this.f_g[hF]);
        hF += 1;
    }

    private static void ek() {
        for (int i2 = 0; i2 < dk.X.size(); ++i2) {
            dE dE2 = (dE)dk.X.elementAt(i2);
            if (dE2.bi != 1 || ((es)dE2).fc != -9) continue;
            dk.X.removeElement(dE2);
            --i2;
        }
    }

    @Override
    public final void void_b() {
    }

    @Override
    public final void paint(Graphics graphics) {
        if (a == fd.var_dF_e && fd.var_ds_a == null && fd.var_av_a == null) {
            fd.N(graphics);
            graphics.translate(0, (int)fd.var_byte_bP);
            if (bE || fd.ia % 20 > 2) {
                app.D.a(graphics, this.H, this.I, fd.var_int_C - (this.H << 1), this.gs, 16777215, 1, (byte)0);
                if (this.e != null && this.e[this.hD] != null) {
                    int n2 = 0;
                    if (this.e[this.hD].length == 1) {
                        n2 = 2;
                    }
                    for (int i2 = 0; i2 < this.e[this.hD].length; ++i2) {
                        fd.d.a(graphics, this.e[this.hD][i2], this.H + (fd.var_int_C - (this.H << 1)) / 2, this.I + this.gs / 2 - this.e[this.hD].length * g.f_j / 2 + i2 * g.f_j - n2, 2);
                    }
                    this.av = (byte)(this.av + 1);
                    if (this.av >= 8) {
                        this.av = (byte)0;
                    }
                    if (fd.var_dF_e == dx.b) {
                        graphics.translate(-dx.aR + dx.a().H, -dx.aP + dx.a().I);
                    } else {
                        graphics.translate(-f.a().r, -f.a().s);
                    }
                }
            }
            if (bE) {
                super.paint(graphics);
                if (fd.ia % 10 > 5 || fd.ii > 0) {
                    fc fc2 = fd.var_fc_b;
                    if (fd.ii > 0) {
                        fc2 = fd.var_fc_c;
                    }
                    fc2.a(graphics, et.ax, fd.l[1].H + dF.bO / 2, fd.l[1].I + fd.fp / 2 - g.k / 2, 2);
                }
            }
        }
    }
}

