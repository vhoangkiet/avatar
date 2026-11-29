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
        fr.B("NV nông trại bạn xong: " + string + " (đã đi " + this.bj + "/" + (this.ag == null ? 0 : this.ag.length) + " bạn; giúp còn " + this.lQ + ", cỏ còn " + this.lR + ", sâu còn " + this.lS + ")");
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
            this.ag("hết danh sách bạn bè (" + n2 + " người)");
            return;
        }
        String string = this.am[this.bj];
        fr.B("NV nông trại bạn: mở farm " + string + " (" + (this.bj + 1) + "/" + n2 + ")");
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
            fr.B("NV nông trại bạn: máy chủ báo \"Đi chầm chậm\" khi mở farm " + string + ", chờ rồi mở lại (lần " + this.lT + ")");
            fv2.eu();
            fU.f(aU);
            return;
        }
        fr.B("NV nông trại bạn: không vào được farm " + string + (this.eh ? " (máy chủ vẫn báo đi chầm chậm)" : "") + ", sang người kế");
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
                    fr.B("NV nông trại bạn " + string + ": tưới ô 1 server không xác nhận (lần " + ++n2 + ")");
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
            this.ag("đủ số");
            return;
        }
        fr.B("NV nông trại bạn " + string + ": " + (n2 >= 3 ? "3 lần liền server không xác nhận" : "hết việc ở farm này") + " (còn giúp " + this.lQ + ", sâu " + this.lS + ", cỏ " + this.lR + "), sang người kế");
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
        fr.B("NV nông trại bạn: danh sách " + n3 + " người");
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
        return "Nhiệm vụ: Nông trại bạn bè";
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        String string;
        if ((string = hg.a.A()) != null) {
            fz.a(graphics, "Farm bạn: ".concat(String.valueOf(string)), n2);
            n2 += 14;
        }
        if (this.lQ > 0) {
            fz.a(graphics, "Giúp bạn bè còn: " + this.lQ, n2);
            n2 += 14;
        }
        if (this.lR > 0) {
            fz.a(graphics, "Diệt cỏ còn: " + this.lR, n2);
            n2 += 14;
        }
        if (this.lS > 0) {
            fz.a(graphics, "Diệt sâu còn: " + this.lS, n2);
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
            fr.B("NV nông trại bạn " + string + ": " + (n3 == 124 ? "xịt sâu" : "xịt cỏ") + " ô " + n2 + " server không xác nhận (lần " + (n4 + 1) + ")");
        }
        fU.f(aX);
        if (bl2) {
            return 0;
        }
        return n4 + 1;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (this.dW && string.startsWith("Đi chầm chậm thôi chứ bạn")) {
            this.eh = true;
            this.dW = false;
            return true;
        }
        if (this.dW && string.equals("Nông trại đang có người")) {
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
                this.ag("đã đủ số");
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

