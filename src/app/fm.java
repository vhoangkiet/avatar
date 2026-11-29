package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class fm
extends fh {
    private int it;
    static {
    }

    @Override
    public int int_u() {
        return this.it;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("M\u00e3 pin kh\u00f4ng ch\u00ednh x\u00e1c")) {
            fl.eV();
            fH.d.fR();
            return true;
        }
        return super.boolean_b(string);
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Thu m\u1eabu captcha: " + this.it, n2);
    }

    @Override
    public String toString() {
        return "Thu m\u1eabu captcha";
    }

    @Override
    protected void eB() {
        if (!fJ.L()) {
            fv fv2 = fv.a;
            int n2 = fv2.w();
            if (fv2.H()) {
                fv2.fj();
                return;
            }
            if (hp.a.ax() || fv2.F()) {
                if (!fE.boolean_n(n2) && !fv2.D() && n2 != -1) {
                    fv2.fc();
                    fU.f(1000L);
                    return;
                }
                this.var_fl_a = null;
                int n3 = fH.a.H();
                hp.a.iS();
                if (fH.a.b(n3, 90000L) && this.v()) {
                    this.it += 1;
                    this.eG();
                    fr.B("THU M\u1eaaU \u0111\u00e3 gi\u1ea3i " + this.it + " \u1ea3nh");
                    if (this.it >= 25) {
                        fi.eL();
                        fL.K("\u0110\u00e3 thu \u0111\u1ee7 25 m\u1eabu captcha.");
                        return;
                    }
                }
                fU.f(2000L);
                return;
            }
            fr.B("THU M\u1eaaU \u0111\u0103ng xu\u1ea5t v\u00e0o l\u1ea1i, \u0111ang \u1edf " + fd.var_dF_e);
            fm.eH();
        }
    }

    @Override
    protected boolean boolean_u() {
        return true;
    }
}

