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

public final class dI
extends dF {
    private int fr;
    private static int aV;
    private int fl;
    private int C;
    private int dn;
    private int H;
    public int cZ = 0;
    private static aT u;
    private int aF;
    private int var_int_aC;
    private int aT;
    public static dI a;
    private int cr = 0;
    private boolean aI = false;
    private int ar;
    private int da;
    private int am;
    private int aX;
    public static boolean aQ;
    private int cP;
    private int aU;
    private static int aW;
    private int bC;
    private static int ap;
    private G T;
    private int I;
    private static int aq;
    private int bp;
    private static boolean var_boolean_aC;
    private static Image E;
    public static int ad;
    private static int dc;
    public dI() {
        this.dn = 2;
        this.aT = 0;
        this.aU = -40;
        this.aX = 1;
        this.T = new G(et.aP, 0);
        this.c = new G(et.ay, 1);
        ((g)this).a = new G("Top", 2);
        if (fd.ii == 0) {
            this.b = new G(et.aP, 3);
        }
    }

    static {
        aQ = true;
        ad = 0;
    }

    private static void ch() {
        fd.fp = dF.fh;
        if (fd.ii == 0) {
            fd.fp = g.k + 5;
        }
        fd.aF = fd.var_fd_b.getHeight() - fd.fp;
        for (int i2 = 0; i2 < 3; ++i2) {
            fd.l[i2].I = fd.id - fd.fp;
        }
    }

    @Override
    public final void b(Graphics graphics) {
        fd.var_dq_a.t(graphics);
        if (fd.ih != 2) {
            fd.var_dq_a.c(graphics, fd.ib, (this.var_int_aC - dI.u.cX / 2) / 2);
        }
        graphics.translate(this.bp, this.var_int_aC);
        graphics.translate(-aV, 0);
        for (int i2 = 0; i2 < et.F.length; ++i2) {
            int n2 = i2;
            u.a(n2, n2 % this.ar * this.aF, i2 / this.ar * this.bC, 0, 3, graphics);
            fd.var_fc_c.a(graphics, et.F[i2], i2 % this.ar * this.aF, i2 / this.ar * this.bC + dI.u.cX / 2 + 5, 2);
            if (this.cZ != i2 || fd.var_boolean_bP && var_boolean_aC) continue;
            graphics.drawImage(E, i2 % this.ar * this.aF, i2 / this.ar * this.bC, 3);
        }
    }

    @Override
    public final void void_b() {
        if (this.C > 0) {
            this.C -= 1;
            if (this.C == 0 && fd.var_dF_e != eb.var_eb_a) {
                this.db();
            }
        }
        if (this.fl != 0) {
            if (aV < 0 || aV > aq) {
                if (this.fl > 500) {
                    this.fl = 500;
                } else if (this.fl < -500) {
                    this.fl = -500;
                }
                this.fl -= this.fl / 5;
                if (v.h(this.fl / 10) <= 10) {
                    this.fl = 0;
                }
            }
            dc = aV += this.fl / 15;
            this.fl -= this.fl / 20;
        } else if (aV < 0) {
            dc = 0;
        } else if (aV > aq) {
            dc = aq;
        }
        if (aV != dc) {
            ap = dc - aV << 2;
            aV += (aW += ap) >> 4;
            aW &= 15;
        }
        if (this.aT >= 0) {
            this.aU += this.aX * this.aT;
            this.aT += this.aX * this.dn;
            if (this.aT <= 0) {
                this.aX = -this.aX;
            }
            if (this.aU > 0) {
                this.aX = -this.aX;
                this.aT -= 2 * this.dn;
            }
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        this.b(graphics);
        dI.c(graphics, ((g)this).a, this.b, this.c);
        fd.N(graphics);
        fd.M(graphics);
    }

    @Override
    public final void i() {
        this.d(1, -1);
    }

    public static void dj() {
        u = null;
        E = null;
        dJ.F = null;
    }

    public static void c(Graphics graphics, G g2, G g3, G g4) {
        fd.N(graphics);
        fd.var_dq_a.u(graphics);
        if (fd.var_ds_a == null && (fd.var_av_a == null || fd.var_av_a == ey.var_ey_b)) {
            fd.var_dq_a.b(graphics, g2, g3, g4);
        }
    }

    public static dI a() {
        if (a == null) {
            a = new dI();
        }
        return a;
    }

    public static void cg() {
        if (aQ && dK.aS) {
            dK.aS = false;
            dK.a().o[4] = 0;
            fd.var_fd_b.eo();
            dI.ch();
        }
    }

    private void db() {
        var_boolean_aC = true;
        this.T.aT();
    }

    @Override
    public final void S() {
        this.fn = 2;
        fd.var_ds_a = null;
        fd.eu();
        if (u == null) {
            aL.i(et.bx);
            app.aT.a("up", 13 * g.D, 11 * g.D);
            aL.h();
            try {
                int n2 = 70 * g.D;
                if (fd.ii == 0) {
                    n2 = 40;
                }
                int n3 = n2;
                u = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/iconGame0.on")), n3, n3);
                E = Image.createImage((String)(et.java_lang_String_d() + "/on/select.on"));
                if (dJ.F == null) {
                    dJ.F = Image.createImage((String)(et.java_lang_String_d() + "/on/logo.on"));
                }
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        super.S();
        this.var_int_aC = fd.aF / 2 - g.f_l;
        this.ar = 4;
        this.da = 70 * g.D;
        if (fd.ii == 0) {
            this.da = 40;
        }
        this.aF = fd.var_int_C / this.ar;
        if (this.aF > 100 * g.D) {
            this.aF = 100 * g.D;
        }
        this.bC = dI.u.cX + g.f_l + 5 * g.D;
        this.bp = (fd.var_int_C - this.ar * this.aF) / 2 + this.aF / 2;
        aq = this.ar * this.aF - fd.var_int_C;
        if (aq < 0) {
            aq = 0;
        }
        dI.ch();
        if (fd.cfr_renamed_1 == 0) {
            fd.cfr_renamed_1 = 1;
        }
        var_boolean_aC = true;
        aQ = true;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                switch (this.cZ) {
                    case 0: 
                    case 1: 
                    case 2: 
                    case 3: {
                        n2 = this.cZ;
                        fd.ev();
                        aY.a().T(3);
                        dp.f_aY = (byte)n2;
                        return;
                    }
                    case 4: {
                        ey.a().dZ();
                    }
                }
                return;
            }
            case 1: {
                ad = 1;
                fd.var_w_a.var_boolean_z = false;
                aY aY2 = aY.a();
                aY2.o((byte)-96);
                aY2.cd();
                fd.ev();
                return;
            }
            case 2: {
                aY.a().X(1);
                fd.ev();
                return;
            }
            case 3: {
                this.db();
            }
        }
    }

    @Override
    public final void p() {
        int n2;
        this.H += 1;
        if (fd.k(4)) {
            if (this.cZ % this.ar > 0) {
                this.cZ -= 1;
            }
        } else if (fd.k(6)) {
            if (this.cZ < dI.u.cY - 1 && this.cZ % this.ar < this.ar - 1) {
                this.cZ += 1;
            }
        } else if (fd.k(2)) {
            if (this.cZ / this.ar > 0) {
                this.cZ -= this.ar;
            }
        } else if (fd.k(8) && this.cZ / this.ar < dI.u.cY / this.ar && this.cZ + this.ar < dI.u.cY) {
            this.cZ += this.ar;
        }
        if (fd.aj) {
            for (n2 = 0; n2 < et.F.length; ++n2) {
                if (!fd.b(this.bp + n2 % this.ar * this.aF - this.da / 2, this.var_int_aC + n2 / this.ar * this.bC - this.da / 2, this.da, this.da + g.f_l + 10)) continue;
                this.fr = fd.hZ;
                this.I = this.H;
                this.cr = aV;
                this.fl = 0;
                fd.aj = false;
                this.aI = true;
                break;
            }
        }
        if (this.aI) {
            int n3;
            n2 = this.H - this.I;
            int n4 = this.fr - fd.hX;
            this.fr = fd.hX;
            if (fd.bI) {
                if (this.H % 2 == 0) {
                    this.am = fd.hX;
                    this.cP = this.H;
                }
                this.fl = 0;
                if (dc > 0 && dc < aq) {
                    this.cr = dc = this.cr + n4;
                } else {
                    dc = this.cr + fd.int_q() / 2;
                }
                aV = dc;
                if (n2 < 20) {
                    n4 = (dc + fd.hX - (this.bp - this.aF / 2)) / this.aF;
                    n3 = (fd.hY - (this.var_int_aC - this.aF / 2)) / this.bC;
                    this.cZ = n3 * this.ar + n4;
                    if (this.cZ < 0) {
                        this.cZ = 0;
                    }
                    if (this.cZ >= et.F.length) {
                        this.cZ = et.F.length - 1;
                    }
                }
                if (v.h(fd.int_r()) < 10 * g.D && v.h(fd.int_q()) < 10 * g.D) {
                    if (n2 > 3 && n2 < 8) {
                        var_boolean_aC = false;
                    }
                } else {
                    var_boolean_aC = true;
                }
            }
            if (fd.bJ) {
                n4 = this.am - fd.hX;
                n3 = this.H - this.cP;
                if (v.h(n4) > 40 && n3 < 20 && dc > 0 && dc < aq) {
                    this.fl = n4 / n3 * 10;
                }
                this.cP = -1;
                if (v.h(fd.int_r()) < 10 * g.D && v.h(fd.int_q()) < 10 * g.D) {
                    if (n2 <= 4) {
                        this.C = 5;
                        var_boolean_aC = false;
                    } else if (!var_boolean_aC) {
                        this.db();
                    }
                }
                this.aI = false;
                fd.bJ = false;
            }
        }
        if (fd.ii != 0) {
            return;
        }
        super.p();
    }
}

