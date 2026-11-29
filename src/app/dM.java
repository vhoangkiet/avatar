package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class dM {
    public static String var_java_lang_String_a;
    public int C;
    public static aT B;
    public int aF;
    private int aq;
    public int fR;
    public int fQ = 10;
    private String T;
    public static aT A;
    public int I;
    public static dM var_dM_a;
    public static int[] j;
    public int bO;
    public int[] v;
    public int H;
    public static byte bj;
    public int[] w;
    private int fP;
    private int fS;

    public dM() {
        this.aq = 0;
        bj = (byte)(g.f_l << 1);
        this.fQ = fd.var_fd_b != null && fd.var_boolean_bP ? 17 : 10;
        if (fd.ii != 0) {
            this.fQ *= fd.ii + 1;
        }
    }

    static {
    }

    public final void E(Graphics graphics) {
        fd.var_dq_a.a(graphics, this.H, this.I, this.aF, this.C, this.fR, this.aq, this.fQ, this.bO, bj, this.fP, this.fS, this.w, this.v, this.T);
        fd.N(graphics);
    }

    public final void a(String string, int n2, int n3, int n4) {
        this.C = n2;
        this.aF = n3;
        this.fP = n4;
        if (string != null) {
            this.T = string;
            if (fd.var_fc_a.a(this.T) > this.C / 2 && this.T.length() > 10) {
                this.T = this.T.substring(0, 10);
            }
            this.bO = fd.var_fc_a.a(this.T) + 10 + (fd.ii != 0 ? 35 * fd.ii : 0);
        }
        if (this.bO < 40) {
            this.bO = 40;
        }
        this.dB();
        this.fR = 0;
        this.v = new int[this.fP];
        this.w = new int[this.fP];
        this.fS = (this.C - this.bO) / this.fQ;
        this.aq = 0;
    }

    public static void I() {
        GameMidlet.fj = "ig_,";
        var_java_lang_String_a = "plg";
        dx.m = fd.a(GameMidlet.fj, 5);
    }

    public final void M(int n2, int n3) {
        if (n3 != this.fR) {
            this.v[n3] = n2;
            this.w[n3] = app.v.g(20);
        }
    }

    public final void az(int n2) {
        this.v = new int[n2];
        this.w = new int[n2];
        this.fP = n2;
    }

    public final void c(String string, int n2) {
        if (this.v != null && n2 < this.v.length) {
            this.v[n2] = 0;
        }
        this.T = string;
        int n3 = fd.var_fc_a.a(this.T) + 10;
        if (n3 > this.bO) {
            this.bO = n3;
            this.fS = (this.C - this.bO) / this.fQ;
        }
        this.fR = n2;
        if (this.fR >= this.fS && this.fS > 0) {
            this.aq = this.fR - (this.fS - 1);
        }
        if (this.fR < this.aq) {
            this.aq = this.fR;
        }
    }

    public final int k() {
        if (fd.aj) {
            int n2;
            int n3;
            for (n3 = this.fR - 1; n3 >= this.aq; --n3) {
                n2 = n3 - this.aq;
                if (!fd.a(this.H + 3 + n2 * this.fQ, this.I + 3, this.fQ, bj)) continue;
                return n3 - this.fR;
            }
            n3 = this.fP;
            if (n3 >= this.fS) {
                n3 = this.fS + this.aq;
            }
            for (int i2 = this.fR + 1; i2 < n3; ++i2) {
                n2 = i2 - this.aq;
                if (!fd.a(this.H + 3 + n2 * this.fQ + (this.bO - this.fQ), this.I + 3, this.fQ, bj)) continue;
                return i2 - this.fR;
            }
        }
        return 0;
    }

    public final void dB() {
        this.H = fd.ib - this.C / 2;
        this.I = (fd.id - fd.fp) / 2 - this.aF / 2;
    }

    public static dM a() {
        if (var_dM_a == null) {
            var_dM_a = new dM();
        }
        return var_dM_a;
    }

    public static void c(int n2, int n3, int n4, int n5, int n6, Graphics graphics) {
        graphics.setColor(n6);
        graphics.fillRect(n2, n3, n4, n5);
    }

    public static void m(Graphics graphics, int n2, int n3, int n4, int n5) {
        dM.c(n2, n3, n4, n5, j[0], graphics);
        graphics.setColor(j[2]);
        graphics.drawRect(n2, n3, n4, n5);
        graphics.setColor(12450472);
        graphics.drawRect(n2 + 1, n3 + 1, n4 - 2, n5 - 2);
        graphics.setColor(5738823);
        graphics.drawRect(n2 + 2, n3 + 2, n4 - 4, n5 - 4);
    }
}

