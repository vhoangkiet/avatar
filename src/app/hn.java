package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hn {
    private static final int[] ai;

    static {
        int[] nArray = new int[2];
        nArray[0] = -1;
        nArray[1] = -1;
        ai = nArray;
    }

    static int a(short[][] sArray, int n2, int n3, int n4, int n5, int n6) {
        int n7 = sArray[n2][n3];
        int n8 = sArray[n4][n5];
        if (n7 >= 0 && n8 >= 0 && n7 != n8) {
            int n9;
            int n10;
            int n11;
            int n12;
            short[][] sArray2 = new short[8][8];
            for (n12 = 0; n12 < 8; ++n12) {
                for (n11 = 0; n11 < 8; ++n11) {
                    sArray2[n12][n11] = sArray[n12][n11];
                }
            }
            sArray2[n2][n3] = (short)n8;
            sArray2[n4][n5] = (short)n7;
            n12 = hn.c(sArray2, n2, n3);
            n11 = hn.c(sArray2, n4, n5);
            if (n12 < 3 && n11 < 3) {
                return -1;
            }
            int n13 = n12 > n11 ? n12 : n11;
            int n14 = hn.boolean_a(sArray2, n2, n3) || hn.boolean_a(sArray2, n4, n5) ? 1 : 0;
            int n15 = 0;
            int n16 = 0;
            boolean[][] blArray = new boolean[8][8];
            while (n15 < 10) {
                for (n10 = 0; n10 < 8; ++n10) {
                    for (n9 = 0; n9 < 8; ++n9) {
                        blArray[n10][n9] = false;
                    }
                }
                if (!hn.boolean_a(sArray2, blArray)) break;
                ++n15;
                for (n10 = 0; n10 < 8; ++n10) {
                    for (n9 = 0; n9 < 8; ++n9) {
                        if (!blArray[n10][n9]) continue;
                        ++n16;
                    }
                }
                hn.void_a(sArray2, blArray);
            }
            n10 = n15 * 10000 + n16 * 100;
            if (n13 >= 5) {
                n10 += 5000;
            } else if (n13 == 4) {
                n10 += 2000;
            }
            if (n14 != 0) {
                n10 += 3000;
            }
            n9 = n12 >= 3 ? n8 : n7;
            return n10 + hn.l(n9, n6);
        }
        return -1;
    }

    static boolean a(Vector vector, int n2, int n3) {
        if (vector != null && vector.contains(hn.a(n2, n3))) {
            return true;
        }
        return false;
    }

    public static Integer a(int n2, int n3) {
        return new Integer(n2 < n3 ? (n2 << 6) + n3 : (n3 << 6) + n2);
    }

    static int c(short[][] sArray, int n2, int n3) {
        int n4;
        if (sArray[n2][n3] < 0) {
            return 0;
        }
        int n5 = hn.int_a(sArray, n2, n3);
        if (n5 > (n4 = hn.b(sArray, n2, n3))) {
            return n5;
        }
        return n4;
    }

    public static boolean e(int[] nArray) {
        if (nArray != null && nArray[0] != -1 && nArray[1] != -1) {
            return true;
        }
        return false;
    }

    static int int_a(short[][] sArray, int n2, int n3) {
        int n4;
        short s2 = sArray[n2][n3];
        int n5 = 1;
        for (n4 = n3 - 1; n4 >= 0 && sArray[n2][n4] == s2; --n4) {
            ++n5;
        }
        for (n4 = n3 + 1; n4 < 8 && sArray[n2][n4] == s2; ++n4) {
            ++n5;
        }
        return n5;
    }

    static int b(short[][] sArray, int n2, int n3) {
        int n4;
        short s2 = sArray[n2][n3];
        int n5 = 1;
        for (n4 = n2 - 1; n4 >= 0 && sArray[n4][n3] == s2; --n4) {
            ++n5;
        }
        for (n4 = n2 + 1; n4 < 8 && sArray[n4][n3] == s2; ++n4) {
            ++n5;
        }
        return n5;
    }

    static boolean boolean_a(short[][] sArray, boolean[][] blArray) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6 = 0;
        for (n5 = 0; n5 < 8; ++n5) {
            n4 = 0;
            while (n4 < 8) {
                for (n3 = n4 + 1; n3 < 8 && sArray[n5][n3] == sArray[n5][n4]; ++n3) {
                }
                if (sArray[n5][n4] >= 0 && n3 - n4 >= 3) {
                    for (n2 = n4; n2 < n3; ++n2) {
                        blArray[n5][n2] = true;
                    }
                    n6 = 1;
                }
                n4 = n3;
            }
        }
        for (n5 = 0; n5 < 8; ++n5) {
            n4 = 0;
            while (n4 < 8) {
                for (n3 = n4 + 1; n3 < 8 && sArray[n3][n5] == sArray[n4][n5]; ++n3) {
                }
                if (sArray[n4][n5] >= 0 && n3 - n4 >= 3) {
                    for (n2 = n4; n2 < n3; ++n2) {
                        blArray[n2][n5] = true;
                    }
                    n6 = 1;
                }
                n4 = n3;
            }
        }
        return n6 != 0;
    }

    static int l(int n2, int n3) {
        if (n3 >= 0 && n3 <= 5 && n2 == n3) {
            return 60;
        }
        if (n2 == 3) {
            return 50;
        }
        if (n2 == 4) {
            return 40;
        }
        if (n2 == 0) {
            return 30;
        }
        if (n2 == 1) {
            return 20;
        }
        if (n2 == 2) {
            return 10;
        }
        return 0;
    }

    public static int[] a(short[] sArray, int n2, Vector vector) {
        int n3;
        short[][] sArray2 = new short[8][8];
        for (n3 = 0; n3 < 64; ++n3) {
            sArray2[n3 >> 3][n3 & 7] = sArray[n3];
        }
        n3 = -1;
        int[] nArray = ai;
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 8; ++i3) {
                int n4;
                if (i3 < 7 && !hn.a(vector, (i2 << 3) + i3, (i2 << 3) + i3 + 1) && (n4 = hn.a(sArray2, i2, i3, i2, i3 + 1, n2)) > n3) {
                    n3 = n4;
                    int[] nArray2 = new int[2];
                    nArray2[0] = (i2 << 3) + i3;
                    nArray2[1] = (i2 << 3) + i3 + 1;
                    nArray = nArray2;
                }
                if (i2 >= 7 || hn.a(vector, (i2 << 3) + i3, (i2 + 1 << 3) + i3) || (n4 = hn.a(sArray2, i2, i3, i2 + 1, i3, n2)) <= n3) continue;
                n3 = n4;
                int[] nArray3 = new int[2];
                nArray3[0] = (i2 << 3) + i3;
                nArray3[1] = (i2 + 1 << 3) + i3;
                nArray = nArray3;
            }
        }
        return nArray;
    }

    static void void_a(short[][] sArray, boolean[][] blArray) {
        for (int i2 = 0; i2 < 8; ++i2) {
            int n2 = 7;
            for (int i3 = 7; i3 >= 0; --i3) {
                if (blArray[i3][i2]) continue;
                sArray[n2--][i2] = sArray[i3][i2];
            }
            while (n2 >= 0) {
                sArray[n2--][i2] = -1;
            }
        }
    }

    static boolean boolean_a(short[][] sArray, int n2, int n3) {
        if (sArray[n2][n3] >= 0 && hn.int_a(sArray, n2, n3) >= 3 && hn.b(sArray, n2, n3) >= 3) {
            return true;
        }
        return false;
    }
}

