package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gs
extends fh {
    private volatile boolean df;
    private volatile boolean dh;
    private boolean dd;
    private gG b;
    public static final fU l;
    private volatile int kP;
    private gG a;
    private int kO;
    private int iu;
    private volatile boolean dg;
    private volatile boolean de;
    private String ga = "S\u1eefa dinh d\u01b0\u1ee1ng";
    public gs() {
        this.iu = gr.cK ? 0 : 1;
        gF.dR();
        gH.dR();
    }

    static {
        l = new fU();
    }

    @Override
    protected void eB() throws Exception {
        gu gu2;
        if (!gs.d(gu2 = gu.a)) {
            this.gl();
            return;
        }
        if (this.a(180000L)) {
            fr.B("CH\u0102M EM B\u00c9 3 ph\u00fat kh\u00f4ng ti\u1ebfn tri\u1ec3n \u1edf b\u01b0\u1edbc " + this.iu);
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (this.iu == 3) {
            this.Q(gu2);
            return;
        }
        if (gu2.w() != 110) {
            this.N(gu2);
            return;
        }
        this.P(gu2);
    }

    public static boolean d(gu gu2) {
        if (gu2.ac() && (gr.cK || gr.cM || gr.cO)) {
            return true;
        }
        return false;
    }

    private void N(gu gu2) {
        if (gu2.w() != 21) {
            this.O(gu2);
            if (gu2.R()) {
                fU.f(3500L);
                return;
            }
        } else if (gu2.ad()) {
            fU.f(1000L);
        }
    }

    private void P(gu gu2) {
        if (!this.dd) {
            int n2 = this.a(0, l);
            gF.dn = true;
            gu2.gI();
            if (this.a(l, n2, 15000L)) {
                this.dd = true;
            }
            gF.dn = false;
        }
        if (gF.s() == 0) {
            this.dd = false;
            fi.eJ();
            return;
        }
        switch (this.iu) {
            case 0: {
                this.gu();
                return;
            }
            case 1: {
                this.gv();
                return;
            }
            case 2: {
                this.gw();
                return;
            }
        }
        fi.eJ();
    }

    private void gu() {
        this.iu = !gr.cM && !gr.cO ? -1 : 1;
        int n2 = gF.v("Thu ho\u1ea1ch");
        if (n2 != -1) {
            int n3 = this.a(2, gw.t);
            gF.bA(n2);
            if (this.a(gw.t, n3, 5000L)) {
                fU.f(500L);
            }
        }
    }

    private void gv() {
        this.iu = -1;
        gH.dR();
        int n2 = gF.v("Baby");
        if (n2 != -1) {
            int n3;
            int n4 = this.a(1, gw.q);
            gF.bA(n2);
            if (this.a(gw.q, n4, 5000L)) {
                fU.f(500L);
            }
            if ((n3 = gH.s() == 0 ? -1 : gH.v("Qu\u1ea3n L\u00fd Em B\u00e9")) != -1) {
                this.de = false;
                int n5 = gH.ac();
                int n6 = gH.ad();
                gH.dR();
                int n7 = this.a(1, gw.q);
                gH.r(n5, n6, n3);
                if (this.a(gw.q, n7, 5000L)) {
                    if (this.de) {
                        fi.eJ();
                        return;
                    }
                    if (gH.s() != 0) {
                        this.a = gG.a();
                        gH.dR();
                        this.ga = "S\u1eefa dinh d\u01b0\u1ee1ng";
                        this.iu = 2;
                        fU.f(500L);
                    }
                }
            }
        }
    }

    private void Q(gu gu2) {
        if (gu2.w() != 25) {
            this.O(gu2);
            if (gu2.Q()) {
                fU.f(3000L);
                return;
            }
        } else {
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;
            while (n3 < 10 && (n4 != 1 || gu2.T() >= 2 || gu2.M() >= 2)) {
                this.dh = false;
                int n5 = this.a(2, gw.t);
                gu2.bw(n4);
                if (this.a(gw.t, n5, 5000L)) {
                    if (this.dh) {
                        if (!gr.cN || n4 != 0) break;
                        n4 = 1;
                        fU.f(100L);
                        continue;
                    }
                    ++n2;
                    fU.f(100L);
                }
                ++n3;
            }
            if (n2 > 0) {
                this.iu = 1;
                return;
            }
            fi.eJ();
        }
    }

    static int r(String string) {
        int n2;
        if ((n2 = string.lastIndexOf(58)) == -1) {
            return 0;
        }
        String string2 = fy.f(string.substring(n2 + 1).trim());
        try {
            if (string2.length() == 0) {
                return 0;
            }
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    @Override
    protected void eC() {
        gH.dn = false;
        gF.dn = false;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (this.kP == 2) {
            if (this.iu == 3) {
                if (string.indexOf("s\u1eefa") != -1 && string.indexOf("th\u00e0nh c\u00f4ng") != -1) {
                    this.dh = false;
                    gw.t.fR();
                    return true;
                }
                if (string.startsWith("B\u1ea1n kh\u00f4ng \u0111\u1ee7") || string.startsWith("Ch\u1ee9c n\u0103ng ch\u1ec9 d\u00e0nh cho")) {
                    this.dh = true;
                    gw.t.fR();
                    return true;
                }
            } else {
                if (string.startsWith("C\u00e2y t\u00ecnh y\u00eau \u0111\u00e3 h\u1ebft tim")) {
                    gw.t.fR();
                    return true;
                }
                if (string.startsWith("B\u1ea1n thu ho\u1ea1ch \u0111\u01b0\u1ee3c ") && string.indexOf(" tim t\u1eeb c\u00e2y t\u00ecnh y\u00eau") != -1) {
                    int n2 = gs.b(string, "B\u1ea1n thu ho\u1ea1ch \u0111\u01b0\u1ee3c ", " tim t\u1eeb c\u00e2y t\u00ecnh y\u00eau");
                    if (n2 > 0) {
                        fS.bh(n2);
                    }
                    gw.t.fR();
                    return true;
                }
            }
        }
        if (this.kP == 1) {
            if (string.startsWith("Ch\u1ee9c n\u0103ng qu\u1ea3n l\u00fd em b\u00e9 ch\u1ec9 \u0111\u01b0\u1ee3c")) {
                this.de = true;
                gw.q.fR();
                return true;
            }
            if (string.startsWith("B\u1ea1n c\u1ea7n c\u00f3 s\u1eefa")) {
                this.df = true;
                gw.q.fR();
                return true;
            }
        }
        if (this.kP == 3) {
            if (string.startsWith("B\u1ea1n \u0111\u00e3 h\u1ebft s\u1eefa")) {
                this.df = true;
                this.dg = false;
                fH.c.fR();
                return true;
            }
            if (string.startsWith("Em b\u00e9 \u0111\u00e3 \u0103n no")) {
                this.dg = true;
                fH.c.fR();
                return true;
            }
            if (string.startsWith("Yummi! Em b\u00e9 \u0111\u00e3 \u0111\u01b0\u1ee3c \u0103n ngon")) {
                this.dg = gs.r(string) >= 10 ? true : false;
                fH.c.fR();
                return true;
            }
        }
        if (this.kP == 4 && (string.startsWith("N\u00e2ng c\u1ea5p th\u00e0nh c\u00f4ng") || string.startsWith("B\u1ea1n c\u1ea7n cho b\u00e9 \u0103n no") || string.startsWith("Ch\u01b0a \u0111\u1ebfn th\u1eddi gian n\u00e2ng c\u1ea5p") || string.startsWith("B\u1ea1n c\u1ea7n \u0111\u1ea1t c\u1ea5p \u0111\u1ed9 h\u1eb9n h\u00f2") || string.trim().endsWith("Kh\u00f4ng th\u1ec3 n\u00e2ng c\u1ea5p"))) {
            gw.o.fR();
            return true;
        }
        return super.boolean_b(string);
    }

    private void O(gu gu2) {
        long l2 = System.currentTimeMillis() - this.F;
        if (gu2.F() && l2 < 2000L) {
            fU.f(2000L - l2);
        }
    }

    @Override
    public String toString() {
        return "Ch\u0103m em b\u00e9";
    }

    private boolean a(fU fU2, int n2, long l2) {
        boolean bl2;
        try {
            bl2 = fU2.b(n2, l2);
        }
        finally {
            this.kP = 0;
            gH.dn = false;
        }
        if (bl2) {
            this.eG();
        }
        return bl2;
    }

    private int a(int n2, fU fU2) {
        this.kP = n2;
        gH.dn = n2 == 1 ? true : false;
        return fU2.H();
    }

    static int b(String string, String string2, String string3) {
        int n2;
        int n3;
        if ((n3 = string.indexOf(string3, n2 = string2.length())) <= n2) {
            return 0;
        }
        try {
            return Integer.parseInt(string.substring(n2, n3).trim());
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    private void gw() {
        if (this.a != null && this.a.s() != 0) {
            if (this.kO >= this.a.s()) {
                this.kO = 0;
                fi.eJ();
                return;
            }
            try {
                int n2;
                gH.dR();
                int n3 = this.a(1, gw.q);
                this.a.bA(this.kO);
                if (this.a(gw.q, n3, 15000L)) {
                    fU.f(500L);
                }
                if ((n2 = gH.s() == 0 ? -1 : gH.v("Cho \u0103n")) != -1) {
                    int n4;
                    this.b = gG.a();
                    int n5 = gH.ac();
                    int n6 = gH.ad();
                    gH.dR();
                    this.df = false;
                    int n7 = this.a(1, gw.q);
                    gH.r(n5, n6, n2);
                    if (this.a(gw.q, n7, 15000L)) {
                        if (this.df) {
                            this.iu = 3;
                            return;
                        }
                        fU.f(500L);
                    }
                    if ((n4 = gH.s() == 0 ? -1 : gH.v(this.ga)) != -1) {
                        this.df = false;
                        this.dg = false;
                        int n8 = gH.ac();
                        int n9 = gH.ad();
                        int n10 = this.a(3, fH.c);
                        gH.r(n8, n9, n4);
                        if (this.a(fH.c, n10, 15000L)) {
                            if (this.df) {
                                if ("S\u1eefa dinh d\u01b0\u1ee1ng".equals(this.ga)) {
                                    this.ga = "S\u1eefa nh\u1eadp kh\u1ea9u";
                                    return;
                                }
                                this.iu = 3;
                                return;
                            }
                            if (this.dg) {
                                this.gx();
                                this.kO += 1;
                            }
                            return;
                        }
                    }
                }
            }
            catch (Exception exception) {}
            this.kO += 1;
            return;
        }
        fi.eJ();
    }

    private void gx() {
        int n2;
        if (gr.cO && this.b != null && (n2 = this.b.v("N\u00e2ng C\u1ea5p")) != -1) {
            int n3 = this.a(4, gw.o);
            this.b.bA(n2);
            if (this.a(gw.o, n3, 5000L)) {
                fU.f(500L);
            }
        }
    }

    private void gl() {
        if (this.boolean_w()) {
            fU.f(1000L);
            fi.eJ();
            return;
        }
        fi.eL();
    }
}

