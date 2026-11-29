package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStoreException
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStoreException;
import main.GameMidlet;

public final class aG {
    private static df[] var_df_arr_a;
    public static int X;
    public static da[] var_da_arr_a;
    public static Vector B;
    public static Vector A;
    public static Vector C;
    private static byte aw;
    private static short[] j;
    private static int V;
    public static ez[] var_ez_arr_a;
    public static Hashtable var_java_util_Hashtable_c;
    private static int U;
    public static Image[] var_javax_microedition_lcdui_Image_arr_c;
    static {
        A = new Vector();
        B = new Vector();
        C = new Vector();
        var_java_util_Hashtable_c = new Hashtable();
        X = -1;
    }

    public static void l(byte[] byArray) throws IOException, RecordStoreException {
        aG.k(byArray);
        v.a("avatarTreeInfoFarm", byArray);
        if ((X -= 1) == 0) {
            aK.a().bz();
        }
    }

    private static void m(byte[] byArray) throws IOException {
        da da2;
        int n2;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        short s2 = dataInputStream.readShort();
        Vector<da> vector = new Vector<da>();
        int n3 = 0;
        for (n2 = 0; n2 < s2; ++n2) {
            da2 = new da();
            new da().V = dataInputStream.readShort();
            if (da2.V > n3) {
                n3 = da2.V;
            }
            da2.aw = dataInputStream.readShort();
            da2.ax = dataInputStream.readByte();
            da2.ay = dataInputStream.readByte();
            da2.au = dataInputStream.readByte();
            da2.av = dataInputStream.readByte();
            vector.addElement(da2);
        }
        var_da_arr_a = new da[n3 + 1];
        for (n2 = 0; n2 < s2; ++n2) {
            da2 = (da)vector.elementAt(n2);
            aG.var_da_arr_a[da2.V] = da2;
        }
    }

    public static void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (aG.b((short)((short)n2)).aD != -1) {
            graphics.drawImage(aG.b((short)((short)n2)).b, n3, n4, n5);
        }
    }

    public static df df_a(int n2) {
        for (int i2 = 0; i2 < var_df_arr_a.length; ++i2) {
            if (aG.var_df_arr_a[i2].V != n2) continue;
            return var_df_arr_a[i2];
        }
        return null;
    }

    public static d d_a(int n2) {
        int n3 = A.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            d d2 = (d)A.elementAt(i2);
            if (d2.var_byte_c != n2) continue;
            return d2;
        }
        return null;
    }

    public static cZ b(short s2) {
        cZ cZ2;
        if ((cZ2 = (cZ)var_java_util_Hashtable_c.get(String.valueOf(s2))) == null) {
            cZ2 = new cZ();
            var_java_util_Hashtable_c.put(String.valueOf(s2), cZ2);
            aK.a().g(s2);
        } else if (cZ2.aD >= 0) {
            cZ2.aD = (int)(System.currentTimeMillis() / 1000L);
        }
        return cZ2;
    }

    public static void a(byte by2, short[] sArray, int n2, int n3) {
        Object object;
        byte[] byArray;
        if ((byArray = v.byte_arr_a("avatarVSFarm")) != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            object = new DataInputStream(byteArrayInputStream);
            try {
                V = ((DataInputStream)object).readInt();
                U = ((DataInputStream)object).readInt();
            }
            catch (IOException iOException) {
                app.j.b("avatarVSFarm");
            }
        }
        X = 0;
        var_javax_microedition_lcdui_Image_arr_c = new Image[by2];
        if (!aG.i()) {
            aw = by2;
            j = sArray;
            U = -1;
            V = -1;
            for (int i2 = 0; i2 < by2; ++i2) {
                aK.a().e((short)i2);
                X += 1;
            }
        } else if (aw > 0) {
            for (int i3 = 0; i3 < aw; ++i3) {
                byArray = v.byte_arr_a("avatarImgBigFarm".concat(String.valueOf(i3)));
                aG.var_javax_microedition_lcdui_Image_arr_c[i3] = v.javax_microedition_lcdui_Image_a(byArray);
            }
        }
        for (int i4 = 0; i4 < aw; ++i4) {
            if (sArray[i4] == j[i4]) continue;
            aK.a().e((short)i4);
            X += 1;
        }
        if (by2 - aw > 0) {
            int n4;
            short[] objArr = j;
            j = new short[sArray.length];
            for (n4 = 0; n4 < objArr.length; ++n4) {
                aG.j[n4] = objArr[n4];
            }
            for (n4 = (int)aw; n4 < by2; ++n4) {
                aK.a().e((short)n4);
                X += 1;
            }
        }
        if (!aG.h()) {
            U = n2;
            aK.a().bx();
            X += 1;
        } else if (U != n2) {
            U = n2;
            aK.a().bx();
            X += 1;
        }
        if (!aG.g()) {
            V = n3;
            aK.a().by();
            X += 1;
        } else if (V != n3) {
            V = n3;
            aK.a().by();
            X += 1;
        }
        if (X == 0) {
            aK.a().bz();
        }
        v.I();
    }

    public static void be() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeInt(V);
            dataOutputStream.writeInt(U);
            v.a("avatarVSFarm", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static boolean i() {
        DataInputStream dataInputStream;
        if ((dataInputStream = app.j.a("avatarDataFarm")) == null) {
            return false;
        }
        try {
            aw = dataInputStream.readByte();
            U = dataInputStream.readInt();
            V = dataInputStream.readInt();
            j = new short[aw];
            for (int i2 = 0; i2 < aw; ++i2) {
                aG.j[i2] = dataInputStream.readShort();
            }
            dataInputStream.close();
        }
        catch (IOException iOException) {
            app.j.b("avatarDataFarm");
        }
        return true;
    }

    public static ez ez_a(int n2) {
        for (int i2 = 0; i2 < var_ez_arr_a.length; ++i2) {
            if (n2 != aG.var_ez_arr_a[i2].V) continue;
            return var_ez_arr_a[i2];
        }
        return null;
    }

    public static aR a(short s2) {
        for (int i2 = 0; i2 < C.size(); ++i2) {
            aR aR2 = (aR)C.elementAt(i2);
            if (aR2.V != s2) continue;
            return aR2;
        }
        return null;
    }

    public static ez b(int n2) {
        for (int i2 = 0; i2 < var_ez_arr_a.length; ++i2) {
            if (aG.var_ez_arr_a[i2].V != n2) continue;
            return var_ez_arr_a[i2];
        }
        return null;
    }

    public static void a(short s2, short s3, byte[] byArray) {
        X -= 1;
        aG.j[s2] = s3;
        aG.var_javax_microedition_lcdui_Image_arr_c[s2] = v.javax_microedition_lcdui_Image_a(byArray);
        byte[] byArray2 = byArray;
        try {
            v.a("avatarImgBigFarm".concat(String.valueOf(s2)), byArray2);
        }
        catch (Exception exception) {}
        aG.b(aw, j, U, V);
        if (X == 0) {
            aK.a().bz();
        }
    }

    public static void I() {
        GameMidlet.db = (int)(System.currentTimeMillis() % 6L);
        eb.dE();
        dM.I();
        dx.cg();
        String string = fd.a(aJ.f_f, 8);
        aJ.f_f = "xac".concat(String.valueOf(string));
        dp.J = aJ.f_f + GameMidlet.fj + dx.m + fd.a(GameMidlet.fi, -3);
        for (int i2 = 0; i2 < GameMidlet.fi.length() + GameMidlet.fj.length(); ++i2) {
            StringBuffer stringBuffer = new StringBuffer(String.valueOf(dp.J));
            String string2 = fd.a(GameMidlet.fi, -3) + fd.a(GameMidlet.fj, 2) + fd.a(dM.var_java_lang_String_a + (i2 - 7) + "l", -3);
            int n2 = i2 - GameMidlet.db;
            String string3 = System.getProperty(string2 + aJ.f_f.substring(3) + "ei");
            if (string3 == null) {
                string3 = n2 % 2 == 0 ? GameMidlet.fj + "tr" + GameMidlet.fi + "3555d" + GameMidlet.db * 82 + "824d87" + n2 + "t250" : (n2 % 3 == 0 ? GameMidlet.fj + "xs" + GameMidlet.db + GameMidlet.fi + "11233r3yr7839" + GameMidlet.db * 93 + n2 + "t251" : GameMidlet.fj + "fv" + GameMidlet.fi + GameMidlet.db + "11233r8ddd" + GameMidlet.db * 121 + "srg" + n2 + "t252");
                dl.var_java_lang_String_G = dl.var_java_lang_String_G + GameMidlet.fi;
                string2 = string3;
            } else {
                dl.var_java_lang_String_G = dl.var_java_lang_String_G + dM.var_java_lang_String_a;
                string2 = "ig_" + GameMidlet.fi + "y" + fd.a(string3, GameMidlet.db) + n2 + "t251";
            }
            dp.J = stringBuffer.append(string2).toString();
            dx.m = dx.m + dp.J.substring(0, 2);
        }
        dM.I();
    }

    private static void b(byte by2, short[] sArray, int n2, int n3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(by2);
            dataOutputStream.writeInt(n2);
            dataOutputStream.writeInt(n3);
            for (n2 = 0; n2 < by2; ++n2) {
                dataOutputStream.writeShort(sArray[n2]);
            }
            byte[] byArray = byteArrayOutputStream.toByteArray();
            v.a("avatarDataFarm", byArray);
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static boolean h() {
        byte[] byArray;
        if ((byArray = v.byte_arr_a("avatarImgFarm")) == null) {
            return false;
        }
        try {
            aG.m(byArray);
        }
        catch (Exception exception) {
            app.j.b("avatarImgFarm");
        }
        return true;
    }

    public static void d(byte[] byArray) throws RecordStoreException, IOException {
        aG.m(byArray);
        v.a("avatarImgFarm", byArray);
        if ((X -= 1) == 0) {
            aK.a().bz();
        }
    }

    public static void U() {
        X = -1;
    }

    private static boolean g() {
        byte[] byArray;
        if ((byArray = v.byte_arr_a("avatarTreeInfoFarm")) == null) {
            return false;
        }
        try {
            aG.k(byArray);
        }
        catch (Exception exception) {
            app.j.b("avatarTreeInfoFarm");
        }
        return true;
    }

    private static void k(byte[] byArray) throws IOException {
        int n2;
        int n3;
        int n4;
        int n5;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        short s2 = dataInputStream.readShort();
        ez[] ezArray = new ez[s2];
        for (n5 = 0; n5 < s2; ++n5) {
            ezArray[n5] = new ez();
            ezArray[n5].V = dataInputStream.readByte();
            ezArray[n5].var_java_lang_String_a = dataInputStream.readUTF();
            ezArray[n5].fh = ezArray[n5].var_java_lang_String_a.toLowerCase();
            ezArray[n5].E = new byte[2];
            ezArray[n5].E[0] = dataInputStream.readByte();
            ezArray[n5].E[1] = dataInputStream.readByte();
            ezArray[n5].aU = dataInputStream.readShort();
            ezArray[n5].aV = dataInputStream.readShort();
            ezArray[n5].v[0] = dataInputStream.readShort();
            ezArray[n5].var_short_a = dataInputStream.readShort();
            ezArray[n5].aW = dataInputStream.readShort();
            ezArray[n5].b = new short[8];
            for (n4 = 0; n4 < ezArray[n5].b.length; ++n4) {
                ezArray[n5].b[n4] = dataInputStream.readShort();
            }
        }
        short s3 = dataInputStream.readShort();
        var_df_arr_a = new df[s3];
        for (n4 = 0; n4 < s3; ++n4) {
            aG.var_df_arr_a[n4] = new df();
            aG.var_df_arr_a[n4].V = dataInputStream.readByte();
            aG.var_df_arr_a[n4].var_int_arr_a[0] = dataInputStream.readShort();
        }
        for (n4 = 0; n4 < s2; ++n4) {
            ezArray[n4].v[1] = dataInputStream.readShort();
        }
        for (n4 = 0; n4 < s3; ++n4) {
            aG.var_df_arr_a[n4].var_int_arr_a[1] = dataInputStream.readShort();
        }
        short s4 = dataInputStream.readShort();
        A = new Vector();
        for (n5 = 0; n5 < s4; ++n5) {
            d d2 = new d();
            new d().var_byte_c = dataInputStream.readByte();
            d2.var_java_lang_String_a = dataInputStream.readUTF();
            d2.var_java_lang_String_b = dataInputStream.readUTF();
            d2.var_int_arr_a[0] = dataInputStream.readInt();
            d2.var_int_arr_a[1] = dataInputStream.readShort();
            d2.k = dataInputStream.readShort();
            d2.var_short_a = dataInputStream.readShort();
            for (n3 = 0; n3 < 3; ++n3) {
                d2.var_short_arr_b[n3] = dataInputStream.readShort();
            }
            d2.g = dataInputStream.readByte();
            for (n3 = 0; n3 < 3; ++n3) {
                for (n2 = 0; n2 < 12; ++n2) {
                    d2.var_byte_arr_arr_a[n3][n2] = dataInputStream.readByte();
                }
            }
            d2.h = dataInputStream.readByte();
            d2.var_short_b = dataInputStream.readShort();
            d2.var_short_c = dataInputStream.readShort();
            d2.d = dataInputStream.readShort();
            A.addElement(d2);
        }
        B = new Vector();
        byte by2 = dataInputStream.readByte();
        for (n2 = 0; n2 < by2; ++n2) {
            aH aH2 = new aH();
            new aH().W = true;
            aH2.V = dataInputStream.readShort();
            aH2.ag = dataInputStream.readShort();
            aH2.i = dataInputStream.readByte();
            aH2.L = dataInputStream.readByte();
            aH2.b = dataInputStream.readUTF();
            aH2.cm = dataInputStream.readShort();
            aH2.cn = dataInputStream.readShort();
            B.addElement(aH2);
        }
        byte by3 = dataInputStream.readByte();
        for (n3 = 0; n3 < by3; ++n3) {
            aH aH3 = new aH();
            new aH().W = false;
            aH3.V = dataInputStream.readShort();
            aH3.ag = dataInputStream.readShort();
            aH3.b = dataInputStream.readUTF();
            aH3.cm = dataInputStream.readShort();
            aH3.cn = dataInputStream.readShort();
        }
        byte by4 = dataInputStream.readByte();
        ez[] ezArray2 = new ez[by4];
        for (n5 = 0; n5 < by4; ++n5) {
            ezArray2[n5] = new ez();
            ezArray2[n5].bB = true;
            ezArray2[n5].V = dataInputStream.readShort();
            ezArray2[n5].var_java_lang_String_a = dataInputStream.readUTF();
            ezArray2[n5].fh = ezArray2[n5].var_java_lang_String_a.toLowerCase();
            ezArray2[n5].aU = dataInputStream.readShort();
            ezArray2[n5].v[0] = dataInputStream.readShort();
            ezArray2[n5].v[1] = dataInputStream.readShort();
            ezArray2[n5].al = dataInputStream.readShort();
            ezArray2[n5].aW = dataInputStream.readShort();
            ezArray2[n5].ai = dataInputStream.readByte();
            ezArray2[n5].b = new short[8];
            for (n4 = 0; n4 < ezArray2[n5].b.length; ++n4) {
                ezArray2[n5].b[n4] = dataInputStream.readShort();
            }
        }
        s3 = dataInputStream.readShort();
        for (n4 = 0; n4 < s3; ++n4) {
            aR aR2 = new aR();
            new aR().V = dataInputStream.readShort();
            aR2.s = dataInputStream.readUTF();
            aR2.al = dataInputStream.readShort();
            aR2.am = dataInputStream.readShort();
            short s5 = dataInputStream.readShort();
            aR2.k = new short[s5];
            aR2.l = new short[s5];
            for (int i2 = 0; i2 < s5; ++i2) {
                aR2.k[i2] = dataInputStream.readShort();
                aR2.l[i2] = dataInputStream.readShort();
            }
            C.addElement(aR2);
        }
        byte by5 = dataInputStream.readByte();
        for (n2 = 0; n2 < by5; ++n2) {
            aH aH4 = new aH();
            new aH().W = false;
            aH4.V = dataInputStream.readShort();
            aH4.ag = dataInputStream.readShort();
            aH4.b = dataInputStream.readUTF();
            aH4.cm = dataInputStream.readInt();
            aH4.cn = dataInputStream.readInt();
            B.addElement(aH4);
        }
        var_ez_arr_a = new ez[s2 + by4];
        for (n2 = 0; n2 < s2; ++n2) {
            aG.var_ez_arr_a[n2] = ezArray[n2];
        }
        for (n2 = (int)s2; n2 < by4 + s2; ++n2) {
            aG.var_ez_arr_a[n2] = ezArray2[n2 - s2];
        }
    }

    public static void K() {
        if (var_java_util_Hashtable_c.size() > 50) {
            Enumeration enumeration = var_java_util_Hashtable_c.keys();
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                cZ cZ2 = (cZ)var_java_util_Hashtable_c.get(string);
                if (cZ2.aD == -1 || System.currentTimeMillis() / 1000L - (long)cZ2.aD <= (long)fd.ch) continue;
                var_java_util_Hashtable_c.remove(string);
            }
        }
    }
}

