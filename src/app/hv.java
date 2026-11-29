package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hv
extends hw {
    private int hr = 100;
    public hv(int n2) {
        super(n2);
    }

    static {
    }

    @Override
    public String toString() {
        return "Auto Attack";
    }

    public static void aD() {
        Vector<G> vector = new Vector<G>();
        i i2 = hE.a.a();
        if (i2 != null && i2.ag < 2000000000) {
            vector.addElement(new G("\u0110\u00e1nh " + i2.var_java_lang_String_a, new a(i2.ag)));
        }
        vector.addElement(new G("\u0110\u00e1nh t\u1ea5t c\u1ea3", new a(-1)));
        dr.a().a(vector, 2);
    }

    @Override
    protected void eB() {
        fv fv2;
        if (!(fv2 = fv.a).L()) {
            if (hE.a.N() <= 5) {
                this.r(fv2);
                return;
            }
            super.eB();
        }
    }

    @Override
    public void eE() {
        super.eE();
        this.hr = 100;
    }

    @Override
    void s(fv fv2) {
        if (System.currentTimeMillis() - br <= (hv.Q(fv2.w()) ? 2000L : 6000L)) {
            return;
        }
        int n2 = hE.a.an();
        if (this.hr != 100 && n2 <= 10) {
            this.hr = 100;
        } else if (this.hr != 101 && n2 > 80) {
            this.hr = 101;
        }
        if (this.hr == 101) {
            br = System.currentTimeMillis();
            fL.j(100, "\u0110i\u1ec3m g\u00e2y r\u1ed1i qu\u00e1 cao c\u1ea7n \u0111\u01b0\u1ee3c h\u00f4n!");
            this.u(fv2);
            return;
        }
        this.t(fv2);
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "\u0110\u00e3 \u0111\u00e1nh: " + this.aD + " l\u1ea7n", n2);
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.indexOf("\u0111\u00e3 ch\u1eb7n t\u01b0\u01a1ng t\u00e1c") != -1) {
            this.iY();
            return true;
        }
        if (string.startsWith("B\u1ea1n \u0111\u00e3 \u0103n")) {
            fH.f.fR();
            return true;
        }
        if (string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 \u0111\u00e1nh nhau")) {
            if (string.indexOf("s\u1ee9c kh\u1ecfe nh\u1ecf h\u01a1n") != -1) {
                hE.a.bQ(0);
                return true;
            }
            if (string.indexOf("g\u00e2y r\u1ed1i l\u1edbn h\u01a1n") != -1) {
                hE.a.bR(100);
                return true;
            }
        }
        if (hv.r(string)) {
            return true;
        }
        return super.boolean_b(string);
    }

    private void r(fv fv2) {
        if (hE.a.aj() < 2000) {
            fi.eL();
            fL.K("Kh\u00f4ng \u0111\u1ee7 xu mua b\u00e1nh m\u1ef3");
            return;
        }
        if (hv.P(this.mn)) {
            fi.eL();
            fL.K("S\u1ee9c kh\u1ecfe qu\u00e1 th\u1ea5p. H\u00e3y \u0103n b\u00e1nh m\u1ef3!");
            return;
        }
        if (fv2.w() == 0) {
            if (fv2.z() != 480 && fv2.A() != 49) {
                fv2.Y(480, 49);
                fv2.c(480, 49, 2, 0);
                fU.f(1000L);
            }
            int n2 = fH.f.H();
            hE.a.bP(8);
            if (fH.f.b(n2, 15000L)) {
                this.bs = System.currentTimeMillis();
                fU.f(1500L);
            }
            return;
        }
        if (this.c(fv2) && fE.t(0)) {
            hv hv2 = this;
            hv2.bt = hv2.bs = System.currentTimeMillis();
            fU.f(1000L);
        }
    }

    @Override
    int am() {
        return 100;
    }

    static void bO(int n2) {
        hv hv2 = new hv(n2);
        if (!hv.R(hv2.mn)) {
            fL.K("Kh\u00f4ng th\u1ec3 auto \u0111\u00e1nh nhau \u1edf map n\u00e0y!");
            return;
        }
        fi.void_a(hv2);
        if (hE.a.an() <= 80) {
            fL.J("B\u1eadt auto \u0111\u00e1nh");
        }
    }

    public static final class a
    implements be {
        private final int mm;

        public a(int n2) {
            this.mm = n2;
        }

        @Override
        public void aT() {
            hv.bO(this.mm);
        }
    }
}

