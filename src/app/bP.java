package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

final class bP
implements be {
    private final String x;
    private final int dz;
    final bb c;
    bP(bb bb2, int n2, String string) {
        this.c = bb2;
        this.dz = n2;
        this.x = string;
    }

    static {
    }

    @Override
    public final void aT() {
        bb.void_a(this.c);
        if (bb.int_a(this.c) != -1) {
            bb.a(this.c, bb.int_a(this.c));
            bb.b(this.c, bb.int_b(this.c));
            GameMidlet.l.H = bb.int_a(this.c) * 24;
            ((dE)GameMidlet.l).I = bb.int_b(this.c) * 24;
            f.a().a(GameMidlet.l.H * g.D, ((dE)GameMidlet.l).I * g.D);
        }
        bb.am = true;
        bb.var_boolean_an = true;
        bb.c(this.c, this.dz);
        bP bP2 = this;
        this.c.b = new G(et.dH, new bQ(bP2, bP2.dz, this.x));
        ((g)this.c).a = null;
        this.c.c = null;
    }

}

