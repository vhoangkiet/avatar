package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class gC
extends fh {
    private static int[] W;
    private boolean dl;
    private boolean dm;
    private int kX;
    private int kY;
    private int kZ;
    private int hr;
    private int kW;
    public gC(int n2) {
        this(n2, 0, 0, -1, false);
    }

    public gC(int n2, int n3, int n4, int n5) {
        this(n2, n3, n4, n5, false);
    }

    gC(int n2, int n3, int n4, int n5, boolean bl2) {
        this.hr = n2;
        this.kW = n3;
        this.kX = n4;
        this.kY = n5;
        this.dl = bl2;
    }

    static {
    }

    @Override
    protected void eB() {
        gu gu2;
        if ((gu2 = gu.a).boolean_V()) {
            if (this.dm) {
                if (this.T()) {
                    fi.eL();
                    return;
                }
            } else {
                this.dm = true;
                if (gu2.w() != 24) {
                    fi.eL();
                    return;
                }
                if (this.hr != 11) {
                    fL.J("H\u00e3y ch\u1edd \u0111\u1ebfn khi farm xong");
                }
                try {
                    this.R(gu2);
                    return;
                }
                finally {
                    this.M(gu2);
                }
            }
        }
    }

    static gt gt_a(gu gu2, int n2) {
        gt[] gtArray = gu2.gt_arr_a();
        for (int i2 = 0; i2 < gtArray.length; ++i2) {
            if (gtArray[i2] == null || gtArray[i2].kQ != n2) continue;
            return gtArray[i2];
        }
        return null;
    }

    private void Y(gu gu2) {
        for (int i2 = 116; i2 <= 119; ++i2) {
            gC.c(gu2, i2);
        }
        gt[] gtArray = gu2.gt_arr_a();
        int n2 = 0;
        int n3 = 0;
        for (int i3 = 0; i3 < gtArray.length && this.T(); ++i3) {
            int n4;
            gt gt2 = gtArray[i3];
            if (gt2 == null || !gt2.b || (n4 = gr.E(gt2.kR)) == -1) continue;
            int n5 = gw.n.H();
            gu2.aj(gt2.kQ, n4);
            if (gw.n.b(n5, 5000L)) {
                ++n2;
                fL.J("No b\u1ee5ng");
                fU.f(500L);
                continue;
            }
            ++n3;
        }
        if (n3 > 0) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a cho \u0103n xong. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(7));
            return;
        }
        if (n2 > 0) {
            fL.K("\u0110\u00e3 cho \u0103n xong!");
            return;
        }
        fL.K("Kh\u00f4ng con n\u00e0o \u0111\u00f3i!");
    }

    public static gC a(int n2, boolean bl2) {
        return new gC(11, 0, 0, n2, bl2);
    }

    public static boolean d(gv gv2) {
        if (gv2 != null && (gv2.bi >= 6 || gv2.bh == -1)) {
            return true;
        }
        return false;
    }

    static gv gv_a(gu gu2, int n2) {
        gv[] gvArray = gu2.gv_arr_a();
        if (n2 >= 0 && n2 < gvArray.length) {
            return gvArray[n2];
        }
        return null;
    }

    static int i(int n2, int n3) {
        if (n2 > 0 && n2 < n3) {
            return n2;
        }
        return n3;
    }

    static int S(int n2) {
        if (n2 <= 0) {
            return 1;
        }
        return n2;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("N\u00f4ng tr\u1ea1i c\u1ee7a b\u1ea1n hi\u1ec7n t\u1ea1i \u0111ang c\u00f3 ")) {
            gw.s.fR();
            return true;
        }
        if (!string.startsWith("B\u1ea1n ch\u1ec9 c\u00f3 th\u1ec3 mua t\u1ed1i \u0111a") && !string.startsWith("B\u1ea1n \u0111\u00e3 mua v\u1eadt ph\u1ea9m th\u00e0nh c\u00f4ng")) {
            if (!string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 mua th\u00eam") && !string.equals("H\u1ed3 c\u00e1 \u0111\u00e3 \u0111\u1ea7y")) {
                return super.boolean_b(string);
            }
            gw.n.fR();
            return true;
        }
        gw.m.fR();
        return true;
    }

    static void d(gu gu2, int n2) {
        int n3;
        if ((n3 = gr.a(gu2.gy_arr_d(), n2)) < 99 && gu2.D(n2)) {
            int n4 = 99 - n3;
            int n5 = gu2.L(n2);
            if (n5 > 0) {
                if (gu2.K() >= n5 * n4) {
                    gC.a(gu2, n2, n4, 1);
                    return;
                }
            } else {
                int n6 = gu2.M(n2);
                if (!(n6 <= 0 || gr.cS || gu2.T() < n6 * n4 && gu2.M() < n6 * n4)) {
                    gC.a(gu2, n2, n4, 2);
                }
            }
        }
    }

    private void X(gu gu2) {
        int n2;
        gv[] gvArray = gu2.gv_arr_a();
        W = new int[gvArray.length];
        int n3 = gw.m.H();
        int n4 = 0;
        for (n2 = 0; n2 < gvArray.length; ++n2) {
            gv gv2 = gvArray[n2];
            if (gv2 == null) continue;
            gC.W[n2] = gv2.bh;
            if (gv2.bi != 5) continue;
            gu2.bs(n2);
            ++n4;
        }
        if (n4 <= 0) {
            fL.K("Kh\u00f4ng c\u00f3 tr\u1ed3ng n\u00e0o \u0111\u01b0\u1ee3c thu ho\u1ea1ch!");
        } else if (!gw.m.b(n3, 5000L)) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a thu ho\u1ea1ch xong. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(6));
        } else {
            gD.gT();
        }
        if (gu2.S() == gu2.y() && gu2.W() > 0) {
            n2 = gw.o.H();
            gu2.gy();
            gw.o.b(n2, 5000L);
        }
    }

    private void R(gu gu2) {
        switch (this.hr) {
            case 1: {
                this.S(gu2);
                return;
            }
            case 2: {
                this.T(gu2);
                return;
            }
            case 3: {
                this.U(gu2);
                return;
            }
            case 4: {
                this.V(gu2);
                return;
            }
            case 5: {
                this.W(gu2);
                return;
            }
            case 6: {
                this.X(gu2);
                return;
            }
            case 7: {
                this.Y(gu2);
                return;
            }
            case 8: {
                this.Z(gu2);
                return;
            }
            case 9: {
                this.aa(gu2);
                return;
            }
            case 10: {
                this.ab(gu2);
                return;
            }
            case 11: {
                this.ac(gu2);
                return;
            }
        }
    }

    private void ac(gu gu2) {
        if (gu2.S() == gu2.y()) {
            int n2;
            gt gt2;
            int n3;
            gt[] gtArray = gu2.gt_arr_a();
            Vector<gt> vector = new Vector<gt>();
            for (n3 = 0; n3 < gtArray.length; ++n3) {
                gt2 = gtArray[n3];
                if (gt2 == null || !gC.s(gt2.kR, this.kY)) continue;
                n2 = gu2.N(gt2.kR) * 60;
                if (!this.dl && gt2.f <= n2) {
                    fL.J("Em c\u00f2n nh\u1ecf");
                    continue;
                }
                if (gt2.f > n2 && gt2.g < 95) {
                    fL.J("B\u01a1m thu\u1ed1c b\u1ed5 \u0111\u00e3");
                    continue;
                }
                vector.addElement(gt2);
            }
            if (vector.isEmpty()) {
                fL.K("Kh\u00f4ng c\u00f3 g\u00ec \u0111\u1ec3 b\u00e1n!");
                return;
            }
            for (n3 = 0; n3 < vector.size() && this.T(); ++n3) {
                gt2 = (gt)vector.elementAt(n3);
                n2 = gw.n.H();
                gu2.bu(gt2.kQ);
                if (!gw.n.b(n2, 5000L)) continue;
                this.kZ += 1;
                fL.J("Bye bye T.T");
                fU.f(500L);
            }
            fL.K("S\u1ed1 v\u1eadt nu\u00f4i \u0111\u00e3 b\u00e1n: " + this.kZ);
        }
    }

    @Override
    public String toString() {
        switch (this.hr) {
            case 1: {
                return "\u0110ang t\u01b0\u1edbi n\u01b0\u1edbc";
            }
            case 4: {
                return "B\u00f3n ph\u00e2n";
            }
            case 5: {
                return "Di\u1ec7t s\u00e2u c\u1ecf";
            }
            case 7: {
                return "Cho v\u1eadt nu\u00f4i \u0103n";
            }
            case 8: {
                return "Ch\u1eefa b\u1ec7nh";
            }
            case 9: {
                return "B\u01a1m thu\u1ed1c b\u1ed5";
            }
            case 11: {
                return "B\u00e1n v\u1eadt nu\u00f4i";
            }
        }
        return "";
    }

    private void W(gu gu2) {
        gC.c(gu2, 123);
        gC.c(gu2, 124);
        gv[] gvArray = gu2.gv_arr_a();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < gvArray.length && this.T(); ++i2) {
            int n5;
            gv gv2 = gvArray[i2];
            if (gv2 == null || gv2.bi >= 6) continue;
            if (gv2.bi == 5) {
                n2 = 1;
                continue;
            }
            if (gv2.H) {
                n5 = gw.m.H();
                gu2.ai(i2, 123);
                if (!gw.m.b(n5, 5000L)) {
                    ++n4;
                } else {
                    fU.f(500L);
                    ++n3;
                }
            }
            if (!gv2.G) continue;
            n5 = gw.m.H();
            gu2.ai(i2, 124);
            if (!gw.m.b(n5, 5000L)) {
                ++n4;
                continue;
            }
            fU.f(500L);
            ++n3;
        }
        if (n2 != 0) {
            gD.gU();
            return;
        }
        if (n4 > 0) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a di\u1ec7t h\u1ebft s\u00e2u c\u1ecf. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(5));
            return;
        }
        if (n3 > 0) {
            fL.K("\u0110\u00e3 di\u1ec7t s\u00e2u c\u1ecf xong!");
            return;
        }
        fL.K("Kh\u00f4ng c\u00f3 vi\u1ec7c g\u00ec \u0111\u1ec3 l\u00e0m!");
    }

    private void aa(gu gu2) {
        gC.c(gu2, 122);
        gt[] gtArray = gu2.gt_arr_a();
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < gtArray.length && this.T(); ++i2) {
            gt gt2;
            gt gt3 = gtArray[i2];
            if (gt3 == null || gt3.g >= 100) continue;
            for (int i3 = 0; i3 < 10 && this.T() && (gt2 = gC.gt_a(gu2, gt3.kQ)) != null && gt2.g < 100; ++i3) {
                int n4 = gw.n.H();
                gu2.aj(gt3.kQ, 122);
                if (!gw.n.b(n4, 5000L)) {
                    ++n3;
                    break;
                }
                fU.f(500L);
            }
            ++n2;
        }
        if (n3 > 0) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a b\u01a1m thu\u1ed1c b\u1ed5 xong. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(9));
            return;
        }
        if (n2 > 0) {
            fL.K("\u0110\u00e3 b\u01a1m thu\u1ed1c b\u1ed5 xong!");
            return;
        }
        fL.K("T\u1ea5t c\u1ea3 \u0111\u1ec1u kh\u1ecfe kh\u00f4ng c\u1ea7n thu\u1ed1c b\u1ed5!");
    }

    public static boolean s(int n2, int n3) {
        if (n2 == n3) {
            return true;
        }
        if (n3 == -1) {
            if (n2 == 50 || n2 == 52 || n2 == 54 || n2 == 56 || n2 == 58 || n2 == 59 || n2 == 61) {
                return true;
            }
            return false;
        }
        if (n3 == -2 && (n2 == 51 || n2 == 55 || n2 == 60)) {
            return true;
        }
        return false;
    }

    private void ab(gu gu2) {
        gt[] gtArray = gu2.gt_arr_a();
        int n2 = 0;
        for (int i2 = 0; i2 < gtArray.length; ++i2) {
            gt gt2 = gtArray[i2];
            if (gt2 == null || gt2.h <= 0 || !gr.B(gt2.kR)) continue;
            gu2.bt(gt2.kQ);
            ++n2;
        }
        if (n2 == 0) {
            fL.K("Kh\u00f4ng c\u00f3 g\u00ec \u0111\u1ec3 thu ho\u1ea1ch!");
        }
    }

    public static boolean c(gv gv2) {
        if (gv2 != null && gv2.bh != -1 && gv2.bi < 5) {
            return true;
        }
        return false;
    }

    boolean T() {
        if (fi.b() == this) {
            return true;
        }
        return false;
    }

    public static boolean e(gv gv2) {
        if (gv2 == null || gv2.bh == -1 || gv2.bi >= 6) {
            return false;
        }
        if (gv2.bi == 5 && gv2.gP > gv2.k * 60 + 15) {
            return false;
        }
        if (gv2.kS > 0 && gv2.kS < 100) {
            return true;
        }
        return false;
    }

    private void Z(gu gu2) {
        gC.c(gu2, 121);
        gC.c(gu2, 120);
        gt[] gtArray = gu2.gt_arr_a();
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < gtArray.length && this.T(); ++i2) {
            int n4;
            gt gt2 = gtArray[i2];
            if (gt2 == null) continue;
            String string = "";
            if (gt2.di) {
                n4 = gw.n.H();
                gu2.aj(gt2.kQ, 121);
                if (gw.n.b(n4, 5000L)) {
                    ++n2;
                    string = "Kh\u1ecfi ti\u00eau ch\u1ea3y";
                    fU.f(500L);
                } else {
                    ++n3;
                }
            }
            if (gt2.dj) {
                n4 = gw.n.H();
                gu2.aj(gt2.kQ, 120);
                if (gw.n.b(n4, 5000L)) {
                    ++n2;
                    if (!string.equals("")) {
                        string = string + ", ";
                    }
                    string = string + "Kh\u1ecfi c\u00fam";
                    fU.f(500L);
                } else {
                    ++n3;
                }
            }
            if (string.equals("")) continue;
            fL.J(string);
        }
        if (n3 > 0) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a ch\u1eefa b\u00eanh xong. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(8));
            return;
        }
        if (n2 > 0) {
            fL.K("\u0110\u00e3 ch\u1eefa b\u00eanh xong!");
            return;
        }
        fL.K("T\u1ea5t c\u1ea3 \u0111\u1ec1u kh\u1ecfe!");
    }

    private void S(gu gu2) {
        gv[] gvArray = gu2.gv_arr_a();
        for (int i2 = 0; i2 < gvArray.length && this.T(); ++i2) {
            if (!gC.c(gvArray[i2])) continue;
            int n2 = gw.m.H();
            gu2.ai(i2, 100);
            if (!gw.m.b(n2, 5000L)) continue;
            fU.f(500L);
        }
        fL.K("\u0110\u00e3 t\u01b0\u1edbi n\u01b0\u1edbc xong!");
    }

    private void U(gu gu2) {
        int n2 = 0;
        int n3 = gw.m.H();
        if (this.kY != -1) {
            gC.d(gu2, this.kY);
            gv[] gvArray = gu2.gv_arr_a();
            n3 = gw.m.H();
            if (this.kW <= gvArray.length) {
                int n4 = gC.i(this.kX, gvArray.length);
                for (int i2 = gC.S(this.kW) - 1; i2 < n4 && this.T(); ++i2) {
                    gv gv2 = gvArray[i2];
                    if (!gC.d(gv2)) continue;
                    if (gv2.bh != -1) {
                        gu2.ah(i2, -1);
                    }
                    gu2.ah(i2, this.kY);
                    ++n2;
                }
            }
        } else {
            int[] nArray = W;
            gv[] gvArray = gu2.gv_arr_a();
            if (nArray != null && nArray.length >= gvArray.length) {
                int n5;
                for (n5 = 0; n5 < nArray.length && this.T(); ++n5) {
                    if (nArray[n5] == -1) continue;
                    gC.d(gu2, nArray[n5]);
                }
                gvArray = gu2.gv_arr_a();
                n3 = gw.m.H();
                for (n5 = 0; n5 < gvArray.length && n5 < nArray.length && this.T(); ++n5) {
                    gv gv3 = gvArray[n5];
                    if (nArray[n5] == -1 || !gC.d(gv3)) continue;
                    if (gv3.bh != -1) {
                        gu2.ah(n5, -1);
                    }
                    gu2.ah(n5, nArray[n5]);
                    ++n2;
                }
            }
        }
        if (n2 <= 0) {
            W = null;
            fL.K("C\u00e1c \u00f4 \u0111\u1ea5t \u0111\u00e3 c\u00f3 c\u00e2y!");
            return;
        }
        if (!gw.m.b(n3, 5000L)) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a gieo h\u1ea1t xong. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(3, this.kW, this.kX, this.kY));
            return;
        }
        W = null;
        fL.K("\u0110\u00e3 gieo h\u1ea1t xong!");
    }

    private void M(gu gu2) {
        if (this.T()) {
            fi.eL();
            if (this.hr != 11 && gu2.boolean_V()) {
                fL.J("\u0110\u00e3 xong vi\u1ec7c");
            }
        }
    }

    private static void a(gu gu2, int n2, int n3, int n4) {
        int n5 = gw.m.H();
        gu2.p(n2, n3, n4);
        if (gw.m.b(n5, 5000L)) {
            fU.f(500L);
        }
    }

    private void T(gu gu2) {
        gv[] gvArray;
        if (this.kW <= (gvArray = gu2.gv_arr_a()).length) {
            int n2 = gC.i(this.kX, gvArray.length);
            for (int i2 = gC.S(this.kW) - 1; i2 < n2 && this.T(); ++i2) {
                if (gvArray[i2] == null) continue;
                gu2.br(i2);
            }
            gD.gS();
        }
    }

    public static boolean a(gC gC2) {
        if (fi.b() != null) {
            return false;
        }
        fi.void_a(gC2);
        return true;
    }

    static void c(gu gu2, int n2) {
        int n3;
        if ((n3 = gr.a(gu2.gy_arr_a(), n2)) < 99 && gu2.C(n2)) {
            int n4 = 99 - n3;
            int n5 = gu2.H(n2);
            if (n5 > 0) {
                if (gu2.K() >= n5 * n4) {
                    gC.a(gu2, n2, n4, 1);
                    return;
                }
            } else {
                int n6 = gu2.I(n2);
                if (n6 > 0 && (gu2.T() >= n6 * n4 || gu2.M() >= n6 * n4)) {
                    gC.a(gu2, n2, n4, 2);
                }
            }
        }
    }

    private void V(gu gu2) {
        gC.c(gu2, this.kY);
        gv[] gvArray = gu2.gv_arr_a();
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < gvArray.length && this.T(); ++i2) {
            gv gv2;
            if (!gC.e(gvArray[i2])) continue;
            for (int i3 = 0; i3 < 10 && this.T() && (gv2 = gC.gv_a(gu2, i2)) != null && gv2.kS < 100; ++i3) {
                int n4 = gw.m.H();
                gu2.ai(i2, this.kY);
                if (!gw.m.b(n4, 5000L)) {
                    ++n3;
                    break;
                }
                fU.f(500L);
            }
            ++n2;
        }
        if (n3 > 0) {
            gD.a("C\u00f3 l\u1ed7i x\u1ea3y ra! Ch\u01b0a b\u00f3n ph\u00e2n xong. B\u1ea1n c\u00f3 mu\u1ed1n th\u1eed l\u1ea1i kh\u00f4ng?", new gC(4, 0, 0, this.kY));
            return;
        }
        if (n2 > 0) {
            fL.K("\u0110\u00e3 b\u00f3n ph\u00e2n xong!");
            return;
        }
        fL.K("Kh\u00f4ng c\u00f3 vi\u1ec7c g\u00ec \u0111\u1ec3 l\u00e0m!");
    }
}

