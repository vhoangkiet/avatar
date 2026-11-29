package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class er
extends es {
    private int fg = 1;
    public String O;
    public int cI = 0;
    public int hd;
    public int he = 0;
    public String aa;
    public er() {
    }

    public er(String string, int n2) {
        this.O = string;
        this.hd = n2;
    }

    public er(int n2, int n3, String string) {
        this.H = n2;
        this.I = n3;
        this.O = string;
    }

    static {
    }

    public final void aK(int n2) {
        this.cI += this.fg;
        if (this.cI > this.hd - n2) {
            this.cI = -20;
        }
    }

}

