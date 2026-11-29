package app;
/*
 * Decompiled with CFR 0.152.
 */
public class c
extends b {
    public int j = 0;
    public byte f;

    public c(int n2, int n3, int n4, byte by2) {
        super(0, 0, n4, by2);
    }

    static {
    }

    @Override
    public void void_a() {
    }

    @Override
    public final void c() {
        if (!this.var_boolean_a && this.j == this.ag) {
            this.g();
            return;
        }
        h h2 = new h();
        if (this.var_boolean_a && aJ.var_java_util_Vector_arr_a[this.f].size() > 0) {
            dZ dZ2 = this.dZ_a();
            if (dZ2 != null) {
                h2.H = dZ2.H;
                h2.I = dZ2.I;
                this.am = 2;
                this.var_h_a = h2;
                return;
            }
            this.g();
            return;
        }
        int n2 = dk.Y.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            n n3 = (n)dk.Y.elementAt(i2);
            if (!(n3 instanceof c) || n3.ag != this.j) continue;
            h2 = new h(n3.H, ((dE)n3).I);
            break;
        }
        if (this.f != 1 && !dk.k(this.H, ((dE)this).I)) {
            this.g();
            return;
        }
        this.a(h2);
    }

    public void a(h h2) {
    }

    @Override
    public void void_b() {
        super.void_b();
    }

    public dZ dZ_a() {
        return (dZ)aJ.var_java_util_Vector_arr_a[this.f].elementAt(v.g(aJ.var_java_util_Vector_arr_a[this.f].size()));
    }

    @Override
    public final void h() {
        int n2 = aJ.var_java_util_Vector_arr_a[this.f].size();
        if (this.var_boolean_b && this.var_boolean_a && n2 > 0) {
            for (int i2 = 0; i2 < n2; ++i2) {
                dZ dZ2 = (dZ)aJ.var_java_util_Vector_arr_a[this.f].elementAt(i2);
                if (v.h(dZ2.H - this.H) > 2 || v.h(dZ2.I - ((dE)this).I) > 2) continue;
                aJ.var_java_util_Vector_arr_a[this.f].removeElement(dZ2);
                dk.Z.removeElement(dZ2);
                this.var_boolean_b = false;
                this.var_boolean_a = false;
                this.am = 1;
                aJ.aJ_a();
                aJ.a(dZ2.J, this.ag);
                break;
            }
        }
        super.h();
        this.var_int_e = 100 - (this.j != this.ag ? this.f * v.g(70) : 0);
    }

    @Override
    public final void f() {
        super.f();
        if (!this.var_boolean_a && this.ag == this.j && this.var_int_c > 150) {
            this.var_int_c = 150;
        }
    }

    @Override
    public final void void_d() {
        if (aJ.var_java_util_Vector_arr_a[this.f].size() == 0) {
            this.var_boolean_a = false;
            return;
        }
        if (this.var_boolean_b && !this.var_boolean_a) {
            this.var_boolean_a = true;
        }
    }

}

