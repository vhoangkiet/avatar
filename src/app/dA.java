package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class dA {
    private int H;
    private int I;
    private int eZ;
    int eY;

    public dA(int n2, int n3, int n4, int n5) {
        this.H = n2;
        this.I = n3;
        this.eY = n4;
        this.eZ = n5;
    }

    static {
    }

    public final void z(Graphics graphics) {
        cZ cZ2 = j.b((short)(fd.var_int_C > 200 ? 870 : 871));
        if (cZ2.aD != -1) {
            graphics.drawRegion(cZ2.b, 0, this.eZ * m.ad, m.ac, m.ad, 0, this.H, this.I, 3);
            fc fc2 = fd.var_fc_e;
            if (fd.var_int_C <= 200) {
                fc2 = fd.var_fc_g;
            }
            if (fd.ii > 0) {
                fc2 = fd.var_fc_a;
            }
            fc2.a(graphics, String.valueOf(this.eY), this.H, this.I - g.f_l / 2, 2);
        }
    }

}

