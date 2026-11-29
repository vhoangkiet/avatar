package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class aH {
    public byte i;
    public byte L;
    public int cn;
    public boolean W;
    public int cm;
    public String b;
    public short V;
    public short ag;

    static {
    }

    public final void c(Graphics graphics, int n2, int n3, int n4, int n5) {
        cZ cZ2 = aG.b(this.ag);
        if (cZ2.aD != -1) {
            graphics.drawRegion(cZ2.b, 0, 0, (int)cZ2.au, (int)cZ2.av, 0, n2, n3, 3);
        }
    }

}

