package app;
/*
 * Decompiled with CFR 0.152.
 */
final class cv
implements be {
    private aJ var_aJ_b;
    private final aH g;
    private final b var_b_b;
    private final short as;

    cv(aJ aJ2, aH aH2, short s2, b b2) {
        this.var_aJ_b = aJ2;
        this.g = aH2;
        this.as = s2;
        this.var_b_b = b2;
    }

    static {
    }

    @Override
    public final void aT() {
        if (this.g.L == 4) {
            aJ.a(this.var_aJ_b, 4, (int)this.as);
            dk.var_dE_a = this.var_b_b;
            this.var_aJ_b.var_b_a = (b)dk.var_dE_a;
            this.var_aJ_b.var_b_a.var_boolean_c = true;
            this.var_aJ_b.var_b_a.i = fd.p();
        }
        aK.a().f(aJ.co, this.var_b_b.ag, this.as);
    }

}

