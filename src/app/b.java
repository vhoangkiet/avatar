package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public class b
extends n {
    public int h;
    public int var_int_d = 0;
    public int var_int_c;
    public boolean var_boolean_a = false;
    public byte var_byte_e;
    public h var_h_a;
    public int i;
    public boolean[] var_boolean_arr_a = new boolean[2];
    public boolean var_boolean_c;
    public byte var_byte_c;
    public int var_int_a;
    public int var_int_e;
    public int var_int_b;
    public int g;
    public int f;
    public byte var_byte_d;
    public boolean var_boolean_b;
    public b() {
        this.h = 0;
        this.var_boolean_c = false;
        this.i = 0;
        this.bi = (byte)2;
    }

    public b(int n2, int n3, int n4, byte by2) {
        this.h = 0;
        this.var_boolean_c = false;
        this.i = 0;
        d d2 = app.aG.d_a((int)by2);
        this.var_java_lang_String_a = d2.var_java_lang_String_a;
        this.bi = (byte)2;
        this.i(n2, n3);
        this.N = (byte)0;
        this.L = (byte)0;
        this.ag = n4;
        this.var_int_d = 0;
        this.I = (byte)4;
        this.al = this.I;
        this.am = 1;
        this.var_byte_c = by2;
        this.ah = v.g(12);
    }

    static {
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, boolean bl2) {
        d d2 = app.aG.d_a((int)this.var_byte_c);
        cZ cZ2 = j.b(d2.var_short_arr_b[this.var_int_d]);
        if (cZ2.aD != -1) {
            if (this.aG == 0) {
                this.aG = (short)(cZ2.av / d2.g);
            }
            if (this.bi != 7) {
                this.var_byte_e = d2.var_byte_arr_arr_a[this.L][this.ah];
            }
            graphics.drawRegion(cZ2.b, 0, this.var_byte_e * this.aG, (int)cZ2.au, (int)this.aG, (int)this.N, n2, n3 + this.var_byte_d, d2.h != 4 ? 33 : 17);
            this.a(graphics, this.aG + 2, n2, n3, this);
        }
    }

    public void void_d() {
    }

    @Override
    public void paint(Graphics graphics) {
        if (this.H * dE.D + 30 >= app.f.a().r && this.H * dE.D - 30 <= app.f.a().r + fd.var_int_C && fd.var_dF_e != dm.a()) {
            d d2 = app.aG.d_a((int)this.var_byte_c);
            cZ cZ2 = j.b(d2.var_short_arr_b[this.var_int_d]);
            if (cZ2.aD != -1) {
                if (this.aG == 0) {
                    this.aG = (short)(cZ2.av / d2.g);
                }
                if (this.bi != 7) {
                    this.var_byte_e = d2.var_byte_arr_arr_a[this.L][this.ah];
                }
                graphics.drawRegion(cZ2.b, 0, this.var_byte_e * this.aG, (int)cZ2.au, (int)this.aG, (int)this.N, this.H * dE.D, ((dE)this).I * dE.D + this.var_byte_d - (d2.h == 4 ? this.aG / 3 << 1 : 0), d2.h != 4 ? 33 : 17);
                super.paint(graphics);
                this.a(graphics, this.aG + 2, this.H * dE.D, ((dE)this).I * dE.D, this);
            }
        }
    }

    public void c() {
    }

    public void h() {
        this.L = (byte)0;
        this.ai = this.H;
        this.aj = ((dE)this).I;
        this.ak = 0;
        this.al = 0;
        this.var_int_a = 0;
    }

    public void f() {
        this.var_int_c = v.a(this.H, ((dE)this).I, this.var_h_a.H, this.var_h_a.I);
        this.var_int_b = v.a(this.var_h_a.H - this.H, -(this.var_h_a.I - ((dE)this).I));
    }

    private void a(Graphics graphics, int n2, int n3, int n4, dE dE2) {
        if (dE2 == this) {
            int n5 = app.aG.d_a((int)this.var_byte_c).k * 60 - this.f;
            int n6 = this.var_int_d * 5;
            if (this.f > app.aG.d_a((int)this.var_byte_c).k * 60) {
                dM.c(n3 - (n6 + 22) * dE.D / 2, n4 - (18 + this.var_byte_d) * dE.D - n2, (n6 + 22) * dE.D, 4 * dE.D, 1, graphics);
                dM.c(n3 - (n6 + 20) * dE.D / 2, n4 - (17 + this.var_byte_d) * dE.D - n2, this.g * (n6 + 20) / 100 * dE.D, 2 * dE.D, 65280, graphics);
                String string = gx.b(this.var_byte_c, this.f);
                if (string != null) {
                    fd.var_fc_g.a(graphics, string, n3, n4 - (13 + this.var_byte_d) * dE.D - n2, 2);
                }
            } else {
                dM.c(n3 - (n6 + 22) * dE.D / 2, n4 - (18 + this.var_byte_d) * dE.D - n2, (n6 + 22) * dE.D, 4 * dE.D, 1, graphics);
                dM.c(n3 - (n6 + 20) * dE.D / 2, n4 - (17 + this.var_byte_d) * dE.D - n2, this.g * (n6 + 20) / 100 * dE.D, 2 * dE.D, 65280, graphics);
                int n7 = n5;
                fd.var_fc_g.a(graphics, n5 / 60 + ":" + (n7 - n7 / 60 * 60), n3, n4 - (13 + this.var_byte_d) * dE.D - n2, 2);
            }
            if (this.bi == 7) {
                n2 = 10;
            }
            if (this.var_boolean_arr_a[0]) {
                aJ.var_aT_m.a(0, n3 - 10 * dE.D, n4 - (22 + this.var_byte_d) * dE.D - n2, 0, 3, graphics);
            }
            if (this.var_boolean_arr_a[1]) {
                aJ.var_aT_m.a(1, n3 + 10 * dE.D, n4 - (22 + this.var_byte_d) * dE.D - n2, 0, 3, graphics);
            }
        }
    }

    public void void_a() {
    }

    @Override
    public void void_b() {
        if (this.var_boolean_c) {
            if (fd.p() - this.i > 10) {
                this.var_boolean_c = false;
                return;
            }
        } else {
            this.ah += 1;
            if (this.ah >= 12) {
                this.ah = 0;
            }
            this.void_d();
            if (this.L != 1) {
                if (this.ah == 0) {
                    this.L = (byte)v.g(5 + (this.var_byte_c - 50) * 5);
                    if (this.L != 2) {
                        this.L = (byte)0;
                    } else {
                        this.N = (byte)v.b(0, n.M);
                    }
                }
                if (this.var_int_e > 0) {
                    this.var_int_e -= 1;
                    return;
                }
                this.c();
                this.N = this.var_h_a.H > this.H ? (byte)0 : n.M;
                this.f();
                this.L = (byte)1;
            } else {
                this.e();
            }
            super.void_b();
        }
    }

    public void e() {
        int n2;
        int n3;
        if (this.d(n3 = this.am * (this.var_int_a * v.d(v.e(this.var_int_b)) >> 10), n2 = -this.am * this.var_int_a * v.c(v.e(this.var_int_b)) >> 10)) {
            if (this.boolean_e(n3, n2)) {
                this.H += this.ak;
                ((dE)this).I += this.al;
            }
            this.h();
            return;
        }
        this.H = this.ai + n3;
        ((dE)this).I = this.aj + n2;
        n3 = v.a(this.ai, this.aj, this.H, ((dE)this).I);
        this.var_int_a += 1;
        if (n3 > this.var_int_c) {
            this.h();
        }
    }

    public void g() {
        h h2;
        this.var_h_a = h2 = new h(v.g(dk.aB * 6) << 2, v.g(dk.aC * 6) << 2);
    }
}

