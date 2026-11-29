package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class gJ
implements Runnable {
    private static int[][][][] a;
    public static volatile boolean cfr_renamed_0;
    private static int[] aa;
    static {
        int[] nArray = new int[4];
        nArray[0] = 1;
        nArray[1] = 2;
        nArray[2] = 3;
        nArray[3] = 4;
        aa = nArray;
        a = new int[4][][][];
    }

    static int[] c(int n2) {
        int n3 = n2 >>> 24;
        int n4 = n2 >> 16 & 255;
        int n5 = n2 >> 8 & 255;
        int n6 = n2 & 255;
        if (n3 == 0) {
            n4 = 255;
            n5 = 255;
            n6 = 255;
        }
        int[] nArray = new int[4];
        nArray[0] = n3;
        nArray[1] = n4;
        nArray[2] = n5;
        nArray[3] = n6;
        return nArray;
    }

    public static synchronized boolean A() {
        if (a[0] != null && a[1] != null && a[2] != null && a[3] != null) {
            return true;
        }
        return false;
    }

    static int[][][][] a(InputStream inputStream) throws Exception {
        try (DataInputStream dataInputStream = new DataInputStream(inputStream);){
            int[][][][] nArrayArray = new int[4][][][];
            for (int i2 = 0; i2 < nArrayArray.length; ++i2) {
                short s2 = dataInputStream.readShort();
                nArrayArray[i2] = new int[s2][][];
                for (int i3 = 0; i3 < s2; ++i3) {
                    byte[] byArray = new byte[dataInputStream.readShort()];
                    dataInputStream.readFully(byArray);
                    Image image = v.javax_microedition_lcdui_Image_a(byArray);
                    nArrayArray[i2][i3] = image == null ? null : gJ.a(image);
                }
            }
            int[][][][] nArrayArray2 = nArrayArray;
            return nArrayArray2;
        }
    }

    public static int a(int[][] nArray) {
        int n2;
        int[][][][] nArray2 = gJ.a();
        float[] fArray = new float[4];
        for (n2 = 0; n2 < 4; ++n2) {
            fArray[n2] = gJ.a(nArray, nArray2[n2]);
            if (!(fArray[n2] >= 97.0f)) continue;
            return n2;
        }
        n2 = 0;
        float f2 = fArray[0];
        for (int i2 = 1; i2 < fArray.length; ++i2) {
            if (!(f2 < fArray[i2])) continue;
            f2 = fArray[i2];
            n2 = i2;
        }
        return n2;
    }

    @Override
    public final void run() {
        try {
            gJ.a(gJ.a(gJ.class.getResourceAsStream("/arrows.bin")));
        }
        catch (Throwable throwable) {
            fr.a("n\u1ea1p m\u1eabu m\u0169i t\u00ean", throwable);
        }
        finally {
            cfr_renamed_0 = false;
        }
        int[][][][] nArray = gJ.a();
        if (gJ.A()) {
            fr.B("FISH n\u1ea1p m\u1eabu m\u0169i t\u00ean trong jar: " + nArray[0].length + "/" + nArray[1].length + "/" + nArray[2].length + "/" + nArray[3].length);
            fv.a.eu();
            return;
        }
        fL.K("Thi\u1ebfu d\u1eef li\u1ec7u m\u0169i t\u00ean trong jar!");
    }

    public static int b(int[][] nArray) {
        return aa[gJ.a(nArray)];
    }

    public static float a(int[][] nArray, int[][][] nArray2) {
        float f2 = 0.0f;
        if (nArray == null || nArray2 == null) {
            return 0.0f;
        }
        for (int i2 = 0; i2 < nArray2.length; ++i2) {
            float f3;
            int[][] nArray3 = nArray2[i2];
            if (nArray3 == null || nArray3.length != nArray.length) continue;
            float f4 = 0.0f;
            float f5 = 0.0f;
            for (int i3 = 0; i3 < nArray.length; ++i3) {
                if (nArray3[i3] == null || nArray3[i3].length != nArray[i3].length) {
                    f4 = 0.0f;
                    f5 = 0.0f;
                    break;
                }
                for (int i4 = 0; i4 < nArray[i3].length; ++i4) {
                    int[] nArray4;
                    int[] nArray5 = gJ.c(nArray[i3][i4]);
                    if (nArray5[1] == (nArray4 = gJ.c(nArray3[i3][i4]))[1] && nArray5[2] == nArray4[2] && nArray5[3] == nArray4[3]) {
                        f4 += 1.0f;
                    }
                    f5 += 1.0f;
                }
            }
            float f6 = f3 = f5 > 0.0f ? f4 / f5 * 100.0f : 0.0f;
            if (f6 > f2) {
                f2 = f3;
            }
            if (!(f2 >= 97.0f)) continue;
            return f2;
        }
        return f2;
    }

    public static void ht() {
        Class<gJ> clazz = gJ.class;
        synchronized (gJ.class) {
            if (cfr_renamed_0 || gJ.A()) {
                // ** MonitorExit[var0] (shouldn't be in output)
                return;
            }
            cfr_renamed_0 = true;
            // ** MonitorExit[var0] (shouldn't be in output)
            new Thread(new gJ()).start();
            return;
        }
    }

    public static synchronized void a(int[][][][] nArray) {
        a = nArray;
    }

    public static synchronized void dR() {
        a = new int[4][][][];
    }

    public static synchronized int[][][][] a() {
        return a;
    }

    public static int[][] a(Image image) {
        int n2 = image.getWidth();
        int n3 = image.getHeight();
        if (n2 > 0 && n3 > 0) {
            int n4;
            int n5;
            int[] nArray = new int[n2 * n3];
            image.getRGB(nArray, 0, n2, 0, 0, n2, n3);
            int[] nArray2 = new int[256];
            int n6 = n3 / 16 * n2 - n2;
            int n7 = n3 % 16;
            int n8 = n2 / 16;
            int n9 = n2 % 16;
            int n10 = 0;
            int n11 = 0;
            int n12 = 0;
            for (int i2 = 0; i2 < 16; ++i2) {
                n5 = 0;
                for (n4 = 0; n4 < 16; ++n4) {
                    nArray2[n10++] = nArray[n11 < nArray.length ? n11 : nArray.length - 1];
                    n11 += n8;
                    if ((n5 += n9) < 16) continue;
                    n5 -= 16;
                    ++n11;
                }
                n11 += n6;
                if ((n12 += n7) < 16) continue;
                n12 -= 16;
                n11 += n2;
            }
            Image image2 = Image.createRGBImage((int[])nArray2, (int)16, (int)16, (boolean)true);
            n5 = image2.getWidth();
            n4 = image2.getHeight();
            int[] nArray3 = new int[n5 * n4];
            image2.getRGB(nArray3, 0, n5, 0, 0, n5, n4);
            int[][] nArray4 = new int[n4][n5];
            for (int i3 = 0; i3 < n4; ++i3) {
                for (int i4 = 0; i4 < n5; ++i4) {
                    nArray4[i3][i4] = nArray3[n5 * i3 + i4];
                }
            }
            return nArray4;
        }
        return null;
    }
}

