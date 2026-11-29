package app;
/*
 * Decompiled with CFR 0.152.
 */
final class ci
implements be {
    private int bt;
    private dQ e;
    private int dF;
    private short ar;
    private dp f;
    private String D;
    private int dE;
    public ci(dp dp2, dQ dQ2, short s2, int n2, String string, int n3, int n4) {
        this.f = dp2;
        this.e = dQ2;
        this.ar = s2;
        this.dF = n2;
        this.D = string;
        this.dE = n3;
        this.bt = n4;
    }

    static {
    }

    @Override
    public final void aT() {
        if (this.dF == 100) {
            dQ dQ2 = this.e.aH == -1 ? j.dQ_a(this.ar) : this.e;
            hu.a(this.ar, dQ2 == null ? "" : dQ2.var_java_lang_String_a, new bA(this.f, this.ar));
            return;
        }
        if (this.dF == 26) {
            fd.eu();
            dp.a().al(this.ar);
            eb.a().i();
            return;
        }
        dQ dQ3 = this.e;
        if (this.e.aH == -1) {
            dQ3 = j.dQ_a(this.ar);
        }
        if (this.dE != -1 && this.dF != 17 && this.dF != 18) {
            if (hy.a(dk.dR, this.D)) {
                hy.a(this.D, this.dE, this.dF, this.bt, dQ3.var_java_lang_String_a, new cA(this.f, this.dE, this.dF, this.bt));
                return;
            }
            fd.a(this.D, new cA(this.f, this.dE, this.dF, this.bt));
            return;
        }
        dp.b(dQ3);
    }

}

