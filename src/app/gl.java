package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class gl
implements be {
    private final int kb;
    public gl() {
        this(-1);
    }

    private gl(int n2) {
        this.kb = n2;
    }

    static {
    }

    @Override
    public final void aT() {
        switch (this.kb) {
            case 0: {
                gi.eQ();
                return;
            }
            case 2: {
                fj.eS();
                return;
            }
            case 1: {
                gl.gn();
                return;
            }
        }
        gl.gm();
    }

    public static void gm() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("C\u00e0i \u0111\u1eb7t", new gl(0)));
        vector.addElement(new G(gd.O() ? "T\u1eaft Auto: S\u1ef1 ki\u1ec7n" : "B\u1eadt Auto: S\u1ef1 ki\u1ec7n", new gl(1)));
        vector.addElement(new G("Auto T\u00ecm NPC", new gl(2)));
        dr.a().a(vector, 0);
    }

    public static void gn() {
        if (fi.b() == null) {
            gd.aD();
            return;
        }
        fi.eL();
        gd.fS();
    }
}

