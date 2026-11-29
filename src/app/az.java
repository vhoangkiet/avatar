package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class az
extends n {
    public byte i;
    public int bM;
    private byte ar;
    public int bN;
    private byte aq;
    private byte as;
    private short T;
    public short S;
    public int ck;
    private byte W = (byte)1;
    private byte ap;

    public az() {
        this.bi = (byte)5;
    }

    public az(byte by2, short s2, int n2) {
        this.ck = n2;
        this.bi = (byte)5;
        this.i = by2;
        this.S = s2;
        this.aq = (byte)0;
        dQ dQ2 = j.dQ_a(this.S);
        if (dQ2.az < j.var_da_arr_a.length) {
            this.aG = j.var_da_arr_a[dQ2.az].av;
        }
        this.ar = (byte)v.g(10);
    }

    static {
    }

    public final void A(int n2) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            this.bM = i2.H;
            this.bN = ((dE)i2).I;
            this.as = (byte)1;
            this.T = (short)0;
        } else {
            this.T = (short)0;
            this.as = (byte)3;
        }
        this.ap = (byte)6;
    }

    public final void a(int n2, short s2, short s3) {
        if (n2 == -2) {
            this.H = s2;
            ((dE)this).I = s3;
            this.as = (byte)2;
        } else {
            i i2 = dk.b(n2);
            if (i2 != null) {
                this.H = i2.H;
                ((dE)this).I = ((dE)i2).I;
                this.as = (byte)0;
                this.ap = (byte)6;
                this.T = (short)0;
            } else {
                this.as = (byte)4;
                this.H = s2;
                ((dE)this).I = s3;
                this.T = (short)100;
                this.ap = (byte)0;
            }
        }
        this.bM = s2;
        this.bN = s3;
    }

    @Override
    public final void paint(Graphics graphics) {
        graphics.drawImage(dk.var_javax_microedition_lcdui_Image_u, this.H, ((dE)this).I + 1, 33);
        if (this.i == 0) {
            j.dQ_a(this.S).n(graphics, this.H, ((dE)this).I + this.ar / 10 - this.T, 0, 33);
        } else {
            this.aG = (short)(j.b((short)this.S).av + 10);
            j.b(graphics, this.S, this.H, ((dE)this).I + this.ar / 10 - this.T, 33);
        }
        this.ar = (byte)(this.ar + this.W);
        if (v.h(this.ar) >= 10) {
            this.aq = (byte)(-this.aq);
        }
    }

    @Override
    public final void void_b() {
        switch (this.as) {
            case 0: 
            case 1: {
                this.H += (short)(this.bM - this.H >> 2);
                ((dE)this).I += (short)(this.bN - ((dE)this).I >> 2);
                if (this.ap >= -6) {
                    this.T = (short)(this.T + this.ap);
                    this.ap = (byte)(this.ap - 1);
                }
                if ((v.h(this.H - this.bM) < 4 || v.h(((dE)this).I - this.bN) < 4) && this.T <= 1) {
                    this.H = this.bM;
                    ((dE)this).I = this.bN;
                    this.T = (short)0;
                    this.ap = (byte)0;
                    if (this.as == 1) {
                        dk.a(this);
                    }
                    this.as = (byte)2;
                    return;
                }
            }
            default: {
                return;
            }
            case 3: {
                this.T = (short)(this.T + 3);
                if (this.T <= 50) break;
                dk.a(this);
                return;
            }
            case 4: {
                if (this.T > 0) {
                    this.T = (short)(this.T - this.ap);
                    this.ap = (byte)(this.ap + 1);
                    return;
                }
                this.T = (short)0;
                this.as = (byte)2;
            }
        }
    }

}

