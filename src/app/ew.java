package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class ew
extends cV
implements cS {
    private static ew a;
    static {
        a = new ew();
    }

    public static void L() {
        s.aB = 4;
        r.i = r.R;
        ei.a(0, ev.a());
        z.var_z_a.var_cS_a = a;
    }

    @Override
    public final void void_a(du du2) {
        try {
            int n2 = du2.java_io_DataInputStream_a().readByte();
            int n3 = du2.java_io_DataInputStream_a().readByte();
            if (!s.a((byte)n2, (byte)n3)) {
                return;
            }
            System.out.println("tienlen: " + du2.bd);
            switch (du2.bd) {
                case 20: {
                    int n4;
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    Vector<x> vector = new Vector<x>();
                    for (n4 = 0; n4 < 13; ++n4) {
                        vector.addElement(new x(du2.java_io_DataInputStream_a().readByte()));
                    }
                    n4 = du2.java_io_DataInputStream_a().readInt();
                    fd.eu();
                    s.aC();
                    ev.a().a(n4, by2, vector);
                    A a2 = A.a();
                    try {
                        a2.h((byte)53);
                    }
                    catch (Exception exception) {}
                    a2.cd();
                    return;
                }
                case 21: {
                    int n5;
                    int n6 = du2.java_io_DataInputStream_a().readInt();
                    byte by3 = du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = new byte[by3];
                    for (n5 = 0; n5 < by3; ++n5) {
                        byArray[n5] = du2.java_io_DataInputStream_a().readByte();
                    }
                    n5 = du2.java_io_DataInputStream_a().readInt();
                    s.var_boolean_v = true;
                    ev.a().a(n6, byArray, n5);
                    ev.a().aj();
                    return;
                }
                case 49: {
                    n2 = du2.java_io_DataInputStream_a().readInt();
                    n3 = du2.java_io_DataInputStream_a().readInt();
                    boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
                    ev.a().a(n2, n3, bl2);
                    return;
                }
                case 50: {
                    ev.a().bA = false;
                    ev.a();
                    ev.dY();
                    if (du2.java_io_DataInputStream_a().available() <= 0) break;
                    n2 = du2.java_io_DataInputStream_a().readInt();
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = new byte[by4];
                    for (int i2 = 0; i2 < by4; ++i2) {
                        byArray[i2] = du2.java_io_DataInputStream_a().readByte();
                    }
                    ev.a().a(n2, byArray);
                    return;
                }
                case 51: {
                    n2 = du2.java_io_DataInputStream_a().readInt();
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    int n7 = du2.java_io_DataInputStream_a().readInt();
                    int n8 = du2.java_io_DataInputStream_a().readInt();
                    ev.a();
                    ev.a(n2, by5, n7, n8);
                    return;
                }
                case 53: {
                    n3 = du2.java_io_DataInputStream_a().readInt();
                    byte[] byArray = new byte[13];
                    try {
                        for (int i3 = 0; i3 < 13; ++i3) {
                            byArray[i3] = du2.java_io_DataInputStream_a().readByte();
                        }
                    }
                    catch (Exception exception) {
                        byArray = null;
                    }
                    fd.eu();
                    ev.a();
                    ev.dY();
                    if (byArray != null) {
                        ev.a().a(n3, byArray);
                    }
                    s.a(n3, et.aL);
                    return;
                }
                case 54: {
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    ev.a().u(string);
                }
                default: {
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

