package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dD
extends av {
    private int I;
    private long var_long_a = -1L;
    private String O = "";
    private long w;
    private int ca;
    private Vector var_java_util_Vector_a = new Vector();
    private int dg;
    private int aM;
    private int fh;
    private int fi;
    private long v;
    private Vector as;
    private int aF;
    private int bj = 0;
    private int C;
    public static aT z;
    private int fk;
    private int H;
    private int fj;
    public boolean aP = false;
    private int fl;

    public dD() {
        this.ca = 0;
        this.aM = 0;
        this.fj = 0;
        this.fk = 0;
        this.fl = 0;
        this.fh = g.f_j;
    }

    static {
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case -2: {
                dp.a().cT();
                return;
            }
            case -1: {
                this.aP = false;
                fd.var_av_a = null;
                return;
            }
        }
        fd.var_dF_e.d(n2, n3);
    }

    private void N(int n2) {
        if (this.aM > 0) {
            G g2;
            this.bj += n2;
            if (this.bj < 0) {
                this.bj = this.aM - 1;
            }
            if (this.bj >= this.aM) {
                this.bj = 0;
            }
            this.b = g2 = (G)this.var_java_util_Vector_a.elementAt(this.bj);
        }
    }

    public final void d(boolean bl2) {
        int n2;
        this.aP = bl2;
        this.aF = this.as.size() * this.fh + 20;
        if (this.aP) {
            this.aF += 25 * g.D + 4;
            this.fi += 25 * g.D + 4;
        }
        if (this.aF < (n2 = this.dg * 3 + (g.D - 1) * 15)) {
            this.aF = n2;
        }
        this.I = fd.id - fd.fp - this.aF - 10;
        this.v = fd.p();
    }

    public final void a(String string, G g2, Vector vector) {
        if (!fx.e(string = fL.j(string))) {
            this.b(string, g2, vector);
        }
    }

    public final void b(String string, G g2, Vector vector) {
        if (E.z) {
            E.a().aR();
        }
        this.dg = dF.fh;
        this.aP = false;
        this.O = string;
        this.b = g2;
        this.bj = 0;
        this.var_java_util_Vector_a = vector;
        if (vector != null) {
            G g3;
            this.b = g3 = (G)vector.elementAt(this.bj);
            if (g3 != null) {
                this.b.var_be_a = g3.var_be_a;
                this.b.ag = g3.ag;
                this.b.var_g_a = g3.var_g_a;
            }
            this.fl = 0;
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                g2 = (G)vector.elementAt(i2);
                if (fd.var_fc_a.a(g2.k) <= this.fl) continue;
                this.fl = fd.var_fc_a.a(g2.k) + (fd.var_boolean_bP ? this.C / 3 : 0);
            }
        } else {
            this.w = System.currentTimeMillis() / 100L;
        }
        this.aM = 0;
        if (this.var_java_util_Vector_a != null) {
            this.aM = this.var_java_util_Vector_a.size();
        }
        this.ca = 0;
        this.var_long_a = -1L;
        this.dh();
        fd.var_av_a = fd.var_dD_a;
    }

    public final void dh() {
        this.C = fd.var_int_C - 80;
        if (fd.var_int_C < 200) {
            this.C = fd.var_int_C - 40;
            if (fd.var_int_C <= 128) {
                this.C = fd.var_int_C - 10;
            }
        }
        if (this.O.equals(et.ac)) {
            this.C = fd.ib;
        }
        this.as = fd.var_fc_c.java_util_Vector_a(this.O, this.C - 16);
        this.aF = this.as.size() * this.fh + 20;
        this.fi = 0;
        if (this.b != null) {
            this.aF += this.dg + 15 * g.D;
            this.fi += this.dg + 15 * g.D;
        }
        if (this.aF < this.dg * 3 + (g.D - 1) * 15) {
            this.aF = this.dg * 3 + (g.D - 1) * 15;
        }
        this.H = fd.ib - this.C / 2;
        this.I = fd.id - fd.fp - this.aF - 10;
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        if (System.currentTimeMillis() / 100L - this.w >= 5L) {
            fd.var_dq_a.a(graphics, this.H, this.I, this.C, this.aF, dM.j[0], dM.j[1], 0);
            if (this.b != null) {
                dM.c(this.H + 1, this.I + this.aF - (this.dg + 15 * g.D - 4), this.C - 2, this.dg, 15530985, graphics);
            }
            if (this.aP) {
                z.a(this.ca, this.H + this.C / 2, this.I + 4 + (this.aF - this.fi) / 2 + this.as.size() * g.f_j / 2 + (this.aF - (4 + (this.aF - this.fi) / 2 + this.as.size() * g.f_j / 2)) / 2, 0, 3, graphics);
            }
            if (this.aM > 0) {
                G g2 = (G)this.var_java_util_Vector_a.elementAt(this.bj);
                fd.var_fc_a.a(graphics, g2.k, fd.ib, this.I + this.aF - (this.dg + 15 * g.D - 4) + this.dg / 2 - g.f_l / 2, 2);
                if (this.aM > 1) {
                    fd.var_dq_a.b(graphics, fd.ib - this.fl / 2 - 11, (fd.ii != 2 ? g.f_l / 2 : 0) + this.I + this.aF - (this.dg + 15 * g.D - 4) + dF.fh / 2 + 1 + (fd.ii == 1 ? -7 : 0) + (fd.ii == 0 ? -3 : 0), 17 + this.fl, this.fj / 3, this.fk / 3);
                }
            } else if (this.b != null) {
                fd.var_fc_a.a(graphics, this.b.k, fd.ib, this.I + this.aF - (this.dg + 15 * g.D - 4) + this.dg / 2 - g.f_l / 2, 2);
            }
            for (int i2 = 0; i2 < this.as.size(); ++i2) {
                fd.var_fc_c.a(graphics, (String)this.as.elementAt(i2), fd.ib, this.I + 4 + (this.aF - this.fi) / 2 - this.as.size() * g.f_j / 2 + i2 * g.f_j, 2);
            }
        }
    }

    @Override
    public final void p() {
        block20: {
            block22: {
                int n2;
                int n3;
                block21: {
                    if (this.aP) {
                        this.ca += 1;
                        if (this.ca >= 8) {
                            this.ca = 0;
                        }
                        if ((long)fd.p() - this.v > 30L) {
                            String string = "";
                            for (n3 = 0; n3 < this.as.size(); ++n3) {
                                string = string + (String)this.as.elementAt(n3) + " ";
                            }
                            fd.b(string, -2, null);
                        }
                    }
                    if (this.var_long_a != -1L && System.currentTimeMillis() / 100L - this.var_long_a > 0L) {
                        fd.var_boolean_arr_g[5] = true;
                    }
                    if (this.fj > 0) {
                        this.fj -= 1;
                    }
                    if (this.fk > 0) {
                        this.fk -= 1;
                    }
                    if (fd.k(4)) {
                        this.N(-1);
                        this.fj = 5;
                    } else if (fd.k(6)) {
                        this.N(1);
                        this.fk = 5;
                    }
                    if (!fd.bJ) break block20;
                    n2 = 0;
                    if (this.var_java_util_Vector_a != null && this.var_java_util_Vector_a.size() > 0) {
                        G g2 = (G)this.var_java_util_Vector_a.elementAt(this.bj);
                        n2 = fd.var_fc_a.a(g2.k) + 20;
                    } else if (this.b != null) {
                        n2 = fd.var_fc_a.a(this.b.k) + 20;
                    }
                    if (this.b == null || !fd.a(fd.ib - (n2 *= g.D) / 2, this.I + this.aF - (this.dg + 18 * g.D - 4), n2, this.dg)) break block21;
                    fd.eu();
                    dD dD2 = this;
                    dD2.b(dD2.b);
                    break block22;
                }
                if (!fd.a(this.H + 1, this.I + this.aF - (this.dg + 18 * g.D - 4), this.C - 2, this.dg)) break block20;
                n3 = fd.ib - fd.hX;
                if (n3 > n2 / 2) {
                    this.N(-1);
                    this.fj = 5;
                } else if (n3 < -n2 / 2) {
                    this.N(1);
                    this.fk = 5;
                }
            }
            fd.bJ = false;
        }
        super.p();
    }
}

