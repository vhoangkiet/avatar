package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public final class fj
implements be {
    private final int ip;

    private fj(int n2) {
        this.ip = n2;
    }

    static {
    }

    static void aR(int n2) {
        if (!fk.l(n2)) {
            fL.K("Ch\u1ee9c n\u0103ng n\u00e0y ch\u01b0a l\u00e0m xong, ch\u01b0a d\u00f9ng \u0111\u01b0\u1ee3c.");
        }
    }

    @Override
    public final void aT() {
        fj.aR(this.ip);
    }

    static G a(String string, int n2) {
        return new G(string, fj.a(n2));
    }

    public static void eS() {
        new a(10).aT();
    }

    public static void eT() {
        new a(31).aT();
    }

    public static be a(int n2) {
        return new fj(n2);
    }

    public static void eQ() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Auto C\u00e2u C\u00e1", new a(1)));
        vector.addElement(new G("Auto kim C\u01b0\u01a1ng", new a(3)));
        vector.addElement(new G("Auto Farm", new a(5)));
        vector.addElement(new G("N\u00f4ng tr\u1ea1i chuy\u1ec3n acc", new a(37)));
        vector.addElement(new G("Auto Anh Vi\u1ec7t", new a(7)));
        vector.addElement(new G("Auto T\u00ecm NPC", new a(10)));
        vector.addElement(new G("Auto D\u00f9ng V\u1eadt Ph\u1ea9m", new a(12)));
        vector.addElement(new G("Auto B\u00e1n \u0110\u00e1", new a(15)));
        if (fd.var_dF_e == dp.a()) {
            vector.addElement(fj.a("Auto H\u00f4n", 17));
            vector.addElement(fj.a("Auto \u0110\u00e1nh", 18));
        }
        vector.addElement(new G("Auto TX", new a(19)));
        vector.addElement(fj.a("Auto Click", 21));
        vector.addElement(fj.a("Auto cho \u0103n xin", 22));
        vector.addElement(new G("Treo nick vs farm", new a(23)));
        vector.addElement(new G("Farm gi\u00fap b\u1ea1n b\u00e8", new a(25)));
        if (GameMidlet.l.var_short_s != -1) {
            vector.addElement(fj.a("Farm gi\u00fap " + (GameMidlet.l.var_byte_b == 1 ? "v\u1ee3" : "ch\u1ed3ng"), 27));
        }
        vector.addElement(new G("Auto Ai C\u1eadp", new a(28)));
        vector.addElement(fj.a("H\u00f4 phong ho\u00e1n v\u0169", 30));
        vector.addElement(new G("Bi\u1ebfn h\u00ecnh Kirby", new a(31)));
        vector.addElement(new G("Auto \u0111ua pet", new a(34)));
        dr.a().a(vector, 0);
    }

    public static void eR() {
        fj.aR(36);
    }

    static void U(int n2, int n3) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(fj.a("B\u1eadt Auto", n2));
        vector.addElement(fj.a("C\u00e0i \u0111\u1eb7t", n3));
        dr.a().a(vector, 0);
    }

    static final class a
    implements be {
        private final int iq;
        a(int n2) {
            this.iq = n2;
        }

        static {
        }

        @Override
        public final void aT() {
            switch (this.iq) {
                case 7: {
                    Vector<G> vector = new Vector<G>();
                    vector.addElement(fj.a("Ti\u1ebfng Anh", 7));
                    vector.addElement(fj.a("Ti\u1ebfng Vi\u1ec7t", 8));
                    vector.addElement(fj.a("Reset d\u1eef li\u1ec7u", 9));
                    dr.a().a(vector, 0);
                    return;
                }
                case 12: {
                    Vector<G> vector = new Vector<G>();
                    vector.addElement(fj.a("B\u1eadt auto", 12));
                    vector.addElement(fj.a("D.s t\u1ef1 d\u00f9ng", 13));
                    vector.addElement(fj.a("D.s t\u1ef1 b\u1ecf", 14));
                    dr.a().a(vector, 0);
                    return;
                }
                case 31: {
                    Vector<G> vector = new Vector<G>();
                    vector.addElement(fj.a("L\u1ef1a ch\u1ecdn", 31));
                    vector.addElement(fj.a("Xem tr\u01b0\u1edbc", 32));
                    vector.addElement(fj.a("Qu\u00e3ng ngh\u1ec9: " + gT.aF, 33));
                    dr.a().a(vector, 0);
                    return;
                }
            }
            fj.U(this.iq, this.iq + 1);
        }
    }
}

