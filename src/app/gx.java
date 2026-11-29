package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gx {
    static {
    }

    public static int R(int n2) {
        switch (n2) {
            case 50: 
            case 56: {
                return 7;
            }
            case 51: 
            case 54: 
            case 58: {
                return 30;
            }
            case 52: {
                return 20;
            }
            case 53: 
            case 59: {
                return 15;
            }
            case 55: 
            case 60: 
            case 61: {
                return 10;
            }
        }
        return -1;
    }

    public static String b(int n2, int n3) {
        int n4;
        if ((n4 = gx.R(n2)) == -1) {
            return null;
        }
        int n5 = n4 * 24 * 60 - n3;
        if (n5 > 1440) {
            return "-" + (n5 / 1440 + 1) + " ngay";
        }
        int n6 = n5;
        return "-" + n5 / 60 + ":" + (n6 - n6 / 60 * 60);
    }
}

