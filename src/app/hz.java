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
            this.aj("Kh\u00f4ng c\u00f3 item n\u00e0o trong danh s\u00e1ch c\u00e0i \u0111\u1eb7t!");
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
        return "Auto d\u00f9ng v\u1eadt ph\u1ea9m";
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
        this.aj("\u0110\u00e3 xong vi\u1ec7c!");
    }

    @Override
    protected boolean boolean_b(String string) {
        String string2;
        if ((string2 = string.trim().toLowerCase()).indexOf("nh\u1eadn \u0111\u01b0\u1ee3c") == -1 && string2.indexOf(". s\u1ed1 l\u01b0\u1ee3ng") == -1) {
            if (string2.startsWith("kh\u00f4ng t\u00ecm th\u1ea5y v\u1eadt ph\u1ea9m")) {
                this.bj = null;
                fH.c.fR();
                return true;
            }
            if (!(string2.startsWith("kh\u00f4ng th\u1ec3 s\u1eed d\u1ee5ng") || string2.startsWith("s\u1ed1 l\u01b0\u1ee3ng") || string2.equals("tr\u00ean ng\u01b0\u1eddi v\u00e0 trong r\u01b0\u01a1ng b\u1ea1n \u0111\u00e3 c\u00f3 v\u1eadt ph\u1ea9m gi\u1ed1ng nhau"))) {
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

