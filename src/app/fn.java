package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public final class fn {
    private static byte[] J;
    static {
    }

    public static void D(String string) {
        byte[] byArray = J;
        J = null;
        if (byArray != null && string != null && string.length() > 0) {
            fn.b(byArray, string);
        }
    }

    static void b(byte[] byArray, String string) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeShort(byArray.length);
            dataOutputStream.write(byArray);
            dataOutputStream.writeUTF(string);
            int n2 = fn.v();
            fK.b("cap" + n2 % 50, byteArrayOutputStream.toByteArray());
            fK.b("capn", String.valueOf(n2 + 1).getBytes());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static String d(int n2) {
        byte[] byArray;
        if ((byArray = fK.c("cap".concat(String.valueOf(n2)))) == null) {
            return null;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            dataInputStream.skipBytes(dataInputStream.readUnsignedShort());
            return dataInputStream.readUTF();
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static void q(byte[] byArray) {
        J = byArray;
    }

    public static byte[] a(int n2) {
        byte[] byArray;
        if ((byArray = fK.c("cap".concat(String.valueOf(n2)))) == null) {
            return null;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            byte[] byArray2 = new byte[dataInputStream.readUnsignedShort()];
            dataInputStream.readFully(byArray2);
            return byArray2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static int v() {
        byte[] byArray = fK.c("capn");
        try {
            if (byArray == null) {
                return 0;
            }
            return Integer.parseInt(new String(byArray));
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    public static void eX() {
        int n2;
        if ((n2 = Math.min(fn.v(), 50)) == 0) {
            fL.K("Ch\u01b0a c\u00f3 m\u1eabu captcha n\u00e0o.");
            return;
        }
        String string = fu.k() + "captcha/";
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            byte[] byArray = fn.a(i2);
            String string2 = fn.d(i2);
            if (byArray == null || string2 == null || !fu.a(string + i2 + "_" + string2 + ".png", byArray)) continue;
            ++n3;
        }
        fL.K(n3 > 0 ? "\u0110\u00e3 xu\u1ea5t " + n3 + " m\u1eabu captcha v\u00e0o: " + string : "L\u1ed7i xu\u1ea5t file! \u0110\u01b0\u1eddng d\u1eabn l\u01b0u file kh\u00f4ng h\u1ee3p l\u1ec7 ho\u1eb7c thi\u1ebft b\u1ecb c\u1ee7a b\u1ea1n kh\u00f4ng h\u1ed7 tr\u1ee3.");
    }
}

