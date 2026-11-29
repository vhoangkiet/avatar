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
        if (string.startsWith("Mã pin không chính xác")) {
            fl.eV();
            fH.d.fR();
            return true;
        }
        return super.boolean_b(string);
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Thu mẫu captcha: " + this.it, n2);
    }

    @Override
    public String toString() {
        return "Thu mẫu captcha";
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
                    fr.B("THU MẪU đã giải " + this.it + " ảnh");
                    if (this.it >= 25) {
                        fi.eL();
                        fL.K("Đã thu đủ 25 mẫu captcha.");
                        return;
                    }
                }
                fU.f(2000L);
                return;
            }
            fr.B("THU MẪU đăng xuất vào lại, đang ở " + fd.var_dF_e);
            fm.eH();
        }
    }

    @Override
    protected boolean boolean_u() {
        return true;
    }
}

