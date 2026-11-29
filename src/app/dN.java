package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class dN
extends dF {
    private int C;
    private int fT = 5;
    private dF var_dF_a;
    private int[] x;
    private static dN var_dN_a;
    private int fU = 7;
    public dN() {
        this.c = new G(et.ae, 0);
        this.b = new G(et.aP, 1);
        this.C = 20;
        if (fd.ii > 0) {
            this.C = fd.ii * 30;
        }
        if (fd.var_int_C < 176) {
            this.C = 15;
        }
        if (this.fU * this.C > fd.aF - fd.fp) {
            this.fU = (fd.aF - fd.fp) / this.C;
        }
    }

    static {
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                fd.var_w_a.var_boolean_z = false;
                this.var_dF_a.S();
                return;
            }
            case 1: {
                fd.var_w_a.var_boolean_z = false;
                this.var_dF_a.S();
                dP.a().N(dp.T, this.fn);
            }
        }
    }

    @Override
    public final void void_b() {
        this.var_dF_a.void_b();
    }

    public static dN a() {
        if (var_dN_a == null) {
            var_dN_a = new dN();
        }
        return var_dN_a;
    }

    @Override
    public final void a(int n2, boolean bl2) {
        if (bl2 && this.fn == n2 && this.b != null) {
            this.b.aT();
        }
        super.a(n2, bl2);
    }

    public final void d(int[] nArray) {
        this.x = nArray;
        fd.var_w_a.a(fd.ib - (this.C * this.fT + 10) / 2 + 4, fd.ic - this.C * this.fU / 2, this.C, this.C, this.fT * this.C, this.x.length / this.fT * this.C, this.C * this.fT, this.C * this.fU - (fd.ii == 0 ? 30 : 0), nArray.length);
    }

    public final void c(dF dF2) {
        super.S();
        this.var_dF_a = dF2;
        this.fn = 0;
    }

    @Override
    public final void paint(Graphics graphics) {
        graphics.translate(0, 0);
        graphics.setClip(0, 0, fd.var_int_C, fd.aF);
        this.var_dF_a.b(graphics);
        fd.var_dq_a.e(graphics, fd.ib - (this.C * this.fT + 10) / 2, fd.ic - this.C * this.fU / 2, this.C * this.fT + 10, this.C * this.fU);
        fd.var_dq_a.a(graphics, this.C, this.fT, this.fU, this.f_f, this.fn, this.x);
        super.paint(graphics);
    }

    @Override
    public final void p() {
        super.p();
    }

}

