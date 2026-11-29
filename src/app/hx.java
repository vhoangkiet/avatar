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
        fz.a(graphics, "Đã hôn: " + this.aD + " lần", n2);
    }

    static void bO(int n2) {
        hx hx2 = new hx(n2);
        if (hx.R(hx2.mn)) {
            fi.void_a(hx2);
            fL.J("Bật auto hôn");
            return;
        }
        fL.K("Không thể auto hôn ở map này!");
    }

    @Override
    public String toString() {
        return "Auto Kiss";
    }

    public static void aD() {
        Vector<G> vector = new Vector<G>();
        i i2 = hE.a.a();
        if (i2 != null && i2.P == 0 && i2.ag < 2000000000) {
            vector.addElement(new G("Hôn " + i2.var_java_lang_String_a, new a(i2.ag)));
        }
        vector.addElement(new G("Hôn tất cả", new a(-1)));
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
        if (string.indexOf("đã chặn tương tác") != -1 || string.startsWith("Không được hôn người đồng giới")) {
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

