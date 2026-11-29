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

public final class dw
extends dF {
    private boolean aK;
    public static int cZ;
    private dF var_dF_a;
    private static int bC;
    public static eu var_eu_a;
    public G M;
    public eA var_eA_a;
    private Vector ao = new Vector();
    public static dw var_dw_a;
    public int ac;

    public dw() {
        this.aK = true;
        this.M = new G(et.da, 10);
        if (fd.ii == 0) {
            bC = 10;
            cZ = 10;
        } else {
            cZ = bC = g.F;
        }
        var_eu_a = new eu();
        new eu().var_int_H = cZ + 5;
        this.da();
        var_eu_a.g(true);
        var_eu_a.aP(40);
        this.o();
        this.var_eA_a.var_int_bC += 20;
        this.ao.addElement(this.var_eA_a);
        this.ac = 0;
        this.ch();
    }

    static {
    }

    @Override
    public final void void_b() {
        if (this.aK) {
            var_eu_a.dV();
        }
        if (this.var_dF_a != null) {
            this.var_dF_a.void_b();
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 1: {
                dP.a().p(var_eu_a.g());
                var_eu_a.t("");
                return;
            }
            case 2: {
                this.var_dF_a.S();
                this.var_dF_a = null;
                return;
            }
            case 3: {
                if (!var_eu_a.g().equals("")) {
                    dw dw2 = this;
                    eA eA2 = dw2.b(dw2.ac);
                    String string = var_eu_a.g();
                    if (string.indexOf("hack") != -1) {
                        eA2.v(GameMidlet.l.var_java_lang_String_a + ": " + string);
                        string = string + " ";
                        for (int i2 = 0; i2 < eA2.S.size(); ++i2) {
                            String string2 = (String)eA2.S.elementAt(i2);
                            string = string + string2;
                        }
                        aY.a().e(eA2.aC, string);
                        var_eu_a.t("");
                        return;
                    }
                    aY.a().d(eA2.aC, string);
                    var_eu_a.t("");
                    eA2.v(GameMidlet.l.var_java_lang_String_a + ": " + string);
                }
                return;
            }
            case 4: {
                this.var_dF_a.S();
                this.var_dF_a = null;
                return;
            }
            case 5: {
                Vector<G> vector = new Vector<G>();
                dw dw3 = this;
                if (dw3.b(dw3.ac) != this.var_eA_a) {
                    vector.addElement(new G(et.da, 10));
                }
                vector.addElement(new G(et.ae, 2));
                dr.a().a(vector, 0);
                return;
            }
            default: {
                return;
            }
            case 10: 
        }
        dw dw4 = this;
        dw4.a(dw4.b(this.ac));
    }

    public final eA b(int n2) {
        if (n2 < this.ao.size()) {
            return (eA)this.ao.elementAt(n2);
        }
        return null;
    }

    private void db() {
        for (int i2 = 0; i2 < this.ao.size(); ++i2) {
            if (this.b((int)i2).var_boolean_bC) {
                dM.a().M(4, i2);
                continue;
            }
            dM.a().M(0, i2);
        }
    }

    @Override
    public final void o() {
        if (fd.ii == 0) {
            ((g)this).a = dI.aQ ? new G(et.ae, 4) : new G(et.ad, 5);
        } else {
            dw dw2 = this;
            ((g)this).a = dw2.b(dw2.ac) == this.var_eA_a ? new G(et.ae, 4) : new G(et.da, 10);
        }
        this.var_eA_a = new eA(et.cZ, -1, null, null, false);
    }

    @Override
    public final void void_c(int n2) {
        if (n2 == -3) {
            this.aq(-1);
        }
        if (n2 == -4) {
            this.aq(1);
        }
        if (this.aK) {
            var_eu_a.i(n2);
        }
        super.void_c(n2);
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 2: {
                this.var_dF_a.S();
                this.var_dF_a = null;
            }
            default: {
                return;
            }
            case 10: 
        }
        dw dw2 = this;
        dw2.a(dw2.b(this.ac));
    }

    private void aq(int n2) {
        dw dw2 = this;
        dw2.b((int)dw2.ac).h = var_eu_a.g();
        this.ac += n2;
        if (this.ac < 0) {
            this.ac = this.ao.size() - 1;
        }
        if (this.ac >= this.ao.size()) {
            this.ac = 0;
        }
        this.ch();
        dw dw3 = this;
        dw3.b(dw3.ac).ea();
        eA.ar = eA.da;
    }

    @Override
    public final void paint(Graphics graphics) {
        this.var_dF_a.b(graphics);
        fd.N(graphics);
        dM.a().E(graphics);
        graphics.translate(cZ, bC + dM.bj + g.f_E);
        dw dw2 = this;
        dw2.b(dw2.ac).J(graphics);
        if (this.aK) {
            Graphics graphics2 = graphics;
            graphics2.translate(-graphics2.getTranslateX(), -graphics.getTranslateY());
            var_eu_a.G(graphics);
        }
        if (dI.aQ) {
            dI.c(graphics, ((g)this).a, this.b, this.c);
            return;
        }
        super.paint(graphics);
    }

    public final void a(int n2, String string, String string2) {
        eA eA2;
        if ((eA2 = this.a(n2)) == null) {
            eA2 = new eA(string, n2, !string.equals("admin") ? new G(et.bZ, 3) : null, !string.equals("admin") ? var_eu_a.a() : null, !string.equals("admin"));
            this.b(eA2);
        } else {
            eA2.var_boolean_bC = true;
            if (fd.var_dF_e == this) {
                this.db();
            }
        }
        eA2.g(string, string2);
    }

    public final void da() {
        if (fd.var_dF_e == this) {
            this.cg();
            dw dw2 = this;
            dw2.b(dw2.ac).ec();
        }
        dw.var_eu_a.I = dM.a().I + dM.a().aF - dw.var_eu_a.hg - 6;
        dw.var_eu_a.hf = fd.var_int_C - (dM.a().H << 1) - 10;
    }

    public final void a(dF dF2) {
        this.var_dF_a = dF2;
        dF.fo = 0;
        dw.a().ac = dw.a().ao.size() - 1;
        this.cg();
        dM.a().fR = this.ac;
        dw.a().ch();
        this.aK = this.b((int)this.ac).bD;
        this.da();
        dw dw2 = this;
        dM.a().c(dw2.b((int)dw2.ac).j, this.ac);
        super.S();
    }

    public final void b(eA eA2) {
        this.ao.addElement(eA2);
        if (fd.var_dF_e == this) {
            dM.a().az(this.ao.size());
            this.db();
        }
    }

    public static dw a() {
        if (var_dw_a == null) {
            var_dw_a = new dw();
        }
        return var_dw_a;
    }

    @Override
    public final void p() {
        int n2;
        if (dI.aQ && fd.ii != 0) {
        } else {
            super.p();
        }
        if (fd.aj && (n2 = dM.a().k()) != 0) {
            this.aq(n2);
            fd.aj = false;
        }
        dw dw2 = this;
        dw2.b(dw2.ac).eb();
    }

    public final boolean l() {
        if (this.var_dF_a != null) {
            this.var_dF_a.S();
            this.var_dF_a = null;
            return true;
        }
        return false;
    }

    public final void a(eA eA2) {
        this.ao.removeElement(eA2);
        if (this.ac >= this.ao.size()) {
            this.ac = this.ao.size() - 1;
        }
        dM.a().fR = this.ac;
        dM.a().az(this.ao.size());
        this.db();
        this.ch();
    }

    private void cg() {
        if (dI.aQ && fd.ii == 0) {
            dM dM2 = dM.a();
            int n2 = fd.var_int_C - (cZ << 1);
            dw dw2 = this;
            dM2.a(dw2.b((int)dw2.ac).j, n2, fd.id - fd.fp - (cZ << 1), this.ao.size());
            return;
        }
        dM dM3 = dM.a();
        int n3 = fd.var_int_C - (cZ << 1);
        int n4 = fd.aF - fd.var_byte_bP - fd.fp - 10;
        dw dw3 = this;
        dM3.a(dw3.b((int)dw3.ac).j, n3, n4 + (dI.aQ && this.var_dF_a != s.var_s_a ? -20 : 0), this.ao.size());
        bC = dM.a().I = 10 + fd.var_byte_bP;
    }

    public final void g(int n2, String string) {
        eA eA2;
        if ((eA2 = this.a(n2)) == null) {
            eA2 = new eA(string, n2, new G(et.bZ, 3), var_eu_a.a(), true);
            this.b(eA2);
            eA2.v(et.db + string);
        }
        for (n2 = 0; n2 < this.ao.size(); ++n2) {
            if (this.ao.elementAt(n2) != eA2) continue;
            this.ac = n2;
        }
        this.ch();
    }

    private eA a(int n2) {
        for (int i2 = 0; i2 < this.ao.size(); ++i2) {
            if (((eA)this.ao.elementAt((int)i2)).aC != n2) continue;
            return (eA)this.ao.elementAt(i2);
        }
        return null;
    }

    private void ch() {
        dw dw2 = this;
        dw2.b((int)dw2.ac).var_boolean_bC = false;
        this.b = this.b((int)this.ac).ag;
        this.c = this.b((int)this.ac).T;
        if (this.b != null) {
            dw dw3 = this;
            var_eu_a.t(dw3.b((int)dw3.ac).h);
        }
        this.aK = this.b((int)this.ac).bD;
        dw dw4 = this;
        dw4.b(dw4.ac).ec();
        if (fd.var_dF_e == this) {
            dw dw5 = this;
            dM.a().c(dw5.b((int)dw5.ac).j, this.ac);
        }
    }
}

