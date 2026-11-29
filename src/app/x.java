package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class x {
    public int c;
    public int[] f;
    public byte Y;
    public int t;
    public int u;
    public int be;
    public boolean E;
    public boolean z;
    public int H;
    public int bc;
    public byte Z;
    public int I;
    public int bd;
    public x(byte by2, boolean bl2) {
        this(by2);
        if (bl2) {
            int[] nArray = new int[13];
            nArray[0] = 11;
            nArray[1] = 12;
            nArray[2] = 0;
            nArray[3] = 1;
            nArray[4] = 2;
            nArray[5] = 3;
            nArray[6] = 4;
            nArray[7] = 5;
            nArray[8] = 6;
            nArray[9] = 7;
            nArray[10] = 8;
            nArray[11] = 9;
            nArray[12] = 10;
            this.f = nArray;
        }
    }

    public x(byte by2) {
        this.Z = by2;
        this.Y = (byte)0;
        this.bc = this.Z % 4;
        this.bd = this.Z / 4;
        this.be = this.bc < 2 ? 0 : 1;
        int[] nArray = new int[13];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        nArray[3] = 3;
        nArray[4] = 4;
        nArray[5] = 5;
        nArray[6] = 6;
        nArray[7] = 7;
        nArray[8] = 8;
        nArray[9] = 9;
        nArray[10] = 10;
        nArray[11] = 11;
        nArray[12] = 12;
        this.f = nArray;
    }

    static {
    }

    public final void a(Graphics graphics, boolean bl2) {
        fd.var_dq_a.a(graphics, this, bl2);
    }

    public final int c() {
        if (this.H == this.t && this.I == this.u) {
            return -1;
        }
        if (Math.abs((this.t - this.H) / 2) <= 1 && Math.abs((this.u - this.I) / 2) <= 1) {
            this.H = this.t;
            this.I = this.u;
            return 0;
        }
        if (this.H != this.t) {
            this.H += (this.t - this.H) / 2;
        }
        if (this.I != this.u) {
            this.I += (this.u - this.I) / 2;
        }
        if (v.a(this.H, this.I, this.t, this.u) <= this.c / 5) {
            return 2;
        }
        return 1;
    }

    public final void i(Graphics graphics) {
        fd.var_dq_a.b(graphics, this);
    }

    public final void j(Graphics graphics) {
        fd.var_dq_a.c(graphics, this);
    }

    public final void h(Graphics graphics) {
        fd.var_dq_a.a(graphics, this);
    }
}

