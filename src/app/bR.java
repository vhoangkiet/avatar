package app;
/*
 * Decompiled with CFR 0.152.
 */
final class bR
implements be {
    private final df i;
    private final aH f;
    private aJ b;

    bR(aJ aJ2, aH aH2, df df2) {
        this.b = aJ2;
        this.f = aH2;
        this.i = df2;
    }

    static {
    }

    @Override
    public final void aT() {
        if (dk.var_dE_a != null) {
            if (this.f.L == 4) {
                aJ.a(this.b, 4, (int)this.i.V);
                this.b.var_b_a = (b)dk.var_dE_a;
                this.b.var_b_a.var_boolean_c = true;
                this.b.var_b_a.i = fd.p();
            }
            aK.a().f(aJ.co, ((n)dk.var_dE_a).ag, this.i.V);
        }
    }

}

