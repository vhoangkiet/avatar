package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class N
extends G {
    private final short O;
    N(aX aX2, String string, be be2, short s2) {
        super(string, be2);
        this.O = s2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.O, n2, n3, 3);
    }

}

