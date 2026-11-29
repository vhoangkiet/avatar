package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class eX
extends G {
    private final er f;
    eX(dm dm2, String string, int n2, int n3, er er2) {
        super(string, 16, n3);
        this.f = er2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.f.cI, n2, n3, 3);
    }

}

