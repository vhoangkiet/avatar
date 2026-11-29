package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class af
extends G {
    private final df e;
    private final int bA;

    af(aJ aJ2, String string, int n2, int n3, df df2, int n4) {
        super(string, 12, n3);
        this.e = df2;
        this.bA = n4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        aG.ez_a((int)this.e.V).o(graphics, 7, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
        fd.var_fc_g.a(graphics, String.valueOf(this.e.l), n2 + eb.aF - 5, n3 + eb.aF - 8, 2);
    }

    @Override
    public final void b() {
        if (this.bA == eb.dO) {
            eb.dG();
            eb.q(this.e.var_java_lang_String_a);
            eb.q(et.bz + this.e.l);
        }
    }

}

