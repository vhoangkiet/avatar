package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public abstract class dQ {
    public short G;
    public short az;
    public byte bk;
    public byte bl;
    public int[] var_int_arr_a = new int[2];
    public String var_java_lang_String_a;
    public short aH;

    static {
    }

    public void n(Graphics graphics, int n2, int n3, int n4, int n5) {
        this.c(graphics, n2, n3, n5);
    }

    public void a(Graphics graphics, int n2, int n3, int n4, int n5) {
    }

    public final void c(Graphics graphics, int n2, int n3, int n4) {
        if (this.aH != -1) {
            if (this.aH >= 2000) {
                cZ cZ2 = j.cZ_a(this.az);
                if (cZ2.aD != -1 || this.aH == -1) {
                    graphics.drawRegion(cZ2.b, 0, 0, (int)cZ2.au, (int)cZ2.av, 0, n2, n3, n4);
                }
                return;
            }
            j.var_da_arr_a[this.az].b(graphics, n2, n3, n4);
        }
    }
}

