package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class eH
extends G {
    private final df l;
    eH(aJ aJ2, String string, int n2, int n3, df df2) {
        super(string, 5, n3);
        this.l = df2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        aG.ez_a((int)this.l.V).o(graphics, 7, n2, n3, 3);
    }

}

