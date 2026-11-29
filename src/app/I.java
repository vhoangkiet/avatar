package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class I
extends G {
    private final int bo;
    private final d a;
    I(aJ aJ2, String string, int n2, int n3, d d2, int n4) {
        super(string, 8, n3);
        this.a = d2;
        this.bo = n4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.a.var_short_b, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
    }

    @Override
    public final void b() {
        if (this.bo == eb.dO - aG.var_ez_arr_a.length && eb.bf) {
            eb.dG();
            eb.q("ID: " + this.a.var_byte_c);
            eb.q(this.a.var_java_lang_String_a + "(" + this.a.k + et.l + ")");
            eb.q(et.bA + app.fd.a(this.a.var_int_arr_a[0], this.a.var_int_arr_a[1], false));
            eb.q(this.a.var_java_lang_String_b);
            eb.q(dp.c());
        }
    }
}

