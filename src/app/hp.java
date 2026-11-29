package app;
/*
 * Decompiled with CFR 0.152.
 */
public class hp {
    public static hp a;
    public static volatile int[] aj;
    public static final fU B;

    static {
        a = new hp();
        B = new fU();
    }

    public void aJ() {
        A.a().aJ();
    }

    public boolean aE() {
        hq.a var1_1;
        if ((var1_1 = hq.var_fk$3_a) == null) {
            return false;
        }
        var1_1.eU();
        return true;
    }

    public void iN() {
        s.var_s_a.d(2, 0);
    }

    public void iP() {
        A.a().g(s.T);
    }

    public void iR() {
        fd.ev();
        dI.a().cZ = 2;
        aY.a().T(3);
        dp.f_aY = (byte)2;
    }

    public int B() {
        return dp.var_byte_O;
    }

    public boolean aA() {
        return fd.var_dF_e instanceof r;
    }

    public int[] d(int n2) {
        i i2;
        if ((i2 = dk.b(n2)) == null) {
            return null;
        }
        int[] nArray = new int[2];
        nArray[0] = i2.H;
        nArray[1] = ((dE)i2).I;
        return nArray;
    }

    public boolean az() {
        return fd.var_dF_e instanceof ei;
    }

    public void iS() {
        dk.ea = 258;
        dk.dn = 156;
        fd.ev();
        dp.bc = (byte)1;
        aY.a().i((short)4);
    }

    public String n(int n2) {
        i i2;
        if ((i2 = dk.b(n2)) == null) {
            return null;
        }
        return i2.var_java_lang_String_a;
    }

    public boolean J() {
        if (fd.var_dF_e instanceof s || fv.a.a(s.var_s_a) || fv.a.a(ax.a())) {
            return true;
        }
        return false;
    }

    public boolean aC() {
        return fd.var_dF_e instanceof dI;
    }

    public boolean ay() {
        return fd.var_dF_e instanceof aJ;
    }

    public void bM(int n2) {
        dP.a().s((byte)n2);
    }

    public static void c(int[] nArray) {
        aj = nArray;
        B.fR();
    }

    public boolean A(int n2, int n3) {
        hq.a var3_3;
        if ((var3_3 = hq.var_fk$3_a) != null && var3_3.l(n2, n3)) {
            return true;
        }
        return false;
    }

    public void iT() {
        ax.a().d(21, 0);
    }

    public void iO() {
        s.var_s_a.d(5, 0);
    }

    public boolean aB() {
        return s.var_boolean_u;
    }

    public void aN() {
        s.var_s_a.d(0);
    }

    public void iQ() {
        fd.ev();
        fd.var_w_a.var_boolean_z = false;
        A.a().aI();
    }

    public boolean aD() {
        hq.a var1_1;
        if ((var1_1 = hq.var_fk$3_a) != null && var1_1.x()) {
            return true;
        }
        return false;
    }

    public short[] a(dZ[][] dZArray) {
        short[] sArray = new short[64];
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 8; ++i3) {
                sArray[(i2 << 3) + i3] = dZArray[i2][i3].J;
            }
        }
        return sArray;
    }

    public void at(int n2, int n3) {
        dP.a().j(n2, 0, n3);
    }

    public boolean y() {
        hq.a var1_1;
        if ((var1_1 = hq.var_fk$3_a) != null && var1_1.y()) {
            return true;
        }
        return false;
    }

    public boolean ax() {
        return fd.var_dF_e instanceof dp;
    }
}

