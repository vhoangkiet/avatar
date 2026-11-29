package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class aM {
    public byte aA;
    int c;
    private h[] f_g;
    private h[] f_f;
    private boolean ah;
    private int aD;
    private h p;
    private int I;
    int cL;
    boolean af;
    boolean ag;
    public i var_i_e;
    h[] var_h_arr_e;
    private int bW;
    int cN;
    private h o;
    private int aC;
    private int cK;
    private int cO;
    int cM;
    private int cP;
    h[] d;
    private h n;
    private static int cI;
    public static int[] i;
    boolean ae;
    private int cJ = 1;

    public aM() {
        int n2;
        this.aA = (byte)9;
        this.cK = 0;
        this.c = cI;
        this.aC = -8;
        this.cL = 0;
        this.cM = -1;
        this.bW = 25;
        this.cN = -1;
        this.ae = false;
        this.af = false;
        this.ag = false;
        this.ah = false;
        this.I = 0;
        this.cP = 0;
        this.aD = 0;
        this.aA = (byte)(7 + v.g(4));
        this.f_g = new h[2];
        for (n2 = 0; n2 < 2; ++n2) {
            this.f_g[n2] = new h(-10, 0, n2 * 15);
        }
        this.f_f = new h[2];
        this.f_f[0] = new h();
        this.f_f[1] = new h();
        this.d = new h[this.aA];
        this.var_h_arr_e = new h[this.aA];
        for (n2 = 0; n2 < this.aA; ++n2) {
            this.d[n2] = new h();
            this.var_h_arr_e[n2] = new h();
        }
        this.n = new h(0, 0, -1);
        this.o = new h(0, 0, -1);
        this.p = new h();
    }

    static {
        cI = 10;
        int[] nArray = new int[2];
        nArray[0] = 12577266;
        nArray[1] = 10341591;
        i = nArray;
    }

    public final void bC() {
        block43: {
            int n2;
            int n3;
            int n4;
            aM aM2;
            block44: {
                int n5;
                int n6;
                int n7;
                int n8;
                block45: {
                    block48: {
                        block46: {
                            block49: {
                                aM aM3;
                                block47: {
                                    if (this.var_i_e == null) break block43;
                                    this.aD += 1;
                                    if (this.aD >= 6) {
                                        this.aD = 0;
                                    }
                                    aM2 = this;
                                    if (this.cK == 0) break block44;
                                    if (this.cL != 1) break block45;
                                    for (n4 = 1; n4 < aM2.aA - 2; ++n4) {
                                        aM2.d[n4].I += 6;
                                    }
                                    aM3 = aM2;
                                    if (!aM2.ah || aM2.cN <= 0) break block46;
                                    aM2.I += 1;
                                    if (aM2.I >= 2) break block47;
                                    for (n3 = 1; n3 < aM3.aA; ++n3) {
                                        aM3.d[n3].H -= 6;
                                    }
                                    break block48;
                                }
                                if (aM2.I <= 4 || aM2.I >= 8) break block49;
                                for (n3 = 1; n3 < aM3.aA; ++n3) {
                                    aM3.d[n3].H += 6;
                                }
                                break block48;
                            }
                            if (aM2.I <= 14) break block48;
                            aM2.cP -= 1;
                            if (aM2.cP >= 0) break block48;
                            aM2.I = 0;
                        }
                        aM2.cP = v.g(20);
                    }
                    if (aM2.c == cI) {
                        aM2.c = 7;
                    }
                }
                int n9 = 0;
                n3 = aM2.aA - 1;
                n2 = 1;
                if (aM2.af) {
                    n2 = 0;
                }
                for (n8 = 1; n8 < aM2.aA - aM2.cL * n2; ++n8) {
                    n7 = v.a(aM2.d[n8].H, aM2.d[n8].I, aM2.d[n8 - 1].H, aM2.d[n8 - 1].I);
                    if (n7 <= aM2.c + 1) continue;
                    n9 = 1;
                    n6 = n7 - aM2.c;
                    n7 = v.a(aM2.d[n8 - 1].H - aM2.d[n8].H, -(aM2.d[n8 - 1].I - aM2.d[n8].I));
                    n5 = n6 * v.d(v.e(n7)) >> 10;
                    n7 = -(n6 * v.c(v.e(n7))) >> 10;
                    aM2.d[n8].H += n5;
                    aM2.d[n8].I += n7;
                }
                if (aM2.d[n3].I < ((dE)aM2.var_i_e).I + aM2.var_i_e.var_byte_o + 5) {
                    aM2.d[n3].H += 10;
                    aM2.d[n3].I += aM2.aC;
                    aM2.aC += 1;
                }
                if (!aM2.af) {
                    for (n8 = n3 - 1; n8 > 0; --n8) {
                        n7 = v.a(aM2.d[n8].H, aM2.d[n8].I, aM2.d[n8 + 1].H, aM2.d[n8 + 1].I);
                        if (n7 <= aM2.c + 1) continue;
                        n9 = 1;
                        n6 = v.a(aM2.d[n8 + 1].H - aM2.d[n8].H, -(aM2.d[n8 + 1].I - aM2.d[n8].I));
                        n5 = (n7 -= aM2.c) * v.d(v.e(n6)) >> 10;
                        n7 = -(n7 * v.c(v.e(n6))) >> 10;
                        aM2.d[n8].H += n5;
                        aM2.d[n8].I += n7;
                    }
                }
                if (n9 == 0) {
                    aM2.cL = 1;
                }
            }
            if (this.cM != -1) {
                this.cM += 1;
                if (fd.ia % 4 == 2) {
                    if (((n)this.var_i_e).L == 2) {
                        ((n)this.var_i_e).L = (byte)13;
                        if (this.cM > 16) {
                            this.bB();
                            this.cM = -1;
                        }
                    } else {
                        ((n)this.var_i_e).L = (byte)2;
                    }
                }
            }
            aM2 = this;
            if (this.ae) {
                if (this.c > 4 && fd.ia % 6 == 3) {
                    this.c -= 1;
                }
                if (!this.af && fd.ia % 6 == 3 && this.var_i_e != GameMidlet.l) {
                    if (((n)this.var_i_e).L == 2) {
                        this.L(1);
                    } else {
                        this.L(0);
                    }
                }
                if (this.af && this.c <= 4) {
                    this.c = 2;
                    n4 = 0;
                    if (!this.ah) {
                        for (n3 = 0; n3 < aM2.aA - 1; ++n3) {
                            h h2 = aM2.d[n3];
                            if (v.h(aM2.d[n3 + 1].H - h2.H) <= 1) continue;
                            ++n4;
                        }
                    }
                    if (n4 == 0 && !aM2.ah) {
                        aM2.n.J = -2;
                        aM2.ah = true;
                    }
                }
            }
            if (this.ag && (((n)this.var_i_e).L == 2 || ((n)this.var_i_e).L == 13)) {
                aM aM4 = this;
                aM4.a(aM4.var_i_e);
                this.ag = false;
            }
            if (this.cL != 0) {
                aM2 = this;
                for (n4 = 0; n4 < 2; ++n4) {
                    if (aM2.f_g[n4].J == 0 || aM2.f_g[n4].H == -10) {
                        aM2.f_g[n4].H = aM2.var_h_arr_e[aM2.aA - 2].H;
                        aM2.f_g[n4].I = aM2.var_h_arr_e[aM2.aA - 2].I;
                    }
                    aM2.f_g[n4].J = aM2.ae ? (aM2.f_g[n4].J += 2) : (aM2.f_g[n4].J += 1);
                    if (aM2.f_g[n4].J <= aM2.bW + (aM2.ae ? 10 : 0)) continue;
                    aM2.f_g[n4].J = 0;
                }
            }
            if (!this.af && this.cL == 1) {
                if (this.n.J == -1) {
                    this.o.H = this.p.H = this.d[this.aA - 1].H;
                    this.n.H = this.p.H;
                    this.o.I = this.p.I = this.d[this.aA - 1].I;
                    this.n.I = this.p.I;
                    this.n.J = 0;
                    this.cO = -1;
                }
                n4 = this.p.H - this.o.H;
                n3 = this.p.I - this.o.I;
                if (this.cO > 0) {
                    this.cO -= 1;
                }
                if ((this.cO <= 0 || this.ae) && fd.ia % 2 == 1) {
                    if (v.h(n4) > 0) {
                        this.p.H = n4 > 0 ? (this.p.H -= 1) : (this.p.H += 1);
                        this.d[this.aA - 1].H = this.p.H;
                    }
                    if (v.h(n3) > 0) {
                        this.p.I = n3 > 0 ? (this.p.I -= 1) : (this.p.I += 1);
                        this.d[this.aA - 1].I = this.p.I;
                    }
                }
                if (v.h(n4) <= 0 && v.h(n3) <= 0) {
                    this.cO = 50 + v.g(100);
                    this.o.H = this.n.H + 10 - v.g(20);
                    this.o.I = this.n.I + v.g(6);
                }
            }
            this.cJ = ((n)this.var_i_e).N == 0 ? 1 : -1;
            for (n2 = 0; n2 < this.aA; ++n2) {
                n4 = this.d[n2].H - this.var_i_e.H;
                if (n2 != this.aA - 2 || v.h(this.var_h_arr_e[n2].H - (this.var_i_e.H + this.cJ * n4)) > 1) {
                    this.var_h_arr_e[n2].H = this.var_i_e.H * g.D + this.cJ * n4;
                }
                this.var_h_arr_e[n2].I = this.d[n2].I;
            }
        }
    }

    public final void p(Graphics graphics) {
        if (!this.ag && this.cM == -1) {
            int n2;
            if (g.D > 1) {
                graphics.translate(0, ((dE)this.var_i_e).I);
            }
            if (this.cL != 0 && !this.af && this.f_g[0].H > 0 && this.f_g[0].H > f.a().r && this.f_g[0].H < f.a().r + fd.var_int_C) {
                graphics.setColor(i[dk.var_byte_ae]);
                for (n2 = 0; n2 < 2; ++n2) {
                    graphics.drawRoundRect(this.f_g[n2].H - this.f_g[n2].J / 2, this.f_g[n2].I - this.f_g[n2].J / 4, this.f_g[n2].J, this.f_g[n2].J / 2, this.f_g[n2].J, this.f_g[n2].J);
                }
            }
            graphics.setColor(8685448);
            if (this.var_h_arr_e[0].H > f.a().r && this.var_h_arr_e[0].H < f.a().r + fd.var_int_C || this.var_h_arr_e[this.aA - 1].H > f.a().r && this.var_h_arr_e[this.aA - 1].H < f.a().r + fd.var_int_C) {
                for (n2 = 0; n2 < this.aA - 1 - this.cL; ++n2) {
                    if (this.var_h_arr_e[n2 + 1].I >= ((dE)this.var_i_e).I + this.var_i_e.var_byte_o + 20) continue;
                    graphics.drawLine(this.var_h_arr_e[n2].H, this.var_h_arr_e[n2].I, this.var_h_arr_e[n2 + 1].H, this.var_h_arr_e[n2 + 1].I);
                }
                if (this.cL == 0 && this.var_h_arr_e[this.aA - 1].I < ((dE)this.var_i_e).I + this.var_i_e.var_byte_o + 10) {
                    dM.c(this.var_h_arr_e[this.aA - 1].H, this.var_h_arr_e[this.aA - 1].I, 2, 2, 0, graphics);
                }
                int n3 = this.var_h_arr_e[this.aA - 2].H;
                int n4 = this.var_h_arr_e[this.aA - 2].I;
                graphics.drawImage(aO.a().q, n3, n4, 3);
                if (this.af && this.cN > 0) {
                    dS dS2;
                    int n5 = 0 + this.aD / 3;
                    n3 = this.var_h_arr_e[this.aA - 2].H + 2;
                    n4 = this.var_h_arr_e[this.aA - 2].I + 4;
                    aO.a().var_aT_n.a(n5, n3, n4, 0, 24, graphics);
                    if (fd.ia % 10 > 5 && (dS2 = (dS)j.dQ_a((short)this.cN)) != null) {
                        dS2.c(graphics, this.var_i_e.H * g.D, ((dE)this.var_i_e).I - 55 * g.D, 3);
                    }
                }
            }
            if (g.D > 1) {
                graphics.translate(0, -((dE)this.var_i_e).I);
            }
        }
    }

    public final void bA() {
        this.cK = 0;
        this.cL = 0;
        this.aC = -(10 + v.g(4));
        this.cM = -1;
        this.ae = false;
        this.af = false;
        this.ah = false;
    }

    public final void bB() {
        this.cK += 1;
        this.c = cI;
        for (int i2 = 0; i2 < this.aA; ++i2) {
            this.d[i2].H = this.f_f[1].H;
            this.d[i2].I = this.f_f[1].I;
        }
    }

    public final void L(int n2) {
        this.d[0].H = this.f_f[n2].H;
        this.d[0].I = this.f_f[n2].I;
        if (n2 == 1) {
            ((n)this.var_i_e).L = (byte)13;
            return;
        }
        ((n)this.var_i_e).L = (byte)2;
    }

    public final void a(i i2) {
        this.var_i_e = i2;
        this.cJ = ((n)i2).N == 0 ? 1 : -1;
        this.bA();
        this.cM = 0;
        this.cN = 0;
        dQ dQ2 = j.a_a(i2.var_java_util_Vector_b, 70);
        if (((dQ)dQ2).G >= 0) {
            dQ2 = j.dQ_a(((dQ)dQ2).G);
        }
        a a2 = (a)dQ2;
        da da2 = j.var_da_arr_a[a2.var_short_arr_a[3]];
        da da3 = j.var_da_arr_a[a2.var_short_arr_a[14]];
        int n2 = i2.H;
        int n3 = ((dE)i2).I + i2.var_byte_o;
        this.f_f[0].H = n2 + a2.var_byte_arr_a[3] * g.D + da2.au * g.D;
        this.f_f[0].I = n3 + a2.var_byte_arr_b[3] * g.D - 5 * (g.D - 1);
        this.f_f[1].H = n2 + a2.var_byte_arr_a[14] * g.D + da3.au * g.D;
        this.f_f[1].I = n3 + a2.var_byte_arr_b[14] * g.D - 5 * (g.D - 1);
        this.n.J = -1;
        if (i2.ag == GameMidlet.l.ag) {
            dp.a();
            app.dp.a((byte)13);
        }
    }
}

