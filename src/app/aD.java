package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class aD
extends n {
    private byte av;
    public short V;
    public byte at;
    public int cl;
    public short ae;
    public short af;

    public aD() {
        aD aD2 = this;
        int n2 = 0;
        aD2.af = (short)n2;
        aD2.ae = (short)n2;
        this.bi = (byte)6;
        this.av = (byte)0;
    }

    static {
    }

    private void bc() {
        switch (this.at) {
            case 0: {
                dk.Y.removeElement(this);
                return;
            }
            case 1: {
                dk.X.removeElement(this);
                return;
            }
            case 2: {
                dk.ac.removeElement(this);
                return;
            }
            case 3: {
                dk.ad.removeElement(this);
            }
        }
    }

    @Override
    public final void void_b() {
        aB aB2;
        if ((aB2 = j.aB_a(this.V)) != null) {
            this.av = (byte)(this.av + 1);
            if (this.av < aB2.f_g.length) {
                return;
            }
        }
        this.bc();
    }

    @Override
    public final void paint(Graphics graphics) {
        aB aB2;
        if ((fd.ii <= 0 || fd.var_dF_e != dm.a()) && (aB2 = j.aB_a(this.V)) != null) {
            if (this.at == 0) {
                i i2 = dk.b(this.cl);
                if (i2 == null) {
                    this.bc();
                    return;
                }
                this.H = i2.H + this.ae;
                ((dE)this).I = ((dE)i2).I + this.af;
            }
            aB2.a(graphics, this.H, ((dE)this).I, this.av);
        }
    }
}

