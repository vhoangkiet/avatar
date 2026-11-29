package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gG {
    private final String[] ag;
    private final int li;
    private final int lj;

    private gG(int n2, int n3, String[] stringArray) {
        this.li = n2;
        this.lj = n3;
        this.ag = stringArray;
    }

    static {
    }

    public void bA(int n2) {
        if (n2 >= 0 && n2 < this.ag.length) {
            gH.r(this.li, this.lj, n2);
        }
    }

    public int v(String string) {
        String string2 = string.toLowerCase().trim();
        for (int i2 = 0; i2 < this.ag.length; ++i2) {
            if (this.ag[i2] == null || !this.ag[i2].toLowerCase().trim().startsWith(string2)) continue;
            return i2;
        }
        return -1;
    }

    public int s() {
        return this.ag.length;
    }

    public static gG a() {
        int n2 = gH.s();
        String[] stringArray = new String[n2];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3++;
            stringArray[n4] = gH.m(n4);
        }
        return new gG(gH.ac(), gH.ad(), stringArray);
    }

}

