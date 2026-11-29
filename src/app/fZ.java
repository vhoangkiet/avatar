package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class fZ
implements be {
    private final int jx;
    private fZ(int n2) {
        this.jx = n2;
    }

    static {
    }

    @Override
    public final void aT() {
        switch (this.jx) {
            case 0: {
                fY.eQ();
                return;
            }
            case 1: {
                if (fV.fV_a() != null) {
                    fi.eL();
                    fV.fS();
                    fL.J("T\u1eaft auto");
                    return;
                }
                fV.aD();
                return;
            }
            case 2: {
                int n2 = fX.k(fW.b.q());
                fL.K("\u0110\u00e3 x\u00f3a d\u1eef li\u1ec7u cache h\u00f4m nay (" + n2 + " m\u1ee5c)");
            }
        }
    }

    public static void eQ() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("C\u00e0i \u0111\u1eb7t nhi\u1ec7m v\u1ee5", new fZ(0)));
        vector.addElement(new G(fV.fV_a() != null ? "T\u1eaft Auto" : "B\u1eadt Auto", new fZ(1)));
        vector.addElement(new G("X\u00f3a d\u1eef li\u1ec7u cache", new fZ(2)));
        dr.a().a(vector, 0);
    }
}

