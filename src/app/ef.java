package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class ef
extends dF {
    private Vector az;
    private byte bF = (byte)1;
    private static ef a;
    public int gN;
    private int gP;
    private Vector ay;
    public int bj = 0;
    public int gO;
    private int aS;
    private Vector ax;

    public ef() {
        this.gP = 0;
    }

    static {
    }

    public static void f(boolean bl2) {
        fd.eu();
        if (bl2) {
            dp.a().cR();
            return;
        }
        fd.w(et.de);
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dk_a.w(graphics);
        fd.var_dk_a.y(graphics);
        fd.N(graphics);
        dM.a().E(graphics);
        graphics.translate(dM.a().H, dM.a().I);
        fd.var_dq_a.h(graphics, this.bj, this.bF, this.gN, this.gO);
        super.paint(graphics);
    }

    public final void aG(int n2) {
        this.bj = n2;
        if (this.bj < 0) {
            this.bj = 1;
        }
        if (this.bj > 1) {
            this.bj = 0;
        }
    }

    @Override
    public final void void_b() {
        if (this.gN > 0) {
            this.gN -= 1;
        }
        if (this.gO > 0) {
            this.gO -= 1;
        }
        this.gP += 1;
        if (this.gP > 50) {
            this.gP = 0;
            int n2 = v.a.nextInt(3);
            if (((n)GameMidlet.l).L != 10) {
                if (n2 == 0) {
                    GameMidlet.l.b((byte)1);
                } else {
                    GameMidlet.l.b((byte)0);
                }
            }
        }
        GameMidlet.l.q();
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                ef.dH();
                return;
            }
            case 1: {
                ef.dH();
            }
        }
    }

    public final void aH(int n2) {
        this.aS += n2;
        if (this.aS < 0) {
            this.aS = 1;
        }
        if (this.aS > 1) {
            this.aS = 0;
        }
        if (this.bj == 0) {
            this.bF = this.bF == 1 ? (byte)2 : (byte)1;
            this.O();
            return;
        }
        this.dI();
    }

    public static ef a() {
        if (a == null) {
            a = new ef();
        }
        return a;
    }

    private static void dH() {
        fd.bQ = true;
        fd.x(et.dd + "...");
        aY.a().bK();
    }

    @Override
    public final void S() {
        ((n)GameMidlet.l).N = (byte)0;
        GameMidlet.l.var_java_util_Vector_b = new Vector();
        this.O();
        this.b = new G(et.dc, 0);
        el el2 = new el();
        int n2 = v.a.nextInt(this.az.size());
        el2.P = ((a)this.az.elementAt((int)n2)).aH;
        GameMidlet.l.a(el2);
        el2 = new el();
        n2 = v.a.nextInt(this.ay.size());
        el2.P = ((a)this.ay.elementAt((int)n2)).aH;
        GameMidlet.l.a(el2);
        el2 = new el();
        new el().P = (short)4;
        GameMidlet.l.a(el2);
        el2 = new el();
        n2 = v.a.nextInt(this.ax.size());
        el2.P = ((a)this.ax.elementAt((int)n2)).aH;
        GameMidlet.l.a(el2);
        GameMidlet.l.a(new el((short)0));
        GameMidlet.l.v();
        dM.a().a(et.dd, 150 * g.D, 170 + (g.D == 2 ? 120 : 0), 1);
        super.S();
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G(et.ap, 0, this));
                vector.addElement(new G(et.aq, 1, this));
                fd.a(et.ep, vector);
            }
        }
    }

    @Override
    public final void p() {
        fd.var_dq_a.cc();
        super.p();
    }

    private void dI() {
        for (int i2 = 0; i2 < GameMidlet.l.var_java_util_Vector_b.size(); ++i2) {
            el el2 = (el)GameMidlet.l.var_java_util_Vector_b.elementAt(i2);
            a a2 = (a)j.dQ_a(el2.P);
            if (a2.bk == 50 && this.ax.size() != 0 && this.aS < this.ax.size()) {
                el2.P = ((a)this.ax.elementAt((int)this.aS)).aH;
            }
            if (a2.bk == 20 && this.ay.size() != 0 && this.aS < this.ay.size()) {
                el2.P = ((a)this.ay.elementAt((int)this.aS)).aH;
            }
            if (a2.bk != 10 || this.az.size() == 0 || this.aS >= this.az.size()) continue;
            el2.P = ((a)this.az.elementAt((int)this.aS)).aH;
        }
        GameMidlet.l.v();
    }

    private void O() {
        GameMidlet.l.var_byte_b = this.bF;
        if (this.ax != null) {
            this.ax.removeAllElements();
            this.ay.removeAllElements();
            this.az.removeAllElements();
        }
        this.ax = new Vector();
        this.ay = new Vector();
        this.az = new Vector();
        for (int i2 = 0; i2 < j.var_dQ_arr_a.length; ++i2) {
            a a2;
            if (!(j.var_dQ_arr_a[i2] instanceof a) || (a2 = (a)j.var_dQ_arr_a[i2]) == null || a2.var_byte_b != this.bF && a2.var_byte_b != 0 || a2.var_byte_a != 0) continue;
            if (a2.bk == 50) {
                this.ax.addElement(a2);
                continue;
            }
            if (a2.bk == 20) {
                this.ay.addElement(a2);
                continue;
            }
            if (a2.bk != 10) continue;
            this.az.addElement(a2);
        }
        this.aS = 0;
        this.dI();
        if (((n)GameMidlet.l).L != 10) {
            GameMidlet.l.b((byte)1);
        }
        GameMidlet.l.v();
    }

}

