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

public final class fA {
    private static int er;
    private static boolean ci;
    private static boolean cf;
    private static volatile int iJ;
    private static int iF;
    private static int iE;
    private static boolean cd;
    private static Image M;
    private static volatile int iI;
    private static int iD;
    private static volatile boolean cg;
    private static volatile int iH;
    private static int fg;
    private static Image N;
    private static boolean ch;
    private static volatile int iG;
    private static boolean ce;

    static {
        cd = fA.M();
    }

    public static void ab(int n2, int n3) {
        iG = n2;
        iH = n3;
    }

    private static void fw() {
        fd.aj = false;
        int n2 = iG - er;
        int n3 = iH - iD;
        int n4 = n2;
        int n5 = n3;
        int n6 = fA.D();
        int n7 = n4;
        int n8 = n5;
        int n9 = (int)Math.sqrt(n7 * n7 + n8 * n8);
        if (n9 > n6) {
            n4 = n4 * n6 / n9;
            n5 = n5 * n6 / n9;
        }
        iE = er + n4;
        iF = iD + n5;
        int n10 = fA.a(n2, n3, 6 * g.D);
        if (n10 != 0) {
            ci = true;
        }
        fA.k(n10);
    }

    public static void aa(int n2, int n3) {
        cg = true;
        ch = false;
        iI = iG = n2;
        iJ = iH = n3;
    }

    static boolean p(int n2, int n3) {
        if (n2 >= 0 && n2 < (fd.var_int_C << 1) / 5 && n3 > fd.aF / 2 && n3 < fA.E()) {
            return true;
        }
        return false;
    }

    static int a(int n2, int n3, int n4) {
        int n5;
        int n6 = n2 < 0 ? -n2 : n2;
        int n7 = n5 = n3 < 0 ? -n3 : n3;
        if (n6 < n4 && n5 < n4) {
            return 0;
        }
        int n8 = 0;
        if (n6 * 5 > n5 << 1) {
            n8 = 0 | (n2 < 0 ? 4 : 8);
        }
        if (n5 * 5 > n6 << 1) {
            n8 |= n3 < 0 ? 1 : 2;
        }
        return n8;
    }

    public static void fv() {
        cg = false;
    }

    public static void eB() {
        if (ce && fA.N()) {
            ch = true;
            fA.fx();
        }
    }

    static boolean M() {
        try {
            return "true".equals(System.getProperty("nst.analog"));
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    static int D() {
        if (M != null) {
            return 28;
        }
        return 26 * g.D;
    }

    static int E() {
        if (fd.l[0] != null) {
            return fd.l[0].I;
        }
        return fd.aF;
    }

    static void k(int n2) {
        fA.l(1, 2, n2);
        fA.l(2, 8, n2);
        fA.l(4, 4, n2);
        fA.l(8, 6, n2);
        fg = n2;
    }

    public static void paint(Graphics graphics) {
        if (cd && !fA.N()) {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            fA.fu();
            int n7 = fA.D();
            if (ce) {
                n6 = er;
                n5 = iD;
                n4 = iE;
                n3 = iF;
            } else {
                n2 = M != null ? M.getWidth() / 2 : n7;
                n6 = 44 * g.D + n2;
                n5 = fA.E() - 8 * g.D - n2;
                n4 = n6;
                n3 = n5;
            }
            fd.N(graphics);
            if (M != null && N != null) {
                graphics.drawImage(M, n6, n5, 3);
                graphics.drawImage(N, n4, n3, 3);
                return;
            }
            graphics.setColor(2105376);
            graphics.drawArc(n6 - n7 - 1, n5 - n7 - 1, n7 + 1 << 1, n7 + 1 << 1, 0, 360);
            graphics.setColor(16777215);
            graphics.drawArc(n6 - n7, n5 - n7, n7 << 1, n7 << 1, 0, 360);
            n2 = (n7 << 1) / 5;
            graphics.setColor(15790320);
            graphics.fillArc(n4 - n2, n3 - n2, n2 << 1, n2 << 1, 0, 360);
            graphics.setColor(2105376);
            graphics.drawArc(n4 - n2, n3 - n2, n2 << 1, n2 << 1, 0, 360);
        }
    }

    static void fu() {
        if (!cf) {
            cf = true;
            try {
                M = Image.createImage((String)"/normal/joy/analog1.png");
                N = Image.createImage((String)"/normal/joy/analog2.png");
                return;
            }
            catch (Throwable throwable) {
                M = null;
                N = null;
            }
        }
    }

    static boolean N() {
        if (!(fd.var_dF_e instanceof dp) || fd.var_av_a != null || fd.var_aF_a != null || fd.var_ds_a != null || E.z) {
            return true;
        }
        return false;
    }

    public static void b() {
        if (cd) {
            if (ce) {
                if (!cg) {
                    int n2 = !ci ? 1 : 0;
                    fA.fx();
                    fd.aj = n2 != 0;
                    fd.bJ = n2 != 0;
                    return;
                }
                if (iG > fd.var_int_C / 2 || iH < fd.aF / 3) {
                    ch = true;
                    fA.fx();
                    return;
                }
                fA.fw();
                return;
            }
            if (cg && !ch && fA.p(iI, iJ)) {
                ce = true;
                ci = false;
                er = iI;
                iD = iJ;
                fA.fw();
            }
        }
    }

    private static void l(int n2, int n3, int n4) {
        int n5 = (fg & n2) != 0 ? 1 : 0;
        if (((n4 & n2) != 0 ? 1 : 0) != 0) {
            fd.i[n3] = true;
            if (n5 == 0) {
                fd.var_boolean_arr_g[n3] = true;
                return;
            }
        } else if (n5 != 0) {
            fd.i[n3] = false;
            fd.var_boolean_arr_h[n3] = true;
        }
    }

    static void fx() {
        ce = false;
        fA.k(0);
    }
}

