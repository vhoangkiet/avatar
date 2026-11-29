package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class P
extends G {
    private df a;
    private int bp = 0;

    public P(aJ aJ2, String string, be be2, int n2, df df2) {
        super(string, be2);
        this.bp = n2;
        this.a = df2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        if (this.a.V < 50) {
            aG.ez_a((int)this.a.V).o(graphics, 7, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
        } else {
            int n4 = n2 + eb.aF / 2;
            int n5 = n3 + eb.aF / 2;
            j.b(graphics, aG.d_a((int)this.a.V).var_short_c, n4, n5, 3);
        }
        fd.var_fc_g.a(graphics, String.valueOf(this.a.l), n2 + eb.aF - 10, n3 + eb.aF - 6, 2);
    }

    @Override
    public final void b() {
        if (this.bp == eb.dO) {
            eb.dG();
            eb.q("ID: " + this.a.V);
            short cfr_ignored_0 = this.a.V;
            eb.q(this.a.var_java_lang_String_a);
            eb.q(et.bz + this.a.l);
            eb.q(et.bJ + fd.a(this.a.var_int_arr_a[0] * this.a.l) + et.aU);
            eb.q(dp.c());
        }
    }
}

