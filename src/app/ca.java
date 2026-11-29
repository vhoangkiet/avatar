package app;
/*
 * Decompiled with CFR 0.152.
 */
final class ca
implements be {
    private final eu[] c;
    private final String A;
    private dC a;

    ca(dC dC2, String string, eu[] euArray) {
        this.a = dC2;
        this.A = string;
        this.c = euArray;
    }

    static {
    }

    @Override
    public final void aT() {
        dC dC2 = this.a;
        String string = this.A;
        String string2 = this.c[0].g();
        String string3 = this.c[1].g();
        if (string2.equals("")) {
            fd.w(et.t[0]);
            return;
        }
        if (string3.equals("")) {
            fd.w(et.t[1]);
            return;
        }
        aY.a().b(string, string2, string3);
        dC dC3 = dC2;
        dC3.d(dC3.a.ag, dC2.a.N);
        fd.ev();
    }
}

