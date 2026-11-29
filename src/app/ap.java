package app;
/*
 * Decompiled with CFR 0.152.
 */
final class ap
implements be {
    private final int bK;
    private final int bJ;
    private final el c;
    ap(ao ao2, int n2, int n3, el el2) {
        this.bJ = n2;
        this.bK = n3;
        this.c = el2;
    }

    static {
    }

    @Override
    public final void aT() {
        if (this.bJ == 2) {
            aY.a().b(1, this.bK, this.c.P);
        } else if (this.bJ == 3) {
            aY.a().b(0, this.bK, this.c.P);
        } else {
            aY.a().a(this.c.P, (byte)this.bJ);
        }
        fd.ev();
    }

}

