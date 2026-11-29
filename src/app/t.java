package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class t {
    private int H;
    private int aD;
    public static boolean x;
    private int I;
    private static byte V;
    private int am;
    public static h c;
    private static byte N;
    private int aC;
    private static boolean y;
    private Image i;

    static {
        x = false;
        y = false;
    }

    public final void g(Graphics graphics) {
        int n2 = 0;
        if (this.am > 1) {
            n2 = fd.ia % 6 < 3 ? 1 : 0;
        }
        graphics.drawImage(this.i, this.H * g.D, (this.I + n2) * g.D - this.i.getHeight(), 17);
    }

    public final void f(byte by2) {
        if (!x && ((n)GameMidlet.l).L != -1) {
            aL.i(et.bu);
            this.i = aL.a("839");
            aL.h();
            N = by2;
            if (by2 == 1) {
                f.a().r = f.a().t = t.c.H * g.D - fd.ib - 300;
            }
            this.I = dk.aC * dk.C + (fd.ii != 0 ? fd.fp : 0) / g.D + 20 * g.D;
            this.H = t.c.H + 300;
            t t2 = this;
            t2.am = t2.aC = 15;
            this.aD = 0;
            V = (byte)1;
            x = true;
            GameMidlet.l.b((byte)-1);
            f.d = true;
            y = false;
            if (N == 1) {
                GameMidlet.l.var_boolean_q = true;
            }
        }
    }

    public final void aE() {
        if ((V == 1 && N == 1 || V == -1 && N == -1) && N == -1 && !y) {
            aY.a().T(8);
            GameMidlet.l.var_boolean_q = true;
            y = true;
        }
        this.H -= this.am;
        this.aD += v.h(this.aC - this.am / 2);
        if (this.aD >= 20) {
            this.aD = 0;
            this.am -= V;
            if (this.am == 0) {
                V = (byte)-1;
                this.aC = 8;
                GameMidlet.l.i(this.H, t.c.I);
                GameMidlet.l.b((byte)0);
                f.d = false;
                GameMidlet.l.var_boolean_q = false;
                if (fd.bQ && en.a().o()) {
                    if (dk.dR == 9) {
                        fd.var_eB_b = new eB();
                        fd.var_eB_b.ef();
                    } else if (N == 1 && dk.dR == 25) {
                        fd.var_eB_b = new eB();
                        fd.var_eB_b.d(dp.g);
                    } else if (dk.dR == 13 && eB.hE < 8) {
                        fd.var_eB_b = new eB();
                        fd.var_eB_b.ej();
                    } else if (N == 1 && dk.dR == 23) {
                        fd.var_eB_b = new eB();
                        fd.var_eB_b.eg();
                    }
                }
            }
        }
        if ((this.H + 58) * g.D < f.a().r) {
            x = false;
            if (N == -1) {
                fd.ev();
            }
        }
    }

}

