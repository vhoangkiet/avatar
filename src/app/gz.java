package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class gz {
    private static final Hashtable x;
    static {
        x = new Hashtable();
    }

    public static Vector a(boolean bl2) {
        Vector<G> vector = new Vector<G>();
        if (bl2) {
            vector.addElement(gz.a("T\u1eaft Auto", 9));
        } else {
            vector.addElement(gz.a("Smart Farm", 1));
            vector.addElement(gz.a("C\u00e2y tr\u1ed3ng", 2));
            vector.addElement(gz.a("V\u1eadt nu\u00f4i", 3));
        }
        vector.addElement(gz.a("Nh\u00e0 b\u1ebfp", 4));
        vector.addElement(gz.a("C\u1eeda h\u00e0ng", 5));
        vector.addElement(gz.a("Nh\u00e0 kho", 6));
        vector.addElement(gz.a("C\u00e0i \u0111\u1eb7t Smart Farm", 7));
        vector.addElement(gz.a("Ch\u0103m s\u00f3c th\u1ee7 c\u00f4ng", 8));
        vector.addElement(new G(et.ay, 20));
        return vector;
    }

    public static void eQ() {
        dr.a().a(gz.d(aJ.co, GameMidlet.l.ag, dk.dR) ? gz.b(fi.b() != null) : gz.a(fi.b() != null), 0);
    }

    public static Vector e() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(gz.b("T\u01b0\u1edbi n\u01b0\u1edbc", 20, 0));
        vector.addElement(gz.b("L\u00e0m \u0111\u1ea5t", 21, 1));
        vector.addElement(gz.a("gieohat.png", "Gieo h\u1ea1t", 22));
        vector.addElement(gz.a("sauco.png", "Di\u1ec7t s\u00e2u c\u1ecf", 23));
        vector.addElement(gz.a("bonphan.png", "B\u00f3n ph\u00e2n", 24));
        vector.addElement(gz.a("thuhoach.png", "Thu ho\u1ea1ch", 25));
        return vector;
    }

    static G b(String string, int n2, int n3) {
        return new a(string, new c(n2), n3);
    }

    public static Vector g() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(gz.b("T\u01b0\u1edbi n\u01b0\u1edbc", 40, 0));
        vector.addElement(gz.a("sau.png", "Di\u1ec7t s\u00e2u", 41));
        vector.addElement(gz.a("co.png", "Di\u1ec7t c\u1ecf", 42));
        vector.addElement(gz.a("bonphan.png", "B\u00f3n ph\u00e2n", 43));
        vector.addElement(gz.a("gieohat.png", "Gieo h\u1ea1t", 44));
        return vector;
    }

    public static Vector i() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.eD, 10));
        vector.addElement(new G(et.eE, 8));
        vector.addElement(new G(et.eF, 9));
        return vector;
    }

    public static boolean d(int n2, int n3, int n4) {
        if (n2 != n3 && n4 == 53) {
            return true;
        }
        return false;
    }

    static void aR(int n2) {
        switch (n2) {
            case 1: {
                gr.gr_a();
                return;
            }
            case 2: {
                aJ.e(gz.e());
                return;
            }
            case 3: {
                aJ.e(gz.f());
                return;
            }
            case 4: {
                aJ.aJ_a().bv();
                return;
            }
            case 5: {
                aJ.aJ_a().bq();
                return;
            }
            case 6: {
                aJ.aJ_a().br();
                return;
            }
            case 7: {
                gB.eQ();
                return;
            }
            case 8: {
                dr.a().a(gz.i(), 0);
                return;
            }
            case 9: {
                fi.eL();
                fL.J("T\u1eaft auto");
                return;
            }
            case 10: {
                gE.gW();
                return;
            }
            case 11: {
                aJ.e(gz.g());
                return;
            }
            case 12: {
                aJ.e(gz.h());
                return;
            }
            case 20: {
                gD.gJ();
                return;
            }
            case 21: {
                gD.gP();
                return;
            }
            case 22: {
                gD.gQ();
                return;
            }
            case 23: {
                gD.gK();
                return;
            }
            case 24: {
                gD.gR();
                return;
            }
            case 25: {
                gD.gu();
                return;
            }
            case 30: {
                gD.gL();
                return;
            }
            case 31: {
                gD.gM();
                return;
            }
            case 32: {
                gD.gN();
                return;
            }
            case 33: {
                gD.gO();
                return;
            }
            case 34: {
                gD.n(false);
                return;
            }
            case 35: {
                gD.n(true);
                return;
            }
            case 40: {
                gE.gJ();
                return;
            }
            case 41: {
                gE.gX();
                return;
            }
            case 42: {
                gE.gY();
                return;
            }
            case 43: {
                gE.gZ();
                return;
            }
            case 44: {
                gE.hc();
                return;
            }
            case 50: {
                gE.gL();
                return;
            }
            case 51: {
                gE.ha();
                return;
            }
            case 52: {
                gE.hb();
                return;
            }
            case 53: {
                gE.gN();
            }
        }
    }

    static G a(String string, String string2, int n2) {
        return new b(string, string2, new c(n2));
    }

    public static Vector h() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(gz.a("choan.png", "Cho \u0103n", 50));
        vector.addElement(gz.a("cum.png", "Thu\u1ed1c c\u00fam", 51));
        vector.addElement(gz.a("tieuchay.png", "Thu\u1ed1c ti\u00eau ch\u1ea3y", 52));
        vector.addElement(gz.a("thuocbo.png", "Thu\u1ed1c b\u1ed5", 53));
        return vector;
    }

    public static String r(String string) {
        return et.java_lang_String_d() + "/farm/" + string;
    }

    static Image c(String string) {
        Object object;
        if ((object = x.get(string)) == null) {
            try {
                object = Image.createImage((String)gz.r(string));
            }
            catch (Throwable throwable) {
                object = null;
            }
            x.put(string, object != null ? object : Boolean.FALSE);
        }
        if (object instanceof Image) {
            return (Image)object;
        }
        return null;
    }

    public static Vector f() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(gz.a("choan.png", "Cho \u0103n", 30));
        vector.addElement(gz.a("chuabenh.png", "Ch\u1eefa b\u1ec7nh", 31));
        vector.addElement(gz.a("thuocbo.png", "Thu\u1ed1c b\u1ed5", 32));
        vector.addElement(gz.a("thuhoach.png", "Thu ho\u1ea1ch", 33));
        vector.addElement(gz.a("coin.png", "B\u00e1n v\u1eadt nu\u00f4i (xu)", 34));
        vector.addElement(gz.a("gold.png", "B\u00e1n v\u1eadt nu\u00f4i (l\u01b0\u1ee3ng)", 35));
        return vector;
    }

    public static Vector b(boolean bl2) {
        Vector<G> vector = new Vector<G>();
        if (bl2) {
            vector.addElement(gz.a("T\u1eaft Auto", 9));
        } else {
            vector.addElement(gz.a("Ch\u0103m s\u00f3c t\u1ea5t c\u1ea3", 10));
            vector.addElement(gz.a("C\u00e2y tr\u1ed3ng", 11));
            vector.addElement(gz.a("V\u1eadt nu\u00f4i", 12));
        }
        vector.addElement(gz.a("C\u1eeda h\u00e0ng", 5));
        vector.addElement(gz.a("Ch\u0103m s\u00f3c th\u1ee7 c\u00f4ng", 8));
        vector.addElement(new G(et.ay, 20));
        return vector;
    }

    static G a(String string, int n2) {
        return new G(string, new c(n2));
    }

    static final class c
    implements be {
        private int ip;

        c(int n2) {
            this.ip = n2;
        }

        @Override
        public final void aT() {
            gz.aR(this.ip);
        }
    }

    static final class a
    extends G {
        private int ah;
        a(String string, be be2, int n2) {
            super(string, be2);
            this.ah = n2;
        }

        static {
        }

        @Override
        public final void b(Graphics graphics, int n2, int n3) {
            if (aJ.var_aT_h != null) {
                aJ.var_aT_h.a(this.ah, n2, n3, 0, 3, graphics);
                return;
            }
            super.b(graphics, n2, n3);
        }

    }

    static final class b
    extends G {
        private String gb;
        b(String string, String string2, be be2) {
            super(string2, be2);
            this.gb = string;
        }

        static {
        }

        @Override
        public final void b(Graphics graphics, int n2, int n3) {
            Image image;
            if ((image = gz.c(this.gb)) != null) {
                graphics.drawRegion(image, 0, 0, image.getWidth(), image.getHeight(), 0, n2, n3, 3);
                return;
            }
            super.b(graphics, n2, n3);
        }

    }
}

