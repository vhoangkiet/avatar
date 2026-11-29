package app;
/*
 * Decompiled with CFR 0.152.
 */
final class eR
implements be {
    private bb var_bb_b;
    private final dn var_dn_b;

    eR(bb bb2, dn dn2) {
        this.var_bb_b = bb2;
        this.var_dn_b = dn2;
    }

    static {
    }

    @Override
    public final void aT() {
        if (!bb.a(this.var_bb_b, j.do_a((int)this.var_dn_b.aD))) {
            l.a().a(bb.h_a((bb)this.var_bb_b).J, bb.h_a((bb)this.var_bb_b).H, bb.h_a((bb)this.var_bb_b).I, bb.int_c(this.var_bb_b), bb.int_d(this.var_bb_b), this.var_dn_b.aq);
            bb.am = false;
            this.var_bb_b.f_dj = -1;
            bb.c(this.var_bb_b, -1);
            bb.var_boolean_an = false;
            this.var_bb_b.f(this.var_dn_b);
            if (bb.a(this.var_bb_b, this.var_dn_b)) {
                this.var_dn_b.I += 1;
            }
            dk.a(dk.X);
            bb.void_c(this.var_bb_b);
        }
    }
}

