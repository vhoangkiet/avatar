package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class eq
extends es {
    private int hb = 0;
    private int hc = 0;
    public short aS;
    public int ha;
    public long i;
    public short aT;
    public byte[] A;
    public short al;
    public byte[] B;
    public short aR;

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        if (this.fc >= 0 || this.H * dE.D + this.hb / 2 >= f.a().r && this.H * dE.D - this.hb / 2 <= f.a().r + fd.var_int_C) {
            int n2;
            app.aG.b(graphics, this.al, this.H * dE.D, this.I * dE.D, 33);
            if (this.aT > 0 && this.A != null) {
                for (n2 = 0; n2 < this.A.length; ++n2) {
                    app.aG.b(graphics, this.aS, this.H * dE.D + this.A[n2], this.I * dE.D - (app.aG.b((short)this.al).av / 2 + 5) + this.B[n2], 3);
                }
            }
            n2 = app.aG.b((short)this.al).av + g.k;
            if (this.ha > 0) {
                n2 += g.m;
            }
            app.aG.b(graphics, this.aS, (this.H - 8) * dE.D, this.I * dE.D - n2, 3);
            fd.var_fc_b.a(graphics, "Lv" + this.aR, this.H * dE.D, this.I * dE.D - n2 - g.k / 2, 0);
            if (this.ha > 0) {
                int n3 = this.ha / 3600;
                int n4 = (this.ha - n3 * 3600) / 60;
                int n5 = this.ha - n3 * 3600 - n4 * 60;
                fd.var_fc_g.a(graphics, n3 + ":" + n4 + ":" + n5, (this.H + 3) * dE.D, this.I * dE.D - n2 + fd.var_fc_b.f() / 2 + 2 * dE.D, 2);
            }
        }
    }

    @Override
    public final void void_b() {
        if (System.currentTimeMillis() - this.i >= 1000L) {
            Object object;
            if (this.ha > 0) {
                this.ha -= 1;
                if (this.ha == 0) {
                    object = aK.a();
                    ((cV)object).o((byte)83);
                    ((cV)object).cd();
                }
            }
            this.i = System.currentTimeMillis();
            object = app.aG.b(this.al);
            if (((cZ)object).au > 0 && this.hb == 0) {
                this.hb = ((cZ)object).au / 3 << 1;
                this.hc = ((cZ)object).av / 2;
                eq eq2 = this;
                if (this.aT > 0) {
                    int n2 = v.g(3) + 3;
                    this.A = new byte[n2];
                    this.B = new byte[n2];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        eq2.A[i2] = (byte)(v.g(eq2.hb - 10) - (eq2.hb - 10) / 2);
                        eq2.B[i2] = (byte)(v.g(eq2.hc - 10) - (eq2.hc - 10) / 2);
                    }
                }
            }
        }
    }

}

