package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
 *  javax.microedition.rms.RecordStoreException
 */
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import main.GameMidlet;

public final class v {
    public static String j;
    private static int[] e;
    private static short[] f;
    private static short[] g;
    public static Random a;
    static {
        a = new Random();
        short[] sArray = new short[91];
        sArray[0] = 0;
        sArray[1] = 18;
        sArray[2] = 36;
        sArray[3] = 54;
        sArray[4] = 71;
        sArray[5] = 89;
        sArray[6] = 107;
        sArray[7] = 125;
        sArray[8] = 143;
        sArray[9] = 160;
        sArray[10] = 178;
        sArray[11] = 195;
        sArray[12] = 213;
        sArray[13] = 230;
        sArray[14] = 248;
        sArray[15] = 265;
        sArray[16] = 282;
        sArray[17] = 299;
        sArray[18] = 316;
        sArray[19] = 333;
        sArray[20] = 350;
        sArray[21] = 367;
        sArray[22] = 384;
        sArray[23] = 400;
        sArray[24] = 416;
        sArray[25] = 433;
        sArray[26] = 449;
        sArray[27] = 465;
        sArray[28] = 481;
        sArray[29] = 496;
        sArray[30] = 512;
        sArray[31] = 527;
        sArray[32] = 543;
        sArray[33] = 558;
        sArray[34] = 573;
        sArray[35] = 587;
        sArray[36] = 602;
        sArray[37] = 616;
        sArray[38] = 630;
        sArray[39] = 644;
        sArray[40] = 658;
        sArray[41] = 672;
        sArray[42] = 685;
        sArray[43] = 698;
        sArray[44] = 711;
        sArray[45] = 724;
        sArray[46] = 737;
        sArray[47] = 749;
        sArray[48] = 761;
        sArray[49] = 773;
        sArray[50] = 784;
        sArray[51] = 796;
        sArray[52] = 807;
        sArray[53] = 818;
        sArray[54] = 828;
        sArray[55] = 839;
        sArray[56] = 849;
        sArray[57] = 859;
        sArray[58] = 868;
        sArray[59] = 878;
        sArray[60] = 887;
        sArray[61] = 896;
        sArray[62] = 904;
        sArray[63] = 912;
        sArray[64] = 920;
        sArray[65] = 928;
        sArray[66] = 935;
        sArray[67] = 943;
        sArray[68] = 949;
        sArray[69] = 956;
        sArray[70] = 962;
        sArray[71] = 968;
        sArray[72] = 974;
        sArray[73] = 979;
        sArray[74] = 984;
        sArray[75] = 989;
        sArray[76] = 994;
        sArray[77] = 998;
        sArray[78] = 1002;
        sArray[79] = 1005;
        sArray[80] = 1008;
        sArray[81] = 1011;
        sArray[82] = 1014;
        sArray[83] = 1016;
        sArray[84] = 1018;
        sArray[85] = 1020;
        sArray[86] = 1022;
        sArray[87] = 1023;
        sArray[88] = 1023;
        sArray[89] = 1024;
        sArray[90] = 1024;
        f = sArray;
    }

    public static int g(int n2) {
        return a.nextInt(n2);
    }

    public static final int d(int n2) {
        if ((n2 = v.e(n2)) >= 0 && n2 < 90) {
            return g[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return -g[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return -g[n2 - 180];
        }
        return g[360 - n2];
    }

    public static final int e(int n2) {
        if (n2 >= 360) {
            n2 -= 360;
        }
        if (n2 < 0) {
            n2 += 360;
        }
        return n2;
    }

    public static Image javax_microedition_lcdui_Image_a(byte[] byArray) {
        return Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
    }

    public static void a(String string, String string2) {
        try {
            v.a(string, string2.getBytes("UTF-8"));
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static final int a(int n2, int n3) {
        int n4;
        if (n2 == 0) {
            n4 = n3 > 0 ? 90 : 270;
        } else {
            int n5;
            block8: {
                n5 = Math.abs((n3 << 10) / n2);
                for (int i2 = 0; i2 <= 90; ++i2) {
                    if (e[i2] < n5) {
                        continue;
                    }
                    n4 = i2;
                    break block8;
                }
                n4 = 0;
            }
            n5 = n4;
            if (n3 >= 0 && n2 < 0) {
                n5 = 180 - n4;
            }
            if (n3 < 0 && n2 < 0) {
                n5 += 180;
            }
            if (n3 >= 0 || n2 < 0) {
                return n5;
            }
            n4 = 360 - n5;
        }
        return n4;
    }

    public static InputStream java_io_InputStream_a(String string) {
        return "".getClass().getResourceAsStream(string);
    }

    public static void I() {
        dl.cO = 1;
        for (int i2 = 0; i2 < aJ.aJ_a().M.size(); ++i2) {
            G g2 = (G)aJ.aJ_a().M.elementAt(i2);
            dl.cO += g2.k.hashCode();
        }
        dl.a().cx();
    }

    public static byte[] byte_arr_a(String string) {
        byte[] byArray;
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)"2.5.8".concat(String.valueOf(string)), (boolean)false);
            byArray = recordStore.getRecord(1);
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            return null;
        }
        return v.byte_arr_a(byArray);
    }

    public static int b(int n2, int n3) {
        if (a.nextInt(2) == 0) {
            return n2;
        }
        return n3;
    }

    public static int a(int n2, int n3, int n4, int n5) {
        if ((n2 = (n2 - n4) * (n2 - n4) + (n3 - n5) * (n3 - n5)) <= 0) {
            return 0;
        }
        n3 = (n2 + 1) / 2;
        while (Math.abs((n4 = n3) - (n3 = n3 / 2 + n2 / (n3 << 1))) > 1) {
        }
        return n3;
    }

    public static Image a(int n2, int n3, int n4, int n5, Image image) {
        int[] nArray = new int[n4 * n5];
        image.getRGB(nArray, 0, n4, n2, n3, n4, n5);
        return Image.createRGBImage((int[])nArray, (int)n4, (int)n5, (boolean)true);
    }

    public static int h(int n2) {
        if (n2 >= 0) {
            return n2;
        }
        return -n2;
    }

    public static void G() {
        GameMidlet.fj = v.java_lang_String_a(dM.var_java_lang_String_a);
        eb.m = v.java_lang_String_a(GameMidlet.fi);
        dp.J = v.java_lang_String_a(j);
    }

    private static byte[] byte_arr_a(byte[] byArray) {
        if (byArray != null) {
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                byArray[i2] = (byte)(byArray[i2] ^ -1);
            }
        }
        return byArray;
    }

    public static void U() {
        g = new short[91];
        e = new int[91];
        for (int i2 = 0; i2 <= 90; ++i2) {
            v.g[i2] = f[90 - i2];
            v.e[i2] = g[i2] == 0 ? 2147483647 : (f[i2] << 10) / g[i2];
        }
    }

    public static String java_lang_String_a(String string) {
        byte[] byArray;
        if ((byArray = v.byte_arr_a(string)) == null) {
            return null;
        }
        try {
            return new String(byArray, "UTF-8");
        }
        catch (Exception exception) {
            return new String(byArray);
        }
    }

    public static Image a(Image image, int n2) {
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int[] nArray = new int[n3 * n4];
        image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] != n2) continue;
            nArray[i2] = 16777215;
        }
        return Image.createRGBImage((int[])nArray, (int)n3, (int)n4, (boolean)true);
    }

    public static Image a(byte[] byArray, byte[] byArray2) {
        byte[] byArray3 = new byte[byArray.length + byArray2.length];
        System.arraycopy(byArray, 0, byArray3, 0, byArray.length);
        System.arraycopy(byArray2, 0, byArray3, byArray.length, byArray2.length);
        return Image.createImage((byte[])byArray3, (int)0, (int)byArray3.length);
    }

    public static final int c(int n2) {
        if ((n2 = v.e(n2)) >= 0 && n2 < 90) {
            return f[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return f[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return -f[n2 - 180];
        }
        return -f[360 - n2];
    }

    public static int f(int n2) {
        return a.nextInt() % 2;
    }

    public static void a(String string, byte[] byArray) throws RecordStoreException {
        byArray = v.byte_arr_a(byArray);
        RecordStore recordStore = RecordStore.openRecordStore((String)"2.5.8".concat(String.valueOf(string)), (boolean)true);
        if (recordStore.getNumRecords() > 0) {
            recordStore.setRecord(1, byArray, 0, byArray.length);
        } else {
            recordStore.addRecord(byArray, 0, byArray.length);
        }
        recordStore.closeRecordStore();
    }

}

