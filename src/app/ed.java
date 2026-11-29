package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class ed
implements cS {
    public static ed a;
    static {
    }

    @Override
    public final void void_a(du du2) {
        try {
            switch (du2.bd) {
                case 1: {
                    int n2;
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        int n3;
                        dU[] dUArray = new dU[6];
                        for (n3 = 0; n3 < 6; ++n3) {
                            dUArray[n3] = new dU(this);
                            dUArray[n3].an = 0;
                            dUArray[n3].ag = du2.java_io_DataInputStream_a().readByte();
                            dUArray[n3].bm = du2.java_io_DataInputStream_a().readByte();
                            dUArray[n3].p = du2.java_io_DataInputStream_a().readShort();
                            dUArray[n3].az = du2.java_io_DataInputStream_a().readShort();
                        }
                        n3 = du2.java_io_DataInputStream_a().readShort();
                        ee.a().a(dUArray, (short)n3, false, true);
                        return;
                    }
                    if (!du2.java_io_DataInputStream_a().readBoolean()) {
                        int n4;
                        dU[] dUArray = new dU[6];
                        for (n4 = 0; n4 < 6; ++n4) {
                            dUArray[n4] = new dU(this);
                            dUArray[n4].an = 0;
                            dUArray[n4].ag = du2.java_io_DataInputStream_a().readByte();
                            dUArray[n4].p = du2.java_io_DataInputStream_a().readShort();
                            byte by2 = du2.java_io_DataInputStream_a().readByte();
                            dUArray[n4].t = new short[by2];
                            dUArray[n4].u = new short[by2];
                            for (int i2 = 0; i2 < by2; ++i2) {
                                dUArray[n4].t[i2] = du2.java_io_DataInputStream_a().readShort();
                                dUArray[n4].u[i2] = du2.java_io_DataInputStream_a().readShort();
                            }
                        }
                        n4 = du2.java_io_DataInputStream_a().readShort();
                        ee.a().aO = du2.java_io_DataInputStream_a().readShort();
                        ee.a().x = System.currentTimeMillis();
                        ee.a().a(dUArray, (short)n4, false, false);
                        return;
                    }
                    for (n2 = 0; n2 < 6; ++n2) {
                        byte by3 = du2.java_io_DataInputStream_a().readByte();
                        ee.a().var_dU_arr_a[n2].t = new short[by3];
                        ee.a().var_dU_arr_a[n2].u = new short[by3];
                        for (int i3 = 0; i3 < by3; ++i3) {
                            ee.a().var_dU_arr_a[n2].t[i3] = du2.java_io_DataInputStream_a().readShort();
                            ee.a().var_dU_arr_a[n2].u[i3] = du2.java_io_DataInputStream_a().readShort();
                            ee.a();
                        }
                    }
                    n2 = du2.java_io_DataInputStream_a().readShort();
                    ee.a().aO = du2.java_io_DataInputStream_a().readShort();
                    ee.a().x = System.currentTimeMillis();
                    ee.a().a(null, (short)n2, true, false);
                    return;
                }
                case 2: {
                    short s2 = du2.java_io_DataInputStream_a().readShort();
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    short s3 = du2.java_io_DataInputStream_a().readShort();
                    short s4 = du2.java_io_DataInputStream_a().readByte();
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    ee.a().a(s2, string, s3, (byte)s4, by4, by5);
                    return;
                }
                case 5: {
                    byte by6 = du2.java_io_DataInputStream_a().readByte();
                    int n5 = du2.java_io_DataInputStream_a().readInt();
                    for (int i4 = 0; i4 < ee.a().var_dU_arr_a.length; ++i4) {
                        if (by6 != ee.a().var_dU_arr_a[i4].ag) continue;
                        ee.a().var_dU_arr_a[i4].an = n5;
                        ee.a().by = (byte)i4;
                        break;
                    }
                    fd.eu();
                    return;
                }
                case 8: {
                    byte by7 = du2.java_io_DataInputStream_a().readByte();
                    short[] sArray = new short[by7];
                    String[] stringArray = new String[by7];
                    for (int i5 = 0; i5 < by7; ++i5) {
                        sArray[i5] = du2.java_io_DataInputStream_a().readShort();
                        stringArray[i5] = du2.java_io_DataInputStream_a().readUTF();
                    }
                    if (by7 > 0) {
                        fd.var_av_a = new aZ(this, sArray, stringArray);
                        return;
                    }
                    fd.eu();
                    return;
                }
                case 9: {
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    ee.a().r(string);
                    return;
                }
                case 10: {
                    ee.a().var_fb_a = new fb();
                    ee.a().var_fb_a.aI = du2.java_io_DataInputStream_a().readByte();
                    ee.a().var_fb_a.a = du2.java_io_DataInputStream_a().readUTF();
                    ee.a();
                    du2.java_io_DataInputStream_a().readByte();
                    ee.a().var_fb_a.hT = du2.java_io_DataInputStream_a().readInt();
                    ee.a().var_fb_a.hU = du2.java_io_DataInputStream_a().readInt();
                    ee.a().var_fb_a.hV = du2.java_io_DataInputStream_a().readInt();
                    ee.a().var_fb_a.hW = du2.java_io_DataInputStream_a().readInt();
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

