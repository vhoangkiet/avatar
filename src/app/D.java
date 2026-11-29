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

public final class D {
    public String[] var_java_lang_String_arr_b;
    private static Image[] var_javax_microedition_lcdui_Image_arr_b;
    private int bk;
    private int C;
    public int bm;
    private static aT[] a;
    public int aF;
    private static short M;
    private byte af = (byte)0;
    public int bl;
    public D() {
    }

    public D(int n2, String string, byte by2) {
        this.af = by2;
        this.b(n2, string);
    }

    static {
        a = new aT[2];
        var_javax_microedition_lcdui_Image_arr_b = new Image[2];
        aL.i(et.bx);
        short s2 = M = (short)8;
        D.a[0] = aT.a("c", s2, s2);
        short s3 = M;
        D.a[1] = aT.a("cB", s3, s3);
        D.var_javax_microedition_lcdui_Image_arr_b[0] = aL.a("ar");
        D.var_javax_microedition_lcdui_Image_arr_b[1] = aL.a("ara");
        aL.h();
    }

    public final boolean c() {
        if (this.bk > 0) {
            this.bk -= 1;
        }
        if (this.bk == 0) {
            return true;
        }
        if (fd.var_dF_e == s.var_s_a) {
            if (this.bm - this.aF < 0) {
                this.bm = this.aF + 10;
            }
            if (this.bl - 30 < 0) {
                this.bl = 32;
            }
            if (this.bl + 30 > fd.var_int_C) {
                this.bl = fd.var_int_C - 40;
            }
        }
        return false;
    }

    public final void b(int n2, String string) {
        this.C = 80 * g.D;
        this.var_java_lang_String_arr_b = fd.d.java_lang_String_arr_a(string, this.C - 25);
        this.aF = g.f_j * this.var_java_lang_String_arr_b.length + 4 + 4;
        if (this.aF < M << 1) {
            this.aF = M << 1;
        }
        if (this.var_java_lang_String_arr_b.length == 1) {
            this.C = fd.d.a(this.var_java_lang_String_arr_b[0]) + 20;
        }
        if (this.C < 30 * g.D) {
            this.C = 30 * g.D;
        }
        this.bk = n2;
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, byte by2) {
        a[by2].a(0, n2, n3, 0, graphics);
        a[by2].a(1, n2 + n4 - M, n3, 0, graphics);
        a[by2].a(3, n2, n3 + n5 - M, 0, graphics);
        a[by2].a(2, n2 + n4 - M, n3 + n5 - M, 0, graphics);
        graphics.setColor(n6);
        graphics.fillRect(n2 + M, n3, n4 - (M << 1), (int)M);
        graphics.fillRect(n2 + M, n3 + n5 - M, n4 - (M << 1), M - 1);
        graphics.fillRect(n2, n3 + M, n4, n5 - (M << 1));
        graphics.setColor(n7);
        graphics.fillRect(n2 + M, n3, n4 - (M << 1), 1);
        graphics.fillRect(n2 + M, n3 + n5 - 1, n4 - (M << 1), 1);
        graphics.fillRect(n2, n3 + M, 1, n5 - (M << 1));
        graphics.fillRect(n2 + n4 - 1, n3 + M, 1, n5 - (M << 1));
    }

    public final void k(Graphics graphics) {
        int n2 = g.D;
        if (fd.var_dF_e == s.var_s_a) {
            n2 = 1;
        }
        D.a(graphics, this.bl * n2 - this.C / 2, this.bm * n2 - this.aF, this.C, this.aF, this.af == 1 ? 16773580 : 16777215, this.af == 1 ? 14957056 : 1, this.af);
        graphics.drawImage(var_javax_microedition_lcdui_Image_arr_b[this.af], this.bl * n2, this.bm * n2 - 1, 17);
        byte by2 = g.f_j;
        for (int i2 = 0; i2 < this.var_java_lang_String_arr_b.length; ++i2) {
            fd.d.a(graphics, this.var_java_lang_String_arr_b[i2], this.bl * n2 - this.C / 2 + this.C / 2, this.bm * n2 - this.aF / 2 + i2 * by2 - this.var_java_lang_String_arr_b.length * by2 / 2, 2);
        }
    }

    public final void l(int n2, int n3) {
        this.bl = n2;
        this.bm = n3;
    }
}

