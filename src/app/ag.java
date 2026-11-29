package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class ag
extends G {
    private df b;
    private final int bB;
    ag(aJ aJ2, String string, int n2, int n3, int n4) {
        super(string, 13, n3);
        this.bB = n4;
        this.b = (df)aJ.B.elementAt(n4);
    }

    static {
    }

    @Override
    public final void b() {
        if (eb.bf && this.bB == eb.dO - aJ.c().size()) {
            eb.dG();
            eb.q(aJ.aH_a((int)this.b.V).b);
            aH aH2 = aJ.aH_a(this.b.V);
            int n2 = this.b.l;
            if (aH2.i == 4) {
                n2 -= aJ.var_java_util_Vector_arr_a[1].size();
            } else if (aH2.i == 1) {
                n2 -= aJ.var_java_util_Vector_arr_a[0].size();
            }
            eb.q(et.bz + n2);
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        aJ.aH_a(this.b.V).c(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 0, 3);
        fd.var_fc_g.a(graphics, String.valueOf(this.b.l), n2 + eb.aF - 5, n3 + eb.aF - 8, 2);
    }
}

