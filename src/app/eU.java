package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class eU
extends G {
    private final er d;
    eU(dm dm2, String string, int n2, int n3, er er2) {
        super(string, 18, n3);
        this.d = er2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.d.cI, n2, n3, 3);
    }
}

