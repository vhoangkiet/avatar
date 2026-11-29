package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class ax
extends s {
    private int[][] var_int_arr_arr_a;
    private boolean O;
    private Vector z;
    private Vector p;
    private int cc;
    private boolean S;
    private aT f_g;
    private int[][] d;
    private G f;
    private boolean U;
    private int ce;
    private boolean R;
    private dZ[][] var_dZ_arr_arr_a = new dZ[8][8];
    private int ch;
    private boolean P;
    private int I;
    private boolean N;
    private byte am;
    public int ci;
    private int H;
    private byte an;
    public boolean Q;
    public static ax var_ax_a;
    private int cg;
    private int[][] c;
    private boolean T;
    private int cd;
    private int[][] b;
    private int cj;
    private int cf;
    private G q;

    public ax() {
        this.ce = -1;
        this.am = (byte)-1;
        this.p = new Vector();
        this.N = false;
        this.O = false;
        this.ch = 0;
        this.ci = -1;
        this.P = false;
        this.Q = false;
        this.R = false;
        int[][] nArrayArray = new int[16][];
        int[] nArray = new int[2];
        nArray[0] = 1;
        nArray[1] = -2;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[2];
        nArray2[0] = 1;
        nArray2[1] = -1;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[2];
        nArray3[0] = 1;
        nArray3[1] = -1;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[2];
        nArray4[0] = 1;
        nArray4[1] = 3;
        nArrayArray[3] = nArray4;
        int[] nArray5 = new int[2];
        nArray5[0] = 1;
        nArray5[1] = 2;
        nArrayArray[4] = nArray5;
        int[] nArray6 = new int[2];
        nArray6[0] = 1;
        nArray6[1] = 2;
        nArrayArray[5] = nArray6;
        nArrayArray[6] = new int[2];
        int[] nArray7 = new int[2];
        nArray7[0] = 0;
        nArray7[1] = -1;
        nArrayArray[7] = nArray7;
        int[] nArray8 = new int[2];
        nArray8[0] = 0;
        nArray8[1] = 1;
        nArrayArray[8] = nArray8;
        nArrayArray[9] = new int[2];
        int[] nArray9 = new int[2];
        nArray9[0] = 0;
        nArray9[1] = -1;
        nArrayArray[10] = nArray9;
        int[] nArray10 = new int[2];
        nArray10[0] = 0;
        nArray10[1] = 1;
        nArrayArray[11] = nArray10;
        int[] nArray11 = new int[2];
        nArray11[0] = -1;
        nArray11[1] = 1;
        nArrayArray[12] = nArray11;
        int[] nArray12 = new int[2];
        nArray12[0] = -1;
        nArray12[1] = 1;
        nArrayArray[13] = nArray12;
        int[] nArray13 = new int[2];
        nArray13[0] = -1;
        nArray13[1] = -1;
        nArrayArray[14] = nArray13;
        int[] nArray14 = new int[2];
        nArray14[0] = 1;
        nArray14[1] = 1;
        nArrayArray[15] = nArray14;
        this.var_int_arr_arr_a = nArrayArray;
        int[][] nArrayArray2 = new int[16][];
        nArrayArray2[0] = new int[2];
        int[] nArray15 = new int[2];
        nArray15[0] = 0;
        nArray15[1] = -1;
        nArrayArray2[1] = nArray15;
        int[] nArray16 = new int[2];
        nArray16[0] = 0;
        nArray16[1] = 1;
        nArrayArray2[2] = nArray16;
        nArrayArray2[3] = new int[2];
        int[] nArray17 = new int[2];
        nArray17[0] = 0;
        nArray17[1] = -1;
        nArrayArray2[4] = nArray17;
        int[] nArray18 = new int[2];
        nArray18[0] = 0;
        nArray18[1] = 1;
        nArrayArray2[5] = nArray18;
        int[] nArray19 = new int[2];
        nArray19[0] = 1;
        nArray19[1] = 3;
        nArrayArray2[6] = nArray19;
        int[] nArray20 = new int[2];
        nArray20[0] = 1;
        nArray20[1] = 2;
        nArrayArray2[7] = nArray20;
        int[] nArray21 = new int[2];
        nArray21[0] = 1;
        nArray21[1] = 2;
        nArrayArray2[8] = nArray21;
        int[] nArray22 = new int[2];
        nArray22[0] = 1;
        nArray22[1] = -2;
        nArrayArray2[9] = nArray22;
        int[] nArray23 = new int[2];
        nArray23[0] = 1;
        nArray23[1] = -1;
        nArrayArray2[10] = nArray23;
        int[] nArray24 = new int[2];
        nArray24[0] = 1;
        nArray24[1] = -1;
        nArrayArray2[11] = nArray24;
        int[] nArray25 = new int[2];
        nArray25[0] = -1;
        nArray25[1] = -1;
        nArrayArray2[12] = nArray25;
        int[] nArray26 = new int[2];
        nArray26[0] = 1;
        nArray26[1] = 1;
        nArrayArray2[13] = nArray26;
        int[] nArray27 = new int[2];
        nArray27[0] = -1;
        nArray27[1] = 1;
        nArrayArray2[14] = nArray27;
        int[] nArray28 = new int[2];
        nArray28[0] = -1;
        nArray28[1] = 1;
        nArrayArray2[15] = nArray28;
        this.b = nArrayArray2;
        int[][] nArrayArray3 = new int[6][];
        int[] nArray29 = new int[2];
        nArray29[0] = -1;
        nArray29[1] = -2;
        nArrayArray3[0] = nArray29;
        nArrayArray3[1] = new int[2];
        int[] nArray30 = new int[2];
        nArray30[0] = 1;
        nArray30[1] = 2;
        nArrayArray3[2] = nArray30;
        nArrayArray3[3] = new int[2];
        int[] nArray31 = new int[2];
        nArray31[0] = -1;
        nArray31[1] = 1;
        nArrayArray3[4] = nArray31;
        nArrayArray3[5] = new int[2];
        this.c = nArrayArray3;
        int[][] nArrayArray4 = new int[6][];
        nArrayArray4[0] = new int[2];
        int[] nArray32 = new int[2];
        nArray32[0] = -1;
        nArray32[1] = -2;
        nArrayArray4[1] = nArray32;
        nArrayArray4[2] = new int[2];
        int[] nArray33 = new int[2];
        nArray33[0] = 1;
        nArray33[1] = 2;
        nArrayArray4[3] = nArray33;
        nArrayArray4[4] = new int[2];
        int[] nArray34 = new int[2];
        nArray34[0] = -1;
        nArray34[1] = 1;
        nArrayArray4[5] = nArray34;
        this.d = nArrayArray4;
        this.S = false;
        this.z = new Vector();
        this.T = false;
        this.U = false;
        this.q = new G(et.aP, 20);
        this.f = new G(et.aC, 21);
        aL.i(et.by);
        this.f_g = aT.a("st", 11 * g.D, 11 * g.D);
        aL.h();
    }

    static {
    }

    @Override
    public final void p() {
        int n2;
        int n3;
        super.p();
        if (fd.aj && fd.a(this.H, this.I, this.cc << 3, this.cc << 3) && this.cd == -1) {
            fd.aj = false;
            this.S = true;
            n3 = (fd.hX - this.H) / this.cc;
            n2 = (fd.hY - this.I) / this.cc;
            this.ch = (n2 << 3) + n3;
        }
        if (!this.N && !this.O && ((g)this).b == this.q && ((g)this).b != s.m && this.S) {
            if (fd.bI) {
                n3 = fd.int_q();
                n2 = fd.int_r();
                if (n3 < -this.cc / 2) {
                    if (this.ch % 8 < 7) {
                        int n4 = this.ch;
                        this.ch = n4 + 1;
                        this.cd = n4;
                        this.S = false;
                        this.aX();
                    }
                } else if (n3 > this.cc / 2) {
                    if (this.ch % 8 > 0) {
                        int n5 = this.ch;
                        this.ch = n5 - 1;
                        this.cd = n5;
                        this.S = false;
                        this.aX();
                    }
                } else if (n2 < -this.cc / 2) {
                    if (this.ch / 8 < 7) {
                        this.cd = this.ch;
                        this.ch += 8;
                        this.S = false;
                        this.aX();
                    }
                } else if (n2 > this.cc / 2 && this.ch >= 8) {
                    this.cd = this.ch;
                    this.ch -= 8;
                    this.S = false;
                    this.aX();
                }
            }
            if (fd.bJ) {
                fd.bJ = false;
                this.S = false;
            }
        }
        if (s.var_boolean_u && ((g)this).b != s.m) {
            if (fd.k(2)) {
                if (!this.N && !this.O) {
                    if (this.ch >= 8) {
                        this.ch -= 8;
                    }
                    this.aX();
                    return;
                }
            } else if (fd.k(4)) {
                if (!this.N && !this.O) {
                    if (this.ch % 8 > 0) {
                        this.ch -= 1;
                    }
                    this.aX();
                    return;
                }
            } else if (fd.k(6)) {
                if (!this.N && !this.O) {
                    if (this.ch % 8 < 7) {
                        this.ch += 1;
                    }
                    this.aX();
                    return;
                }
            } else if (fd.k(8) && !this.N && !this.O) {
                if (this.ch / 8 < 7) {
                    this.ch += 8;
                }
                this.aX();
            }
        }
    }

    private boolean boolean_b(int n2) {
        if (this.cd != -1 && !this.O) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                if (n2 / 8 + this.d[i2][0] < 0 || n2 / 8 + this.d[i2][0] >= 8 || n2 / 8 + this.d[i2][1] < 0 || n2 / 8 + this.d[i2][1] >= 8 || n2 % 8 + this.c[i2][0] < 0 || n2 % 8 + this.c[i2][0] >= 8 || n2 % 8 + this.c[i2][1] < 0 || n2 % 8 + this.c[i2][1] >= 8 || this.var_dZ_arr_arr_a[n2 / 8][n2 % 8].J != this.var_dZ_arr_arr_a[n2 / 8 + this.d[i2][0]][n2 % 8 + this.c[i2][0]].J || this.var_dZ_arr_arr_a[n2 / 8][n2 % 8].J != this.var_dZ_arr_arr_a[n2 / 8 + this.d[i2][1]][n2 % 8 + this.c[i2][1]].J) continue;
                return true;
            }
            return false;
        }
        return false;
    }

    private void o(Graphics graphics) {
        for (int i2 = 0; i2 < this.p.size(); ++i2) {
            dZ dZ2 = (dZ)this.p.elementAt(i2);
            if (dZ2.gc > 0) {
                app.j.b(graphics, 877, dZ2.H, dZ2.I, 3);
                continue;
            }
            if (dZ2.bb) {
                this.f_g.a(dZ2.gb / 5, dZ2.H, dZ2.I, 0, 3, graphics);
                continue;
            }
            if (dZ2.bs < 0) continue;
            this.f_g.a(dZ2.gb / 2 + 1, dZ2.H, dZ2.I, 0, 3, graphics);
        }
    }

    private boolean d() {
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 8; ++i3) {
                for (int i4 = 0; i4 < this.var_int_arr_arr_a.length; ++i4) {
                    if (i2 + this.b[i4][0] < 0 || i2 + this.b[i4][0] >= 8 || i2 + this.b[i4][1] < 0 || i2 + this.b[i4][1] >= 8 || i3 + this.var_int_arr_arr_a[i4][0] < 0 || i3 + this.var_int_arr_arr_a[i4][0] >= 8 || i3 + this.var_int_arr_arr_a[i4][1] < 0 || i3 + this.var_int_arr_arr_a[i4][1] >= 8 || this.var_dZ_arr_arr_a[i2][i3].J != this.var_dZ_arr_arr_a[i2 + this.b[i4][0]][i3 + this.var_int_arr_arr_a[i4][0]].J || this.var_dZ_arr_arr_a[i2][i3].J != this.var_dZ_arr_arr_a[i2 + this.b[i4][1]][i3 + this.var_int_arr_arr_a[i4][1]].J) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static ax a() {
        if (var_ax_a == null) {
            var_ax_a = new ax();
            return var_ax_a;
        }
        return var_ax_a;
    }

    public final void a(int n2, byte[][] byArray) {
        this.aA = n2;
        if (n2 == GameMidlet.l.ag) {
            this.R = true;
        }
        this.a(byArray);
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 20: {
                if (this.N) break;
                if (this.cd == -1 && ((g)this).b == this.q && this.aA == GameMidlet.l.ag && !this.O) {
                    this.cd = this.ch;
                    break;
                }
                this.cd = -1;
                break;
            }
            case 21: {
                this.aW();
            }
        }
        super.d(n2, n3);
    }

    @Override
    public final void aj() {
        app.f.a().b(0, 0);
        int n2 = this.H;
        int n3 = this.cc << 3;
        if (fd.id < 250) {
            n3 = fd.var_int_C - 50;
            n2 = 25;
        }
        for (int i2 = 0; i2 < s.aB; ++i2) {
            i i3 = (i)s.vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            if (i3.ag != GameMidlet.l.ag) {
                dk.c(i3);
            }
            i i4 = i3;
            i4.aj = ((dE)i4).I = fd.id - fd.fp - g.m / 2;
            if (((dE)i3).I < this.cc << 3 && (n2 = this.H - this.cj - 15 * g.D) < 0) {
                n2 = 0;
            }
            if (fd.var_int_C < 160) {
                i i5 = i3;
                i5.aj = ((dE)i5).I = fd.id - 10;
            }
            if (fd.ii == 0 && fd.var_int_C > 200) {
                i3.aj = ((dE)i3).I -= 10;
            }
            if (i3.ag == GameMidlet.l.ag) {
                this.cf = n2 + 15 * g.D + this.cj;
                i i6 = i3;
                i6.ai = i6.H = this.cf;
                i i7 = i3;
                int n4 = 0;
                i7.var_byte_t = (byte)n4;
                ((n)i7).N = (byte)n4;
            } else {
                this.cg = n2 + n3 - 15 * g.D - this.cj;
                i i8 = i3;
                i8.ai = i8.H = this.cg;
                i i9 = i3;
                ((n)i9).N = i9.var_byte_t = n.M;
            }
            i3.var_byte_o = (byte)0;
            i3.b((byte)0);
            i i10 = i3;
            i10.j(((n)i10).L);
        }
    }

    private void aZ() {
        int n2 = 0;
        for (int i2 = 0; i2 < 64; ++i2) {
            int n3;
            if (this.var_dZ_arr_arr_a[i2 / 8][i2 % 8].J == -2) continue;
            int n4 = 0;
            for (n3 = i2 + 1; n3 % 8 < 8 && n3 < 64 && n3 / 8 == i2 / 8 && this.var_dZ_arr_arr_a[i2 / 8][i2 % 8].J == this.var_dZ_arr_arr_a[n3 / 8][n3 % 8].J; ++n3) {
                ++n4;
            }
            if (n4 > 1) {
                for (n3 = i2; n3 < i2 + n4 + 1; ++n3) {
                    this.var_dZ_arr_arr_a[n3 / 8][n3 % 8].bc = true;
                    n2 = 1;
                }
            }
            n4 = 0;
            for (n3 = i2 + 8; n3 < 64 && n3 % 8 == i2 % 8 && this.var_dZ_arr_arr_a[i2 / 8][i2 % 8].J == this.var_dZ_arr_arr_a[n3 / 8][n3 % 8].J; n3 += 8) {
                ++n4;
            }
            if (n4 <= 1) continue;
            for (n3 = i2; n3 < i2 + (n4 + 1 << 3); n3 += 8) {
                this.var_dZ_arr_arr_a[n3 / 8][n3 % 8].bc = true;
                n2 = 1;
            }
        }
        if (n2 != 0) {
            A.a().a(this.var_dZ_arr_arr_a);
            return;
        }
        if (this.T) {
            this.T = false;
            this.aW();
        }
    }

    private void n(Graphics graphics) {
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < 2; ++i2) {
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            int n10;
            i i3 = (i)s.vec_s.elementAt(i2);
            if (this.am != -1 && i3.P == -1 && ((n)i3).L == 0) {
                cZ cZ2 = app.j.b((short)(this.Q ? 882 : 881));
                if (cZ2.aD != -1) {
                    graphics.drawRegion(cZ2.b, 0, 48 * g.D * (fd.ia % 6 < 3 ? 0 : 1), 48 * g.D, 48 * g.D, 0, i3.H, ((dE)i3).I - i3.aG / 2, 3);
                }
            }
            if (i3.ag == GameMidlet.l.ag) {
                n10 = this.cf - (10 + 10 * g.D + this.cj);
                n2 = 0;
                n9 = 0;
                n8 = 0;
                n3 = 0;
                n7 = -2;
                n6 = 1;
                n5 = this.cj - 7;
                n4 = this.cj - 16 * g.D;
                if (fd.var_int_C > 160) {
                    fd.var_fc_g.a(graphics, i3.int_b() + " " + et.java_lang_String_e(), n10 + this.cj, ((dE)i3).I, 1);
                }
            } else {
                n10 = this.cg + 10 + 10 * g.D;
                n2 += this.cj - i3.var_short_u * this.cj / i3.y;
                n3 += this.cj - i3.var_short_v * this.cj / i3.z;
                n8 = this.cj - (i3.var_short_u + i3.var_short_w) * this.cj / i3.y;
                n9 = this.cj - (i3.var_short_v + i3.var_short_x) * this.cj / i3.z;
                n7 = this.cj + 2;
                n5 = 8;
                n6 = 0;
                n4 = 16 * g.D;
                if (fd.var_int_C > 160) {
                    fd.var_fc_g.a(graphics, i3.int_b() + " " + et.java_lang_String_e(), n10, ((dE)i3).I, 0);
                }
            }
            fd.var_fc_g.a(graphics, String.valueOf(i3.var_short_u), n10 + n7, ((dE)i3).I - (g.m << 1) + 3 * g.D - g.m / 2, n6);
            fd.var_fc_g.a(graphics, String.valueOf(i3.var_short_v), n10 + n7, ((dE)i3).I - g.m + 3 * g.D - g.m / 2, n6);
            if (i3.A > 0 && i3.var_byte_w <= 0 || i3.var_byte_w > 0 && fd.ia % 6 < 3) {
                app.j.b(graphics, 880, n10 + n5, ((dE)i3).I - g.m * 3, 3);
                fd.var_fc_g.a(graphics, String.valueOf(i3.A), n10 + n4, ((dE)i3).I - g.m * 3 - g.m / 2, n6);
                if (i3.var_byte_w > 0) {
                    i3.var_byte_w = (byte)(i3.var_byte_w - 1);
                }
            }
            if (i3.var_short_w != 0 && fd.ia % 6 >= 3) {
                graphics.setColor(1908254);
            } else {
                graphics.setColor(0);
            }
            graphics.fillRect(n10, ((dE)i3).I - (g.m << 1), this.cj, 6 * g.D);
            graphics.fillRect(n10, ((dE)i3).I - g.m, this.cj, 6 * g.D);
            if (i3.var_short_w > 0) {
                graphics.setColor(16583178);
                graphics.fillRect(n10 + n8, ((dE)i3).I - 4 - 10 * g.D, (i3.var_short_u + i3.var_short_w) * this.cj / i3.y, 6 * g.D);
            }
            if (i3.var_short_w != 0 && fd.ia % 6 >= 3) {
                graphics.setColor(16734553);
            } else {
                graphics.setColor(16711680);
            }
            graphics.fillRect(n10 + n2, ((dE)i3).I - (g.m << 1), i3.var_short_u * this.cj / i3.y, 6 * g.D);
            graphics.setColor(14137273);
            graphics.drawRect(n10, ((dE)i3).I - (g.m << 1), this.cj, 6 * g.D);
            graphics.drawRect(n10, ((dE)i3).I - g.m, this.cj, 6 * g.D);
            if (i3.var_short_x > 0) {
                graphics.setColor(3771903);
                graphics.fillRect(n10 + n9, ((dE)i3).I - g.m + 1, (i3.var_short_v + i3.var_short_x) * this.cj / i3.z, 6 * g.D - 1);
            }
            if ((i3.var_short_x != 0 || i3.var_boolean_k) && fd.ia % 6 >= 3) {
                graphics.setColor(6799871);
            } else {
                graphics.setColor(299247);
            }
            graphics.fillRect(n10 + n3, ((dE)i3).I - g.m + 1, i3.var_short_v * this.cj / i3.z, 6 * g.D - 1);
        }
    }

    private void ba() {
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 7; i3 >= 0; --i3) {
                if (this.var_dZ_arr_arr_a[((i3 << 3) + i2) / 8][((i3 << 3) + i2) % 8].J != -1) continue;
                int n2 = (i3 << 3) + i2;
                int n3 = 4;
                ax ax2 = this;
                this.O = true;
                int n4 = n2;
                while (n4 / 8 > 0) {
                    ax2.var_dZ_arr_arr_a[n4 / 8][n4 % 8].J = ax2.var_dZ_arr_arr_a[(n4 - 8) / 8][(n4 - 8) % 8].J;
                    ax2.var_dZ_arr_arr_a[n4 / 8][n4 % 8].gb = n4 / 8 * ax2.cc;
                    if (!ax2.var_dZ_arr_arr_a[n4 / 8][n4 % 8].bb) {
                        ax2.var_dZ_arr_arr_a[n4 / 8][n4 % 8].aF = -n3;
                        ++n3;
                        ax2.var_dZ_arr_arr_a[n4 / 8][n4 % 8].bb = true;
                    }
                    ax2.var_dZ_arr_arr_a[n4 / 8][n4 % 8].I = ax2.var_dZ_arr_arr_a[(n4 - 8) / 8][(n4 - 8) % 8].I;
                    n4 -= 8;
                }
                ax2.var_dZ_arr_arr_a[0][n2 % 8].J = (short)-2;
                ax2.var_dZ_arr_arr_a[0][n2 % 8].gb = 0;
                if (!ax2.var_dZ_arr_arr_a[0][n2 % 8].bb) {
                    ax2.var_dZ_arr_arr_a[0][n2 % 8].aF = -n3;
                    ax2.var_dZ_arr_arr_a[0][n2 % 8].bb = true;
                    ax2.var_dZ_arr_arr_a[0][n2 % 8].I = 0;
                }
                ax2.var_dZ_arr_arr_a[0][n2 % 8].I -= 24;
                ++i3;
            }
        }
    }

    public final boolean f() {
        if (this.aA == GameMidlet.l.ag && ((g)this).b == this.q && !this.N && !this.O && this.cd == -1) {
            for (int i2 = 0; i2 < 64; ++i2) {
                dZ dZ2 = this.var_dZ_arr_arr_a[i2 / 8][i2 % 8];
                if (dZ2 != null && dZ2.J >= 0 && dZ2.bi == 0 && !dZ2.bc) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void aw() {
        super.aw();
        s.var_boolean_u = false;
        this.P = false;
        eg.a().dJ();
        this.ci = -1;
        for (int i2 = 0; i2 < s.vec_s.size(); ++i2) {
            i i3 = (i)s.vec_s.elementAt(i2);
            i3.y();
            i3.i(4);
        }
    }

    public final void z(int n2) {
        if (!this.P) {
            this.cd = -1;
            s.var_long_b = System.currentTimeMillis() + (long)(s.av * 1000);
            this.aA = n2;
            this.U = false;
            if (n2 == GameMidlet.l.ag) {
                if (this.d()) {
                    ((g)this).c = this.f;
                    ((g)this).b = this.q;
                    hk.b(this.var_dZ_arr_arr_a);
                    return;
                }
                A.a().aP();
                return;
            }
            this.T = false;
            ((g)this).b = null;
            ((g)this).c = null;
        }
    }

    public final void b(byte[][] byArray) {
        for (int i2 = 7; i2 >= 0; --i2) {
            for (int i3 = 7; i3 >= 0; --i3) {
                this.var_dZ_arr_arr_a[i2][i3].J = byArray[i2][i3];
            }
        }
    }

    public final int int_e() {
        return this.H + (this.cc << 3);
    }

    private void a(byte[][] byArray) {
        this.O = true;
        for (int i2 = 7; i2 >= 0; --i2) {
            int n2 = 20;
            for (int i3 = 7; i3 >= 0; --i3) {
                this.var_dZ_arr_arr_a[i2][i3] = new dZ(i3 * this.cc, i2 * this.cc, byArray[i2][i3]);
                this.var_dZ_arr_arr_a[i2][i3].gb = this.var_dZ_arr_arr_a[i2][i3].I;
                this.var_dZ_arr_arr_a[i2][i3].aF = -n2;
                --n2;
                this.var_dZ_arr_arr_a[i2][i3].bb = true;
                this.var_dZ_arr_arr_a[i2][i3].I = -(i3 * this.cc + 24);
            }
        }
    }

    private void aW() {
        A a2 = A.a();
        try {
            a2.h((byte)49);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        a2.cd();
        this.aA = -1;
        ((g)this).b = s.m;
        ((g)this).c = null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void void_b() {
        int var1_1 = 0;
        int var2_2 = 0;
        int var3_3;
        int var4_4;
        dZ var5_5;
        block68: {
            super.void_b();
            if (!s.var_boolean_u && !s.var_boolean_v) {
                this.ax();
                return;
            }
            if (s.var_long_b != 0L && (s.c = System.currentTimeMillis()) > s.var_long_b) {
                s.var_long_b = 0L;
                if (this.aA == GameMidlet.l.ag && ((g)this).b == this.q) {
                    fr.B("KC h\u1ebft gi\u1edd l\u01b0\u1ee3t: game t\u1ef1 b\u1ecf l\u01b0\u1ee3t (\u0111ang hi\u1ec7u \u1ee9ng=" + this.O + ", \u0111ang \u0111\u1ed5i \u00f4=" + this.N + ")");
                    this.aW();
                }
            }
            for (var3_3 = 63; var3_3 >= 0; --var3_3) {
                if (this.var_dZ_arr_arr_a[var3_3 / 8][var3_3 % 8] == null || this.var_dZ_arr_arr_a[var3_3 / 8][var3_3 % 8].bi != 1) continue;
                var5_5 = this.var_dZ_arr_arr_a[var3_3 / 8][var3_3 % 8];
                if (var5_5.H == var5_5.aK && var5_5.I == var5_5.aJ) {
                    var4_4 = -1;
                } else if (Math.abs((var5_5.aK - var5_5.H) / 2) <= 1 && Math.abs((var5_5.aJ - var5_5.I) / 2) <= 1) {
                    var5_5.H = var5_5.aK;
                    var5_5.I = var5_5.aJ;
                    var4_4 = 0;
                } else {
                    if (var5_5.H != var5_5.aK) {
                        var5_5.H += (var5_5.aK - var5_5.H) / 2;
                    }
                    if (var5_5.I != var5_5.aJ) {
                        var5_5.I += (var5_5.aJ - var5_5.I) / 2;
                    }
                    var4_4 = v.a(var5_5.H, var5_5.I, var5_5.aK, var5_5.aJ) <= var5_5.aL / 5 ? 2 : 1;
                }
                if (var4_4 == -1) {
                    this.var_dZ_arr_arr_a[var3_3 / 8][var3_3 % 8].bi = (byte)0;
                    var2_2 = 1;
                    continue;
                }
                var1_1 = 1;
            }
            if (var2_2 == 0 || !this.N) break block68;
            ax v1 = this;
            if (!v1.boolean_b(v1.ch) && !this.boolean_b(this.cd)) {
                var3_3 = this.ch;
                this.ch = this.cd;
                this.cd = var3_3;
                this.aX();
                ((g)this).b = this.q;
                ((g)this).c = this.f;
                hk.as(this.ch, this.cd);
            } else if (this.aA == GameMidlet.l.ag) {
                A.a().k(this.cd, this.ch);
            }
            this.N = false;
            this.cd = -1;
        }
        if (var1_1 == 0) {
            int var7_6 = 0;
            int var6_9 = 63;
            while (true) {
                if (var6_9 < 0) {
                    if (var7_6 != 0 || !this.O) break;
                    if (this.aA == GameMidlet.l.ag) {
                        if (!this.R) {
                            if (this.U) {
                                this.aZ();
                            }
                        } else if (this.d()) {
                            ((g)this).b = this.q;
                            ((g)this).c = this.f;
                            hk.iF();
                        } else {
                            A.a().aP();
                        }
                        this.R = false;
                    }
                    this.O = false;
                    break;
                }
                if (this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8] != null && this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].bb) {
                    this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].H += this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aC;
                    if (this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aC > 1 || this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aC < -1) {
                        this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aC -= this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aC / v.h(this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aC);
                    }
                    this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].I += this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aF;
                    this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].aF += 2;
                    if (this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].I >= this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].gb) {
                        this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].I = this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].gb;
                        this.var_dZ_arr_arr_a[var6_9 / 8][var6_9 % 8].bb = false;
                    } else {
                        var7_6 = 1;
                    }
                }
                --var6_9;
            }
        }
        if (this.ce != -1) {
            if (this.ce % 10 == 0) {
                ax var7_7 = this;
                for (int var6_9 = 4 - this.ce / 10; var6_9 < 4 + var7_7.ce / 10; ++var6_9) {
                    for (var4_4 = 4 - var7_7.ce / 10; var4_4 < 4 + var7_7.ce / 10; ++var4_4) {
                        ax v3 = var7_7;
                        v3.b(v3.var_dZ_arr_arr_a[var6_9][var4_4].H + 12, var7_7.var_dZ_arr_arr_a[var6_9][var4_4].I + 12, var7_7.var_dZ_arr_arr_a[var6_9][var4_4].J);
                        var7_7.var_dZ_arr_arr_a[var6_9][var4_4].J = (short)-1;
                    }
                }
            }
            this.ce += 2;
            if (this.ce >= 50) {
                this.ba();
                this.ce = -1;
            }
        }
        for (var3_3 = 0; var3_3 < this.p.size(); ++var3_3) {
            var5_5 = (dZ)this.p.elementAt(var3_3);
            if (var5_5.gc > 0) {
                var5_5.gc += 1;
                if (var5_5.gc == 3) {
                    this.p.removeElement(var5_5);
                    continue;
                }
            }
            if (!var5_5.bb) {
                var4_4 = v.a(var5_5.aK - var5_5.H, -(var5_5.aJ - var5_5.I));
                if (v.h(var4_4 - var5_5.aF) > 10) {
                    var5_5.aF -= var5_5.aG * var5_5.bi;
                    var5_5.aF = v.e(var5_5.aF);
                } else {
                    var5_5.aF = var4_4;
                    var5_5.bs = (byte)(var5_5.bs + 2);
                }
                if (var5_5.gb >= 4) {
                    var5_5.gb = 0;
                }
                var5_5.gb += 1;
                int var7_6 = var5_5.bs * v.d(var5_5.aF) >> 10;
                var4_4 = -(var5_5.bs * v.c(var5_5.aF)) >> 10;
                if (v.a(var5_5.H, var5_5.I, var5_5.aK, var5_5.aJ) >= var5_5.bs) {
                    var5_5.H += var7_6;
                    var5_5.I += var4_4;
                    continue;
                }
                this.p.removeElement(var5_5);
                continue;
            }
            var5_5.H += var5_5.aC;
            if (var5_5.aC > 1 || var5_5.aC < -1) {
                var5_5.aC -= var5_5.aC / v.h(var5_5.aC);
            }
            var5_5.I += var5_5.aF;
            var5_5.aF += 1;
            if (var5_5.bi == 1 && var5_5.gb < 19) {
                var5_5.gb += 1;
            }
            if (var5_5.I + this.I <= fd.aF) continue;
            this.p.removeElement(var5_5);
        }
        for (var3_3 = 0; var3_3 < 2; ++var3_3) {
            i var7_8 = (i)s.vec_s.elementAt(var3_3);
            if (var7_8.P == -1 && v.h(var7_8.ai - var7_8.H) < 10) {
                if (this.am == -2) {
                    this.am = (byte)-1;
                    var7_8.P = 0;
                    if (var7_8.ag == this.ci) {
                        var7_8.a((byte)10);
                        var7_8.i(10);
                    } else {
                        var7_8.L = (byte)0;
                        if (this.ci != -1) {
                            var7_8.i(9);
                        }
                    }
                    this.Q = false;
                    if (var7_8.ag == GameMidlet.l.ag) {
                        var7_8.N = (byte)0;
                    }
                } else if (var7_8.P == -1) {
                    if (var7_8.var_boolean_k && fd.ia % 6 == 3) {
                        this.c(var7_8.H, var7_8.I - var7_8.aG, 0);
                    }
                    if (this.am != -1) {
                        if (this.am >= 0) {
                            this.am = (byte)(this.am - 1);
                            if (this.am == -1) {
                                this.am = (byte)-2;
                                var7_8.ai = var7_8.ag == GameMidlet.l.ag ? this.cf : this.cg;
                            }
                        }
                    } else {
                        for (var4_4 = 0; var4_4 < 2; ++var4_4) {
                            i var8_10 = (i)s.vec_s.elementAt(var4_4);
                            if (var8_10.ag == var7_8.ag) continue;
                            var8_10.i(20);
                            var8_10.L = (byte)4;
                            var8_10.var_boolean_q = true;
                            var7_8.var_boolean_q = true;
                        }
                        this.am = (byte)20;
                        if (this.Q) {
                            this.am = (byte)30;
                        }
                    }
                }
            }
            if (var7_8.var_short_w > 0) {
                var4_4 = var7_8.y / 100 + 1;
                if (var7_8.var_short_w - var4_4 < 0) {
                    var4_4 = var7_8.var_short_w;
                }
                var7_8.var_short_w = (short)(var7_8.var_short_w - var4_4);
                var7_8.var_short_u = (short)(var7_8.var_short_u + var4_4);
            } else if (var7_8.var_short_w < 0) {
                var4_4 = var7_8.y / 100 + 1;
                if (var7_8.var_short_w + var4_4 > 0) {
                    var4_4 = -var7_8.var_short_w;
                }
                var7_8.var_short_u = (short)(var7_8.var_short_u - var4_4);
                var7_8.var_short_w = (short)(var7_8.var_short_w + var4_4);
            }
            if (var7_8.var_short_x > 0) {
                var4_4 = var7_8.y / 100 + 1;
                if (var7_8.var_short_x - var4_4 < 0) {
                    var4_4 = var7_8.var_short_x;
                }
                var7_8.var_short_x = (short)(var7_8.var_short_x - var4_4);
                var7_8.var_short_v = (short)(var7_8.var_short_v + var4_4);
                continue;
            }
            if (var7_8.var_short_x >= 0) continue;
            var4_4 = var7_8.y / 100 + 1;
            if (var7_8.var_short_x + var4_4 > 0) {
                var4_4 = -var7_8.var_short_x;
            }
            var7_8.var_short_v = (short)(var7_8.var_short_v - var4_4);
            var7_8.var_short_x = (short)(var7_8.var_short_x + var4_4);
        }
        for (var3_3 = 0; var3_3 < this.z.size(); ++var3_3) {
            var5_5 = (dZ)this.z.elementAt(var3_3);
            var5_5.gc -= 1;
            if (var5_5.gc > 0) continue;
            this.z.removeElement(var5_5);
        }
        hk.c(this.var_dZ_arr_arr_a);
    }

    public final boolean boolean_e() {
        if (this.aA == GameMidlet.l.ag) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(Graphics graphics) {
        super.b(graphics);
        if (!s.var_boolean_u) {
            this.d(graphics);
        } else {
            int n2;
            Object object;
            int n3;
            fd.N(graphics);
            Graphics graphics2 = graphics;
            ax ax2 = this;
            graphics.translate(this.H, this.I);
            if (app.j.b((short)876).aD != -1) {
                for (n3 = 0; n3 < ax2.z.size(); ++n3) {
                    object = (dZ)ax2.z.elementAt(n3);
                    n2 = n3 * 17 - ax2.cc / 2 + 8;
                    if (((dZ)object).gb != GameMidlet.l.ag) {
                        n2 = (ax2.cc << 3) - n3 * 17 + ax2.cc / 2 - 8;
                    }
                    int n4 = ((dZ)object).J << 4;
                    int n5 = (ax2.cc << 3) + ax2.cc;
                    graphics2.drawRegion(app.j.b((short)876).b, 0, n4, 16, 16, 0, n2, n5, 3);
                    fd.var_fc_g.a(graphics2, String.valueOf(((dZ)object).bs), n2, (ax2.cc << 3) + ax2.cc - g.m / 2, 2);
                }
            }
            graphics2.setClip(-ax2.cc / 2, -ax2.cc / 2, (ax2.cc << 3) + ax2.cc, (ax2.cc << 3) + ax2.cc);
            if (ax2.ch >= 0 && ax2.var_dZ_arr_arr_a[ax2.ch / 8][ax2.ch % 8] != null && (ax2.aA != GameMidlet.l.ag || fd.ia % 10 != 5)) {
                object = app.j.b((short)(fd.id > 250 ? 878 : 879));
                if (((cZ)object).aD != -1) {
                    graphics2.drawRegion(((cZ)object).b, 0, (ax2.cd != -1 && fd.ia % 6 < 3 ? 1 : 0) * ax2.cc, ax2.cc, ax2.cc, 0, ax2.var_dZ_arr_arr_a[ax2.ch / 8][ax2.ch % 8].H, ax2.var_dZ_arr_arr_a[ax2.ch / 8][ax2.ch % 8].I, 0);
                }
            }
            object = app.j.b((short)(fd.id > 250 ? 875 : 876));
            if (((cZ)object).aD != -1) {
                for (n3 = 0; n3 < 8; ++n3) {
                    for (n2 = 0; n2 < 8; ++n2) {
                        if (ax2.var_dZ_arr_arr_a[n3][n2] == null || ax2.var_dZ_arr_arr_a[n3][n2].J < 0) continue;
                        graphics2.drawRegion(((cZ)object).b, 0, ax2.var_dZ_arr_arr_a[n3][n2].J * ax2.an, (int)ax2.an, (int)ax2.an, 0, ax2.var_dZ_arr_arr_a[n3][n2].H, ax2.var_dZ_arr_arr_a[n3][n2].I, 0);
                    }
                }
            }
            fd.N(graphics);
            if (fd.var_int_C > 160) {
                this.d(graphics);
            }
            this.n(graphics);
            fd.N(graphics);
            String string = "";
            if (s.var_long_b != 0L) {
                long l2 = (s.c - s.var_long_b) / 1000L;
                string = string + -l2;
            }
            fd.var_fc_e.a(graphics, string, this.H + (this.cc << 3) / 2, this.I + (this.cc << 3) + fd.var_fc_e.f() + 2, 2);
            hk.e(graphics, this.H, this.I, this.cc);
            this.o(graphics);
        }
        fd.N(graphics);
        hk.P(graphics);
        fz.paint(graphics);
    }

    public final void d(Vector vector) {
        eg eg2 = eg.a();
        String string = "";
        eg eg3 = eg2;
        eg2.W = string;
        eg2.bp = fd.var_fc_a.a(eg2.W) + 20 * g.D;
        if (eg2.bp < 50 + 20 * g.D) {
            eg2.bp = 50 + 20 * g.D;
        }
        eg2.var_java_util_Vector_a = vector;
        eg2.aF = eg2.var_java_util_Vector_a.size() * g.f_j + (g.f_E << 1) + 10 + dM.bj;
        eg2.C = 0;
        for (int i2 = 0; i2 < eg3.var_java_util_Vector_a.size(); ++i2) {
            string = (String)eg3.var_java_util_Vector_a.elementAt(i2);
            if (fd.var_fc_a.a(string) + 20 <= eg3.C) continue;
            eg3.C = fd.var_fc_a.a(string) + 20;
        }
        if (eg3.C < 176) {
            eg3.C = 176;
        }
        if (fd.var_int_C >= 240 && eg3.C < 240 * g.D) {
            eg3.C = 240 * g.D;
        }
        eg3.H = (fd.var_int_C - eg3.C) / 2;
        eg3.I = fd.aF - fd.fp - eg3.aF - 10;
        eg.a().b = new G(et.aA, -1, this);
        ((g)this).b = s.j;
        ((g)this).c = null;
        this.aA = -1;
        s.aC();
        ((g)this).a = null;
        this.P = true;
        hk.iG();
    }

    private void c(int n2, int n3, int n4) {
        if (n4 != -1) {
            dZ dZ2 = new dZ(n2, n3);
            new dZ(n2, n3).gc = 1;
            this.p.addElement(dZ2);
            for (int i2 = 0; i2 < 3; ++i2) {
                int n5 = v.b(-1, 1);
                dZ dZ3 = new dZ(n2, n3);
                new dZ(n2, n3).bb = true;
                dZ3.gb = v.g(3);
                dZ3.aC = n5 * (v.g(100) / 10);
                dZ3.aF = -v.g(100) / 10;
                dZ3.bs = (byte)n4;
                dZ3.bi = (byte)1;
                dZ3.gc = 0;
                this.p.addElement(dZ3);
            }
        }
    }

    public final void a(byte[] byArray, h[] hArray, byte by2, Vector vector) {
        int n2;
        int n3;
        for (n3 = 0; n3 < byArray.length; ++n3) {
            dZ dZ2;
            this.var_dZ_arr_arr_a[byArray[n3] / 8][byArray[n3] % 8].bc = true;
            if (fd.aF <= 300) continue;
            int n4 = 0;
            for (n2 = 0; n2 < this.z.size(); ++n2) {
                dZ2 = (dZ)this.z.elementAt(n2);
                if (dZ2.J != this.var_dZ_arr_arr_a[byArray[n3] / 8][byArray[n3] % 8].J) continue;
                dZ2.gc += 20;
                n4 = 1;
                dZ2.bs = (byte)(dZ2.bs + 1);
                break;
            }
            if (n4 != 0) continue;
            dZ2 = new dZ();
            new dZ().J = this.var_dZ_arr_arr_a[byArray[n3] / 8][byArray[n3] % 8].J;
            dZ2.gc = 40;
            dZ2.bs = (byte)1;
            dZ2.gb = this.aA;
            this.z.addElement(dZ2);
        }
        ax ax2 = this;
        for (int i2 = 0; i2 < 8; ++i2) {
            for (n3 = 0; n3 < 8; ++n3) {
                if (!ax2.var_dZ_arr_arr_a[i2][n3].bc) continue;
                ax2.var_dZ_arr_arr_a[i2][n3].bc = false;
                ax ax3 = ax2;
                ax3.b(ax3.var_dZ_arr_arr_a[i2][n3].H + 12, ax2.var_dZ_arr_arr_a[i2][n3].I + 12, ax2.var_dZ_arr_arr_a[i2][n3].J);
                ax2.var_dZ_arr_arr_a[i2][n3].J = (short)-1;
            }
        }
        ax2.ba();
        for (n3 = 0; n3 < hArray.length; ++n3) {
            n2 = hArray[n3].J;
            this.var_dZ_arr_arr_a[n2 / 8][n2 % 8].J = hArray[n3].e;
        }
        if (by2 > 1) {
            fd.a("Combo x".concat(String.valueOf(by2)), fd.ib, fd.ic, -1, 1, 20);
        }
        if (vector.size() > 0) {
            for (n3 = 0; n3 < vector.size(); ++n3) {
                fd.a((String)vector.elementAt(n3), fd.ib, fd.ic + 40, -1, 1, n3 * 30);
            }
        }
        for (n3 = 0; n3 < 2; ++n3) {
            i i3 = (i)s.vec_s.elementAt(n3);
            i3.i(4);
            if (i3.ag == this.aA || i3.var_byte_v <= 0) continue;
            i i4 = s.i_a(this.aA);
            if (i4.P != -1) {
                i4.void_e(i3.H, ((dE)i3).I);
            }
            i4.P = -1;
            if (i3.A <= 0) continue;
            i3.var_byte_w = (byte)20;
        }
        fd.eu();
    }

    public final boolean f(int n2, int n3) {
        this.ch = n2;
        this.cd = n3;
        this.aX();
        if (!this.N) {
            this.cd = -1;
            return false;
        }
        return true;
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        super.paint(graphics);
    }

    @Override
    public final void U() {
        super.U();
        if (fd.id > 250) {
            this.cc = 24 * g.D;
            this.an = (byte)(24 * g.D);
        } else {
            this.cc = 16;
            this.an = (byte)16;
        }
        this.cj = 40 * g.D;
        if (this.am == -1 || !s.var_boolean_u) {
            this.H = (fd.var_int_C - (this.cc << 3)) / 2;
        }
        this.I = this.cc / 2 + 2;
        if (fd.var_int_C < 160) {
            this.I = 0;
        }
    }

    public final void aY() {
        this.at();
    }

    public final void d(int n2, int n3, int n4) {
        if (!this.P) {
            i i2 = s.i_a(n2);
            if (i2 != null && ((n)i2).L == 4) {
                ((n)i2).L = (byte)0;
            }
            if (n2 == GameMidlet.l.ag) {
                this.T = true;
                this.aZ();
                this.U = true;
                return;
            }
            ((g)this).b = s.m;
            ((g)this).c = null;
            this.cd = n3;
            this.ch = n4;
            this.aX();
            if (n2 == -1) {
                this.N = false;
                this.cd = -1;
            }
        }
    }

    public final void m(Graphics graphics) {
        graphics.setClip(this.H - this.cc / 2, this.I - this.cc / 2, (this.cc << 3) + this.cc + 1, (this.cc << 3) + this.cc + 1);
        for (int i2 = 0; i2 < 10; ++i2) {
            for (int i3 = 0; i3 < 10; ++i3) {
                if (i3 % 2 == i2 % 2) {
                    graphics.setColor(5197647);
                } else {
                    graphics.setColor(2697513);
                }
                graphics.fillRect(this.H - this.cc + i2 * this.cc, this.I + i3 * this.cc - this.cc, this.cc, this.cc);
            }
        }
        graphics.setColor(0);
        graphics.drawRect(this.H - this.cc / 2, this.I - this.cc / 2, (this.cc << 3) + this.cc, (this.cc << 3) + this.cc);
        graphics.drawRect(this.H - this.cc / 2 + 1, this.I - this.cc / 2 + 1, (this.cc << 3) + this.cc - 2, (this.cc << 3) + this.cc - 2);
    }

    public final void a(int n2, int n3, byte[][] byArray) {
        dF.di();
        super.aD();
        this.P = false;
        this.aA = n2;
        s.av = n3;
        ((g)this).b = null;
        ((g)this).c = null;
        this.ci = -1;
        s.var_long_b = System.currentTimeMillis() + (long)(s.av * 1000);
        if (GameMidlet.l.ag == this.aA) {
            this.R = true;
        }
        this.U();
        this.aj();
        s.var_boolean_u = true;
        this.cd = -1;
        this.a(byArray);
        fd.eu();
    }

    private void aX() {
        if (this.cd != -1 && !this.O) {
            ((g)this).b = s.m;
            ((g)this).c = null;
            this.N = true;
            this.S = false;
            dZ dZ2 = this.var_dZ_arr_arr_a[this.ch / 8][this.ch % 8];
            dZ dZ3 = this.var_dZ_arr_arr_a[this.cd / 8][this.cd % 8];
            int n2 = dZ2.H;
            int n3 = dZ2.I;
            short s2 = dZ2.J;
            dZ2.H = dZ3.H;
            dZ2.I = dZ3.I;
            dZ2.J = dZ3.J;
            dZ3.H = n2;
            dZ3.I = n3;
            dZ3.J = s2;
            dZ3.bi = (byte)1;
            dZ2.bi = (byte)1;
        }
    }

    private void b(int n2, int n3, int n4) {
        i i2;
        if (n4 != -1 && (i2 = s.i_a(this.aA)) != null) {
            int n5 = 0;
            int n6 = 0;
            switch (n4) {
                case 0: {
                    this.c(n2 + this.H, n3 + this.I, 0);
                    return;
                }
                case 1: {
                    n5 = i2.H;
                    n6 = ((dE)i2).I - i2.aG / 2;
                    if (i2.A <= 0) break;
                    n5 = i2.ag == GameMidlet.l.ag ? this.cf - 20 - 7 : this.cg + 7 + 20;
                    n6 = ((dE)i2).I - 22;
                    break;
                }
                case 2: {
                    n5 = i2.ag == GameMidlet.l.ag ? this.cf - 20 - this.cj + i2.var_short_u * this.cj / i2.y : this.cg + (this.cj - i2.var_short_u * this.cj / i2.y) + 20 - i2.var_short_u * this.cj / i2.y;
                    n6 = ((dE)i2).I - 2 - 10 * g.D;
                    break;
                }
                case 3: {
                    n5 = i2.ag == GameMidlet.l.ag ? this.cf - 20 - this.cj + i2.var_short_v * this.cj / i2.z : this.cg + (this.cj - i2.var_short_v * this.cj / i2.z) + 20 - i2.var_short_u * this.cj / i2.y;
                    n6 = ((dE)i2).I - 5 * g.D;
                    break;
                }
                case 4: {
                    this.c(n2 + this.H, n3 + this.I, 4);
                    return;
                }
                case 5: {
                    return;
                }
            }
            dZ dZ2 = new dZ(n2 + this.H, n3 + this.I);
            new dZ(n2 + this.H, n3 + this.I).gc = 1;
            this.p.addElement(dZ2);
            for (int i3 = 0; i3 < (n4 != 1 ? 3 : 1); ++i3) {
                int n7;
                dZ dZ3 = new dZ(n2 + this.H, n3 + this.I);
                new dZ(n2 + this.H, n3 + this.I).aL = (short)n4;
                dZ3.gb = v.g(3);
                dZ3.aC = n7 = v.a(n5 - n2, -(n6 - n3));
                dZ3.bi = (byte)v.b(-1, 1);
                dZ3.aF = v.e(dZ3.aC + dZ3.bi * 90);
                n7 = 10 * v.d(dZ3.aF) >> 10;
                int n8 = -(10 * v.c(dZ3.aF)) >> 10;
                dZ3.aK = (short)n5;
                dZ3.aJ = (short)n6;
                dZ3.H += n7;
                dZ3.I += n8;
                dZ3.gb = 0;
                dZ3.bs = (byte)(v.g(4) + 4);
                dZ3.aG = (short)(10 + v.g(5));
                this.p.addElement(dZ3);
            }
        }
    }
}

