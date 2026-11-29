package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class fq {
    private static long I;
    private static int iB;
    private static volatile boolean bU;
    private static int iz;
    private static boolean bV;
    private static long H;
    private static volatile i m;
    private static int iA;
    private static int[] C;
    static {
        iz = -1;
        I = 30000L;
        int[] nArray = new int[50];
        nArray[0] = 45;
        nArray[1] = 50;
        nArray[2] = 55;
        nArray[3] = 60;
        nArray[4] = 65;
        nArray[5] = 70;
        nArray[6] = 75;
        nArray[7] = 80;
        nArray[8] = 85;
        nArray[9] = 95;
        nArray[10] = 105;
        nArray[11] = 115;
        nArray[12] = 125;
        nArray[13] = 135;
        nArray[14] = 145;
        nArray[15] = 155;
        nArray[16] = 165;
        nArray[17] = 175;
        nArray[18] = 185;
        nArray[19] = 200;
        nArray[20] = 215;
        nArray[21] = 230;
        nArray[22] = 245;
        nArray[23] = 260;
        nArray[24] = 275;
        nArray[25] = 290;
        nArray[26] = 305;
        nArray[27] = 320;
        nArray[28] = 335;
        nArray[29] = 355;
        nArray[30] = 375;
        nArray[31] = 395;
        nArray[32] = 415;
        nArray[33] = 435;
        nArray[34] = 455;
        nArray[35] = 475;
        nArray[36] = 495;
        nArray[37] = 515;
        nArray[38] = 535;
        nArray[39] = 560;
        nArray[40] = 585;
        nArray[41] = 610;
        nArray[42] = 635;
        nArray[43] = 660;
        nArray[44] = 690;
        nArray[45] = 720;
        nArray[46] = 750;
        nArray[47] = 780;
        nArray[48] = 810;
        nArray[49] = 840;
        C = nArray;
        iA = -1;
        iB = -1;
    }

    public static synchronized boolean a(byte by2, byte by3, String string) {
        if (by2 == 0 && bU && System.currentTimeMillis() - H < 15000L) {
            bU = false;
            int n2 = fq.f(string);
            iz = n2 > 0 ? n2 - 1 : -2;
            fr.B("R\u01af\u01a0NG c\u1ea5p r\u01b0\u01a1ng \u0111\u1ed3 = " + iz + " (" + fq.k(iz) + " \u00f4) t\u1eeb c\u00e2u: " + string);
            return true;
        }
        if (by2 == 0 && by3 != 0) {
            iz = -1;
        }
        return false;
    }

    public static short[] a(short[] sArray, int[] nArray, short s2, int n2) {
        int n3 = 0;
        short[] sArray2 = new short[sArray.length + 1];
        for (int i2 = 0; i2 < sArray.length; ++i2) {
            sArray2[i2] = sArray[i2];
            if (nArray[i2] != n2) continue;
            sArray2[i2] = s2;
            n3 = 1;
        }
        if (n3 != 0) {
            short[] sArray3 = new short[sArray.length];
            System.arraycopy(sArray2, 0, sArray3, 0, sArray.length);
            return sArray3;
        }
        sArray2[sArray.length] = s2;
        return sArray2;
    }

    public static int l(int n2) {
        if (n2 > 0 && n2 <= C.length) {
            return C[n2 - 1];
        }
        return -1;
    }

    public static boolean B() {
        return bV;
    }

    public static void m(short s2) {
        try {
            Object object;
            dQ dQ2 = j.dQ_a(s2);
            i i2 = GameMidlet.l;
            iA = eb.f_fd;
            iB = eb.dO;
            if (dQ2 == null || dQ2 instanceof dS || i2 == null || i2.var_java_util_Vector_b == null) {
                m = null;
                return;
            }
            short[] sArray = new short[i2.var_java_util_Vector_b.size()];
            int[] nArray = new int[sArray.length];
            for (int i3 = 0; i3 < sArray.length; ++i3) {
                sArray[i3] = ((el)i2.var_java_util_Vector_b.elementAt((int)i3)).P;
                object = j.dQ_a(sArray[i3]);
                nArray[i3] = object == null ? -1 : ((dQ)object).bk;
            }
            short[] sArray2 = fq.a(sArray, nArray, dQ2.aH, dQ2.bk);
            object = new i();
            ((n)new i()).N = (byte)0;
            ((i)object).var_java_util_Vector_b = new Vector();
            for (int i4 = 0; i4 < sArray2.length; ++i4) {
                el el2 = new el();
                new el().P = sArray2[i4];
                ((i)object).a(el2);
            }
            if (sArray2.length > sArray.length) {
                ((i)object).v();
            }
            m = (i)object;
            return;
        }
        catch (Throwable throwable) {
            m = null;
            return;
        }
    }

    public static void a(Graphics graphics, String[] stringArray, int n2, int n3, int n4, int n5) {
        bV = false;
        try {
            if (stringArray != null && n2 >= 0 && n2 < stringArray.length) {
                int n6;
                int n7 = fq.a(stringArray, et.cv) && fq.a(stringArray, et.dh) ? 1 : 0;
                String string = stringArray[n2];
                if (n7 != 0 && et.dh.equals(string)) {
                    n6 = fq.l(bb.bb_a().int_h());
                } else {
                    if (!(n7 != 0 && et.cv.equals(string) || et.dh.equals(string) && fq.a(stringArray, et.am))) {
                        return;
                    }
                    fq.fa();
                    n6 = fq.k(iz);
                }
                int n8 = dM.a().I + eb.gf - graphics.getTranslateY();
                int n9 = fq.a(dM.a().I + eb.gf, graphics.getTranslateY(), fd.d.f(), 4 * g.D, n5);
                fd.d.a(graphics, fq.a(n3, n6), n4, n9, 2);
                i i2 = m;
                bV = i2 != null && iA == n2 && iB == eb.dO && eb.dO < n3 ? true : false;
                if ((int)(bV ? 1 : 0) != 0) {
                    i2.a(graphics, (n4 << 1) - 22 * g.D, n8 - 8 * g.D, false);
                }
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public static int k(int n2) {
        if (n2 > 0 && n2 <= 20) {
            return 35 + 5 * n2;
        }
        return -1;
    }

    public static synchronized void eZ() {
        iz = -1;
        bU = false;
        H = 0L;
    }

    public static String a(int n2, int n3) {
        return "S\u1ed1 \u00f4: " + n2 + (n3 > 0 ? "/".concat(String.valueOf(n3)) : "");
    }

    static boolean a(String[] stringArray, String string) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (string == null || !string.equals(stringArray[i2])) continue;
            return true;
        }
        return false;
    }

    public static int a(int n2, int n3, int n4, int n5, int n6) {
        return Math.max(n6, n2 - n3 - n4 - n5);
    }

    public static int f(String string) {
        int n2;
        if (string == null) {
            return -1;
        }
        int n3 = string.indexOf("r\u01b0\u01a1ng c\u1ea5p ");
        if (n3 < 0) {
            return -1;
        }
        for (n2 = n3 += 10; n2 < string.length() && Character.isDigit(string.charAt(n2)); ++n2) {
        }
        try {
            if (n2 > n3) {
                return Integer.parseInt(string.substring(n3, n2));
            }
            return -1;
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static void a(String string, int n2, int n3, int n4, int n5) {
        try {
            fr.B("RUONG ph\u00edm " + string + ": \u00f4 " + n2 + " h\u00e0ng " + (n3 > 0 ? n2 / n3 : -1) + "/" + n5 + " (hi\u1ec7n " + n4 + " h\u00e0ng), " + fd.var_w_a.a() + " menu=" + (fd.var_ds_a != null ? 1 : 0) + " h\u1ed9pTho\u1ea1i=" + (fd.var_av_a != null ? 1 : 0) + " m\u00e0n=" + (fd.var_dF_e == null ? "null" : fd.var_dF_e.getClass().getName()));
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    static synchronized void fa() {
        long l2 = System.currentTimeMillis();
        if (iz == -1 && !bU && l2 - H > I) {
            bU = true;
            H = l2;
            aY.a().W(0);
        }
    }
}

