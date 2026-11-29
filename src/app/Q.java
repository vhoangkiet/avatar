package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class Q
extends G {
    private final int bs;
    private final aH a;
    private final df b;
    Q(aJ aJ2, String string, int n2, int n3, aH aH2, int n4, df df2) {
        super(string, 11, n3);
        this.a = aH2;
        this.bs = n4;
        this.b = df2;
    }

    static {
    }

    @Override
    public final void b() {
        if (eb.bf && this.bs == eb.dO - aJ.G.size()) {
            eb.dG();
            eb.q("ID: " + this.b.V);
            eb.q(this.a.b);
            eb.q(et.bz + this.b.l);
            if (this.a.cn > 0) {
                eb.q(et.bJ + fd.a(this.b.l * this.a.cn) + et.aU);
            } else if (this.a.cm > 0) {
                eb.q(et.bJ + fd.a(this.b.l * this.a.cm) + et.aU);
            }
            eb.q(dp.c());
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.a.c(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 0, 3);
        fd.var_fc_g.a(graphics, String.valueOf(this.b.l), n2 + eb.aF - 10, n3 + eb.aF - 6, 2);
    }

}

