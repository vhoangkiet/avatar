package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class eb
extends dF {
    private boolean bi;
    public static boolean bf;
    private boolean[] f_f;
    private static dF var_dF_a;
    private static int gl;
    private int bb;
    public static String m;
    private static String U;
    private static String[] n;
    private static int ge;
    public static int gf;
    public static int ct;
    private int eM;
    public static int H;
    private static boolean bh;
    private static int gg;
    public static int f_fd;
    public boolean be;
    private int gp;
    public static eb var_eb_a;
    private Vector aj;
    private static int cr;
    private int gn = 0;
    public static boolean bd;
    public static int aF;
    private static Vector av;
    private int gr;
    private static int gk;
    private static int gj;
    public static boolean bg;
    private static int gi;
    private static int aZ;
    private int gq;
    public static int gm;
    public Vector[] b;
    private static int ca;
    public static int gh;
    private static int go;
    public static int dO;
    private int am;
    public static int C;
    private String[] o;
    private G[] var_G_arr_a;

    public eb() {
        this.be = false;
        this.bi = false;
        this.bb = 0;
        this.gr = 80 * g.D;
        cr = g.f_j;
        aF = 30 * g.D;
        if (fd.var_int_C < 150) {
            aF = 24;
        }
        if (fd.ii == 1) {
            aF = 35;
        }
        eb.U();
        this.o();
        aZ = 25 * (2 - g.D) + 40 * (fd.ii + 1) + 10 * (g.D - 1);
    }

    static {
        ca = 5;
        ct = 5;
        gh = 5;
        gi = 3;
        gj = 0;
        dO = 0;
        bd = false;
        gl = 0;
        gm = 0;
        av = new Vector();
        bf = false;
        bg = false;
        bh = false;
        go = 0;
        U = "";
    }

    @Override
    public final void p() {
        if (bd) {
            if (fd.k(4)) {
                this.aD(-1);
                this.gp = 5;
            } else if (fd.k(6)) {
                this.aD(1);
                this.gq = 5;
            }
            if (fd.a(0, 0, fd.var_int_C, fd.aF - fd.fp)) {
                fd.aj = false;
            }
            if (fd.bJ) {
                int n2 = dO % ca * aF;
                int n3 = (dO / ca + 1) * aF;
                if (n2 + aF / 2 - go / 2 + ge + 5 < 0) {
                    n2 = -aF / 2 + go / 2 - ge - 5;
                } else if (n2 + aF / 2 - go / 2 + go > fd.var_int_C) {
                    n2 = fd.var_int_C - go - aF / 2 + go / 2;
                }
                n2 += ge;
                n3 += H + dM.bj + g.f_E;
                int n4 = (aZ - (g.f_E << 1)) / 4;
                n3 += g.f_E + 8;
                n2 = n2 + aF / 2 - 35 * (fd.ii + 1) / 2 - 2 - 10 - 10 * g.D;
                n3 = n3 + n4 / 2 + n4 + g.f_l / 2;
                if (fd.a(n2, n3 - 15 * g.D - 5, 20 + 20 * g.D, 30 * g.D)) {
                    this.aD(-1);
                    this.gp = 5;
                } else if (fd.a(n2 + 35 * (fd.ii + 1), n3 - 15 * g.D - 5, 20 + 20 * g.D, 30 * g.D)) {
                    this.aD(1);
                    this.gq = 5;
                } else if (fd.a(n2 + 20 + 20 * g.D, n3 - 15 * g.D - 5, n2 + 35 * (fd.ii + 1) - (n2 + 20 + 20 * g.D), 30 * g.D)) {
                    ((g)this).b.aT();
                }
            }
            if (this.gp > 0) {
                this.gp -= 1;
            }
            if (this.gq > 0) {
                this.gq -= 1;
            }
        } else {
            int n5;
            eb eb2 = this;
            if (fd.k(6)) {
                if (dO % ca != ca - 1 && ca != 1 && !bh) {
                    dO += 1;
                } else {
                    this.aE(1);
                }
                fd.var_w_a.u(dO);
                this.dF();
            } else if (fd.k(4)) {
                if (dO % ca != 0 && ca != 1 && !bh) {
                    dO -= 1;
                } else {
                    this.aE(-1);
                }
                fd.var_w_a.u(dO);
                this.dF();
            } else if (fd.k(2)) {
                if (this.b[f_fd] != null && this.b[f_fd].size() > 0 && !bh) {
                    if (dO / ca > 0) {
                        dO -= ca;
                    } else {
                        for (n5 = 0; n5 < eb2.b.length; ++n5) {
                            if (n5 == f_fd) continue;
                            dM.a().M(4, n5);
                        }
                        bh = true;
                    }
                }
                fd.var_w_a.u(dO);
                eb2.dF();
                fq.a("l\u00ean", dO, ca, ct, gg);
            } else if (fd.k(8)) {
                if (bh) {
                    bh = false;
                    for (n5 = 0; n5 < eb2.b.length; ++n5) {
                        if (n5 == f_fd) continue;
                        dM.a().M(0, n5);
                    }
                } else if (ca > 1 && dO / ca + 1 < gg) {
                    dO += ca;
                }
                fd.var_w_a.u(dO);
                eb2.dF();
                fq.a("xu\u1ed1ng", dO, ca, ct, gg);
            }
            if (fd.aj && (n5 = dM.a().k()) != 0) {
                eb2.aE(n5);
                fd.aj = false;
            }
        }
        super.p();
    }

    public static int l() {
        return gl;
    }

    public static void dG() {
        bf = false;
        av.removeAllElements();
        if (bd) {
            eb.t();
        }
    }

    public static int b(String string) {
        return eb.a(av, string);
    }

    @Override
    public final void a(int n2, boolean bl2) {
        if (!bd) {
            if (dO == n2 && ((g)this).b != null && !bl2) {
                ((g)this).b.aT();
            }
            dO = n2;
            this.dF();
        }
    }

    public final void a(String[] stringArray, Vector[] vectorArray, Vector vector) {
        int n2 = f_fd;
        f_fd = app.eb.a(fd.var_dF_e == this, n, stringArray) && n2 < vectorArray.length ? n2 : 0;
        this.b = vectorArray;
        this.var_G_arr_a = new G[vectorArray.length];
        this.f_f = new boolean[vectorArray.length];
        this.o = new String[vectorArray.length];
        this.aj = vector;
        n = stringArray;
        System.out.println("addElement: " + this.b.length);
        this.am = this.b.length;
        bd = false;
        dM.a().a(n[f_fd], C, gf, this.am);
        this.dD();
    }

    public static void U() {
        int[] nArray = eb.a(fd.var_int_C, fd.aF, dF.fp, aF);
        gh = nArray[0];
        gi = nArray[1];
        gj = (gi - 3) * 45;
        C = aF * gh + 11 + g.f_E + 2;
        gf = aF * 6 + 10 + g.f_E + gj;
        ge = fd.ib - aF * gh / 2;
        H = Math.max((fd.aF - dF.fp) / 2 - gf / 2, 10);
    }

    @Override
    public final void i() {
        if (bd) {
            bd = false;
            return;
        }
        fd.var_w_a.var_boolean_z = false;
        this.be = false;
        var_dF_a.S();
        if (fd.bQ) {
            if (dk.dR == 25 && eB.hJ != 0) {
                fd.var_eB_b = new eB();
                if (eB.hJ == 2) {
                    eB.hJ = 3;
                }
                fd.var_eB_b.d(dp.g);
                ((n)GameMidlet.l).N = app.n.M;
                return;
            }
            if (dk.dR == 57) {
                fd.var_eB_b = new eB();
                fd.var_eB_b.e(dp.g);
            }
        }
    }

    public static int a(Vector vector, String string) {
        for (int i2 = 0; string != null && vector != null && i2 < vector.size(); ++i2) {
            if (!string.equals(((er)vector.elementAt((int)i2)).O)) continue;
            return i2;
        }
        return -1;
    }

    public final void dF() {
        if (this.b[f_fd] != null && dO < this.b[f_fd].size()) {
            ((g)this).b = (G)this.b[f_fd].elementAt(dO);
        } else if (this.aj != null && f_fd < this.aj.size()) {
            G g2 = (G)this.aj.elementAt(f_fd);
            if (g2 != null) {
                ((g)this).b = g2;
            }
        } else {
            ((g)this).b = null;
        }
        bf = true;
        this.gn = fd.p();
    }

    public static void ch() {
        bd = true;
        eb.t();
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i();
                return;
            }
            case 1: {
                if (dO < this.b[f_fd].size()) {
                    ((G)this.b[eb.f_fd].elementAt((int)eb.dO)).var_be_a.aT();
                    this.dF();
                }
                return;
            }
            default: {
                return;
            }
            case 7: {
                aJ.aJ_a().r(n3, 0);
                return;
            }
            case 8: {
                if (n3 >= aG.A.size()) break;
                d d2 = (d)aG.A.elementAt(n3);
                aJ.aJ_a().a(d2);
                return;
            }
            case 9: {
                if (n3 >= aG.B.size()) break;
                aH aH2 = (aH)aG.B.elementAt(n3);
                aJ.aJ_a().r(aH2.V, 4);
                return;
            }
            case 10: {
                if (n3 >= aJ.G.size()) break;
                df df2 = (df)aJ.G.elementAt(n3);
                aJ.aJ_a().c((int)df2.V, df2.var_java_lang_String_a);
                return;
            }
            case 11: {
                if (n3 >= aJ.F.size()) break;
                aH aH3 = aJ.aH_a(((df)aJ.F.elementAt((int)n3)).V);
                aJ.aJ_a().c((int)aH3.V, aH3.b);
                return;
            }
            case 12: 
            case 13: {
                return;
            }
            case 15: {
                byte[] byArray = new byte[2];
                byArray[0] = 0;
                byArray[1] = 102;
                byte[] byArray2 = byArray;
                if (n3 != 0 || dk.aT == -1) {
                    dp.a();
                    dp.am(byArray2[n3]);
                }
                eb.a().i();
            }
        }
    }

    private void aD(int n2) {
        if ((gl += n2) < 0) {
            gl = 99;
        }
        if (gl > 99) {
            gl = 0;
        }
        this.dF();
        eb.t();
    }

    public static boolean a(boolean bl2, String[] stringArray, String[] stringArray2) {
        if (!bl2 || stringArray == null || stringArray2 == null || stringArray.length != stringArray2.length) {
            return false;
        }
        for (int i2 = 0; i2 < stringArray2.length; ++i2) {
            if (!(stringArray[i2] == null ? stringArray2[i2] != null : !stringArray[i2].equals(stringArray2[i2]))) continue;
            return false;
        }
        return true;
    }

    public final void dD() {
        int n2 = dO;
        gk = 0;
        if (bg || this.f_f[f_fd]) {
            gk = g.f_j;
        }
        if (this.b[f_fd] != null) {
            gg = this.b[f_fd].size() / gh;
            ct = gi;
            if (this.b[f_fd].size() % gh != 0) {
                gg += 1;
            }
            if (gg < ct) {
                gg = ct;
            }
        }
        int n3 = 1;
        if (this.b[f_fd] == null) {
            ca = 1;
            dO = 0;
        } else {
            n3 = this.b[f_fd].size();
            ca = gh;
            dO = app.eb.f(n2, n3);
        }
        gm = -aF / 2;
        if (ct > 2 || bg || this.f_f[f_fd]) {
            gm = 0;
        }
        int n4 = aF;
        fd.var_w_a.a(ge, dM.a().I + dM.bj + g.f_E + (!bg && !this.f_f[f_fd] ? 0 : gk), n4, n4, aF * ca, aF * gg, aF * gh, ct * aF - gm, n3);
        fd.var_w_a.u(dO);
        this.dF();
        dM.a().c(n[f_fd], f_fd);
    }

    @Override
    public final void b(boolean bl2) {
        this.bi = bl2;
    }

    private static void t() {
        if (f_fd == 1) {
            aH aH2 = (aH)aG.B.elementAt(dO);
            U = app.fd.a(aH2.cm * gl, aH2.cn * gl, true);
        } else {
            U = app.fd.a(aG.var_ez_arr_a[eb.dO].v[0] * gl, aG.var_ez_arr_a[eb.dO].v[1] * gl, true);
        }
        go = fd.var_fc_a.a(U) + 16 + 30 * fd.ii;
        if (go < 86 * g.D) {
            go = 86 * g.D;
        }
        if (fd.ii != 0) {
            go = 86 + 40 * fd.ii;
        }
    }

    public static void q(String string) {
        if (string != null) {
            av.addElement(new er(string, fd.var_fc_a.a(string)));
        }
    }

    @Override
    public final void S() {
        var_dF_a = fd.var_dF_e;
        this.eM = fd.aF + 50;
        this.gn = fd.p();
        bf = true;
        go = 86;
        if (fd.ii != 0) {
            go = 86 + 40 * fd.ii;
        }
        bg = false;
        super.S();
    }

    public static int int_m() {
        return cr;
    }

    public static void dE() {
        GameMidlet.fi = "frp1qr";
        v.j = "frp2qr";
        dM.var_java_lang_String_a = fd.a(GameMidlet.fi, -2);
    }

    public static int[] a(int n2, int n3, int n4, int n5) {
        int n6;
        n6 = (n6 = n2 / (n5 + 2)) < 5 ? 5 : (n6 > 7 ? 7 : n6);
        int n7 = (n3 - n4 - 100) / n5;
        n7 = n7 < 3 ? 3 : (n7 > 5 ? 5 : n7);
        int[] nArray = new int[2];
        nArray[0] = n6;
        nArray[1] = n7;
        return nArray;
    }

    public final void aE(int n2) {
        if ((f_fd += n2) == this.am) {
            f_fd = 0;
        }
        if (f_fd < 0) {
            f_fd = this.am - 1;
        }
        this.dD();
    }

    @Override
    public final void void_b() {
        var_dF_a.void_b();
        if (this.eM != 0) {
            this.eM += -this.eM >> 1;
        }
        if (this.eM == -1) {
            this.eM = 0;
        }
        if (this.b[f_fd] != null) {
            int n2 = this.b[f_fd].size();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!bf) continue;
                ((G)this.b[f_fd].elementAt(i2)).b();
            }
        }
        if (this.var_G_arr_a[f_fd] != null) {
            ((g)this).a = this.var_G_arr_a[f_fd];
            return;
        }
        ((g)this).a = null;
    }

    public final void a(G g2, int n2) {
        this.var_G_arr_a[n2] = g2;
    }

    @Override
    public final void paint(Graphics graphics) {
        int n2;
        int n3;
        var_dF_a.b(graphics);
        fd.N(graphics);
        dM.a().E(graphics);
        graphics.setColor(0);
        graphics.translate(ge, dM.a().I + dM.bj + g.f_E);
        if (bg) {
            String string = fd.a(GameMidlet.l.var_int_arr_b[0], GameMidlet.l.var_int_arr_b[2], GameMidlet.l.K, true);
            n3 = fd.d.a(string);
            n2 = this.bb;
            if (v.h(n2) > n3 + 20 - (C - 20)) {
                n2 = 0;
            }
            graphics.setClip(0, 0, C - 20, 20);
            fd.d.a(graphics, string, n2, 0, 0);
            if (n3 > C - 20) {
                if (v.h(this.bb) > n3 + 50 - (C - 20)) {
                    this.bb = 0;
                }
                this.bb -= 1;
            }
            graphics.translate(0, gk);
        }
        if (this.b[f_fd] != null) {
            int n4;
            if (this.f_f[f_fd]) {
                fd.d.a(graphics, this.o[f_fd], 0, 0, 0);
                graphics.translate(0, gk);
            }
            graphics.setClip(0, 0, gh * aF, ct * aF - gm);
            graphics.translate(0, -w.aO);
            for (n4 = 0; n4 < gg * ca; ++n4) {
                int n5 = aF;
                dM.m(graphics, aF * (n4 % ca), aF * (n4 / ca), n5, n5);
            }
            if (!this.bi && !bh) {
                dM.c(3 + dO % ca * aF, dO / ca * aF + 3, aF - 5, aF - 5, 2293623, graphics);
            }
            n4 = this.b[f_fd].size();
            n3 = w.aO / aF * ca;
            if (n3 < 0) {
                n3 = 0;
            }
            if ((n2 = w.aO / aF * ca + (ct + 1) * ca) > this.b[f_fd].size()) {
                n2 = this.b[f_fd].size();
            }
            while (n3 < n2 && n3 < n4) {
                ((G)this.b[f_fd].elementAt(n3)).b(graphics, aF * (n3 % ca), aF * (n3 / ca));
                ++n3;
            }
            graphics.translate(0, w.aO - gm);
            graphics.setClip(0, 0, C - 9, gf);
            fq.a(graphics, n, f_fd, this.b[f_fd].size(), gh * aF / 2, ct * aF + (av == null ? 0 : av.size()) * cr + 2);
            if (ct > 2) {
                if (bg && dp.i != null) {
                    graphics.translate(0, gk);
                    graphics.setColor(10674392);
                    graphics.fillTriangle(30 * g.D, ct * aF - (g.D == 2 ? 10 : 0), 8 * g.D, ct * aF + 40 * g.D, 30 * g.D + 22 * g.D, ct * aF + 40 * g.D);
                    graphics.setColor(13364969);
                    graphics.fillArc(8 * g.D, ct * aF + 40 * g.D - 10 * g.D, 44 * g.D, 20 * g.D, 0, 360);
                    dp.i.a(graphics, 30 * g.D, ct * aF + 45 * g.D, false);
                    graphics.translate(60 * g.D, 0);
                }
                Graphics graphics2 = graphics;
                if (av != null && dO < this.b[f_fd].size()) {
                    n2 = bg || fq.B() ? 80 : 0;
                    graphics.setClip(0, ct * aF, C - n2 + 5, gf);
                    for (int i2 = 0; i2 < av.size(); ++i2) {
                        er er2 = (er)av.elementAt(i2);
                        int n6 = 0;
                        if (er2.hd > C + 5 - n2) {
                            er2.aK(C + 5 - n2);
                            if (er2.cI >= 0) {
                                n6 = er2.cI;
                            }
                        }
                        fd.d.a(graphics2, er2.O, 2 - n6, ct * aF + i2 * cr, 0);
                    }
                }
            } else {
                Graphics graphics3 = graphics;
                eb eb2 = this;
                if (fd.p() - this.gn > 0 && !bd && av != null && dO < this.b[f_fd].size()) {
                    n2 = dO % ca * aF - this.gr / 2 + aF / 2;
                    int n7 = (dO / ca + 1) * aF - w.aO + 5;
                    int n8 = av.size() * g.f_j + (g.f_E << 1) + 8;
                    if (n7 + n8 + H + 12 > fd.aF) {
                        n7 -= n8 + aF + 10;
                    }
                    if (n7 + H < 0) {
                        n7 = -H;
                    }
                    if (n2 + ge + 5 + this.gr > fd.var_int_C) {
                        n2 = fd.var_int_C - (ge + 5 + this.gr);
                    } else if (n2 + ge < 0) {
                        n2 = -ge;
                    }
                    graphics.setClip(n2, n7, this.gr, n8 * g.D);
                    fd.var_dq_a.a(graphics, n2, n7, this.gr, n8, dM.j[2], dM.j[3], 1);
                    n2 += g.f_E;
                    n7 += g.f_E - g.f_j / 2;
                    for (int i3 = 0; i3 < av.size(); ++i3) {
                        er er3 = (er)av.elementAt(i3);
                        int n9 = 0;
                        if (er3.hd > eb2.gr + 5) {
                            er3.aK(eb2.gr);
                            if (er3.cI >= 0) {
                                n9 = er3.cI;
                            }
                        }
                        fd.d.a(graphics3, er3.O, n2 - n9, n7 + 5 + i3 * cr, 0);
                    }
                }
            }
            if (bd) {
                fd.N(graphics);
                graphics.translate(ge, fd.var_w_a.I);
                fd.var_dq_a.a(graphics, dO, ca, aF, go, ge, aZ, f_fd, gl, U, this.gp, this.gq);
            }
        } else {
            graphics.setClip(-5, 0, C - 10, gf);
            ((G)this.aj.elementAt(f_fd)).b(graphics, 0, 0);
        }
        if (fd.var_eB_b == null || eB.bF || !eB.bE) {
            super.paint(graphics);
        }
        fd.L(graphics);
    }

    public static int f(int n2, int n3) {
        if (n2 >= n3) {
            n2 = n3 - 1;
        }
        if (n2 < 0) {
            return 0;
        }
        return n2;
    }

    @Override
    public final void o() {
        this.c = new G(et.ae, 0);
        ((g)this).b = new G(et.aP, 1);
    }

    public static eb a() {
        if (var_eb_a == null) {
            var_eb_a = new eb();
        }
        return var_eb_a;
    }

    public static boolean boolean_m() {
        return bd;
    }

    @Override
    public final void void_c(int n2, int n3) {
        var_dF_a.void_c(n2, n3);
    }
}

