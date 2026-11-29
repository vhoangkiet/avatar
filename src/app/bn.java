package app;
/*
 * Decompiled with CFR 0.152.
 */
final class bn
implements be {
    private final _do c;
    private bb b;
    private final String v;
    bn(bb bb2, _do do_, String string) {
        this.b = bb2;
        this.c = do_;
        this.v = string;
    }

    static {
    }

    @Override
    public final void aT() {
        dn dn2 = new dn(2, bb.int_c(this.b) * 24, bb.int_d(this.b) * 24, 1, this.c.aE);
        l.a().a(dn2);
        bb.a(this.b, this.v);
    }

}

