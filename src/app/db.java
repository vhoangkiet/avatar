package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class db
extends es {
    private Image b;

    public db(int n2, int n3, int n4, int n5) {
        super(n2, n3, n4, 0);
        aL.i(et.bu);
        this.b = aL.a(String.valueOf(n2));
        if (this.b != null) {
            this.b.getWidth();
        }
        aL.h();
    }

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        if (this.b == null) {
            this.Q = j.b((short)((short)this.fc)).au;
            j.b(graphics, this.fc, this.H * dE.D, this.I * dE.D, 33);
        } else {
            graphics.drawImage(this.b, this.H * dE.D, this.I * dE.D, 33);
        }
        if (this.fc == 846) {
            fd.d.a(graphics, String.valueOf(dp.var_byte_O), this.H * dE.D, this.I * dE.D - 30 * dE.D, 2);
            return;
        }
        if (this.fc == 1029 && aJ.ah != 0) {
            int n2;
            aH aH2 = aJ.aH_a(app.aG.a((short)aJ.ah).al);
            String string = "";
            int n3 = aJ.cB / 3600;
            if (n3 > 0) {
                string = n3 + ":";
            }
            if ((n2 = (aJ.cB - n3 * 3600) / 60) > 0 || n3 > 0) {
                string = string + n2 + ":";
            }
            n3 = aJ.cB - n3 * 3600 - n2 * 60;
            string = string + n3;
            if (aJ.cB == 0) {
                string = "hoan thanh";
            }
            aJ.cD = this.H - fd.var_fc_g.a(string) / 2 / dE.D;
            aJ.cE = this.I - j.b((short)((short)this.fc)).av / dE.D - 10;
            app.aG.b(graphics, aH2.ag, this.H * dE.D - fd.var_fc_g.a(string) / 2, this.I * dE.D - j.b((short)((short)this.fc)).av - 10 * dE.D, 3);
            fd.var_fc_g.a(graphics, string, this.H * dE.D - fd.var_fc_g.a(string) / 2 + 10 * dE.D, this.I * dE.D - j.b((short)((short)this.fc)).av - 10 * dE.D - g.m / 2 + 2, 0);
        }
    }

    @Override
    public final void void_b() {
    }
}

