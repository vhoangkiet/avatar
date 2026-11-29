package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class O
extends G {
    private dg a;
    private int aC;
    private int bp;

    public O(dp dp2, String string, bJ bJ2, int n2, dg dg2, int n3) {
        super(string, bJ2);
        this.bp = n2;
        this.a = dg2;
        this.aC = n3;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        j.b(graphics, this.a.aA, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
    }

    @Override
    public final void b() {
        if (eb.bf && eb.dO - this.aC == this.bp) {
            eb.dG();
            eb.q(et.bB + this.a.a);
            eb.q(et.bA + this.a.an + (this.a.aR == 0 ? et.aD : et.aE));
        }
    }
}

