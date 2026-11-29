package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class ez {
    public short aV = (short)-1;
    public short al;
    public short aW;
    public byte ai;
    public short[] b;
    public String fh;
    public boolean bB;
    public short aU;
    public String var_java_lang_String_a;
    public short[] v = new short[2];
    public byte[] E;
    public short V;
    public short var_short_a;

    public ez() {
        this.bB = false;
        this.ai = (byte)1;
    }

    static {
    }

    public final void o(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (this.bB) {
            aG.b(graphics, this.b[n2], n3, n4, n5);
            return;
        }
        da da2 = aG.var_da_arr_a[this.b[n2]];
        graphics.drawRegion(aG.var_javax_microedition_lcdui_Image_arr_c[da2.aw], da2.ax * g.D, da2.ay * g.D, da2.au * g.D, da2.av * g.D, 0, n3, n4, n5);
    }

}

