package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

final class S
extends G {
    private final int bu;
    private final df c;
    S(dp dp2, String string, be be2, df df2, int n2) {
        super(string, be2);
        this.c = df2;
        this.bu = n2;
    }

    static {
    }

    @Override
    public final void b() {
        if (this.bu == eb.dO || eb.bd) {
            eb.dG();
            eb.q(this.c.var_java_lang_String_a);
            eb.q(et.bA + this.c.var_int_arr_a[0] + et.aU);
            eb.q(et.cX + fd.a(GameMidlet.l.var_int_arr_b[0]) + et.aU);
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.var_da_arr_a[this.c.az].b(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
    }

}

