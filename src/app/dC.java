package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class dC
extends dF {
    private int I;
    private G R;
    private int C;
    private Vector ar;
    private static dC b;
    private int f_fd;
    private int ff;
    private int aF;
    private G S;
    private G var_G_p;
    private int fe;
    private Image var_javax_microedition_lcdui_Image_p;
    private int fc = 0;
    private dF c;
    private int H;
    private int fg;

    public dC() {
        this.f_fd = 0;
        new h(0, 1);
        this.ff = 0;
        this.fg = -1;
    }

    static {
    }

    @Override
    public final void void_b() {
        int n2;
        if (this.c != null) {
            this.c.void_b();
        }
        if (this.fc == 0) {
            dz dz2 = (dz)this.ar.elementAt(this.fn);
            n2 = fd.var_fc_a.a(dz2.L);
        } else {
            n2 = fd.var_fc_a.a(et.B[this.fn]);
        }
        if (n2 > this.C - 20) {
            this.ff += this.fg;
            if (this.ff <= -(n2 - (this.C - 30))) {
                this.fg = 1;
            }
            if (this.ff > 0) {
                this.fg = -1;
            }
        } else {
            this.ff = 0;
        }
        if (this.f_fd == 0) {
            if (dk.dR != 25) {
                this.a = this.R;
                ((g)this).b = null;
                return;
            }
            this.a = null;
            ((g)this).b = this.S;
            return;
        }
        this.a = null;
        ((g)this).b = null;
    }

    public final void b(dF dF2) {
        this.de();
        this.f_fd = 0;
        this.fn = 0;
        this.c = dF2;
        this.o();
        super.S();
    }

    public final void de() {
        String string;
        if (this.var_javax_microedition_lcdui_Image_p == null) {
            aL.i(et.bv);
            this.var_javax_microedition_lcdui_Image_p = aL.a("coin");
            aL.h();
        }
        if (dk.dR == 25) {
            this.fc = 1;
            string = et.A[1];
            aK.a().x(0, 0);
            fd.ev();
        } else {
            string = et.A[0];
            this.fc = 0;
        }
        this.bW();
        dM.a().a(string, this.C, this.aF, 2);
        if (dI.aQ) {
            dM.a().I = 25 + dF.fm + 1;
        }
        this.I = dM.a().I;
        this.df();
    }

    @Override
    public final void a(int n2, boolean bl2) {
        if (bl2 && this.fn == n2) {
            if (((g)this).b != null) {
                ((g)this).b.aT();
            } else if (this.a != null) {
                this.a.aT();
            }
        }
        super.a(n2, bl2);
    }

    public final void i(Vector vector) {
        this.bW();
        this.ar = vector;
        this.df();
        this.ff = 0;
    }

    private void df() {
        if (this.ar != null) {
            this.ar.size();
            int n2 = this.ar.size() * this.fe;
            int n3 = this.ar.size();
            if (dk.dR == 25) {
                n2 = this.fe << 1;
                n3 = 2;
            }
            int n4 = this.C;
            fd.var_w_a.a(this.H, this.I + (!dI.aQ ? dM.bj + g.f_E : 0), this.C, this.fe, n4, n2, n4, this.aF - (dM.bj + 2 * g.f_E) - g.f_E, n3);
        }
    }

    private void A(Graphics graphics) {
        for (int i2 = 0; i2 < 2; ++i2) {
            if (!this.f_f && i2 == this.fn) {
                fd.var_dq_a.g(graphics, this.H + 3 * g.D, i2 * this.fe + 5, this.C - 6 * g.D, this.fe);
            }
            fd.var_fc_a.a(graphics, et.B[i2], this.H + 10 + (this.fn == i2 ? this.ff : 0), i2 * this.fe + 5 + this.fe / 2 - g.f_l / 2, 0);
        }
    }

    public static dC a() {
        if (b == null) {
            b = new dC();
        }
        return b;
    }

    private void bW() {
        if (dI.aQ) {
            this.C = fd.var_int_C + 8;
            this.aF = fd.aF - 25 - dF.fm + (g.f_E << 1);
        } else {
            this.C = dl.a().em;
            this.aF = dl.a().en;
        }
        this.fe = dF.fh;
        this.H = fd.ib - this.C / 2;
    }

    @Override
    public final void o() {
        this.a = this.R = new G(et.A[0], 1);
        ((g)this).b = this.S = new G(et.aP, 2);
        ((g)this).c = this.var_G_p = new G(et.ae, 0);
    }

    private void dg() {
        String string;
        if (this.f_fd == 0) {
            this.f_fd = 1;
            this.a = null;
            string = et.A[2];
        } else {
            string = this.fc == 1 ? et.A[1] : et.A[0];
            this.f_fd = 0;
        }
        dM.a().c(string, this.f_fd);
    }

    @Override
    public final void p() {
        super.p();
        if (!dI.aQ) {
            if (fd.var_boolean_arr_g[4] || fd.var_boolean_arr_g[6]) {
                this.dg();
            }
            if (fd.aj && fd.a(0, dM.a().I, fd.var_int_C, dM.bj)) {
                fd.aj = false;
                this.dg();
            }
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        if (dI.aQ) {
            fd.var_dq_a.t(graphics);
            fd.var_dq_a.a(graphics, et.cY.toUpperCase(), GameMidlet.l.var_int_arr_b[0] + et.aD, GameMidlet.l.var_int_arr_b[2] + et.aE);
        } else if (this.c != null) {
            this.c.b(graphics);
        }
        if (de.var_de_a == null || fd.var_aF_a != de.var_de_a) {
            if (!dI.aQ) {
                dM.a().E(graphics);
                graphics.translate(0, this.I + dM.bj + g.f_E);
                graphics.setClip(this.H + 5, 0, this.C - 10, dM.a().aF - dM.bj - 2 * g.f_E);
            } else {
                graphics.translate(0, this.I);
                graphics.setClip(this.H + 5, 0, this.C - 10, this.aF);
            }
            if (this.f_fd == 1) {
                int n2 = (this.aF - dM.bj + (g.f_E << 1)) / 6;
                fd.d.a(graphics, et.bB + GameMidlet.l.var_java_lang_String_a, this.H + this.C / 2, n2 / 2, 2);
                if (!aJ.Y) {
                    fd.d.a(graphics, et.bI + ": " + GameMidlet.l.var_java_lang_String_c, this.H + this.C / 2, n2 / 2 + n2, 2);
                }
                fd.d.a(graphics, GameMidlet.l.var_int_arr_b[2] + et.aE, this.H + this.C / 2, n2 / 2 + (n2 << 1), 2);
                if (aJ.Y) {
                    fd.d.a(graphics, dp.c(), this.H + this.C / 2, n2 / 2 + n2 * 3, 2);
                }
            } else {
                graphics.translate(0, -w.aO);
                if (this.fc == 0) {
                    this.B(graphics);
                } else {
                    this.A(graphics);
                }
            }
            if (fd.var_eB_b == null || !eB.bE) {
                super.paint(graphics);
            }
            fd.L(graphics);
        }
    }

    @Override
    public final void void_c(int n2) {
    }

    private void B(Graphics graphics) {
        int n2;
        int n3 = this.var_javax_microedition_lcdui_Image_p.getWidth() + 14;
        int n4 = this.ar.size();
        for (n2 = 0; n2 < n4; ++n2) {
            if (n2 == this.fn && !this.f_f) {
                if (dI.aQ) {
                    graphics.setColor(14328855);
                    graphics.fillRect(this.H, n2 * this.fe, this.C - 3 * g.D, this.fe);
                } else {
                    fd.var_dq_a.g(graphics, this.H + 6, n2 * this.fe, this.C - 6 * g.D, this.fe);
                }
            }
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_p, this.H + n3 / 2, n2 * this.fe + this.fe / 2, 3);
        }
        for (n2 = 0; n2 < n4; ++n2) {
            dz dz2 = (dz)this.ar.elementAt(n2);
            graphics.setClip(this.H + n3 - 3, w.aO, this.C - n3 - 2, this.aF - (!dI.aQ ? dM.bj + 2 * g.f_E : 0));
            fd.var_fc_a.a(graphics, dz2.L, this.H + n3, n2 * this.fe + this.fe / 2 - g.f_l / 2, 0);
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                fd.var_w_a.var_boolean_z = false;
                this.c.S();
                this.var_javax_microedition_lcdui_Image_p = null;
                return;
            }
            case 1: 
            case 2: {
                if (this.fc != 0) {
                    fd.var_dd_a.c(et.bz, 100, 1);
                    return;
                }
                dz dz2 = (dz)this.ar.elementAt(this.fn);
                if (dz2.N.indexOf("napthe:") != -1) {
                    String string = dz2.N.substring(0, dz2.N.indexOf("napthe:") + 7);
                    String string2 = fd.var_fc_a.a(dz2.N, string, "");
                    string = dz2.L;
                    eu[] euArray = new eu[2];
                    eu[] euArray2 = euArray;
                    euArray[0] = new eu();
                    euArray2[1] = new eu();
                    euArray2[0].aQ(0);
                    euArray2[1].aQ(1);
                    de.a().a(euArray2, string, et.d, new G(et.dr, new ca(this, string2, euArray2)));
                    fd.var_aF_a = de.a();
                    return;
                }
                if (dz2.N.indexOf("ServerNap:") == -1) {
                    fd.ev();
                    aY aY2 = aY.a();
                    String string = dz2.M;
                    aY2.o((byte)-91);
                    aY2.l(string);
                    aY2.cd();
                    return;
                }
                String string = dz2.N.substring(0, dz2.N.indexOf("ServerNap:") + 10);
                string = fd.var_fc_a.a(dz2.N, string, "");
                l l2 = l.a();
                l2.o(-76);
                l2.l(string);
                l2.cd();
                fd.ev();
                return;
            }
            case 100: {
                try {
                    if (fd.var_dd_a.java_lang_String_b().equals("")) {
                        return;
                    }
                    n2 = Integer.parseInt(fd.var_dd_a.java_lang_String_b());
                    aK.a().x(n2, this.fn == 0 ? 1 : 0);
                    fd.ev();
                    return;
                }
                catch (Exception exception) {}
            }
        }
    }
}

