package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class f {
    public int u;
    private int y;
    private static int B;
    private int z;
    private static int C;
    public n var_n_a;
    public int s;
    private static f var_f_a;
    public static boolean e;
    private int v;
    private int w;
    public long var_long_a;
    public int r;
    public static boolean d;
    private int A;
    private int x;
    public int t;

    static {
        d = false;
    }

    public final void l() {
        if (!d) {
            if (this.r != this.t) {
                this.x = this.t - this.r << 1;
                this.y += this.x;
                this.r += this.y >> 4;
                this.y &= 15;
                if (this.r < 0) {
                    this.r = 0;
                }
                if (this.r > this.v) {
                    this.r = this.v;
                }
            }
        } else {
            if (this.r < 0) {
                this.r = 0;
            }
            if (this.r > dk.aB * dk.C * g.D - fd.var_int_C) {
                this.r = dk.aB * dk.C * g.D - fd.var_int_C;
            }
        }
        if (this.s != this.u) {
            this.z = this.u - this.s << 1;
            this.A += this.z;
            this.s += this.A >> 4;
            this.A &= 15;
            if (this.s > this.w) {
                this.s = this.w;
            }
        }
    }

    public static f a() {
        if (var_f_a == null) {
            var_f_a = new f();
        }
        return var_f_a;
    }

    public final void k() {
        this.r = this.t;
        this.s = this.u;
    }

    private void n() {
        if (dk.dR >= 0 && dk.dR < dk.var_byte_arr_u.length && dk.var_byte_arr_u[dk.dR] == -1 && dk.t == null && fd.aF > dk.aC * C) {
            f f2 = this;
            f2.s = f2.u = -(fd.aF - dk.aC * C) / 2;
        }
        if (fd.var_int_C > dk.aB * C) {
            f f3 = this;
            f3.r = f3.t = -(fd.var_int_C - dk.aB * C) / 2;
        }
    }

    public static void a(int n2) {
        B = n2;
    }

    public final void a(int n2, int n3) {
        this.var_long_a = 0L;
        this.t = n2 - fd.ib;
        this.u = n3 - fd.ic;
        if (this.t < 0) {
            this.t = 0;
        }
        if (this.t > dk.aB * C - fd.var_int_C) {
            this.t = dk.aB * C - fd.var_int_C;
        }
        if (this.u > dk.aC * C - fd.aF) {
            this.u = dk.aC * C - fd.aF;
        }
        this.n();
    }

    public final void m() {
        this.l();
        if (System.currentTimeMillis() / 100L - this.var_long_a >= 20L && !e) {
            int n2 = this.var_n_a.N == 0 ? this.var_n_a.H * g.D + B : this.var_n_a.H * g.D - B;
            this.t = n2 - fd.ib;
            this.u = (((dE)this.var_n_a).I + this.var_n_a.D) * g.D - (fd.aF - (fd.ic - C));
            if (this.var_n_a.N == n.M) {
                if (this.var_n_a.H * g.D < fd.ib) {
                    this.t = 0;
                }
            } else if (this.var_n_a.H * g.D > dk.aB * C - fd.ib) {
                this.t = dk.aB * C - fd.var_int_C;
            }
            this.n();
        }
    }

    public final void b(int n2) {
        block9: {
            block12: {
                block10: {
                    block11: {
                        if (this.var_n_a == null) break block9;
                        e = false;
                        C = dk.C * g.D;
                        B = fd.var_int_C / 10;
                        if (this.var_n_a.H * g.D <= fd.ib) break block10;
                        if (this.var_n_a.H * g.D >= dk.aB * C - fd.ib - C) break block11;
                        this.t = this.var_n_a.H * g.D - fd.ib;
                        break block12;
                    }
                    this.t = dk.aB * C - fd.var_int_C;
                    if (this.t >= 0) break block12;
                }
                this.t = 0;
            }
            if (fd.var_int_C > dk.aB * C) {
                this.t = -(fd.var_int_C - dk.aB * C) / 2;
            }
            this.u = fd.aF > dk.aC * C && (n2 - 1 == 57 || n2 - 1 == 58 || n2 - 1 == 59 || n2 - 1 == 108) ? -(fd.aF - dk.aC * C) / 2 : dk.aC * C - fd.aF;
            this.v = dk.aB * C - fd.var_int_C;
            this.w = dk.aC * C - fd.aF;
            this.r = this.t;
            if (this.r < 0) {
                this.r = 0;
            }
            if (this.r > this.v) {
                this.r = this.v;
            }
            if (this.s > this.w) {
                this.s = this.w;
            }
            if (this.u > this.w) {
                this.u = this.w;
            }
        }
    }

    public final void b(int n2, int n3) {
        f f2 = this;
        f2.r = f2.t = 0;
        f f3 = this;
        f3.s = f3.u = 0;
    }

}

