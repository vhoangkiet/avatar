package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class F
extends c {
    public static int bn;
    public static h f;
    public F(int n2, byte by2, byte by3) {
        super(0, 0, n2, by2);
        this.j = 0;
        ((c)this).f = (byte)0;
        bn += 1;
    }

    static {
        bn = 0;
    }

    private static int int_d() {
        return v.g((dk.aB - aJ.cq - aJ.cp - 5) * 6) << 2;
    }

    @Override
    public final void g() {
        super.g();
    }

    @Override
    public final void void_a() {
        this.var_h_a = new h();
        if (this.j == this.ag) {
            F f2 = this;
            f2.ai = this.var_h_a.H = (aJ.cp + 3) * 24 + F.int_d();
            f2.H = this.var_h_a.H;
            F f3 = this;
            f3.aj = this.var_h_a.I = 72 + (v.g(24) << 2);
            ((dE)f3).I = this.var_h_a.I;
            return;
        }
        this.c();
        if (!dk.k(this.H, ((dE)this).I)) {
            h h2;
            this.var_h_a = h2 = new h((aJ.cp + 3) * 24 + F.int_d(), 72 + (v.g(24) << 2));
        }
        F f4 = this;
        f4.H = f4.ai = this.var_h_a.H;
        F f5 = this;
        ((dE)f5).I = f5.aj = this.var_h_a.I;
    }

    @Override
    public final void a(h h2) {
        h h3;
        this.var_h_a = h3 = new h(h2.H - 48 + F.int_d(), h2.I - 48 + (v.g(24) << 2));
    }
}

