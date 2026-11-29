package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class W
extends G {
    private final aH d;
    W(aJ aJ2, String string, be be2, aH aH2) {
        super(string, be2);
        this.d = aH2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.d.c(graphics, n2, n3, 0, 3);
    }

}

