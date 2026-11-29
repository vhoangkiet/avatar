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

public final class dm
extends dF {
    private int aS;
    private boolean ay = false;
    private boolean aA;
    private dF var_dF_a;
    private boolean ab;
    private int H;
    private int dP;
    private short[] s;
    private int I;
    private int cO;
    private int eu;
    public boolean az = false;
    public h t;
    private G K;
    public static dm var_dm_a;
    private int ev;
    private Vector var_java_util_Vector_a;
    private long q = 0L;
    public dm() {
        this.aA = false;
        this.cO = 50 * g.D;
    }

    static {
    }

    public final G a(String string, be be2, int n2) {
        return new aa(this, string, new cb(this, be2), n2);
    }

    public static dm a() {
        if (var_dm_a == null) {
            var_dm_a = new dm();
            return var_dm_a;
        }
        return var_dm_a;
    }

    public final void cB() {
        if (dp.var_i_h != null) {
            this.aA = false;
            Vector<G> vector = new Vector<G>();
            vector.addElement(this.a(et.cM, 9, 13));
            vector.addElement(this.a(et.cP, 12, 2));
            vector.addElement(this.a(et.az, 7, 11));
            vector.addElement(this.a(et.cL, 8, 12));
            vector.addElement(this.a(et.cN, 10, 21));
            vector.addElement(this.a(et.cO, 11, 19));
            vector.addElement(this.a(et.dY, 13, 22));
            if (dp.ak.size() > 0) {
                for (int i2 = 0; i2 < dp.ak.size(); ++i2) {
                    er er2 = (er)dp.ak.elementAt(i2);
                    if (er2.fc != 1) continue;
                    vector.addElement(new eX(this, er2.O, 16, i2, er2));
                }
            }
            this.f(vector);
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        this.var_dF_a.b(graphics);
        fd.N(graphics);
        Graphics graphics2 = graphics;
        dm dm2 = this;
        if (((n)GameMidlet.l).L != 14) {
            GameMidlet.l.a(graphics, GameMidlet.l.H * g.D - f.a().r, ((dE)GameMidlet.l).I * g.D - f.a().s, false);
        }
        G g2 = (G)this.var_java_util_Vector_a.elementAt(this.aS);
        fd.var_fc_b.a(graphics, g2.k, fd.ib, this.I - 15, 2);
        graphics.translate(this.H, this.I);
        for (int i2 = this.var_java_util_Vector_a.size() - 1; i2 >= 0; --i2) {
            int n2 = 0;
            G g3 = (G)dm2.var_java_util_Vector_a.elementAt(i2);
            if (i2 == dm2.aS && !dm2.ay) {
                n2 = 4;
            }
            fd.var_dq_a.a(graphics2, dm2.s[i2], i2 / dm2.ev * dm2.eu, dm2.dP, dm2.dP, n2);
            g3.b(graphics2, dm2.eu / 2 + dm2.s[i2], dm2.eu / 2 + i2 / dm2.ev * dm2.eu);
        }
        super.paint(graphics);
    }

    public final void cC() {
        if (!(GameMidlet.l.P != 0 && GameMidlet.l.P != -5 || app.t.x)) {
            er er2;
            int n2;
            if (dk.var_dE_a != null && dk.var_dE_a.bi == 5) {
                app.dP.a().aC(((az)dk.var_dE_a).ck);
                return;
            }
            if (dk.var_dE_a != null && dk.var_dE_a.bi == 0 && ((i)dk.var_dE_a).ag == -100) {
                fd.a(et.eM, new eV(this));
                return;
            }
            Vector<G> vector = new Vector<G>();
            G g2 = this.a(et.cQ, 1, 1);
            G g3 = this.a(et.cR, 2, 0);
            G g4 = this.a(et.cS, 3, 20);
            G g5 = this.a(et.cv, 20, 17);
            G g6 = this.a(et.bb, 5, 18);
            if (fd.ii == 0) {
                vector.addElement(g4);
            }
            vector.addElement(g5);
            vector.addElement(g3);
            if (fd.ii == 0) {
                vector.addElement(dp.a().M);
            }
            if (((n)GameMidlet.l).L != 14) {
                vector.addElement(g2);
            }
            vector.addElement(g6);
            if (fd.ii > 0 && dp.aj != null && dp.aj.size() > 0) {
                for (n2 = 0; n2 < dp.aj.size(); ++n2) {
                    er2 = (er)dp.aj.elementAt(n2);
                    vector.addElement(new eW(this, er2.O, 17, n2, er2));
                }
            }
            if (dp.ak.size() > 0) {
                for (n2 = 0; n2 < dp.ak.size(); ++n2) {
                    er2 = (er)dp.ak.elementAt(n2);
                    if (er2.fc != 0) continue;
                    vector.addElement(new eU(this, er2.O, 18, n2, er2));
                }
            }
            if (fd.var_dF_e != eb.a()) {
                this.t = null;
                dm.a().f(vector);
            }
        }
    }

    @Override
    public final void S() {
        if (fd.var_dF_e != this) {
            this.var_dF_a = fd.var_dF_e;
        }
        this.o();
        super.S();
    }

    @Override
    public final void void_b() {
        this.var_dF_a.void_b();
        for (int i2 = 0; i2 < this.s.length; ++i2) {
            if (this.s[i2] == i2 % this.ev * this.eu) continue;
            short[] sArray = this.s;
            this.s[i2] = (short)(sArray[i2] + (i2 % this.ev * this.eu - this.s[i2]) / 3);
        }
    }

    public final void f(Vector vector) {
        this.var_java_util_Vector_a = vector;
        if (fd.var_boolean_bP) {
            this.dP = 40 * g.D + (g.D - 1) * 20;
            if (fd.ii == 1 && fd.var_int_C > 300) {
                this.dP += 20;
            }
        } else {
            this.dP = 30;
        }
        this.eu = this.dP + 2 * g.D;
        this.I = g.k << 1;
        this.H = 0;
        this.ev = fd.var_int_C / this.eu;
        this.H = vector.size() * this.eu < fd.var_int_C ? (fd.var_int_C - vector.size() * this.eu) / 2 : (fd.var_int_C - this.ev * this.eu) / 2;
        this.s = new short[vector.size()];
        for (int i2 = 0; i2 < this.s.length; ++i2) {
            this.s[i2] = -40;
        }
        if (this.aS >= vector.size()) {
            this.aS = 0;
        }
        this.aA = false;
        if (dp.var_i_h != null && fd.ii > 0) {
            dp.var_i_h.var_boolean_q = true;
        }
        if (fd.ii > 0) {
            this.I = fd.ic - (vector.size() / this.ev + 1) * this.dP / 2;
        }
        this.S();
        if (fd.ii == 0) {
            this.b = this.K;
        }
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 1: {
                dp.a().cJ();
                return;
            }
            case 2: {
                dm dm2 = this;
                byte[] byArray = new byte[9];
                byArray[0] = 4;
                byArray[1] = 5;
                byArray[2] = 6;
                byArray[3] = 7;
                byArray[4] = 8;
                byArray[5] = 9;
                byArray[6] = 10;
                byArray[7] = 11;
                byArray[8] = 12;
                byte[] byArray2 = byArray;
                Vector<M> vector = new Vector<M>();
                for (int i2 = 0; i2 < byArray2.length; ++i2) {
                    vector.addElement(new M(dm2, "", 19, i2, byArray2, i2));
                }
                dm2.t = null;
                dm2.f(vector);
                return;
            }
            case 3: {
                this.cB();
                return;
            }
            case 4: {
                dp.aF = true;
                app.dP.a().aB(GameMidlet.l.ag);
                return;
            }
            case 5: {
                dj.a().c(false);
                return;
            }
            case 6: {
                this.az = false;
                aY.a().S(GameMidlet.l.ag);
                return;
            }
            case 7: {
                dp.a();
                dp.h(dp.var_i_h);
                return;
            }
            case 8: {
                aY.a().U(26);
                fd.ev();
                return;
            }
            case 9: {
                dp.a().cG();
                return;
            }
            case 10: {
                dp.a();
                dp.cN();
                return;
            }
            case 11: {
                dp.aF = true;
                dp.a();
                dp.cO();
                return;
            }
            case 12: {
                dp.a().cI();
                return;
            }
            case 13: {
                dp.a();
                dp.cH();
                return;
            }
            default: {
                return;
            }
            case 15: {
                dp.a().void_a(GameMidlet.var_dc_b);
                return;
            }
            case 16: {
                er er2 = (er)dp.ak.elementAt(n3);
                if (er2.fc != 1) break;
                aY.a().F(er2.he, dp.var_i_h != null ? dp.var_i_h.ag : -1);
                return;
            }
            case 17: {
                aY.a().X(n3);
                return;
            }
            case 18: {
                er er3 = (er)dp.ak.elementAt(n3);
                if (er3.fc != 0) break;
                aY.a().F(er3.he, dp.var_i_h != null ? dp.var_i_h.ag : -1);
                return;
            }
            case 19: {
                byte[] byArray = new byte[9];
                byArray[0] = 4;
                byArray[1] = 5;
                byArray[2] = 6;
                byArray[3] = 7;
                byArray[4] = 8;
                byArray[5] = 9;
                byArray[6] = 10;
                byArray[7] = 11;
                byArray[8] = 12;
                byte[] byArray3 = byArray;
                if (n3 == 0) {
                    dp.a();
                    dp.aj(4);
                    return;
                }
                dp.a();
                dp.aj(byArray3[n3]);
                return;
            }
            case 20: {
                if (GameMidlet.l.P != 0 && GameMidlet.l.P != -5 || app.t.x) {
                    return;
                }
                if (dk.var_dE_a != null && dk.var_dE_a.bi == 5) {
                    app.dP.a().aC(((az)dk.var_dE_a).ck);
                    return;
                }
                Vector<G> vector = new Vector<G>();
                G g2 = this.a(et.dp, 4, 17);
                G g3 = this.a(et.ef, 6, 14);
                G g4 = this.a(et.am, 21, 14);
                G g5 = this.a(et.cW, 15, 17);
                vector.addElement(g2);
                vector.addElement(g5);
                vector.addElement(g4);
                vector.addElement(g3);
                if (fd.var_dF_e != eb.a()) {
                    dm.a().f(vector);
                }
                return;
            }
            case 21: {
                aY.a().S(GameMidlet.l.ag);
                this.az = true;
            }
        }
    }

    private G a(String string, int n2, int n3) {
        return new Z(this, string, n2, n3);
    }

    @Override
    public final void o() {
        if (fd.ii == 0) {
            this.c = new G(et.ae, 0);
        } else {
            this.ay = true;
        }
        this.K = new G(et.aP, 1);
    }

    private void cA() {
        this.var_dF_a.S();
        if (dp.var_i_h != null) {
            dp.var_i_h.var_boolean_q = false;
        }
        this.aA = false;
        this.b = null;
        this.ab = false;
    }

    public static void cD() {
        i i2 = GameMidlet.l;
        if (fd.var_dF_e != var_dm_a) {
            eb.a().be = true;
            String[] stringArray = new String[2];
            stringArray[0] = et.am;
            stringArray[1] = et.dh;
            Vector[] vectorArray = new Vector[2];
            vectorArray[0] = dp.a().java_util_Vector_a(i2, 0);
            vectorArray[1] = dp.a().a(GameMidlet.aK, i2.ag, 1);
            eb.a().a(stringArray, vectorArray, null);
            eb.a().a(dp.a().a(i2.var_java_util_Vector_b, 0, 0, false), 0);
            eb.a().a(dp.a().a(GameMidlet.aK, 1, 0, true), 1);
            if (fd.var_dF_e != eb.a()) {
                eb.a().S();
            }
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.cA();
                return;
            }
            case 1: {
                this.cA();
                G g2 = (G)this.var_java_util_Vector_a.elementAt(this.aS);
                if (g2.var_be_a != null) {
                    g2.var_be_a.aT();
                    return;
                }
                this.void_c(g2.ag, g2.N);
            }
        }
    }

    @Override
    public final void p() {
        int n2;
        if (fd.aj) {
            n2 = 0;
            for (int i2 = this.var_java_util_Vector_a.size() - 1; i2 >= 0; --i2) {
                if (!fd.a(this.s[i2] + this.H, this.I + i2 / this.ev * this.eu, this.dP, this.dP)) continue;
                this.aS = i2;
                this.ab = true;
                this.ay = false;
                n2 = 1;
                this.q = System.currentTimeMillis() / 100L;
                break;
            }
            if (n2 == 0) {
                this.cA();
            }
        }
        if (this.ab) {
            if (System.currentTimeMillis() / 100L - this.q > 10L) {
                this.ay = false;
            }
            if (fd.bJ) {
                this.ab = false;
                this.ay = true;
                for (n2 = this.var_java_util_Vector_a.size() - 1; n2 >= 0; --n2) {
                    if (!fd.a(this.s[n2] + this.H, this.I + n2 / this.ev * this.eu, this.dP, this.dP)) continue;
                    if (n2 != this.aS) break;
                    this.cA();
                    this.d(1, -1);
                    break;
                }
                fd.bJ = false;
            }
        }
        if (fd.k(4)) {
            this.aS -= 1;
            if (this.aS < 0) {
                this.aS = this.var_java_util_Vector_a.size() - 1;
            }
        } else if (fd.k(6)) {
            this.aS += 1;
            if (this.aS >= this.var_java_util_Vector_a.size()) {
                this.aS = 0;
            }
        } else if (fd.k(2)) {
            n2 = this.aS - this.ev;
            if (n2 < 0) {
                if ((n2 += this.var_java_util_Vector_a.size() / this.ev * this.ev + this.ev) < this.var_java_util_Vector_a.size()) {
                    this.aS = n2;
                }
            } else {
                this.aS = n2;
            }
        } else if (fd.k(8)) {
            this.aS += this.ev;
            if (this.aS >= this.var_java_util_Vector_a.size()) {
                this.aS %= this.ev;
            }
        }
        super.p();
    }
}

