package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class U
extends G {
    private final int bw;
    private final String l;
    private final _do a;
    private final String m;
    U(bb bb2, String string, be be2, _do do_, int n2, String string2, String string3) {
        super(string, be2);
        this.a = do_;
        this.bw = 90;
        this.l = string2;
        this.m = string3;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.a.aj, n2, n3 + this.bw / 2 - g.f_j - g.f_l - 5, 33);
        fd.d.a(graphics, this.l, n2, n3 + this.bw / 2 - g.f_j, 2);
        fd.var_fc_a.a(graphics, this.m, n2, n3 + this.bw / 2 - g.f_j - g.f_l, 2);
    }

}

