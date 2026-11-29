package app;
/*
 * Decompiled with CFR 0.152.
 */
final class cg
implements be {
    private final eu[] d;

    cg(cO cO2, eu[] euArray) {
        this.d = euArray;
    }

    static {
    }

    @Override
    public final void aT() {
        if (this.d[0].g().equals("")) {
            fd.w("B\u1ea1n ch\u01b0a nh\u1eadp t\u00ean");
            return;
        }
        if (!this.d[1].g().equals("") && !this.d[2].g().equals("")) {
            if (!this.d[1].g().equals(this.d[2].g())) {
                fd.w("Hai m\u1eadt kh\u1ea9u kh\u00f4ng gi\u1ed1ng nhau");
                return;
            }
            fd.var_aF_a = null;
            aY.a().c(this.d[0].g().toLowerCase(), this.d[1].g().toLowerCase(), this.d[3].g());
            return;
        }
        fd.w("B\u1ea1n ch\u01b0a nh\u1eadp m\u1eadt kh\u1ea9u");
    }

}

