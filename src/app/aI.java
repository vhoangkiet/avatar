package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.Vector;
import main.GameMidlet;

public final class aI
extends cV
implements cS {
    public static aI a;
    static {
    }

    private static void a(b b2, du du2) throws IOException {
        b2.f = du2.java_io_DataInputStream_a().readInt();
        byte by2 = du2.java_io_DataInputStream_a().readByte();
        aJ.a(b2.g, (int)by2, null, b2);
        b2.g = by2;
        du2.java_io_DataInputStream_a().readByte();
        b2.h = du2.java_io_DataInputStream_a().readByte();
        b2.var_boolean_b = du2.java_io_DataInputStream_a().readBoolean();
        boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
        boolean bl3 = du2.java_io_DataInputStream_a().readBoolean();
        int n2 = -1;
        if (!bl2 && b2.var_boolean_arr_a[0]) {
            n2 = 0;
        }
        if (!bl3 && b2.var_boolean_arr_a[1]) {
            n2 = 13 * g.D;
        }
        if (n2 >= 0) {
            fd.a(0, b2.H, ((dE)b2).I - b2.aG, -1, v.a(0, n2, 9 * g.D, 13 * g.D, aJ.var_aT_m.r), -1);
        }
        b2.var_boolean_arr_a[0] = bl2;
        b2.var_boolean_arr_a[1] = bl3;
    }

    private static void b(du du2) throws IOException {
        short s2;
        int n2;
        byte by2;
        byte by3;
        int n3 = du2.java_io_DataInputStream_a().readInt();
        Vector<C> vector = new Vector<C>();
        Vector<C> vector2 = new Vector<C>();
        int n4 = 0;
        if (n3 != -1) {
            C dE2;
            n4 = du2.java_io_DataInputStream_a().readByte();
            for (by3 = 0; by3 < n4; ++by3) {
                dE2 = new C();
                dE2.bh = du2.java_io_DataInputStream_a().readByte();
                if (dE2.bh == -1) {
                    vector.addElement(dE2);
                    continue;
                }
                app.aI.a(dE2, du2);
                vector.addElement(dE2);
            }
            by2 = du2.java_io_DataInputStream_a().readByte();
            if (dk.dR != 24 || GameMidlet.l.ag != n3) {
                B.aa = (byte)0;
                ay.ao = (byte)0;
                F.bn = 0;
                aJ.J.removeAllElements();
            }
            for (by3 = 0; by3 < by2; ++by3) {
                b bObj = null;
                n2 = du2.java_io_DataInputStream_a().readByte();
                int n5 = aJ.J.size();
                if (dk.dR == 24 && n5 != 0 && n5 == by2) {
                    aJ.b_a(by3);
                    bObj = (b)aJ.J.elementAt(by3);
                } else {
                    d d2 = aG.d_a(n2);
                    if (n2 != -1) {
                        switch (d2.h) {
                            case 1: {
                                bObj = new F(by3, (byte)n2, (byte)0);
                                break;
                            }
                            case 2: {
                                bObj = new B(by3, (byte)n2);
                                break;
                            }
                            case 3: {
                                bObj = new ay(by3, (byte)n2);
                                break;
                            }
                            case 4: {
                                bObj = new aN(by3, (byte)n2, (byte)0);
                            }
                        }
                    }
                }
                if (n2 == -1 || bObj == null) continue;
                bObj.var_byte_c = (byte)n2;
                aI.a(bObj, du2);
                ((Vector)vector2).addElement(bObj);
            }
        }
        by2 = du2.java_io_DataInputStream_a().readByte();
        by3 = du2.java_io_DataInputStream_a().readByte();
        aJ.var_eq_a = new eq();
        new eq().aR = du2.java_io_DataInputStream_a().readShort();
        aJ.var_eq_a.al = du2.java_io_DataInputStream_a().readShort();
        aJ.var_eq_a.aS = du2.java_io_DataInputStream_a().readShort();
        aJ.var_eq_a.aT = du2.java_io_DataInputStream_a().readShort();
        du2.java_io_DataInputStream_a().readShort();
        du2.java_io_DataInputStream_a().readShort();
        aJ.var_eq_a.ha = du2.java_io_DataInputStream_a().readShort() * 60;
        aJ.var_eq_a.i = System.currentTimeMillis();
        for (s2 = 0; s2 < n4; ++s2) {
            ((C)vector.elementAt((int)s2)).a = du2.java_io_DataInputStream_a().readByte();
            ((C)vector.elementAt((int)s2)).bj = s2 + 1;
        }
        s2 = 0;
        n2 = 0;
        if (du2.java_io_DataInputStream_a().available() > 0) {
            s2 = du2.java_io_DataInputStream_a().readShort();
            n2 = du2.java_io_DataInputStream_a().readShort() * 60;
        }
        aJ.aJ_a().a(n3, vector, vector2, by2, by3, s2, n2);
    }

    private static void a(C c2, du du2) throws IOException {
        short s2 = du2.java_io_DataInputStream_a().readShort();
        aJ.a(c2.K, (int)s2, c2, null);
        c2.K = s2;
        c2.g = c2.K * 60;
        byte by2 = du2.java_io_DataInputStream_a().readByte();
        aJ.a(c2.ad, (int)by2, c2, null);
        c2.ad = by2;
        c2.ac = du2.java_io_DataInputStream_a().readByte();
        c2.F = du2.java_io_DataInputStream_a().readBoolean();
        boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
        int n2 = -1;
        if (!bl2 && c2.G) {
            n2 = 0;
        }
        c2.G = bl2;
        boolean bl3 = du2.java_io_DataInputStream_a().readBoolean();
        if (!bl3 && c2.H) {
            n2 = 9 * g.D;
        }
        c2.H = bl3;
        if (n2 >= 0) {
            fd.a(0, c2.bf * dk.C + 11, c2.bg * dk.C, -1, v.a(0, n2, 13 * g.D, 9 * g.D, aJ.var_aT_i.r), -1);
        }
    }

    private static boolean j() {
        if (dk.dR != 24 && dk.dR != 53) {
            return true;
        }
        return false;
    }

    @Override
    public final void void_a(du du2) {
        try {
            hh.bx(du2.bd);
            switch (du2.bd) {
                case 51: {
                    int n2;
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    short[] sArray = new short[by2];
                    short[] sArray2 = new short[by2];
                    for (n2 = 0; n2 < by2; ++n2) {
                        sArray[n2] = du2.java_io_DataInputStream_a().readShort();
                        sArray2[n2] = du2.java_io_DataInputStream_a().readShort();
                    }
                    n2 = du2.java_io_DataInputStream_a().readInt();
                    int n3 = du2.java_io_DataInputStream_a().readInt();
                    aG.a(by2, sArray2, n2, n3);
                    return;
                }
                default: {
                    return;
                }
                case 54: {
                    short s2 = du2.java_io_DataInputStream_a().readShort();
                    short s3 = du2.java_io_DataInputStream_a().readShort();
                    int n4 = du2.java_io_DataInputStream_a().readUnsignedShort();
                    byte[] byArray = new byte[n4];
                    for (int i2 = 0; i2 < n4; ++i2) {
                        byArray[i2] = du2.java_io_DataInputStream_a().readByte();
                    }
                    aG.a(s2, s3, byArray);
                    return;
                }
                case 55: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    aG.d(byArray);
                    return;
                }
                case 56: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    aG.l(byArray);
                    return;
                }
                case 60: {
                    df df2;
                    int n5;
                    df df3;
                    int n6;
                    int n7;
                    short s4 = du2.java_io_DataInputStream_a().readByte();
                    Vector<df> vector = new Vector<df>();
                    Vector<df> vector2 = new Vector<df>();
                    for (n7 = 0; n7 < s4; ++n7) {
                        df df4 = new df();
                        new df().V = du2.java_io_DataInputStream_a().readByte();
                        df4.l = du2.java_io_DataInputStream_a().readShort();
                        if (df4.V > 100) {
                            vector2.addElement(df4);
                            continue;
                        }
                        vector.addElement(df4);
                    }
                    byte by3 = du2.java_io_DataInputStream_a().readByte();
                    Vector<df> vector3 = new Vector<df>();
                    for (n6 = 0; n6 < by3; ++n6) {
                        df3 = new df();
                        new df().V = du2.java_io_DataInputStream_a().readByte();
                        df3.l = du2.java_io_DataInputStream_a().readShort();
                        vector3.addElement(df3);
                    }
                    GameMidlet.l.var_int_arr_b[0] = du2.java_io_DataInputStream_a().readInt();
                    GameMidlet.l.var_short_g = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.l.var_byte_s = du2.java_io_DataInputStream_a().readByte();
                    s4 = du2.java_io_DataInputStream_a().readByte();
                    vector2 = new Vector();
                    for (n7 = 0; n7 < s4; ++n7) {
                        df3 = new df();
                        new df().V = du2.java_io_DataInputStream_a().readShort();
                        df3.l = du2.java_io_DataInputStream_a().readShort();
                        vector2.addElement(df3);
                    }
                    by3 = du2.java_io_DataInputStream_a().readByte();
                    Vector<df> vector4 = new Vector<df>();
                    for (n6 = 0; n6 < by3; ++n6) {
                        df df5 = new df();
                        new df().V = du2.java_io_DataInputStream_a().readShort();
                        df5.l = du2.java_io_DataInputStream_a().readShort();
                        vector4.addElement(df5);
                    }
                    s4 = du2.java_io_DataInputStream_a().readByte();
                    int n8 = du2.java_io_DataInputStream_a().readInt();
                    boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
                    GameMidlet.l.var_short_g = du2.java_io_DataInputStream_a().readShort();
                    GameMidlet.l.var_byte_s = du2.java_io_DataInputStream_a().readByte();
                    by3 = du2.java_io_DataInputStream_a().readByte();
                    vector3.removeAllElements();
                    for (n5 = 0; n5 < by3; ++n5) {
                        df2 = new df();
                        new df().V = du2.java_io_DataInputStream_a().readShort();
                        df2.l = du2.java_io_DataInputStream_a().readInt();
                        vector3.addElement(df2);
                    }
                    vector4.removeAllElements();
                    by3 = du2.java_io_DataInputStream_a().readByte();
                    for (n5 = 0; n5 < by3; ++n5) {
                        df2 = new df();
                        new df().V = du2.java_io_DataInputStream_a().readShort();
                        System.out.println("pppppppp: " + df2.V + "    " + df2.l);
                        df2.l = du2.java_io_DataInputStream_a().readInt();
                        vector4.addElement(df2);
                    }
                    aJ.aJ_a();
                    aJ.a(vector, vector3, vector2, vector4, (byte)s4, n8, bl2);
                    if (aG.X != 0 || !aI.j() || dk.dR == 25) break;
                    aG.be();
                    dP.a().N(25, 0);
                    aJ.bf();
                    aJ.aJ_a().c(GameMidlet.l.ag, false);
                    return;
                }
                case 61: {
                    aI.b(du2);
                    return;
                }
                case 62: {
                    df df6 = new df();
                    new df().V = du2.java_io_DataInputStream_a().readShort();
                    df6.l = du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readInt();
                    du2.java_io_DataInputStream_a().readByte();
                    int n9 = du2.java_io_DataInputStream_a().readInt();
                    int n10 = du2.java_io_DataInputStream_a().readInt();
                    int n11 = du2.java_io_DataInputStream_a().readInt();
                    aJ.aJ_a();
                    aJ.a(df6, n9, n10, n11);
                    return;
                }
                case 63: {
                    int n12 = du2.java_io_DataInputStream_a().readInt();
                    int n13 = du2.java_io_DataInputStream_a().readInt();
                    short s5 = du2.java_io_DataInputStream_a().readShort();
                    aJ.aJ_a().a(n12, n13, s5);
                    return;
                }
                case 64: {
                    du2.java_io_DataInputStream_a().readInt();
                    short s6 = du2.java_io_DataInputStream_a().readByte();
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    aJ.aJ_a().o(s6, by4);
                    return;
                }
                case 65: {
                    df df7;
                    du2.java_io_DataInputStream_a().readByte();
                    short s7 = du2.java_io_DataInputStream_a().readShort();
                    if (aJ.aH_a(s7) == null || (df7 = df.a(aJ.B, s7)) == null) break;
                    df7.l -= 1;
                    if (df7.l > 0) break;
                    aJ.B.removeElement(df7);
                    return;
                }
                case 66: {
                    short s8 = du2.java_io_DataInputStream_a().readByte();
                    short s9 = du2.java_io_DataInputStream_a().readShort();
                    aJ.aJ_a();
                    aJ.p(s8, s9);
                    return;
                }
                case 67: {
                    aJ.aJ_a();
                    du2.java_io_DataInputStream_a().readInt();
                    aJ.bs();
                    return;
                }
                case 69: {
                    aJ.aJ_a();
                    aJ.h(du2.java_io_DataInputStream_a().readUTF());
                    return;
                }
                case 70: {
                    int n14 = du2.java_io_DataInputStream_a().readInt();
                    int n15 = du2.java_io_DataInputStream_a().readInt();
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    int n16 = du2.java_io_DataInputStream_a().readInt();
                    int n17 = du2.java_io_DataInputStream_a().readInt();
                    int n18 = du2.java_io_DataInputStream_a().readInt();
                    aJ.aJ_a();
                    aJ.a(n14, n15, by5, string, n16, n17, n18);
                    return;
                }
                case 71: {
                    df df8 = new df();
                    new df().V = du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readInt();
                    du2.java_io_DataInputStream_a().readByte();
                    int n19 = du2.java_io_DataInputStream_a().readInt();
                    int n20 = du2.java_io_DataInputStream_a().readInt();
                    int n21 = du2.java_io_DataInputStream_a().readInt();
                    aJ.aJ_a();
                    aJ.a(df8, n19, n20, n21);
                    return;
                }
                case 72: {
                    short s10 = du2.java_io_DataInputStream_a().readByte();
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    aJ.aJ_a().a((byte)s10, string);
                    return;
                }
                case 73: {
                    du2.java_io_DataInputStream_a().readInt();
                    short s11 = du2.java_io_DataInputStream_a().readByte();
                    int n22 = du2.java_io_DataInputStream_a().readInt();
                    aJ.aJ_a();
                    aJ.s(s11, n22);
                    return;
                }
                case 74: {
                    short s12 = du2.java_io_DataInputStream_a().readByte();
                    short s13 = du2.java_io_DataInputStream_a().readShort();
                    aJ.aJ_a();
                    aJ.q(s12, s13);
                    return;
                }
                case 75: {
                    int n23 = du2.java_io_DataInputStream_a().readInt();
                    int n24 = du2.java_io_DataInputStream_a().readInt();
                    GameMidlet.l.e(n23);
                    GameMidlet.l.var_int_arr_b[1] = n24;
                    fd.w(du2.java_io_DataInputStream_a().readUTF());
                    return;
                }
                case 76: {
                    aX.void_c(du2);
                    return;
                }
                case 77: {
                    aX.d(du2);
                    return;
                }
                case 78: {
                    if (aI.j()) {
                        return;
                    }
                    byte by6 = du2.java_io_DataInputStream_a().readByte();
                    C c2 = (C)aJ.D.elementAt(by6);
                    ((C)aJ.D.elementAt(by6)).bh = du2.java_io_DataInputStream_a().readByte();
                    aI.a(c2, du2);
                    aJ.aJ_a().C(by6);
                    return;
                }
                case 79: {
                    if (aI.j()) {
                        return;
                    }
                    byte by7 = du2.java_io_DataInputStream_a().readByte();
                    byte by8 = du2.java_io_DataInputStream_a().readByte();
                    if (by8 == -1) {
                        return;
                    }
                    b b2 = aJ.b_a(by7);
                    aJ.b_a(by7).var_byte_c = by8;
                    aI.a(b2, du2);
                    aJ.aJ_a();
                    aJ.bp();
                    return;
                }
                case 80: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        String string = du2.java_io_DataInputStream_a().readUTF();
                        Vector<G> vector = new Vector<G>();
                        vector.addElement(new G(et.aD, 3, aJ.var_aJ_a));
                        vector.addElement(new G(et.aE, 4, aJ.var_aJ_a));
                        vector.addElement(fd.ah);
                        fd.a(string, vector);
                        return;
                    }
                    du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readInt();
                    int n25 = du2.java_io_DataInputStream_a().readInt();
                    int n26 = du2.java_io_DataInputStream_a().readInt();
                    int n27 = du2.java_io_DataInputStream_a().readInt();
                    GameMidlet.l.a(n25, n26, n27);
                    fd.cfr_renamed_1 = 1;
                    aJ.aJ_a().c(GameMidlet.l.ag, true);
                    aJ.ac = true;
                    return;
                }
                case 81: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        String string = du2.java_io_DataInputStream_a().readUTF();
                        Vector<G> vector = new Vector<G>();
                        vector.addElement(new G(et.aD, 5, aJ.var_aJ_a));
                        vector.addElement(new G(et.aE, 6, aJ.var_aJ_a));
                        vector.addElement(fd.ah);
                        fd.a(string, vector);
                        return;
                    }
                    du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readInt();
                    fd.cfr_renamed_1 = 1;
                    System.out.println("UPDATE_FARM_FISH: " + du2.java_io_DataInputStream_a().available());
                    int n28 = du2.java_io_DataInputStream_a().readInt();
                    int n29 = du2.java_io_DataInputStream_a().readInt();
                    int n30 = du2.java_io_DataInputStream_a().readInt();
                    System.out.println("");
                    GameMidlet.l.a(n28, n29, n30);
                    aJ.aJ_a().c(GameMidlet.l.ag, true);
                    aJ.ac = true;
                    return;
                }
                case 82: {
                    short s14 = du2.java_io_DataInputStream_a().readShort();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    aG.var_java_util_Hashtable_c.put(String.valueOf(s14), new cZ(v.javax_microedition_lcdui_Image_a(byArray)));
                    return;
                }
                case 83: {
                    if (!du2.java_io_DataInputStream_a().readBoolean()) break;
                    aJ.var_eq_a.al = du2.java_io_DataInputStream_a().readShort();
                    aJ.var_eq_a.aR = (short)(aJ.var_eq_a.aR + 1);
                    return;
                }
                case 84: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        fd.a(du2.java_io_DataInputStream_a().readUTF(), 7, aJ.var_aJ_a);
                        return;
                    }
                    int n31 = du2.java_io_DataInputStream_a().readInt();
                    short s15 = du2.java_io_DataInputStream_a().readShort();
                    int n32 = 0;
                    GameMidlet.l.var_int_arr_b[n32] = GameMidlet.l.var_int_arr_b[n32] - n31;
                    aJ.var_eq_a.ha = s15 * 60;
                    aJ.var_eq_a.i = System.currentTimeMillis();
                    fd.b(-n31, GameMidlet.l.H, ((dE)GameMidlet.l).I, -1, -1);
                    return;
                }
                case 85: {
                    short s16 = du2.java_io_DataInputStream_a().readShort();
                    short s17 = du2.java_io_DataInputStream_a().readShort();
                    aJ.aJ_a();
                    aJ.a(s16, s17);
                    return;
                }
                case 86: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        fd.a(du2.java_io_DataInputStream_a().readUTF(), 8, aJ.var_aJ_a);
                        return;
                    }
                    du2.java_io_DataInputStream_a().readInt();
                    aJ.var_eq_a.al = du2.java_io_DataInputStream_a().readShort();
                    aJ.var_eq_a.ha = 0;
                    aJ.var_eq_a.aR = (short)(aJ.var_eq_a.aR + 1);
                    int n33 = du2.java_io_DataInputStream_a().readInt();
                    int n34 = du2.java_io_DataInputStream_a().readInt();
                    i i3 = GameMidlet.l;
                    i3.a(i3.var_int_arr_b[0], n33, n34);
                    return;
                }
                case 90: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        String string = du2.java_io_DataInputStream_a().readUTF();
                        Vector<G> vector = new Vector<G>();
                        vector.addElement(new G(et.aD, 9, aJ.var_aJ_a));
                        vector.addElement(new G(et.aE, 10, aJ.var_aJ_a));
                        vector.addElement(fd.ah);
                        fd.a(string, vector);
                        return;
                    }
                    du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readInt();
                    byte by9 = du2.java_io_DataInputStream_a().readByte();
                    fd.w(du2.java_io_DataInputStream_a().readUTF());
                    ((C)aJ.D.elementAt((int)by9)).a = (byte)(((C)aJ.D.elementAt((int)by9)).a + 1);
                    aJ.aJ_a().a(aJ.co, aJ.D, aJ.J, aJ.ay, aJ.az, aJ.ah, aJ.cB);
                    int n35 = du2.java_io_DataInputStream_a().readInt();
                    int n36 = du2.java_io_DataInputStream_a().readInt();
                    i i4 = GameMidlet.l;
                    i4.a(i4.var_int_arr_b[0], n35, n36);
                    return;
                }
                case 91: {
                    short s18 = du2.java_io_DataInputStream_a().readShort();
                    if (s18 == -1) {
                        aJ.ah = (short)0;
                    } else {
                        short s19 = du2.java_io_DataInputStream_a().readShort();
                        aJ.ah = s18;
                        aJ.cB = s19 * 60;
                    }
                    fd.eu();
                    return;
                }
                case 92: {
                    aR aR2 = aG.a(aJ.ah);
                    aH aH2 = aJ.aH_a(aR2.al);
                    df df9 = aJ.b(aR2.al);
                    if (df9 != null) {
                        df9.l += 1;
                    } else {
                        df df10 = new df();
                        new df().V = aR2.al;
                        df10.l = 1;
                        aJ.F.addElement(df10);
                    }
                    fd.a(0, aJ.cD, aJ.cE, -1, 0, aH2.ag, -1);
                    aJ.ah = (short)0;
                    return;
                }
                case 93: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        fd.a(du2.java_io_DataInputStream_a().readUTF(), 11, aJ.var_aJ_a);
                        return;
                    }
                    int n37 = du2.java_io_DataInputStream_a().readInt();
                    int n38 = 2;
                    GameMidlet.l.var_int_arr_b[n38] = GameMidlet.l.var_int_arr_b[n38] - n37;
                    aJ.cB = 0;
                    int n39 = du2.java_io_DataInputStream_a().readInt();
                    int n40 = du2.java_io_DataInputStream_a().readInt();
                    i i5 = GameMidlet.l;
                    i5.a(i5.var_int_arr_b[0], n39, n40);
                    return;
                }
                case 94: {
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        String string = du2.java_io_DataInputStream_a().readUTF();
                        Vector<G> vector = new Vector<G>();
                        vector.addElement(new G(et.aD, 13, aJ.var_aJ_a));
                        vector.addElement(new G(et.aE, 14, aJ.var_aJ_a));
                        vector.addElement(fd.ah);
                        fd.a(string, vector);
                        return;
                    }
                    byte by10 = du2.java_io_DataInputStream_a().readByte();
                    int n41 = du2.java_io_DataInputStream_a().readInt();
                    if (by10 == 1) {
                        int n42 = 0;
                        GameMidlet.l.var_int_arr_b[n42] = GameMidlet.l.var_int_arr_b[n42] - n41;
                    } else {
                        int n43 = 2;
                        GameMidlet.l.var_int_arr_b[n43] = GameMidlet.l.var_int_arr_b[n43] - n41;
                    }
                    du2.java_io_DataInputStream_a().readInt();
                    aJ.ax = (byte)(aJ.ax + 1);
                    fd.w(du2.java_io_DataInputStream_a().readUTF());
                    aJ.aJ_a().a(aJ.co, aJ.D, aJ.J, aJ.ay, aJ.az, aJ.ah, aJ.cB);
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        finally {
            gw.bx(du2.bd);
        }
    }

}

