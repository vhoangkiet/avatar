package app;
/*
 * Decompiled with CFR 0.152.
 */
final class bm
implements be {
    private final String u;
    private bb var_bb_b;
    private final _do var_do_b;

    bm(bb bb2, _do do_, String string) {
        this.var_bb_b = bb2;
        this.var_do_b = do_;
        this.u = string;
    }

    static {
    }

    @Override
    public final void aT() {
        dn dn2 = new dn(1, bb.int_c(this.var_bb_b) * 24, bb.int_d(this.var_bb_b) * 24, 1, this.var_do_b.aE);
        l.a().a(dn2);
        bb.a(this.var_bb_b, this.u);
    }

}

