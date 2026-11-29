package app;
/*
 * Decompiled with CFR 0.152.
 */
final class cE
implements be {
    private aJ b;
    private final b c;

    cE(aJ aJ2, b b2) {
        this.b = aJ2;
        this.c = b2;
    }

    static {
    }

    @Override
    public final void aT() {
        int n2 = 0;
        for (int i2 = 0; i2 < aJ.B.size(); ++i2) {
            df df2 = (df)aJ.B.elementAt(i2);
            aH aH2 = aJ.aH_a(df2.V);
            if (df2.V != 120) continue;
            aJ.a(this.b, aH2, df2.V, this.c);
            n2 = 1;
            break;
        }
        if (n2 == 0) {
            fd.w(et.eH);
            aJ.aJ_a().d(8, -1);
        }
    }

}

