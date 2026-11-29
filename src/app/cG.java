package app;
/*
 * Decompiled with CFR 0.152.
 */
final class cG
implements be {
    private aJ a;
    private final b e;
    cG(aJ aJ2, b b2) {
        this.a = aJ2;
        this.e = b2;
    }

    static {
    }

    @Override
    public final void aT() {
        int n2 = 0;
        d d2 = aG.d_a((int)this.e.var_byte_c);
        for (int i2 = 0; i2 < aJ.B.size(); ++i2) {
            df df2 = (df)aJ.B.elementAt(i2);
            aH aH2 = aJ.aH_a(df2.V);
            if (aH2.i != d2.h || aH2.L != 5 || df2.l <= 0) continue;
            n2 = 1;
            this.e.var_boolean_b = false;
            aJ.aJ_a();
            aJ.a(aH2.V, this.e.ag);
            this.a.void_c(10, -1);
        }
        if (n2 == 0) {
            fd.w(et.L);
            this.a.d(8, -1);
        }
    }
}

