package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public class g {
    public boolean f_f;
    public static byte m;
    public static int f_E;
    public G b;
    public G a;
    public static byte f_j;
    public static int G;
    public static int F;
    public static int D;
    public static byte k;
    public static byte f_l;
    public G c;

    static {
        D = 1;
    }

    public void d(int n2, int n3) {
    }

    public void o() {
    }

    public void void_b() {
    }

    public void p() {
        if (fd.bJ) {
            if (fd.b(0, fd.l[0].I, fd.var_int_C - 1, fd.fp)) {
                switch (fd.var_dq_a.i()) {
                    case 0: {
                        if (fd.ii != 0) break;
                        g g2 = this;
                        g2.a(g2.a);
                        break;
                    }
                    case 1: {
                        if (fd.ii != 0) break;
                        g g3 = this;
                        g3.a(g3.b);
                        break;
                    }
                    case 2: {
                        if (fd.ii != 0) break;
                        g g4 = this;
                        g4.a(g4.c);
                    }
                }
            }
            if (fd.boolean_q() && fd.a(0, 0, 50 * D, 50 * D)) {
                dK.aS = !dK.aS ? true : false;
                fd.var_fd_b.eo();
                fd.bJ = false;
            }
            if (fd.boolean_r() && fd.a(50, 0, 50 * D, 50 * D)) {
                if (E.z) {
                    E.z = false;
                } else {
                    E.a().var_cP_a = dp.a();
                    E.a().aS();
                    E.z = true;
                }
                fd.bJ = false;
            }
        }
        if (fd.k(5)) {
            if (this.b != null) {
                fd.eu();
                g g5 = this;
                g5.b(g5.b);
                return;
            }
            if (fd.var_ds_a == this) {
                g g6 = this;
                g6.b(g6.a);
                return;
            }
        } else {
            if (fd.k(12)) {
                g g7 = this;
                g7.b(g7.a);
                return;
            }
            if (fd.bL) {
                if (fd.k(13) || fd.var_boolean_arr_h[13]) {
                    fd.var_boolean_arr_h[13] = false;
                    g g8 = this;
                    g8.b(g8.c);
                    return;
                }
            } else if (fd.k(13)) {
                g g9 = this;
                g9.b(g9.c);
            }
        }
    }

    public void paint(Graphics graphics) {
        fd.N(graphics);
        fd.var_dq_a.a(graphics, this.a, this.b, this.c);
    }

    private void a(G g2) {
        if (g2 != null) {
            fd.aj = false;
            fd.bJ = false;
            fd.eu();
            this.b(g2);
        }
    }

    public void void_c(int n2) {
    }

    public void void_c(int n2, int n3) {
    }

    public void d(int n2) {
    }

    public final void b(G g2) {
        if (g2 != null) {
            if (g2.var_be_a != null) {
                g2.var_be_a.aT();
                return;
            }
            if (g2.var_g_a != null) {
                g2.var_g_a.d(g2.ag);
                return;
            }
            if (E.z) {
                E.a().d(g2.ag, g2.N);
                return;
            }
            this.d(g2.ag, g2.N);
        }
    }
}

