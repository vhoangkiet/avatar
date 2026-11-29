package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class gZ
extends hc {
    public static int jF;
    private volatile boolean dW;
    public gZ() {
        this.ea = true;
        this.eb = true;
        this.ec = true;
        this.ed = true;
        this.ee = true;
        this.gS = jF;
    }

    static {
        jF = 50;
    }

    public static int a(i[] iArray) {
        for (int i2 = 0; i2 < iArray.length; ++i2) {
            i i3 = iArray[i2];
            if (i3 == null || (i3.var_java_lang_String_e == null || i3.var_java_lang_String_e.toLowerCase().indexOf("\u0111\u00e3 k\u1ebft h\u00f4n") == -1) && i3.var_short_t != 1105) continue;
            return i3.ag;
        }
        return -1;
    }

    @Override
    protected int T(int n2) {
        if (n2 == 61) {
            return -1;
        }
        return super.T(n2);
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        fz.a(graphics, this.y(), n2);
    }

    private void cfr_renamed_1() {
        int n2;
        hg hg2;
        if (!(hg2 = hg.a).af()) {
            n2 = hh.y.H();
            hg2.aK();
            if (hh.y.b(n2, 15000L)) {
                fU.f(1000L);
            }
        }
        if (hg2.ag()) {
            hg2.ho();
        }
        if ((n2 = hg2.af() ? gZ.a(hg2.i_arr_a()) : -1) == -1) {
            hg2.hp();
            this.ac("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee3 ho\u1eb7c ch\u1ed3ng trong danh s\u00e1ch b\u1ea1n b\u00e8!");
            return;
        }
        hg2.bp(n2);
        if (this.aq()) {
            fv.a.eu();
            fU.f(1000L);
        }
    }

    private void id() {
        fv fv2;
        if ((fv2 = fv.a).E()) {
            fv2.eu();
        }
        fL.J("\u0110ang ch\u0103m s\u00f3c. Xin h\u00e3y ch\u1edd...");
        if (!this.as() && !this.at()) {
            if (this.aD > 0) {
                fU.f(1000L);
                fv2.fc();
                fU.f(2000L);
                return;
            }
            this.ac("Farm kh\u00f4ng c\u00f3 g\u00ec \u0111\u1ec3 ch\u0103m s\u00f3c!");
        }
    }

    public static void aD() {
        fi.void_a(new gZ());
    }

    public static gZ a(int n2) {
        gZ gZ2 = new gZ();
        new gZ().gS = n2;
        return gZ2;
    }

    @Override
    protected boolean b(C c2) {
        if (c2.bi < 5 && c2.bh != -1) {
            return true;
        }
        return false;
    }

    private boolean aq() {
        this.dW = true;
        try {
            long l2 = System.currentTimeMillis() + 30000L;
            int n2 = fH.a.H();
            while (System.currentTimeMillis() < l2) {
                if (!this.dW || fH.a.H() != n2) {
                    return false;
                }
                if (fv.a.w() == 53) {
                    return true;
                }
                fU.f(100L);
            }
            return false;
        }
        finally {
            this.dW = false;
        }
    }

    @Override
    protected void eB() throws Exception {
        fv fv2 = fv.a;
        if (this.ar()) {
            gZ gZ2 = this;
            gZ2.ac(gZ2.z());
            return;
        }
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (!fv2.L()) {
            if (fv2.w() == 53) {
                this.id();
                return;
            }
            if (fv2.w() == 25) {
                this.cfr_renamed_1();
                return;
            }
            long l2 = System.currentTimeMillis() - this.F;
            if (fv2.F() && l2 < 2000L) {
                fU.f(2000L - l2);
            }
            if (fE.t(25)) {
                fU.f(3000L);
            }
        }
    }

    @Override
    public String toString() {
        return "Farm gi\u00fap " + (hg.a.J() == 1 ? "v\u1ee3" : "ch\u1ed3ng");
    }

    private void ac(String string) {
        if (this.boolean_w()) {
            fr.B("FARM V\u1ee2 CH\u1ed2NG tr\u1ea3 quy\u1ec1n: ".concat(String.valueOf(string)));
            fi.eJ();
            return;
        }
        fi.eL();
        fL.K(string);
    }
}

