package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class k
extends cV
implements cS {
    private static k a;
    static {
        a = new k();
    }

    public static void L() {
        aX.a().var_cS_a = a;
    }

    @Override
    public final void void_a(du du2) {
        try {
            switch (du2.bd) {
                case -41: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.g(byArray);
                    return;
                }
                case -40: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.e(byArray);
                    return;
                }
                case -37: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.c(byArray);
                    return;
                }
                case -16: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.void_a(byArray);
                    return;
                }
                case -15: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.d(byArray);
                    return;
                }
                case -14: {
                    p p2 = new p();
                    new p().E = du2.java_io_DataInputStream_a().readShort();
                    p2.F = du2.java_io_DataInputStream_a().readShort();
                    int n2 = du2.java_io_DataInputStream_a().readUnsignedShort();
                    p2.e = new byte[n2];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        p2.e[i2] = du2.java_io_DataInputStream_a().readByte();
                    }
                    p2.G = (short)-1;
                    if (du2.java_io_DataInputStream_a().available() >= 2) {
                        p2.G = du2.java_io_DataInputStream_a().readShort();
                    }
                    j.a(p2);
                    return;
                }
                case -11: {
                    int n3;
                    Vector<p> vector = new Vector<p>();
                    short s2 = du2.java_io_DataInputStream_a().readByte();
                    for (n3 = 0; n3 < s2; ++n3) {
                        p p3 = new p();
                        new p().E = du2.java_io_DataInputStream_a().readShort();
                        p3.F = du2.java_io_DataInputStream_a().readShort();
                        vector.addElement(p3);
                    }
                    n3 = du2.java_io_DataInputStream_a().readShort();
                    short s3 = du2.java_io_DataInputStream_a().readShort();
                    s2 = du2.java_io_DataInputStream_a().readShort();
                    short s4 = du2.java_io_DataInputStream_a().readShort();
                    short s5 = du2.java_io_DataInputStream_a().readShort();
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    for (int i3 = 0; i3 < by2; ++i3) {
                        p p4 = new p();
                        new p().E = du2.java_io_DataInputStream_a().readShort();
                        p4.F = du2.java_io_DataInputStream_a().readShort();
                        vector.addElement(p4);
                    }
                    du2.java_io_DataInputStream_a().readInt();
                    j.a(vector, n3, s3, s2, s4, s5);
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

}

