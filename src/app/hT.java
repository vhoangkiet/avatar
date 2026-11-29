package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hT {
    static {
    }

    public static String p(int n2) {
        return (hN.ap() == n2 ? "T\u1eaft Auto: " : "B\u1eadt Auto: ") + hN.q(n2);
    }

    public static void jI() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(hN.ap() == 16 ? "T\u1eaft Auto" : "B\u1eadt Auto", new b(16)));
        vector.addElement(new G("C\u00e0i \u0111\u1eb7t", new a(1)));
        dr.a().a(vector, 0);
    }

    public static void gm() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("C\u00e0i \u0111\u1eb7t", new a(0)));
        vector.addElement(new G("Nhi\u1ec7m v\u1ee5 h\u1eb1ng ng\u00e0y (L\u1ec5 h\u1ed9i)", new a(2)));
        vector.addElement(new G("B\u1eadt Auto: Nhi\u1ec7m v\u1ee5 Hugo", new b(17)));
        for (int i2 = 0; i2 < hN.al.length; ++i2) {
            int n2 = hN.al[i2];
            if (hN.aq[i2].length() <= 0) continue;
            vector.addElement(new G(hT.p(n2), new b(n2)));
        }
        if (fr.bX) {
            vector.addElement(new G("Ghi l\u1eddi NPC nhi\u1ec7m v\u1ee5", new a(3)));
        }
        dr.a().a(vector, 0);
    }

    static final class a
    implements be {
        private final int nr;

        a(int n2) {
            this.nr = n2;
        }

        @Override
        public final void aT() {
            switch (this.nr) {
                case 0: {
                    hQ.jC();
                    return;
                }
                case 1: {
                    hQ.jD();
                    return;
                }
                case 2: {
                    hT.jI();
                    return;
                }
                case 3: {
                    hP.jA();
                }
            }
        }
    }

    static final class b
    implements be {
        private final int ns;
        b(int n2) {
            this.ns = n2;
        }

        @Override
        public final void aT() {
            hN.bU(this.ns);
        }
    }
}

