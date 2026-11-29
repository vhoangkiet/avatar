package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class gO
extends fh {
    private long aJ;
    private int aD;
    private final int[] ac;
    private static final Random e;
    private boolean dv;
    private long aI;
    public gO(int[] nArray) {
        this.ac = nArray;
        this.aI = (1 + e.nextInt(45)) * 1000 + 15000;
        this.aJ = System.currentTimeMillis();
        gT.hW();
        gT.a = null;
        gT.be = null;
    }

    static {
        e = new Random();
    }

    private void hN() {
        gT.b b2;
        if ((b2 = gT.a(gT.be, "Mở tự mua đá nâng cấp")) != null) {
            fU.f(100L);
            b2.aT();
            if (!fH.f.e(10000L)) {
                return;
            }
        }
        this.dv = true;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("Bạn đã mở chức năng tự mua và ghép đá")) {
            fH.f.fR();
            return true;
        }
        if (string.startsWith("Kirby của bạn đã biến hình thành ")) {
            this.aD += 1;
            fr.B("KIRBY ".concat(String.valueOf(string)));
            String string2 = gT.u(string.substring(33).trim());
            if (this.o(string2) || !gT.p(string2)) {
                fi.eL();
                fL.K(string + "!\nSố lần biến hình: " + this.aD);
            }
            fH.e.fR();
            return true;
        }
        if (string.startsWith("Bạn cần")) {
            fi.eL();
            fH.e.fR();
            return false;
        }
        return super.boolean_b(string);
    }

    @Override
    public int int_u() {
        return this.aD;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    protected void eB() {
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        fv fv2 = fv.a;
        if (fv2.L()) return;
        if (fv2.w() != 23) {
            this.h(fv2);
            return;
        }
        long l2 = System.currentTimeMillis();
        if (fv2.z() == gT.lE && fv2.A() == gT.lF && l2 - this.aJ <= this.aI) {
            if (gT.be == null || gT.be.isEmpty()) {
                this.i(fv2);
                return;
            }
            if (!this.dv) {
                this.hN();
                return;
            }
            if (gT.a != null) {
                this.eG();
                gT.a.aT();
                if (!fH.e.e(5000L)) return;
                fU.f(gT.aF);
                return;
            }
            this.hO();
            return;
        }
        this.aJ = l2;
        this.aI = (1 + e.nextInt(45)) * 1000 + 15000;
        fv2.Y(gT.lE, gT.lF);
        fv2.c(gT.lE, gT.lF, 2, 0);
    }

    @Override
    public String toString() {
        return "Biến hình Kirby";
    }

    boolean o(String string) {
        for (int i2 = 0; i2 < this.ac.length; ++i2) {
            String string2 = gT.g(this.ac[i2]);
            if (string2 == null || !string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void eE() {
        super.eE();
        this.dv = false;
        gT.a = null;
        gT.be = null;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Biến hình: " + this.java_lang_String_w(), n2);
        fz.a(graphics, "Số lần: " + this.aD, n2 + 14);
    }

    private void hO() {
        gT.b b2;
        if ((b2 = gT.a(gT.be, "Nâng cấp vật phẩm")) != null) {
            fU.f(100L);
            b2.aT();
            gT.b b3 = gT.a(gT.b(10000L), "Biến hình Kirby");
            if (b3 != null) {
                fU.f(100L);
                b3.aT();
                gT.b(10000L);
            }
        }
    }

    public String java_lang_String_w() {
        String string = "";
        for (int i2 = 0; i2 < this.ac.length; ++i2) {
            String string2 = gT.g(this.ac[i2]);
            if (string2 == null) continue;
            if (string.length() > 0) {
                string = string + " / ";
            }
            string = string + string2;
        }
        return string;
    }

    @Override
    protected void h(int n2, String string) {
        if (fv.a.w() == 23 && gT.jm < 2000000000) {
            Vector vector = fv.a.d();
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                Object e2 = vector.elementAt(i2);
                if (!(e2 instanceof i) || ((n)e2).ag != n2 || !"tho.kim.hoan".equals(((n)e2).var_java_lang_String_a)) continue;
                i i3 = (i)e2;
                gT.jm = n2;
                gT.lE = i3.H;
                gT.lF = ((dE)i3).I;
                return;
            }
        }
    }

    private void i(fv fv2) {
        if (gT.jm < 2000000000) {
            gT.jm = fO.h("tho.kim.hoan");
        }
        if (gT.jm >= 2000000000) {
            int n2 = gT.v.H();
            gT.be = null;
            gT.dH = true;
            fv2.aU(gT.jm);
            gT.v.b(n2, 10000L);
            gT.dH = false;
        }
    }

    private void h(fv fv2) {
        long l2;
        if (fv2.D() && (l2 = System.currentTimeMillis() - this.F) < 2000L) {
            fU.f(2000L - l2);
        }
        if (fE.t(23)) {
            fU.f(3500L);
            return;
        }
        gO.eH();
    }
}

