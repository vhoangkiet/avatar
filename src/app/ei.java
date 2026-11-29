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

public final class ei
extends dF {
    private int gR;
    public static String var_java_lang_String_p;
    private G var_G_p;
    private int bC = 0;
    public static ei a;
    private G h;
    public static aT G;
    private Vector aA;
    private int gQ;

    public ei() {
        this.dK();
        this.o();
    }

    static {
    }

    public final void dK() {
        if (fd.ii == 0) {
            this.gR = 50;
            this.bC = 1;
        } else {
            if (fd.ii == 1) {
                this.gR = 80;
            } else if (fd.ii == 2) {
                this.gR = 150;
            }
            this.bC = fd.var_int_C / this.gR;
        }
        if (this.aA != null && this.gR != 0) {
            if (fd.ii == 0) {
                fd.var_w_a.a(0, fd.var_int_C < 200 ? this.gR / 2 : 50, fd.var_int_C, this.gR, fd.var_int_C, this.aA.size() * this.gR, fd.var_int_C, fd.aF - (fd.var_int_C < 200 ? this.gR / 2 : 50) - 4, this.aA.size());
            } else {
                fd.var_w_a.a((fd.var_int_C - this.gR * this.bC) / 2, 50 * g.D, this.gR, this.gR, fd.var_int_C, (this.aA.size() / this.bC + 2) * this.gR, fd.var_int_C, fd.aF - 50 * g.D - 4, this.aA.size());
            }
            fd.var_w_a.u(this.gQ);
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        dI.c(graphics, ((g)this).a, this.b, this.c);
        fd.M(graphics);
    }

    @Override
    public final void b(Graphics graphics) {
        fd.var_dq_a.t(graphics);
        ei.a(graphics, "Ph\u00f2ng " + var_java_lang_String_p);
        fd.var_dq_a.a(graphics, this.aA, this.gR, this.gQ);
    }

    @Override
    public final void o() {
        this.h = new G(et.ad, 0);
        new G(et.aP, 1);
        this.var_G_p = new G(et.ae, 2);
        ((g)this).a = this.h;
        this.c = this.var_G_p;
    }

    public static void a(int n2, s s2) {
        var_java_lang_String_p = !dI.aQ ? et.q[n2] : et.F[n2];
        app.z.b = s2;
    }

    @Override
    public final void S() {
        fd.var_dq_a.ca();
        hm.bL(this.aA == null ? 0 : this.aA.size());
        super.S();
        this.c = this.var_G_p;
        this.b = fd.ii == 0 ? new G(et.aP, 3) : new G(et.aj, 1);
        this.f_f = true;
        this.dK();
        dI.dj();
        this.gQ = this.bC;
        fd.var_w_a.u(this.gQ);
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 1: {
                fd.ev();
                A.a().aJ();
                return;
            }
            case 2: {
                fd.ev();
                A.a().aI();
                return;
            }
            case 3: {
                fd.ev();
                aY.a().Q(GameMidlet.l.ag);
            }
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G(et.aj, 1));
                vector.addElement(new G(et.ag, 2));
                if (fd.ii == 0) {
                    vector.addElement(dp.a().M);
                }
                vector.addElement(new G(et.bn, 3));
                dr.a().a(vector, 0);
                return;
            }
            case 1: {
                this.dL();
                return;
            }
            case 2: {
                aY.a().T(9);
                fd.ev();
                return;
            }
            case 3: {
                this.dL();
            }
        }
    }

    @Override
    public final void a(int n2, boolean bl2) {
        if (bl2 && this.gQ == n2) {
            this.dL();
        }
        if (fd.ii == 0) {
            if (this.gQ > 0 && this.gQ < this.aA.size()) {
                eh eh2 = (eh)this.aA.elementAt(n2);
                if (eh2.bG != -1 && eh2.bG != -1) {
                    if (n2 >= 0 && n2 < this.aA.size()) {
                        this.gQ = n2;
                    }
                } else {
                    this.gQ = n2 > this.gQ ? n2 + this.bC : n2 - this.bC;
                }
                fd.var_w_a.u(this.gQ);
                if (this.gQ <= 0) {
                    this.gQ = this.aA.size() - 1;
                    fd.var_w_a.u(this.gQ);
                    return;
                }
                return;
            }
        } else {
            this.gQ = n2;
        }
    }

    @Override
    public final void p() {
        if (fd.ii != 0) {
            return;
        }
        super.p();
    }

    @Override
    public final void void_b() {
    }

    public static ei a() {
        if (a == null) {
            a = new ei();
        }
        return a;
    }

    private void dL() {
        byte by2;
        if ((by2 = ((eh)this.aA.elementAt((int)this.gQ)).bG) != -1) {
            A.a().g(by2);
            fd.ev();
        }
    }

    public static void a(Graphics graphics, String string) {
        fd.var_dq_a.t(graphics);
        if (fd.var_int_C > 200) {
            fd.var_dq_a.i(graphics, fd.ib - 100 * g.D, 5 * g.D - w.aO, 200 * g.D, 44 * g.D);
            fc fc2 = fd.var_fc_e;
            if (fd.ii == 0) {
                fc2 = fd.var_fc_b;
            }
            fc2.a(graphics, string, fd.ib, 5 * g.D - w.aO + 22 * g.D - fc2.f() / 2, 2);
        }
    }

    public final void j(Vector vector) {
        int n2;
        for (n2 = 0; n2 < vector.size(); ++n2) {
            eh eh2 = (eh)vector.elementAt(n2);
            for (int i2 = n2; i2 < vector.size(); ++i2) {
                eh eh3 = (eh)vector.elementAt(i2);
                if (eh3.ai >= eh2.ai) continue;
                vector.setElementAt(eh2, i2);
                vector.setElementAt(eh3, n2);
                eh2 = eh3;
            }
        }
        this.aA = new Vector();
        n2 = -1;
        for (int i3 = 0; i3 < vector.size(); ++i3) {
            eh eh4 = (eh)vector.elementAt(i3);
            if (n2 == -1 || eh4.ai != n2) {
                this.aA.addElement(new eh((byte)-1, (byte)0, (byte)0, eh4.ai));
            }
            this.aA.addElement(eh4);
            n2 = eh4.ai;
        }
        if (fd.ii != 0) {
            this.n();
        }
        this.gQ = 1;
        this.dK();
    }

    private boolean n() {
        for (int i2 = 0; i2 < this.aA.size(); ++i2) {
            int n2;
            eh eh2 = (eh)this.aA.elementAt(i2);
            if (eh2.bG != -1) continue;
            int n3 = this.bC;
            int n4 = n3 - i2 % n3;
            if (n4 != this.bC) {
                for (n2 = 0; n2 < n4; ++n2) {
                    this.aA.insertElementAt(new eh((byte)-2, (byte)0, (byte)0, eh2.ai), i2);
                }
                i2 += n4;
            }
            for (n2 = 0; n2 < this.bC - 1; ++n2) {
                this.aA.insertElementAt(new eh((byte)-2, (byte)0, (byte)0, eh2.ai), i2 + 1);
            }
            i2 += this.bC;
        }
        return false;
    }
}

