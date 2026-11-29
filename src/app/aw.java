package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class aw
extends cV
implements cS {
    private static aw a;
    static {
        a = new aw();
    }

    public static void aR() {
        s.aB = 2;
        r.i = (byte)0;
        ei.a(2, ax.a());
        z.var_z_a.var_cS_a = a;
    }

    @Override
    public final void void_a(du du2) {
        try {
            int n2 = du2.java_io_DataInputStream_a().readByte();
            int n3 = du2.java_io_DataInputStream_a().readByte();
            if (s.a((byte)n2, (byte)n3)) {
                switch (du2.bd) {
                    case 20: {
                        int n4;
                        byte by2 = du2.java_io_DataInputStream_a().readByte();
                        n3 = du2.java_io_DataInputStream_a().readInt();
                        byte[][] byArray = new byte[8][8];
                        for (n4 = 0; n4 < 8; ++n4) {
                            for (int i2 = 0; i2 < 8; ++i2) {
                                byArray[n4][i2] = du2.java_io_DataInputStream_a().readByte();
                            }
                        }
                        for (n4 = 0; n4 < 2; ++n4) {
                            i i3 = s.i_a(du2.java_io_DataInputStream_a().readInt());
                            s.i_a(du2.java_io_DataInputStream_a().readInt()).A = du2.java_io_DataInputStream_a().readShort();
                            i i4 = i3;
                            int n5 = 0;
                            i4.var_short_x = (short)n5;
                            i4.var_short_w = (short)n5;
                            i i5 = i3;
                            i5.var_short_u = i5.y = du2.java_io_DataInputStream_a().readShort();
                            i3.var_short_v = du2.java_io_DataInputStream_a().readShort();
                            i3.z = du2.java_io_DataInputStream_a().readShort();
                            i3.am <<= 1;
                            i3.i(4);
                        }
                        ax.a().a(n3, by2, byArray);
                        return;
                    }
                    case 21: {
                        int n6 = du2.java_io_DataInputStream_a().readInt();
                        byte by3 = du2.java_io_DataInputStream_a().readByte();
                        byte by4 = du2.java_io_DataInputStream_a().readByte();
                        ax.a().d(n6, by3, by4);
                        return;
                    }
                    case 24: {
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        byte[][] byArray = new byte[8][8];
                        for (int i6 = 0; i6 < 8; ++i6) {
                            for (int i7 = 0; i7 < 8; ++i7) {
                                byArray[i6][i7] = du2.java_io_DataInputStream_a().readByte();
                            }
                        }
                        ax.a().a(n2, byArray);
                        return;
                    }
                    case 49: {
                        int n7 = du2.java_io_DataInputStream_a().readInt();
                        ax.a().z(n7);
                        return;
                    }
                    case 51: {
                        Vector<String> vector = new Vector<String>();
                        for (int i8 = 0; i8 < 2; ++i8) {
                            n2 = du2.java_io_DataInputStream_a().readInt();
                            n3 = du2.java_io_DataInputStream_a().readInt();
                            i i9 = s.i_a(n2);
                            i9.am /= 2;
                            ((n)i9).L = (byte)0;
                            i i10 = i9;
                            i10.f(i10.int_b() + n3);
                            if (n3 == 0) continue;
                            fd.b(n3, i9.H, ((dE)i9).I, -1, 30);
                            String string = i9.var_java_lang_String_a + ": ";
                            if (n3 > 0) {
                                ax.a().ci = i9.ag;
                                string = string + et.bO + "   +" + n3 + et.aD;
                            } else {
                                string = string + et.bP + "  " + n3 + et.aD;
                            }
                            vector.addElement("  ");
                            vector.addElement(string);
                        }
                        ax.a().d(vector);
                        return;
                    }
                    case 64: {
                        int n8 = du2.java_io_DataInputStream_a().readByte();
                        byte[] byArray = new byte[n8];
                        h[] hArray = new h[n8];
                        for (n2 = 0; n2 < n8; ++n2) {
                            hArray[n2] = new h();
                            byArray[n2] = du2.java_io_DataInputStream_a().readByte();
                            hArray[n2].J = du2.java_io_DataInputStream_a().readByte();
                            hArray[n2].e = du2.java_io_DataInputStream_a().readByte();
                        }
                        byte by5 = du2.java_io_DataInputStream_a().readByte();
                        byte by6 = du2.java_io_DataInputStream_a().readByte();
                        Vector<String> vector = new Vector<String>();
                        for (n8 = 0; n8 < by6; ++n8) {
                            String string = du2.java_io_DataInputStream_a().readUTF();
                            vector.addElement(string);
                        }
                        for (n8 = 0; n8 < 2; ++n8) {
                            i i11 = s.i_a(du2.java_io_DataInputStream_a().readInt());
                            s.i_a(du2.java_io_DataInputStream_a().readInt()).var_byte_v = du2.java_io_DataInputStream_a().readByte();
                            i11.A = du2.java_io_DataInputStream_a().readShort();
                            i11.var_short_w = (short)(du2.java_io_DataInputStream_a().readShort() - i11.var_short_u);
                            i11.var_short_x = (short)(du2.java_io_DataInputStream_a().readShort() - i11.var_short_v);
                            i11.var_boolean_k = du2.java_io_DataInputStream_a().readBoolean();
                            if (!i11.var_boolean_k) continue;
                            ax.a().Q = true;
                        }
                        ax.a().a(byArray, hArray, by5, vector);
                        return;
                    }
                    case 71: {
                        byte[][] byArrayArray = new byte[8][];
                        for (n2 = 0; n2 < 8; ++n2) {
                            byArrayArray[n2] = new byte[8];
                        }
                        for (n2 = 0; n2 < 8; ++n2) {
                            for (n3 = 0; n3 < 8; ++n3) {
                                byArrayArray[n2][n3] = du2.java_io_DataInputStream_a().readByte();
                            }
                        }
                        ax.a().b(byArrayArray);
                        return;
                    }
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

