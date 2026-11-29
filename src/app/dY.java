package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class dY
extends di {
    private final dZ b;
    dY(aJ aJ2, dZ dZ2) {
        this.b = dZ2;
    }

    static {
    }

    @Override
    public final void b() {
        if (this.b.I < this.b.gc) {
            this.b.H += this.b.am;
            this.b.I += this.b.aC;
            this.b.aC += 1;
            return;
        }
        this.b.am = 0;
        this.b.aC = 0;
    }

    @Override
    public final void paint(Graphics graphics) {
        dM.c(this.b.H * g.D, this.b.I * g.D, this.b.C, this.b.aF, 5921542, graphics);
    }

}

