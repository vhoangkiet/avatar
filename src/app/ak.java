package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class ak
extends G {
    private dp var_dp_b;
    private final dQ var_dQ_b;
    private final byte aj;

    ak(dp dp2, String string, be be2, dQ dQ2, byte by2) {
        super(string, be2);
        this.var_dp_b = dp2;
        this.var_dQ_b = dQ2;
        this.aj = by2;
    }

    static {
    }

    @Override
    public final void b() {
        if (this.aj == eb.dO) {
            dp.a(this.var_dQ_b);
            eb.dG();
            String string = "";
            eb.q(string + j.java_lang_String_a(this.var_dQ_b));
            eb.q(et.bA + app.fd.a(this.var_dQ_b.var_int_arr_a[0], this.var_dQ_b.var_int_arr_a[1], false));
            eb.q(et.ek + j.int_a(this.var_dQ_b));
            eb.q(et.s[0] + dp.i.var_short_h);
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.var_dQ_b.n(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 0, 3);
    }
}

