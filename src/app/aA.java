package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public abstract class aA {
    public short U;
    public boolean V = false;

    public aA() {
        this.U = (short)-1;
    }

    static {
    }

    public abstract void j();

    public final void bb() {
        fd.aG.addElement(this);
    }

    public abstract void paint(Graphics var1);

    public void i() {
        fd.aG.removeElement(this);
    }
}

