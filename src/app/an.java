package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class an
extends G {
    private final el a;
    private final int bF;
    private final int bE;

    an(dp dp2, String string, be be2, el el2, int n2, int n3) {
        super(string, be2);
        this.a = el2;
        this.bE = n2;
        this.bF = n3;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.dQ_a(this.a.P).c(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
        dM.c(n2 + 3, n3 + eb.aF - 3 * g.D, eb.aF - 5, 2 * g.D, 1, graphics);
        dM.c(n2 + 3, n3 + eb.aF - 3 * g.D, eb.aF - 5 - this.a.bI * (eb.aF - 5) / 100, 2 * g.D, 11907085, graphics);
    }

    @Override
    public final void b() {
        if (eb.bf && this.bE == eb.dO) {
            dQ dQ2 = j.dQ_a(this.a.P);
            eb.dG();
            fq.m(this.a.P);
            eb.q(et.dk + (100 - this.a.bI) + "%");
            String string = "";
            if (dQ2.bk == 20) {
                string = et.bD;
            } else if (dQ2.bk == 10) {
                string = et.bC;
            }
            eb.q(string + j.java_lang_String_a(dQ2));
            if (this.a.X != null && !this.a.X.equals("")) {
                eb.q(this.a.X);
            }
            if (this.bF == 0) {
                eb.q(et.s[2] + ": " + j.int_a(dQ2));
                return;
            }
            if (dQ2.G != -2) {
                byte by2 = dQ2.G >= 0 ? ((a)j.dQ_a((short)dQ2.G)).var_byte_a : ((a)dQ2).var_byte_a;
                eb.q(et.s[2] + ": " + by2);
            }
        }
    }

}

