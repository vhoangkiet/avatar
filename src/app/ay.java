package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class ay
extends b {
    public static h h;
    public static byte ao;
    public static short J;
    public ay() {
    }

    public ay(int n2, byte by2) {
        super(0, 0, n2, by2);
        ao = (byte)(ao + 1);
    }

    static {
        ao = (byte)0;
        J = (short)-1;
    }

    @Override
    public final void h() {
        if (!this.var_boolean_a && v.f(2) == 0) {
            this.var_int_e = 200;
        }
        if (this.var_boolean_a && v.a(ay.h.H, ay.h.I, this.H, ((dE)this).I) < 18) {
            this.var_boolean_a = false;
            this.var_boolean_b = false;
            this.var_int_e = 200;
            aJ.aJ_a();
            aJ.a(J, this.ag);
        }
        super.h();
    }

    @Override
    public final void g() {
        h h2;
        if (this.var_boolean_a) {
            h h3;
            this.am = 2;
            this.var_h_a = h3 = h;
            return;
        }
        this.var_h_a = h2 = new h(288 + (v.g(126) << 2), 24 + (v.g(36) << 2));
    }

    @Override
    public final void void_a() {
        this.i((aJ.cp + 3) * 24 + (v.g((dk.aB - aJ.cq - aJ.cp - 5) * 6) << 2), 48 + (v.g(30) << 2));
    }

    @Override
    public final void c() {
        this.var_h_a = new h();
        this.g();
    }

    @Override
    public final void void_d() {
        if (J == -1) {
            this.var_boolean_a = false;
            return;
        }
        if (this.var_boolean_b && !this.var_boolean_a) {
            this.var_boolean_a = true;
        }
    }
}

