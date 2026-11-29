package app;
/*
 * Decompiled with CFR 0.152.
 */
public abstract class hc
extends fh {
    protected boolean dZ;
    protected boolean ec;
    protected int lN;
    protected boolean eb;
    protected boolean dX = true;
    protected boolean ed;
    protected int lO;
    protected int aD;
    protected boolean dY = true;
    protected boolean ea;
    protected int gS;
    protected boolean ee;

    public hc() {
        this.dZ = true;
    }

    static {
    }

    final void bE(int n2) {
        hg hg2;
        int n3;
        if ((n3 = (hg2 = hg.a).U(n2)) < 99 && hg2.H(n2)) {
            int n4 = 99 - n3;
            int n5 = hg2.V(n2);
            if (n5 > 0) {
                if (hg2.K() >= n5 * n4) {
                    int n6 = hh.w.H();
                    hg2.p(n2, n4, 1);
                    if (hh.w.b(n6, 5000L)) {
                        fU.f(500L);
                    }
                    return;
                }
            } else {
                int n7 = hg2.W(n2);
                if (n7 > 0 && (hg2.T() >= n7 * n4 || hg2.M() >= n7 * n4)) {
                    int n8 = hh.w.H();
                    hg2.p(n2, n4, 2);
                    if (hh.w.b(n8, 5000L)) {
                        fU.f(500L);
                    }
                }
            }
        }
    }

    @Override
    public int int_u() {
        return this.aD;
    }

    protected final String z() {
        return "Đã farm xong: " + this.aD + (this.gS > 0 ? " / " + this.gS : "") + " lần!";
    }

    protected final boolean as() {
        hg hg2 = hg.a;
        C[] cArray = hg2.C_arr_a();
        for (int i2 = 0; i2 < cArray.length; ++i2) {
            C c2 = cArray[i2];
            if (c2 == null || !this.b(c2)) continue;
            if (this.ea && c2.ad > 0 && c2.ad < 100) {
                if (hg2.U(111) <= 0) {
                    this.bE(111);
                }
                for (int i3 = 0; c2.ad < 100 && i3 < 10 && hg2.V(); ++i3) {
                    if (!this.x(i2, 111)) {
                        if (!hg2.V() || hg2.U(111) > 0) break;
                        if (i2 > 0) {
                            --i2;
                        }
                        this.bE(111);
                        break;
                    }
                    this.ig();
                    if (this.ar()) {
                        return true;
                    }
                    fU.f(500L);
                }
            }
            if (this.dZ && c2.H) {
                if (hg2.U(123) <= 0) {
                    this.bE(123);
                }
                if (this.x(i2, 123)) {
                    this.lN += 1;
                    this.ig();
                    if (this.ar()) {
                        return true;
                    }
                    fU.f(500L);
                }
            }
            if (this.dY && c2.G) {
                if (hg2.U(124) <= 0) {
                    this.bE(124);
                }
                if (this.x(i2, 124)) {
                    this.lO += 1;
                    this.ig();
                    if (this.ar()) {
                        return true;
                    }
                    fU.f(500L);
                }
            }
            if (!this.dX) continue;
            c2.ae = (byte)(c2.a == 2 ? 123 : 37);
            c2.F = false;
            hg2.q(c2.bf, c2.bg, c2.ae);
            if (!this.x(i2, 100)) continue;
            this.ig();
            if (this.ar()) {
                return true;
            }
            fU.f(500L);
        }
        return false;
    }

    final void ig() {
        this.eG();
        this.aD += 1;
    }

    protected final boolean at() {
        hg hg2 = hg.a;
        b[] bArray = hg2.b_arr_a();
        for (int i2 = 0; i2 < bArray.length; ++i2) {
            int n2;
            b b2 = bArray[i2];
            if (b2 == null) continue;
            if (this.ee && b2.g < 100) {
                if (hg2.U(122) <= 0) {
                    this.bE(122);
                }
                for (int i3 = 0; b2.g < 100 && i3 < 10 && hg2.V(); ++i3) {
                    if (!this.y(b2.ag, 122)) {
                        if (!hg2.V() || hg2.U(122) > 0) break;
                        if (i2 > 0) {
                            --i2;
                        }
                        this.bE(122);
                        break;
                    }
                    this.ig();
                    if (this.ar()) {
                        return true;
                    }
                    fU.f(500L);
                }
            }
            String string = "";
            if (this.eb && b2.var_boolean_b && (n2 = this.T(b2.var_byte_c)) != -1) {
                if (hg2.U(n2) <= 0) {
                    this.bE(n2);
                }
                if (this.y(b2.ag, n2)) {
                    this.eG();
                    string = string + "No bụng";
                    this.aD += 1;
                    if (this.ar()) {
                        hg2.a(b2, string);
                        return true;
                    }
                    fU.f(500L);
                }
            }
            if (this.ec && b2.var_boolean_arr_a[1]) {
                if (hg2.U(120) <= 0) {
                    this.bE(120);
                }
                if (this.y(b2.ag, 120)) {
                    this.eG();
                    if (!string.equals("")) {
                        string = string + ", ";
                    }
                    string = string + "khỏi cúm";
                    this.aD += 1;
                    if (this.ar()) {
                        hg2.a(b2, string);
                        return true;
                    }
                    fU.f(500L);
                }
            }
            if (this.ed && b2.var_boolean_arr_a[0]) {
                if (hg2.U(121) <= 0) {
                    this.bE(121);
                }
                if (this.y(b2.ag, 121)) {
                    this.eG();
                    if (!string.equals("")) {
                        string = string + ", ";
                    }
                    string = string + "khỏi tiêu chảy";
                    this.aD += 1;
                    if (this.ar()) {
                        hg2.a(b2, string);
                        return true;
                    }
                    fU.f(500L);
                }
            }
            if (string.equals("")) continue;
            hg2.a(b2, string);
        }
        return false;
    }

    final boolean y(int n2, int n3) {
        int n4 = hh.x.H();
        hg.a.ar(n2, n3);
        return hh.x.b(n4, 5000L);
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("Bạn chỉ có thể mua tối đa") || string.startsWith("Bạn đã mua vật phẩm thành công")) {
            hh.w.fR();
            return true;
        }
        if (string.startsWith("Bạn không thể mua thêm") || string.equals("Hồ cá đã đầy")) {
            hh.x.fR();
            return true;
        }
        if (string.indexOf("điểm chuyên cần") == -1 && !string.startsWith("Bạn đã nhận quà báo danh") && string.indexOf("hoàn thành") == -1) {
            return super.boolean_b(string);
        }
        fH.f.fR();
        return true;
    }

    final boolean ar() {
        if (this.gS > 0 && this.aD >= this.gS) {
            return true;
        }
        return false;
    }

    protected int T(int n2) {
        switch (n2) {
            case 50: 
            case 56: {
                return 117;
            }
            case 51: 
            case 52: 
            case 55: 
            case 58: 
            case 60: 
            case 61: {
                return 118;
            }
            case 53: {
                return 119;
            }
            case 54: 
            case 59: {
                return 116;
            }
        }
        return -1;
    }

    protected final String y() {
        return "Số lần farm: " + this.aD + " / " + (this.gS > 0 ? String.valueOf(this.gS) : "KGH");
    }

    final boolean x(int n2, int n3) {
        int n4 = hh.w.H();
        hg.a.ar(n2, n3);
        return hh.w.b(n4, 5000L);
    }

    protected abstract boolean b(C var1);
}

