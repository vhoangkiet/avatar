package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public class gu {
    public static gu a;
    static {
        a = new gu();
    }

    public int Y() {
        return aJ.cB;
    }

    public void aU(int n2) {
        aY.a().X(n2);
    }

    public void gz() {
        aJ.aJ_a().bv();
    }

    public int K(int n2) {
        if (n2 < 0 || aG.var_ez_arr_a == null) {
            return -1;
        }
        ez ez2 = aG.ez_a(n2);
        if (ez2 == null) {
            return -1;
        }
        return ez2.al;
    }

    public void gI() {
        aY aY2 = aY.a();
        aY2.o((byte)-105);
        aY2.cd();
    }

    public void gA() {
        aJ.aJ_a().d(2);
    }

    public boolean c(int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (this.w() != n2) {
            if (System.currentTimeMillis() >= l3 || fi.b() == null) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    public void bs(int n2) {
        aK.a().t(aJ.co, n2);
    }

    public void ak(int n2, int n3) {
        d d2;
        if ((d2 = aG.d_a(n2)) != null) {
            aK.a().a(d2, n3);
        }
    }

    public void gF() {
        aK.a().z(0, 0);
    }

    public void fi() {
        fv.a.fi();
    }

    public int P() {
        return aJ.az;
    }

    public int S() {
        return aJ.co;
    }

    public void n(int n2, int n3, int n4) {
        dP.a().i(n2, n3, n4);
    }

    public gy[] gy_arr_a() {
        return gu.a(aJ.B);
    }

    public void aj(int n2, int n3) {
        aK.a().f(aJ.co, n2, n3);
    }

    public int J(int n2) {
        if (n2 < 0 || aG.var_ez_arr_a == null) {
            return -1;
        }
        ez ez2 = aG.ez_a(n2);
        if (ez2 == null) {
            return -1;
        }
        return ez2.aU;
    }

    public short[] a(int n2) {
        aR aR2;
        if ((aR2 = this.G(n2) ? aG.a((short)n2) : null) == null) {
            return null;
        }
        return aR2.k;
    }

    public boolean R() {
        return fE.t(21);
    }

    public boolean boolean_V() {
        return en.a().o();
    }

    public int O(int n2) {
        d d2;
        if ((d2 = aG.d_a(n2)) == null) {
            return 0;
        }
        return d2.var_int_arr_a[0];
    }

    public int I(int n2) {
        aH aH2;
        if ((aH2 = aJ.aH_a(n2)) == null) {
            return 0;
        }
        return aH2.cn;
    }

    public int W() {
        eq eq2;
        if ((eq2 = aJ.var_eq_a) == null) {
            return 0;
        }
        return eq2.aT;
    }

    public boolean D(int n2) {
        if (n2 >= 0 && aG.var_ez_arr_a != null && aG.ez_a(n2) != null) {
            return true;
        }
        return false;
    }

    public void bq(int n2) {
        aK.a().f((short)n2);
    }

    public void br(int n2) {
        aJ.aJ_a().D(n2);
    }

    public boolean F() {
        return fv.a.F();
    }

    public short[] b(int n2) {
        aR aR2;
        if ((aR2 = this.G(n2) ? aG.a((short)n2) : null) == null) {
            return null;
        }
        return aR2.l;
    }

    public boolean ac() {
        if (GameMidlet.l.var_short_s != -1) {
            return true;
        }
        return false;
    }

    public void bt(int n2) {
        aK.a().v(aJ.co, n2);
    }

    public int y() {
        return GameMidlet.l.ag;
    }

    public int P(int n2) {
        d d2;
        if ((d2 = aG.d_a(n2)) == null) {
            return 0;
        }
        return d2.var_int_arr_a[1];
    }

    public int int_V() {
        eq eq2;
        if ((eq2 = aJ.var_eq_a) == null) {
            return 1;
        }
        return eq2.ha;
    }

    public gy[] c() {
        return gu.a(aJ.F);
    }

    public void gB() {
        aJ.aJ_a().bt();
    }

    public boolean C(int n2) {
        if (aJ.aH_a(n2) != null) {
            return true;
        }
        return false;
    }

    public void gE() {
        aK.a().y(0, 0);
    }

    public void p(int n2, int n3, int n4) {
        aK.a().a((short)n2, (byte)n3, n4);
    }

    public int w() {
        return dk.dR;
    }

    public gt[] gt_arr_a() {
        Vector vector;
        if ((vector = aJ.J) == null) {
            return new gt[0];
        }
        Object[] objectArray = new Object[vector.size()];
        vector.copyInto(objectArray);
        gt[] gtArray = new gt[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            gt gt2 = new gt();
            b b2 = (b)objectArray[i2];
            if (b2 != null) {
                gt2.kQ = b2.ag;
                gt2.kR = b2.var_byte_c;
                gt2.g = b2.g;
                gt2.b = b2.var_boolean_b;
                gt2.di = b2.var_boolean_arr_a[0];
                gt2.dj = b2.var_boolean_arr_a[1];
                gt2.f = b2.f;
                gt2.h = b2.h;
                gt2.k = this.N(b2.var_byte_c);
            }
            gtArray[i2] = gt2;
        }
        return gtArray;
    }

    public gy[] gy_arr_d() {
        return gu.a(aJ.c());
    }

    public int[] int_arr_d() {
        Vector vector;
        int[] nArray = new int[(vector = aG.C) == null ? 0 : vector.size()];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = ((aR)vector.elementAt((int)i2)).V;
        }
        return nArray;
    }

    public int N(int n2) {
        d d2;
        if ((d2 = aG.d_a(n2)) == null) {
            return -1;
        }
        return d2.k;
    }

    public boolean F(int n2) {
        if (aG.d_a(n2) != null) {
            return true;
        }
        return false;
    }

    public int M(int n2) {
        if (n2 < 0 || aG.var_ez_arr_a == null) {
            return 0;
        }
        ez ez2 = aG.ez_a(n2);
        if (ez2 == null) {
            return 0;
        }
        return ez2.v[1];
    }

    public int M() {
        return GameMidlet.l.K;
    }

    public int Q(int n2) {
        aR aR2;
        if ((aR2 = this.G(n2) ? aG.a((short)n2) : null) == null) {
            return -1;
        }
        return aR2.al;
    }

    public boolean Q() {
        return fE.t(25);
    }

    public boolean E(int n2) {
        if (n2 < 0 || aG.var_ez_arr_a == null) {
            return false;
        }
        ez ez2 = aG.ez_a(n2);
        if (ez2 != null && ez2.bB) {
            return true;
        }
        return false;
    }

    public gv[] gv_arr_a() {
        Vector vector;
        if ((vector = aJ.D) == null) {
            return new gv[0];
        }
        Object[] objectArray = new Object[vector.size()];
        vector.copyInto(objectArray);
        gv[] gvArray = new gv[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            gv gv2 = new gv();
            new gv().bj = i2;
            C c2 = (C)objectArray[i2];
            if (c2 != null) {
                gv2.bh = c2.bh;
                gv2.bi = c2.bi;
                gv2.kS = c2.ad;
                gv2.gP = c2.K;
                gv2.g = c2.g;
                gv2.G = c2.G;
                gv2.H = c2.H;
                gv2.kT = c2.ae;
                gv2.kU = c2.a;
                gv2.k = this.J(c2.bh);
            }
            gvArray[i2] = gv2;
        }
        return gvArray;
    }

    public int U() {
        eq eq2;
        if ((eq2 = aJ.var_eq_a) == null) {
            return -1;
        }
        return eq2.aR;
    }

    public int X() {
        return aJ.ah;
    }

    public void gH() {
        aK.a().H(1);
    }

    public boolean ad() {
        return fE.t(110);
    }

    public boolean G(int n2) {
        if (n2 >= 0 && aG.C != null && aG.a((short)n2) != null) {
            return true;
        }
        return false;
    }

    public int T() {
        return GameMidlet.l.var_int_arr_b[2];
    }

    public void bu(int n2) {
        aK.a().a(aJ.co, (byte)n2);
    }

    public boolean ab() {
        if (aJ.D != null) {
            return true;
        }
        return false;
    }

    public void bo(int n2) {
        aK.a().h((short)n2);
    }

    public void gG() {
        aK.a().H(0);
    }

    public int o(String string) {
        if (aG.var_ez_arr_a == null) {
            return -1;
        }
        String string2 = hX.x(string);
        if (string2.equals("ot")) {
            string2 = "cay ot";
        }
        for (int i2 = 0; i2 < aG.var_ez_arr_a.length; ++i2) {
            ez ez2 = aG.var_ez_arr_a[i2];
            if (ez2 == null || !string2.equals(hX.x(ez2.var_java_lang_String_a))) continue;
            return ez2.V;
        }
        return -1;
    }

    public void bw(int n2) {
        dP.a().j(17, 10, n2);
    }

    public void gy() {
        aK aK2 = aK.a();
        aK2.o((byte)85);
        aK2.cd();
    }

    public int w(int n2) {
        if (n2 < 0 || aG.var_ez_arr_a == null) {
            return -1;
        }
        ez ez2 = aG.ez_a(n2);
        if (ez2 == null) {
            return -1;
        }
        return ez2.aW;
    }

    public void bp(int n2) {
        aJ.aJ_a().c(n2, true);
    }

    static gy[] a(Vector vector) {
        if (vector == null) {
            return new gy[0];
        }
        Object[] objectArray = new Object[vector.size()];
        vector.copyInto(objectArray);
        gy[] gyArray = new gy[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            df df2 = (df)objectArray[i2];
            gyArray[i2] = df2 == null ? new gy(-1, 0) : new gy(df2.V, df2.l);
        }
        return gyArray;
    }

    public int t(String string) {
        Vector vector = aG.C;
        String string2 = hX.x(string);
        for (int i2 = 0; vector != null && i2 < vector.size(); ++i2) {
            aR aR2 = (aR)vector.elementAt(i2);
            if (aR2.s == null || !string2.equals(hX.x(aR2.s))) continue;
            return aR2.V;
        }
        return -1;
    }

    public void gD() {
        aJ.aJ_a().a(aJ.co, aJ.D, aJ.J, aJ.ay, aJ.az, aJ.ah, aJ.cB);
    }

    public int L(int n2) {
        if (n2 < 0 || aG.var_ez_arr_a == null) {
            return 0;
        }
        ez ez2 = aG.ez_a(n2);
        if (ez2 == null) {
            return 0;
        }
        return ez2.v[0];
    }

    public gy[] b() {
        return gu.a(aJ.G);
    }

    public void ah(int n2, int n3) {
        aK.a().e(aJ.co, n2, n3);
    }

    public boolean G() {
        return fv.a.G();
    }

    public void bv(int n2) {
        aY.a().ac(n2);
    }

    public void ai(int n2, int n3) {
        aK.a().f(aJ.co, n2, n3);
    }

    public int s(String string) {
        Vector vector = fv.a.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i) || ((i)e2).ag < 2000000000 || !string.equals(((i)e2).var_java_lang_String_a)) continue;
            return ((i)e2).ag;
        }
        return -1;
    }

    public int O() {
        return aJ.ay;
    }

    public int H(int n2) {
        aH aH2;
        if ((aH2 = aJ.aH_a(n2)) == null) {
            return 0;
        }
        return aH2.cm;
    }

    public int K() {
        return GameMidlet.l.var_int_arr_b[0];
    }

    public int x(int n2) {
        d d2;
        if ((d2 = aG.d_a(n2)) == null) {
            return -1;
        }
        return d2.h;
    }

    public void d(int n2, byte by2, int n3) {
        if (!dj.a().a(n2 + "-" + by2 + "-" + n3)) {
            aY.a().a(n2, by2, n3);
        }
    }

    public void b(int n2, byte by2, String string) {
        aY.a().a(n2, by2, string);
    }

    public void gC() {
        fd.ev();
    }
}

