package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class ba
extends cV
implements cS {
    public static ba a;
    static {
        a = new ba();
    }

    public static void L() {
        aX.a().var_cS_a = a;
    }

    @Override
    public final void void_a(du du2) {
        try {
            switch (du2.bd) {
                case -75: {
                    int n2 = du2.java_io_DataInputStream_a().readInt();
                    fd.var_dd_a.a(et.au, new cw(this, n2), 0);
                }
                default: {
                    return;
                }
                case -73: {
                    short s2 = du2.java_io_DataInputStream_a().readShort();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().readInt()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    bb.bb_a().a(byArray, s2);
                    return;
                }
                case -67: {
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    int n3 = -1;
                    short s3 = 0;
                    Vector<i> vector = null;
                    if (by2 == 0) {
                        s3 = du2.java_io_DataInputStream_a().readShort();
                        n3 = du2.java_io_DataInputStream_a().readByte();
                    } else {
                        vector = new Vector<i>();
                        short s4 = du2.java_io_DataInputStream_a().readShort();
                        for (int i2 = 0; i2 < s4; ++i2) {
                            i i3 = new i();
                            new i().ag = du2.java_io_DataInputStream_a().readInt();
                            i3.var_byte_p = du2.java_io_DataInputStream_a().readByte();
                            vector.addElement(i3);
                        }
                    }
                    bb.bb_a().a(by2, n3, s3, vector);
                    return;
                }
                case -66: {
                    dn dn2 = new dn();
                    new dn().aD = du2.java_io_DataInputStream_a().readShort();
                    dn2.H = du2.java_io_DataInputStream_a().readByte();
                    dn2.I = du2.java_io_DataInputStream_a().readByte();
                    bb.bb_a().e(dn2);
                    return;
                }
                case -65: {
                    Object object;
                    int n4;
                    short s5 = du2.java_io_DataInputStream_a().readByte();
                    int n5 = du2.java_io_DataInputStream_a().readInt();
                    short s6 = du2.java_io_DataInputStream_a().readShort();
                    short[] sArray = new short[s6];
                    for (n4 = 0; n4 < s6; ++n4) {
                        sArray[n4] = du2.java_io_DataInputStream_a().readByte();
                    }
                    short s7 = du2.java_io_DataInputStream_a().readByte();
                    Vector<Object> vector = new Vector<Object>();
                    short s8 = du2.java_io_DataInputStream_a().readShort();
                    for (n4 = 0; n4 < s8; ++n4) {
                        object = new dn();
                        new dn().aD = du2.java_io_DataInputStream_a().readShort();
                        ((dE)object).H = du2.java_io_DataInputStream_a().readByte() * 24;
                        ((dE)object).I = du2.java_io_DataInputStream_a().readByte() * 24;
                        ((dn)object).aq = du2.java_io_DataInputStream_a().readByte();
                        vector.addElement(object);
                    }
                    object = aX.java_util_Vector_a(du2);
                    dO.L();
                    bb.bb_a().a((byte)s5, n5, sArray, (byte)s7, vector, (Vector)object);
                    return;
                }
                case -46: {
                    short s9 = du2.java_io_DataInputStream_a().readShort();
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    bb.bb_a().a(s9, string);
                    return;
                }
                case -43: {
                    short s10 = du2.java_io_DataInputStream_a().readShort();
                    ex[] exArray = new ex[s10];
                    for (int i4 = 0; i4 < s10; ++i4) {
                        exArray[i4] = new ex();
                        exArray[i4].a = du2.java_io_DataInputStream_a().readUTF();
                        exArray[i4].cm = du2.java_io_DataInputStream_a().readInt();
                        exArray[i4].cn = du2.java_io_DataInputStream_a().readInt();
                    }
                    bb.bb_a().a(exArray);
                    return;
                }
                case 51: {
                    dp.a().e(dO.i_a(du2));
                    return;
                }
                case 76: {
                    aX.void_c(du2);
                    return;
                }
                case 77: 
            }
            aX.d(du2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

}

