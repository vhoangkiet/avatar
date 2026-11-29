package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import java.util.Vector;
import main.GameMidlet;

public class hO {
    public static hO a;
    static {
        a = new hO();
    }

    public static boolean a(short[] sArray, int n2, int n3) {
        int n4 = n3 % n2;
        if (sArray[n3] == 80 && n4 > 0 && n4 < n2 - 1 && sArray[n3 - 1] == 80 && sArray[n3 + 1] == 80 && (n3 - n2 >= 0 && sArray[n3 - n2] == 80 || n3 + n2 < sArray.length && sArray[n3 + n2] == 80)) {
            return true;
        }
        return false;
    }

    public void jz() {
        fv.a.eu();
    }

    public void u(int n2, int n3, int n4) {
        dP.a().h(n2, n3, n4);
    }

    public void d(int n2, int n3, int n4, int n5) {
        aY.a().a(n2, (byte)n3, n4, (byte)n5);
    }

    public boolean aN() {
        return bb.k();
    }

    public void aw(int n2, int n3) {
        l.a().h(n2, n3);
    }

    public void cb(int n2) {
        dP.a().d(n2, true);
    }

    public int[] a(Random random) {
        short[] sArray = dk.r;
        short s2 = dk.aB;
        if (sArray != null && s2 > 0) {
            int n2;
            int[] nArray = new int[sArray.length];
            int n3 = 0;
            for (n2 = 0; n2 < sArray.length; ++n2) {
                if (!hO.a(sArray, s2, n2)) continue;
                nArray[n3++] = n2;
            }
            if (n3 > 0) {
                n2 = nArray[random.nextInt(n3)];
                int n4 = dk.C;
                int[] nArray2 = new int[2];
                nArray2[0] = n2 % s2 * n4 + n4 / 2;
                nArray2[1] = n2 / s2 * n4 + n4 / 2;
                return nArray2;
            }
        }
        return null;
    }

    public int y() {
        if (GameMidlet.l == null) {
            return -1;
        }
        return GameMidlet.l.ag;
    }

    public void t(int n2, String string) {
        aY.a().d(n2, string);
    }

    public boolean R() {
        return fE.u(21);
    }

    public int af(int n2) {
        Vector vector = dj.W;
        for (int i2 = 0; vector != null && i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i) || ((i)e2).ag != n2) continue;
            return i2;
        }
        return -1;
    }

    public boolean r(int n2, int n3) {
        fv fv2;
        if ((fv2 = fv.a).w() != n2 && !fE.t(n2)) {
            return false;
        }
        if (fv2.B() == n3) {
            return true;
        }
        fU.f(3500L);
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
        if (fv2.B() == n3 && fv2.w() == n2) {
            return true;
        }
        return false;
    }

    public void au(int n2, int n3) {
        aY.a().a((short)n2, n3);
    }

    public void ca(int n2) {
        aY.a().a(0, (byte)0, n2, (byte)100);
    }

    public void jy() {
        l.a().m(this.y());
    }

    public void an(String string) {
        fv.a.e(string);
    }

    public int aq() {
        dc dc2;
        if ((dc2 = GameMidlet.var_dc_b) == null) {
            return 0;
        }
        return dc2.Q;
    }

    public int aa(int n2) {
        dQ[] dQArray = j.var_dQ_arr_a;
        for (int i2 = 0; dQArray != null && i2 < dQArray.length; ++i2) {
            if (dQArray[i2] == null || dQArray[i2].aH != n2) continue;
            return dQArray[i2].bk;
        }
        return -1;
    }

    public void jw() {
        A.a().aK();
    }

    public void bZ(int n2) {
        dP.a().aA(n2);
    }

    public void bY(int n2) {
        aY.a().a((short)n2, 0);
    }

    public boolean aO() {
        return fd.var_dF_e instanceof bb;
    }

    public void cc(int n2) {
        l.a().m(n2);
    }

    public void bX(int n2) {
        aY.a().E(n2, 1);
    }

    public void ax(int n2, int n3) {
        fv.a.Y(n2, n3);
        fv.a.c(n2, n3, 2, 0);
    }

    public int J() {
        if (GameMidlet.l == null) {
            return 0;
        }
        return GameMidlet.l.var_byte_b;
    }

    public void jx() {
        if (fd.var_dF_e == dj.a() && dj.a().b != null) {
            dj.a().b.S();
        }
    }

    public int ar() {
        dc dc2;
        if ((dc2 = GameMidlet.var_dc_b) == null) {
            return 0;
        }
        return dc2.aP;
    }

    public void k(int n2, int n3, int n4) {
        aY.a().a(n2, (byte)n3, n4);
    }

    public String q() {
        if (GameMidlet.l == null) {
            return "";
        }
        return GameMidlet.l.var_java_lang_String_a;
    }
}

