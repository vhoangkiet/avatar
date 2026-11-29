package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dr
extends ds {
    public int eK;
    private int dc;
    private int H;
    public int eJ;
    private int cP;
    private int bT;
    private static dr var_dr_a;
    private int A;
    private boolean aI;
    public static aT v;
    private int eM;
    private long s;
    private int aM;
    public static cf var_cf_a;
    private int aO;
    private int aP;
    public int eI;
    private long d;
    private int cZ;
    private int I;
    private int aE;
    private int eH;
    private long r;
    public int eL;
    private boolean aH = false;
    private int z;
    private Vector var_java_util_Vector_a;
    private int aS;

    public dr() {
        this.aM = 0;
        this.I = 0;
        this.aI = false;
        this.o();
    }

    static {
    }

    @Override
    public final void void_b() {
        if (this.eM != 0) {
            this.eM += -this.eM >> 1;
        }
        if (this.eM == -1) {
            this.eM = 0;
        }
        if (this.bT != 0) {
            if (this.aP < 0 || this.aP > this.aE) {
                this.bT -= this.bT / 4;
                this.aP += this.bT / 20;
                if (this.bT / 10 <= 1) {
                    this.bT = 0;
                }
            }
            if (this.aP < 0) {
                if (this.aP < -this.H / 2) {
                    this.aP = -this.H / 2;
                    this.aO = 0;
                    this.bT = 0;
                }
            } else if (this.aP > this.aE) {
                if (this.aP < this.aE + this.H / 2) {
                    this.aP = this.aE + this.H / 2;
                    this.aO = this.aE;
                    this.bT = 0;
                }
            } else {
                this.aP += this.bT / 10;
            }
            this.aO = this.aP;
            this.bT -= this.bT / 10;
            if (this.bT / 10 == 0) {
                this.bT = 0;
            }
        } else if (this.aP < 0) {
            this.aO = 0;
        } else if (this.aP > this.aE) {
            this.aO = this.aE;
        }
        if (this.aP != this.aO) {
            this.z = this.aO - this.aP << 2;
            this.A += this.z;
            this.aP += this.A >> 4;
            this.A &= 15;
        }
        if (this.dc > this.eJ) {
            int n2 = this.dc - this.eJ >> 2;
            if (n2 <= 0) {
                n2 = 1;
            }
            this.dc -= n2;
        }
        this.dc = this.eJ;
    }

    @Override
    public final void p() {
        super.p();
        ++this.d;
        int n2 = 0;
        if (!fd.k(2) && !fd.k(4)) {
            if (fd.k(8) || fd.k(6)) {
                n2 = 1;
                this.aS += 1;
                if (this.aS > this.aM - 1) {
                    this.aS = 0;
                }
                this.f_f = false;
            }
        } else {
            n2 = 1;
            this.aS -= 1;
            if (this.aS < 0) {
                this.aS = this.aM - 1;
            }
            this.f_f = false;
        }
        if (fd.aj && fd.b(this.eI - 2, this.dc - 7, this.eK + 4, this.eL + 15)) {
            fd.aj = false;
            this.I = this.aP;
            this.r = System.currentTimeMillis() / 10L;
            this.aI = true;
        }
        if (this.aI) {
            int n3;
            int n4;
            int n5 = fd.int_r();
            if (this.aH) {
                n5 = fd.int_q();
            }
            long l2 = System.currentTimeMillis() / 10L - this.r;
            if (fd.bI) {
                if (fd.ia % 3 == 0) {
                    this.cP = fd.hY;
                    this.s = this.d;
                }
                this.bT = 0;
                if (Math.abs(n5) < 20 * g.D) {
                    n4 = this.dc;
                    n3 = (this.aO + fd.hY - n4) / this.cZ;
                    if (this.aH) {
                        n4 = this.eI;
                        n3 = (this.aO + fd.hX - n4) / this.cZ;
                    }
                    this.aS = n3;
                    this.cX();
                }
                if (app.v.h(n5) >= 20 * g.D) {
                    this.f_f = true;
                } else if (l2 > 10L && l2 < 20L) {
                    this.f_f = false;
                }
                this.aO = this.I + n5;
                if (this.aO < 0 || this.aO > this.aE) {
                    this.aO = this.I + n5 / 3;
                }
                this.aP = this.aO;
            }
            if (fd.bJ && fd.b(this.eI - 2, this.dc - 7, this.eK + 4, this.eL + 15)) {
                n4 = (int)(this.d - this.s);
                n3 = this.cP - fd.hY;
                if (app.v.h(n3) > 40 && n4 < 10 && this.aO > 0 && this.aO < this.aE) {
                    this.bT = n3 / n4 * 10;
                }
                this.s = -1L;
                if (Math.abs(n5) < 20 * g.D) {
                    if (l2 <= 10L) {
                        this.f_f = false;
                    }
                    if (!this.f_f) {
                        n5 = this.dc;
                        n5 = (this.aO + fd.hY - n5) / this.cZ;
                        if (this.aH) {
                            n5 = this.eI;
                            n5 = (this.aO + fd.hX - n5) / this.cZ;
                        }
                        this.aS = n5;
                        this.cX();
                        this.cY();
                    }
                }
                fd.bJ = false;
            }
        }
        if (fd.bJ) {
            if (!this.aI) {
                this.aH = false;
                fd.var_ds_a = null;
                if (var_cf_a != null) {
                    var_cf_a.aT();
                }
            }
            this.aI = false;
            fd.bJ = false;
        }
        if (n2 != 0) {
            this.aO = this.aS * this.cZ - (this.aH ? this.eK : this.eL) / 2 + this.cZ / 2;
            if (this.aO > this.aE) {
                this.aO = this.aE;
                return;
            }
            if (this.aO < 0) {
                this.aO = 0;
            }
        }
    }

    private void cX() {
        if (this.aS < 0) {
            this.aS = 0;
        }
        if (this.aS >= this.aM) {
            this.aS = 0;
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        graphics.translate(0, this.eM);
        if (this.aH) {
            int n2;
            Graphics graphics2 = graphics;
            dr dr2 = this;
            fd.N(graphics);
            fd.var_dq_a.e(graphics, this.eI, this.eJ, this.eK, this.eL);
            graphics.translate(this.eI + g.f_E + 2, this.eJ + g.f_E + 2);
            graphics.setClip(0, 0, this.eK - (g.f_E << 1) - 4, this.cZ);
            graphics.translate(-this.aP, 0);
            int n3 = this.aP / this.cZ;
            if (n3 < 0) {
                n3 = 0;
            }
            if ((n2 = n3 + this.eK / this.cZ + 2) > this.aM) {
                n2 = this.aM;
            }
            if (!this.f_f) {
                dM.m(graphics, this.aS * this.cZ, 0, this.cZ, this.cZ);
            }
            for (int i2 = n3; i2 < n2; ++i2) {
                ((G)dr2.var_java_util_Vector_a.elementAt(i2)).b(graphics2, i2 * dr2.cZ + dr2.cZ / 2, dr2.cZ / 2);
            }
            if (dr2.aS >= 0 && dr2.aS < dr2.var_java_util_Vector_a.size()) {
                G g2 = (G)dr2.var_java_util_Vector_a.elementAt(dr2.aS);
                graphics2.setClip(dr2.aP - 50, -100, dr2.aP + fd.var_int_C + 100, dr2.eL + 200);
                int n4 = dr2.aS * dr2.cZ + dr2.cZ / 2;
                if (dr2.aM * dr2.cZ + (g.f_E << 1) + 10 > fd.var_int_C) {
                    int n5 = fd.var_fc_b.a(g2.k) / 2;
                    if (n4 - n5 < dr2.aP) {
                        n4 = dr2.aP + n5;
                    } else if (n4 + n5 > fd.var_int_C + dr2.aP - 15) {
                        n4 = fd.var_int_C + dr2.aP - n5 - 15;
                    }
                }
                fd.var_fc_b.a(graphics2, g2.k, n4, -g.k - g.f_E - 6 - (g.D == 2 ? 15 : 0), 2);
            }
            fd.N(graphics2);
        } else if (this.aM != 0) {
            Graphics graphics3 = graphics;
            graphics3.translate(-graphics3.getTranslateX(), -graphics.getTranslateY());
            Graphics graphics4 = graphics;
            dr dr3 = this;
            fd.N(graphics);
            if (dI.aQ) {
                fd.var_dq_a.i(graphics, this.eI - 2, this.dc - 7, this.eK + 4, this.eL + 15);
            } else {
                fd.var_dq_a.e(graphics, this.eI - 2, this.dc - 7, this.eK + 4, this.eL + 15);
            }
            graphics.setClip(this.eI, this.dc, this.eK, this.eL);
            graphics.translate(this.eI + 3, this.dc + 1);
            graphics.translate(0, -this.aP);
            int n6 = (this.cZ - g.f_l) / 2;
            for (int i3 = 0; i3 < dr3.aM; ++i3) {
                graphics4.setColor(0);
                if (!dr3.f_f && i3 == dr3.aS) {
                    if (dI.aQ) {
                        graphics4.setColor(35217);
                        graphics4.fillRect(0, i3 * dr3.cZ, dr3.eK - 6, dr3.cZ);
                    } else {
                        fd.var_dq_a.f(graphics4, 0, i3 * dr3.cZ, dr3.eK - 6, dr3.cZ);
                    }
                }
                if (dI.aQ) {
                    fd.var_fc_b.a(graphics4, ((G)dr3.var_java_util_Vector_a.elementAt((int)i3)).k, 5, i3 * dr3.cZ + n6, 0);
                    continue;
                }
                fd.var_dq_a.a(graphics4, ((G)dr3.var_java_util_Vector_a.elementAt((int)i3)).k, 5, i3 * dr3.cZ + n6, 0);
            }
        }
        super.paint(graphics);
    }

    @Override
    public final void o() {
        if (fd.ii == 0) {
            ((g)this).a = new G(et.aP, 0);
        }
        this.c = new G(et.ae, 1);
    }

    public final void a(Vector vector, int n2, int n3, int n4) {
        if (vector.size() != 0) {
            if (fd.ii > 0) {
                this.f_f = true;
            }
            this.aM = vector.size();
            this.eM = fd.aF;
            this.aH = true;
            this.eK = this.aM * n3 + (g.f_E << 1) + 4;
            if (this.eK > fd.var_int_C) {
                this.eK = fd.var_int_C;
            }
            this.eI = n2 - this.eK / 2;
            this.eL = n4 + (g.f_E << 1) + 4;
            if (this.eI < 0) {
                this.eI = 0;
            }
            this.dc = this.eJ = fd.id - fd.fp - this.eL - (g.f_E << 1);
            this.cZ = n4;
            this.var_java_util_Vector_a = vector;
            this.cX();
            this.aE = this.aM * this.cZ - (this.eK - (g.f_E << 1) - 4);
            if (this.aE < 0) {
                this.aE = 0;
            }
            this.H = this.eK;
            var_cf_a = null;
            fd.var_ds_a = this;
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.cY();
                return;
            }
            case 1: {
                this.aH = false;
                fd.var_ds_a = null;
                if (var_cf_a == null) break;
                var_cf_a.aT();
            }
        }
    }

    public final void a(Vector vector, int n2) {
        if (vector.size() != 0) {
            if (fd.ii > 0) {
                this.f_f = true;
            }
            this.cZ = dF.fh;
            this.eM = fd.aF;
            this.eH = 0;
            this.var_java_util_Vector_a = vector;
            this.aM = this.var_java_util_Vector_a.size();
            dr dr2 = this;
            dr2.eK = dr2.eL = 0;
            for (int i2 = 0; i2 < this.aM; ++i2) {
                G g2 = (G)this.var_java_util_Vector_a.elementAt(i2);
                int n3 = fd.var_fc_a.a(g2.k) + 20;
                if (n3 > this.eK) {
                    this.eK = n3;
                }
                this.eL += this.cZ;
            }
            if (this.eK < fd.var_int_C / 3) {
                this.eK = fd.var_int_C / 3;
            }
            if (this.eK > fd.var_int_C - 4) {
                this.eK = fd.var_int_C - 4;
            }
            this.eL += 4;
            this.eI = n2 == 0 ? 2 * (fd.ii != 0 ? 2 : 1) : (n2 == 1 ? fd.var_int_C - this.eK - 2 : (fd.var_int_C >> 1) - (this.eK >> 1));
            if (this.aM > 5) {
                this.eL = dF.fh * 5 + 4;
            }
            this.eJ = fd.aF - this.eL - g.f_E - fd.fp;
            if (dI.aQ) {
                this.eJ = fd.id - fd.fp - this.eL - 5;
            }
            if (fd.aF < 200) {
                this.eJ += 10;
            }
            this.dc = fd.aF - this.cZ;
            if (fd.ii > 0) {
                this.eJ = fd.id - this.eL - g.f_E - 3;
                if (fd.ii == 1) {
                    this.eJ -= 7;
                }
                ((g)this).a = null;
            }
            this.aH = false;
            this.aS = 0;
            this.aE = (this.aM - 5) * this.cZ;
            if (this.aE < 0) {
                this.aE = 0;
            }
            this.aO = 0;
            this.aP = 0;
            if (fd.bL) {
                fd.et();
            }
            var_cf_a = null;
            this.H = this.eL;
            fd.var_ds_a = this;
        }
    }

    private void cY() {
        this.aH = false;
        fd.var_ds_a = null;
        G g2 = (G)this.var_java_util_Vector_a.elementAt(this.aS);
        if (g2.var_g_a != null) {
            g2.var_g_a.d(g2.ag);
            return;
        }
        if (g2.var_be_a != null) {
            g2.var_be_a.aT();
            return;
        }
        fd.var_dF_e.void_c(g2.ag, g2.N);
    }

    public static dr a() {
        if (var_dr_a == null) {
            var_dr_a = new dr();
            return var_dr_a;
        }
        return var_dr_a;
    }
}

