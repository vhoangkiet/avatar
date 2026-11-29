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

public final class dT
extends b {
    private int fW;
    private int fg;
    public i f_j;
    private int fX;
    private int fV;
    public static Image[] h;
    private int fY;
    private boolean ba;
    private Vector au = new Vector();
    private static final byte[][] f;

    public dT(i i2) {
        this.bi = (byte)4;
        this.f_j = i2;
        this.var_h_a = new h();
        this.var_h_a.H = this.f_j.H - 40 + v.g(80);
        this.var_h_a.I = ((dE)this.f_j).I - 20 + v.g(40);
        dT dT2 = this;
        dT2.ai = dT2.H = this.var_h_a.H;
        dT dT3 = this;
        dT3.aj = ((dE)dT3).I = this.var_h_a.I;
        a a2 = (a)j.dQ_a(this.f_j.var_short_n);
        this.fX = a2.var_byte_a;
    }

    static {
        h = new Image[2];
        byte[][] byArrayArray = new byte[3][];
        byte[] byArray = new byte[12];
        byArray[0] = 3;
        byArray[1] = 3;
        byArray[2] = 3;
        byArray[3] = 3;
        byArray[4] = 3;
        byArray[5] = 3;
        byArray[6] = 3;
        byArray[7] = 3;
        byArray[8] = 3;
        byArray[9] = 3;
        byArray[10] = 3;
        byArray[11] = 3;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[12];
        byArray2[0] = 0;
        byArray2[1] = 0;
        byArray2[2] = 0;
        byArray2[3] = 1;
        byArray2[4] = 1;
        byArray2[5] = 1;
        byArray2[6] = 0;
        byArray2[7] = 0;
        byArray2[8] = 0;
        byArray2[9] = 1;
        byArray2[10] = 1;
        byArray2[11] = 1;
        byArrayArray[1] = byArray2;
        byte[] byArray3 = new byte[12];
        byArray3[0] = 2;
        byArray3[1] = 2;
        byArray3[2] = 2;
        byArray3[3] = 3;
        byArray3[4] = 3;
        byArray3[5] = 3;
        byArray3[6] = 2;
        byArray3[7] = 2;
        byArray3[8] = 2;
        byArray3[9] = 3;
        byArray3[10] = 3;
        byArray3[11] = 3;
        byArrayArray[2] = byArray3;
        f = byArrayArray;
    }

    @Override
    public final void e() {
        int n2 = this.am * this.f_j.var_short_o / 100;
        if (this.f_j.var_short_o >= 70) {
            n2 = this.am;
        }
        if (n2 <= 0) {
            n2 = 1;
        }
        int n3 = n2 * (this.var_int_a * v.d(v.e(this.var_int_b)) >> 10);
        n2 = -n2 * this.var_int_a * v.c(v.e(this.var_int_b)) >> 10;
        this.H = this.ai + n3;
        ((dE)this).I = this.aj + n2;
        n2 = v.a(this.ai, this.aj, this.H, ((dE)this).I);
        this.var_int_a += 1;
        if (n2 > this.var_int_c) {
            this.h();
        }
    }

    public final void d(Graphics graphics, int n2, int n3, int n4) {
        a a2 = (a)j.dQ_a(this.f_j.var_short_n);
        if (a2.aH != -1) {
            int n5 = n3 + a2.var_byte_arr_b[f[this.L][this.ah]];
            dM.c(n2 - 10, n5 - 10, 20, 3, 11381824, graphics);
            graphics.setColor(11072024);
            graphics.drawRect(n2 - 10, n5 - 10, 20, 3);
            dM.c(n2 - 9, n5 - 9, n4 * 20 / 100, 2, 16644608, graphics);
            if (a2.aH >= 2000) {
                cZ cZ2 = j.cZ_a(a2.var_short_arr_a[f[this.L][this.ah]]);
                if (cZ2.aD != -1) {
                    graphics.drawImage(h[this.ba ? 0 : 1], n2, n3 - 1, 3);
                    graphics.drawRegion(cZ2.b, 0, 0, (int)cZ2.au, (int)cZ2.av, (int)this.N, n2 + a2.var_byte_arr_a[f[this.L][this.ah]] * dE.D - (this.N == n.M ? (a2.var_byte_arr_a[f[this.L][this.ah]] * app.g.D << 1) + cZ2.au * app.g.D : 0), n5 + this.fY, 0);
                    return;
                }
                return;
            }
            da da2 = j.var_da_arr_a[a2.var_short_arr_a[f[this.L][this.ah]]];
            graphics.drawImage(h[this.ba ? 0 : 1], n2, n3 - 1, 3);
            int n6 = da2.ax * dE.D;
            int n7 = da2.ay * dE.D;
            int n8 = da2.au * dE.D;
            int n9 = da2.av * dE.D;
            int n10 = n2 + a2.var_byte_arr_a[f[this.L][this.ah]] * dE.D;
            byte by2 = this.N;
            graphics.drawRegion(j.b((int)da2.aw).b, n6, n7, n8, n9, (int)by2, n10 - (by2 == n.M ? (a2.var_byte_arr_a[f[this.L][this.ah]] * app.g.D << 1) + da2.au * app.g.D : 0), n5 + this.fY, 0);
        }
    }

    @Override
    public final void g() {
        if (this.au.size() > 0) {
            h h2 = (h)this.au.elementAt(0);
            this.var_h_a.H = h2.H;
            this.var_h_a.I = h2.I;
            this.au.removeElementAt(0);
        } else {
            int n2 = v.g(20) - 10;
            if (v.h(this.var_h_a.H + n2 - GameMidlet.l.H) >= 35) {
                n2 = 0;
            }
            this.var_h_a.H += n2;
            this.var_h_a.I = ((dE)this).I;
        }
        if (this.var_h_a.H < 0) {
            this.var_h_a.H = 5;
            return;
        }
        if (this.var_h_a.H > dk.aB * 24) {
            this.var_h_a.H = dk.aB * 24 - 5;
            return;
        }
        if (this.var_h_a.I < 0) {
            this.var_h_a.I = 5;
            return;
        }
        if (this.var_h_a.I > dk.aC * 24 - 24) {
            this.var_h_a.I = dk.aC * 24 - 30;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void void_b() {
        if (fd.ia % (3 - this.fX) == 0) {
            this.ah += 1;
        }
        if (this.L == 1 && ((dE)this).I == this.aj && this.ba) {
            if (this.fg == 1) {
                this.fY += 1;
                if (this.fY > 3) {
                    this.fg = -1;
                }
            } else {
                this.fY -= 1;
                if (this.fY < -3) {
                    this.fg = 1;
                }
            }
        }
        if (this.ah >= 12) {
            this.ah = 0;
        }
        if ((this.fV != this.f_j.H || this.fW != ((dE)this.f_j).I) && v.a(this.fV, this.fW, this.f_j.H, ((dE)this.f_j).I) > 40) {
            int n2 = 10 + v.g(20);
            if (((n)this.f_j).N == 0) {
                n2 = -(10 + v.g(20));
            }
            if (dk.d(this.f_j.H + n2, ((dE)this.f_j).I) != 80) {
                n2 = 0;
            }
            this.au.addElement(new h(this.f_j.H + n2, ((dE)this.f_j).I));
            this.fV = this.f_j.H + n2;
            this.fW = ((dE)this.f_j).I;
        }
        if (this.L != 1) {
            if (this.var_int_e > 0) {
                if (this.ah == 0) {
                    this.L = (byte)v.g(3 + (this.fX << 1));
                    if (this.L != 2) {
                        this.L = (byte)0;
                    } else {
                        this.N = (byte)v.b(0, n.M);
                    }
                    if (this.ba) {
                        this.L = (byte)2;
                    }
                }
                this.var_int_e -= 1;
                if (v.a(this.H, ((dE)this).I, this.f_j.H, ((dE)this.f_j).I) <= 35) return;
                super.h();
                this.var_int_e = 0;
                this.am = 4;
                return;
            }
            this.g();
            this.N = this.var_h_a.H > this.H ? (byte)0 : n.M;
            this.f();
            this.L = (byte)1;
            return;
        }
        this.e();
    }

    @Override
    public final void c() {
        this.g();
    }

    @Override
    public final void paint(Graphics graphics) {
        if (!((this.H + 15) * dE.D < app.f.a().r || (this.H - 15) * dE.D > app.f.a().r + fd.var_int_C || this.f_j.var_boolean_q || fd.ii > 0 && fd.var_dF_e == dm.a())) {
            a a2 = (a)j.dQ_a(this.f_j.var_short_n);
            if (a2.aH != -1) {
                if (a2.aH >= 2000) {
                    cZ cZ2 = j.cZ_a(a2.var_short_arr_a[f[this.L][this.ah]]);
                    if (cZ2.aD != -1) {
                        if (!this.ba && a2.var_byte_arr_b[0] + cZ2.av < -10 && cZ2.av > 0) {
                            this.ba = true;
                            this.fg = 1;
                        }
                        graphics.drawImage(h[this.ba ? 0 : 1], this.H * dE.D, (((dE)this).I - 1) * dE.D, 3);
                        graphics.drawRegion(cZ2.b, 0, 0, (int)cZ2.au, (int)cZ2.av, (int)this.N, this.H * dE.D + a2.var_byte_arr_a[f[this.L][this.ah]] * dE.D - (this.N == n.M ? (a2.var_byte_arr_a[f[this.L][this.ah]] * app.g.D << 1) + cZ2.au * app.g.D : 0), (((dE)this).I + this.fY) * dE.D + a2.var_byte_arr_b[f[this.L][this.ah]] * dE.D, 0);
                        return;
                    }
                    return;
                }
                da da2 = j.var_da_arr_a[a2.var_short_arr_a[f[this.L][this.ah]]];
                if (!this.ba && a2.var_byte_arr_b[0] + da2.av < -10 && da2.av > 0) {
                    this.ba = true;
                    this.fg = 1;
                }
                graphics.drawImage(h[this.ba ? 0 : 1], this.H * dE.D, (((dE)this).I - 1) * dE.D, 3);
                int n2 = da2.ax * dE.D;
                int n3 = da2.ay * dE.D;
                int n4 = da2.au * dE.D;
                int n5 = da2.av * dE.D;
                int n6 = this.H * dE.D + a2.var_byte_arr_a[f[this.L][this.ah]] * dE.D - (this.N == n.M ? (a2.var_byte_arr_a[f[this.L][this.ah]] * app.g.D << 1) + da2.au * app.g.D : 0);
                int n7 = (((dE)this).I + this.fY) * dE.D + a2.var_byte_arr_b[f[this.L][this.ah]] * dE.D;
                graphics.drawRegion(j.b((int)da2.aw).b, n2, n3, n4, n5, (int)this.N, n6, n7, 0);
            }
        }
    }

    @Override
    public final void h() {
        super.h();
        this.var_int_e = 50 + v.g(100);
        if (this.au.size() > 0) {
            this.g();
            this.N = this.var_h_a.H > this.H ? (byte)0 : n.M;
            this.f();
            this.L = (byte)1;
            this.var_int_e = 0;
            this.var_int_a = 1;
            this.am = 2 + this.fX;
            return;
        }
        this.am = 1 + v.g(this.fX);
    }
}

