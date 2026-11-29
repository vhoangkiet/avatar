package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class eA {
    private int fS;
    private int ap;
    private static int aW;
    public String j;
    private int aq;
    public int aC;
    public boolean var_boolean_bC;
    private long A;
    public static int da;
    public boolean bD;
    public String h = "";
    public static int ar;
    public G T;
    private static int dc;
    private boolean aD;
    public Vector S = new Vector();
    public G ag;
    public int var_int_bC;
    private long B;
    private static int aV;
    private static int db;
    public eA(String string, int n2, G g2, G g3, boolean bl2) {
        this.ap = 0;
        this.aD = false;
        this.j = string;
        this.aC = n2;
        this.ag = g2;
        this.bD = bl2;
        this.T = g3 == null && dw.var_dw_a != null ? dw.var_dw_a.M : g3;
        this.J();
        this.ec();
        this.var_boolean_bC = true;
    }

    static {
        db = fd.d.f();
    }

    private void J() {
        this.var_int_bC = dM.a().aF - dM.bj - (g.f_E << 1) - 7 - (this.bD ? dw.var_eu_a.hg : 0);
    }

    public final void eb() {
        ++this.A;
        int n2 = 0;
        if (fd.i[2]) {
            n2 = 1;
            ar -= db;
        } else if (fd.i[8]) {
            ar += db;
            n2 = 1;
        }
        if (fd.aj) {
            fd.aj = false;
            this.ap = dc;
            this.aD = true;
            this.aq = 0;
        }
        if (this.aD) {
            if (fd.bI) {
                if (fd.ia % 3 == 0) {
                    this.fS = fd.hY;
                    this.B = this.A;
                }
                this.aq = 0;
                ar = this.ap + fd.int_r();
                if (ar < 0 || ar > da) {
                    ar = this.ap + fd.int_r() / 2;
                }
                dc = ar;
            }
            if (fd.bJ) {
                int n3 = (int)(this.A - this.B);
                int n4 = this.fS - fd.hY;
                if (v.h(n4) > 40 && n3 < 10 && ar > 0 && ar < da) {
                    this.aq = n4 / n3 * 10;
                }
                this.B = -1L;
            }
        }
        if (n2 != 0) {
            if (ar < 0) {
                ar = 0;
            }
            if (ar > da) {
                ar = da;
            }
        }
        if (this.aq != 0) {
            if (dc < 0 || dc > da) {
                this.aq -= this.aq / 4;
                dc += this.aq / 20;
                if (this.aq / 10 <= 1) {
                    this.aq = 0;
                }
            }
            if (dc < 0) {
                if (dc < -this.var_int_bC / 2) {
                    dc = -this.var_int_bC / 2;
                    ar = 0;
                    this.aq = 0;
                }
            } else if (dc > da) {
                if (dc < da + this.var_int_bC / 2) {
                    dc = da + this.var_int_bC / 2;
                    ar = da;
                    this.aq = 0;
                }
            } else {
                dc += this.aq / 10;
            }
            ar = dc;
            this.aq -= this.aq / 10;
            if (this.aq / 10 == 0) {
                this.aq = 0;
            }
        } else if (dc < 0) {
            ar = 0;
        } else if (dc > da) {
            ar = da;
        }
        if (dc != ar) {
            aW = ar - dc << 2;
            dc += (aV += aW) >> 4;
            aV &= 15;
        }
        ej.a().S(dc, ar);
    }

    public final void ec() {
        this.J();
        dc = 0;
        ar = 0;
        this.ea();
        ar = dc;
    }

    public final void J(Graphics graphics) {
        int n2;
        ej.a().d(graphics, fd.var_int_C - 50, 0);
        graphics.setClip(0, 0, fd.var_int_C - (dw.cZ << 1), this.var_int_bC + 4);
        graphics.translate(0, -dc);
        int n3 = dc / db;
        if (n3 < 0) {
            n3 = 0;
        }
        if ((n2 = n3 + this.var_int_bC / db + 1) > this.S.size()) {
            n2 = this.S.size();
        }
        while (n3 < n2) {
            String string = (String)this.S.elementAt(n3);
            fd.d.a(graphics, string, 10 * g.D, n3 * db + 5, 0);
            ++n3;
        }
    }

    public final void g(String string, String string2) {
        this.var_boolean_bC = true;
        fx.k(string, string2);
        this.v(string + ": " + string2);
    }

    public final void v(String string) {
        Vector vector = fd.d.java_util_Vector_a(string, fd.var_int_C - ((dw.cZ << 1) + 30 + 10 * (g.D - 1)));
        int n2 = vector.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            this.S.addElement(vector.elementAt(i2));
            if (this.S.size() <= 100) continue;
            this.S.removeElementAt(0);
        }
        if (dw.a().b(dw.a().ac) == this) {
            this.ea();
        }
    }

    public final void ea() {
        int n2 = this.S.size();
        ej.a().R(n2 * db, this.var_int_bC);
        da = n2 * db - this.var_int_bC;
        if (da < 0) {
            da = 0;
        }
        if (v.h(ar - da) <= db) {
            ar = da;
        }
    }
}

