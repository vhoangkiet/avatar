package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class dh {
    byte[] t;
    byte[] r;
    int[] k;
    int ai;
    byte[] s;
    int[] l;
    int aj;

    public dh(i i2, int n2, int n3) {
        this.ai = n2;
        this.aj = n3;
        this.k = new int[3];
        this.l = new int[3];
        this.r = new byte[3];
        this.s = new byte[3];
        this.t = new byte[3];
        for (int i3 = 0; i3 < 3; ++i3) {
            this.r[i3] = (byte)v.g(8);
            int n4 = i3;
            this.l[n4] = -n4 * 20;
            this.s[i3] = (byte)(v.g(2) == 0 ? 1 : -1);
            this.t[i3] = 6;
        }
    }

    static {
    }

}

