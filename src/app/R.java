package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class R
extends G {
    private final aH b;
    private final int bt;
    R(aJ aJ2, String string, int n2, int n3, aH aH2, int n4) {
        super(string, 9, n3);
        this.b = aH2;
        this.bt = n4;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        this.b.c(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 0, 3);
    }

    @Override
    public final void b() {
        if (this.bt == eb.dO) {
            eb.dG();
            eb.q(this.b.b);
            eb.q(et.bA + app.fd.a(this.b.cm, this.b.cn, false));
        }
    }

}

