package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class Y
extends G {
    private final int bx;

    Y(bb bb2, String string, int n2, int n3, int n4) {
        super(string, 17, n3);
        this.bx = n4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        dk.o.a(this.bx, n2 + 1, n3 + 1, 0, 3, graphics);
    }

}

