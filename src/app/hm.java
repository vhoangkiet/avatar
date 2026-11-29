package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hm {
    private static int md;
    private static byte cb;
    static {
        md = -1;
        cb = (byte)-1;
    }

    public static void bL(int n2) {
        if (n2 > 0 && (md < 0 || md >= n2)) {
            md = n2 - 1;
        }
    }

    public static void t(byte by2) {
        if (cb != by2) {
            cb = by2;
        }
    }

}

