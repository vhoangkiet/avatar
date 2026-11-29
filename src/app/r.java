package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class r
extends dF {
    private static Image var_javax_microedition_lcdui_Image_f;
    public static byte R;
    int ar;
    private static Image d;
    private static Image e;
    Vector r;
    public static byte i;
    private int aq;
    public static byte S;
    private int ao;
    public static Image var_javax_microedition_lcdui_Image_g;
    public static r a;
    private G var_G_g = new G(et.aP, 1);
    private int ap;
    public static aT var_aT_f;
    public byte T;
    private short H;
    private static Image c;

    public r() {
        ((g)this).c = new G(et.ae, 2);
        this.b = fd.ii != 0 ? new G(et.aj, 5) : this.var_G_g;
        ((g)this).a = new G(et.ad, 6);
        this.H = (short)(110 * g.D);
        if (fd.ii == 1) {
            this.H = (short)95;
        } else if (fd.ii == 0) {
            this.H = (short)(fd.var_int_C / 4);
            if (this.H < 70) {
                this.H = (short)(fd.var_int_C / 3);
            }
            if (fd.var_int_C < 180) {
                this.H = (short)(fd.var_int_C / 2);
            }
        }
        this.ao = fd.var_int_C / this.H + 1;
        if (this.ao * this.H > fd.var_int_C - this.H / 2) {
            this.ao -= 1;
        }
        this.ap = this.H / 2;
        this.aq = this.H / 2;
        this.aq += 10;
        if (fd.var_int_C > this.ao * this.H) {
            this.ap = (fd.var_int_C - this.ao * this.H) / 2 + this.H / 2;
        }
    }

    static {
        R = (byte)1;
        S = (byte)2;
        i = R;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 1: {
                q q2 = (q)this.r.elementAt(this.fn);
                if (dp.var_boolean_al && q2.an > GameMidlet.l.var_int_arr_b[3]) {
                    app.r.a().an();
                    return;
                }
                if (!q2.s) {
                    A.a().a(this.T, q2.O, "");
                    fd.ev();
                    return;
                }
                fd.var_dd_a.a(et.aY, new bT(this), 2);
                return;
            }
            case 2: {
                app.r.ao();
                return;
            }
            case 3: {
                this.void_c(1, -1);
                return;
            }
            case 4: {
                this.al();
                return;
            }
            case 5: {
                fd.ev();
                A.a().aJ();
                return;
            }
            case 6: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G(et.aj, 5));
                vector.addElement(new G("\u0110\u1ebfn b\u00e0n", 6));
                vector.addElement(dp.a().M);
                vector.addElement(new G(et.bn, 7));
                dr.a().a(vector, 0);
            }
        }
    }

    public final void an() {
        fd.a("Hi\u1ec7n t\u1ea1i b\u1ea1n kh\u00f4ng \u0111\u1ee7 X\u00e8ng \u0111\u1ec3 tham gia m\u00e0n ch\u01a1i, b\u1ea1n c\u00f3 mu\u1ed1n n\u1ea1p th\u00eam X\u00e8ng kh\u00f4ng?", new cM(this));
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 1: {
                fd.x(et.ac);
                A.a().g(this.T);
                return;
            }
            case 3: {
                fd.ev();
                aY.a().Q(GameMidlet.l.ag);
                return;
            }
            case 4: {
                app.r.ao();
                return;
            }
            case 5: {
                fd.ev();
                A.a().aJ();
                return;
            }
            case 6: {
                this.al();
                return;
            }
            case 7: {
                fd.ev();
                aY.a().Q(GameMidlet.l.ag);
            }
        }
    }

    @Override
    public final void i() {
        fd.ev();
        app.r.ao();
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        ei.a(graphics, "Ph\u00f2ng " + ei.var_java_lang_String_p + " " + this.T);
        this.c(graphics);
        dI.c(graphics, ((g)this).a, this.b, ((g)this).c);
        fd.M(graphics);
    }

    @Override
    public final void void_b() {
    }

    private void al() {
        fd.var_dd_a.a(et.bo, new cC(this), 3);
    }

    public final void ap() {
        int n2 = this.r.size() / this.ao;
        if (this.r.size() % this.ao != 0) {
            ++n2;
        }
        this.aq = 100 * g.D;
        if (fd.var_int_C < 200) {
            this.aq = 50;
        }
        fd.var_w_a.a(this.ap - this.H / 2, this.aq - this.H / 2, this.H, this.H, this.ao * this.H, n2 * this.H + 10, this.ao * this.H, fd.aF - (this.aq - this.H / 2) - 4, this.r.size());
    }

    public static r a() {
        if (a == null) {
            a = new r();
            return a;
        }
        return a;
    }

    @Override
    public final void a(int n2, boolean bl2) {
        if (bl2 && this.fn == n2 && this.var_G_g != null) {
            this.var_G_g.aT();
        }
        if (n2 >= 0 && n2 < this.r.size()) {
            super.a(n2, bl2);
        }
    }

    private static void ao() {
        fd.var_w_a.var_boolean_z = false;
        A.a().aI();
        fd.ev();
    }

    @Override
    public final void S() {
        dI.cg();
        dF.di();
        this.fn = 0;
        fd.var_dq_a.ad(i);
        if (c == null) {
            try {
                c = Image.createImage((String)(et.java_lang_String_d() + "/on/imgkhungsoban.on"));
                d = Image.createImage((String)(et.java_lang_String_d() + "/on/imgNumPlayer.on"));
                e = Image.createImage((String)(et.java_lang_String_d() + "/on/imgPlay.on"));
                var_javax_microedition_lcdui_Image_f = Image.createImage((String)(et.java_lang_String_d() + "/on/imgLock.on"));
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        fd.cfr_renamed_1 = 1;
        ((g)this).f_f = true;
        GameMidlet.l.var_boolean_q = false;
        hm.t(this.T);
        super.S();
    }

    @Override
    public final void p() {
        if (dI.aQ && fd.ii != 0) {
            return;
        }
        super.p();
    }

    protected final void am() {
        fd.var_dd_a.a(et.bq, new cj(this), 0);
    }

    public final void b(Vector vector) {
        this.r = vector;
    }

    private void c(Graphics graphics) {
        int n2;
        graphics.translate(this.ap, this.aq);
        graphics.translate(0, -w.aO);
        int n3 = w.aO / this.H * this.ao - this.ao;
        if (n3 < 0) {
            n3 = 0;
        }
        if ((n2 = n3 + fd.aF / this.H * this.ao + (this.ao << 1) + this.ao) > this.r.size()) {
            n2 = this.r.size();
        }
        while (n3 < n2) {
            int n4 = n3 % this.ao * this.H;
            int n5 = n3 / this.ao * this.H;
            q q2 = (q)this.r.elementAt(n3);
            if (!(fd.var_boolean_bP && ((g)this).f_f || n3 != this.fn)) {
                graphics.drawImage(var_javax_microedition_lcdui_Image_g, n4, n5, 3);
            }
            var_aT_f.a(q2.P, n4, n5, 0, 3, graphics);
            graphics.drawImage(c, n4 - this.H / 4, n5 - 30 * g.D, 3);
            fd.var_fc_g.a(graphics, "" + q2.O, n4 - this.H / 4, n5 - 30 * g.D - g.m / 2, 2);
            if (q2.an > 0) {
                fd.var_fc_g.a(graphics, q2.c, n4, n5 - 30 * g.D - g.m / 2, 2);
            }
            if (i == R && q2.Q < 4) {
                graphics.drawImage(d, n4 + this.H / 4, n5 - 30 * g.D, 3);
                fd.f.a(graphics, "" + q2.Q, n4 + this.H / 4, n5 - 30 * g.D - g.m / 2, 2);
            }
            if (q2.t) {
                graphics.drawImage(d, n4 - this.H / 4, n5 + this.H / 3, 3);
                graphics.drawImage(e, n4 - this.H / 4, n5 + this.H / 3, 3);
            }
            if (q2.s) {
                graphics.drawImage(d, n4 + this.H / 4, n5 + this.H / 3, 3);
                graphics.drawImage(var_javax_microedition_lcdui_Image_f, n4 + this.H / 4, n5 + this.H / 3, 3);
            }
            ++n3;
        }
    }
}

