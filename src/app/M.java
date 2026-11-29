package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class M
extends G {
    private final byte[] f;
    private final int br;

    M(dm dm2, String string, int n2, int n3, byte[] byArray, int n4) {
        super(string, 19, n3);
        this.f = byArray;
        this.br = n4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        a a2 = (a)j.dQ_a((short)0);
        a2.c(graphics, n2 + 2 + a2.var_byte_arr_a[0] * g.D, n3 + 21 + 20 * (g.D - 1) + a2.var_byte_arr_b[0] * g.D, 0);
        a2 = (a)j.dQ_a(this.f[this.br]);
        a2.c(graphics, n2 + 2 + a2.var_byte_arr_a[0] * g.D, n3 + 21 + 20 * (g.D - 1) + a2.var_byte_arr_b[0] * g.D, 0);
    }

}

