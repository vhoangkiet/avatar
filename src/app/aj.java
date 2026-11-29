package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

final class aj
extends G {
    private short P;
    private int bD;
    private int bC = 0;
    private String n;
    private String o;
    private short R;
    public aj(bb bb2, String string, be be2, int n2, String string2, short s2, short s3, String string3, int n3, String string4, short s4) {
        super(string, be2);
        this.bC = n2;
        this.n = string2;
        this.P = s2;
        this.o = string3;
        this.bD = n3;
        this.R = s4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        dQ dQ2 = GameMidlet.l.var_byte_b == 1 ? j.dQ_a(this.P) : j.dQ_a(this.R);
        dQ2.n(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 0, 3);
    }

    @Override
    public final void b() {
        if (eb.bf && this.bC == eb.dO) {
            eb.dG();
            dQ dQ2 = GameMidlet.l.var_byte_b == 1 ? j.dQ_a(this.P) : j.dQ_a(this.R);
            if (dQ2.aH != -1) {
                if (GameMidlet.l.var_byte_b == 1) {
                    dp.a();
                    dp.a(dQ2);
                } else {
                    dp.a();
                    dp.a(dQ2);
                }
            }
            eb.q(this.n);
            if (this.o != null) {
                eb.q(this.o);
            }
            if (this.bD >= 0) {
                eb.q(et.bA + fd.a(this.bD) + " Tim");
            }
        }
    }

}

