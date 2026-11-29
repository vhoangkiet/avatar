package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hz
extends fh {
    public static final a a;
    private boolean eD;
    private long bu;
    private Vector bj;
    private final fh d = fi.b();
    public hz() {
        this.bu = System.currentTimeMillis();
    }

    static {
        a = new a();
    }

    @Override
    protected synchronized void eB() {
        fv fv2 = fv.a;
        if (hC.bk.isEmpty() && hC.bl.isEmpty()) {
            this.aj("Không có item nào trong danh sách cài đặt!");
            return;
        }
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (!fv2.L()) {
            if (fv2.H() && fv2.w() == -1) {
                fv2.fj();
                return;
            }
            if (fv2.F()) {
                long l2 = System.currentTimeMillis() - this.F;
                if (l2 < 2000L) {
                    fU.f(2000L - l2);
                }
                if (fE.u(23)) {
                    fU.f(3000L);
                    this.bu = System.currentTimeMillis();
                }
                return;
            }
            if (System.currentTimeMillis() - this.bu > 30000L) {
                this.bu = System.currentTimeMillis();
                fv fv3 = fv2;
                fv3.Y(fv3.z(), fv2.A());
                fv fv4 = fv2;
                fv4.c(fv4.z(), fv2.A(), 2, 0);
                fU.f(1000L);
            }
            if (this.bj == null) {
                this.bj = fs.a(5000L);
                return;
            }
            this.v(fv2);
        }
    }

    @Override
    protected void eD() {
        this.bj = null;
    }

    @Override
    public String toString() {
        return "Auto dùng vật phẩm";
    }

    private void aj(String string) {
        if (this.d != null) {
            fi.eJ();
            return;
        }
        fi.eL();
        fL.K(string);
    }

    public boolean d(Vector vector) {
        this.bj = vector;
        return true;
    }

    private static el a(Object object) {
        if (object instanceof el) {
            return (el)object;
        }
        return null;
    }

    private void v(fv fv2) {
        el el2;
        int n2;
        int n3 = -1;
        for (n2 = 0; n2 < this.bj.size(); ++n2) {
            el2 = hz.a(this.bj.elementAt(n2));
            if (el2 == null || !hC.a(hC.bk, el2.P)) continue;
            n3 = el2.P;
            break;
        }
        for (n2 = 0; n2 < this.bj.size(); ++n2) {
            el2 = hz.a(this.bj.elementAt(n2));
            if (el2 == null || !hC.a(hC.bl, el2.P)) continue;
            fv2.X(el2.P, 1);
            fU.f(100L);
        }
        if (n3 != -1) {
            this.eD = false;
            int n4 = fH.c.H();
            hE.a.bC(n3);
            if (!fH.c.b(n4, 5000L)) {
                this.bj = null;
                return;
            }
            if (this.eD) {
                hC.bk.removeElement(new Short((short)n3));
            }
            fU.f(100L);
            return;
        }
        this.aj("Đã xong việc!");
    }

    @Override
    protected boolean boolean_b(String string) {
        String string2;
        if ((string2 = string.trim().toLowerCase()).indexOf("nhận được") == -1 && string2.indexOf(". số lượng") == -1) {
            if (string2.startsWith("không tìm thấy vật phẩm")) {
                this.bj = null;
                fH.c.fR();
                return true;
            }
            if (!(string2.startsWith("không thể sử dụng") || string2.startsWith("số lượng") || string2.equals("trên người và trong rương bạn đã có vật phẩm giống nhau"))) {
                return super.boolean_b(string);
            }
            this.eD = true;
            fH.c.fR();
            return true;
        }
        fH.c.fR();
        return true;
    }

    @Override
    public void eE() {
        super.eE();
        this.bj = null;
    }

    public static void aD() {
        fi.void_a(new hz());
    }

    static final class a
    implements hJ.a {
        a() {
        }

        @Override
        public fh c() {
            return new hz();
        }
    }
}

