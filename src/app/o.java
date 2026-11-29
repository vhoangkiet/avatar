package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class o
implements cS {
    public static o a;
    static {
    }

    @Override
    public final void void_a(du du2) {
        try {
            int n2 = du2.java_io_DataInputStream_a().readByte();
            int n3 = du2.java_io_DataInputStream_a().readByte();
            if (!s.a((byte)n2, (byte)n3)) {
                return;
            }
            switch (du2.bd) {
                case 20: {
                    byte by2;
                    m.var_m_a.F = by2 = du2.java_io_DataInputStream_a().readByte();
                    m.var_m_a.d(by2);
                    return;
                }
                case 21: {
                    byte by3 = du2.java_io_DataInputStream_a().readByte();
                    if (by3 == -1) {
                        m.var_m_a.ag();
                        m.var_m_a.var_boolean_p = false;
                        return;
                    }
                    if (by3 == -1) break;
                    for (n3 = 0; n3 < 6; ++n3) {
                        m.var_m_a.var_byte_arr_arr_c[by3][n3] = du2.java_io_DataInputStream_a().readByte();
                    }
                    m.var_m_a.e(by3);
                    return;
                }
                case 37: {
                    byte[] byArray = new byte[3];
                    for (n2 = 0; n2 < 3; ++n2) {
                        byArray[n2] = du2.java_io_DataInputStream_a().readByte();
                    }
                    m.var_m_a.h(byArray);
                    s.ar();
                    return;
                }
                case 49: {
                    return;
                }
                case 51: {
                    int[] nArray = new int[s.vec_s.size()];
                    for (n3 = 0; n3 < nArray.length; ++n3) {
                        nArray[n3] = du2.java_io_DataInputStream_a().readInt();
                    }
                    m.var_m_a.a(nArray);
                    return;
                }
                case 60: {
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    int n4 = du2.java_io_DataInputStream_a().readInt();
                    m.var_m_a.a(by4, by5, n4);
                    return;
                }
                case 62: {
                    n2 = du2.java_io_DataInputStream_a().readByte();
                    m.var_m_a.F = (byte)n2;
                    for (n3 = 0; n3 < s.vec_s.size(); ++n3) {
                        for (n2 = 0; n2 < 6; ++n2) {
                            m.var_m_a.var_byte_arr_arr_c[n3][n2] = du2.java_io_DataInputStream_a().readByte();
                        }
                    }
                    m.var_m_a.ae();
                }
                default: {
                    return;
                }
                case 65: {
                    n2 = du2.java_io_DataInputStream_a().readByte();
                    n3 = du2.java_io_DataInputStream_a().readByte();
                    byte by6 = du2.java_io_DataInputStream_a().readByte();
                    byte by7 = du2.java_io_DataInputStream_a().readByte();
                    if (n3 == by6 || by7 <= 0) break;
                    m.var_m_a.var_byte_arr_arr_c[n2][by6] = by7;
                    m.var_m_a.a((byte)n2, (byte)n3, by6);
                    return;
                }
                case 100: {
                    n2 = du2.java_io_DataInputStream_a().readByte();
                    m.var_m_a.c((byte)n2);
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

