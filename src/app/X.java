package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class X
extends G {
    private final df d;

    X(aJ aJ2, String string, int n2, int n3, df df2) {
        super(string, 7, n3);
        this.d = df2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        aG.ez_a((int)this.d.V).o(graphics, 7, n2, n3, 3);
    }

}

