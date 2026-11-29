package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class gD {
    private static String[][] q;
    static {
        String[][] stringArrayArray = new String[2][];
        String[] stringArray = new String[2];
        stringArray[0] = "T\u1eeb \u00f4:";
        stringArray[1] = "";
        stringArrayArray[0] = stringArray;
        String[] stringArray2 = new String[2];
        stringArray2[0] = "\u0110\u1ebfn \u00f4:";
        stringArray2[1] = "";
        stringArrayArray[1] = stringArray2;
        q = stringArrayArray;
    }

    public static void gJ() {
        gC.a(new gC(1));
    }

    static void gU() {
        gD.a("C\u00f3", "C\u00f3 c\u00e2y \u0111\u00e3 \u0111\u1ebfn gi\u1edd thu ho\u1ea1ch!\nThu ho\u1ea1ch ngay kh\u00f4ng?", (be)new i(new gC(6)));
    }

    public static void gR() {
        if (fi.b() == null) {
            Vector<b> vector = new Vector<b>();
            Vector vector2 = aJ.B;
            for (int i2 = 0; vector2 != null && i2 < vector2.size(); ++i2) {
                aH aH2;
                df df2 = (df)vector2.elementAt(i2);
                if (df2 == null || df2.V != 111 && df2.V != 112 || (aH2 = aJ.aH_a(df2.V)) == null) continue;
                vector.addElement(new b(aH2.b + "(" + df2.l + ")", new i(new gC(4, 0, 0, df2.V)), aH2));
            }
            if (vector.size() > 0) {
                aJ.e(vector);
                return;
            }
            gD.a("C\u00f3", "Kho \u0111\u00e3 h\u1ebft ph\u00e2n b\u00f3n\nB\u1ea1n c\u00f3 mu\u1ed1n mua th\u00eam?", (be)new d());
        }
    }

    static void a(String string, String string2, be be2) {
        if (fd.var_dD_a != null) {
            Vector<G> vector = new Vector<G>();
            vector.addElement(new G(string, be2));
            vector.addElement(fd.ah);
            fd.a(string2, vector);
        }
    }

    static void gS() {
        gD.a("\u0110\u1ed3ng \u00fd", "\u0110\u00e3 l\u00e0m \u0111\u1ea5t xong! Gieo h\u1ea1t lu\u00f4n?", (be)new c());
    }

    public static void gQ() {
        if (fi.b() == null) {
            Vector<j> vector = new Vector<j>();
            Vector vector2 = aJ.c();
            for (int i2 = 0; vector2 != null && i2 < vector2.size(); ++i2) {
                df df2 = (df)vector2.elementAt(i2);
                if (df2 == null || aG.ez_a((int)df2.V) == null) continue;
                vector.addElement(new j(df2.var_java_lang_String_a + "(" + df2.l + ")", new e(df2.V, df2.var_java_lang_String_a), (int)df2.V));
            }
            if (vector.size() > 0) {
                aJ.e(vector);
                return;
            }
            gD.a("C\u00f3", "Kho \u0111\u00e3 h\u1ebft gi\u1ed1ng!\nV\u00e0o c\u1eeda h\u00e0ng mua th\u00eam?", (be)new d());
        }
    }

    public static void gN() {
        gC.a(new gC(9));
    }

    static void a(String string, gC gC2) {
        gD.a("C\u00f3", string, (be)new i(gC2));
    }

    public static int u(String string) {
        if (string.equals("")) {
            return 0;
        }
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    public static void n(boolean bl2) {
        if (fi.b() == null) {
            Vector<G> vector = new Vector<G>();
            if (bl2) {
                vector.addElement(gD.b("bo.png", "B\u00e1n b\u00f2", 51));
                vector.addElement(gD.b("cuu.png", "B\u00e1n c\u1eebu", 55));
                vector.addElement(gD.b("de.png", "B\u00e1n d\u00ea", 60));
                vector.addElement(gD.b("ban.png", "B\u00e1n h\u1ebft", -2));
            } else {
                vector.addElement(gD.b("ga.png", "B\u00e1n g\u00e0", 50));
                vector.addElement(gD.b("vit.png", "B\u00e1n v\u1ecbt", 56));
                vector.addElement(gD.b("ca.png", "B\u00e1n c\u00e1", 54));
                vector.addElement(gD.b("rua.png", "B\u00e1n r\u00f9a", 59));
                vector.addElement(gD.b("heo.png", "B\u00e1n heo", 52));
                vector.addElement(gD.b("trau.png", "B\u00e1n tr\u00e2u", 58));
                vector.addElement(gD.b("tho.png", "B\u00e1n th\u1ecf", 61));
                vector.addElement(gD.b("ban.png", "B\u00e1n h\u1ebft", -1));
            }
            aJ.e(vector);
        }
    }

    public static void gK() {
        gC.a(new gC(5));
    }

    static void b(String string, G g2, G g3) {
        be cfr_ignored_0 = g2.var_be_a;
        if (fd.var_dD_a != null) {
            Vector<G> vector = new Vector<G>();
            vector.addElement(g2);
            vector.addElement(g3);
            vector.addElement(fd.ah);
            fd.a(string, vector);
        }
    }

    static void c(String string, G g2, G g3) {
        be cfr_ignored_0 = g2.var_be_a;
        if (fd.var_dD_a != null) {
            Vector<G> vector = new Vector<G>();
            vector.addElement(g2);
            vector.addElement(g3);
            fd.a(string, vector);
        }
    }

    public static String l(int n2) {
        if (n2 == -1) {
            return "t\u1ea5t c\u1ea3 v\u1eadt nu\u00f4i xu";
        }
        if (n2 == -2) {
            return "t\u1ea5t c\u1ea3 v\u1eadt nu\u00f4i l\u01b0\u1ee3ng";
        }
        app.d d2 = aG.d_a(n2);
        if (d2 == null) {
            return null;
        }
        return d2.var_java_lang_String_a;
    }

    static void a(String string, eu[] euArray, be be2) {
        de de2 = de.a();
        de2.a(euArray, string, q, new G(et.dr, be2));
        de2.a = new G(et.ae, new a());
        fd.var_aF_a = de2;
    }

    static void by(int n2) {
        gD.b("B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n b\u00e1n " + gD.l(n2) + "?", new G("B\u00e1n \u0111\u00e3 l\u1edbn", new i(gC.a(n2, false))), new G("B\u00e1n h\u1ebft", new i(gC.a(n2, true))));
    }

    static void al(int n2, int n3) {
        gD.a("\u0110\u1ed3ng \u00fd", "B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n " + gD.c(n2, n3) + "?\n(C\u00e2y c\u0169 s\u1ebd b\u1ecb ph\u00e1 n\u1ebfu c\u00f3)", (be)new i(new gC(2, n2, n3, -1)));
    }

    public static String c(int n2, int n3) {
        if (n2 == 0 && n3 == 0) {
            return "cu\u1ed1c h\u1ebft \u0111\u1ea5t";
        }
        if (n2 > 0 && n3 == 0) {
            return "l\u00e0m \u0111\u1ea5t t\u1eeb \u00f4 " + n2 + " \u0111\u1ebfn h\u1ebft";
        }
        if (n2 == 0 && n3 > 0) {
            return "l\u00e0m \u0111\u1ea5t t\u1eeb \u00f4 1 \u0111\u1ebfn \u00f4 ".concat(String.valueOf(n3));
        }
        return "l\u00e0m \u0111\u1ea5t t\u1eeb \u00f4 " + n2 + " \u0111\u1ebfn \u00f4 " + n3;
    }

    public static void gO() {
        gC.a(new gC(10));
    }

    static void gT() {
        gD.c("\u0110\u00e3 thu ho\u1ea1ch xong!\nGieo h\u1ea1t lu\u00f4n kh\u00f4ng?", new G("Gieo l\u1ea1i", new i(new gC(3, 0, 0, -1))), new G("Gieo m\u1edbi", new c()));
    }

    static eu[] a() {
        eu[] euArray = new eu[2];
        for (int i2 = 0; i2 < euArray.length; ++i2) {
            euArray[i2] = new eu();
            euArray[i2].aQ(1);
        }
        euArray[0].g(true);
        return euArray;
    }

    public static void gu() {
        gC.a(new gC(6));
    }

    public static void gL() {
        gC.a(new gC(7));
    }

    public static void gM() {
        gC.a(new gC(8));
    }

    static G b(String string, String string2, int n2) {
        return new gz.b(string, string2, new f(n2));
    }

    public static void gP() {
        if (fi.b() == null) {
            eu[] euArray = gD.a();
            gD.a(et.cd, euArray, (be)new h(euArray));
        }
    }

    static final class h
    implements be {
        private eu[] f;
        h(eu[] euArray) {
            this.f = euArray;
        }

        static {
        }

        @Override
        public final void aT() {
            String string = this.f[0].g().trim();
            String string2 = this.f[1].g().trim();
            if (string.equals("") && string2.equals("")) {
                fd.var_aF_a = null;
                gD.al(0, 0);
                return;
            }
            int n2 = gD.u(string);
            int n3 = gD.u(string2);
            if (n2 >= 0 && n3 >= 0) {
                fd.var_aF_a = null;
                gD.al(n2, n3 < n2 ? 0 : n3);
                return;
            }
            fL.K("Vui l\u00f2ng nh\u1eadp \u0111\u00fang ho\u1eb7c \u0111\u1ec3 tr\u1ed1ng \u0111\u1ec3 cu\u1ed1c h\u1ebft!");
        }

    }

    static final class i
    implements be {
        private gC a;
        i(gC gC2) {
            this.a = gC2;
        }

        @Override
        public final void aT() {
            gC.a(this.a);
        }
    }

    static final class j
    extends G {
        private int la;
        j(String string, be be2, int n2) {
            super(string, be2);
            this.la = n2;
        }

        static {
        }

        @Override
        public final void b(Graphics graphics, int n2, int n3) {
            ez ez2;
            if ((ez2 = aG.ez_a(this.la)) != null) {
                ez2.o(graphics, 7, n2, n3, 3);
                return;
            }
            super.b(graphics, n2, n3);
        }

    }

    static final class e
    implements be {
        private int la;
        private String a;

        e(int n2, String string) {
            this.la = n2;
            this.a = string;
        }

        @Override
        public final void aT() {
            eu[] euArray = gD.a();
            gD.a(this.a, euArray, (be)new g(euArray, this.la));
        }
    }

    static final class d
    implements be {
        d() {
        }

        @Override
        public final void aT() {
            aJ.aJ_a().bq();
        }
    }

    static final class b
    extends G {
        private aH b;
        b(String string, be be2, aH aH2) {
            super(string, be2);
            this.b = aH2;
        }

        static {
        }

        @Override
        public final void b(Graphics graphics, int n2, int n3) {
            this.b.c(graphics, n2, n3, 0, 3);
        }
    }

    static final class c
    implements be {
        c() {
        }

        @Override
        public final void aT() {
            gD.gQ();
        }
    }

    static final class a
    implements be {
        a() {
        }

        @Override
        public final void aT() {
            fd.var_aF_a = null;
        }
    }

    static final class f
    implements be {
        private int lb;
        f(int n2) {
            this.lb = n2;
        }

        @Override
        public final void aT() {
            gD.by(this.lb);
        }
    }

    static final class g
    implements be {
        private int la;
        private eu[] f;

        g(eu[] euArray, int n2) {
            this.f = euArray;
            this.la = n2;
        }

        static {
        }

        @Override
        public final void aT() {
            String string = this.f[0].g().trim();
            String string2 = this.f[1].g().trim();
            if (string.equals("") && string2.equals("")) {
                fd.var_aF_a = null;
                gC.a(new gC(3, 0, 0, this.la));
                return;
            }
            int n2 = gD.u(string);
            int n3 = gD.u(string2);
            if (n2 >= 0 && n3 >= 0) {
                fd.var_aF_a = null;
                gC.a(new gC(3, n2, n3 < n2 ? 0 : n3, this.la));
                return;
            }
            fL.K("Vui l\u00f2ng nh\u1eadp \u0111\u00fang ho\u1eb7c \u0111\u1ec3 tr\u1ed1ng \u0111\u1ec3 gieo h\u1ea1t h\u1ebft \u00f4 \u0111\u1ea5t tr\u1ed1ng!");
        }

    }
}

