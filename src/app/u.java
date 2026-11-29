package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class u
extends G {
    private final i c;
    private final byte W;
    private final i b;
    private final String i;
    private final short I;
    private final String h;
    private final byte X;
    u(dp dp2, String string, be be2, String string2, i i2, i i3, short s2, byte by2, byte by3, String string3) {
        super(string, null);
        this.h = string2;
        this.b = i2;
        this.c = i3;
        this.I = s2;
        this.W = by2;
        this.X = by3;
        this.i = string3;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        n2 = 15 * g.D;
        fd.var_fc_a.a(graphics, this.h, eb.C / 2 - 7, n2, 2);
        this.b.a(graphics, eb.C / 4 - 7, n2 += this.b.aG + fd.var_fc_a.f() + 15 * g.D, true);
        this.c.a(graphics, eb.C / 4 * 3 - 7, n2, true);
        cZ cZ2 = j.b(this.I);
        if (cZ2.aD != -1) {
            graphics.drawImage(cZ2.b, eb.C / 2 - 7, n2 - this.b.aG / 2, 3);
            if (this.W > 0) {
                fd.d.a(graphics, "lv" + this.W + "+" + this.X + "%", eb.C / 2 - 7, n2, 2);
                dp.b(graphics, "", eb.C / 2 - 8, n2 += fd.d.f(), this.X);
            }
        }
        fd.var_fc_a.a(graphics, this.i, eb.C / 2 - 7, (n2 += fd.d.f() << 1) - 5, 2);
    }

    @Override
    public final void b() {
        this.c.void_b();
    }

}

