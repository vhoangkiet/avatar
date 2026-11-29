package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class al
extends G {
    private dp b;
    private final byte ak;
    private final dQ c;
    al(dp dp2, String string, be be2, dQ dQ2, byte by2) {
        super(string, be2);
        this.b = dp2;
        this.c = dQ2;
        this.ak = by2;
    }

    static {
    }

    @Override
    public final void b() {
        if (this.ak == eb.dO) {
            eb.dG();
            dp.a(this.c);
            String string = "";
            if (this.c.bk == 20) {
                string = et.bD;
            } else if (this.c.bk == 10) {
                string = et.bC;
            } else if (this.c.bk == 40) {
                string = et.bF;
            } else if (this.c.bk == 50) {
                string = et.bE;
            }
            eb.q(string + j.java_lang_String_a(this.c));
            eb.q(app.fd.a(this.c.var_int_arr_a[0], this.c.var_int_arr_a[1], true));
            eb.q(et.ek + j.int_a(this.c));
            eb.q(et.s[0] + dp.i.var_short_h);
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.c.n(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 0, 3);
    }
}

