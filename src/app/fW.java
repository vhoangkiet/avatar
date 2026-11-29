package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public class fW {
    public static fW b;
    static {
        b = new fW();
    }

    public int J() {
        return hO.a.J();
    }

    public void n(int n2, int n3, int n4) {
        dP.a().i(n2, n3, n4);
    }

    public int N() {
        return hE.a.N();
    }

    public boolean r(int n2, int n3) {
        fv fv2;
        if ((fv2 = fv.a).w() != n2 && !this.u(n2)) {
            return false;
        }
        if (fv2.B() == n3) {
            return true;
        }
        fv fv3 = fv2;
        fv3.V(fv3.z(), fv2.A());
        fv2.W(n2, n3);
        long l2 = System.currentTimeMillis() + 10000L;
        while (System.currentTimeMillis() < l2) {
            if (fv2.B() == n3 && fv2.w() == n2 && !fv2.E()) {
                return true;
            }
            fU.f(200L);
        }
        fv2.eu();
        if (fv2.B() == n3) {
            return true;
        }
        return false;
    }

    public void o(int n2, int n3, int n4) {
        dP.a().h(n2, n3, n4);
    }

    public void d(int n2, int n3, int n4, int n5) {
        aY.a().a(n2, (byte)n3, n4, (byte)n5);
    }

    public boolean U() {
        if (fE.t(110) && fv.a.w() == 110) {
            return true;
        }
        return false;
    }

    public int L() {
        i i2;
        if ((i2 = GameMidlet.l) == null) {
            return 0;
        }
        return i2.var_int_arr_b[2];
    }

    public fh f() {
        return new gc();
    }

    public Object[] a() {
        hg hg2;
        if (!(hg2 = hg.a).af()) {
            int n2 = hh.y.H();
            hg2.aK();
            if (hh.y.b(n2, 15000L)) {
                fU.f(1000L);
            }
        }
        if (hg2.ag()) {
            hg2.ho();
        }
        if (!hg2.af()) {
            return null;
        }
        i[] iArray = hg2.i_arr_a();
        int n3 = gZ.a(iArray);
        for (int i2 = 0; i2 < iArray.length; ++i2) {
            if (iArray[i2] == null || iArray[i2].ag != n3) continue;
            Object[] objectArray = new Object[2];
            objectArray[0] = n3;
            objectArray[1] = iArray[i2].var_java_lang_String_a == null ? "" : iArray[i2].var_java_lang_String_a;
            return objectArray;
        }
        return null;
    }

    public int y() {
        return hO.a.y();
    }

    public fh a(int n2) {
        return gZ.a(n2);
    }

    public void K(String string) {
        fL.K(string);
    }

    public int b(int[] nArray) {
        i i2;
        if ((i2 = GameMidlet.l) == null || i2.var_java_util_Vector_b == null) {
            return 0;
        }
        int n2 = 0;
        Vector vector = i2.var_java_util_Vector_b;
        block0: for (int i3 = vector.size() - 1; i3 >= 0; --i3) {
            short s2 = ((el)vector.elementAt((int)i3)).P;
            int n3 = fW.s(s2);
            for (int i4 = 0; n3 != -1 && i4 < nArray.length; ++i4) {
                if (fW.s(nArray[i4]) != n3) continue;
                aY.a().a(s2, 0);
                ++n2;
                fU.f(1000L);
                continue block0;
            }
        }
        return n2;
    }

    public void af(int n2, int n3) {
        l.a().a(new dn(n3, 1920, 2016, 0, (short)n2));
    }

    public void b(fh fh2) {
        fi.b(fh2);
    }

    public void k(int n2, int n3, int n4) {
        fv.a.k(n2, n3, n4);
    }

    public boolean z(int n2) {
        return hN.T(n2);
    }

    static int s(int n2) {
        dQ[] dQArray = j.var_dQ_arr_a;
        for (int i2 = 0; dQArray != null && i2 < dQArray.length; ++i2) {
            if (dQArray[i2] == null || dQArray[i2].aH != n2) continue;
            return dQArray[i2].bk;
        }
        return -1;
    }

    public void ae(int n2, int n3) {
        dP.a().O(n2, n3);
    }

    public fh e() {
        return app.gr.a(false);
    }

    public long c() {
        return System.currentTimeMillis();
    }

    public int j(String string) {
        int n2;
        Vector vector = fv.a.d();
        for (n2 = 0; n2 < vector.size(); ++n2) {
            Object e2 = vector.elementAt(n2);
            if (!(e2 instanceof i) || ((i)e2).ag < 2000000000 || !gb.g(((i)e2).var_java_lang_String_a, string)) continue;
            return ((i)e2).ag;
        }
        for (n2 = 0; n2 < fO.s(); ++n2) {
            if (!gb.g(fO.g(n2), string)) continue;
            return fO.h(fO.g(n2));
        }
        return -1;
    }

    public fh fh_d() {
        return hk.i();
    }

    public boolean V() {
        return en.a().o();
    }

    public int w() {
        return fv.a.w();
    }

    public boolean x(int n2) {
        Vector vector = fv.a.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i) || ((i)e2).ag != n2) continue;
            return true;
        }
        return false;
    }

    public void a(fh fh2, long l2) {
        if (fh2 instanceof gK) {
            ((gK)fh2).ap = l2;
            return;
        }
        if (fh2 instanceof hk) {
            ((hk)fh2).be = l2;
        }
    }

    public void d(fh fh2) {
        fi.c(fh2);
    }

    public int K() {
        i i2;
        if ((i2 = GameMidlet.l) == null) {
            return 0;
        }
        return i2.var_int_arr_b[0];
    }

    public String r() {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = fv.a.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i) || ((i)e2).ag < 2000000000) continue;
            stringBuffer.append(((i)e2).var_java_lang_String_a).append(40).append(((i)e2).ag).append(") ");
        }
        return stringBuffer.toString();
    }

    public void o(int n2, String string) {
        hO.a.t(n2, string);
    }

    public boolean a(fh fh2) {
        return fi.boolean_a(fh2);
    }

    public String s() {
        return hA.C();
    }

    public boolean u(int n2) {
        return fE.t(n2);
    }

    public int M() {
        i i2;
        if ((i2 = GameMidlet.l) == null) {
            return 0;
        }
        return i2.K;
    }

    public fh b(boolean bl2) {
        gK gK2 = gK.gK_a();
        gK2.h();
        return gK2;
    }

    public String q() {
        return hO.a.q();
    }

    public boolean y(int n2) {
        if (!fE.t(21)) {
            return false;
        }
        long l2 = System.currentTimeMillis() + 20000L;
        while (!hO.a.aN() && System.currentTimeMillis() < l2) {
            fU.f(100L);
        }
        if (!hO.a.aN()) {
            hO.a.jz();
            return false;
        }
        hO.a.cc(n2);
        l2 = System.currentTimeMillis() + 30000L;
        while (!hO.a.aO() && System.currentTimeMillis() < l2) {
            fU.f(100L);
        }
        hO.a.jz();
        return hO.a.aO();
    }

    public void J(String string) {
        fL.J(string);
    }

    public int B() {
        return fv.a.B();
    }

    public void f(long l2) {
        fU.f(l2);
    }

    public long long_d() {
        int n2 = ga.jB == 1 ? 1 : 0;
        boolean bl2 = n2 != 0 ? hk.dt : gK.dt;
        int n3 = n2 != 0 ? hk.lm : gK.lm;
        return gr.a(bl2, (long)n3 * 60000L);
    }

    public void eL() {
        fi.eL();
    }
}

