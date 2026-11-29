package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ey
extends av {
    private int H;
    private int C;
    private int aF;
    private int dO;
    private int[] var_int_arr_b;
    private int var_int_I;
    private int hC;
    private aT var_aT_I;
    public static ey var_ey_b;
    private int eS;

    static {
    }

    static int int_a(ey ey2) {
        return ey2.dO;
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                fd.a("B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n chuy\u1ec3n ti\u1ec1n kh\u00f4ng ?", new cD(this));
                return;
            }
            case 1: {
                fd.var_av_a = null;
            }
        }
    }

    public static ey a() {
        if (var_ey_b == null) {
            var_ey_b = new ey();
            return var_ey_b;
        }
        return var_ey_b;
    }

    static int[] int_arr_a(ey ey2) {
        return ey2.var_int_arr_b;
    }

    public final void dZ() {
        ey ey2 = this;
        if (this.var_aT_I == null) {
            try {
                ey2.var_aT_I = new aT(Image.createImage((String)(et.java_lang_String_d() + "/button.png")), g.D == 2 ? 112 : 52, 16 * g.D);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            this.C = this.var_aT_I.cW * 3 + 30 * g.D;
            this.aF = this.var_aT_I.cX * 3 + 60 * g.D;
            this.H = (fd.var_int_C - this.C) / 2;
            this.var_int_I = (fd.aF - this.aF) / 2;
            this.eS = this.aF / 3;
            this.hC = this.C / 3;
            int[] nArray = new int[9];
            nArray[0] = 100;
            nArray[1] = 1000;
            nArray[2] = 10000;
            nArray[3] = 50000;
            nArray[4] = 100000;
            nArray[5] = 500000;
            nArray[6] = 1000000;
            nArray[7] = 5000000;
            nArray[8] = 10000000;
            this.var_int_arr_b = nArray;
            ((g)this).b = new G(et.aP, 0, this);
            this.c = new G(et.ae, 1, this);
        }
        fd.var_av_a = this;
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dF_e.b(graphics);
        fd.N(graphics);
        fd.var_dq_a.l(graphics, this.H, this.var_int_I, this.C, this.aF);
        graphics.translate(this.H, this.var_int_I);
        for (int i2 = 0; i2 < this.var_int_arr_b.length; ++i2) {
            this.var_aT_I.a(this.dO == i2 ? 1 : 0, this.hC / 2 + i2 % 3 * this.hC, this.eS / 2 + i2 / 3 * this.eS, 0, 3, graphics);
            fd.var_fc_g.a(graphics, String.valueOf(this.var_int_arr_b[i2]), this.hC / 2 + i2 % 3 * this.hC, this.eS / 2 + i2 / 3 * this.eS - g.m / 2, 2);
        }
        fd.N(graphics);
        dI.c(graphics, this.a, ((g)this).b, this.c);
    }

    @Override
    public final void void_b() {
    }

    @Override
    public final void p() {
        super.p();
        if (fd.k(2)) {
            if (this.dO / 3 > 0) {
                this.dO -= 3;
            }
        } else if (fd.k(4)) {
            if (this.dO % 3 > 0) {
                this.dO -= 1;
            }
        } else if (fd.k(6)) {
            if (this.dO % 3 < 2) {
                this.dO += 1;
            }
        } else if (fd.k(8) && this.dO / 3 < 2) {
            this.dO += 3;
        }
        if (fd.aj) {
            for (int i2 = 0; i2 < this.var_int_arr_b.length; ++i2) {
                if (!fd.b(this.H + i2 % 3 * this.hC, this.var_int_I + i2 / 3 * this.eS, this.hC, this.eS)) continue;
                fd.aj = false;
                this.dO = i2;
                return;
            }
        }
    }
}

