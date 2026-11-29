package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public abstract class fh {
    protected long E = 100L;
    private long G;
    public volatile fl var_fl_a;
    fh var_fh_a;
    protected long F;

    static {
    }

    protected boolean t() {
        return false;
    }

    public final fh fh_a() {
        return this.var_fh_a;
    }

    protected static void eH() {
        fr.B("RESTART: tho\u00e1t map, \u0111\u0103ng xu\u1ea5t, 16 s sau v\u00e0o l\u1ea1i (" + fi.b() + ")");
        dp.a().cE();
        fJ.eA();
        fQ.d(16000L);
    }

    protected final boolean boolean_w() {
        if (this.var_fh_a != null) {
            return true;
        }
        return false;
    }

    protected boolean boolean_b(String string) {
        if (!(string.startsWith("Khu v\u1ef1c \u0111\u00e3 \u0111\u1ea7y") || string.startsWith("\u0110i ch\u1ea7m ch\u1eadm th\u00f4i ch\u1ee9 b\u1ea1n") || string.startsWith("B\u1ea1n \u0111\u00e3 \u1edf khu v\u1ef1c n\u00e0y"))) {
            if (!fQ.bT && !fQ.cq && !fJ.L() && string.startsWith("Th\u00e0nh ph\u1ed1 t\u1ea1m d\u1eebng \u0111\u1ec3 b\u1ea3o tr\u00ec")) {
                fJ.eA();
                fQ.d(900000L);
                return true;
            }
            if (fQ.bT && string.startsWith("L\u1ed7i \u0111\u1ecdc d\u1eef li\u1ec7u")) {
                fJ.eA();
                fQ.cq = false;
            }
            return false;
        }
        fH.a.fR();
        fH.j.fR();
        return true;
    }

    protected void A(String string) {
    }

    protected final boolean a(long l2) {
        if (System.currentTimeMillis() - this.G > l2) {
            return true;
        }
        return false;
    }

    public boolean s() {
        return false;
    }

    protected abstract void eB() throws Exception;

    protected void eC() {
    }

    protected boolean a(int n2, int n3, int n4, String string) {
        return false;
    }

    protected final boolean v() {
        fl fl2 = this.var_fl_a;
        this.var_fl_a = null;
        if (fl2 == null) {
            return false;
        }
        fl2.eW();
        return true;
    }

    final void eF() {
        this.G = System.currentTimeMillis();
    }

    protected void h(int n2, String string) {
    }

    protected final void eG() {
        this.G = System.currentTimeMillis();
    }

    public String toString() {
        return "";
    }

    public void eE() {
        this.G = this.F = System.currentTimeMillis();
    }

    protected boolean boolean_u() {
        return false;
    }

    protected static void eI() {
        fr.B("RESTART: \u0111\u0103ng xu\u1ea5t, 16 s sau v\u00e0o l\u1ea1i (" + fi.b() + ")");
        fJ.eA();
        fQ.d(16000L);
    }

    protected void eD() {
    }

    protected boolean a(int n2, byte by2, String string) {
        return false;
    }

    public int int_u() {
        return 0;
    }

    protected void void_a(Graphics graphics, int n2) {
    }

    protected void j(String string, String string2) {
    }
}

