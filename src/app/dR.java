package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class dR
extends dQ {
    public short aI;

    static {
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        a a2 = (a)j.dQ_a(this.G);
        da da2 = j.var_da_arr_a[a2.var_short_arr_a[n2]];
        j.a(graphics, this.aI, da2.ax, da2.ay, da2.au, da2.av, n3 + a2.var_byte_arr_a[n2] * g.D - (n5 == n.M ? (a2.var_byte_arr_a[n2] * g.D << 1) + da2.au * g.D : 0), n4 + a2.var_byte_arr_b[n2] * g.D, n5, 0);
    }

    @Override
    public final void n(Graphics graphics, int n2, int n3, int n4, int n5) {
        a a2 = (a)j.dQ_a(this.G);
        if (this.az == a2.var_short_arr_a[0]) {
            da da2 = j.var_da_arr_a[a2.var_short_arr_a[0]];
            int n6 = da2.ax * g.D;
            int n7 = da2.ay * g.D;
            int n8 = da2.au * g.D;
            int n9 = da2.av * g.D;
            graphics.drawRegion(j.b((int)this.aI).b, n6, n7, n8, n9, 0, n2, n3, n5);
            return;
        }
        a2.c(graphics, n2, n3, n5);
    }
}

