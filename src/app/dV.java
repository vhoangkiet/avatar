package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class dV
extends cV
implements cS {
    private static dV a;
    static {
        a = new dV();
    }

    public static void L() {
        s.aB = 4;
        r.i = r.R;
        ei.a(1, dL.a());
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
                        Vector<x> vector = new Vector<x>();
                        for (n4 = 0; n4 < 9; ++n4) {
                            byte by3 = du2.java_io_DataInputStream_a().readByte();
                            vector.addElement(new x(by3));
                        }
                        n4 = du2.java_io_DataInputStream_a().readInt();
                        int n5 = du2.java_io_DataInputStream_a().readInt();
                        fd.eu();
                        s.aC();
                        dL.a().a(by2, vector, n4, n5);
                        return;
                    }
                    case 21: {
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        n3 = du2.java_io_DataInputStream_a().readInt();
                        byte by4 = du2.java_io_DataInputStream_a().readByte();
                        byte by5 = 0;
                        if (by4 != -1) {
                            by5 = du2.java_io_DataInputStream_a().readByte();
                        }
                        fd.eu();
                        dL.a().a(n2, n3, (int)by4, by5);
                        return;
                    }
                    case 49: {
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        int n6 = du2.java_io_DataInputStream_a().readInt();
                        dL.a().L(n2, n6);
                        return;
                    }
                    case 51: {
                        int n7;
                        int n8;
                        int[] nArray = new int[4];
                        for (n2 = 0; n2 < 4; ++n2) {
                            nArray[n2] = du2.java_io_DataInputStream_a().readInt();
                        }
                        int[] nArray2 = new int[4];
                        for (n3 = 0; n3 < 4; ++n3) {
                            nArray2[n3] = du2.java_io_DataInputStream_a().readInt();
                        }
                        int[][] nArray3 = new int[4][11];
                        for (n8 = 0; n8 < 4; ++n8) {
                            for (n7 = 0; n7 < 11; ++n7) {
                                nArray3[n8][n7] = -1;
                            }
                        }
                        n8 = 0;
                        n7 = 0;
                        while (du2.java_io_DataInputStream_a().available() > 0) {
                            byte by6 = du2.java_io_DataInputStream_a().readByte();
                            if (by6 == -1) {
                                if (n8 < 3) {
                                    ++n8;
                                }
                                n7 = 0;
                                continue;
                            }
                            nArray3[n8][n7] = by6;
                            if (n7 >= 10) continue;
                            ++n7;
                        }
                        fd.eu();
                        dL.a().a(nArray2, nArray3);
                        return;
                    }
                    case 62: {
                        int n9;
                        int n10;
                        int n11;
                        byte by7 = du2.java_io_DataInputStream_a().readByte();
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        n3 = du2.java_io_DataInputStream_a().readInt();
                        int n12 = du2.java_io_DataInputStream_a().readInt();
                        int[][] nArray = new int[4][4];
                        int[][] nArray4 = new int[4][3];
                        for (n11 = 0; n11 < 4; ++n11) {
                            for (n10 = 0; n10 < 4; ++n10) {
                                nArray[n11][n10] = -1;
                                if (n10 >= 3) continue;
                                nArray4[n11][n10] = -1;
                            }
                        }
                        n11 = 0;
                        n10 = 0;
                        for (n9 = 0; n9 < 4; ++n9) {
                            byte by8;
                            for (int i2 = 0; i2 < 3 && (by8 = du2.java_io_DataInputStream_a().readByte()) != -2 && by8 != -1; ++i2) {
                                nArray4[n9][i2] = by8;
                            }
                        }
                        while (du2.java_io_DataInputStream_a().available() > 0) {
                            n9 = du2.java_io_DataInputStream_a().readByte();
                            if (n11 < 3 && n9 == -1) {
                                ++n11;
                                n10 = 0;
                                continue;
                            }
                            nArray[n11][n10] = n9;
                            if (n10 >= 3) continue;
                            ++n10;
                        }
                        dL.a().a(by7, n2, n3, nArray, nArray4, n12);
                        return;
                    }
                    case 63: {
                        byte by9 = du2.java_io_DataInputStream_a().readByte();
                        fd.eu();
                        dL.a().ay(by9);
                        return;
                    }
                    case 64: {
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
                        int n13 = 0;
                        if (bl2) {
                            n13 = du2.java_io_DataInputStream_a().readByte();
                        }
                        byte by10 = du2.java_io_DataInputStream_a().readByte();
                        fd.eu();
                        dL.a().a(bl2, n13, n2, by10);
                        return;
                    }
                    case 65: {
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        boolean bl3 = du2.java_io_DataInputStream_a().readBoolean();
                        boolean bl4 = du2.java_io_DataInputStream_a().readBoolean();
                        int[] nArray = new int[4];
                        int[] nArray5 = new int[12];
                        if (bl3) {
                            int n14;
                            for (n14 = 0; n14 < 4; ++n14) {
                                nArray[n14] = du2.java_io_DataInputStream_a().readInt();
                            }
                            for (n14 = 0; n14 < 12; ++n14) {
                                nArray5[n14] = -1;
                            }
                            n14 = 0;
                            while (du2.java_io_DataInputStream_a().available() > 0) {
                                nArray5[n14] = du2.java_io_DataInputStream_a().readByte();
                                ++n14;
                            }
                        }
                        fd.eu();
                        dL.a().a(bl3, nArray5, bl4, n2);
                        return;
                    }
                    case 67: {
                        boolean bl5 = du2.java_io_DataInputStream_a().readBoolean();
                        byte by11 = -1;
                        if (bl5) {
                            by11 = du2.java_io_DataInputStream_a().readByte();
                        }
                        fd.eu();
                        dL.a().a(bl5, by11);
                        return;
                    }
                    case 68: {
                        byte by12 = du2.java_io_DataInputStream_a().readByte();
                        fd.eu();
                        dL.a().r(by12);
                        return;
                    }
                    case 69: {
                        n2 = du2.java_io_DataInputStream_a().readInt();
                        int[] nArray = new int[4];
                        for (int i3 = 0; i3 < 4; ++i3) {
                            nArray[i3] = du2.java_io_DataInputStream_a().readInt();
                        }
                        dL.a().ax(n2);
                        return;
                    }
                    case 70: {
                        du2.java_io_DataInputStream_a().readInt();
                        dL.a().dz();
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

