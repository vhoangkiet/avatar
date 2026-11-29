package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class fb
extends aF {
    private int hS;
    public String a;
    public int hV;
    public byte aI;
    public int hT;
    private int hR = 200;
    public int hW;
    public int hU;
    public fb() {
        this.hS = (short)(g.f_l * 11);
        ((g)this).a = ee.a().Z;
    }

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dq_a.a(graphics, (fd.var_int_C - this.hR) / 2, (fd.aF - this.hS) / 2, this.hR, this.hS, dM.j[2], dM.j[3], 1);
        graphics.translate((fd.var_int_C - this.hR) / 2, (fd.aF - this.hS) / 2);
        int n2 = 0 + g.f_l;
        fd.var_fc_a.a(graphics, String.valueOf(ee.a().aO), this.hR / 2, n2 - g.f_l / 2 - 2 * g.D, 2);
        fd.var_fc_a.a(graphics, "Th\u00fa \u0111ua chi\u1ebfn th\u1eafng", this.hR / 2, n2 += g.f_l / 2 + 2 * g.D, 2);
        fd.var_fc_b.a(graphics, this.a, this.hR / 2, n2 += g.f_l + 6 * g.D, 2);
        n2 += g.f_l << 1;
        for (int i2 = 0; i2 < 6; ++i2) {
            if (this.aI != ee.a().var_dU_arr_a[i2].ag) continue;
            cZ cZ2 = j.b(ee.a().var_dU_arr_a[i2].p);
            if (cZ2.aD == -1) continue;
            int n3 = cZ2.av / 5;
            graphics.drawRegion(cZ2.b, 0, ee.b[0][0] * n3, (int)cZ2.au, n3, 0, this.hR / 2, n2 + g.f_l / 2, 3);
        }
        n2 += g.f_l / 2;
        fd.var_fc_a.a(graphics, "Ti\u1ec1n c\u01b0\u1ee3c: ", 10, n2 += g.f_l, 0);
        fd.var_fc_g.a(graphics, "" + this.hT, this.hR - 20, n2 + g.f_l / 2 - g.m / 2, 1);
        fd.var_fc_a.a(graphics, "Ti\u1ec1n \u0103n: ", 10, n2 += g.f_l, 0);
        fd.var_fc_g.a(graphics, "" + this.hU, this.hR - 20, n2 + g.f_l / 2 - g.m / 2, 1);
        fd.var_fc_a.a(graphics, "Ti\u1ec1n thu\u1ebf: ", 10, n2 += g.f_l, 0);
        fd.var_fc_g.a(graphics, "" + this.hV, this.hR - 20, n2 + g.f_l / 2 - g.m / 2, 1);
        fd.var_fc_a.a(graphics, "Ti\u1ec1n nh\u1eadn \u0111\u01b0\u1ee3c: ", 10, n2 += g.f_l, 0);
        fd.var_fc_g.a(graphics, "" + this.hW, this.hR - 20, n2 + g.f_l / 2 - g.m / 2, 1);
        super.paint(graphics);
    }
}

