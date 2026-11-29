package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class Z
extends G {
    private final int by;
    Z(dm dm2, String string, int n2, int n3) {
        super(string, n2);
        this.by = n3;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        dr.v.b(this.by / dr.v.cY, this.by % dr.v.cY, n2, n3, 3, graphics);
    }

}

