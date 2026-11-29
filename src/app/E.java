package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class E
extends g {
    public eu var_eu_a;
    private long h;
    public static boolean z;
    public static E var_E_a;
    public cP var_cP_a;

    protected E() {
        ((g)this).a = new G(et.ae, 0);
        this.b = new G(et.bZ, 1);
        this.var_eu_a = new eu();
        this.var_eu_a.aT = false;
        this.var_eu_a.g(true);
        this.aS();
        this.var_eu_a.var_int_H = (fd.var_int_C - this.var_eu_a.hf) / 2;
        this.var_eu_a.aP(40);
        this.c = this.var_eu_a.a();
    }

    static {
        z = false;
    }

    public final void y(int n2) {
        if (z) {
            this.var_eu_a.i(n2);
        }
    }

    public final void aS() {
        this.var_eu_a.I = fd.id - fd.fp - this.var_eu_a.hg - 5;
        if (dI.aQ) {
            this.var_eu_a.I -= 2 * g.D;
        }
        this.var_eu_a.hf = fd.var_int_C - 10;
    }

    @Override
    public final void p() {
        this.var_eu_a.dV();
        fT.b(this.var_eu_a);
        if (dI.aQ && fd.ii != 0) {
            return;
        }
        super.p();
    }

    public static E a() {
        if (var_E_a == null) {
            var_E_a = new E();
            return var_E_a;
        }
        return var_E_a;
    }

    @Override
    public final void paint(Graphics graphics) {
        if (dI.aQ) {
            dI.c(graphics, ((g)this).a, this.b, this.c);
        } else {
            super.paint(graphics);
        }
        this.var_eu_a.G(graphics);
    }

    public final void aR() {
        this.var_eu_a.t("");
        z = false;
        this.var_eu_a.g(true);
        if (dI.aQ && dK.aS) {
            dK.aS = false;
            dK.a().o[4] = 0;
            fd.var_fd_b.eo();
        }
    }

    public final void a(int n2, cP cP2) {
        if (fd.var_aF_a == null) {
            this.var_eu_a.i(n2);
            if (!this.var_eu_a.g().equals("")) {
                this.var_cP_a = cP2;
                z = true;
            }
            this.aS();
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.var_eu_a.t("");
                z = false;
                this.var_eu_a.g(true);
                return;
            }
            case 1: {
                long l2 = System.currentTimeMillis();
                if (l2 - this.h < 2000L) {
                    return;
                }
                if (this.var_cP_a == null) break;
                if (!fw.d(this.var_eu_a.g())) {
                    this.var_cP_a.d(this.var_eu_a.g());
                }
                this.var_eu_a.t("");
                z = false;
                this.var_eu_a.g(true);
                this.h = l2;
            }
        }
    }

}

