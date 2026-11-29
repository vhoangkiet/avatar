package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class aZ
extends av {
    private int dh;
    private int aE;
    private int aO;
    private boolean J;
    private int aP;
    private short[] o;
    private int bT;
    private int z;
    private int bV;
    private int A;
    private int dg;
    private int C;
    private int aD;
    private int aF;
    private int bS = 0;
    private String[] j;
    public aZ(ed ed2, short[] sArray, String[] stringArray) {
        this.J = false;
        this.o = sArray;
        this.j = stringArray;
        this.b = new G(et.aA, null);
        this.aF = 150 * g.D;
        this.C = 200 * g.D;
        this.C = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n2 = fd.var_fc_a.a(stringArray[i2]) + 40 * g.D;
            if (n2 <= this.C) continue;
            this.C = n2;
        }
        this.dg = g.k + 5 * g.D;
        this.aE = sArray.length * this.dg - (this.aF - 10 * g.D);
        if (this.aE < 0) {
            this.aE = 0;
        }
    }

    static {
    }

    @Override
    public final void p() {
        this.aD += 1;
        int n2 = 0;
        if (fd.aj && fd.a((fd.var_int_C - this.C) / 2, (fd.aF - this.aF) / 2, this.C, this.aF) && !this.J) {
            this.bS = this.aP;
            this.J = true;
            this.bT = 0;
        }
        if (this.J) {
            int n3 = fd.int_r();
            if (fd.bI) {
                if (fd.ia % 3 == 0) {
                    this.bV = fd.hY;
                    this.dh = this.aD;
                }
                this.aO = this.bS + n3;
                this.bT = 0;
                if (this.aO < 0 || this.aO > this.aE) {
                    this.aO = this.bS + n3 / 2;
                }
                this.aP = this.aO;
            }
            if (fd.bJ) {
                this.J = false;
                int n4 = this.aD - this.dh;
                int n5 = this.bV - fd.hY;
                if (v.h(n5) > 40 && n4 < 10 && this.aO > 0 && this.aO < this.aE) {
                    this.bT = n5 / n4 * 10;
                }
                this.dh = -1;
                if (Math.abs(n3) < 10) {
                    this.aO = this.bS + n3;
                }
            }
        }
        if (fd.i[2]) {
            this.aO -= g.k;
            n2 = 1;
        } else if (fd.i[8]) {
            n2 = 1;
            this.aO += g.k;
        }
        if (n2 != 0) {
            if (this.aO < 0) {
                this.aO = 0;
            }
            if (this.aO > this.aE) {
                this.aO = this.aE;
            }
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
                if (this.aP < -this.aF / 2) {
                    this.aP = -this.aF / 2;
                    this.aO = 0;
                    this.bT = 0;
                }
            } else if (this.aP > this.aE) {
                if (this.aP < this.aE + this.aF / 2) {
                    this.aP = this.aE + this.aF / 2;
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
        super.p();
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dq_a.a(graphics, (fd.var_int_C - this.C) / 2, (fd.id - this.aF) / 2 - (dM.bj + 3 * g.D), this.aF + dM.bj + 3 * g.D, this.C, 0, 0, dM.a().fQ, dM.a().bO, dM.bj, 1, 1, dM.a().w, dM.a().v, "L\u1ecbch s\u1eed");
        fd.N(graphics);
        graphics.translate((fd.var_int_C - this.C) / 2, (fd.id - this.aF) / 2);
        graphics.setClip(0, 5 * g.D, this.C, this.aF - 10 * g.D);
        graphics.translate(0, -this.aP);
        for (int i2 = 0; i2 < this.o.length; ++i2) {
            app.j.b(graphics, this.o[i2], 15 * g.D, 15 * g.D + i2 * this.dg, 3);
            fd.var_fc_a.a(graphics, this.j[i2], 35 * g.D, 15 * g.D + i2 * this.dg - g.k / 2, 0);
        }
        super.paint(graphics);
    }
}

