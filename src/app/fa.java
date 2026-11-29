package app;
/*
 * Decompiled with CFR 0.152.
 */
final class fa
implements be {
    private final b f;
    private aJ b;

    fa(aJ aJ2, b b2) {
        this.b = aJ2;
        this.f = b2;
    }

    static {
    }

    @Override
    public final void aT() {
        int n2 = 0;
        for (int i2 = 0; i2 < aJ.B.size(); ++i2) {
            df df2 = (df)aJ.B.elementAt(i2);
            if (aJ.aH_a((int)df2.V).L != 6) continue;
            aK.a().f(aJ.co, this.f.ag, df2.V);
            n2 = 1;
            this.b.void_c(10, -1);
            break;
        }
        if (n2 == 0) {
            aJ.aJ_a().d(8, -1);
            fd.w(et.eL);
        }
    }

}

