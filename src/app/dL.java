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

public final class dL
extends s {
    private boolean aW;
    public static h[] k;
    private int[] var_int_arr_r;
    private boolean aY;
    private int[][] var_int_arr_arr_e;
    private int[][] f;
    private int fx;
    private int fA;
    private int fL;
    public static h[] i;
    private int[] var_int_arr_u;
    private x var_x_a;
    private byte[] y;
    private int fF;
    private x var_x_e = null;
    private boolean var_boolean_r;
    private G V;
    private x c;
    private boolean aZ;
    private int fC;
    private x var_x_b;
    public static h[] j;
    private int[] q;
    private int[] t;
    private int fH;
    private int aD;
    private int fI;
    private boolean J;
    private x[] var_x_arr_a;
    private int[][] f_g;
    private int fB;
    private x[][] var_x_arr_arr_a;
    private boolean aX;
    private boolean aV;
    private G W;
    private x d;
    private int[] f_s;
    private byte[] var_byte_arr_x;
    private x[] var_x_arr_b;
    private int fG;
    private int fy;
    private h var_h_u;
    private h w;
    private int fO;
    private int fz;
    public static dL var_dL_a;
    private static int fJ;
    private int fE;
    private h var_h_x;
    private h f_v;
    private int fN;
    private int fD;
    private static int fK;
    private G U;
    private int fM;
    private boolean aU;
    private int[] p = new int[4];

    public dL() {
        this.var_x_arr_arr_a = new x[4][4];
        this.q = new int[10];
        this.var_x_arr_a = new x[10];
        this.var_x_arr_b = new x[3];
        this.var_int_arr_arr_e = new int[4][12];
        this.f = new int[4][3];
        this.var_int_arr_r = new int[4];
        this.f_s = new int[4];
        this.f_g = new int[4][11];
        this.var_byte_arr_x = new byte[4];
        this.y = new byte[4];
        this.t = new int[4];
        this.fG = 473848;
        this.fH = 517368;
        this.fI = 522270;
        this.fM = 0;
        this.J = false;
        this.fN = -2;
        this.var_int_arr_u = new int[5];
        this.fO = 0;
        this.h();
        this.U = new G(et.bd, 30);
        this.V = new G(et.be, 31);
        this.W = new G(et.bf, 32);
        fd.var_dq_a.bX();
    }

    static {
        fJ = 12;
        fK = 12;
    }

    public final void ax(int n2) {
        this.aU = true;
        this.dr();
        this.fE = n2;
        this.aV = true;
        s.a(this.fE, et.g);
        s.a(this.fA, et.ec);
    }

    public final void a(boolean bl2, int n2, int n3, byte by2) {
        int n4;
        if ((n4 = s.int_b(this.as)) != -1) {
            if (this.as == GameMidlet.l.ag) {
                this.dt();
            }
            if (bl2) {
                this.aZ = true;
                this.d = new x((byte)this.fB, true);
                int n5 = s.int_b(this.fA);
                this.d.H = s.var_h_arr_b[s.d[n5]].H;
                this.d.I = s.var_h_arr_b[s.d[n5]].I;
                int n6 = s.int_b(this.fA);
                if (n6 != -1) {
                    n5 = s.int_b(this.fC);
                    if (n6 != n5) {
                        this.var_x_arr_arr_a[n6][this.y[n6]] = this.var_x_arr_arr_a[n5][this.y[n5]];
                    }
                    this.var_x_arr_arr_a[n5][this.y[n5]] = null;
                    this.fC = n3;
                    this.y[n5] = by2;
                    this.p[n4] = this.y[n4];
                    this.p[n5] = this.y[n5];
                }
                int n7 = n4;
                this.var_int_arr_r[n7] = this.var_int_arr_r[n7] + 1;
                if (this.as == GameMidlet.l.ag) {
                    this.fx += 1;
                    if (dL.int_a(this.var_x_arr_arr_a[s.U]) == 3) {
                        this.dq();
                    } else {
                        this.cfr_renamed_0();
                    }
                    for (n5 = n2 - 1; n5 >= 0; --n5) {
                        for (n6 = 0; n6 < 10; ++n6) {
                            if (this.var_x_arr_a[n6].Z != this.var_int_arr_u[n5]) continue;
                            this.var_x_arr_a[n6].Y = (byte)this.fx;
                            this.var_x_arr_a[this.j()] = this.var_x_arr_a[n6];
                            this.aw(n6);
                        }
                    }
                    n5 = this.j();
                    this.var_x_arr_a[n5] = new x((byte)this.fB, true);
                    this.var_x_arr_a[n5].Y = (byte)this.fx;
                    for (n6 = 0; n6 < 3; ++n6) {
                        if (this.var_x_arr_b[n6].Z != -1) continue;
                        this.var_x_arr_b[n6] = this.var_x_arr_a[n5];
                        break;
                    }
                    this.dx();
                    this.dw();
                }
                this.f[n4][dL.int_a((int[])this.f[n4])] = this.fB;
                this.dy();
            } else if (this.as == GameMidlet.l.ag) {
                fd.w(et.bm);
                this.dn();
            }
            if (GameMidlet.l.ag == this.as || GameMidlet.l.ag == this.fA) {
                this.e(false);
            }
        }
    }

    public final void a(int n2, int n3, int n4, int[][] nArray, int[][] nArray2, int n5) {
        int n6;
        this.h();
        s.var_boolean_v = true;
        s.c = fd.p();
        for (n6 = 0; n6 < nArray.length; ++n6) {
            for (int i2 = 0; i2 < nArray2[n6].length; ++i2) {
                if (nArray[n6][i2] == -1) continue;
                this.var_x_arr_arr_a[n6][i2] = new x((byte)nArray[n6][i2], true);
            }
        }
        this.f = nArray2;
        s.av = n2;
        this.as = n3;
        this.fA = n4;
        this.fC = n5;
        s.var_boolean_u = true;
        for (n6 = 0; n6 < 4; ++n6) {
            this.var_x_arr_arr_a[s.U][n6] = null;
        }
        for (n6 = 0; n6 < 3; ++n6) {
            this.f[s.U][n6] = -1;
        }
        for (n6 = 0; n6 < this.var_int_arr_arr_e.length; ++n6) {
            this.var_int_arr_arr_e[s.U][n6] = -1;
        }
        for (n6 = 0; n6 < this.f_g.length; ++n6) {
            this.f_g[s.U][n6] = -1;
        }
        this.aj();
        dF.di();
        if (fd.var_boolean_bP && (fJ = (fd.var_int_C - s.ay / 2) / 10) > s.ay / 3 << 1) {
            fJ = s.ay / 3 << 1;
        }
    }

    private void dq() {
        ((g)this).b = this.W;
        ((g)this).c = null;
    }

    public final void a(byte by2, Vector vector, int n2, int n3) {
        super.aD();
        this.dm();
        this.h();
        s.c = fd.p();
        this.fA = this.as = n2;
        s.av = by2;
        this.fC = n3;
        s.var_boolean_u = true;
        by2 = (byte)vector.size();
        for (n2 = 0; n2 < by2; ++n2) {
            x x2 = (x)vector.elementAt(n2);
            this.var_x_arr_a[n2] = new x(x2.Z, true);
            this.var_x_arr_a[n2].H = fd.ib;
            this.var_x_arr_a[n2].I = fd.ic;
            this.var_x_arr_a[n2].z = true;
        }
        dL.x_arr_a(this.var_x_arr_a);
        this.dw();
        if (this.as != GameMidlet.l.ag) {
            this.dp();
        }
        this.aj();
        this.e(false);
    }

    private static int int_a(int[] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != -1) continue;
            return i2;
        }
        return -1;
    }

    public final void dz() {
        this.aU = true;
        this.dr();
        if (!s.var_boolean_v) {
            this.fE = s.U;
            s.a(((i)s.vec_s.elementAt((int)this.fE)).ag, et.bO);
        }
        s.var_boolean_u = true;
    }

    public final void a(boolean bl2, int[] nArray, boolean bl3, int n2) {
        int n3;
        int n4 = s.int_b(n2);
        if (!bl2) {
            fd.w(et.bk);
            return;
        }
        if (n2 == GameMidlet.l.ag) {
            this.dt();
        }
        this.dy();
        this.aV = bl3;
        int n5 = 1;
        for (n3 = 0; n3 < this.var_int_arr_arr_e[n4].length; ++n3) {
            if (this.var_int_arr_arr_e[n4][n3] == -1) {
                if (n5 == 1) {
                    n5 = n3;
                    break;
                }
                n5 = 1;
                continue;
            }
            n5 = 0;
        }
        for (n3 = n5; n3 < nArray.length; ++n3) {
            if (nArray[n3 - n5] == -1) continue;
            this.var_int_arr_arr_e[n4][n3] = nArray[n3 - n5];
        }
        if (GameMidlet.l.ag == n2) {
            this.aW = true;
            n3 = 0;
            while (true) {
                if (n3 >= 10) {
                    this.cfr_renamed_0();
                    this.var_x_arr_a = dL.x_arr_a(this.var_x_arr_a);
                    if (this.var_x_arr_a[this.at].Z == -1) {
                        this.at = this.j() - 1;
                    }
                    this.e(false);
                    break;
                }
                for (n5 = 0; n5 < nArray.length; ++n5) {
                    if (this.var_x_arr_a[n3].Z != nArray[n5]) continue;
                    this.au(n3);
                    break;
                }
                ++n3;
            }
        }
        if (this.aV) {
            this.aU = true;
            this.dr();
        }
        this.f_s[n4] = 0;
        for (n3 = 0; n3 < this.var_int_arr_arr_e[n4].length; ++n3) {
            if (this.var_int_arr_arr_e[n4][n3] == -1) continue;
            int n6 = n4;
            this.f_s[n6] = this.f_s[n6] + 1;
        }
    }

    private void dt() {
        if (this.J && this.fM == 2) {
            this.fM = 0;
            this.J = false;
            if (this.var_x_b.Z != -1) {
                this.dv();
            }
            this.q[this.at] = -1;
            fd.bI = false;
        }
    }

    private void dn() {
        ((g)this).b = this.U;
        ((g)this).c = this.V;
    }

    private boolean g(int n2) {
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.var_x_arr_b[i2].Y == 0) {
                return false;
            }
            if (this.var_x_arr_b[i2].Y != n2) continue;
            return true;
        }
        return false;
    }

    private void ds() {
        if (this.fD != -1 && this.var_x_b.Z != -1) {
            if (fd.var_boolean_bP) {
                dL dL2 = this;
                dL2.aw(dL2.at);
                dL dL3 = this;
                dL3.av(dL3.fD);
                this.var_x_arr_a[this.fD] = this.var_x_b;
                this.var_x_b = new x((byte)-1, true);
                return;
            }
            dL dL4 = this;
            dL4.aw(dL4.at);
            dL dL5 = this;
            dL5.av(dL5.fD);
            this.var_x_arr_a[this.fD] = this.var_x_b;
            this.var_x_b = new x((byte)-1, true);
        }
    }

    @Override
    public final void at() {
        this.h();
        super.at();
    }

    private void dx() {
        int n2 = 0;
        for (int i2 = 0; i2 < 10; ++i2) {
            dL dL2 = this;
            if (dL2.g(dL2.var_x_arr_a[i2].Y)) {
                return;
            }
            if (this.var_x_arr_a[i2].Y != 0 && n2 != this.var_x_arr_a[i2].Y) {
                n2 = this.var_x_arr_a[i2].Y;
                this.fy -= 1;
            }
            this.var_x_arr_a[i2].Y = (byte)0;
        }
    }

    @Override
    public final void U() {
        super.U();
        this.dm();
        if (s.var_boolean_u) {
            this.e(false);
        }
        this.var_h_x = new h(fd.ib, fd.ic, 3);
        if (s.var_javax_microedition_lcdui_Image_h == null) {
            try {
                s.var_javax_microedition_lcdui_Image_h = Image.createImage((String)(et.java_lang_String_d() + "/on/star.on"));
                return;
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
    }

    @Override
    public final void d(int n2, int n3) {
        block0 : switch (n2) {
            case 30: {
                int n4;
                dL dL2 = this;
                this.dt();
                this.ds();
                for (n4 = 0; n4 < dL2.var_int_arr_u.length; ++n4) {
                    dL2.var_int_arr_u[n4] = -1;
                }
                n4 = 0;
                for (int i2 = 0; i2 < 10; ++i2) {
                    if (dL2.q[i2] != 0) continue;
                    if (n4 == 5) {
                        fd.w(et.bl);
                        break block0;
                    }
                    dL2.var_int_arr_u[n4] = dL2.var_x_arr_a[i2].Z;
                    ++n4;
                }
                if (n4 < 2) {
                    fd.w(et.bY);
                    break;
                }
                int[] nArray = new int[6];
                for (int i3 = 0; i3 < 5; ++i3) {
                    nArray[i3] = dL2.var_int_arr_u[i3] != -1 ? dL2.var_int_arr_u[i3] : -1;
                }
                nArray[5] = dL2.fB;
                byte by2 = -1;
                if (dL2.boolean_a(nArray)) {
                    by2 = 1;
                }
                if (dL2.b(nArray)) {
                    by2 = 0;
                }
                if (by2 == -1) {
                    fd.w(et.bm);
                    break;
                }
                block8: for (n4 = 0; n4 < nArray.length; ++n4) {
                    if (nArray[n4] == -1) continue;
                    for (int i4 = 0; i4 < 10; ++i4) {
                        if (nArray[n4] != dL2.var_x_arr_a[i4].Z) continue;
                        if (dL2.h(i4)) continue block8;
                        fd.w(et.bm);
                        break block0;
                    }
                }
                dL2.dp();
                s.ar();
                A.a().a(dL2.var_int_arr_u, by2);
                break;
            }
            case 31: {
                this.dA();
                break;
            }
            case 32: {
                dL dL3 = this;
                this.dt();
                if (GameMidlet.l.ag != this.as) {
                    fd.w(et.bj);
                    break;
                }
                this.ds();
                int[] nArray = new int[12];
                int n5 = -1;
                for (int i5 = 0; i5 < 10; ++i5) {
                    if (dL3.var_x_arr_a[i5].Y != 0 && (n5 == -1 || n5 == dL3.var_x_arr_a[i5].Y)) {
                        n5 = dL3.var_x_arr_a[i5].Y;
                        nArray[i5] = dL3.var_x_arr_a[i5].Z;
                        continue;
                    }
                    nArray[i5] = -1;
                }
                dL3.dp();
                s.ar();
                A.a().a(dL3.var_x_arr_a);
            }
        }
        super.d(n2, n3);
    }

    private void D(Graphics graphics) {
        int n2;
        i i2;
        int n3;
        this.var_x_a = new x((byte)-1, true);
        int n4 = fK;
        if (n4 <= 12 && fd.var_int_C > 200) {
            n4 = 20;
        }
        int n5 = 2;
        if (fd.ii == 0 && fd.var_int_C > 200) {
            n5 = 1;
        }
        Graphics graphics2 = graphics;
        dL dL2 = this;
        int n6 = fK;
        if (n6 <= 12 && fd.var_int_C > 200) {
            n6 = 20;
        }
        if (!this.aU) {
            for (n3 = 0; n3 < 4; ++n3) {
                int n7;
                i2 = (i)s.vec_s.elementAt(n3);
                if (i2 == null || i2.ag == -1) continue;
                n2 = 3;
                if (dL2.var_x_arr_arr_a[n3] != null) {
                    for (n7 = 0; n7 < 4; ++n7) {
                        if (dL2.var_x_arr_arr_a[n3][n7] != null) continue;
                        n2 = n7;
                        break;
                    }
                }
                if (s.d[n3] != 0 && s.d[n3] != 2) {
                    for (n7 = 0; n7 < 4 && dL2.var_x_arr_arr_a[n3][n7] != null; ++n7) {
                        dL2.var_x_arr_arr_a[n3][n7].H = dL.j[s.d[n3]].H;
                        dL2.var_x_arr_arr_a[n3][n7].I = dL.j[s.d[n3]].I + (n7 * n6 << 1) - (n2 * n6 << 1) / 2;
                        if (fd.var_int_C > 176) {
                            dL2.var_x_arr_arr_a[n3][n7].j(graphics2);
                            continue;
                        }
                        dL2.var_x_arr_arr_a[n3][n7].a(graphics2, true);
                    }
                    continue;
                }
                for (n7 = 0; n7 < 4 && dL2.var_x_arr_arr_a[n3] != null && dL2.var_x_arr_arr_a[n3][n7] != null; ++n7) {
                    dL2.var_x_arr_arr_a[n3][n7].H = dL.j[s.d[n3]].H + n7 * fK - (n2 * fK + (s.ay - fK)) / 2 + s.ay / 2;
                    dL2.var_x_arr_arr_a[n3][n7].I = dL.j[s.d[n3]].I;
                    if (s.d[n3] == 2) {
                        if (fd.var_int_C > 176) {
                            if (n7 < 3 && dL2.var_x_arr_arr_a[n3][n7 + 1] != null) {
                                if (fJ > 13) {
                                    dL2.var_x_arr_arr_a[n3][n7].j(graphics2);
                                    continue;
                                }
                                dL2.var_x_arr_arr_a[n3][n7].j(graphics2);
                                continue;
                            }
                            dL2.var_x_arr_arr_a[n3][n7].j(graphics2);
                            continue;
                        }
                        dL2.var_x_arr_arr_a[n3][n7].a(graphics2, false);
                        continue;
                    }
                    if (fd.var_int_C > 176) {
                        dL2.var_x_arr_arr_a[n3][n7].H = dL.j[s.d[n3]].H - n7 * fK + (dL2.p[n3] * fK + (s.ay - fK)) / 2 - s.ay / 2;
                        dL2.var_x_arr_arr_a[n3][n7].j(graphics2);
                        continue;
                    }
                    dL2.var_x_arr_arr_a[n3][n7].a(graphics2, false);
                }
            }
        }
        for (n3 = 0; n3 < 4; ++n3) {
            i2 = (i)s.vec_s.elementAt(n3);
            if (i2 == null || i2.ag == -1) continue;
            if (s.d[n3] == 1 || s.d[n3] == 3) {
                for (n2 = 0; n2 < 11 && this.f_g[n3][n2] != -1; ++n2) {
                    this.var_x_a = new x((byte)this.f_g[n3][n2], true);
                    this.var_x_a.H = dL.j[s.d[n3]].H;
                    this.var_x_a.I = dL.j[s.d[n3]].I + n2 * (n4 << 1) - this.var_byte_arr_x[n3] * (n4 << 1) / 2;
                    if (fd.var_int_C > 176) {
                        this.var_x_a.j(graphics);
                        continue;
                    }
                    this.var_x_a.a(graphics, true);
                }
            }
            if (s.d[n3] != 0) continue;
            for (n2 = 0; n2 < 11 && this.f_g[n3][n2] != -1; ++n2) {
                this.var_x_a = new x((byte)this.f_g[n3][n2], true);
                this.var_x_a.H = dL.j[s.d[n3]].H - n2 * fK + (this.var_byte_arr_x[n3] * fK + (s.ay - fK)) / 2 - s.ay / 2;
                this.var_x_a.I = dL.j[s.d[n3]].I;
                if (fd.var_int_C > 176) {
                    this.var_x_a.j(graphics);
                    continue;
                }
                this.var_x_a.H = dL.j[s.d[n3]].H + n2 * fK - (this.var_byte_arr_x[n3] * fK + (s.ay - fK)) / 2 + s.ay / 2;
                this.var_x_a.a(graphics, false);
            }
        }
        for (n3 = 0; n3 < 4; ++n3) {
            x x2;
            i2 = (i)s.vec_s.elementAt(n3);
            if (i2 == null || i2.ag == -1) continue;
            if (s.d[n3] == 1) {
                for (n2 = 0; n2 < 3 && this.f[n3][n2] != -1; ++n2) {
                    x2 = new x((byte)this.f[n3][n2], true);
                    new x((byte)this.f[n3][n2], true).H = dL.k[s.d[n3]].H;
                    x2.I = dL.k[s.d[n3]].I + n2 * (n4 << 1) - this.var_int_arr_r[n3] * (n4 << 1) / 2;
                    x2.Y = (byte)1;
                    if (fd.var_int_C > 176) {
                        x2.j(graphics);
                    } else {
                        x2.a(graphics, true);
                    }
                    this.a(1, x2.H, x2.I, graphics);
                }
                continue;
            }
            if (s.d[n3] != 0) continue;
            for (n2 = 0; n2 < 3 && this.f[n3][n2] != -1; ++n2) {
                x2 = new x((byte)this.f[n3][n2], true);
                new x((byte)this.f[n3][n2], true).I = dL.k[s.d[n3]].I;
                x2.H = dL.k[s.d[n3]].H + n2 * fK - (this.var_int_arr_r[n3] * fK + (s.ay - fK)) / 2 + s.ay / 2;
                x2.Y = (byte)1;
                if (fd.var_int_C > 176) {
                    x2.j(graphics);
                } else {
                    x2.a(graphics, false);
                }
                this.a(1, x2.H, x2.I, graphics);
            }
        }
        for (n3 = 0; n3 < 4; ++n3) {
            if (s.d[n3] == 1) {
                for (n2 = 0; n2 < 12 && this.var_int_arr_arr_e[n3][0] != -1; ++n2) {
                    if (this.var_int_arr_arr_e[n3][n2] == -1) continue;
                    this.var_x_a = new x((byte)this.var_int_arr_arr_e[n3][n2], true);
                    this.var_x_a.H = dL.k[s.d[n3]].H;
                    if (fd.var_int_C > 176) {
                        this.var_x_a.I = dL.k[s.d[n3]].I + n2 * n4 * n5 - this.f_s[n3] * n4 * n5 / 2;
                        this.var_x_a.j(graphics);
                        continue;
                    }
                    this.var_x_a.I = dL.k[s.d[n3]].I + n2 * n4 - this.f_s[n3] * n4 / 2;
                    this.var_x_a.a(graphics, true);
                }
                continue;
            }
            if (s.d[n3] != 0) continue;
            if (this.var_int_arr_arr_e[n3][0] == -1) break;
            for (n2 = 0; n2 < 12; ++n2) {
                if (this.var_int_arr_arr_e[n3][n2] == -1) continue;
                this.var_x_a = new x((byte)this.var_int_arr_arr_e[n3][n2], true);
                this.var_x_a.H = dL.k[s.d[n3]].H - n2 * fK + (this.f_s[n3] * fK + (s.ay - fK)) / 2 - s.ay / 2;
                this.var_x_a.I = dL.k[s.d[n3]].I;
                if (fd.var_int_C <= 176) continue;
                this.var_x_a.j(graphics);
            }
        }
        for (n3 = 0; n3 < 4; ++n3) {
            i2 = (i)s.vec_s.elementAt(n3);
            if (i2 == null || i2.ag == -1 || s.d[n3] != 3) continue;
            for (n2 = 0; n2 < 3 && this.f[n3][n2] != -1; ++n2) {
                x x3 = new x((byte)this.f[n3][n2], true);
                new x((byte)this.f[n3][n2], true).Y = (byte)1;
                x3.H = dL.k[s.d[n3]].H;
                x3.I = dL.k[s.d[n3]].I + n2 * (n4 << 1) - this.var_int_arr_r[n3] * (n4 << 1) / 2;
                if (fd.var_int_C > 176) {
                    x3.j(graphics);
                } else {
                    x3.a(graphics, true);
                }
                this.a(1, x3.H, x3.I, graphics);
            }
        }
        for (n3 = 0; n3 < 4; ++n3) {
            i2 = (i)s.vec_s.elementAt(n3);
            if (i2 == null || i2.ag == -1 || s.d[n3] != 3) continue;
            for (n2 = 0; n2 < 12 && this.var_int_arr_arr_e[n3][0] != -1; ++n2) {
                if (this.var_int_arr_arr_e[n3][n2] == -1) continue;
                this.var_x_a = new x((byte)this.var_int_arr_arr_e[n3][n2], true);
                this.var_x_a.H = dL.k[s.d[n3]].H;
                if (fd.var_int_C > 176) {
                    this.var_x_a.I = dL.k[s.d[n3]].I + n2 * n4 * n5 - this.f_s[n3] * n4 * n5 / 2;
                    this.var_x_a.j(graphics);
                    continue;
                }
                this.var_x_a.I = dL.k[s.d[n3]].I + n2 * n4 - this.f_s[n3] * n4 / 2;
                this.var_x_a.a(graphics, true);
            }
        }
        for (n3 = 0; n3 < 4; ++n3) {
            if (s.d[n3] != 2) continue;
            for (n2 = 0; n2 < 12 && this.var_int_arr_arr_e[n3][0] != -1; ++n2) {
                if (this.var_int_arr_arr_e[n3][n2] == -1) continue;
                this.var_x_a = new x((byte)this.var_int_arr_arr_e[n3][n2], true);
                this.var_x_a.H = dL.k[s.d[n3]].H + n2 * fK - (this.f_s[n3] * fK + (s.ay - fK)) / 2 + s.ay / 2;
                this.var_x_a.I = dL.k[s.d[n3]].I;
                if (fd.var_int_C > 176) {
                    if (n2 < 11 && this.var_int_arr_arr_e[n3][n2 + 1] != -1) {
                        if (fJ > 13) {
                            this.var_x_a.j(graphics);
                            continue;
                        }
                        this.var_x_a.j(graphics);
                        continue;
                    }
                    this.var_x_a.j(graphics);
                    continue;
                }
                this.var_x_a.a(graphics, false);
            }
        }
        graphics2 = graphics;
        dL2 = this;
        for (n6 = 0; n6 < 10; ++n6) {
            int n8 = 0;
            if (dL2.var_x_arr_a[n6] != null && dL2.var_x_arr_a[n6].Z != -1) {
                if (dL2.q[n6] == 0) {
                    n8 = 5;
                }
                dL2.var_x_e = new x((byte)-1, true);
                dL2.var_x_e.H = dL2.var_x_arr_a[n6].H;
                dL2.var_x_e.I = dL2.var_x_arr_a[n6].I;
                if (!dL2.var_x_arr_a[n6].z) {
                    dL2.var_x_e = dL2.var_x_arr_a[n6];
                }
                if (fd.var_int_C <= 176) {
                    dL2.var_x_e.a(graphics2, false);
                    if (dL2.var_x_arr_a[n6].Y != 0) {
                        dL dL3 = dL2;
                        dL3.a((int)dL3.var_x_arr_a[n6].Y, dL2.var_x_arr_a[n6].H, dL2.var_x_arr_a[n6].I, graphics2);
                    }
                } else if (n8 == 0 && n6 < 9 && dL2.var_x_arr_a[n6 + 1].Z != -1 && n6 != dL2.at) {
                    if (fJ <= 14 && dL2.var_x_arr_a[n6 + 1].H == dL2.var_x_arr_a[n6 + 1].t) {
                        dL2.var_x_e.h(graphics2);
                    } else {
                        dL2.var_x_e.i(graphics2);
                    }
                    if (dL2.var_x_arr_a[n6].Y != 0) {
                        dL dL4 = dL2;
                        dL4.a((int)dL4.var_x_arr_a[n6].Y, dL2.var_x_arr_a[n6].H, dL2.var_x_arr_a[n6].I, graphics2);
                    }
                } else {
                    dL2.var_x_e.j(graphics2);
                    if (dL2.var_x_arr_a[n6].Y != 0) {
                        dL dL5 = dL2;
                        dL5.a((int)dL5.var_x_arr_a[n6].Y, dL2.var_x_arr_a[n6].H, dL2.var_x_arr_a[n6].I, graphics2);
                    }
                }
            }
            if (n6 != dL2.at || dL2.var_x_b.Z == -1) continue;
            dL2.var_x_b.H = dL2.fL + dL2.at * fJ;
            dL2.var_x_b.I = dL2.var_h_u.I + (dL2.J ? -5 : 10);
            if (fd.var_int_C > 176) {
                if (dL2.at < 9) {
                    if (dL2.var_x_arr_a[dL2.at + 1].Z != -1 && !fd.var_boolean_bP) {
                        dL2.var_x_b.h(graphics2);
                    } else {
                        dL2.var_x_b.j(graphics2);
                    }
                } else {
                    dL2.var_x_b.j(graphics2);
                }
            } else {
                dL2.var_x_b.a(graphics2, false);
            }
            if (fd.ia % 10 <= 6 || g.D != 1 || fd.ii != 0) continue;
            dM.B.a(0, dL2.var_x_b.H - 40, dL2.var_x_b.I - 30, 0, graphics2);
            dM.B.a(0, dL2.var_x_b.H - 10, dL2.var_x_b.I - 30, 3, graphics2);
        }
    }

    private void e(boolean bl2) {
        int n2;
        if (!bl2) {
            n2 = this.j();
            if (n2 == -1) {
                n2 = 10;
            }
            if (fd.var_boolean_bP && s.var_boolean_u && n2 != 0 && (fJ = (fd.var_int_C - s.ay / 2) / n2) > s.ay / 3 << 1) {
                fJ = s.ay / 3 << 1;
            }
            if ((fK = fJ) > s.ay / 4) {
                fK = s.ay / 4;
            }
            if (fd.var_int_C < 160) {
                fK = 10;
            }
            this.fL = (fd.var_int_C - (fJ * n2 + (s.ay - fJ)) >> 1) + s.ay / 2;
            if (this.fL < s.ay / 2) {
                this.fL = s.ay / 2;
            }
        }
        for (n2 = 0; n2 < 10; ++n2) {
            int n3 = 0;
            if (this.q[n2] == 0) {
                n3 = 10 * (fd.ii + 1);
            }
            this.var_x_arr_a[n2].t = this.fL + n2 * fJ;
            this.var_x_arr_a[n2].u = this.var_h_u.I - n3;
            if (!bl2) continue;
            this.var_x_arr_a[n2].H = this.var_x_arr_a[n2].t;
            this.var_x_arr_a[n2].I = this.var_x_arr_a[n2].u;
        }
    }

    private int j() {
        for (int i2 = 0; i2 < 10; ++i2) {
            if (this.var_x_b.Z != -1 && i2 == this.at || this.var_x_arr_a[i2].Z != -1) continue;
            return i2;
        }
        return -1;
    }

    public final void ay(int n2) {
        int n3;
        this.dt();
        dL dL2 = this;
        int n4 = 0;
        while (true) {
            if (n4 >= 10) {
                n3 = -1;
                break;
            }
            if (dL2.var_x_arr_a[n4].Z == -1) {
                n3 = n4;
                break;
            }
            dL dL3 = dL2;
            if (dL3.g(dL3.var_x_arr_a[n4].Y)) {
                for (int i2 = 9; i2 > n4; --i2) {
                    dL2.var_x_arr_a[i2] = dL2.var_x_arr_a[i2 - 1];
                }
                n3 = n4;
                break;
            }
            ++n4;
        }
        this.fO = n3;
        this.aY = true;
        this.c = new x((byte)n2, true);
    }

    @Override
    public final void af() {
        int n2;
        this.dt();
        super.af();
        this.ds();
        int n3 = 0;
        int n4 = -1;
        for (n2 = 0; n2 < 10; ++n2) {
            if (this.q[n2] != 0) continue;
            ++n3;
            n4 = n2;
        }
        if (n3 > 1) {
            fd.w(et.bg);
            return;
        }
        if (n4 == -1) {
            fd.w(et.bh);
            return;
        }
        if (this.var_x_arr_a[n4].Y != 0 && !this.h(n4)) {
            fd.w(et.bi);
            n2 = 0;
        } else {
            n2 = 1;
        }
        if (n2 != 0) {
            this.dp();
            s.ar();
            A.a().i(this.var_x_arr_a[n4].Z);
        }
    }

    public final void r(byte by2) {
        this.dt();
        this.aX = false;
        if (by2 == 0) {
            if (this.fN == -1) {
                this.var_x_arr_a[this.at] = this.var_x_b;
                this.var_x_arr_a[this.at].Y = (byte)0;
                this.var_x_b = new x((byte)-1, true);
                if (this.fD != this.at) {
                    this.dx();
                    this.dw();
                }
                this.fD = -1;
            } else if (this.fN >= 0) {
                this.var_x_b = new x((byte)-1, true);
                if (this.fD != this.at) {
                    this.var_x_arr_a[this.at].Y = (byte)0;
                    this.dx();
                    this.dw();
                }
            }
        } else if (this.fN == -1) {
            dL dL2 = this;
            dL2.au(dL2.at);
            this.ds();
        } else if (this.fN >= 0) {
            dL dL3 = this;
            dL3.au(dL3.at);
            this.ds();
            this.var_x_arr_a[this.fD].Y = (byte)this.fN;
        }
        this.fN = -2;
        this.e(false);
    }

    private void av(int n2) {
        for (int i2 = 9; i2 > n2; --i2) {
            this.var_x_arr_a[i2] = this.var_x_arr_a[i2 - 1];
        }
        this.au(n2);
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        super.paint(graphics);
    }

    private void dw() {
        int n2;
        int n3;
        this.fy = 3;
        dL dL2 = this;
        block0: for (n3 = 0; n3 < 8; ++n3) {
            dL dL3 = dL2;
            if (dL3.g(dL3.var_x_arr_a[n3].Y)) break;
            int[] nArray = new int[6];
            for (n2 = 0; n2 < 6; ++n2) {
                nArray[n2] = -1;
            }
            for (n2 = 0; n2 < 3; ++n2) {
                if (dL2.var_x_arr_a[n3 + n2].Y != 0) break block0;
                nArray[n2] = dL2.var_x_arr_a[n3 + n2].Z;
            }
            if (!dL2.boolean_a(nArray) && !dL2.b(nArray)) continue;
            dL2.fy += 1;
            for (n2 = 0; n2 < 3; ++n2) {
                dL2.var_x_arr_a[n3 + n2].Y = (byte)dL2.fy;
            }
            n3 += 2;
        }
        for (int i2 = 0; i2 < 10; ++i2) {
            int n4;
            int[] nArray;
            dL dL4 = this;
            if (dL4.g(dL4.var_x_arr_a[i2].Y) || this.var_x_arr_a[i2].Y != 0 || this.var_x_arr_a[i2].Z == -1) continue;
            n2 = i2;
            dL2 = this;
            if (this.var_x_arr_a[i2].Y != 0 || this.var_x_arr_a[i2].Z == -1) continue;
            n3 = 0;
            int n5 = 0;
            if (i2 > 0 && this.var_x_arr_a[i2 - 1].Y != 0 && this.var_x_arr_a[i2 - 1].Z != -1) {
                nArray = new int[10];
                for (n4 = 0; n4 < 10; ++n4) {
                    if (dL2.var_x_arr_a[n4].Y == dL2.var_x_arr_a[n2 - 1].Y) {
                        nArray[n4] = dL2.var_x_arr_a[n4].Z;
                        n3 += nArray[n4] / 4 + 1;
                        continue;
                    }
                    nArray[n4] = -1;
                }
                int[] nArray2 = dL.int_arr_a(nArray);
                nArray = nArray2;
                nArray2[9] = dL2.var_x_arr_a[n2].Z;
                if (!dL2.boolean_a(nArray = dL.int_arr_a(nArray)) && !dL2.b(nArray)) {
                    n3 = 0;
                }
            }
            if (n2 < 9 && (n2 == 0 || n2 != 0 && dL2.var_x_arr_a[n2 + 1].Y != dL2.var_x_arr_a[n2 - 1].Y) && dL2.var_x_arr_a[n2 + 1].Y != 0 && dL2.var_x_arr_a[n2 + 1].Z != -1) {
                nArray = new int[10];
                for (n4 = 0; n4 < 10; ++n4) {
                    if (dL2.var_x_arr_a[n4].Y == dL2.var_x_arr_a[n2 + 1].Y) {
                        nArray[n4] = dL2.var_x_arr_a[n4].Z;
                        n5 += nArray[n4] / 4 + 1;
                        continue;
                    }
                    nArray[n4] = -1;
                }
                int[] nArray3 = dL.int_arr_a(nArray);
                nArray = nArray3;
                nArray3[9] = dL2.var_x_arr_a[n2].Z;
                if (!dL2.boolean_a(nArray = dL.int_arr_a(nArray)) && !dL2.b(nArray)) {
                    n5 = 0;
                }
            }
            if (n3 < n5) {
                dL2.var_x_arr_a[n2].Y = dL2.var_x_arr_a[n2 + 1].Y;
                continue;
            }
            if (n3 <= 0) continue;
            dL2.var_x_arr_a[n2].Y = dL2.var_x_arr_a[n2 - 1].Y;
        }
        if (this.fx + (this.fy - 3) == 3) {
            ((g)this).b = this.W;
        }
    }

    private void dv() {
        int n2;
        int n3 = -1;
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.var_x_b.Y != this.var_x_arr_b[n2].Y) continue;
            n3 = this.var_x_arr_b[n2].Z;
        }
        this.var_x_arr_a[this.at] = this.var_x_b;
        if (n3 != -1) {
            dL dL2 = this;
            if (!dL2.h(dL2.at)) {
                this.var_x_b = this.var_x_arr_a[this.at];
                dL dL3 = this;
                dL3.au(dL3.at);
                this.ds();
                return;
            }
            dL dL4 = this;
            dL4.au(dL4.at);
        }
        if (this.var_x_b.Y != 0 && (this.at > 0 && this.var_x_arr_a[this.at - 1].Y == this.var_x_b.Y || this.at < 9 && this.var_x_arr_a[this.at + 1].Y == this.var_x_b.Y)) {
            this.var_x_arr_a[this.at] = this.var_x_b;
            this.var_x_b = new x((byte)-1, true);
            return;
        }
        if (n3 != -1 && this.var_x_b.Y != 0) {
            if (n3 != -1) {
                this.fN = -1;
                if (this.fD != this.at) {
                    dL dL5 = this;
                    dL5.a(dL5.var_x_b, n3);
                    return;
                }
            }
        } else {
            int n4;
            if (this.at < 9) {
                for (n2 = 0; n2 < 3; ++n2) {
                    if (this.var_x_arr_b[n2].Y == 0 || this.var_x_arr_a[this.at + 1].Y != this.var_x_arr_b[n2].Y) continue;
                    int[] nArray = new int[10];
                    int n5 = 0;
                    for (int i2 = 0; i2 < 10; ++i2) {
                        if (this.var_x_arr_a[i2].Y == this.var_x_arr_b[n2].Y) {
                            nArray[i2] = this.var_x_arr_a[i2].Z;
                            continue;
                        }
                        nArray[i2] = -1;
                        if (n5 != 0) continue;
                        n5 = 1;
                        nArray[i2] = this.var_x_b.Z;
                    }
                    if (!this.b(nArray = dL.int_arr_a(nArray)) && !this.boolean_a(nArray)) {
                        this.ds();
                        return;
                    }
                    this.fN = this.var_x_b.Y;
                    this.var_x_b.Y = this.var_x_arr_b[n2].Y;
                    this.var_x_arr_a[this.at] = this.var_x_b;
                    if (this.fD != this.at) {
                        dL dL6 = this;
                        dL6.a(dL6.var_x_arr_b[n2], (int)this.var_x_arr_b[n2].Z);
                    }
                    return;
                }
            }
            dL dL7 = this;
            n2 = 0;
            while (true) {
                if (n2 >= 10) {
                    n4 = -1;
                    break;
                }
                if (dL7.var_x_arr_a[n2].Z == -1) {
                    n4 = n2;
                    break;
                }
                dL dL8 = dL7;
                if (dL8.g(dL8.var_x_arr_a[n2].Y)) {
                    n4 = n2;
                    break;
                }
                ++n2;
            }
            if (this.at >= n4 && n4 != -1) {
                this.ds();
                return;
            }
            this.var_x_arr_a[this.at] = this.var_x_b;
            this.var_x_b = new x((byte)-1, true);
            if (this.fD != this.at) {
                this.var_x_arr_a[this.at].Y = (byte)0;
                this.dx();
                this.dw();
            }
        }
    }

    @Override
    public final void void_b() {
        int n2;
        int n3;
        int n4;
        super.void_b();
        if (!s.var_boolean_u && !s.var_boolean_v) {
            this.ax();
            return;
        }
        if (s.var_boolean_u && s.var_boolean_u && this.var_x_arr_a != null) {
            for (int i2 = this.var_x_arr_a.length - 1; i2 >= 0; --i2) {
                if (this.var_x_arr_a[i2].c() != -1) continue;
                this.var_x_arr_a[i2].z = false;
            }
        }
        dL dL2 = this;
        if (this.var_boolean_r && (n4 = s.int_b(this.fA)) != -1) {
            n4 = s.d[n4];
            n3 = dL.j[n4].H;
            n4 = dL.j[n4].I;
            this.f_v.H += (n3 - this.f_v.H) / 2;
            this.f_v.I += (n4 - this.f_v.I) / 2;
            if (Math.abs(n3 - this.f_v.H) <= 1 && Math.abs(n4 - this.f_v.I) <= 1) {
                n3 = s.int_b(this.fA);
                this.var_x_arr_arr_a[n3][this.y[n3]] = new x((byte)this.fB, true);
                if (this.fA == GameMidlet.l.ag) {
                    for (n2 = 0; n2 < 10; ++n2) {
                        if (dL2.var_x_arr_a[n2].Z != dL2.fB) continue;
                        dL2.aw(n2);
                        break;
                    }
                    if (dL2.var_x_arr_a[dL2.at].Z == -1) {
                        dL2.at = dL2.j() - 1;
                    }
                }
                dL2.var_boolean_r = false;
                dL2.dy();
            }
            dL2.e(false);
        }
        if (this.aY) {
            n4 = this.var_h_u.H + this.fO * fJ;
            n3 = this.var_h_u.I;
            this.var_h_x.H += (n4 - this.var_h_x.H) / 2;
            this.var_h_x.I += (n3 - this.var_h_x.I) / 2;
            if (Math.abs((n4 - this.var_h_x.H) / 2) <= 1 && Math.abs((n3 - this.var_h_x.I) / 2) <= 1) {
                this.var_x_arr_a[this.fO] = this.c;
                if (dL.int_a(this.var_x_arr_arr_a[s.U]) == 3) {
                    if (GameMidlet.l.ag == this.as) {
                        this.dq();
                    }
                } else if (GameMidlet.l.ag == this.as) {
                    this.cfr_renamed_0();
                }
                if (!this.aW) {
                    this.dx();
                    this.dw();
                } else {
                    int n5;
                    n2 = this.var_x_arr_a[this.fO].Z;
                    dL dL3 = this;
                    int[] nArray = new int[6];
                    for (n5 = 0; n5 < 5; ++n5) {
                        nArray[n5] = -1;
                    }
                    n5 = 0;
                    for (int i3 = 0; i3 < 12; ++i3) {
                        if (dL3.var_int_arr_arr_e[s.U][i3] != -1) {
                            nArray[n5] = dL3.var_int_arr_arr_e[s.U][i3];
                            ++n5;
                            continue;
                        }
                        n5 = 0;
                        nArray[5] = n2;
                        dL.int_arr_a(nArray);
                        if (dL3.boolean_a(nArray) || dL3.b(nArray)) {
                            dL3.dt();
                            A.a().b(nArray);
                            break;
                        }
                        for (int i4 = 0; i4 < 6; ++i4) {
                            nArray[i4] = -1;
                        }
                    }
                }
                this.fO = 0;
                this.aY = false;
                this.var_h_x = new h(fd.ib, fd.ic, 3);
                this.e(false);
            }
        }
        if (this.aZ) {
            n4 = s.int_b(this.as);
            n3 = (s.var_h_arr_b[s.d[n4]].H - this.d.H) / 2;
            n4 = (s.var_h_arr_b[s.d[n4]].I - this.d.I) / 2;
            this.d.H += n3;
            this.d.I += n4;
            if (Math.abs(n3) <= 1 && Math.abs(n4) <= 1) {
                this.aZ = false;
            }
        }
        dL2 = this;
        s.var_long_b = (int)((long)fd.p() - s.c);
        if ((long)s.av - s.var_long_b >= 0L) {
            return;
        }
        if (((g)this).b == this.U && ((g)this).c == this.V) {
            this.dA();
            this.dp();
            return;
        }
        if (((g)this).b != s.k) {
            if (((g)this).b == this.W) {
                this.ds();
                this.W.aT();
            }
            return;
        }
        n4 = 0;
        for (n3 = 1; n3 < 10; ++n3) {
            if (dL2.var_x_arr_a[n3].Y != 0 || dL2.var_x_arr_a[n3].Z <= dL2.var_x_arr_a[n4].Z) continue;
            n4 = n3;
        }
        dL2.ds();
        A.a().i(dL2.var_x_arr_a[n4].Z);
    }

    private void dm() {
        this.var_h_u = new h();
        this.w = new h();
        this.var_h_u.H = fd.ib - 27;
        this.var_h_u.I = fd.aF - fd.fp;
        if (fd.var_int_C < 200) {
            this.var_h_u.I += 10;
        }
        this.w.H = this.var_h_u.H - 24;
        this.w.I = this.var_h_u.I - s.az / 2 - 4;
        fd.var_dq_a.bX();
    }

    public final void a(boolean bl2, byte by2) {
        int n2;
        if ((n2 = s.int_b(this.as)) != -1) {
            if (this.as == GameMidlet.l.ag) {
                this.dt();
            }
            if (bl2) {
                int n3;
                int n4;
                if (GameMidlet.l.ag == this.as) {
                    for (n4 = 0; n4 < 10 && this.var_x_arr_a[n4].Z != -1; ++n4) {
                        if (by2 != this.var_x_arr_a[n4].Z) continue;
                        this.au(n4);
                        break;
                    }
                    this.e(false);
                }
                n4 = 0;
                int[] nArray = new int[6];
                for (n3 = 0; n3 < 6; ++n3) {
                    nArray[n3] = -1;
                }
                for (n3 = 0; n3 < this.var_int_arr_arr_e[n2].length; ++n3) {
                    int n5;
                    if (this.var_int_arr_arr_e[n2][n3] != -1) {
                        nArray[n4] = this.var_int_arr_arr_e[n2][n3];
                        ++n4;
                        continue;
                    }
                    n4 = 0;
                    nArray[5] = by2;
                    dL.int_arr_a(nArray);
                    if (this.boolean_a(nArray) || this.b(nArray)) {
                        for (n5 = 11; n5 > n3; --n5) {
                            if (n5 - 1 < 0) continue;
                            int[] nArray2 = this.var_int_arr_arr_e[n2];
                            nArray2[n5] = nArray2[n5 - 1];
                        }
                        this.var_int_arr_arr_e[n2][n3] = by2;
                    }
                    for (n5 = 0; n5 < 6; ++n5) {
                        nArray[n5] = -1;
                    }
                }
            }
        }
    }

    private static int[] int_arr_a(int[] nArray) {
        for (int i2 = 0; i2 < nArray.length - 1; ++i2) {
            for (int i3 = i2 + 1; i3 < nArray.length; ++i3) {
                int n2;
                if (nArray[i3] == -1 || (n2 = nArray[i2]) <= nArray[i3] && n2 != -1) continue;
                nArray[i2] = nArray[i3];
                nArray[i3] = n2;
            }
        }
        return nArray;
    }

    private void cfr_renamed_0() {
        ((g)this).b = s.k;
        ((g)this).c = null;
    }

    private void dp() {
        ((g)this).b = null;
        ((g)this).c = null;
    }

    private void dy() {
        for (int i2 = 0; i2 < this.q.length; ++i2) {
            this.q[i2] = -1;
        }
    }

    @Override
    public final void d(Graphics graphics) {
        int n2 = g.D;
        if (s.var_boolean_u || s.var_boolean_v) {
            n2 = 1;
        }
        for (int i2 = 0; i2 < s.aB; ++i2) {
            i i3 = (i)s.vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            if (i3.ag != GameMidlet.l.ag || !s.var_boolean_u) {
                i3.a(graphics, i3.H * n2, ((dE)i3).I * n2, false);
            }
            i3.a(graphics, i3.H * n2, ((dE)i3).I * n2);
            s.a(graphics, i3.H * n2, (((dE)i3).I - 50) * n2 - 10 * (n2 - 1), 3, i3);
        }
    }

    private void dr() {
        ((g)this).b = s.j;
        ((g)this).c = null;
    }

    private void aw(int n2) {
        for (int i2 = n2; i2 < 9; ++i2) {
            this.var_x_arr_a[i2] = this.var_x_arr_a[i2 + 1];
        }
        this.au(9);
        this.q[n2] = -1;
    }

    @Override
    public final void a(byte by2, byte by3, int n2, int n3, Vector vector) {
        super.a(by2, by3, n2, n3, vector);
        GameMidlet.l.var_boolean_g = false;
        s.aw = 0;
    }

    private boolean b(int[] nArray) {
        nArray = dL.int_arr_a(nArray);
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length - 1 && nArray[i2 + 1] != -1; ++i2) {
            if (nArray[i2] / 4 - nArray[i2 + 1] / 4 == 0 && nArray[i2] - nArray[i2 + 1] != 0) {
                ++n2;
                continue;
            }
            return false;
        }
        if (n2 > 1) {
            return true;
        }
        return false;
    }

    private static x[] x_arr_a(x[] xArray) {
        for (int i2 = 0; i2 < xArray.length - 1; ++i2) {
            for (int i3 = i2 + 1; i3 < xArray.length; ++i3) {
                if (xArray[i3].Z == -1) continue;
                x x2 = xArray[i2];
                if (x2.Z <= xArray[i3].Z && x2.Z != -1) continue;
                xArray[i2] = xArray[i3];
                xArray[i3] = x2;
            }
        }
        return xArray;
    }

    private void h() {
        int n2;
        for (n2 = 0; n2 < 10; ++n2) {
            this.var_x_arr_a[n2] = new x((byte)-1, true);
            this.q[n2] = -1;
            if (n2 >= 3) continue;
            this.var_x_arr_b[n2] = new x((byte)-1, true);
        }
        this.var_x_arr_arr_a = new x[4][4];
        this.at = 0;
        this.fB = -1;
        this.f_v = new h();
        this.f_v.H = this.var_h_u.H;
        this.f_v.I = this.var_h_u.I;
        this.var_boolean_r = false;
        for (n2 = 0; n2 < 4; ++n2) {
            int n3;
            for (n3 = 0; n3 < 4; ++n3) {
                if (n3 >= 3) continue;
                this.f[n2][n3] = -1;
            }
            for (n3 = 0; n3 < 12; ++n3) {
                this.var_int_arr_arr_e[n2][n3] = -1;
                if (n3 >= 11) continue;
                this.f_g[n2][n3] = -1;
            }
            this.t[n2] = -1;
            this.p[n2] = 0;
            this.var_int_arr_r[n2] = 0;
            this.f_s[n2] = 0;
            this.var_byte_arr_x[n2] = 0;
            this.y[n2] = 0;
        }
        this.fx = 0;
        this.fy = 3;
        this.fz = 0;
        this.var_x_b = new x((byte)-1, true);
        this.fD = -1;
        this.fF = 1;
        this.aU = false;
        this.fE = -1;
        this.aV = false;
        this.aW = false;
        this.fN = -2;
        this.aX = false;
        this.fC = -1;
        this.aY = false;
        this.aZ = false;
        this.var_h_x = new h(fd.ib, fd.ic, 3);
        this.c = new x((byte)-1, true);
        this.d = new x((byte)-1, true);
    }

    private void C(Graphics graphics) {
        for (int i2 = 0; i2 < 4; ++i2) {
            int n2;
            i i3 = (i)s.vec_s.elementAt(i2);
            if (i3.ag == -1 || fd.var_int_C < 160 && i3.ag != this.as || i2 == (n2 = s.int_b(this.as)) && (fd.ia % 20 <= 5 || i2 != n2) && !this.aU) continue;
            fd.var_fc_g.a(graphics, i3.int_b() + " " + et.java_lang_String_e(), dL.i[s.d[i2]].H, dL.i[s.d[i2]].I, dL.i[s.d[i2]].J);
        }
    }

    private boolean h(int n2) {
        int n3;
        int n4;
        int n5 = -1;
        for (n4 = 0; n4 < 3; ++n4) {
            if (this.var_x_arr_b[n4].Y == 0 || this.var_x_arr_b[n4].Y != this.var_x_arr_a[n2].Y) continue;
            n5 = n4;
            break;
        }
        if (n5 == -1) {
            if (this.var_x_arr_a[n2].Y != 0) {
                int[] nArray = new int[10];
                for (n4 = 0; n4 < 10; ++n4) {
                    nArray[n4] = this.var_x_arr_a[n4].Y == this.var_x_arr_a[n2].Y && this.q[n4] == -1 && n4 != n2 ? (int)this.var_x_arr_a[n4].Z : -1;
                }
                if (!this.boolean_a(nArray = dL.int_arr_a(nArray)) && !this.b(nArray)) {
                    for (n4 = 0; n4 < 10; ++n4) {
                        if (n4 == n2 || this.var_x_arr_a[n4].Y != this.var_x_arr_a[n2].Y) continue;
                        this.var_x_arr_a[n4].Y = (byte)0;
                    }
                    this.var_x_arr_a[n2].Y = (byte)0;
                }
            }
            return true;
        }
        int[] nArray = new int[10];
        for (n4 = 0; n4 < 10; ++n4) {
            nArray[n4] = this.var_x_arr_a[n4].Y == this.var_x_arr_b[n5].Y && this.q[n4] == -1 && n4 != n2 ? (int)this.var_x_arr_a[n4].Z : -1;
        }
        nArray = dL.int_arr_a(nArray);
        n4 = -1;
        n2 = 0;
        for (n3 = 0; n3 < 10; ++n3) {
            if (nArray[n3] != this.var_x_arr_b[n5].Z) continue;
            n4 = n3;
        }
        for (n3 = 0; n3 < 9 && nArray[n3 + 1] != -1 && (nArray[n3 + 1] / 4 == nArray[n3] / 4 || nArray[n3 + 1] / 4 - nArray[n3] / 4 == 1 && nArray[n3] % 4 == nArray[n3 + 1] % 4); ++n3) {
            n2 = n3 + 1;
        }
        if (n4 > n2 && n2 > 1) {
            return false;
        }
        if (n2 > 1) {
            for (n3 = n2 + 1; n3 < 10; ++n3) {
                for (n5 = 0; n5 < 10; ++n5) {
                    if (nArray[n3] != this.var_x_arr_a[n5].Z) continue;
                    this.var_x_arr_a[n5].Y = (byte)0;
                }
            }
            return true;
        }
        int[] nArray2 = new int[3];
        for (n5 = 0; n5 < 3; ++n5) {
            nArray2[n5] = -1;
        }
        for (n5 = 0; n5 <= n2; ++n5) {
            nArray2[n5] = nArray[n5];
            nArray[n5] = -1;
        }
        if (!this.boolean_a(nArray = dL.int_arr_a(nArray)) && !this.b(nArray)) {
            return false;
        }
        for (n5 = 0; n5 < 3; ++n5) {
            for (n2 = 0; n2 < 10; ++n2) {
                if (nArray2[n5] != this.var_x_arr_a[n2].Z) continue;
                this.var_x_arr_a[n2].Y = (byte)0;
            }
        }
        return true;
    }

    private boolean boolean_a(int[] nArray) {
        nArray = dL.int_arr_a(nArray);
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length - 1 && nArray[i2 + 1] != -1; ++i2) {
            if (nArray[i2] - nArray[i2 + 1] != 0 && nArray[i2 + 1] / 4 - nArray[i2] / 4 == 1 && nArray[i2] % 4 - nArray[i2 + 1] % 4 == 0) {
                ++n2;
                continue;
            }
            return false;
        }
        if (n2 > 1) {
            return true;
        }
        return false;
    }

    public final void a(int[] nArray, int[][] nArray2) {
        int n2;
        this.dt();
        int n3 = 1000;
        for (n2 = 0; n2 < 4; ++n2) {
            if (nArray[n2] >= 0 && nArray[n2] < n3) {
                n3 = nArray[n2];
                this.fE = n2;
            }
            this.t[n2] = nArray[n2];
        }
        this.f_g = nArray2;
        for (n2 = 0; n2 < 4; ++n2) {
            this.var_byte_arr_x[n2] = (byte)dL.int_a(nArray2[n2]);
        }
        this.aU = true;
        this.dr();
        for (n2 = 0; n2 < 4; ++n2) {
            i i2 = (i)s.vec_s.elementAt(n2);
            if (i2 == null || i2.ag == -1 || this.t[n2] == -1) continue;
            if (this.t[n2] == -2) {
                s.a(i2.ag, et.eb);
            } else if (n2 == this.fE) {
                s.a(i2.ag, et.bO);
            } else {
                s.a(i2.ag, et.bP);
            }
            i2.var_boolean_g = false;
        }
        GameMidlet.l.var_boolean_g = false;
        this.e(false);
    }

    private void au(int n2) {
        this.var_x_arr_a[n2] = new x((byte)-1, true);
    }

    @Override
    public final void aw() {
        this.aU = false;
        this.at();
        super.aw();
    }

    @Override
    public final void b(Graphics graphics) {
        long l2;
        super.b(graphics);
        this.d(graphics);
        if (s.var_boolean_u && !s.w && (l2 = (long)s.av - s.var_long_b) > 0L && i != null && i[0] != null) {
            fd.var_fc_e.a(graphics, String.valueOf(l2), fd.ib, dL.i[0].I + g.m + 10, 2);
        }
        if (s.var_boolean_u) {
            this.C(graphics);
            this.D(graphics);
            if (this.aY) {
                this.c.H = this.var_h_x.H;
                this.c.I = this.var_h_x.I;
                if (fd.var_int_C > 176) {
                    this.c.j(graphics);
                } else {
                    this.c.a(graphics, false);
                }
            }
            if (this.aZ) {
                if (fd.var_int_C > 176) {
                    this.d.j(graphics);
                } else {
                    this.d.a(graphics, false);
                }
            }
            if (this.var_boolean_r) {
                x x2 = new x((byte)this.fB, true);
                new x((byte)this.fB, true).H = this.f_v.H;
                x2.I = this.f_v.I;
                if (fd.var_int_C > 176) {
                    x2.j(graphics);
                } else {
                    x2.a(graphics, false);
                }
            }
            if (fd.ii == 0 && this.at != -1 && !s.var_boolean_v && !this.aU) {
                if (this.aD == 4) {
                    this.w.I += 2;
                }
                if (this.aD == 8) {
                    this.w.I -= 2;
                    this.aD = 0;
                }
                this.aD += 1;
                int n2 = 0;
                if (this.q[this.at] == 0) {
                    n2 = 10 * (fd.ii + 1);
                }
                if (this.var_x_b.Z != -1) {
                    n2 = -10;
                }
                if (this.var_x_arr_a[this.at] != null) {
                    dx.a().var_aT_x.a(0, this.fL - s.ay / 2 + this.at * fJ + dx.a().var_aT_x.cW / 2, this.var_h_u.I - s.az / 2 - 4 - n2, 0, 33, graphics);
                }
            }
            if (!this.aU) {
                int n3 = s.int_b(this.fC);
                graphics.drawImage(s.var_javax_microedition_lcdui_Image_h, dL.i[s.d[n3]].H, dL.i[s.d[n3]].I - 8, 3);
            }
        }
        s.e(graphics);
    }

    private void dA() {
        this.dt();
        this.ds();
        this.dp();
        s.ar();
        A.a().aM();
    }

    public static dL a() {
        if (var_dL_a == null) {
            var_dL_a = new dL();
        }
        return var_dL_a;
    }

    private void a(int n2, int n3, int n4, Graphics graphics) {
        int n5 = 0;
        switch (n2) {
            case 1: 
            case 4: {
                n5 = this.fG;
                break;
            }
            case 2: 
            case 5: {
                n5 = this.fH;
                break;
            }
            case 3: 
            case 6: {
                n5 = this.fI;
            }
        }
        graphics.setColor(n5);
        graphics.fillRect(n3 - s.ay / 2 + 2, n4 - s.az / 2 + 22, 7, 2);
    }

    private void du() {
        for (int i2 = 0; i2 < 3; ++i2) {
            if (this.var_x_arr_b[i2].Z != this.var_x_arr_a[this.at].Z || this.var_x_arr_b[i2].Z == -1) continue;
            return;
        }
        if (this.fF < 2) {
            this.fF += 1;
        }
        if (this.fF > 0 && this.var_x_b.Z != -1) {
            this.dv();
        }
        if (this.fF == 2) {
            this.q[this.at] = 0;
        }
    }

    private static int int_a(x[] xArray) {
        for (int i2 = 0; i2 < xArray.length; ++i2) {
            if (xArray[i2] != null) continue;
            return i2;
        }
        return -1;
    }

    public final void L(int n2, int n3) {
        if (s.int_b(n2) != -1) {
            this.fC = n3;
            if (n2 == GameMidlet.l.ag && this.as != n2) {
                this.dn();
                this.e(false);
            }
            this.as = n2;
            s.c = fd.p();
        }
    }

    private void a(x x2, int n2) {
        int n3;
        int n4;
        this.dt();
        this.aX = true;
        int[] nArray = new int[5];
        for (int i2 = 0; i2 < 5; ++i2) {
            nArray[i2] = -1;
        }
        int[] nArray2 = new int[6];
        for (n4 = 0; n4 < 6; ++n4) {
            nArray2[n4] = -1;
        }
        n4 = 0;
        for (n3 = 0; n3 < 10; ++n3) {
            if (this.var_x_arr_a[n3].Y != x2.Y) continue;
            nArray2[n4] = this.var_x_arr_a[n3].Z;
            ++n4;
        }
        if (nArray2[5] != -1) {
            dL.int_arr_a(nArray2);
            n3 = 0;
            for (n4 = 0; n4 < nArray2.length; ++n4) {
                if (nArray2[n4] != n2) continue;
                n3 = n4;
            }
            n4 = 0;
            if (n3 < 3) {
                for (int i3 = 0; i3 < nArray2.length; ++i3) {
                    if (i3 > 2) {
                        for (n3 = 0; n3 < 10; ++n3) {
                            if (nArray2[i3] != this.var_x_arr_a[n3].Z) continue;
                            this.var_x_arr_a[n3].Y = (byte)0;
                        }
                        continue;
                    }
                    nArray[n4] = nArray2[i3];
                    ++n4;
                    for (n3 = 0; n3 < 10; ++n3) {
                        if (nArray2[i3] != this.var_x_arr_a[n3].Z) continue;
                        x x3 = this.var_x_arr_a[n3];
                        this.aw(n3);
                        this.var_x_arr_a[this.j()] = x3;
                    }
                }
            } else {
                for (int i4 = 0; i4 < nArray2.length; ++i4) {
                    if (i4 < 3) {
                        for (n3 = 0; n3 < 10; ++n3) {
                            if (nArray2[i4] != this.var_x_arr_a[n3].Z) continue;
                            this.var_x_arr_a[n3].Y = (byte)0;
                        }
                        continue;
                    }
                    nArray[n4] = nArray2[i4];
                    ++n4;
                    for (n3 = 0; n3 < 10; ++n3) {
                        if (nArray2[i4] != this.var_x_arr_a[n3].Z) continue;
                        x x4 = this.var_x_arr_a[n3];
                        this.aw(n3);
                        this.var_x_arr_a[this.j()] = x4;
                    }
                }
            }
        } else {
            n3 = 0;
            for (n4 = 0; n4 < 10; ++n4) {
                if (this.var_x_arr_a[n4].Y != x2.Y) continue;
                nArray[n3] = this.var_x_arr_a[n4].Z;
                ++n3;
            }
        }
        dL.int_arr_a(nArray);
        A.a().a(nArray, n2);
    }

    @Override
    public final void p() {
        super.p();
        if (!this.aX && !s.var_boolean_v && s.var_boolean_u && ((g)this).b != s.m && !this.var_boolean_r) {
            int n2;
            int n3 = this.j();
            if (n3 == -1) {
                n3 = 10;
            }
            if (fd.aj && this.var_x_b.Z != -1) {
                fd.aj = false;
                this.J = true;
            }
            if (fd.aj && fd.a(this.fL - s.ay / 2, this.var_h_u.I - s.az / 2 - 20, n3 * fJ, s.az)) {
                fd.aj = false;
                if (this.var_x_b.Z != -1) {
                    this.du();
                    this.J = false;
                    return;
                }
                n3 = this.j();
                n3 = n3 == -1 ? 9 : --n3;
                n2 = (fd.hX - (this.fL - s.ay / 2)) / fJ;
                this.J = true;
                if (n2 <= n3) {
                    this.at = n2;
                }
            }
            if (this.J) {
                n3 = fd.int_q();
                n2 = fd.int_r();
                if (fd.bI) {
                    int n4 = (fd.hX - (this.fL - s.ay / 2)) / fJ;
                    if (this.fM != 2 && n2 > 10) {
                        fd.var_boolean_arr_g[2] = true;
                        if (this.q[this.at] != -1) {
                            this.fM = 1;
                        }
                    } else if (this.fM != 2 && n2 < -10) {
                        if (this.fM == 1) {
                            this.J = false;
                            this.fM = 0;
                            fd.var_boolean_arr_g[8] = true;
                        }
                    } else if (v.h(n3) > 10) {
                        int n5;
                        if (this.fM != 2) {
                            for (n5 = 0; n5 < 3; ++n5) {
                                if (this.var_x_arr_b[n5].Z != this.var_x_arr_a[this.at].Z) continue;
                                return;
                            }
                            this.var_x_b = this.var_x_arr_a[this.at];
                            dL dL2 = this;
                            dL2.au(dL2.at);
                            this.fD = this.at;
                        }
                        this.fM = 2;
                        if (this.at - n4 > 0) {
                            if (this.var_x_b.Z != -1 && n4 >= 0) {
                                this.var_x_arr_a[this.at] = this.var_x_arr_a[n4];
                                this.au(n4);
                                this.at = n4;
                            }
                        } else {
                            n5 = this.j();
                            n5 = n5 == -1 ? 9 : --n5;
                            if (this.var_x_b.Z != -1 && n4 <= n5) {
                                this.var_x_arr_a[this.at] = this.var_x_arr_a[n4];
                                this.au(n4);
                                this.at = n4;
                            }
                        }
                    }
                    this.e(true);
                }
                if (fd.bJ) {
                    if (this.var_x_b.Z != -1) {
                        this.dt();
                    } else if (v.h(n3) <= 10 && v.h(n2) <= 10) {
                        if (this.fF == 1) {
                            this.fF = 2;
                            this.q[this.at] = -1;
                        } else if (this.fF == 2) {
                            this.fF = 1;
                            this.q[this.at] = 0;
                        }
                    }
                    this.e(false);
                }
            }
            if (fd.k(2)) {
                this.du();
            } else {
                if (fd.k(8)) {
                    if (this.fF > 0) {
                        this.fF -= 1;
                    }
                    if (this.fF < 2) {
                        this.q[this.at] = -1;
                    }
                    if (this.fF == 0 && this.var_x_b.Z == -1) {
                        for (n3 = 0; n3 < 3; ++n3) {
                            if (this.var_x_arr_b[n3].Z != this.var_x_arr_a[this.at].Z) continue;
                            return;
                        }
                        this.var_x_b = this.var_x_arr_a[this.at];
                        dL dL3 = this;
                        dL3.au(dL3.at);
                        this.fD = this.at;
                    }
                    this.e(false);
                    return;
                }
                if (fd.k(4)) {
                    n3 = this.j();
                    n3 = n3 == -1 ? 9 : --n3;
                    if (this.var_x_b.Z != -1) {
                        if (this.at > 0) {
                            this.var_x_arr_a[this.at] = this.var_x_arr_a[this.at - 1];
                            dL dL4 = this;
                            dL4.au(dL4.at - 1);
                        } else {
                            this.aw(0);
                        }
                    }
                    this.at = this.at > 0 ? (this.at -= 1) : n3;
                    this.e(false);
                    return;
                }
                if (!fd.k(6)) {
                    return;
                }
                n3 = this.j();
                n3 = n3 == -1 ? 9 : --n3;
                if (this.var_x_b.Z != -1) {
                    if (this.at < n3) {
                        this.var_x_arr_a[this.at] = this.var_x_arr_a[this.at + 1];
                        dL dL5 = this;
                        dL5.au(dL5.at + 1);
                    } else {
                        this.av(0);
                    }
                }
                this.at = this.at < n3 ? (this.at += 1) : 0;
            }
            this.e(false);
        }
    }

    public final void a(int n2, int n3, int n4, byte by2) {
        if (n4 == -1) {
            this.cfr_renamed_0();
            fd.w(et.bX);
            return;
        }
        if (n2 == GameMidlet.l.ag) {
            this.dt();
        }
        this.dp();
        s.c = fd.p();
        int n5 = s.int_b(n3);
        if (n5 != -1) {
            this.f_v.H = s.var_h_arr_b[s.d[n5]].H;
            if (n3 == GameMidlet.l.ag) {
                this.f_v.H = this.var_h_u.H + this.at * fJ;
            }
            if (n2 == GameMidlet.l.ag) {
                if (dL.int_a(this.var_x_arr_arr_a[s.U]) != -1 && dL.int_a(this.var_x_arr_arr_a[s.U]) <= 3) {
                    this.dn();
                }
                this.dx();
                this.dw();
            }
            this.f_v.I = s.var_h_arr_b[s.d[n5]].I;
            this.fB = n4;
            this.as = n2;
            this.fA = n3;
            this.y[n5] = by2;
            this.var_boolean_r = true;
            int n6 = n5;
            this.p[n6] = this.p[n6] + 1;
        }
    }
}

