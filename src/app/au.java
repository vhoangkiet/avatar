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

public final class au
extends dF {
    private short P;
    private int bW;
    private Image m;
    private G o;
    private Image var_javax_microedition_lcdui_Image_j;
    private dF var_dF_a;
    private G n;
    private h var_h_g;
    private long var_long_j = 0L;
    private int bY;
    private boolean L;
    private boolean[] c;
    private Image l;
    private int cb;
    private int ca;
    private boolean M = false;
    private int bX;
    private static au var_au_a;
    private Vector var_java_util_Vector_p;
    private int bZ;
    private Vector y = new Vector();
    private G var_G_p;
    private aT var_aT_g;
    private boolean K;
    private int aC;
    private Image k;

    public au() {
        aL.i(et.by);
        this.var_javax_microedition_lcdui_Image_j = aL.a("c");
        this.l = aL.a("sq");
        this.m = aL.a("q");
        this.var_aT_g = aT.a("st", 11 * g.D, 11 * g.D);
        this.k = aL.a("cb");
        aL.h();
        this.bW = fd.var_int_C < 200 ? 80 : 90;
        this.var_h_g = new h(fd.var_int_C, fd.ic);
        this.bY = 30;
        this.ca = 360 / this.bY;
        this.n = new G(et.ei, 0);
        this.o = new G(et.ac, 1);
        this.var_G_p = new G(et.ae, 2);
        this.b = this.n;
        this.bZ = 90;
        this.c = new boolean[3];
        this.var_java_util_Vector_p = new Vector();
    }

    static {
    }

    @Override
    public final void void_b() {
        Object object;
        int n2;
        int n3;
        this.var_dF_a.void_b();
        if (this.aC > 0) {
            this.bX -= this.aC;
            if (this.bX < 0) {
                this.bX += 7200;
            }
            if (this.aC < 10) {
                if (this.bX / 20 % 30 == 0) {
                    this.aC = 0;
                }
            } else {
                this.aC -= 1;
            }
            if (fd.ia % 8 == 4) {
                n3 = v.g(this.ca);
                n2 = this.bX / 20 + n3 * this.bY;
                if (n2 > 360) {
                    n2 -= 360;
                }
                n2 = v.e(n2);
                n3 = this.bW * v.d(n2) >> 10;
                n2 = -(this.bW * v.c(n2)) >> 10;
                au au2 = this;
                au2.m(au2.var_h_g.H + n3, this.var_h_g.I + n2);
            }
        } else if (this.K) {
            object = this;
            this.K = false;
            this.L = true;
            this.M = false;
            this.var_long_j = System.currentTimeMillis() / 100L;
            for (n2 = 0; n2 < ((au)object).y.size(); ++n2) {
                aV aV2 = (aV)((au)object).y.elementAt(n2);
                int n4 = n2 == 0 ? 150 : (n2 == 1 ? 180 : 210);
                n4 = v.e(n4);
                int n5 = ((au)object).bW * v.d(n4) >> 10;
                n4 = -(((au)object).bW * v.c(n4)) >> 10;
                aV2.H = ((au)object).var_h_g.H + n5;
                aV2.I = ((au)object).var_h_g.I + n4;
            }
        }
        if (this.b == this.o) {
            n3 = 0;
            for (n2 = 0; n2 < this.c.length; ++n2) {
                if (!this.c[n2]) continue;
                ++n3;
            }
            if (n3 == 3) {
                this.b = this.var_G_p;
            }
        }
        for (n3 = 0; n3 < this.var_java_util_Vector_p.size(); ++n3) {
            object = (dZ)this.var_java_util_Vector_p.elementAt(n3);
            ((dE)object).H += ((dZ)object).aC;
            if (((dZ)object).aC > 1 || ((dZ)object).aC < -1) {
                ((dZ)object).aC -= ((dZ)object).aC / v.h(((dZ)object).aC);
            }
            ((dE)object).I += ((dZ)object).aF;
            ((dZ)object).aF += 1;
            ((dZ)object).gb += 1;
            if (((dZ)object).gb <= 20) continue;
            this.var_java_util_Vector_p.removeElement(object);
        }
        if (this.L) {
            for (n3 = 0; n3 < this.y.size(); ++n3) {
                if (this.c[n3] || System.currentTimeMillis() / 100L - this.var_long_j <= (long)((n3 + 1) * 5)) continue;
                this.c[n3] = true;
                object = (aV)this.y.elementAt(n3);
                this.m(((aV)object).H, ((aV)object).I);
            }
        }
    }

    private void l(Graphics graphics) {
        for (int i2 = 0; i2 < this.var_java_util_Vector_p.size(); ++i2) {
            dZ dZ2 = (dZ)this.var_java_util_Vector_p.elementAt(i2);
            this.var_aT_g.a(dZ2.gb / 5, dZ2.H, dZ2.I, 0, 3, graphics);
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        this.var_dF_a.b(graphics);
        fd.N(graphics);
        int n7 = this.bX / 20;
        for (n6 = 0; n6 < this.ca; ++n6) {
            n5 = n7 + n6 * this.bY;
            if (n5 > 360) {
                n5 -= 360;
            }
            if (n5 < 82 || n5 > 278) continue;
            n4 = v.e(n5);
            n3 = this.bW * v.d(n4) >> 10;
            n2 = -(this.bW * v.c(n4)) >> 10;
            graphics.drawImage(this.k, this.var_h_g.H + n3, this.var_h_g.I + n2, 3);
        }
        if (this.L) {
            Graphics graphics2 = graphics;
            au au2 = this;
            block7: for (n4 = 0; n4 < au2.y.size(); ++n4) {
                if (System.currentTimeMillis() / 100L - au2.var_long_j <= (long)((n4 + 1) * 5)) continue;
                aV aV2 = (aV)au2.y.elementAt(n4);
                switch (aV2.i) {
                    case 1: {
                        j.dQ_a(aV2.P).c(graphics2, aV2.H, aV2.I, 3);
                        fd.var_fc_b.a(graphics2, aV2.t, aV2.H - 17, aV2.I - 7, 1);
                        continue block7;
                    }
                    case 2: {
                        fd.var_fc_b.a(graphics2, et.aD, aV2.H, aV2.I - g.k / 2, 2);
                        fd.var_fc_b.a(graphics2, String.valueOf(aV2.dd), aV2.H - 17, aV2.I - 8, 1);
                        continue block7;
                    }
                    case 3: {
                        fd.var_fc_b.a(graphics2, "xp", aV2.H, aV2.I - g.k / 2, 2);
                        fd.var_fc_b.a(graphics2, String.valueOf(aV2.de), aV2.H - 17, aV2.I - 8, 1);
                        continue block7;
                    }
                    case 4: {
                        fd.var_fc_b.a(graphics2, et.aE, aV2.H, aV2.I - g.k / 2, 2);
                        fd.var_fc_b.a(graphics2, String.valueOf(aV2.df), aV2.H - 17, aV2.I - 8, 1);
                    }
                }
            }
        }
        n6 = 0;
        for (n5 = 0; n5 < this.ca; ++n5) {
            n4 = n7 + n5 * this.bY;
            if (n4 > 360) {
                n4 -= 360;
            }
            if (n4 < 82 || n4 > 278) continue;
            n3 = v.e(n4);
            n2 = this.bW * v.d(n3) >> 10;
            n3 = -(this.bW * v.c(n3)) >> 10;
            long l2 = System.currentTimeMillis() / 100L - this.var_long_j;
            if (!this.L || n4 < 150 || n4 > 210 || l2 <= (long)((n6 + 1) * 5) && l2 > (long)((n6 + 1) * 5 - 5)) {
                graphics.drawImage(this.m, this.var_h_g.H + n2, this.var_h_g.I + n3, 3);
            } else {
                ++n6;
            }
            graphics.drawImage(this.var_javax_microedition_lcdui_Image_j, this.var_h_g.H + n2, this.var_h_g.I + n3, 3);
        }
        graphics.drawRegion(this.l, 0, 0, 64, 62, 0, this.var_h_g.H, this.var_h_g.I, 40);
        graphics.drawRegion(this.l, 0, 0, 64, 62, 1, this.var_h_g.H, this.var_h_g.I, 24);
        n4 = v.e(this.bZ);
        n3 = (this.bW / 3 + 2) * v.d(n4) >> 10;
        n2 = -((this.bW / 3 + 2) * v.c(n4)) >> 10;
        n7 = this.bZ + 90;
        if (n7 > 360) {
            n7 -= 360;
        }
        n7 = v.e(n7);
        n4 = 6 * v.d(n7) >> 10;
        n7 = -(6 * v.c(n7)) >> 10;
        int n8 = this.bZ - 90;
        if (n8 < 0) {
            n8 += 360;
        }
        n8 = v.e(n8);
        int n9 = 6 * v.d(n8) >> 10;
        n8 = -(6 * v.c(n8)) >> 10;
        graphics.setColor(14483456);
        graphics.fillTriangle(this.var_h_g.H + n3, this.var_h_g.I + n2, this.var_h_g.H + n4, this.var_h_g.I + n7, this.var_h_g.H + n9, this.var_h_g.I + n8);
        graphics.fillRoundRect(this.var_h_g.H - 6, this.var_h_g.I - 6, 12, 12, 12, 12);
        if (this.L || this.aC > 0) {
            this.l(graphics);
        }
        super.paint(graphics);
    }

    public static au a() {
        if (var_au_a == null) {
            var_au_a = new au();
            return var_au_a;
        }
        return var_au_a;
    }

    public final void a(int n2, int n3, Vector vector) {
        if (n2 != GameMidlet.l.ag) {
            i i2 = dk.b(n2);
            if (i2 != null) {
                au.a(vector, i2, n3 + 100 + 20);
                return;
            }
            return;
        }
        this.b = this.o;
        this.y = vector;
        this.aC = 100 + (this.cb - 90);
        this.K = true;
        fd.eu();
    }

    public final void a(dF dF2, short s2) {
        this.var_dF_a = dF2;
        this.P = s2;
        fd.i[5] = false;
        super.S();
    }

    private void m(int n2, int n3) {
        for (int i2 = 0; i2 < 10; ++i2) {
            int n4 = 1;
            if (i2 % 2 == 0) {
                n4 = -1;
            }
            dZ dZ2 = new dZ(n2, n3);
            new dZ(n2, n3).gb = 0;
            dZ2.aC = n4 * (v.g(80) / 10);
            dZ2.aF = -v.g(70) / 10;
            this.var_java_util_Vector_p.addElement(dZ2);
        }
    }

    private static void a(Vector vector, i i2, int n2) {
        for (int i3 = 0; i3 < vector.size(); ++i3) {
            aV aV2 = (aV)vector.elementAt(i3);
            String string = "";
            switch (aV2.i) {
                case 1: {
                    dQ dQ2 = j.dQ_a(aV2.P);
                    da da2 = j.var_da_arr_a[dQ2.az];
                    fd.a(0, i2.H, ((dE)i2).I - 50, -1, v.a(da2.ax * g.D, da2.ay * g.D, da2.au * g.D, da2.av * g.D, j.b((int)da2.aw).b), n2);
                    break;
                }
                case 2: {
                    string = "+" + aV2.dd + et.aD;
                    i i4 = i2;
                    i4.e(i4.var_int_arr_b[0] + aV2.dd);
                    n2 += 20;
                    break;
                }
                case 3: {
                    string = "+" + aV2.de + " xp";
                    i i5 = i2;
                    i5.h(i5.O + aV2.de);
                    n2 += 20;
                    break;
                }
                case 4: {
                    string = "+" + aV2.df + et.aE;
                    int n3 = 2;
                    i2.var_int_arr_b[n3] = i2.var_int_arr_b[n3] + aV2.df;
                    n2 += 20;
                }
            }
            if (string.equals("")) continue;
            fd.a(string, i2.H, ((dE)i2).I - 50, -1, 1, n2);
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.M = true;
                return;
            }
            case 1: {
                return;
            }
            case 2: {
                this.var_dF_a.S();
                au au2 = this;
                this.L = false;
                this.b = this.n;
                for (n3 = 0; n3 < 3; ++n3) {
                    au2.c[n3] = false;
                }
                au2.var_java_util_Vector_p.removeAllElements();
                au.a(au2.y, GameMidlet.l, 0);
            }
        }
    }

    @Override
    public final void p() {
        if (!this.L) {
            if (fd.var_dq_a.i() == 1) {
                if (fd.bI) {
                    fd.i[5] = true;
                }
                if (fd.bJ) {
                    fd.var_boolean_arr_h[5] = true;
                }
            }
            if (fd.i[5] && !this.K && this.M) {
                if (this.bZ < 270) {
                    this.bZ += 3;
                }
            } else if (this.bZ > 90) {
                this.bZ -= 3;
            }
            if (fd.var_boolean_arr_h[5]) {
                if (this.bZ > 90 && !this.K && this.M) {
                    this.cb = this.bZ;
                    aY.a().a(this.P, this.cb - 90);
                    fd.ev();
                }
                fd.var_boolean_arr_h[5] = false;
            }
        }
        super.p();
    }
}

