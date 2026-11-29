package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

final class L
extends G {
    L(aJ aJ2, String string, int n2, g g2) {
        super(string, 2, g2);
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        int n4;
        aR aR2 = aG.a(aJ.ah);
        aH aH2 = aJ.aH_a(aR2.al);
        aG.b(graphics, aH2.ag, fd.var_w_a.aH / 2, eb.gf / 2 - 30, 3);
        fd.d.a(graphics, aR2.s, fd.var_w_a.aH / 2, eb.gf / 2 - 30 + 5 + aG.b((short)aH2.ag).av / 2 + g.m + 2, 2);
        String string = "";
        int n5 = aJ.cB / 3600;
        fc fc2 = fd.var_fc_c;
        if (n5 > 0) {
            string = n5 + ":";
        }
        if ((n4 = (aJ.cB - n5 * 3600) / 60) > 0 || n5 > 0) {
            string = string + n4 + ":";
        }
        n5 = aJ.cB - n5 * 3600 - n4 * 60;
        string = string + n5;
        if (aJ.cB == 0) {
            string = et.eX;
            fc2 = fd.d;
        }
        fc2.a(graphics, string, fd.var_w_a.aH / 2, eb.gf / 2 - 30 + 5 + aG.b((short)aH2.ag).av / 2, 2);
    }

}

