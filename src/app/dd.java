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

public final class dd
extends av {
    private be c;
    private Image var_javax_microedition_lcdui_Image_b;
    private int aF;
    private String[] l;
    private int C;
    private eu var_eu_b = new eu();
    public dd() {
        this.var_eu_b.aT = false;
    }

    static {
    }

    @Override
    public final void void_c(int n2) {
        this.var_eu_b.i(n2);
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 120: {
                fd.var_av_a = null;
                return;
            }
        }
        fd.var_dF_e.d(n2, n3);
    }

    public final void c(String string, int n2, int n3) {
        this.a(string, n3);
        ((g)this).b = new G(et.aA, n2);
        fd.var_av_a = this;
        this.var_eu_b.g(true);
    }

    public final void a(Image image) {
        this.var_javax_microedition_lcdui_Image_b = image;
        this.aF += image.getHeight();
        this.ce();
    }

    @Override
    public final void p() {
        this.var_eu_b.dV();
        if (this.var_eu_b.p()) {
            ((g)this).c = this.var_eu_b.a();
        }
        if (dI.aQ && fd.ii != 0) {
            return;
        }
        super.p();
    }

    public final void m(String string) {
        this.var_eu_b.t(string);
    }

    public final void ce() {
        this.var_eu_b.var_int_H = fd.ib - this.var_eu_b.hf / 2;
        int n2 = fd.aF;
        this.var_eu_b.I = n2 - (n2 - fd.l[0].I + 5) - this.var_eu_b.hg - 8;
    }

    public final void a(String string, be be2, int n2) {
        this.a(string, n2);
        this.c = be2;
        ((g)this).b = new G(et.aA, this.c);
        fd.var_av_a = this;
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        fd.var_dq_a.a(graphics, fd.ib - this.C / 2, fd.aF - this.aF - (fd.aF - fd.l[0].I + 5), this.C, this.aF, 0);
        int n2 = fd.aF - this.aF - (fd.aF - fd.l[0].I + 5) + (this.aF - this.var_eu_b.hg - 8) / 2 - (this.l.length >> 1) * g.f_l - g.f_l / 2;
        if (this.var_javax_microedition_lcdui_Image_b != null) {
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_b, fd.ib, this.var_eu_b.I - this.var_javax_microedition_lcdui_Image_b.getHeight() / 2 - 5 * g.D, 3);
            n2 -= this.var_javax_microedition_lcdui_Image_b.getHeight() / 2;
        }
        int n3 = 0;
        while (n3 < this.l.length) {
            fd.var_fc_a.a(graphics, this.l[n3], fd.ib, n2, 2);
            ++n3;
            n2 += g.f_l;
        }
        this.var_eu_b.G(graphics);
        if (dI.aQ) {
            fd.N(graphics);
            fd.var_dq_a.u(graphics);
            fd.var_dq_a.b(graphics, this.a, ((g)this).b, ((g)this).c);
            return;
        }
        super.paint(graphics);
    }

    public final String java_lang_String_b() {
        return this.var_eu_b.g();
    }

    private void a(String string, int n2) {
        this.var_javax_microedition_lcdui_Image_b = null;
        this.C = fd.var_int_C - 40;
        this.aF = 70 * g.D;
        if (fd.var_fc_a.a(string) + 20 < this.C) {
            this.C = fd.var_fc_a.a(string) + 20;
        }
        if (this.C < fd.var_int_C / 2) {
            this.C = fd.var_int_C / 2;
        }
        this.l = fd.var_fc_a.java_lang_String_arr_a(string, this.C - 20);
        this.var_eu_b = new eu();
        this.var_eu_b.aT = false;
        this.var_eu_b.hf = this.C - 10;
        this.ce();
        this.var_eu_b.t("");
        this.var_eu_b.aQ(n2);
        this.a = new G(et.ae, 120);
        fd.var_av_a = this;
    }
}

