package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import java.util.Vector;

abstract class hw
extends fh {
    private final Vector bh = new Vector();
    private static final Random j;
    final int mn;
    private int mq;
    private final Vector bi = new Vector();
    long bs;
    private int mp;
    private fU D = new fU();
    static long br;
    long bt;
    private int mo;
    int aD;
    private int jZ;
    private String gj;

    hw(int n2) {
        fv fv2 = fv.a;
        this.jZ = n2;
        this.mn = fv2.w();
        this.mo = fv2.B();
        this.mp = fv2.z();
        this.mq = fv2.A();
        this.h();
    }

    static {
        j = new Random();
    }

    @Override
    public final int int_u() {
        return this.aD;
    }

    static boolean P(int n2) {
        if (n2 == 68 || n2 == 69 || n2 == 70) {
            return true;
        }
        return false;
    }

    static int k(int n2, int n3) {
        if (n2 > n3) {
            int n4 = n2;
            n2 = n3;
            n3 = n4;
        }
        return n2 + j.nextInt(n3 - n2 + 1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    protected void eB() {
        fv fv2;
        if ((fv2 = fv.a).L()) return;
        if (fv2.w() == this.mn) {
            if (fv2.B() != this.mo) {
                fv2.V(this.mp, this.mq);
                fv2.W(this.mn, this.mo);
                if (!hw.a(fv2, this.mo, 5000L)) return;
                fU.f(1500L);
                return;
            }
            this.s(fv2);
            return;
        }
        if (hw.P(this.mn)) {
            fi.eL();
            return;
        }
        if (!this.c(fv2)) return;
        if (!this.bh.isEmpty()) {
            this.bh.removeAllElements();
        }
        if (!fE.t(this.mn)) return;
        this.bt = System.currentTimeMillis();
        fU.f(fv2.B() == this.mo ? 1500L : 3500L);
    }

    static boolean r(String string) {
        if (string.startsWith("Khu v\u1ef1c \u0111\u00e3 \u0111\u1ea7y") || string.startsWith("\u0110i ch\u1ea7m ch\u1eadm th\u00f4i ch\u1ee9 b\u1ea1n") || string.startsWith("B\u1ea1n \u0111\u00e3 \u1edf khu v\u1ef1c n\u00e0y")) {
            return true;
        }
        return false;
    }

    long g() {
        return 3500L;
    }

    abstract int am();

    void s(fv fv2) {
        this.t(fv2);
    }

    @Override
    protected boolean a(int n2, int n3, int n4, String string) {
        if (n4 == -1) {
            this.boolean_b(string);
            this.D.fR();
            br = System.currentTimeMillis();
            return true;
        }
        if (n4 == this.am() && n2 == fv.a.y()) {
            this.D.fR();
            this.aD += 1;
            br = System.currentTimeMillis();
        } else if (n4 == 100 && this.am() == 101 && !hw.Q(fv.a.w())) {
            br = System.currentTimeMillis() + 1000L;
        }
        return false;
    }

    static boolean Q(int n2) {
        if (hw.P(n2) || n2 == 110) {
            return true;
        }
        return false;
    }

    @Override
    public void eE() {
        super.eE();
        this.h();
    }

    private i b(fv fv2) {
        Vector vector = fv2.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i)) continue;
            i i3 = (i)e2;
            if (i3.bi != 0 || i3.var_boolean_q || i3.P != 0 || i3.ag == fv2.y() || i3.ag >= 2000000000 || this.bh.contains(i3.var_java_lang_String_a) || this.bi.contains(i3.var_java_lang_String_a) || this.jZ != -1 && this.jZ != i3.ag) continue;
            return i3;
        }
        return null;
    }

    private void h() {
        this.bt = 0L;
        this.bs = System.currentTimeMillis();
        if (!this.bh.isEmpty()) {
            this.bh.removeAllElements();
        }
    }

    boolean c(fv fv2) {
        if (!fv2.D()) {
            if (System.currentTimeMillis() - this.bt >= this.g()) {
                return true;
            }
            return false;
        }
        long l2 = System.currentTimeMillis() - this.F;
        if (l2 < 2000L) {
            fU.f(2000L - l2);
        }
        return true;
    }

    static boolean R(int n2) {
        if (hw.Q(n2) || n2 != 25 && fE.boolean_m(n2)) {
            return true;
        }
        return false;
    }

    final void t(fv fv2) {
        long l2;
        long l3 = l2 = hw.Q(fv2.w()) ? 2000L : 6000L;
        if (System.currentTimeMillis() - br > l2) {
            int n2;
            i i2 = this.b(fv2);
            if (i2 == null) {
                if (!this.bh.isEmpty()) {
                    this.bh.removeAllElements();
                }
                this.u(fv2);
                return;
            }
            if (this.jZ == -1 && !this.bh.contains(i2.var_java_lang_String_a)) {
                this.bh.addElement(i2.var_java_lang_String_a);
            }
            if (Math.abs(fv2.z() - i2.H) > 100 || Math.abs(fv2.A() - ((dE)i2).I) > 100) {
                this.bs = System.currentTimeMillis();
                n2 = fv2.z() < i2.H ? i2.H - 12 : i2.H + 12;
                fv2.Y(n2, ((dE)i2).I);
                fv2.c(n2, ((dE)i2).I, 2, 0);
                fU.f(100L);
            }
            br = System.currentTimeMillis();
            this.gj = i2.var_java_lang_String_a;
            n2 = this.D.H();
            hE.a.ae(i2.ag, this.am());
            if (this.D.b(n2, 5000L)) {
                this.eG();
                this.bs = System.currentTimeMillis();
            }
        }
    }

    final void u(fv fv2) {
        if (System.currentTimeMillis() - this.bs > 15000L + (long)(hw.k(1, 30) * 1000)) {
            this.eG();
            this.bs = System.currentTimeMillis();
            fv fv3 = fv2;
            fv3.Y(fv3.z(), fv2.A());
            fv fv4 = fv2;
            fv4.c(fv4.z(), fv2.A(), 2, 0);
            fU.f(1000L);
        }
    }

    static boolean a(fv fv2, int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv2.B() != n2) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    final void iY() {
        if (this.gj != null) {
            if (!this.bi.contains(this.gj)) {
                this.bi.addElement(this.gj);
            }
            this.gj = null;
        }
        this.D.fR();
    }

}

