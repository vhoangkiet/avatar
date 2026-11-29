package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class dn
extends es {
    public short V;
    public short aD;
    public boolean aB = false;
    public byte aq;
    public dn() {
    }

    public dn(int n2, int n3, int n4, int n5, short s2) {
        this.fc = (byte)n2;
        this.H = n3;
        this.I = n4;
        this.V = (short)n5;
        this.aD = s2;
    }

    static {
    }

    @Override
    public final void void_b() {
    }

    @Override
    public final void paint(Graphics graphics) {
        _do do_ = this.aB ? dk.do_a(this.aD) : j.do_a((int)this.aD);
        if (!this.aB && dk.dR != 68 && dk.dR != 69 && dk.dR != 70 && dk.dR != 110) {
            da da2 = j.var_da_arr_a[do_.aj];
            if ((this.H + do_.ae + da2.au) * dE.D >= f.a().r && (this.H + do_.ae - da2.au) * dE.D <= f.a().r + fd.var_int_C && (this.I + da2.av) * dE.D >= f.a().s && (this.I + do_.af - da2.av) * dE.D <= f.a().s + fd.aF) {
                int n2 = (this.H + do_.ae) * dE.D;
                int n3 = (this.I + do_.af) * dE.D;
                byte by2 = this.aq;
                int n4 = n3;
                int n5 = n2;
                n2 = da2.ax * g.D;
                n3 = da2.ay * g.D;
                int n6 = da2.au * g.D;
                int n7 = da2.av * g.D;
                graphics.drawRegion(j.b((int)da2.aw).b, n2, n3, n6, n7, (int)by2, n5, n4, 0);
            }
            return;
        }
        int n8 = (this.H + do_.ae) * dE.D;
        int n9 = (this.I + do_.af) * dE.D;
        cZ cZ2 = j.b(do_.aj);
        if (n8 + cZ2.au >= f.a().r && n8 <= f.a().r + fd.var_int_C && n9 + cZ2.av >= f.a().s && n9 <= f.a().s + fd.aF && cZ2.aD != -1) {
            graphics.drawRegion(cZ2.b, 0, 0, (int)cZ2.au, (int)cZ2.av, (int)this.aq, n8, n9, 0);
        }
    }
}

