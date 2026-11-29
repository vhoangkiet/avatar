package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public class fv {
    public static fv a;
    static {
        a = new fv();
    }

    public void fg() {
        fd.ev();
    }

    public void fi() {
        eb.a().i();
    }

    public void fk() {
        dI.a().d(1, -1);
    }

    public void j(i i2) {
        dp.var_i_h = i2;
        dk.var_dE_a = i2;
    }

    public void aS(int n2) {
        dx.a().aS = n2;
    }

    public boolean G() {
        return fd.var_dF_e instanceof eb;
    }

    public int g(String string) {
        Vector vector;
        if ((vector = dp.ak) != null) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                er er2 = (er)vector.elementAt(i2);
                if (er2.fc != 0 || er2.O == null || !er2.O.toLowerCase().startsWith(string)) continue;
                return er2.he;
            }
        }
        return -1;
    }

    public void T(int n2) {
        aY.a().T(n2);
    }

    public boolean F() {
        return fd.var_dF_e instanceof dx;
    }

    public int w() {
        return dk.dR;
    }

    public void e(String string) {
        dP.a().p(string);
    }

    public void ff() {
        aO.a().d(2, 0);
    }

    public void eu() {
        fd.eu();
    }

    public void W(int n2, int n3) {
        dP.a().N(n2, n3);
    }

    public Vector d() {
        Vector vector = dk.Y;
        Vector vector2 = new Vector();
        if (vector != null) {
            Vector vector3 = vector;
            synchronized (vector3) {
                for (int i2 = 0; i2 < vector.size(); ++i2) {
                    vector2.addElement(vector.elementAt(i2));
                }
            }
        }
        return vector2;
    }

    public boolean K() {
        if (fd.var_ds_a != null) {
            return true;
        }
        return false;
    }

    public void b(int n2, byte by2, String string) {
        aY.a().a(n2, by2, string);
    }

    public void fj() {
        if (!dw.a().l()) {
            fJ.eA();
            fQ.d(15000L);
        }
    }

    public int y() {
        return GameMidlet.l.ag;
    }

    public boolean D() {
        if (fd.var_dF_e instanceof dx || dk.dR == -1) {
            return true;
        }
        return false;
    }

    public void fh() {
        aY.a().S(GameMidlet.l.ag);
    }

    public boolean L() {
        return fJ.L();
    }

    public void V(int n2, int n3) {
        dk.ea = n2;
        dk.dn = n3;
    }

    public void fd() {
        l.a().q(GameMidlet.l.ag);
    }

    public void fc() {
        dp.aX = (byte)-1;
        dp.f_aY = (byte)-1;
        if (GameMidlet.im == 8) {
            dp.a().cR();
            return;
        }
        aY.a().T(8);
        if (!fE.c(15000L)) {
            dp.a().cR();
        }
    }

    public boolean J() {
        return fd.var_dF_e instanceof s;
    }

    public void Y(int n2, int n3) {
        GameMidlet.l.i(n2, n3);
    }

    public int x() {
        return ((n)GameMidlet.l).L;
    }

    public void fl() {
        aY.a().a(9, (byte)0, 1);
    }

    public int A() {
        return ((dE)GameMidlet.l).I;
    }

    public void X(int n2, int n3) {
        aY.a().E(n2, n3);
    }

    public void F(String string) {
        fd.x(string);
    }

    public boolean a(Object object) {
        dF dF2;
        if ((dF2 = fd.var_dF_e) != null && dF2.f_d != null && dF2.f_d == object && (dF2 instanceof eb || dF2 instanceof dw)) {
            return true;
        }
        return false;
    }

    public boolean I() {
        return fd.var_dF_e instanceof dI;
    }

    public void k(int n2, int n3, int n4) {
        aY.a().a(n2, (byte)n3, n4);
    }

    public int z() {
        return GameMidlet.l.H;
    }

    public void c(int n2, int n3, int n4, int n5) {
        dP.a().b(n2, n3, n4, n5);
    }

    public int B() {
        return dp.var_byte_O;
    }

    public void Z(int n2, int n3) {
        aY.a().F(n2, n3);
    }

    public void fe() {
        aJ.aJ_a().bt();
    }

    public boolean H() {
        return fd.var_dF_e instanceof dw;
    }

    public void aN() {
        s.var_s_a.d(0);
    }

    public void aV(int n2) {
        dP.a().s((byte)n2);
    }

    public int C() {
        return dp.T;
    }

    public boolean E() {
        if (fd.var_av_a != null) {
            return true;
        }
        return false;
    }

    public void aU(int n2) {
        aY.a().X(n2);
    }

    public void aT(int n2) {
        aY.a().i((short)n2);
    }
}

