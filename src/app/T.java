package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class T
extends G {
    private final short P;
    private final i d;
    private final byte ai;
    private final int bv;
    private final byte ah;

    T(aO aO2, String string, int n2, i i2, byte by2, byte by3, int n3, short s2) {
        super(null, 0);
        this.d = i2;
        this.ah = by2;
        this.ai = by3;
        this.bv = n3;
        this.P = s2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        fd.N(graphics);
        n2 = dM.bj + (g.f_E << 1) + 10 * g.D + 30 * (g.D - 1) + eb.H;
        byte by2 = g.f_l;
        this.d.a(graphics, fd.var_int_C / 2, n2, false);
        fd.var_fc_a.a(graphics, et.bB + this.d.var_java_lang_String_a, fd.var_int_C / 2, n2 + by2, 2);
        fd.var_fc_a.a(graphics, et.s[3] + this.ah + " (" + this.ai + "%)", fd.var_int_C / 2, n2 + (by2 << 1), 2);
        fd.var_fc_a.a(graphics, et.dv + this.bv, fd.var_int_C / 2, n2 + by2 * 3, 2);
        fd.var_fc_a.a(graphics, et.dw + ": ", fd.var_int_C / 2, n2 + (by2 << 2), 2);
        if (this.P != -1) {
            ((dS)j.dQ_a(this.P)).c(graphics, fd.var_int_C / 2, n2 + by2 * 6, 3);
        }
    }
}

