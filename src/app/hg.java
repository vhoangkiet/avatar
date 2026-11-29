package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public class hg {
    public static hg a;
    static {
        a = new hg();
    }

    public boolean V() {
        return en.a().o();
    }

    public void bI(int n2) {
        dp.aj(n2);
    }

    public int J() {
        return GameMidlet.l.var_byte_b;
    }

    public void aK() {
        A.a().aK();
    }

    public void hp() {
        dj.ci();
    }

    public void ar(int n2, int n3) {
        aK.a().f(aJ.co, n2, n3);
    }

    public b[] b_arr_a() {
        Object[] objectArray = hg.a(aJ.J);
        b[] bArray = new b[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            bArray[i2] = (b)objectArray[i2];
        }
        return bArray;
    }

    public n b(String string) {
        Object[] objectArray = hg.a(dk.Y);
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            n n2 = (n)objectArray[i2];
            if (n2 == null || n2.var_java_lang_String_a == null || !n2.var_java_lang_String_a.toLowerCase().equals(string)) continue;
            return n2;
        }
        return null;
    }

    public void p(int n2, int n3, int n4) {
        aK.a().a((short)n2, (byte)n3, n4);
    }

    public boolean af() {
        if (dj.W != null) {
            return true;
        }
        return false;
    }

    public int K() {
        return GameMidlet.l.var_int_arr_b[0];
    }

    public void ih() {
        aJ.aJ_a().bt();
    }

    public void bF(int n2) {
        dP.a().i(n2, 0, 0);
    }

    public void bp(int n2) {
        aJ.aJ_a().c(n2, true);
    }

    public void bG(int n2) {
        dP.a().j(n2, 0, 0);
    }

    public int ak() {
        return GameMidlet.var_dc_b.aN;
    }

    public boolean ag() {
        if (fd.var_dF_e == dj.a()) {
            return true;
        }
        return false;
    }

    public int V(int n2) {
        aH aH2;
        if ((aH2 = aJ.aH_a(n2)) == null) {
            return 0;
        }
        return aH2.cm;
    }

    public void q(int n2, int n3, int n4) {
        short[] sArray = dk.q;
        int n5 = n3 * dk.aB + n2;
        if (sArray != null && n5 >= 0 && n5 < sArray.length) {
            sArray[n5] = (short)n4;
        }
    }

    public String A() {
        if (fd.var_dF_e instanceof aJ) {
            return aJ.aJ_a().var_java_lang_String_r;
        }
        return null;
    }

    public int W(int n2) {
        aH aH2;
        if ((aH2 = aJ.aH_a(n2)) == null) {
            return 0;
        }
        return aH2.cn;
    }

    public void ho() {
        if (dj.a().b != null) {
            dj.a().b.S();
        }
    }

    static Object[] a(Vector vector) {
        if (vector == null) {
            return new Object[0];
        }
        Vector vector2 = vector;
        synchronized (vector2) {
            Object[] objectArray = new Object[vector.size()];
            vector.copyInto(objectArray);
            return objectArray;
        }
    }

    public i[] i_arr_a() {
        Object[] objectArray = hg.a(dj.W);
        i[] iArray = new i[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            iArray[i2] = (i)objectArray[i2];
        }
        return iArray;
    }

    public boolean H(int n2) {
        if (aJ.aH_a(n2) != null) {
            return true;
        }
        return false;
    }

    public int M() {
        return GameMidlet.l.K;
    }

    public C[] C_arr_a() {
        Object[] objectArray = hg.a(aJ.D);
        C[] cArray = new C[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            cArray[i2] = (C)objectArray[i2];
        }
        return cArray;
    }

    public void bH(int n2) {
        dP.a().l((short)n2);
    }

    public int al() {
        return GameMidlet.l.var_short_s;
    }

    public void a(b b2, String string) {
        if (b2 != null && string != null && !string.equals("")) {
            b2.var_D_a = null;
            b2.a(50, string, (byte)0);
        }
    }

    public int U(int n2) {
        Object[] objectArray = hg.a(aJ.B);
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            df df2 = (df)objectArray[i2];
            if (df2 == null || df2.V != n2) continue;
            return df2.l;
        }
        return 0;
    }

    public int T() {
        return GameMidlet.l.var_int_arr_b[2];
    }
}

