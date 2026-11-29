package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class ea
extends es {
    private byte aH = (byte)0;
    private String a;
    private byte bt;
    public ea(String string, int n2, int n3) {
        this.bi = (byte)8;
        this.H = n2;
        this.I = n3;
        this.a = string;
        this.bt = (byte)v.g(8);
    }

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        if (dK.a().o[1] != 1 && fd.var_eB_b == null && this.H * dE.D >= f.a().r && this.H * dE.D <= f.a().r + fd.var_int_C && this.I * dE.D >= f.a().s && this.I * dE.D <= f.a().s + fd.aF + 10 && fd.var_dF_e != dm.a()) {
            graphics.drawImage(dk.var_javax_microedition_lcdui_Image_u, this.H * dE.D, this.I * dE.D, 3);
            if (dx.a().var_aT_x != null) {
                int n2 = this.H * dE.D;
                int n3 = (this.I - 10 + this.bt / 2) * dE.D;
                dx.a().var_aT_x.a(0, n2, n3, 0, 33, graphics);
            }
            fd.var_fc_g.a(graphics, this.a, this.H * dE.D, (this.I - 32 + this.bt / 2) * dE.D, 2);
        }
    }

    @Override
    public final void void_b() {
        this.bt = (byte)(this.bt + 1);
        if (this.bt >= 8) {
            this.bt = (byte)0;
        }
    }

}

