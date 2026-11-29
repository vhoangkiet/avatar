package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class aX
extends cV
implements cR {
    private static aX var_aX_a;
    public cS var_cS_a;
    private aW var_aW_a = new aW();
    static {
    }

    private static Vector java_util_Vector_c(du du2) {
        try {
            byte by2 = du2.java_io_DataInputStream_a().readByte();
            Vector<_do> vector = new Vector<_do>();
            System.out.println("size item: ".concat(String.valueOf(by2)));
            for (int i2 = 0; i2 < by2; ++i2) {
                _do do_ = new _do();
                new _do().aE = du2.java_io_DataInputStream_a().readByte();
                do_.aj = du2.java_io_DataInputStream_a().readShort();
                do_.b = du2.java_io_DataInputStream_a().readByte();
                do_.ae = du2.java_io_DataInputStream_a().readShort();
                do_.af = du2.java_io_DataInputStream_a().readShort();
                byte by3 = du2.java_io_DataInputStream_a().readByte();
                do_.ah = new Vector();
                for (int i3 = 0; i3 < by3; ++i3) {
                    h h2 = new h();
                    new h().H = du2.java_io_DataInputStream_a().readByte();
                    h2.I = du2.java_io_DataInputStream_a().readByte();
                    do_.ah.addElement(h2);
                }
                vector.addElement(do_);
            }
            return vector;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    public static void void_c(du du2) throws IOException {
        int n2 = du2.java_io_DataInputStream_a().readInt();
        short s2 = du2.java_io_DataInputStream_a().readShort();
        short s3 = du2.java_io_DataInputStream_a().readShort();
        byte by2 = du2.java_io_DataInputStream_a().readByte();
        short s4 = 0;
        if (du2.java_io_DataInputStream_a().available() > 0) {
            s4 = du2.java_io_DataInputStream_a().readShort();
        }
        dp.a();
        dp.a(n2, s2, (int)s3, (int)by2, s4);
    }

    @Override
    public final void bI() {
        System.out.println("onDisconnected");
        fd.eu();
        GameMidlet.im = 8;
        if (fd.var_dF_e != dl.b) {
            fd.b(et.bN, new fC());
        } else {
            fd.w(et.bN);
        }
        fd.var_ds_a = null;
        bb.var_bb_a = null;
        dw.var_dw_a = null;
        eo.var_eo_a.dQ();
        if (((g)E.a()).a.var_be_a != null) {
            ((g)E.a()).a.var_be_a.aT();
        }
        aG.U();
        fx.fs();
    }

    private static Vector b(du du2) {
        try {
            byte by2 = du2.java_io_DataInputStream_a().readByte();
            System.out.println("readMapItemaaaa: ".concat(String.valueOf(by2)));
            Vector<dn> vector = new Vector<dn>();
            for (int i2 = 0; i2 < by2; ++i2) {
                dn dn2 = new dn();
                new dn().fc = du2.java_io_DataInputStream_a().readByte();
                dn2.aD = du2.java_io_DataInputStream_a().readByte();
                dn2.H = du2.java_io_DataInputStream_a().readByte();
                dn2.I = du2.java_io_DataInputStream_a().readByte();
                dn2.aB = true;
                vector.addElement(dn2);
            }
            return vector;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static Vector java_util_Vector_a(du du2) {
        Vector<n> vector = new Vector<n>();
        try {
            int n2;
            int n3;
            int n4;
            byte by2 = du2.java_io_DataInputStream_a().readByte();
            for (n4 = 0; n4 < by2; ++n4) {
                i i2 = new i();
                new i().ag = du2.java_io_DataInputStream_a().readInt();
                i2.a(du2.java_io_DataInputStream_a().readUTF());
                n3 = du2.java_io_DataInputStream_a().readByte();
                for (n2 = 0; n2 < n3; ++n2) {
                    short s2 = du2.java_io_DataInputStream_a().readShort();
                    i2.a(new el(s2));
                }
                i2.H = du2.java_io_DataInputStream_a().readShort();
                ((dE)i2).I = du2.java_io_DataInputStream_a().readShort();
                i2.var_byte_u = du2.java_io_DataInputStream_a().readByte();
                vector.addElement(i2);
            }
            fx.l(vector);
            for (n4 = 0; n4 < by2; ++n4) {
                ((n)((i)vector.elementAt((int)n4))).N = du2.java_io_DataInputStream_a().readByte();
            }
            for (n4 = 0; n4 < by2; ++n4) {
                ((i)vector.elementAt((int)n4)).var_short_o = (byte)(100 - du2.java_io_DataInputStream_a().readByte());
            }
            for (n4 = 0; n4 < by2; ++n4) {
                ((i)vector.elementAt((int)n4)).var_short_p = du2.java_io_DataInputStream_a().readShort();
            }
            byte by3 = du2.java_io_DataInputStream_a().readByte();
            for (n2 = 0; n2 < by3; ++n2) {
                az az2 = new az();
                new az().i = du2.java_io_DataInputStream_a().readByte();
                az2.S = du2.java_io_DataInputStream_a().readShort();
                az2.ck = du2.java_io_DataInputStream_a().readInt();
                az2.H = du2.java_io_DataInputStream_a().readShort();
                ((dE)az2).I = du2.java_io_DataInputStream_a().readShort();
                vector.addElement(az2);
            }
            dk.aa = null;
            n2 = 0;
            if (du2.java_io_DataInputStream_a().available() > 0) {
                n2 = du2.java_io_DataInputStream_a().readByte();
            }
            if (n2 > 0) {
                dk.aa = new Vector();
                for (n3 = 0; n3 < n2; ++n3) {
                    h h2 = new h();
                    new h().J = du2.java_io_DataInputStream_a().readShort();
                    h2.H = du2.java_io_DataInputStream_a().readShort();
                    h2.I = du2.java_io_DataInputStream_a().readShort();
                    h2.e = du2.java_io_DataInputStream_a().readByte();
                    dk.aa.addElement(h2);
                }
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return vector;
    }

    public static aX a() {
        if (var_aX_a == null) {
            var_aX_a = new aX();
        }
        return var_aX_a;
    }

    @Override
    public final void void_a(du du2) {
        Object object;
        int n2;
        int n3;
        int n4;
        int n5;
        String string;
        try {
            block2 : switch (du2.bd) {
                case -107: {
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    String string2 = null;
                    String[] stringArray = null;
                    String[] stringArray2 = null;
                    String[] stringArray3 = null;
                    short[] sArray = null;
                    short[] sArray2 = null;
                    short[] sArray3 = null;
                    int[] nArray = null;
                    if (by2 == 0) {
                        string2 = du2.java_io_DataInputStream_a().readUTF();
                        short s2 = du2.java_io_DataInputStream_a().readShort();
                        stringArray = new String[s2];
                        sArray = new short[s2];
                        stringArray2 = new String[s2];
                        stringArray3 = new String[s2];
                        sArray2 = new short[s2];
                        sArray3 = new short[s2];
                        for (int i2 = 0; i2 < s2; ++i2) {
                            sArray2[i2] = du2.java_io_DataInputStream_a().readShort();
                            sArray[i2] = du2.java_io_DataInputStream_a().readShort();
                            sArray3[i2] = du2.java_io_DataInputStream_a().readShort();
                            stringArray[i2] = du2.java_io_DataInputStream_a().readUTF();
                            stringArray2[i2] = du2.java_io_DataInputStream_a().readUTF();
                            stringArray3[i2] = du2.java_io_DataInputStream_a().readUTF();
                        }
                    } else if (by2 == 1) {
                        string2 = du2.java_io_DataInputStream_a().readUTF();
                        short s3 = du2.java_io_DataInputStream_a().readShort();
                        sArray2 = new short[s3];
                        stringArray = new String[s3];
                        sArray = new short[s3];
                        nArray = new int[s3];
                        stringArray3 = new String[s3];
                        sArray3 = new short[s3];
                        stringArray2 = new String[s3];
                        for (int i3 = 0; i3 < s3; ++i3) {
                            sArray2[i3] = du2.java_io_DataInputStream_a().readShort();
                            stringArray[i3] = du2.java_io_DataInputStream_a().readUTF();
                            stringArray2[i3] = du2.java_io_DataInputStream_a().readUTF();
                            sArray[i3] = du2.java_io_DataInputStream_a().readShort();
                            sArray3[i3] = du2.java_io_DataInputStream_a().readShort();
                            nArray[i3] = du2.java_io_DataInputStream_a().readInt();
                            stringArray3[i3] = du2.java_io_DataInputStream_a().readUTF();
                        }
                    }
                    bb.bb_a().a(by2, string2, stringArray, sArray, sArray2, stringArray2, stringArray3, nArray, sArray3);
                    return;
                }
                case -105: {
                    byte by3 = du2.java_io_DataInputStream_a().readByte();
                    Vector<N> vector = new Vector<N>();
                    for (int i4 = 0; i4 < by3; ++i4) {
                        short s4 = du2.java_io_DataInputStream_a().readShort();
                        String string3 = du2.java_io_DataInputStream_a().readUTF();
                        N n6 = new N(this, string3, new bH(this, i4), s4);
                        vector.addElement(n6);
                    }
                    fd.eu();
                    if (gF.c(vector)) {
                        return;
                    }
                    aJ.aJ_a();
                    aJ.e(vector);
                    break;
                }
                case -103: {
                    i i5 = dk.b(du2.java_io_DataInputStream_a().readInt());
                    if (du2.java_io_DataInputStream_a().readByte() == 0) {
                        i5.var_short_p = du2.java_io_DataInputStream_a().readShort();
                        break;
                    }
                    i5.var_short_s = du2.java_io_DataInputStream_a().readShort();
                    break;
                }
                case -102: {
                    int n7 = du2.java_io_DataInputStream_a().readInt();
                    int n8 = du2.java_io_DataInputStream_a().readInt();
                    i i6 = dI.aQ ? s.i_a(n7) : dk.b(n7);
                    if (i6 != null) {
                        i6.var_int_arr_b[3] = n8;
                    }
                    return;
                }
                case -101: {
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    short s5 = du2.java_io_DataInputStream_a().readShort();
                    if (by4 == 1) {
                        er er2 = new er();
                        new er().he = s5;
                        er2.O = du2.java_io_DataInputStream_a().readUTF();
                        er2.cI = du2.java_io_DataInputStream_a().readShort();
                        er2.fc = du2.java_io_DataInputStream_a().readByte();
                        dp.ak.addElement(er2);
                        if (fd.var_dF_e == eb.a()) {
                            eb.a().i();
                        }
                        if (dk.var_dE_a != null) {
                            dm.a().cB();
                            break;
                        }
                        dm.a().cC();
                        break;
                    }
                    for (int i7 = 0; i7 < dp.ak.size(); ++i7) {
                        if (((er)dp.ak.elementAt((int)i7)).he != s5) continue;
                        dp.ak.removeElementAt(i7);
                        break block2;
                    }
                    break;
                }
                case -99: {
                    Object object2;
                    int n9;
                    byte by4;
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    byte by6 = du2.java_io_DataInputStream_a().readByte();
                    Vector<Object> vector = new Vector<Object>();
                    for (n9 = 0; n9 < by6; ++n9) {
                        int n10;
                        object2 = new i();
                        new i().ag = du2.java_io_DataInputStream_a().readInt();
                        ((i)object2).a(du2.java_io_DataInputStream_a().readUTF());
                        byte by7 = du2.java_io_DataInputStream_a().readByte();
                        for (n10 = 0; n10 < by7; ++n10) {
                            ((i)object2).a(new el(du2.java_io_DataInputStream_a().readShort()));
                        }
                        ((dE)object2).H = du2.java_io_DataInputStream_a().readShort();
                        ((dE)object2).I = du2.java_io_DataInputStream_a().readShort();
                        ((i)object2).var_byte_u = du2.java_io_DataInputStream_a().readByte();
                        ((i)object2).var_short_o = (byte)(100 - du2.java_io_DataInputStream_a().readByte());
                        ((i)object2).var_short_p = du2.java_io_DataInputStream_a().readShort();
                        by4 = du2.java_io_DataInputStream_a().readByte();
                        ((i)object2).var_java_lang_String_arr_a = new String[by4];
                        for (n10 = 0; n10 < by4; ++n10) {
                            ((i)object2).var_java_lang_String_arr_a[n10] = du2.java_io_DataInputStream_a().readUTF();
                        }
                        vector.addElement(object2);
                    }
                    n9 = du2.java_io_DataInputStream_a().readShort();
                    object2 = null;
                    Vector vector2 = null;
                    if (n9 > 0) {
                        object2 = aX.java_util_Vector_c(du2);
                        vector2 = aX.b(du2);
                    }
                    fx.l(vector);
                    dp.a().a(by5, vector, (Vector)object2, vector2);
                    break;
                }
                case -98: {
                    short s6 = du2.java_io_DataInputStream_a().readShort();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.d.put(String.valueOf(s6), new cZ(v.javax_microedition_lcdui_Image_a(byArray)));
                    return;
                }
                case -97: {
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    dQ dQ2 = (dQ)app.j.a(byArray, true).elementAt(0);
                    j.var_java_util_Hashtable_e.put("" + dQ2.aH, dQ2);
                    for (int i8 = 0; i8 < dk.Y.size(); ++i8) {
                        dE dE2 = (dE)dk.Y.elementAt(i8);
                        if (dE2.bi != 0) continue;
                        ((i)dE2).v();
                    }
                    return;
                }
                case -96: {
                    fd.eu();
                    dp.a().cM();
                    dJ.a().S();
                    dJ.a().fs = 0;
                    return;
                }
                case -94: {
                    byte by8 = du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    fd.var_dk_a.a(by8, byArray);
                    return;
                }
                case -93: {
                    int n11;
                    byte by9 = du2.java_io_DataInputStream_a().readByte();
                    byte by10 = du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readShort();
                    byte by11 = du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    short[] sArray = null;
                    byte by12 = du2.java_io_DataInputStream_a().readByte();
                    if (by12 > 0) {
                        sArray = new short[by12];
                        for (n11 = 0; n11 < by12; ++n11) {
                            sArray[n11] = du2.java_io_DataInputStream_a().readShort();
                        }
                    }
                    n11 = du2.java_io_DataInputStream_a().readShort();
                    Image image = null;
                    if (n11 > 0) {
                        byte[] byArray2 = new byte[n11];
                        du2.java_io_DataInputStream_a().read(byArray2);
                        image = v.javax_microedition_lcdui_Image_a(byArray2);
                    }
                    short s7 = du2.java_io_DataInputStream_a().readShort();
                    Vector vector = null;
                    Vector vector3 = null;
                    if (s7 > 0) {
                        vector = aX.java_util_Vector_c(du2);
                        vector3 = aX.b(du2);
                    }
                    dp.a();
                    dp.a(byArray, by9, by10, by11, image, sArray, vector, vector3);
                    return;
                }
                case -92: {
                    int n12;
                    du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().readInt()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    int n13 = du2.java_io_DataInputStream_a().readInt();
                    du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray3 = new byte[n13];
                    for (n12 = 0; n12 < n13; ++n12) {
                        byArray3[n12] = du2.java_io_DataInputStream_a().readByte();
                    }
                    n12 = du2.java_io_DataInputStream_a().readByte();
                    Vector<ec> vector = new Vector<ec>();
                    for (int i9 = 0; i9 < n12; ++i9) {
                        ec ec2 = new ec();
                        du2.java_io_DataInputStream_a().readByte();
                        ec2.aM = du2.java_io_DataInputStream_a().readShort();
                        ec2.u = du2.java_io_DataInputStream_a().readUTF();
                        ec2.bu = du2.java_io_DataInputStream_a().readByte();
                        ec2.bv = du2.java_io_DataInputStream_a().readByte();
                        vector.addElement(ec2);
                    }
                    dx.f_aL = false;
                    dx.a().S();
                    dk.dR = -1;
                    dk.ef = -108;
                    dk.eg = -1;
                    return;
                }
                case -90: 
                case -53: {
                    byte by13 = du2.java_io_DataInputStream_a().readByte();
                    String string4 = du2.java_io_DataInputStream_a().readUTF();
                    this.var_aW_a.b((byte)(du2.bd == -53 ? 0 : 1), by13, string4);
                    return;
                }
                case -89: {
                    bb.bb_a().b(du2.java_io_DataInputStream_a().readBoolean(), du2.java_io_DataInputStream_a().readUTF());
                    return;
                }
                case -88: {
                    bb.bb_a();
                    bb.bT();
                    return;
                }
                case -87: {
                    int n14;
                    short s8 = du2.java_io_DataInputStream_a().readShort();
                    Vector<el> vector = new Vector<el>();
                    for (n14 = 0; n14 < s8; ++n14) {
                        el el2 = new el();
                        new el().P = du2.java_io_DataInputStream_a().readShort();
                        el2.bI = du2.java_io_DataInputStream_a().readByte();
                        el2.X = du2.java_io_DataInputStream_a().readUTF();
                        vector.addElement(el2);
                    }
                    n14 = du2.java_io_DataInputStream_a().readInt();
                    byte by14 = du2.java_io_DataInputStream_a().readByte();
                    short s9 = du2.java_io_DataInputStream_a().readShort();
                    Vector<el> vector4 = new Vector<el>();
                    for (int i10 = 0; i10 < s9; ++i10) {
                        el el3 = new el();
                        new el().P = du2.java_io_DataInputStream_a().readShort();
                        el3.bI = du2.java_io_DataInputStream_a().readByte();
                        el3.X = du2.java_io_DataInputStream_a().readUTF();
                        vector4.addElement(el3);
                    }
                    bb.bb_a().a(vector, vector4, n14, by14);
                    return;
                }
                case -85: {
                    int n15 = du2.java_io_DataInputStream_a().readInt();
                    byte by15 = du2.java_io_DataInputStream_a().readByte();
                    Vector<aE> vector = new Vector<aE>();
                    for (int i11 = 0; i11 < by15; ++i11) {
                        aE aE2 = new aE(this);
                        du2.java_io_DataInputStream_a().readByte();
                        aE2.E = du2.java_io_DataInputStream_a().readShort();
                        aE2.K = du2.java_io_DataInputStream_a().readShort();
                        vector.addElement(aE2);
                    }
                    dp.a();
                    dp.a(n15, vector);
                    return;
                }
                case -84: {
                    byte by16 = du2.java_io_DataInputStream_a().readByte();
                    byte by17 = du2.java_io_DataInputStream_a().readByte();
                    if (by17 != 5 && by17 != 2) {
                        int n16;
                        int n17;
                        if (by16 == 0) {
                            if (j.aB_a(by17) == null) {
                                l.a().d(by17);
                            }
                            aC aC2 = new aC();
                            new aC().V = by17;
                            aC2.at = du2.java_io_DataInputStream_a().readByte();
                            aC aC3 = aC2;
                            aC3.X = aC3.ab = (short)du2.java_io_DataInputStream_a().readByte();
                            if (aC2.at != 4) {
                                aC2.W = du2.java_io_DataInputStream_a().readShort();
                                aC2.au = du2.java_io_DataInputStream_a().readByte();
                                if (aC2.au == 1) {
                                    aC2.Y = du2.java_io_DataInputStream_a().readShort();
                                } else if (aC2.au == 2) {
                                    byte by18 = du2.java_io_DataInputStream_a().readByte();
                                    aC2.h = new short[by18];
                                    aC2.i = new short[by18];
                                    for (int i12 = 0; i12 < by18; ++i12) {
                                        aC2.h[i12] = du2.java_io_DataInputStream_a().readShort();
                                        aC2.i[i12] = du2.java_io_DataInputStream_a().readShort();
                                    }
                                }
                                if (aC2.at == 0) {
                                    aC2.cl = du2.java_io_DataInputStream_a().readInt();
                                } else {
                                    aC2.Z = du2.java_io_DataInputStream_a().readShort();
                                    aC2.aa = du2.java_io_DataInputStream_a().readShort();
                                }
                                dp.a();
                                dp.a(aC2);
                                return;
                            }
                            short s10 = du2.java_io_DataInputStream_a().readShort();
                            byte by19 = du2.java_io_DataInputStream_a().readByte();
                            if (fd.aG.size() > 0) {
                                for (int i13 = 0; i13 < fd.aG.size(); ++i13) {
                                    if (((aA)fd.aG.elementAt((int)i13)).U != by17) continue;
                                    return;
                                }
                            }
                            e e2 = new e(2, s10);
                            new e(2, s10).m = by19;
                            e2.U = by17;
                            e2.bb();
                            return;
                        }
                        aB aB2 = new aB();
                        new aB().V = by17;
                        byte[] byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                        du2.java_io_DataInputStream_a().read(byArray);
                        aB2.var_javax_microedition_lcdui_Image_b = v.javax_microedition_lcdui_Image_a(byArray);
                        byte by20 = du2.java_io_DataInputStream_a().readByte();
                        aB2.var_da_arr_b = new da[by20];
                        for (int i14 = 0; i14 < by20; ++i14) {
                            aB2.var_da_arr_b[i14] = new da();
                            aB2.var_da_arr_b[i14].V = du2.java_io_DataInputStream_a().readByte();
                            aB2.var_da_arr_b[i14].ax = du2.java_io_DataInputStream_a().readByte();
                            aB2.var_da_arr_b[i14].ay = du2.java_io_DataInputStream_a().readByte();
                            aB2.var_da_arr_b[i14].au = du2.java_io_DataInputStream_a().readByte();
                            aB2.var_da_arr_b[i14].av = du2.java_io_DataInputStream_a().readByte();
                        }
                        byte by21 = du2.java_io_DataInputStream_a().readByte();
                        aB2.a = new aS[by21];
                        for (n17 = 0; n17 < by21; ++n17) {
                            aB2.a[n17] = new aS(this);
                            n16 = du2.java_io_DataInputStream_a().readByte();
                            aB2.a[n17].var_short_arr_m = new short[n16];
                            aB2.a[n17].n = new short[n16];
                            aB2.a[n17].var_byte_arr_m = new byte[n16];
                            for (int i15 = 0; i15 < n16; ++i15) {
                                aB2.a[n17].var_short_arr_m[i15] = du2.java_io_DataInputStream_a().readByte();
                                aB2.a[n17].n[i15] = du2.java_io_DataInputStream_a().readByte();
                                aB2.a[n17].var_byte_arr_m[i15] = du2.java_io_DataInputStream_a().readByte();
                            }
                        }
                        n17 = du2.java_io_DataInputStream_a().readByte();
                        aB2.f_g = new byte[n17];
                        for (n16 = 0; n16 < n17; ++n16) {
                            aB2.f_g[n16] = du2.java_io_DataInputStream_a().readByte();
                        }
                        j.f_j.addElement(aB2);
                        return;
                    }
                    return;
                }
                case -83: {
                    byte by22 = du2.java_io_DataInputStream_a().readByte();
                    Vector<er> vector = new Vector<er>();
                    for (int i16 = 0; i16 < by22; ++i16) {
                        er er3 = new er();
                        new er().he = du2.java_io_DataInputStream_a().readShort();
                        er3.O = du2.java_io_DataInputStream_a().readUTF();
                        er3.cI = du2.java_io_DataInputStream_a().readShort();
                        vector.addElement(er3);
                    }
                    dp.a().h(vector);
                    return;
                }
                case -82: {
                    int n18 = du2.java_io_DataInputStream_a().readInt();
                    short s11 = du2.java_io_DataInputStream_a().readShort();
                    dp.a();
                    dp.b(n18, s11);
                    return;
                }
                case -81: {
                    String string5 = du2.java_io_DataInputStream_a().readUTF();
                    int n19 = 0;
                    for (int i17 = 0; i17 < string5.length(); ++i17) {
                        if (string5.charAt(i17) != 45) continue;
                        ++n19;
                    }
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    if (fV.c(string5, byArray)) {
                        return;
                    }
                    if (n19 != 2 && !string5.equals(dj.var_java_lang_String_E)) {
                        dj.a().a(byArray, string5);
                        fd.eu();
                        return;
                    }
                    dj.f_g.put(string5, byArray);
                    if (string5.equals(dj.var_java_lang_String_E)) {
                        hh.ii();
                    }
                    dj.a().a(string5);
                    return;
                }
                case -80: {
                    short s12 = du2.java_io_DataInputStream_a().readShort();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    j.c.put(String.valueOf(s12), new cZ(v.javax_microedition_lcdui_Image_a(byArray)));
                    return;
                }
                case -78: {
                    byte by23 = du2.java_io_DataInputStream_a().readByte();
                    int n20 = du2.java_io_DataInputStream_a().readInt();
                    byte by24 = du2.java_io_DataInputStream_a().readByte();
                    String string6 = du2.java_io_DataInputStream_a().readUTF();
                    short s13 = du2.java_io_DataInputStream_a().readShort();
                    if (s13 > 0) {
                        short[] sArray = new short[s13];
                        String[] stringArray = new String[s13];
                        String[] stringArray4 = null;
                        if (by23 == 1) {
                            stringArray4 = new String[s13];
                        }
                        for (int i18 = 0; i18 < s13; ++i18) {
                            sArray[i18] = du2.java_io_DataInputStream_a().readShort();
                            stringArray[i18] = du2.java_io_DataInputStream_a().readUTF();
                            if (by23 != 1) continue;
                            stringArray4[i18] = du2.java_io_DataInputStream_a().readUTF();
                        }
                        if (fF.b(by23, n20, by24, string6, sArray, stringArray)) {
                            return;
                        }
                        dp.a().a(by23, by24, string6, sArray, n20, stringArray);
                    }
                    return;
                }
                case -77: {
                    int n21 = du2.java_io_DataInputStream_a().readInt();
                    byte by25 = du2.java_io_DataInputStream_a().readByte();
                    String string7 = du2.java_io_DataInputStream_a().readUTF();
                    byte by26 = du2.java_io_DataInputStream_a().readByte();
                    String[] stringArray = new String[by26];
                    for (int i19 = 0; i19 < by26; ++i19) {
                        stringArray[i19] = du2.java_io_DataInputStream_a().readUTF();
                    }
                    if (fF.b(n21, by25, string7, stringArray) || gH.a(n21, by25, string7, stringArray) || gT.a(n21, by25, string7, stringArray)) {
                        return;
                    }
                    if (eb.var_eb_a != fd.var_dF_e) {
                        dp.a().a(n21, (int)by25, string7, stringArray);
                    }
                    return;
                }
                case -74: {
                    dn dn2 = new dn();
                    new dn().aD = du2.java_io_DataInputStream_a().readShort();
                    dn2.H = 24 * du2.java_io_DataInputStream_a().readByte();
                    dn2.I = 24 * du2.java_io_DataInputStream_a().readByte();
                    bb.bb_a().c(dn2);
                    return;
                }
                case -70: {
                    int n22 = du2.java_io_DataInputStream_a().readInt();
                    byte by27 = (byte)(100 - du2.java_io_DataInputStream_a().readByte());
                    dp.a();
                    dp.d(n22, by27);
                    return;
                }
                case -64: {
                    int n23 = du2.java_io_DataInputStream_a().readInt();
                    hu.bN(n23);
                    short s14 = du2.java_io_DataInputStream_a().readShort();
                    byte by28 = du2.java_io_DataInputStream_a().readByte();
                    Vector<aV> vector = new Vector<aV>();
                    for (int i20 = 0; i20 < by28; ++i20) {
                        aV aV2 = new aV();
                        new aV().i = du2.java_io_DataInputStream_a().readByte();
                        switch (aV2.i) {
                            case 1: {
                                aV2.P = du2.java_io_DataInputStream_a().readShort();
                                short s15 = du2.java_io_DataInputStream_a().readByte();
                                aV2.t = s15 == -1 ? "(" + et.dF + ")" : "(" + s15 + " " + et.dC + ")";
                                hu.t(n23, aV2.P, s15);
                                break;
                            }
                            case 2: {
                                aV2.dd = du2.java_io_DataInputStream_a().readInt();
                                break;
                            }
                            case 3: {
                                aV2.de = du2.java_io_DataInputStream_a().readInt();
                                break;
                            }
                            case 4: {
                                aV2.df = du2.java_io_DataInputStream_a().readInt();
                            }
                        }
                        vector.addElement(aV2);
                    }
                    au.a().a(n23, s14, vector);
                    return;
                }
                case -63: {
                    dk.p(du2.java_io_DataInputStream_a().readByte());
                    return;
                }
                case -62: {
                    System.out.println("CHANGE_PASS");
                    dl.a().d.t(du2.java_io_DataInputStream_a().readUTF());
                    dl.a().cx();
                    break;
                }
                case -60: {
                    Image image;
                    int n24 = du2.java_io_DataInputStream_a().readInt();
                    byte by29 = du2.java_io_DataInputStream_a().readByte();
                    String string8 = du2.java_io_DataInputStream_a().readUTF();
                    byte by30 = du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = null;
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                        du2.java_io_DataInputStream_a().read(byArray);
                    }
                    if (fx.a(n24, by29, string8, (image = byArray != null ? Image.createImage((byte[])byArray, (int)0, (int)byArray.length) : null) != null ? fl.a(image, n24, by29, byArray) : null)) {
                        return;
                    }
                    fd.var_dd_a.a(string8, new cY(this, n24, by29), by30);
                    if (image != null) {
                        fd.var_dd_a.a(image);
                    }
                    fx.r(byArray);
                    return;
                }
                case -59: {
                    int n25;
                    if (fd.var_av_a == fd.var_dD_a) {
                        fd.var_av_a = null;
                    }
                    if (fd.var_av_a != null) {
                        return;
                    }
                    int n26 = du2.java_io_DataInputStream_a().readInt();
                    byte by31 = du2.java_io_DataInputStream_a().readByte();
                    byte by32 = du2.java_io_DataInputStream_a().readByte();
                    String[] stringArray = new String[by32];
                    short[] sArray = new short[by32];
                    for (n25 = 0; n25 < by32; ++n25) {
                        stringArray[n25] = du2.java_io_DataInputStream_a().readUTF();
                    }
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        for (n25 = 0; n25 < by32; ++n25) {
                            sArray[n25] = du2.java_io_DataInputStream_a().readShort();
                        }
                    }
                    String string9 = null;
                    String string10 = null;
                    boolean[] blArray = null;
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        string9 = du2.java_io_DataInputStream_a().readUTF();
                        string10 = du2.java_io_DataInputStream_a().readUTF();
                        blArray = new boolean[by32];
                        for (int i21 = 0; i21 < by32; ++i21) {
                            blArray[i21] = du2.java_io_DataInputStream_a().readBoolean();
                        }
                    }
                    this.var_aW_a.a(n26, by31, stringArray, string9, string10, blArray);
                    return;
                }
                case -58: {
                    byte by33 = du2.java_io_DataInputStream_a().readByte();
                    Hashtable<String, Image> hashtable = new Hashtable<String, Image>();
                    for (int i22 = 0; i22 < by33; ++i22) {
                        short s16 = du2.java_io_DataInputStream_a().readShort();
                        byte[] byArray = new byte[du2.java_io_DataInputStream_a().readShort()];
                        du2.java_io_DataInputStream_a().read(byArray);
                        Image image = v.javax_microedition_lcdui_Image_a(byArray);
                        hashtable.put(String.valueOf(s16), image);
                    }
                    String string11 = du2.java_io_DataInputStream_a().readUTF();
                    String string12 = du2.java_io_DataInputStream_a().readUTF();
                    System.err.println("CUSTOM_TAB: ".concat(String.valueOf(string11)));
                    System.err.println("CUSTOM_TAB111: ".concat(String.valueOf(string12)));
                    byte by34 = -1;
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        by34 = du2.java_io_DataInputStream_a().readByte();
                    }
                    if (fF.d(string11, string12) || gK.d(string11, string12)) {
                        return;
                    }
                    at.a = null;
                    at.a().a(hashtable, string11, string12, by34);
                    at.a().bd();
                    return;
                }
                case -54: {
                    String string13 = du2.java_io_DataInputStream_a().readUTF();
                    String string14 = du2.java_io_DataInputStream_a().readUTF();
                    String string15 = du2.java_io_DataInputStream_a().readUTF();
                    fd.eu();
                    fd.a(string13, new ch(this, string14, string15));
                    break;
                }
                case -52: {
                    String string16 = du2.java_io_DataInputStream_a().readUTF();
                    du2.java_io_DataInputStream_a().readInt();
                    dl.a().n(string16);
                    return;
                }
                case -51: {
                    byte by35 = du2.java_io_DataInputStream_a().readByte();
                    byte[] byArray = new byte[du2.java_io_DataInputStream_a().available()];
                    du2.java_io_DataInputStream_a().read(byArray);
                    eo.var_eo_a.a(byArray, by35);
                    return;
                }
                case -50: {
                    String string17 = du2.java_io_DataInputStream_a().readUTF();
                    byte by36 = du2.java_io_DataInputStream_a().readByte();
                    eo.var_eo_a.b(string17, by36);
                    return;
                }
                case -49: {
                    byte by37 = du2.java_io_DataInputStream_a().readByte();
                    System.out.println("OPEN_SHOP: ".concat(String.valueOf(by37)));
                    String string18 = du2.java_io_DataInputStream_a().readUTF();
                    short[] sArray = null;
                    short s17 = du2.java_io_DataInputStream_a().readShort();
                    if (s17 > 0) {
                        sArray = new short[s17];
                        for (int i23 = 0; i23 < s17; ++i23) {
                            sArray[i23] = du2.java_io_DataInputStream_a().readShort();
                        }
                    }
                    dp.a().a((byte)0, by37, string18, sArray, -1, null);
                    return;
                }
                case -48: {
                    int n27 = du2.java_io_DataInputStream_a().readInt();
                    short s18 = du2.java_io_DataInputStream_a().readShort();
                    dp.a();
                    dp.a(n27, s18);
                    fx.fn();
                    return;
                }
                case -47: {
                    Vector<el> vector = new Vector<el>();
                    short s19 = du2.java_io_DataInputStream_a().readShort();
                    for (int i24 = 0; i24 < s19; ++i24) {
                        el el4 = new el();
                        new el().P = du2.java_io_DataInputStream_a().readShort();
                        el4.bI = du2.java_io_DataInputStream_a().readByte();
                        el4.X = du2.java_io_DataInputStream_a().readUTF();
                        vector.addElement(el4);
                    }
                    if (!fx.a(vector)) {
                        dp.a().g(vector);
                    }
                    return;
                }
                case -42: {
                    int n28;
                    Vector<dH> vector = new Vector<dH>();
                    short s20 = du2.java_io_DataInputStream_a().readByte();
                    for (n28 = 0; n28 < s20; ++n28) {
                        dH dH2 = new dH(this);
                        du2.java_io_DataInputStream_a().readShort();
                        dH2.p = du2.java_io_DataInputStream_a().readUTF();
                        dH2.s = du2.java_io_DataInputStream_a().readUTF();
                        dH2.Q = du2.java_io_DataInputStream_a().readUTF();
                        dH2.R = du2.java_io_DataInputStream_a().readUTF();
                        dH2.S = du2.java_io_DataInputStream_a().readUTF();
                        dH2.at = new Vector();
                        short s21 = du2.java_io_DataInputStream_a().readByte();
                        for (int i25 = 0; i25 < s21; ++i25) {
                            h h2 = new h();
                            new h().J = du2.java_io_DataInputStream_a().readByte();
                            h2.H = du2.java_io_DataInputStream_a().readByte();
                            h2.I = du2.java_io_DataInputStream_a().readByte();
                            dH2.at.addElement(h2);
                        }
                        vector.addElement(dH2);
                    }
                    for (n28 = 0; n28 < s20; ++n28) {
                        ((dH)vector.elementAt((int)n28)).fq = du2.java_io_DataInputStream_a().readByte();
                    }
                    j.void_a(vector);
                    return;
                }
                case -38: {
                    short s22 = du2.java_io_DataInputStream_a().readShort();
                    int n29 = 0;
                    if (s22 != -1) {
                        n29 = du2.java_io_DataInputStream_a().readInt();
                    }
                    int n30 = du2.java_io_DataInputStream_a().readInt();
                    int n31 = du2.java_io_DataInputStream_a().readInt();
                    int n32 = du2.java_io_DataInputStream_a().readInt();
                    GameMidlet.l.a(n30, n31, n32);
                    dp.a();
                    dp.b(s22, n29);
                    return;
                }
                case -36: {
                    int n33 = du2.java_io_DataInputStream_a().readInt();
                    short s23 = du2.java_io_DataInputStream_a().readShort();
                    dp.a();
                    dp.I(n33, s23);
                    return;
                }
                case -35: {
                    boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
                    ef.a();
                    ef.f(bl2);
                    return;
                }
                case -33: {
                    int n34 = du2.java_io_DataInputStream_a().readInt();
                    short s24 = du2.java_io_DataInputStream_a().readByte();
                    if (n34 != 0 && s24 != 1 && s24 == 2 && s24 == 5) {
                        i i26 = GameMidlet.l;
                        i26.f(i26.var_int_arr_b[3] + n34);
                        fd.a(n34 + "xeng", GameMidlet.l.H, ((dE)GameMidlet.l).I, -1, 0, -1);
                    }
                    int n35 = du2.java_io_DataInputStream_a().readInt();
                    int n36 = du2.java_io_DataInputStream_a().readInt();
                    int n37 = du2.java_io_DataInputStream_a().readInt();
                    GameMidlet.l.a(n35, n36, n37);
                    fx.fm();
                    return;
                }
                case -25: {
                    short s25 = du2.java_io_DataInputStream_a().readByte();
                    String string13 = null;
                    String string14 = null;
                    string = null;
                    if (s25 == 2) {
                        string14 = du2.java_io_DataInputStream_a().readUTF();
                        string = du2.java_io_DataInputStream_a().readUTF();
                    } else {
                        string13 = du2.java_io_DataInputStream_a().readUTF();
                    }
                    dx.a().a((byte)s25, string13, string14, string);
                    break;
                }
                case -24: {
                    short s26 = du2.java_io_DataInputStream_a().readShort();
                    if (s26 != -1) {
                        du2.java_io_DataInputStream_a().readInt();
                        du2.java_io_DataInputStream_a().readByte();
                    }
                    String string19 = du2.java_io_DataInputStream_a().readUTF();
                    int n38 = du2.java_io_DataInputStream_a().readInt();
                    int n39 = du2.java_io_DataInputStream_a().readInt();
                    int n40 = du2.java_io_DataInputStream_a().readInt();
                    dp.a();
                    dp.a(s26, string19, n38, n39, n40);
                    return;
                }
                case -23: {
                    Vector<dz> vector = new Vector<dz>();
                    while (du2.java_io_DataInputStream_a().available() > 0) {
                        dz dz2 = new dz();
                        new dz().L = du2.java_io_DataInputStream_a().readUTF();
                        dz2.N = du2.java_io_DataInputStream_a().readUTF();
                        du2.java_io_DataInputStream_a().readUTF();
                        dz2.M = du2.java_io_DataInputStream_a().readUTF();
                        vector.addElement(dz2);
                    }
                    dC.a().i(vector);
                    dC.a().b(fd.var_dF_e);
                    fd.eu();
                    return;
                }
                case -22: {
                    int n41 = du2.java_io_DataInputStream_a().readInt();
                    dc dc2 = new dc();
                    new dc().Q = du2.java_io_DataInputStream_a().readByte();
                    dc2.aP = du2.java_io_DataInputStream_a().readByte();
                    dc2.aE = du2.java_io_DataInputStream_a().readByte();
                    dc2.aI = du2.java_io_DataInputStream_a().readByte();
                    dc2.aO = du2.java_io_DataInputStream_a().readByte();
                    dc2.aH = du2.java_io_DataInputStream_a().readByte();
                    dc2.aN = du2.java_io_DataInputStream_a().readByte();
                    i i27 = null;
                    int n42 = du2.java_io_DataInputStream_a().readInt();
                    String string20 = "";
                    String string21 = "";
                    short s27 = 0;
                    byte by38 = 0;
                    byte by39 = 0;
                    short s28 = -1;
                    String string22 = "";
                    if (n42 != -1) {
                        i27 = new i();
                        new i().ag = n42;
                        i27.a(du2.java_io_DataInputStream_a().readUTF());
                        short s29 = du2.java_io_DataInputStream_a().readByte();
                        for (int i28 = 0; i28 < s29; ++i28) {
                            i27.a(new el(du2.java_io_DataInputStream_a().readShort()));
                        }
                        string20 = du2.java_io_DataInputStream_a().readUTF();
                        s27 = du2.java_io_DataInputStream_a().readShort();
                        by38 = du2.java_io_DataInputStream_a().readByte();
                        by39 = du2.java_io_DataInputStream_a().readByte();
                        string21 = du2.java_io_DataInputStream_a().readUTF();
                        s28 = du2.java_io_DataInputStream_a().readShort();
                        if (s28 != -1) {
                            string22 = du2.java_io_DataInputStream_a().readUTF();
                        }
                    }
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        GameMidlet.var_dc_b.Q = dc2.Q = du2.java_io_DataInputStream_a().readShort();
                        GameMidlet.l.var_short_h = dc2.Q;
                    }
                    dp.a().a(n41, dc2, i27, string20, s27, by38, by39, string21, s28, string22);
                    return;
                }
                case -21: {
                    i i29 = new i();
                    new i().ag = du2.java_io_DataInputStream_a().readInt();
                    i29.var_java_lang_String_a = du2.java_io_DataInputStream_a().readUTF();
                    String string23 = du2.java_io_DataInputStream_a().readUTF();
                    dp.a().a(i29, string23);
                    return;
                }
                case -19: {
                    i i30 = new i();
                    new i().ag = du2.java_io_DataInputStream_a().readInt();
                    i30.var_java_lang_String_a = du2.java_io_DataInputStream_a().readUTF();
                    boolean bl3 = du2.java_io_DataInputStream_a().readBoolean();
                    String string24 = du2.java_io_DataInputStream_a().readUTF();
                    dp.a();
                    dp.c(bl3, string24);
                    return;
                }
                case -17: {
                    GameMidlet.bQ = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.W = du2.java_io_DataInputStream_a().readUTF();
                    j.I();
                    break;
                }
                case -12: {
                    String string13 = du2.java_io_DataInputStream_a().readUTF();
                    String string14 = du2.java_io_DataInputStream_a().readUTF();
                    dl.a().f(string13, string14);
                    break;
                }
                case -10: {
                    String string25 = du2.java_io_DataInputStream_a().readUTF();
                    boolean bl4 = false;
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        bl4 = du2.java_io_DataInputStream_a().readBoolean();
                    }
                    if (!fx.f(string25)) {
                        this.var_aW_a.a(string25, bl4);
                    }
                    return;
                }
                case -9: {
                    fd.w(du2.java_io_DataInputStream_a().readUTF());
                    return;
                }
                case -8: {
                    String string26 = du2.java_io_DataInputStream_a().readUTF();
                    fd.h(string26);
                    fx.G(string26);
                    return;
                }
                case -7: {
                    this.var_aW_a.c(du2.java_io_DataInputStream_a().readUTF(), du2.java_io_DataInputStream_a().readUTF());
                    return;
                }
                case -6: {
                    int n43 = du2.java_io_DataInputStream_a().readInt();
                    String string27 = du2.java_io_DataInputStream_a().readUTF();
                    String string28 = du2.java_io_DataInputStream_a().readUTF();
                    if (hS.b(n43, string27, string28)) {
                        return;
                    }
                    if (fd.var_dF_e != dw.a()) {
                        dF.fo += 1;
                    }
                    dw.a().a(n43, string27, string28);
                    fP.a(n43, string27, System.currentTimeMillis());
                    gj.a(string27, string28, System.currentTimeMillis());
                    return;
                }
                case -1: {
                    aW.j(du2.java_io_DataInputStream_a().readByte());
                    return;
                }
                case 34: {
                    if (du2.java_io_DataInputStream_a().readInt() != -1) {
                        String string29 = du2.java_io_DataInputStream_a().readUTF();
                        int n44 = du2.java_io_DataInputStream_a().readInt();
                        du2.java_io_DataInputStream_a().readShort();
                        int n45 = du2.java_io_DataInputStream_a().readInt();
                        int n46 = du2.java_io_DataInputStream_a().readInt();
                        int n47 = du2.java_io_DataInputStream_a().readInt();
                        int n48 = du2.java_io_DataInputStream_a().readInt();
                        int n49 = du2.java_io_DataInputStream_a().readInt();
                        i i31 = new i();
                        i31.h(n45);
                        fd.w(et.bB + string29 + ". " + et.bp + n44 + "$. Level: " + i31.var_short_h + "+" + i31.var_byte_r + "%. " + et.bO + ": " + n46 + ". " + et.bP + ": " + n47 + ". " + et.bQ + ": " + n48 + ". " + et.bR + ": " + n49);
                    }
                    return;
                }
                case 50: {
                    if (this.var_cS_a == aI.a || this.var_cS_a == dO.a || this.var_cS_a == ba.a) {
                        n5 = du2.java_io_DataInputStream_a().readByte();
                        n4 = du2.java_io_DataInputStream_a().readByte();
                        n3 = 0;
                        n2 = 0;
                        object = new Vector();
                        if (n4 != -1 && n4 != -2) {
                            n3 = du2.java_io_DataInputStream_a().readShort();
                            n2 = du2.java_io_DataInputStream_a().readShort();
                            object = aX.java_util_Vector_a(du2);
                        }
                        short s30 = du2.java_io_DataInputStream_a().readShort();
                        Vector vector = null;
                        Vector vector5 = null;
                        if (s30 > 0) {
                            vector = aX.java_util_Vector_c(du2);
                            vector5 = aX.b(du2);
                        }
                        if (GameMidlet.im == 9) {
                            for (int i32 = 0; i32 < ((Vector)object).size(); ++i32) {
                                ((i)((Vector)object).elementAt((int)i32)).var_short_s = du2.java_io_DataInputStream_a().readShort();
                            }
                        }
                        dp.a().a((byte)n5, (byte)n4, (short)n3, (short)n2, (Vector)object, vector, vector5);
                        if (dk.dR == 21) {
                            fd.cfr_renamed_1 = 0;
                            ba.L();
                            l.a().n(0);
                            fd.ev();
                        }
                    }
                    break;
                }
                case 89: {
                    byte by40 = du2.java_io_DataInputStream_a().readByte();
                    System.out.println("DROP_PART: " + by40 + "    " + du2.java_io_DataInputStream_a().available());
                    if (by40 == 0) {
                        byte by41 = du2.java_io_DataInputStream_a().readByte();
                        short s31 = du2.java_io_DataInputStream_a().readShort();
                        int n50 = du2.java_io_DataInputStream_a().readInt();
                        int n51 = du2.java_io_DataInputStream_a().readInt();
                        System.out.println("aaaaaa: " + by41 + "   " + s31 + "   " + n50 + "   " + n51);
                        short s32 = du2.java_io_DataInputStream_a().readShort();
                        short s33 = du2.java_io_DataInputStream_a().readShort();
                        dp.a();
                        dp.a(by41, n51, s31, n50, s32, s33);
                        return;
                    }
                    int n52 = du2.java_io_DataInputStream_a().readInt();
                    int n53 = du2.java_io_DataInputStream_a().readInt();
                    dp.a();
                    dp.J(n52, n53);
                    return;
                }
                case 122: {
                    du2.java_io_DataInputStream_a().readByte();
                    byte by42 = du2.java_io_DataInputStream_a().readByte();
                    byte by43 = du2.java_io_DataInputStream_a().readByte();
                    short s34 = du2.java_io_DataInputStream_a().readShort();
                    short s35 = du2.java_io_DataInputStream_a().readShort();
                    dk.a(by42, by43, s34, s35);
                    return;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (this.var_cS_a != null) {
            this.var_cS_a.void_a(du2);
            return;
        }
        try {
            System.out.println("cmd: " + du2.bd);
            switch (du2.bd) {
                case -5: {
                    aW.j(du2.java_io_DataInputStream_a().readUTF());
                    return;
                }
                case -4: {
                    Object object3;
                    el el5;
                    dl.a().cx();
                    GameMidlet.l = new i();
                    new i().ag = du2.java_io_DataInputStream_a().readInt();
                    byte by44 = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.l.var_java_util_Vector_b = new Vector();
                    for (n4 = 0; n4 < by44; ++n4) {
                        el5 = new el();
                        new el().P = du2.java_io_DataInputStream_a().readShort();
                        GameMidlet.l.a(el5);
                    }
                    GameMidlet.l.var_byte_b = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.var_dc_b.Q = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.var_dc_b.aP = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.l.e(du2.java_io_DataInputStream_a().readInt());
                    GameMidlet.var_dc_b.aE = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.var_dc_b.aI = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.var_dc_b.aO = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.var_dc_b.aH = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.var_dc_b.aN = du2.java_io_DataInputStream_a().readByte();
                    GameMidlet.l.var_int_arr_b[2] = du2.java_io_DataInputStream_a().readInt();
                    GameMidlet.l.var_byte_u = du2.java_io_DataInputStream_a().readByte();
                    for (n4 = 0; n4 < GameMidlet.l.var_java_util_Vector_b.size(); ++n4) {
                        el5 = (el)GameMidlet.l.var_java_util_Vector_b.elementAt(n4);
                        ((el)GameMidlet.l.var_java_util_Vector_b.elementAt(n4)).bI = du2.java_io_DataInputStream_a().readByte();
                        el5.X = du2.java_io_DataInputStream_a().readUTF();
                    }
                    GameMidlet.l.var_short_p = du2.java_io_DataInputStream_a().readShort();
                    dp.aj = new Vector();
                    n2 = du2.java_io_DataInputStream_a().readByte();
                    for (n3 = 0; n3 < n2; ++n3) {
                        object = new er();
                        new er().O = du2.java_io_DataInputStream_a().readUTF();
                        ((er)object).cI = du2.java_io_DataInputStream_a().readShort();
                        dp.aj.addElement(object);
                    }
                    dp.ak = new Vector();
                    byte by45 = du2.java_io_DataInputStream_a().readByte();
                    for (n5 = 0; n5 < by45; ++n5) {
                        object3 = new er();
                        new er().he = du2.java_io_DataInputStream_a().readShort();
                        ((er)object3).O = du2.java_io_DataInputStream_a().readUTF();
                        ((er)object3).cI = du2.java_io_DataInputStream_a().readShort();
                        dp.ak.addElement(object3);
                    }
                    dp.a().aG = du2.java_io_DataInputStream_a().readBoolean();
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        for (n5 = 0; n5 < by45; ++n5) {
                            ((er)dp.ak.elementAt((int)n5)).fc = du2.java_io_DataInputStream_a().readByte();
                        }
                    }
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        fd.ih = du2.java_io_DataInputStream_a().readByte();
                    }
                    GameMidlet.l.var_short_h = GameMidlet.var_dc_b.Q = du2.java_io_DataInputStream_a().readShort();
                    if (fd.ih == 1 || fd.ih == 2) {
                        et.q = et.r;
                    }
                    GameMidlet.l.var_short_s = du2.java_io_DataInputStream_a().readShort();
                    if (du2.java_io_DataInputStream_a().available() > 0) {
                        dp.var_boolean_al = du2.java_io_DataInputStream_a().readBoolean();
                    }
                    if (dp.var_boolean_al) {
                        GameMidlet.l.var_int_arr_b[3] = du2.java_io_DataInputStream_a().readInt();
                    }
                    dp.am = new Vector();
                    by44 = du2.java_io_DataInputStream_a().readByte();
                    for (n4 = 0; n4 < by44; ++n4) {
                        object3 = new dg();
                        new dg().U = du2.java_io_DataInputStream_a().readShort();
                        ((dg)object3).a = du2.java_io_DataInputStream_a().readUTF();
                        ((dg)object3).aA = du2.java_io_DataInputStream_a().readShort();
                        ((dg)object3).an = du2.java_io_DataInputStream_a().readInt();
                        ((dg)object3).aR = du2.java_io_DataInputStream_a().readByte();
                        dp.am.addElement(object3);
                    }
                    GameMidlet.l.g(du2.java_io_DataInputStream_a().readInt());
                    GameMidlet.l.K = du2.java_io_DataInputStream_a().readInt();
                    du2.java_io_DataInputStream_a().readByte();
                    string = du2.java_io_DataInputStream_a().readUTF();
                    GameMidlet.l.a(string);
                    System.out.println("money: " + GameMidlet.l.var_int_arr_b[2] + "    " + string);
                    aW.bG();
                    fx.fo();
                    System.out.println("2222222222222222222");
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    @Override
    public final void bH() {
        System.out.println("onConnectionFail");
        fd.w(fr.bX && fr.fn != null ? et.aZ + " [" + fr.fn + "]" : et.aZ);
        fx.ft();
    }

    public static void d(du du2) throws IOException {
        int n2 = du2.java_io_DataInputStream_a().readInt();
        String string = du2.java_io_DataInputStream_a().readUTF();
        dp.a();
        dp.f(n2, string);
        fx.i(n2, string);
    }

}

