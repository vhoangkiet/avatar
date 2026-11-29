package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class V
extends G {
    private final aH c;
    V(aJ aJ2, String string, be be2, aH aH2) {
        super(string, be2);
        this.c = aH2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.c.c(graphics, n2, n3, 0, 3);
    }

}

