package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class ab
extends G {
    private final er a;
    ab(dp dp2, String string, be be2, er er2) {
        super(string, be2);
        this.a = er2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.a.cI, n2, n3, 3);
    }

}

