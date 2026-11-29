package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class dZ
extends dE {
    public short aJ;
    public short aL;
    public boolean bb;
    public int gb = 0;
    public int aF;
    public short J;
    public boolean bc;
    public int gd;
    public int aC;
    public dY a;
    public int C;
    public byte bs = (byte)0;
    public short aK;
    public int gc;
    public int am;

    public dZ() {
    }

    public dZ(int n2, int n3) {
        this.H = n2;
        this.I = n3;
    }

    public dZ(int n2, int n3, int n4) {
        this.H = n2;
        this.I = n3;
        this.aK = (short)n2;
        this.aJ = (short)n3;
        this.J = (short)n4;
    }

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        ((di)this.a).paint(graphics);
    }

    @Override
    public final void void_b() {
        ((di)this.a).b();
    }

}

