package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public class es
extends dE {
    public short Q;
    public int fc;
    public es() {
        this.bi = (byte)1;
    }

    public es(int n2, int n3, int n4, int n5) {
        this.bi = (byte)1;
        this.fc = n2;
        this.H = n3;
        this.I = n4;
        this.Q = (short)n5;
    }

    static {
    }

    @Override
    public void paint(Graphics graphics) {
        if (this.fc >= 0 || this.H * dE.D + this.Q / 2 >= f.a().r && this.H * dE.D - this.Q / 2 <= f.a().r + fd.var_int_C) {
            int n2 = this.H * dE.D;
            int n3 = this.I * dE.D;
            switch (this.fc) {
                case -10: 
                case -3: {
                    graphics.drawImage(aJ.n, n2, n3, 40);
                    return;
                }
                case -9: {
                    if (fd.var_eB_b != null) {
                        graphics.drawImage(dk.var_javax_microedition_lcdui_Image_u, n2, n3, 3);
                        j.b(graphics, 900, n2, n3 + fd.var_eB_b.av - 10, 33);
                    }
                }
                default: {
                    return;
                }
                case -8: {
                    es.a(graphics, n2, n3, aJ.H);
                    return;
                }
                case -7: {
                    es.a(graphics, n2, n3, aJ.var_java_util_Vector_I);
                    return;
                }
                case -6: {
                    aJ.var_aT_k.a(0, n2, n3, 0, 3, graphics);
                    if (ay.J != -1) {
                        aJ.var_aT_k.a(1, n2, n3, 0, 3, graphics);
                    }
                    return;
                }
                case -5: {
                    aJ.var_aT_j.a(0, n2, n3, 0, 3, graphics);
                    if (B.J != -1) {
                        aJ.var_aT_j.a(2, n2, n3, 0, 3, graphics);
                    }
                    return;
                }
                case -2: {
                    if (aJ.var_byte_L != -1) {
                        aJ.var_aT_l.a(aJ.g, n2, n3, ((n)GameMidlet.l).N == n.M ? 2 : 0, 3, graphics);
                    }
                    return;
                }
                case 0: 
            }
            j.b(graphics, 243, n2, n3, 33);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, Vector vector) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            h h2 = (h)vector.elementAt(i2);
            if (h2.H * dE.D != n2 || h2.I * dE.D != n3) continue;
            d d2 = app.aG.d_a(h2.J);
            if (d2.d != -1) {
                j.b(graphics, d2.d, n2, n3, 3);
            }
            for (int i3 = 0; i3 < aJ.J.size(); ++i3) {
                b b2 = (b)aJ.J.elementAt(i3);
                if (b2.var_byte_c != h2.J || b2.h <= 0) continue;
                j.b(graphics, d2.var_short_c, n2, n3, 3);
                return;
            }
        }
    }
}

