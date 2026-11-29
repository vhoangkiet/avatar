package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class n
extends dE {
    public byte I = (byte)7;
    public Vector var_java_util_Vector_q;
    public int ah;
    public short D;
    public int ag;
    public static byte M;
    public int ak = 0;
    public String var_java_lang_String_a = "";
    public byte N;
    public int ai;
    public byte K;
    public D var_D_a;
    public int aj;
    public int al = 0;
    public boolean r;
    public int am = 4;
    public byte L = (byte)0;
    public byte J;
    public boolean var_boolean_q;

    public n() {
        this.N = M;
        this.var_boolean_q = false;
        this.r = false;
        this.D = (short)0;
        this.var_java_util_Vector_q = new Vector();
    }

    static {
        M = (byte)2;
    }

    public final void a(int n2, String string, byte by2) {
        this.var_java_util_Vector_q.addElement(new D(n2, string, by2));
        this.ak();
    }

    public boolean d(int n2, int n3) {
        if (this.L != -1 && this.L != 14) {
            if (this.L != 10 && this.L != 2 && this.L != 4) {
                this.L = (byte)0;
            }
            if (this.L != 0 && this.L != 1) {
                this.ak = 0;
                this.al = 0;
                return true;
            }
            this.L = (byte)1;
            int n4 = this.H;
            int n5 = ((dE)this).I;
            if (this.bi == 2) {
                n4 = this.ai;
                n5 = this.aj;
            }
            if (dk.k(n4 + n2, n5 + n3)) {
                if (n2 != 0) {
                    this.ak = n2 > 0 ? this.am : -this.am;
                }
                if (n3 != 0) {
                    this.al = n3 > 0 ? this.am : -this.am;
                }
                return false;
            }
            this.ak = 0;
            this.al = 0;
            return true;
        }
        this.ak = 0;
        this.al = 0;
        return true;
    }

    @Override
    public void paint(Graphics graphics) {
        if (this.var_D_a != null && fd.var_dF_e != dm.a()) {
            this.var_D_a.k(graphics);
        }
    }

    public final void i(int n2, int n3) {
        n n4 = this;
        n4.H = n4.ai = n2;
        n n5 = this;
        ((dE)n5).I = n5.aj = n3;
    }

    public void a(Graphics graphics, int n2, int n3, boolean bl2) {
    }

    private void ak() {
        if (this.var_D_a == null && this.var_java_util_Vector_q.size() > 0) {
            this.var_D_a = (D)this.var_java_util_Vector_q.elementAt(0);
            this.var_java_util_Vector_q.removeElementAt(0);
        }
    }

    public final boolean boolean_e(int n2, int n3) {
        if (this.L != 0 && this.L != 1) {
            return false;
        }
        if (dk.d(this.H + n2, ((dE)this).I + n3) == 90) {
            return false;
        }
        int n4 = this.H;
        if (this.bi == 0) {
            n4 += n2 < 0 ? -7 : 7;
        }
        if (n2 != 0) {
            int n5 = dk.d(n4 + n2, ((dE)this).I - 24);
            int n6 = dk.d(n4, ((dE)this).I - 24);
            if (n5 == 80 && n6 == 80) {
                this.al = -this.am;
                this.ai = n4;
                dp.a().cM();
                return true;
            }
            n2 = dk.d(n4 + n2, ((dE)this).I + 24);
            n3 = dk.d(n4, ((dE)this).I + 24);
            if (n2 == 80 && n3 == 80) {
                this.al = this.am;
                this.ai = n4;
                dp.a().cM();
                return true;
            }
        } else if (n3 != 0) {
            int n7 = dk.d(n4 - 24, ((dE)this).I + n3);
            int n8 = dk.d(n4 - 24, ((dE)this).I);
            if (n7 == 80 && n8 == 80) {
                this.ak = -this.am;
                this.aj = ((dE)this).I;
                dp.a().cM();
                return true;
            }
            n2 = dk.d(n4 + 24, ((dE)this).I + n3);
            n3 = dk.d(n4 + 24, ((dE)this).I);
            if (n2 == 80 && n3 == 80) {
                this.ak = this.am;
                this.aj = ((dE)this).I;
                dp.a().cM();
                return true;
            }
        }
        return false;
    }

    @Override
    public void void_b() {
        if (this.var_D_a != null) {
            this.var_D_a.l(this.H, ((dE)this).I - this.aG - 12);
            if (this.var_D_a.c()) {
                this.var_D_a = null;
                this.ak();
            }
        }
    }
}

