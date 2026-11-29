package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class gk
extends fh {
    private int jW;
    private int jt;
    private volatile boolean cG;
    private int jY;
    private static gk a;
    private int jV;
    private int jX;
    private String f_fL = "";
    private boolean cI;
    private final gd c;
    private int jU;
    private boolean cF;
    private int[] L = new int[0];
    private int ka;
    private int jZ;
    private boolean cE;
    private boolean cH;

    public gk(gd gd2) {
        this.jX = -1;
        this.jZ = -1;
        this.c = gd2;
        this.E = 300L;
        this.h();
    }

    static {
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "S\u0103n NPC: map " + fv.a.w() + " khu " + fv.a.B() + (this.cF ? " - " + this.f_fL : ""), n2);
    }

    public void gl() {
        this.gj();
        this.cF = false;
        if (this.c != null && this.boolean_w()) {
            this.c.fZ();
            fi.eJ();
            return;
        }
        fi.eL();
    }

    public static void Y(String string) {
        gk gk2;
        if ((gk2 = gk.gk_a()) != null && string != null && string.length() != 0 && !gn.h(string, "B\u1ea1n c\u1ea7n \u0111\u1ee7 level") && (gn.l(string) || gn.h(string, gp.fT) || gn.h(string, "ng\u00e0y mai"))) {
            gk2.cG = true;
        }
    }

    public int[] int_arr_a() {
        if (this.L.length == 0) {
            return null;
        }
        if (this.jW >= this.L.length) {
            this.jW = 0;
        }
        if (this.jX < this.jU) {
            this.jX = this.jU;
        }
        int n2 = this.L[this.jW];
        int n3 = this.jX;
        if ((this.jX += 1) > this.jV) {
            this.jX = this.jU;
            this.jW += 1;
        }
        int[] nArray = new int[2];
        nArray[0] = n2;
        nArray[1] = n3;
        return nArray;
    }

    @Override
    protected void eC() {
        this.gj();
    }

    @Override
    public String toString() {
        return "Auto S\u1ef1 ki\u1ec7n";
    }

    @Override
    protected boolean boolean_b(String string) {
        gk.Y(string);
        return super.boolean_b(string);
    }

    public static synchronized gk gk_a() {
        return a;
    }

    @Override
    protected void eB() {
        fv fv2;
        if (!(fv2 = fv.a).L()) {
            if (this.cG) {
                this.gl();
                return;
            }
            if (this.jV - this.jU <= 0) {
                fL.K("Vui l\u00f2ng nh\u1eadp s\u1ed1 khu t\u00ecm h\u1ee3p l\u1ec7");
                this.gl();
                return;
            }
            if (fv2.H()) {
                fv2.fj();
                return;
            }
            if (!this.cF && !this.cI) {
                this.e(fv2);
            }
            if (this.cF) {
                if (this.a(fv2)) {
                    this.cF = false;
                    this.jY = 0;
                    this.cI = true;
                    return;
                }
                if (this.cE) {
                    this.f(fv2);
                    return;
                }
                this.gk();
                return;
            }
            this.cI = false;
            this.g(fv2);
        }
    }

    void gk() {
        if (this.jY >= 30) {
            this.cF = false;
            this.jY = 0;
            this.cI = true;
            return;
        }
        fL.J("Ch\u1edd nh\u1eadn qu\u00e0");
        this.jY += 1;
        this.eG();
        gd.t(3000L);
    }

    void f(fv fv2) {
        if (this.jt >= gp.kj) {
            fL.K("\u0110\u00e3 \u0111\u00e1nh xong " + gp.kj);
            gd.t(3000L);
            this.cF = false;
            this.gl();
            return;
        }
        fL.J("\u0110\u00e1nh: " + this.jt);
        fv2.aU(this.jZ);
        this.jt += 1;
        this.ka += 1;
        this.eG();
        gd.t(1000L);
        if (this.ka >= 100) {
            this.ka = 0;
            this.cF = false;
            this.cI = true;
        }
    }

    boolean a(fv fv2) {
        Vector vector = fv2.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            n n2 = (n)vector.elementAt(i2);
            if (n2 == null || n2.ag != this.jZ || !gn.i(n2.var_java_lang_String_a, gp.fR)) continue;
            return false;
        }
        return true;
    }

    void e(fv fv2) {
        Vector vector = fv2.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            n n2 = (n)vector.elementAt(i2);
            if (n2 == null || !gn.i(n2.var_java_lang_String_a, gp.fR)) continue;
            this.cF = true;
            this.jZ = n2.ag;
            this.f_fL = n2.var_java_lang_String_a == null ? "" : n2.var_java_lang_String_a;
            this.jY = 0;
            fv2.Y(n2.H, ((dE)n2).I);
            fv2.c(n2.H, ((dE)n2).I, 2, 0);
            fL.J((this.cE ? "\u0110\u00e1nh: " : "T\u00ecm th\u1ea5y: ") + this.f_fL);
            return;
        }
    }

    private void gj() {
        Class<gk> clazz = gk.class;
        synchronized (gk.class) {
            if (a == this) {
                a = null;
            }
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return;
        }
    }

    public void h() {
        Class<gk> clazz = gk.class;
        synchronized (gk.class) {
            a = this;
            // ** MonitorExit[var1_1] (shouldn't be in output)
            this.L = gp.c();
            this.jU = gp.jU;
            this.jV = gp.jV;
            this.cE = gp.Y();
            this.jt = 0;
            this.jY = 0;
            this.jW = 0;
            this.jX = -1;
            this.cF = false;
            this.jZ = -1;
            this.cG = false;
            this.cH = false;
            this.cI = false;
            this.ka = 0;
            return;
        }
    }

    void g(fv fv2) {
        int[] nArray;
        if ((nArray = this.int_arr_a()) == null) {
            this.gl();
            return;
        }
        if (!this.cH) {
            this.cH = true;
            gd.t(2000L);
        }
        fv fv3 = fv2;
        fv3.c(fv3.z() - 10, fv2.A(), 2, 0);
        if (fv2.w() != nArray[0]) {
            fE.t(nArray[0]);
            gd.t(1500L);
        }
        if (fv2.w() == nArray[0] && fv2.B() != nArray[1]) {
            int n2 = fv2.B();
            fv2.W(nArray[0], nArray[1]);
            fE.a(nArray[0], n2, 15000L);
        }
        fL.J("Map: " + nArray[0] + " Khu: " + nArray[1]);
        this.eG();
        gd.t(5000L);
    }

    public static boolean O() {
        if (a != null) {
            return true;
        }
        return false;
    }
}

