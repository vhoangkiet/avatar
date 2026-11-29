package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class aT {
    public int cW;
    public Image r;
    public int cX;
    public int cY;

    public aT(Image image, int n2, int n3) {
        this.r = image;
        this.cW = n2;
        this.cX = n3;
        this.cY = image.getHeight() / n3;
    }

    static {
    }

    public final void b(int n2, int n3, int n4, int n5, int n6, Graphics graphics) {
        if (n2 >= 0 && n2 < this.cY) {
            graphics.drawRegion(this.r, n2 * this.cW, n3 * this.cX, this.cW, this.cX, 0, n4, n5, n6);
        }
    }

    public final void b(int n2, int n3, int n4, int n5, Graphics graphics) {
        if (n2 >= 0 && n2 < this.cY && n3 >= 0 && n3 * this.cX < this.r.getHeight() && n2 * this.cW + this.cW <= this.r.getWidth()) {
            graphics.drawRegion(this.r, n2 * this.cW, n3 * this.cX, this.cW, this.cX, 0, n4, n5, 0);
        }
    }

    public final void a(int n2, int n3, int n4, int n5, Graphics graphics) {
        graphics.drawRegion(this.r, 0, n2 * this.cX, this.cW, this.cX, n5, n3, n4, 0);
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, Graphics graphics) {
        if (n2 >= 0 && n2 < this.cY) {
            graphics.drawRegion(this.r, 0, n2 * this.cX, this.cW, this.cX, n5, n3, n4, n6);
        }
    }

    public static aT a(String string, int n2, int n3) {
        return new aT(aL.a(string), n2, n3);
    }
}

