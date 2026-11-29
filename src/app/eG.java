package app;
/*
 * Decompiled with CFR 0.152.
 */
final class eG
implements be {
    private final byte bO;
    private eo a;

    eG(eo eo2, byte by2) {
        this.a = eo2;
        this.bO = by2;
    }

    static {
    }

    @Override
    public final void aT() {
        int n2;
        if ((n2 = eo.var_eo_a.c("" + this.bO)) == -1) {
            aY.a().k(this.bO);
        } else {
            eo.var_eo_a.o((byte[])eo.a(this.a).elementAt(n2));
        }
        this.a.ac = 1;
    }

}

