package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class am
extends G {
    private aH c;

    public am(aJ aJ2, String string, be be2, aH aH2) {
        super(string, be2);
        this.c = aH2;
    }

    public am(aJ aJ2, String string, int n2, int n3, aH aH2) {
        super(string, 6, n3);
        this.c = aH2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.c.c(graphics, n2, n3, 0, 3);
    }

}

