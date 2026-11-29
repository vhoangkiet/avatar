package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class dU
extends n {
    public short[] t;
    private byte bp;
    private int fZ;
    private byte bn = (byte)10;
    public short az;
    private byte bo = (byte)-1;
    public short[] u;
    public byte G;
    private byte br;
    public int an;
    private byte bq;
    public byte bm;
    public short p;

    public dU(ed ed2) {
        this.bp = (byte)-1;
        this.br = (byte)6;
        this.fZ = 0;
    }

    static {
    }

    @Override
    public final void void_b() {
        this.bq = (byte)(this.bq + 1);
        if (this.bq >= 10) {
            this.bq = (byte)0;
        }
        if (this.br < 9) {
            this.br = (byte)(this.br + 1);
        }
        this.fZ += 1;
        if (this.fZ >= 6) {
            this.fZ = 0;
        }
        this.ah += 1;
        if (this.ah == 12) {
            this.ah = 0;
        }
        if (this.H < (dk.aB + 1) * dk.C) {
            if (this.t != null && this.G < this.t.length && ee.a().bw <= 0) {
                this.H += this.u[this.G];
                this.L = this.u[this.G] == 0 ? (byte)2 : (byte)1;
                byte by2 = this.G;
                this.t[by2] = (short)(this.t[by2] - 1);
                if (this.t[this.G] <= 0) {
                    this.G = (byte)(this.G + 1);
                    if (this.G < this.u.length) {
                        if (this.br == 9 && this.u[this.G] == 0) {
                            this.br = (byte)0;
                        } else if (this.bo == -1 && this.u[this.G] == 2) {
                            this.bo = (byte)20;
                        } else if (this.bp == -1 && this.u[this.G] == 5) {
                            this.bp = (byte)20;
                        }
                    }
                }
            } else {
                this.L = (byte)0;
                if (this.u != null && ee.a().bw <= 0) {
                    this.H += this.u[this.u.length - 1];
                }
                if (this.bn == 10 && this.t != null && this.G >= this.t.length) {
                    ee ee2 = ee.a();
                    byte by3 = ee2.bx;
                    ee2.bx = (byte)(by3 + 1);
                    this.bn = by3;
                }
            }
            if (this.bo >= 0) {
                this.bo = (byte)(this.bo - 1);
            }
            if (this.bp >= 0) {
                this.bp = (byte)(this.bp - 1);
            }
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        cZ cZ2 = j.b(this.p);
        if (cZ2.aD != -1) {
            int n2 = cZ2.av / 5;
            graphics.drawRegion(cZ2.b, 0, ee.b[this.L][this.ah] * n2, (int)cZ2.au, n2, 0, this.H * dE.D, ((dE)this).I * dE.D, 33);
            if (ee.a().bk && this.an > 0) {
                fd.var_fc_c.a(graphics, "" + this.an, this.H * dE.D - cZ2.au / 2 - 8 * dE.D, ((dE)this).I * dE.D - g.f_j / 2 - 3 * dE.D, 1);
            }
            if (this.bo >= 0) {
                graphics.drawImage(ee.G, this.H * dE.D + cZ2.au / 2, ((dE)this).I * dE.D - n2, 33);
            }
            if (this.br < 9) {
                graphics.drawImage(ee.j[this.br / 3], this.H * dE.D, ((dE)this).I * dE.D, 3);
            }
            if (this.bp >= 0) {
                graphics.drawImage(ee.H, this.H * dE.D + cZ2.au / 2, ((dE)this).I * dE.D - n2, 33);
                graphics.drawImage(ee.i[this.bq / 2], this.H * dE.D - cZ2.au / 2, ((dE)this).I * dE.D, 3);
            }
            if (this.ag == f.a().var_n_a.ag) {
                graphics.drawImage(dp.var_javax_microedition_lcdui_Image_v, this.H * dE.D, ((dE)this).I * dE.D - n2 - this.fZ / 2 - 10 * dE.D, 3);
            }
        }
    }

}

