package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class hj
extends hc {
    private static long aX;
    private int bj;
    private String gg = "";
    private int lR;
    private static long aZ;
    private volatile boolean dW;
    private int[] ag;
    private int lT;
    private static long ba;
    private static long aY;
    private int lS;
    private static long aW;
    private static long aR;
    private static long aU;
    private static long aT;
    private static long aV;
    private String[] am;
    private boolean eg;
    private static long aS;
    private volatile boolean eh;
    private int lQ;
    private static long bb;

    public hj(int n2, int n3, int n4) {
        this.lQ = Math.max(0, n2);
        this.lR = Math.max(0, n3);
        this.lS = Math.max(0, n4);
    }

    static {
        aR = 3000L;
        aS = 1000L;
        aT = 1500L;
        aU = 3500L;
        aV = 2500L;
        aW = 1000L;
        aX = 750L;
        aY = 2000L;
        aZ = 30000L;
        ba = 15000L;
        bb = 5000L;
    }

    void ag(String string) {
        this.gg = string;
        fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n xong: " + string + " (\u0111\u00e3 \u0111i " + this.bj + "/" + (this.ag == null ? 0 : this.ag.length) + " b\u1ea1n; gi\u00fap c\u00f2n " + this.lQ + ", c\u1ecf c\u00f2n " + this.lR + ", s\u00e2u c\u00f2n " + this.lS + ")");
        this.is();
        if (fv.a.w() != 25) {
            fE.t(25);
        }
        if (fi.b() == this) {
            fi.eJ();
        }
    }

    void iq() {
        int n2;
        fv fv2 = fv.a;
        hg hg2 = hg.a;
        fU.f(aR);
        if (fv2.w() != 25 && !fE.t(25)) {
            return;
        }
        fU.f(aS);
        fv2.Y(118, 21);
        fv2.c(118, 21, 2, 0);
        fU.f(aT);
        if (!hg2.af()) {
            n2 = hh.y.H();
            hg2.aK();
            hh.y.b(n2, 15000L);
        }
        if (hg2.ag()) {
            hg2.ho();
        }
        if (this.ag == null) {
            this.a(hg2.i_arr_a());
        }
        if (this.bj >= (n2 = this.ag.length)) {
            this.ag("h\u1ebft danh s\u00e1ch b\u1ea1n b\u00e8 (" + n2 + " ng\u01b0\u1eddi)");
            return;
        }
        String string = this.am[this.bj];
        fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n: m\u1edf farm " + string + " (" + (this.bj + 1) + "/" + n2 + ")");
        if (fv2.E()) {
            fv2.eu();
        }
        this.eh = false;
        hg2.bp(this.ag[this.bj]);
        if (this.ap()) {
            this.eg = false;
            this.lT = 0;
            fv2.eu();
            return;
        }
        if (this.eh && (this.lT += 1) <= 3) {
            fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n: m\u00e1y ch\u1ee7 b\u00e1o \"\u0110i ch\u1ea7m ch\u1eadm\" khi m\u1edf farm " + string + ", ch\u1edd r\u1ed3i m\u1edf l\u1ea1i (l\u1ea7n " + this.lT + ")");
            fv2.eu();
            fU.f(aU);
            return;
        }
        fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n: kh\u00f4ng v\u00e0o \u0111\u01b0\u1ee3c farm " + string + (this.eh ? " (m\u00e1y ch\u1ee7 v\u1eabn b\u00e1o \u0111i ch\u1ea7m ch\u1eadm)" : "") + ", sang ng\u01b0\u1eddi k\u1ebf");
        this.lT = 0;
        this.bj += 1;
    }

    boolean z(int n2, int n3) {
        int n4 = hh.A.H();
        hg.a.ar(n2, n3);
        return hh.A.b(n4, bb);
    }

    boolean ap() {
        this.dW = true;
        try {
            long l2 = System.currentTimeMillis() + aZ;
            int n2 = fH.a.H();
            while (System.currentTimeMillis() < l2) {
                if (!this.dW || fH.a.H() != n2) {
                    return false;
                }
                if (fv.a.w() == 53) {
                    return true;
                }
                fU.f(100L);
            }
            return false;
        }
        finally {
            this.dW = false;
        }
    }

    void ir() {
        fv fv2 = fv.a;
        hg hg2 = hg.a;
        if (fv2.E()) {
            fv2.eu();
        }
        if (!this.eg) {
            this.eg = true;
            fU.f(aV);
        }
        String string = hg2.A();
        int n2 = 0;
        if (this.lQ > 0) {
            if (hg2.U(100) <= 0) {
                this.bE(100);
            }
            while (this.lQ > 0 && n2 < 3) {
                if (fi.b() != this) {
                    return;
                }
                if (this.z(1, 100)) {
                    this.lQ -= 1;
                    this.ig();
                    n2 = 0;
                } else {
                    fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n " + string + ": t\u01b0\u1edbi \u00f4 1 server kh\u00f4ng x\u00e1c nh\u1eadn (l\u1ea7n " + ++n2 + ")");
                }
                fU.f(aW);
            }
        }
        C[] cArray = hg2.C_arr_a();
        n2 = 0;
        for (int i2 = 0; i2 < cArray.length && (this.lS > 0 || this.lR > 0) && n2 < 3; ++i2) {
            if (fi.b() != this) {
                return;
            }
            C c2 = cArray[i2];
            if (c2 == null || !this.b(c2)) continue;
            if (this.lS > 0 && c2.G) {
                n2 = this.a(i2, 124, string, n2);
            }
            if (this.lR <= 0 || !c2.H || n2 >= 3) continue;
            n2 = this.a(i2, 123, string, n2);
        }
        if (this.lQ <= 0 && this.lS <= 0 && this.lR <= 0) {
            this.ag("\u0111\u1ee7 s\u1ed1");
            return;
        }
        fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n " + string + ": " + (n2 >= 3 ? "3 l\u1ea7n li\u1ec1n server kh\u00f4ng x\u00e1c nh\u1eadn" : "h\u1ebft vi\u1ec7c \u1edf farm n\u00e0y") + " (c\u00f2n gi\u00fap " + this.lQ + ", s\u00e2u " + this.lS + ", c\u1ecf " + this.lR + "), sang ng\u01b0\u1eddi k\u1ebf");
        fU.f(aY);
        this.is();
        this.bj += 1;
    }

    void a(i[] iArray) {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < iArray.length; ++n2) {
            if (iArray[n2] == null) continue;
            ++n3;
        }
        this.ag = new int[n3];
        this.am = new String[n3];
        n3 = 0;
        for (n2 = 0; n2 < iArray.length; ++n2) {
            if (iArray[n2] == null) continue;
            this.ag[n3] = iArray[n2].ag;
            this.am[n3] = iArray[n2].var_java_lang_String_a;
            ++n3;
        }
        fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n: danh s\u00e1ch " + n3 + " ng\u01b0\u1eddi");
    }

    @Override
    protected boolean b(C c2) {
        if (c2.bh != -1 && c2.bi != 5) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Nhi\u1ec7m v\u1ee5: N\u00f4ng tr\u1ea1i b\u1ea1n b\u00e8";
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        String string;
        if ((string = hg.a.A()) != null) {
            fz.a(graphics, "Farm b\u1ea1n: ".concat(String.valueOf(string)), n2);
            n2 += 14;
        }
        if (this.lQ > 0) {
            fz.a(graphics, "Gi\u00fap b\u1ea1n b\u00e8 c\u00f2n: " + this.lQ, n2);
            n2 += 14;
        }
        if (this.lR > 0) {
            fz.a(graphics, "Di\u1ec7t c\u1ecf c\u00f2n: " + this.lR, n2);
            n2 += 14;
        }
        if (this.lS > 0) {
            fz.a(graphics, "Di\u1ec7t s\u00e2u c\u00f2n: " + this.lS, n2);
        }
    }

    int a(int n2, int n3, String string, int n4) {
        boolean bl2;
        if (hg.a.U(n3) <= 0) {
            this.bE(n3);
        }
        if (bl2 = this.z(n2, n3)) {
            if (n3 == 124) {
                this.lS -= 1;
                this.lO += 1;
            } else {
                this.lR -= 1;
                this.lN += 1;
            }
            this.ig();
        } else {
            fr.B("NV n\u00f4ng tr\u1ea1i b\u1ea1n " + string + ": " + (n3 == 124 ? "x\u1ecbt s\u00e2u" : "x\u1ecbt c\u1ecf") + " \u00f4 " + n2 + " server kh\u00f4ng x\u00e1c nh\u1eadn (l\u1ea7n " + (n4 + 1) + ")");
        }
        fU.f(aX);
        if (bl2) {
            return 0;
        }
        return n4 + 1;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (this.dW && string.startsWith("\u0110i ch\u1ea7m ch\u1eadm th\u00f4i ch\u1ee9 b\u1ea1n")) {
            this.eh = true;
            this.dW = false;
            return true;
        }
        if (this.dW && string.equals("N\u00f4ng tr\u1ea1i \u0111ang c\u00f3 ng\u01b0\u1eddi")) {
            this.dW = false;
            return true;
        }
        return super.boolean_b(string);
    }

    @Override
    protected void eB() throws Exception {
        fv fv2;
        if (!(fv2 = fv.a).L()) {
            if (this.lQ <= 0 && this.lR <= 0 && this.lS <= 0) {
                this.ag("\u0111\u00e3 \u0111\u1ee7 s\u1ed1");
                return;
            }
            if (fv2.w() == 53) {
                this.ir();
                return;
            }
            this.iq();
        }
    }

    void is() {
        if (fv.a.w() == 53) {
            hg.a.ih();
            if (!gY.k(ba)) {
                fv.a.fc();
            }
        }
    }
}

