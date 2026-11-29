package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class C
extends es {
    public int bf;
    public int bi;
    public byte ac;
    public byte ad;
    public short K;
    public short L = (short)-1;
    public int bj;
    public long g;
    public int bg;
    public boolean G;
    public int bh;
    public boolean F;
    public boolean H;
    public boolean I = false;
    public byte ae;
    public byte a;

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        if (((dE)this).H * dE.D >= f.a().r - 10 && this.bf * dE.D <= f.a().r + fd.var_int_C + 10) {
            if (this.I) {
                graphics.drawImage(aJ.p, (((dE)this).H - 13) * dE.D, (((dE)this).I - 18) * dE.D, 0);
            }
            int n2 = aJ.var_h_i.H;
            int n3 = aJ.var_h_i.I;
            if (this.bf == n2 && this.bg == n3) {
                fd.var_fc_g.a(graphics, "lv" + this.a, ((dE)this).H * dE.D, (((dE)this).I - 44) * dE.D, 2);
            }
            if (this.bh != -1) {
                ez ez2 = app.aG.ez_a(this.bh);
                ez2.o(graphics, this.bi, ((dE)this).H * dE.D, ((dE)this).I * dE.D, 33);
                int n4 = ez2.aU * 60 + ez2.aV * 60;
                if ((this.K <= n4 || ez2.aV == -1) && this.ac != 100 && this.K >= 0) {
                    if (this.H) {
                        graphics.drawImage(aJ.var_javax_microedition_lcdui_Image_arr_d[1], (((dE)this).H + 5) * dE.D, (((dE)this).I - 12) * dE.D, 3);
                    }
                    if (this.G) {
                        graphics.drawImage(aJ.var_javax_microedition_lcdui_Image_arr_d[0], (((dE)this).H - 7) * dE.D, ((dE)this).I * dE.D, 3);
                    }
                    if (this.bf == n2 && this.bg == n3 || this.L != -1 && this.L == aJ.cv) {
                        n2 = n2 * 24 * dE.D;
                        n3 = n3 * 24 * dE.D;
                        if (this.L != -1 && this.L == aJ.cv) {
                            n2 = this.bf * 24 * dE.D;
                            n3 = this.bg * 24 * dE.D;
                        }
                        ez2.o(graphics, 7, n2 - 3, n3 - 40 * dE.D, 33);
                        graphics.setColor(1);
                        graphics.fillRect(n2 - 4 * dE.D, n3 - 38 * dE.D, 31 * dE.D, 5 * dE.D);
                        graphics.setColor(65280);
                        graphics.fillRect(n2 - 3 * dE.D, n3 - 37 * dE.D, this.ad * 30 / 100 * dE.D, 3 * dE.D);
                        graphics.setColor(2512938);
                        graphics.drawRect(n2 - 4 * dE.D, n3 - 38 * dE.D, 31 * dE.D, 4 * dE.D);
                        long l2 = (long)(ez2.aU * 60 * 60) - this.g;
                        long l3 = ez2.aU * 60 - this.K;
                        String string = "";
                        if (l2 < 0L) {
                            l2 = 0L;
                        }
                        long l4 = l2 / 60L / 60L;
                        long l5 = l2 / 60L % 60L;
                        long l6 = l2 % 60L;
                        string = string + l4 + ":" + l5 + ":" + l6;
                        if (l3 <= 0L || l2 <= 0L) {
                            string = et.dg;
                        }
                        fd.var_fc_g.a(graphics, string, n2 + 5 * dE.D, n3 - 49 * dE.D, 0);
                        n4 = this.K * 100 / (ez2.aU * 60) * 30 / 100;
                        if (n4 == 0) {
                            n4 = 1;
                        }
                        if (n4 >= 30) {
                            n4 = 29;
                        }
                        if (ez2.aU * 60 - this.K < 0) {
                            n4 = 30;
                        }
                        graphics.setColor(1);
                        graphics.fillRect(n2 - 4 * dE.D, n3 - 32 * dE.D, 31 * dE.D, 5 * dE.D);
                        graphics.setColor(255, 255, 0);
                        graphics.fillRect(n2 - 3 * dE.D, n3 - 31 * dE.D, n4 * dE.D, 3 * dE.D);
                        graphics.setColor(2512938);
                        graphics.drawRect(n2 - 4 * dE.D, n3 - 32 * dE.D, 31 * dE.D, 4 * dE.D);
                        int n5 = 0;
                        if (this.H) {
                            n5 = 1;
                            aJ.var_aT_i.a(1, n2 + (5 + (this.G ? 6 : 0)) * dE.D, n3 - 22 * dE.D, 0, graphics);
                        }
                        if (this.G) {
                            aJ.var_aT_i.a(0, n2 + (4 - n5 * 6) * dE.D, n3 - 22 * dE.D, 0, graphics);
                        }
                    }
                }
            }
        }
        fd.f.a(graphics, String.valueOf(this.bj), ((dE)this).H * dE.D, (((dE)this).I - 15) * dE.D, 2);
    }

}

