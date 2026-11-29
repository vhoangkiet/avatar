package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import main.GameMidlet;

public final class dO
extends cV
implements cS {
    public static dO a;
    static {
    }

    public static void L() {
        if (a == null) {
            a = new dO();
        }
        aX.a().var_cS_a = a;
    }

    public static i i_a(du du2) throws IOException {
        i i2 = new i();
        new i().ag = du2.java_io_DataInputStream_a().readInt();
        i2.a(du2.java_io_DataInputStream_a().readUTF());
        byte by2 = du2.java_io_DataInputStream_a().readByte();
        for (int i3 = 0; i3 < by2; ++i3) {
            i2.a(new el(du2.java_io_DataInputStream_a().readShort()));
        }
        i i4 = i2;
        short s2 = du2.java_io_DataInputStream_a().readShort();
        i4.ai = s2;
        i4.H = s2;
        i i5 = i2;
        short s3 = du2.java_io_DataInputStream_a().readShort();
        i5.aj = s3;
        ((dE)i5).I = s3;
        i2.var_byte_u = du2.java_io_DataInputStream_a().readByte();
        i2.var_short_o = (byte)(100 - du2.java_io_DataInputStream_a().readByte());
        i2.var_short_p = du2.java_io_DataInputStream_a().readShort();
        i2.var_short_s = du2.java_io_DataInputStream_a().readShort();
        return i2;
    }

    @Override
    public final void void_a(du du2) {
        try {
            switch (du2.bd) {
                case -69: {
                    fd.b(et.ea, new bV(this));
                    return;
                }
                case -68: {
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    int n2 = du2.java_io_DataInputStream_a().readInt();
                    dp.a().b(by2, n2);
                    return;
                }
                case 51: {
                    dp.a().e(dO.i_a(du2));
                    return;
                }
                case 53: {
                    int n3 = du2.java_io_DataInputStream_a().readInt();
                    dp.a();
                    dp.ak(n3);
                    return;
                }
                case 54: {
                    aX.void_c(du2);
                    return;
                }
                case 55: {
                    aX.d(du2);
                    return;
                }
                case 57: {
                    int n4 = du2.java_io_DataInputStream_a().readInt();
                    byte by3 = du2.java_io_DataInputStream_a().readByte();
                    dp.a();
                    dp.c(n4, by3);
                    return;
                }
                case 58: {
                    int n5 = du2.java_io_DataInputStream_a().readInt();
                    int n6 = du2.java_io_DataInputStream_a().readInt();
                    short s2 = du2.java_io_DataInputStream_a().readShort();
                    String string = "";
                    if (s2 == -1) {
                        string = du2.java_io_DataInputStream_a().readUTF();
                    }
                    int n7 = du2.java_io_DataInputStream_a().readInt();
                    du2.java_io_DataInputStream_a().readByte();
                    System.out.println("AVATAR_GIFT_GIVING: " + du2.java_io_DataInputStream_a().available());
                    int n8 = du2.java_io_DataInputStream_a().readInt();
                    int n9 = du2.java_io_DataInputStream_a().readInt();
                    int n10 = du2.java_io_DataInputStream_a().readInt();
                    dp.a().a(n5, n6, s2, string, n7, n8, n9, n10);
                    return;
                }
                case 59: {
                    int n11 = du2.java_io_DataInputStream_a().readInt();
                    int n12 = du2.java_io_DataInputStream_a().readInt();
                    short s3 = du2.java_io_DataInputStream_a().readShort();
                    String string = "";
                    int n13 = 0;
                    if (s3 == -1) {
                        string = du2.java_io_DataInputStream_a().readUTF();
                    } else {
                        n13 = du2.java_io_DataInputStream_a().readShort();
                    }
                    if (fx.b(n11, n12, s3, string)) {
                        return;
                    }
                    dp.a().a(n11, n12, (int)s3, string, n13);
                    return;
                }
                case 60: {
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    int[] nArray = new int[by4];
                    for (int i2 = 0; i2 < by4; ++i2) {
                        nArray[i2] = du2.java_io_DataInputStream_a().readByte();
                    }
                    hp.c(nArray);
                    dp.a().c(nArray);
                    fd.eu();
                    return;
                }
                case 78: {
                    return;
                }
                case 82: {
                    int n14 = du2.java_io_DataInputStream_a().readInt();
                    aO.a().O(n14);
                    return;
                }
                case 84: {
                    int n15 = du2.java_io_DataInputStream_a().readInt();
                    short s4 = du2.java_io_DataInputStream_a().readShort();
                    aO.a().C(n15, s4);
                    return;
                }
                case 85: {
                    int n16 = du2.java_io_DataInputStream_a().readInt();
                    aO.a().P(n16);
                    return;
                }
                case 86: {
                    boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
                    String string = "";
                    if (!bl2) {
                        string = du2.java_io_DataInputStream_a().readUTF();
                    }
                    aO.a().a(bl2, string);
                    if (bl2) {
                        gK.hK();
                    }
                    return;
                }
                case 87: {
                    int n17 = du2.java_io_DataInputStream_a().readInt();
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    aO.a();
                    aO.D(n17, by5);
                    return;
                }
                case 88: {
                    int n18 = du2.java_io_DataInputStream_a().readInt();
                    byte by6 = du2.java_io_DataInputStream_a().readByte();
                    short s5 = du2.java_io_DataInputStream_a().readByte();
                    int n19 = du2.java_io_DataInputStream_a().readInt();
                    short s6 = du2.java_io_DataInputStream_a().readShort();
                    aO.a().a(n18, by6, (byte)s5, n19, s6);
                    return;
                }
                case 91: {
                    int n20 = du2.java_io_DataInputStream_a().readInt();
                    short s7 = du2.java_io_DataInputStream_a().readShort();
                    short s8 = du2.java_io_DataInputStream_a().readShort();
                    byte by7 = du2.java_io_DataInputStream_a().readByte();
                    byte[][] byArrayArray = new byte[by7][];
                    for (int i3 = 0; i3 < by7; ++i3) {
                        short s9 = du2.java_io_DataInputStream_a().readShort();
                        byArrayArray[i3] = new byte[s9];
                        du2.java_io_DataInputStream_a().read(byArrayArray[i3]);
                    }
                    aO.a().a(n20, s7, s8, byArrayArray);
                    return;
                }
                case 92: {
                    dp.aD = du2.java_io_DataInputStream_a().readBoolean();
                    if (!dp.aD) break;
                    GameMidlet.l.var_short_r = du2.java_io_DataInputStream_a().readShort();
                    return;
                }
                case 93: {
                    int n21 = du2.java_io_DataInputStream_a().readInt();
                    int n22 = du2.java_io_DataInputStream_a().readInt();
                    dp.a().K(n21, n22);
                    return;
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

