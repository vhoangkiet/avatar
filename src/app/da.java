package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class da {
    public short V;
    public short ax;
    public short aw;
    public short ay;
    public short au;
    public short av;

    static {
    }

    public final void b(Graphics graphics, int n2, int n3, int n4) {
        int n5 = this.ax * g.D;
        int n6 = this.ay * g.D;
        int n7 = this.au * g.D;
        int n8 = this.av * g.D;
        graphics.drawRegion(j.b((int)this.aw).b, n5, n6, n7, n8, 0, n2, n3, n4);
    }

}

