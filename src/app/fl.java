package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.file.FileConnection
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.io.Connector;
import javax.microedition.io.file.FileConnection;
import javax.microedition.lcdui.Image;

public final class fl {
    private byte[] I;
    final int ir;
    final int is;
    private byte i;
    private static String fm;
    private int[] A;
    private int fq;
    public fl(int[] nArray, int n2, int n3, int n4, byte by2) {
        this.A = nArray;
        this.ir = n2;
        this.is = n3;
        this.fq = n4;
        this.i = by2;
    }

    static {
        fm = "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void eV() {
        block12: {
            fl.B("SAI " + fm);
            if (!fr.bX) return;
            if (fm.length() <= 0) return;
            FileConnection fileConnection = null;
            try {
                fileConnection = (FileConnection)Connector.open((String)(fu.k() + "captcha_auto/" + fm + ".png"), (int)3);
                if (fileConnection.exists()) {
                    fileConnection.rename("SAI_" + fm + ".png");
                }
                if (fileConnection == null) break block12;
            }
            catch (Throwable throwable) {
                if (fileConnection != null) {
                    try {
                        fileConnection.close();
                    }
                    catch (Throwable throwable2) {}
                }
                break block12;
            }
            try {
                fileConnection.close();
            }
            catch (Throwable throwable) {}
        }
        fm = "";
    }

    public static fl a(Image image, int n2, byte by2) {
        int n3 = image.getWidth();
        int n4 = image.getHeight();
        int[] nArray = new int[n3 * n4];
        image.getRGB(nArray, 0, n3, 0, 0, n3, n4);
        return new fl(nArray, n3, n4, n2, by2);
    }

    final void C(String string) {
        if (fr.bY && this.I != null) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i2 = 0; i2 < string.length(); ++i2) {
                    int n2 = string.charAt(i2);
                    stringBuffer.append((char)(Character.isDigit((char)n2) || Character.isLowerCase((char)n2) || Character.isUpperCase((char)n2) ? n2 : 95));
                }
                fm = System.currentTimeMillis() + "_" + stringBuffer;
                fu.a(fu.k() + "captcha_auto/" + fm + ".png", this.I);
                fl.B("GUI " + fm + " " + this.ir + "x" + this.is);
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    public static fl a(Image image, int n2, byte by2, byte[] byArray) {
        fl fl2 = fl.a(image, n2, by2);
        fl.a(image, n2, by2).I = byArray;
        return fl2;
    }

    static void B(String string) {
        fr.B("CAPTCHA ".concat(String.valueOf(string)));
    }

    public final void eW() {
        long l2 = System.currentTimeMillis();
        String string = fo.java_lang_String_a(this.A, this.ir, this.is);
        if (string == null) {
            fl.B("kh\u00f4ng t\u1ef1 gi\u1ea3i \u0111\u01b0\u1ee3c \u1ea3nh " + this.ir + "x" + this.is);
            return;
        }
        fl.B("t\u1ef1 gi\u1ea3i " + string + " trong " + (System.currentTimeMillis() - l2) + " ms");
        long l3 = System.currentTimeMillis() - l2;
        if (l3 < 3000L) {
            fU.f(3000L - l3);
        }
        this.C(string);
        int n2 = fH.d.H();
        fv.a.b(this.fq, this.i, string);
        boolean bl2 = fH.d.b(n2, 5000L);
        fl.B("\u0111\u00e3 g\u1eedi " + string + " sau " + (System.currentTimeMillis() - l2) + " ms, server " + (bl2 ? "c\u00f3 ph\u1ea3n h\u1ed3i" : "im 5 s"));
    }
}

