package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hx
extends hw {
    public hx(int n2) {
        super(n2);
    }

    static {
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "\u0110\u00e3 h\u00f4n: " + this.aD + " l\u1ea7n", n2);
    }

    static void bO(int n2) {
        hx hx2 = new hx(n2);
        if (hx.R(hx2.mn)) {
            fi.void_a(hx2);
            fL.J("B\u1eadt auto h\u00f4n");
            return;
        }
        fL.K("Kh\u00f4ng th\u1ec3 auto h\u00f4n \u1edf map n\u00e0y!");
    }

    @Override
    public String toString() {
        return "Auto Kiss";
    }

    public static void aD() {
        Vector<G> vector = new Vector<G>();
        i i2 = hE.a.a();
        if (i2 != null && i2.P == 0 && i2.ag < 2000000000) {
            vector.addElement(new G("H\u00f4n " + i2.var_java_lang_String_a, new a(i2.ag)));
        }
        vector.addElement(new G("H\u00f4n t\u1ea5t c\u1ea3", new a(-1)));
        dr.a().a(vector, 2);
    }

    @Override
    int am() {
        return 101;
    }

    @Override
    long g() {
        return 3000L;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.indexOf("\u0111\u00e3 ch\u1eb7n t\u01b0\u01a1ng t\u00e1c") != -1 || string.startsWith("Kh\u00f4ng \u0111\u01b0\u1ee3c h\u00f4n ng\u01b0\u1eddi \u0111\u1ed3ng gi\u1edbi")) {
            this.iY();
            return true;
        }
        if (hx.r(string)) {
            return true;
        }
        return super.boolean_b(string);
    }

    public static final class a
    implements be {
        private final int mr;
        public a(int n2) {
            this.mr = n2;
        }

        @Override
        public void aT() {
            hx.bO(this.mr);
        }
    }
}

