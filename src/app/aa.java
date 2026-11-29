package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class aa
extends G {
    private final int bz;
    aa(dm dm2, String string, be be2, int n2) {
        super(string, be2);
        this.bz = n2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        dr.v.a(this.bz, n2, n3, 0, 3, graphics);
    }

}

