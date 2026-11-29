package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class aN
extends c {
    private byte aB = (byte)0;
    private h q;
    public static int cQ;
    public aN(int n2, byte by2, byte by3) {
        super(0, 0, n2, by2);
        this.j = 0;
        this.f = (byte)1;
        this.bi = (byte)7;
        this.q = new h(-10, 0, v.g(8));
    }

    static {
        cQ = 5;
    }

    @Override
    public final void g() {
        h h2;
        this.var_h_a = h2 = new h(aJ.var_h_l.H + 30 + v.g(aJ.cq - 2) * 24, aJ.var_h_l.I + 12 + v.g(2) * 24);
    }

    @Override
    public final void paint(Graphics graphics) {
        super.paint(graphics);
        if (this.q.J < 16) {
            graphics.setColor(aM.i[dk.var_byte_ae]);
            graphics.drawRoundRect((this.q.H - this.q.J / 2) * dE.D, (this.q.I - this.q.J / 4) * dE.D, this.q.J * dE.D, this.q.J / 2 * dE.D, this.q.J * dE.D, this.q.J * dE.D);
        }
    }

    @Override
    public final void void_a() {
        this.var_h_a = new h();
        aN aN2 = this;
        aN2.ai = this.var_h_a.H = aJ.var_h_l.H + v.g(aJ.cq - 1) * 24;
        aN2.H = this.var_h_a.H;
        aN aN3 = this;
        aN3.aj = this.var_h_a.I = aJ.var_h_l.I + 12 + v.g(2) * 24;
        ((dE)aN3).I = this.var_h_a.I;
        new StringBuffer("777777777777777777777: ").append(this.H).append("   ").append(((dE)this).I);
    }

    @Override
    public final boolean d(int n2, int n3) {
        if (this.L == -1) {
            this.ak = 0;
            this.al = 0;
            return true;
        }
        if (this.L != 0 && this.L != 1) {
            this.ak = 0;
            this.al = 0;
            return true;
        }
        this.L = (byte)1;
        int n4 = this.ai;
        int n5 = this.aj;
        if (!dk.k(n4 + n2, n5 + n3)) {
            if (n2 != 0) {
                this.ak = n2 > 0 ? this.am : -this.am;
            }
            if (n3 != 0) {
                this.al = n3 > 0 ? this.am : -this.am;
            }
            return false;
        }
        this.ak = 0;
        this.al = 0;
        return true;
    }

    @Override
    public final void a(h h2) {
        h h3;
        this.var_h_a = h3 = new h(h2.H - 10 + v.g(20), h2.I - 10 + v.g(20));
    }

    @Override
    public final dZ dZ_a() {
        dZ dZ2 = (dZ)aJ.var_java_util_Vector_arr_a[this.f].elementAt(v.g(aJ.var_java_util_Vector_arr_a[this.f].size()));
        if (!dk.k(dZ2.H, dZ2.I) && dZ2.aC == 0) {
            return dZ2;
        }
        return null;
    }

    @Override
    public final void void_b() {
        if (this.q.J == 6 || this.q.H == -10) {
            this.q.H = this.H + (this.var_int_d == 2 && this.N == 0 ? 3 : -3);
            this.q.I = ((dE)this).I + 2;
        }
        this.q.J += 1;
        if (this.q.J > 17 * (3 - this.var_int_d) || this.aB > 0) {
            this.q.J = 0;
        }
        d d2 = app.aG.d_a((int)this.var_byte_c);
        this.var_byte_e = d2.var_byte_arr_arr_a[this.L][this.ah];
        if (v.g(100) == 2 && this.aB <= 0 && this.L == 0) {
            this.aB = (byte)8;
        }
        if (this.aB > 0) {
            this.var_byte_e = (byte)(2 - this.aB / 3 + 2);
            this.var_byte_d = this.aB = (byte)(this.aB - 1);
            if (this.var_byte_d >= 4) {
                this.var_byte_d = (byte)(4 - this.aB % 4);
            }
            this.var_byte_d = (byte)(this.var_byte_d + 5);
            this.var_byte_d = (byte)(-this.var_byte_d);
        } else {
            this.var_byte_d = (byte)0;
        }
        super.void_b();
    }

}

