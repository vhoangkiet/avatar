package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.InputStream;

public final class fo {
    private static int[][] k;
    private static int ix;
    private static int iy;
    private static int[][] l;
    private static int iw;
    private static int hf;
    private static boolean bS;
    private static int bM;
    private static int iu;
    private static int[] B;
    private static int gi;
    private static int iv;
    static {
    }

    static boolean[][] boolean_arr_arr_a(boolean[][] blArray, int n2, int n3, int n4) {
        boolean[][] blArray2 = new boolean[n3][n2];
        boolean[][] blArray3 = new boolean[n3][n2];
        int[] nArray = new int[n2 * n3];
        int[] nArray2 = new int[n2 * n3];
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                int n5;
                if (!blArray[i2][i3] || blArray2[i2][i3]) continue;
                int n6 = 0;
                int n7 = 0;
                ++n6;
                nArray[0] = i2 * n2 + i3;
                blArray2[i2][i3] = true;
                while (n6 > 0) {
                    n5 = nArray[--n6];
                    nArray2[n7++] = n5;
                    int n8 = n5 / n2;
                    int n9 = n5 % n2;
                    for (int i4 = -1; i4 <= 1; ++i4) {
                        for (int i5 = -1; i5 <= 1; ++i5) {
                            int n10 = n8 + i4;
                            int n11 = n9 + i5;
                            if (n10 < 0 || n10 >= n3 || n11 < 0 || n11 >= n2 || !blArray[n10][n11] || blArray2[n10][n11]) continue;
                            blArray2[n10][n11] = true;
                            nArray[n6++] = n10 * n2 + n11;
                        }
                    }
                }
                if (n7 < n4) continue;
                for (n5 = 0; n5 < n7; ++n5) {
                    blArray3[nArray2[n5] / n2][nArray2[n5] % n2] = true;
                }
            }
        }
        return blArray3;
    }

    static boolean[][] boolean_arr_arr_a(int[] nArray, int n2, int n3) {
        boolean[][] blArray = new boolean[n3][n2];
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                int n4 = nArray[i2 * n2 + i3];
                blArray[i2][i3] = n4 >>> 24 != 0 && ((n4 >> 16 & 255) <= 127 || (n4 >> 8 & 255) <= 127 || (n4 & 255) <= 127) ? true : false;
            }
        }
        return blArray;
    }

    static int a(boolean bl2, int n2) {
        if (n2 < iy) {
            n2 = iy;
        } else if (n2 > 255 - iy) {
            n2 = 255 - iy;
        }
        if (bl2) {
            return B[n2];
        }
        return B[255 - n2];
    }

    static int int_a(boolean[][] blArray, int n2) {
        int n3 = -2147483648;
        int n4 = 0;
        for (int i2 = -1; i2 <= 1; ++i2) {
            int n5 = bM + iv + i2;
            for (int i3 = 0; i3 < 10; ++i3) {
                int n6 = 0;
                for (int i4 = 0; i4 < gi; ++i4) {
                    for (int i5 = 0; i5 < iw; ++i5) {
                        n6 += fo.a(fo.boolean_a(blArray, n2, i4, n5 + i5), l[i3][i4 * iw + i5]);
                    }
                }
                if (n6 <= n3) continue;
                n3 = n6;
                n4 = i3;
            }
        }
        return n4;
    }

    static boolean boolean_a(boolean[][] blArray, int n2, int n3, int n4) {
        if (n4 >= 0 && n4 < n2 && blArray[n3][n4]) {
            return true;
        }
        return false;
    }

    public static boolean A() {
        return fo.z();
    }

    static String java_lang_String_a(boolean[][] blArray, int n2) {
        int n3 = 2 * iu + hf;
        int n4 = -2147483648;
        String string = null;
        for (int i2 = 0; i2 < 10; ++i2) {
            for (int i3 = 0; i3 < 10; ++i3) {
                for (int i4 = 0; i4 < 10; ++i4) {
                    int[][] nArrayArray = new int[3][];
                    nArrayArray[0] = k[i2];
                    nArrayArray[1] = k[i3];
                    nArrayArray[2] = k[i4];
                    int[][] nArrayArray2 = nArrayArray;
                    int n5 = 0;
                    for (int i5 = 0; i5 < gi; ++i5) {
                        for (int i6 = 0; i6 < n3; ++i6) {
                            int n6 = 255;
                            for (int i7 = 0; i7 < 3; ++i7) {
                                int n7 = i6 - i7 * iu;
                                if (n7 < 0 || n7 >= hf) continue;
                                n6 = n6 * (255 - nArrayArray2[i7][i5 * hf + n7]) / 255;
                            }
                            n5 += fo.a(fo.boolean_a(blArray, n2, i5, bM + i6), 255 - n6);
                        }
                    }
                    if (n5 <= n4) continue;
                    n4 = n5;
                    string = "" + i2 + i3 + i4;
                }
            }
        }
        return string;
    }

    private static int[][] a(DataInputStream dataInputStream, int n2) throws Exception {
        int[][] nArrayArray = new int[10][];
        for (int i2 = 0; i2 < 10; ++i2) {
            int n3 = dataInputStream.readByte() != 0 ? 1 : 0;
            int[] nArray = new int[gi * n2];
            for (int i3 = 0; i3 < nArray.length; ++i3) {
                nArray[i3] = dataInputStream.readUnsignedByte();
            }
            nArrayArray[i2] = (int[])(n3 != 0 ? nArray : null);
        }
        return nArrayArray;
    }

    static synchronized boolean z() {
        if (!bS) {
            bS = true;
            try {
                InputStream inputStream = fo.class.getResourceAsStream("/captcha.bin");
                if (inputStream == null) {
                    return false;
                }
                try (DataInputStream dataInputStream = new DataInputStream(inputStream);){
                    bM = dataInputStream.readByte();
                    iu = dataInputStream.readByte();
                    hf = dataInputStream.readByte();
                    iv = dataInputStream.readByte();
                    iw = dataInputStream.readByte();
                    gi = dataInputStream.readByte();
                    ix = dataInputStream.readByte();
                    iy = dataInputStream.readByte();
                    B = new int[256];
                    for (int i2 = 0; i2 < 256; ++i2) {
                        fo.B[i2] = dataInputStream.readInt();
                    }
                    k = fo.a(dataInputStream, hf);
                    l = fo.a(dataInputStream, iw);
                }
            }
            catch (Throwable throwable) {
                k = null;
                fr.a("n\u1ea1p captcha.bin", throwable);
            }
            if (!(k == null || fo.a(k) && fo.a(l))) {
                fr.B("captcha.bin thi\u1ebfu m\u1eabu, \u0111\u1ec3 ng\u01b0\u1eddi ch\u01a1i t\u1ef1 nh\u1eadp");
                k = null;
            }
        }
        if (k != null) {
            return true;
        }
        return false;
    }

    public static String java_lang_String_a(int[] nArray, int n2, int n3) {
        if (!fo.z() || n3 < gi) {
            return null;
        }
        boolean[][] blArray = fo.boolean_arr_arr_a(fo.boolean_arr_arr_a(nArray, n2, n3), n2, n3, ix);
        return fo.java_lang_String_a(blArray, n2) + fo.int_a(blArray, n2);
    }

    private static boolean a(int[][] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != null) continue;
            return false;
        }
        return true;
    }
}

