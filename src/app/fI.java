package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public final class fI
extends g {
    private static fI a;
    static {
    }

    static void fC() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Th\u00eam ho\u1eb7c s\u1eeda TK", new fD()));
        vector.addElement(fI.a("Nh\u1eadp t\u1eeb file n\u1ed9i b\u1ed9", 5));
        vector.addElement(fI.a("Nh\u1eadp t\u1eeb file tr\u00ean m\u00e1y", 7));
        vector.addElement(fI.a("Xu\u1ea5t ra file text", 8));
        vector.addElement(fI.a("X\u00f3a h\u1ebft TK \u0111\u00e3 l\u01b0u", 9));
        vector.addElement(fI.a("X\u00f3a r\u00e1c d\u1eef li\u1ec7u TK", 11));
        vector.addElement(fI.a("Xu\u1ea5t m\u1eabu captcha", 41));
        dr.a().a(vector, 0);
    }

    static String n() {
        return GameMidlet.l.var_java_lang_String_a;
    }

    public static void fB() {
        Vector<G> vector = new Vector<G>();
        if (!fQ.bT && !fQ.cq) {
            dl dl2 = dl.a();
            if (dl2.c.g().length() != 0 && dl2.d.g().length() != 0) {
                vector.addElement(fI.a("L\u01b0u TK hi\u1ec7n t\u1ea1i", 1));
            }
            vector.addElement(new G("Chuy\u1ec3n TK", new fR()));
            vector.addElement(fI.a("Qu\u1ea3n l\u00fd TK", 2));
        } else {
            vector.addElement(fI.a("T\u1eaft Auto", 3));
        }
        vector.addElement(fI.a("Ki\u1ec3u g\u00f5 TV", 4));
        vector.addElement(new G(et.cy, 4));
        vector.addElement(new G(et.bc, 5));
        vector.addElement(new G(et.cA, 9));
        vector.addElement(new G(et.ay, 2));
        dr.a().a(vector, 0);
    }

    public static fI a() {
        if (a == null) {
            a = new fI();
        }
        return a;
    }

    static String m() {
        if (fz.cc) {
            return "Hi\u1ec7n th\u00f4ng tin";
        }
        return "T\u1eaft th\u00f4ng tin";
    }

    public static void fE() {
        Vector<G> vector = new Vector<G>();
        fh fh2 = fi.b();
        if (fh2 != null || hH.aH()) {
            vector.addElement(fI.a("T\u1eaft Auto", 20));
        } else {
            vector.addElement(fI.a("Menu Auto", 22));
            vector.addElement(new G("Auto Nhi\u1ec7m v\u1ee5", new be(){
                @Override
                public void aT() {
                    hT.gm();
                }
            }));
            vector.addElement(new G("Auto S\u1ef1 ki\u1ec7n", new gl()));
            vector.addElement(new G("Auto Nhi\u1ec7m v\u1ee5 c\u1eb7p \u0111\u00f4i", new be(){
                @Override
                public void aT() {
                    fZ.eQ();
                }
            }));
            if (fr.bX) {
                vector.addElement(fI.a("Thu m\u1eabu captcha", 42));
            }
        }
        vector.addElement(fI.a("C\u00e0i \u0111\u1eb7t up thu\u00ea", 23));
        vector.addElement(fI.a(fI.m(), 24));
        if (dk.dR == 13) {
            vector.addElement(fI.a("B\u00e1n h\u1ebft c\u00e1", 25));
        }
        if (fh2 == null) {
            vector.addElement(fI.a("Chuy\u1ec3n map", 26));
        }
        vector.addElement(fI.a("B\u1ecf v\u1eadt ph\u1ea9m", 27));
        vector.addElement(fI.a("Gi\u1eef k\u1ebft n\u1ed1i (" + (fB.cj ? "ON" : "OFF") + ")", 28));
        vector.addElement(fI.a("Danh s\u00e1ch NPC", 29));
        vector.addElement(new G("L\u1ec7nh chat", new be(){
            @Override
            public void aT() {
                fp.eY();
            }
        }));
        vector.addElement(fI.a("Ki\u1ec3u g\u00f5 TV", 4));
        if (dk.dR != 25 && dp.aj != null && dp.aj.size() > 0) {
            for (int i2 = 0; i2 < dp.aj.size(); ++i2) {
                vector.addElement(new G(((er)dp.aj.elementAt((int)i2)).O, 2, i2));
            }
        }
        vector.addElement(fI.a("\u0110\u0103ng xu\u1ea5t", 30));
        if (fh2 == null) {
            vector.addElement(new G(et.ay, 2, dp.a()));
        }
        dr.a().a(vector, 0);
    }

    public static void m(Vector vector) {
        if (fi.b() != null) {
            vector.addElement(fI.a("T\u1eaft Auto", 20));
        } else {
            vector.addElement(fI.a("Menu Auto", 22));
        }
        vector.addElement(fI.a("C\u00e0i \u0111\u1eb7t up thu\u00ea", 23));
        vector.addElement(fI.a(fI.m(), 24));
        vector.addElement(fI.a("Ki\u1ec3u g\u00f5 TV", 4));
    }

    static void fG() {
        Vector<G> vector = new Vector<G>();
        int n2 = fO.s();
        for (int i2 = 0; i2 < n2; ++i2) {
            vector.addElement(new G(fO.g(i2), new a(fO.p(i2))));
        }
        if (n2 > 0) {
            vector.addElement(fI.a("X\u00f3a h\u1ebft danh s\u00e1ch", 40));
        }
        vector.addElement(fI.a((fO.co ? "T\u1eaft" : "B\u1eadt") + " thu th\u1eadp NPC", 39));
        dr.a().a(vector, 2);
    }

    @Override
    public final void d(int n2) {
        try {
            this.aX(n2);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    static void fF() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < fE.D.length; ++i2) {
            vector.addElement(new G("ID " + fE.D[i2] + ": " + fE.Q[i2], new fE(fE.D[i2])));
        }
        dr.a().a(vector, 2);
    }

    private void aX(int n2) {
        switch (n2) {
            case 1: {
                this.fH();
                return;
            }
            case 2: {
                fI.fC();
                return;
            }
            case 3: {
                fQ.fL();
                return;
            }
            case 4: {
                fI.fD();
                return;
            }
            case 5: {
                fM.a("M\u1edf file game n\u00e0y b\u1eb1ng WinRAR, k\u00e9o th\u1ea3 file acc.txt v\u00e0o. Sau \u0111\u00f3 quay l\u1ea1i \u0111\u00e2y b\u1ea5m n\u00fat b\u00ean d\u01b0\u1edbi!", fI.a("Nh\u1eadp d\u1eef li\u1ec7u", 6), fd.ah);
                return;
            }
            case 6: {
                ff.dl();
                String string = fu.d("/acc.txt");
                if (string != null && string.trim().length() != 0) {
                    ff.e(string);
                    fL.K("Nh\u1eadp d\u1eef li\u1ec7u th\u00e0nh c\u00f4ng! C\u1ea3nh b\u00e1o: h\u00e3y tho\u00e1t game v\u00e0 m\u1edf file game n\u00e0y b\u1eb1ng WinRAR x\u00f3a file acc.txt \u0111i \u0111\u1ec3 tr\u00e1nh l\u1ed9 TK");
                    return;
                }
                fL.K("Nh\u1eadp d\u1eef li\u1ec7u th\u1ea5t b\u1ea1i! File acc.txt tr\u1ed1ng r\u1ed7ng.");
                return;
            }
            case 7: {
                new ft(false).fb();
                return;
            }
            case 8: {
                new ft(true).fb();
                return;
            }
            case 9: {
                if (ff.s() > 0) {
                    fM.a("C\u1ea3nh b\u00e1o! Thao t\u00e1c n\u00e0y s\u1ebd X\u00f3a H\u1ebft danh s\u00e1ch t\u00e0i kho\u1ea3n \u0111\u00e3 l\u01b0u v\u00e0 d\u1eef li\u1ec7u up thu\u00ea c\u1ee7a nh\u1eefng acc n\u00e0y bao g\u1ed3m ng\u00e0y up, xu up \u0111\u01b0\u1ee3c,... D\u1eef li\u1ec7u \u0111\u00e3 x\u00f3a s\u1ebd kh\u00f4ng th\u1ec3 kh\u00f4i ph\u1ee5c. B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n x\u00f3a kh\u00f4ng?", fI.a("\u0110\u1ed3ng \u00fd", 10), new G("Kh\u00f4ng", -1));
                    return;
                }
                fL.K("Hi\u1ec7n ch\u01b0a c\u00f3 t\u00e0i kho\u1ea3n n\u00e0o \u0111\u01b0\u1ee3c l\u01b0u");
                return;
            }
            case 10: {
                fd.eu();
                ff.dl();
                ff.ez();
                fL.K("\u0110\u00e3 x\u00f3a h\u1ebft danh s\u00e1ch t\u00e0i kho\u1ea3n!");
                return;
            }
            case 11: {
                fM.a("C\u1ea3nh b\u00e1o! Thao t\u00e1c n\u00e0y s\u1ebd x\u00f3a d\u1eef li\u1ec7u up thu\u00ea c\u1ee7a nh\u1eefng acc Kh\u00f4ng N\u1eb1m Trong danh s\u00e1ch t\u00e0i kho\u1ea3n \u0111\u00e3 l\u01b0u bao g\u1ed3m ng\u00e0y up, xu up \u0111\u01b0\u1ee3c,... D\u1eef li\u1ec7u \u0111\u00e3 x\u00f3a s\u1ebd kh\u00f4ng th\u1ec3 kh\u00f4i ph\u1ee5c. B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n x\u00f3a kh\u00f4ng?", fI.a("\u0110\u1ed3ng \u00fd", 12), new G("Kh\u00f4ng", -1));
                return;
            }
            case 12: {
                fd.eu();
                ff.dl();
                int n3 = ff.t();
                fL.K("\u0110\u00e3 x\u00f3a d\u1eef li\u1ec7u up thu\u00ea c\u1ee7a " + n3 + " acc kh\u00f4ng n\u1eb1m trong danh s\u00e1ch t\u00e0i kho\u1ea3n \u0111\u00e3 l\u01b0u!");
                return;
            }
            case 14: 
            case 15: 
            case 16: {
                fT.bk(n2 - 14);
                return;
            }
            case 20: {
                hH.iV();
                hu.iV();
                hy.iV();
                fi.eL();
                gd.fS();
                fV.fS();
                fL.J("T\u1eaft auto");
                return;
            }
            case 21: {
                fj.eR();
                return;
            }
            case 22: {
                fj.eQ();
                return;
            }
            case 23: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(fI.a("C\u00e0i xu c\u1ea7n up", 31));
                vector.addElement(fI.a("C\u00e0i s\u1ed1 ng\u00e0y up", 32));
                vector.addElement(fI.a("Reset d\u1eef li\u1ec7u", 33));
                dr.a().a(vector, 0);
                return;
            }
            case 24: {
                fz.cc = !fz.cc ? true : false;
                return;
            }
            case 25: {
                fv.a.fl();
                return;
            }
            case 26: {
                fI.fF();
                return;
            }
            case 27: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G("B\u1ecf h\u1ebft m\u1ed3i c\u00e2u", new fs(1)));
                vector.addElement(new G("B\u1ecf h\u1ebft KCX", new fs(3)));
                vector.addElement(new G("B\u1ecf h\u1ebft NHB", new fs(4)));
                dr.a().a(vector, 0);
                return;
            }
            case 28: {
                fB.cj = !fB.cj ? true : false;
                return;
            }
            case 29: {
                fI.fG();
                return;
            }
            case 30: {
                fJ.eA();
                return;
            }
            case 31: {
                fd.var_dd_a.a("C\u00e0i s\u1ed1 xu c\u1ea7n up cho id (" + fI.n() + "):", new b(true), 1);
                if (fS.iQ <= 0) break;
                fd.var_dd_a.m(String.valueOf(fS.iQ));
                return;
            }
            case 32: {
                fd.var_dd_a.a("C\u00e0i s\u1ed1 ng\u00e0y c\u1ea7n up cho id (" + fI.n() + "):", new b(false), 1);
                if (fS.iP <= 0) break;
                fd.var_dd_a.m(String.valueOf(fS.iP));
                return;
            }
            case 33: {
                fM.a("B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n reset c\u00e0i \u0111\u1eb7t cho id (" + fI.n() + ") kh\u00f4ng?", fI.a("OK", 34), new G("Kh\u00f4ng", -1));
                return;
            }
            case 34: {
                fS.bd(GameMidlet.l.var_int_arr_b[0]);
                return;
            }
            case 38: {
                fv.a.fh();
                return;
            }
            case 39: {
                fO.co = !fO.co ? true : false;
                return;
            }
            case 40: {
                fO.dR();
                return;
            }
            case 41: {
                fn.eX();
                return;
            }
            case 42: {
                fi.void_a(new fm());
            }
        }
    }

    static G a(String string, int n2) {
        return new G(string, n2, fI.a());
    }

    public static void n(Vector vector) {
        if (fi.b() != null) {
            vector.addElement(fI.a("T\u1eaft Auto", 20));
        } else {
            vector.addElement(new G("Auto x\u1ebfp KC", new fj.a(3)));
        }
        vector.addElement(new G("Auto Farm", new fj.a(5)));
        vector.addElement(new G("Auto b\u00e1n \u0111\u00e1", new fj.a(15)));
        vector.addElement(fI.a("B\u1ecf v\u1eadt ph\u1ea9m", 27));
        vector.addElement(fI.a("R\u01b0\u01a1ng \u0111\u1ed3", 38));
        vector.addElement(fI.a(fI.m(), 24));
    }

    private void fH() {
        dl dl2 = dl.a();
        String string = dl2.c.g();
        String string2 = dl2.d.g();
        ff.dl();
        switch (ff.int_a(string, string2)) {
            case 0: {
                fL.K("B\u1ea1n ch\u01b0a nh\u1eadp t\u00e0i kho\u1ea3n ho\u1eb7c m\u1eadt kh\u1ea9u!");
                return;
            }
            case 1: {
                fL.K("Th\u00eam t\u00e0i kho\u1ea3n (" + string + ") th\u00e0nh c\u00f4ng!");
                return;
            }
            case 2: {
                fL.K("T\u00e0i kho\u1ea3n (" + ff.b(ff.d(string)) + ") \u0111\u00e3 t\u1ed3n t\u1ea1i!");
                return;
            }
        }
        fL.K("S\u1eeda t\u00e0i kho\u1ea3n (" + string + ") th\u00e0nh c\u00f4ng!");
    }

    static void fD() {
        int n2 = fT.G();
        Vector<G> vector = new Vector<G>();
        vector.addElement(fI.a("Telex" + (n2 == 1 ? " (ON)" : ""), 15));
        vector.addElement(fI.a("VNI" + (n2 == 2 ? " (ON)" : ""), 16));
        vector.addElement(fI.a("M\u1eb7c \u0111\u1ecbnh" + (n2 == 0 ? " (ON)" : ""), 14));
        dr.a().a(vector, 2);
    }

    static final class a
    implements be {
        private final int iM;
        a(int n2) {
            this.iM = n2;
        }

        @Override
        public final void aT() {
            fv.a.aU(this.iM);
        }
    }

    static final class b
    implements be {
        private final boolean cn;
        b(boolean bl2) {
            this.cn = bl2;
        }

        @Override
        public final void aT() {
            String string = fd.var_dd_a.java_lang_String_b();
            fd.var_av_a = null;
            try {
                int n2 = Integer.parseInt(string.trim());
                if (this.cn) {
                    fS.bb(n2);
                    return;
                }
                fS.bc(n2);
                return;
            }
            catch (NumberFormatException numberFormatException) {
                return;
            }
        }
    }
}

