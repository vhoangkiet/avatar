package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class aL {
    private byte[] j;
    private String var_java_lang_String_a;
    private String[] c;
    private DataInputStream var_java_io_DataInputStream_a;
    private int cF;
    private int[] h;
    private byte[] k;
    private int cH;
    private int cG;
    private int[] g;
    static aL var_aL_a;

    public aL() {
        byte[] byArray = new byte[13];
        byArray[0] = 78;
        byArray[1] = 103;
        byArray[2] = 117;
        byArray[3] = 121;
        byArray[4] = 101;
        byArray[5] = 110;
        byArray[6] = 86;
        byArray[7] = 97;
        byArray[8] = 110;
        byArray[9] = 77;
        byArray[10] = 105;
        byArray[11] = 110;
        byArray[12] = 104;
        this.k = byArray;
        this.cH = this.k.length;
    }

    public aL(String string) {
        byte[] byArray = new byte[13];
        byArray[0] = 78;
        byArray[1] = 103;
        byArray[2] = 117;
        byArray[3] = 121;
        byArray[4] = 101;
        byArray[5] = 110;
        byArray[6] = 86;
        byArray[7] = 97;
        byArray[8] = 110;
        byArray[9] = 77;
        byArray[10] = 105;
        byArray[11] = 110;
        byArray[12] = 104;
        this.k = byArray;
        this.cH = this.k.length;
        int n2 = 0;
        int n3 = 0;
        this.var_java_lang_String_a = string;
        this.cG = 0;
        this.var_java_io_DataInputStream_a = new DataInputStream(this.getClass().getResourceAsStream(this.var_java_lang_String_a));
        try {
            this.cF = this.var_java_io_DataInputStream_a.readUnsignedByte();
            this.cG += 1;
            this.c = new String[this.cF];
            this.g = new int[this.cF];
            this.h = new int[this.cF];
            for (int i2 = 0; i2 < this.cF; ++i2) {
                byte by2 = this.var_java_io_DataInputStream_a.readByte();
                byte[] byArray2 = new byte[by2];
                this.var_java_io_DataInputStream_a.read(byArray2);
                this.n(byArray2);
                this.c[i2] = new String(byArray2);
                this.g[i2] = n2;
                this.h[i2] = this.var_java_io_DataInputStream_a.readUnsignedShort();
                n2 += this.h[i2];
                n3 += this.h[i2];
                this.cG += by2 + 3;
            }
            this.j = new byte[n3];
            this.var_java_io_DataInputStream_a.readFully(this.j);
            aL aL2 = this;
            aL2.n(aL2.j);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.i();
    }

    static {
    }

    public final byte[] byte_arr_b(String string) {
        for (int i2 = 0; i2 < this.cF; ++i2) {
            if (this.c[i2].compareTo(string) != 0) continue;
            byte[] byArray = new byte[this.h[i2]];
            System.arraycopy(this.j, this.g[i2], byArray, 0, this.h[i2]);
            return byArray;
        }
        return null;
    }

    public static void i(String string) {
        var_aL_a = new aL(et.java_lang_String_d() + string);
    }

    private void n(byte[] byArray) {
        int n2 = byArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = i2;
            byArray[n3] = (byte)(byArray[n3] ^ this.k[i2 % this.cH]);
        }
    }

    public static void h() {
        var_aL_a.i();
        var_aL_a = null;
        System.gc();
    }

    private Image javax_microedition_lcdui_Image_b(String string) {
        for (int i2 = 0; i2 < this.cF; ++i2) {
            if (this.c[i2].compareTo(string) != 0) continue;
            return Image.createImage((byte[])this.j, (int)this.g[i2], (int)this.h[i2]);
        }
        return null;
    }

    private void i() {
        try {
            if (this.var_java_io_DataInputStream_a != null) {
                this.var_java_io_DataInputStream_a.close();
                return;
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static Image a(String string) {
        return var_aL_a.javax_microedition_lcdui_Image_b(string + ".png");
    }
}

