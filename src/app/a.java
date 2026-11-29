package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class a
extends dQ {
    public short[] var_short_arr_a;
    public byte[] var_byte_arr_a;
    public byte var_byte_a;
    public byte var_byte_b;
    public byte[] var_byte_arr_b;
    static {
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (this.aH != -1) {
            if (this.aH >= 2000) {
                cZ cZ2 = j.cZ_a(this.var_short_arr_a[n2]);
                if (cZ2.aD != -1) {
                    graphics.drawRegion(cZ2.b, 0, 0, (int)cZ2.au, (int)cZ2.av, n5, n3 + this.var_byte_arr_a[n2] * g.D - (n5 == n.M ? (this.var_byte_arr_a[n2] * g.D << 1) + cZ2.au : 0), n4 + this.var_byte_arr_b[n2] * g.D, 0);
                    return;
                }
                return;
            }
            da da2 = j.var_da_arr_a[this.var_short_arr_a[n2]];
            j.a(graphics, da2.aw, da2.ax, da2.ay, da2.au, da2.av, n3 + this.var_byte_arr_a[n2] * g.D - (n5 == n.M ? (this.var_byte_arr_a[n2] * g.D << 1) + da2.au * g.D : 0), n4 + this.var_byte_arr_b[n2] * g.D, n5, 0);
        }
    }

}

