package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class B
extends b {
    public static short J;
    public static h e;
    public static byte ab;
    public static h d;
    public static byte aa;

    public B() {
    }

    public B(int n2, byte by2) {
        super(0, 0, n2, by2);
        aa = (byte)(aa + 1);
    }

    static {
        aa = (byte)0;
        ab = (byte)5;
        J = (short)-1;
    }

    @Override
    public final void h() {
        super.h();
        if (this.var_boolean_a && v.h(B.d.H - this.H) < 20 && v.h(B.d.I - ((dE)this).I) < 15) {
            this.var_boolean_a = false;
            this.var_boolean_b = false;
            aJ.aJ_a();
            aJ.a(J, this.ag);
        }
        this.var_int_e = 100 + 50 * (this.var_byte_c - 50);
    }

    @Override
    public final void c() {
        h h2;
        this.var_h_a = new h();
        if (!this.var_boolean_a) {
            h h3;
            this.var_h_a = h3 = new h(aJ.var_h_k.H + 12 + (v.g(aJ.cp * 6) << 2), aJ.var_h_k.I + 12 + (v.g(18) << 2));
            return;
        }
        this.var_h_a = h2 = d;
    }

    @Override
    public final void void_d() {
        if (this.var_boolean_b && !this.var_boolean_a && J != -1) {
            this.var_boolean_a = true;
        }
    }

    @Override
    public final void void_a() {
        this.i(aJ.var_h_k.H + 48 + (v.g((aJ.cp - 2) * 6) << 2), aJ.var_h_k.I + 24 + (v.g(12) << 2));
    }
}

