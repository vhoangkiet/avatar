package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class y {
    static {
    }

    public static byte a(byte[] byArray) {
        int n2;
        int n3;
        if (byArray.length == 1) {
            return 0;
        }
        if (byArray.length == 2 && byArray[0] / 4 == byArray[1] / 4) {
            return 2;
        }
        if (byArray.length == 3 && byArray[0] / 4 == byArray[1] / 4 && byArray[1] / 4 == byArray[2] / 4) {
            return 3;
        }
        byte[] byArray2 = byArray;
        if (byArray.length != 6) {
            n3 = 0;
        } else {
            n2 = 1;
            while (true) {
                if (n2 >= byArray2.length) {
                    n3 = 1;
                    break;
                }
                if (n2 % 2 == 1 && byArray2[n2 - 1] / 4 != byArray2[n2] / 4) {
                    n3 = 0;
                    break;
                }
                if (n2 % 2 == 0 && byArray2[n2 - 1] / 4 != byArray2[n2] / 4 - 1) {
                    n3 = 0;
                    break;
                }
                ++n2;
            }
        }
        if (n3 != 0) {
            return 4;
        }
        byArray2 = byArray;
        if (byArray.length != 8) {
            n3 = 0;
        } else {
            n2 = 1;
            while (true) {
                if (n2 >= byArray2.length) {
                    n3 = 1;
                    break;
                }
                if (n2 % 2 == 1 && byArray2[n2 - 1] / 4 != byArray2[n2] / 4) {
                    n3 = 0;
                    break;
                }
                if (n2 % 2 == 0 && byArray2[n2 - 1] / 4 != byArray2[n2] / 4 - 1) {
                    n3 = 0;
                    break;
                }
                ++n2;
            }
        }
        if (n3 != 0) {
            return 5;
        }
        if (byArray.length == 4 && byArray[0] / 4 == byArray[1] / 4 && byArray[1] / 4 == byArray[2] / 4 && byArray[2] / 4 == byArray[3] / 4) {
            return 6;
        }
        byArray2 = byArray;
        if (byArray.length < 3) {
            n3 = 0;
        } else {
            for (n2 = 1; n2 < byArray2.length; ++n2) {
                if (byArray2[n2 - 1] / 4 == byArray2[n2] / 4 - 1) continue;
                return -1;
            }
            n3 = byArray2[byArray2.length - 1] / 4 != 12 ? 1 : 0;
        }
        return (byte)(n3 != 0 ? 1 : -1);
    }

    public static void i(byte[] byArray) {
        for (int i2 = 0; i2 < byArray.length - 1; ++i2) {
            for (int i3 = i2 + 1; i3 < byArray.length; ++i3) {
                if (byArray[i2] <= byArray[i3]) continue;
                byte by2 = byArray[i2];
                byArray[i2] = byArray[i3];
                byArray[i3] = by2;
            }
        }
    }

}

