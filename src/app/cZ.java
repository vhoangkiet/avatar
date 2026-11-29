package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Image;

public final class cZ {
    public short au;
    public int aD = -1;
    public short av;
    public Image b;

    public cZ() {
    }

    public cZ(Image image) {
        this.b = image;
        this.aD = 0;
        this.au = (short)image.getWidth();
        this.av = (short)image.getHeight();
    }

    static {
    }

}

