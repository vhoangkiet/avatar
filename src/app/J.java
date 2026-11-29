package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class J
extends G {
    private final int bp;

    J(aJ aJ2, String string, int n2, int n3, int n4) {
        super(string, 7, n3);
        this.bp = n4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        aG.var_ez_arr_a[this.bp].o(graphics, 7, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
    }

    @Override
    public final void b() {
        if (this.bp == eb.dO && eb.bf) {
            eb.dG();
            eb.q("ID: " + aG.var_ez_arr_a[this.bp].V);
            eb.q(aG.var_ez_arr_a[this.bp].fh + "(" + aG.var_ez_arr_a[this.bp].aU + et.l + ")");
            eb.q(et.bA + app.fd.a(aG.var_ez_arr_a[this.bp].v[0], (int)aG.var_ez_arr_a[this.bp].v[1], false));
            eb.q(et.s[2] + ": " + aG.var_ez_arr_a[this.bp].ai);
            if (aG.var_ez_arr_a[this.bp].bB) {
                aH aH2 = aJ.aH_a(aG.var_ez_arr_a[this.bp].al);
                eb.q(et.eB + ": " + aH2.b);
            }
            eb.q(et.eC + ": " + fd.a(aG.var_ez_arr_a[this.bp].aW));
            eb.q(dp.c());
        }
    }

}

