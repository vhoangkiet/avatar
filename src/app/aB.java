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

public final class aB {
    public Image var_javax_microedition_lcdui_Image_b;
    public byte[] f_g;
    public da[] var_da_arr_b;
    public aS[] a;
    public short V;

    static {
    }

    public final void a(Graphics graphics, int n2, int n3, int n4) {
        aS aS2 = this.a[this.f_g[n4]];
        for (int i2 = 0; i2 < aS2.var_short_arr_m.length; ++i2) {
            da da2;
            byte by2 = aS2.var_byte_arr_m[i2];
            aB aB2 = this;
            int n5 = 0;
            while (true) {
                if (n5 >= aB2.var_da_arr_b.length) {
                    da2 = null;
                    break;
                }
                if (aB2.var_da_arr_b[n5].V == by2) {
                    da2 = aB2.var_da_arr_b[n5];
                    break;
                }
                ++n5;
            }
            graphics.drawRegion(this.var_javax_microedition_lcdui_Image_b, da2.ax * g.D, da2.ay * g.D, da2.au * g.D, da2.av * g.D, 0, n2 * g.D + aS2.var_short_arr_m[i2] * g.D, n3 * g.D + aS2.n[i2] * g.D, 0);
        }
    }
}

