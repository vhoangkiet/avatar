package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class K
extends G {
    private final aR a;
    private final int bq;
    K(aJ aJ2, String string, be be2, aR aR2, int n2) {
        super(string, be2);
        this.a = aR2;
        this.bq = n2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        aH aH2 = aJ.aH_a(this.a.al);
        aG.b(graphics, aH2.ag, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
        graphics.translate(0, w.aO);
        graphics.setClip(0, 0, eb.gh * eb.aF, eb.gf);
        if (this.bq == eb.dO) {
            int n4;
            int n5 = this.a.k.length;
            int n6 = eb.C / 2 - n5 * 30 * g.D / 2 + 15 * (g.D - 1);
            int n7 = (eb.aF << 1) + 25 * g.D + (g.f_j << 2) + 10 * (g.D - 1);
            if (eb.ct > 2 && (n4 = eb.b(et.eW)) >= 0) {
                n6 = 2 + fd.d.a(et.eW) + 15 * g.D;
                n7 = eb.ct * eb.aF + n4 * eb.int_m() + eb.int_m() / 2;
            }
            for (n2 = 0; n2 < n5; ++n2) {
                Object object;
                df df2;
                n4 = n6 + n2 * 30 * g.D;
                if (this.a.k[n2] < 50) {
                    df2 = aJ.df_c(this.a.k[n2]);
                    aG.ez_a((int)this.a.k[n2]).o(graphics, 7, n4, n7, 3);
                } else if (this.a.k[n2] < 100) {
                    df2 = aJ.df_c(this.a.k[n2]);
                    object = aG.d_a((int)this.a.k[n2]);
                    j.b(graphics, ((d)object).var_short_c, n4, n7, 3);
                } else {
                    df2 = aJ.b(this.a.k[n2]);
                    aH2 = aJ.aH_a(this.a.k[n2]);
                    aG.b(graphics, aH2.ag, n4, n7, 3);
                }
                fc fcObj = fd.d;
                if (df2 == null || df2.l < this.a.l[n2]) {
                    fcObj = fd.var_fc_c;
                }
                fcObj.a(graphics, String.valueOf(this.a.l[n2]), n4 - 1, n7 + 8 * g.D, 2);
                if (n2 == n5 - 1) continue;
                fd.d.a(graphics, "+", n4 + 15 * g.D, n7, 2);
            }
        }
        graphics.setClip(0, 0, eb.gh * eb.aF, eb.ct * eb.aF - eb.gm);
        graphics.translate(0, -w.aO);
    }

    @Override
    public final void b() {
        if (this.bq == eb.dO) {
            eb.dG();
            eb.q("ID: " + this.a.V);
            eb.q(this.a.s);
            eb.q(et.eY + this.a.am + "p");
            aH aH2 = aJ.aH_a(this.a.al);
            if (aH2.cm > 0) {
                eb.q(et.eV + fd.a(aH2.cm) + et.aU);
            } else if (aH2.cn > 0) {
                eb.q(et.eV + fd.a(aH2.cn) + et.aU);
            }
            eb.q(et.eW);
        }
    }
}

