package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class fc
implements aQ {
    private byte[] H;
    private int bI;
    private Image J;
    private String j;
    private char a;
    private char b;
    private static String[] P;

    public fc(int n2) {
        try {
            DataInputStream dataInputStream = new DataInputStream(v.java_io_InputStream_a(et.java_lang_String_d() + "/font/" + P[n2]));
            this.j = dataInputStream.readUTF();
            this.H = new byte[this.j.length()];
            for (int i2 = 0; i2 < this.H.length; ++i2) {
                this.H[i2] = dataInputStream.readByte();
            }
            this.bI = dataInputStream.readByte();
            aL.i(et.bs);
            this.J = aL.a(String.valueOf(n2));
            aL.h();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    static {
        String[] stringArray = new String[8];
        stringArray[0] = "normal";
        stringArray[1] = "border";
        stringArray[2] = "arial";
        stringArray[3] = "black";
        stringArray[4] = "number";
        stringArray[5] = "smallRed";
        stringArray[6] = "smallYellow";
        stringArray[7] = "big";
        P = stringArray;
    }

    @Override
    public final String a(String string, String string2, String string3) {
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = string.indexOf(string2);
        int n3 = 0;
        int n4 = string2.length();
        while (n2 != -1) {
            stringBuffer.append(string.substring(n3, n2)).append(string3);
            n3 = n2 + n4;
            n2 = string.indexOf(string2, n3);
        }
        stringBuffer.append(string.substring(n3, string.length()));
        return stringBuffer.toString();
    }

    @Override
    public final void a(Graphics graphics, String string, int n2, int n3, int n4) {
        int n5 = string.length();
        n4 = n4 == 0 ? n2 : (n4 == 1 ? n2 - this.a(string) : n2 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n5; ++i2) {
            this.a = string.charAt(i2);
            if (this.a == 32) {
                n4 += this.H[0] >> 1;
                continue;
            }
            n2 = this.j.indexOf(this.a);
            if (n2 == -1) {
                n2 = 0;
            }
            if (n2 >= 0) {
                graphics.drawRegion(this.J, 0, n2 * this.bI, this.J.getWidth(), this.bI, 0, n4, n3, 20);
            }
            n4 += this.H[n2];
        }
    }

    @Override
    public final String[] java_lang_String_arr_a(String string, int n2) {
        Vector vector = this.java_util_Vector_a(string, n2);
        n2 = vector.size();
        String[] stringArray = new String[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = (String)vector.elementAt(i2);
        }
        return stringArray;
    }

    @Override
    public final Vector java_util_Vector_a(String string, int n2) {
        Vector<String> vector = new Vector<String>();
        int n3 = string.length();
        if (n3 <= 1) {
            Vector<String> vector2 = new Vector<String>();
            vector2.addElement(string);
            return vector2;
        }
        String string2 = "";
        int n4 = 0;
        int n5 = 0;
        while (true) {
            if (this.a(string2) < n2) {
                string2 = string2 + string.charAt(n5);
                if (string.charAt(++n5) != 10) {
                    if (n5 < n3 - 1) continue;
                    n5 = n3 - 1;
                }
            }
            if (n5 != n3 - 1 && string.charAt(n5 + 1) != 32) {
                int n6 = n5;
                while (string.charAt(n5 + 1) != 10 && (string.charAt(n5 + 1) != 32 || string.charAt(n5) == 32) && n5 != n4) {
                    --n5;
                }
                if (n5 == n4) {
                    n5 = n6;
                }
            }
            vector.addElement(string.substring(n4, n5 + 1));
            if (n5 == n3 - 1) break;
            for (n4 = n5 + 1; n4 != n3 - 1 && string.charAt(n4) == 32; ++n4) {
            }
            if (n4 == n3 - 1) break;
            n5 = n4;
            string2 = "";
        }
        return vector;
    }

    @Override
    public final int a(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            this.b = string.charAt(i2);
            if (this.b == 32) {
                n2 += this.H[0] >> 1;
                continue;
            }
            int n3 = this.j.indexOf(this.b);
            if (n3 == -1) {
                n3 = 0;
            }
            n2 += this.H[n3];
        }
        return n2;
    }

    @Override
    public final int f() {
        return this.bI;
    }
}

