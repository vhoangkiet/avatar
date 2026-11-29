package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.rms.RecordStore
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
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import main.GameMidlet;

public final class j {
    public static da[] var_da_arr_a;
    private static Hashtable b;
    public static Vector i;
    private static int U;
    private static int V;
    private static String var_java_lang_String_g;
    public static Hashtable var_java_util_Hashtable_e;
    public static Vector var_java_util_Vector_e;
    private static int Z;
    private static Vector var_java_util_Vector_f;
    public static String var_java_lang_String_f;
    private static int W;
    public static Hashtable c;
    public static Vector var_java_util_Vector_g;
    public static Vector h;
    private static Hashtable var_java_util_Hashtable_a;
    public static Vector f_j;
    public static dQ[] var_dQ_arr_a;
    private static int Y;
    public static int X;
    public static Hashtable d;

    static {
        var_java_util_Vector_f = new Vector();
        var_java_util_Hashtable_a = new Hashtable();
        X = -1;
        var_java_util_Vector_g = new Vector();
        h = new Vector();
        c = new Hashtable();
        d = new Hashtable();
        var_java_util_Hashtable_e = new Hashtable();
        f_j = new Vector();
    }

    public static p b(int n2) {
        return (p)var_java_util_Hashtable_a.get(String.valueOf(n2));
    }

    private static dQ[] dQ_arr_a(Vector vector) {
        int n2 = 0;
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            dQ dQ2 = (dQ)vector.elementAt(i2);
            if (dQ2.aH <= n2) continue;
            n2 = dQ2.aH;
        }
        dQ[] dQArray = new dQ[n2 + 1];
        for (int i3 = 0; i3 < vector.size(); ++i3) {
            dQ dQ3;
            dQ3 = (dQ)vector.elementAt(i3);
            dQArray[dQ3.aH] = dQ3;
        }
        return dQArray;
    }

    private static da[] da_arr_a(byte[] byArray) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        short s2 = dataInputStream.readShort();
        Vector<da> vector = new Vector<da>();
        int n2 = 0;
        for (int i2 = 0; i2 < s2; ++i2) {
            da da2 = new da();
            new da().V = dataInputStream.readShort();
            if (da2.V > n2) {
                n2 = da2.V;
            }
            da2.aw = dataInputStream.readShort();
            da2.ax = (short)dataInputStream.readUnsignedByte();
            da2.ay = (short)dataInputStream.readUnsignedByte();
            da2.au = dataInputStream.readByte();
            da2.av = dataInputStream.readByte();
            vector.addElement(da2);
        }
        da[] daArray = new da[n2 + 1];
        for (int i3 = 0; i3 < vector.size(); ++i3) {
            da da3;
            da3 = (da)vector.elementAt(i3);
            daArray[da3.V] = da3;
        }
        return daArray;
    }

    public static void G() {
        v.a(dM.var_java_lang_String_a, GameMidlet.fj + aJ.f_f);
        v.a(GameMidlet.fi, v.j + dp.J);
        v.a(v.j, GameMidlet.db + dx.m);
    }

    public static cZ b(short s2) {
        cZ cZ2;
        if ((cZ2 = (cZ)c.get(String.valueOf(s2))) == null) {
            cZ2 = new cZ();
            c.put(String.valueOf(s2), cZ2);
            l.a().c(s2);
        } else if (cZ2.aD >= 0) {
            cZ2.aD = (int)(System.currentTimeMillis() / 1000L);
        }
        return cZ2;
    }

    public static cZ cZ_a(short s2) {
        cZ cZ2;
        if ((cZ2 = (cZ)d.get(String.valueOf(s2))) == null) {
            cZ2 = new cZ();
            d.put(String.valueOf(s2), cZ2);
            aY.a().k(s2);
        } else if (cZ2.aD >= 0) {
            cZ2.aD = (int)(System.currentTimeMillis() / 1000L);
        }
        return cZ2;
    }

    public static void J() {
        DataInputStream dataInputStream;
        if ((dataInputStream = j.a("avatarSV")) != null) {
            try {
                GameMidlet.bQ = dataInputStream.readByte();
                GameMidlet.W = dataInputStream.readUTF();
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static void c(byte[] byArray) throws IOException, RecordStoreException {
        X -= 1;
        j.b(byArray);
        v.a("avatarItemInfo", byArray);
        j.H();
    }

    public static a a_a(Vector vector, int n2) {
        if (vector != null) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                el el2 = (el)vector.elementAt(i2);
                dQ dQ2 = j.dQ_a(el2.P);
                if (el2 == null || !(dQ2 instanceof a) || ((a)dQ2).bk != n2) continue;
                return (a)dQ2;
            }
        }
        return null;
    }

    public static void D() {
        try {
            String[] stringArray = RecordStore.listRecordStores();
            if (stringArray != null) {
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    RecordStore.deleteRecordStore((String)stringArray[i2]);
                }
                return;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(p p2) {
        X -= 1;
        int n2 = var_java_util_Vector_f.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            p p3 = (p)var_java_util_Vector_f.elementAt(i2);
            if (p3.E != p2.E) continue;
            p3.e = p2.e;
            p3.F = p2.F;
            p3.G = p2.G;
            break;
        }
        j.H();
    }

    public static void d(byte[] byArray) throws IOException, RecordStoreException {
        X -= 1;
        var_da_arr_a = j.da_arr_a(byArray);
        v.a("avatarImgData", byArray);
        j.H();
    }

    public static _do do_a(int n2) {
        int n3 = var_java_util_Vector_g.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            if (((_do)j.var_java_util_Vector_g.elementAt((int)i2)).aE != n2) continue;
            return (_do)var_java_util_Vector_g.elementAt(i2);
        }
        return null;
    }

    private static boolean a() {
        DataInputStream dataInputStream = j.a("avatarImgBig");
        String string = String.valueOf((int)(System.currentTimeMillis() / 86400000L - 15340L));
        String string2 = String.valueOf(string.length());
        var_java_lang_String_g = string2 + System.currentTimeMillis() + string;
        if (dataInputStream == null) {
            return false;
        }
        try {
            short s2 = dataInputStream.readShort();
            var_java_util_Vector_f = new Vector();
            for (int i2 = 0; i2 < s2; ++i2) {
                p p2 = new p();
                new p().E = dataInputStream.readShort();
                p2.G = dataInputStream.readShort();
                int n2 = dataInputStream.readInt();
                p2.e = new byte[n2];
                dataInputStream.read(p2.e);
                p2.F = dataInputStream.readShort();
                var_java_util_Vector_f.addElement(p2);
            }
            dataInputStream.close();
        }
        catch (Exception exception) {
            j.b("avatarImgBig");
        }
        return true;
    }

    public static void g(byte[] byArray) throws IOException, RecordStoreException {
        X -= 1;
        h.removeAllElements();
        j.f(byArray);
        v.a("avatarMapType", byArray);
        j.H();
    }

    public static aB aB_a(short s2) {
        for (int i2 = 0; i2 < f_j.size(); ++i2) {
            aB aB2 = (aB)f_j.elementAt(i2);
            if (aB2.V != s2) continue;
            return aB2;
        }
        return null;
    }

    private static void E() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(var_java_util_Vector_f.size());
            for (int i2 = 0; i2 < var_java_util_Vector_f.size(); ++i2) {
                p p2 = (p)var_java_util_Vector_f.elementAt(i2);
                dataOutputStream.writeShort(p2.E);
                dataOutputStream.writeShort(p2.G);
                dataOutputStream.writeInt(p2.e.length);
                dataOutputStream.write(p2.e);
                dataOutputStream.writeShort(p2.F);
            }
            v.a("avatarImgBig", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            v.a("partImageNormal", var_java_lang_String_f);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void H() {
        if (X == 0) {
            p p2;
            int n2;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeInt(V);
                dataOutputStream.writeInt(Y);
                dataOutputStream.writeInt(U);
                dataOutputStream.writeInt(W);
                dataOutputStream.writeInt(Z);
                v.a("avatarVs", byteArrayOutputStream.toByteArray());
                dataOutputStream.close();
            }
            catch (Exception exception) {}
            j.E();
            int n3 = var_java_util_Vector_f.size();
            for (n2 = 0; n2 < n3; ++n2) {
                p2 = (p)var_java_util_Vector_f.elementAt(n2);
                if (p2.G != -1) {
                    byte[] byArray = j.p_a((int)p2.G).e;
                    System.arraycopy(p2.e, 0, byArray, 0, p2.e.length);
                    p2.e = byArray;
                }
                p2.b = v.javax_microedition_lcdui_Image_a(p2.e);
            }
            if (fd.bL || fd.bN) {
                b = new Hashtable();
            }
            for (n2 = 0; n2 < var_java_util_Vector_f.size(); ++n2) {
                p2 = (p)var_java_util_Vector_f.elementAt(n2);
                ((p)var_java_util_Vector_f.elementAt(n2)).e = null;
                var_java_util_Hashtable_a.put("" + p2.E, p2);
            }
            for (n2 = 0; n2 < var_java_util_Vector_f.size(); ++n2) {
                p2 = (p)var_java_util_Vector_f.elementAt(n2);
                if (b == null) continue;
                j.b(p2);
            }
            var_java_util_Vector_f.removeAllElements();
            var_java_util_Vector_f = null;
            GameMidlet.l.v();
            dp.a().cR();
        }
    }

    private static void b(byte[] byArray) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        short s2 = dataInputStream.readShort();
        var_java_util_Vector_e = new Vector();
        for (int i2 = 0; i2 < s2; ++i2) {
            df df2 = new df();
            new df().V = dataInputStream.readShort();
            df2.var_java_lang_String_a = dataInputStream.readUTF();
            dataInputStream.readUTF();
            df2.var_int_arr_a[0] = dataInputStream.readInt();
            df2.aQ = dataInputStream.readByte();
            df2.az = dataInputStream.readShort();
            var_java_util_Vector_e.addElement(df2);
        }
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        if (n9 == 0 || !fd.bL && !fd.bN) {
            int n11 = n3 * g.D;
            int n12 = n4 * g.D;
            int n13 = n5 * g.D;
            int n14 = n6 * g.D;
            graphics.drawRegion(j.b((int)n2).b, n11, n12, n13, n14, n9, n7, n8, 0);
            return;
        }
        int n15 = n3 * g.D;
        int n16 = n4 * g.D;
        graphics.drawRegion(((p)j.b.get((Object)String.valueOf((int)n2))).b, n15, n16, n5 * g.D, n6 * g.D, 0, n7, n8, 0);
    }

    private static void F() {
        for (int i2 = 0; i2 < var_dQ_arr_a.length; ++i2) {
            if (j.var_dQ_arr_a[i2].G < 0) continue;
            dQ dQ2 = var_dQ_arr_a[var_dQ_arr_a[i2].G];
            dQ dQ3 = var_dQ_arr_a[i2];
            var_dQ_arr_a[i2].var_java_lang_String_a = dQ2.var_java_lang_String_a;
            dQ3.bl = dQ2.bl;
            dQ3.bk = dQ2.bk;
            dQ3.az = dQ2.az;
        }
    }

    public static void a(Vector vector, int n2, int n3, int n4, int n5, int n6) {
        v.a("avatar", "2.5.8");
        try {
            int n7;
            X = 0;
            byte[] byArray = v.byte_arr_a("avatarVs");
            if (byArray != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                V = dataInputStream.readInt();
                Y = dataInputStream.readInt();
                U = dataInputStream.readInt();
                W = dataInputStream.readInt();
                Z = dataInputStream.readInt();
            }
            if (!j.a()) {
                var_java_util_Vector_f = vector;
                int n8 = vector.size();
                for (int i2 = 0; i2 < n8; ++i2) {
                    p p2 = (p)vector.elementAt(i2);
                    l.a().b(p2.E);
                    X += 1;
                }
            } else {
                int n9 = vector.size();
                for (int i3 = 0; i3 < n9; ++i3) {
                    p p3 = (p)vector.elementAt(i3);
                    p p4 = j.p_a((int)p3.E);
                    if (p4 == null) {
                        var_java_util_Vector_f.addElement(p3);
                        l.a().b(p3.E);
                        X += 1;
                        continue;
                    }
                    if (p3.F == p4.F) continue;
                    l.a().b(p3.E);
                    X += 1;
                }
            }
            byArray = v.byte_arr_a("avatarImgData");
            var_java_lang_String_f = v.java_lang_String_a("partImageNormal");
            if (byArray == null) {
                n7 = 0;
            } else {
                var_da_arr_a = j.da_arr_a(byArray);
                n7 = 1;
            }
            if (n7 == 0) {
                U = n2;
                l.a().N();
                X += 1;
            } else if (U != n2) {
                U = n2;
                l.a().N();
                X += 1;
            }
            if (!j.b()) {
                V = n3;
                l.a().O();
                X += 1;
            } else if (V != n3) {
                V = n3;
                l.a().O();
                X += 1;
            } else {
                j.F();
            }
            byArray = v.byte_arr_a("avatarItemInfo");
            if (byArray == null) {
                n7 = 0;
            } else {
                j.b(byArray);
                n7 = 1;
            }
            if (n7 == 0) {
                W = n4;
                l.a().P();
                X += 1;
            } else if (W != n4) {
                W = n4;
                l.a().P();
                X += 1;
            }
            byArray = v.byte_arr_a("avatarMapItemType");
            if (byArray == null) {
                n7 = 0;
            } else {
                var_java_util_Vector_g = j.java_util_Vector_a(byArray);
                n7 = 1;
            }
            if (n7 == 0) {
                Y = n5;
                l.a().Q();
                X += 1;
            } else if (Y != n5) {
                Y = n5;
                l.a().Q();
                X += 1;
            }
            byArray = v.byte_arr_a("avatarMapType");
            if (byArray == null) {
                n7 = 0;
            } else {
                j.f(byArray);
                n7 = 1;
            }
            if (n7 == 0) {
                Z = n6;
                l.a().R();
                X += 1;
            } else if (Z != n6) {
                Z = n6;
                l.a().R();
                X += 1;
            }
            j.H();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    private static void b(p p2) {
        Object object;
        int n2;
        Image image = Image.createImage((int)p2.b.getWidth(), (int)p2.b.getHeight());
        Graphics graphics = image.getGraphics();
        graphics.setColor(16711935);
        graphics.fillRect(0, 0, image.getWidth(), image.getHeight());
        for (n2 = 0; n2 < var_da_arr_a.length; ++n2) {
            if (p2.E != j.var_da_arr_a[n2].aw) continue;
            graphics.drawRegion(p2.b, j.var_da_arr_a[n2].ax * g.D, j.var_da_arr_a[n2].ay * g.D, j.var_da_arr_a[n2].au * g.D, j.var_da_arr_a[n2].av * g.D, (int)n.M, (int)j.var_da_arr_a[n2].ax, (int)j.var_da_arr_a[n2].ay, 0);
        }
        for (n2 = 0; n2 < var_dQ_arr_a.length; ++n2) {
            if (var_dQ_arr_a[n2] == null || j.var_dQ_arr_a[n2].G < 0 || j.var_dQ_arr_a[n2].aH >= 2000) continue;
            object = (a)j.dQ_a(j.var_dQ_arr_a[n2].G);
            for (int i2 = 0; i2 < ((a)object).var_short_arr_a.length; ++i2) {
                da da2 = var_da_arr_a[((a)object).var_short_arr_a[i2]];
                if (((dR)j.var_dQ_arr_a[n2]).aI != p2.E) continue;
                int n3 = da2.ax * g.D;
                int n4 = da2.ay * g.D;
                int n5 = da2.au * g.D;
                int n6 = da2.av * g.D;
                graphics.drawRegion(j.b((int)p2.E).b, n3, n4, n5, n6, (int)n.M, (int)da2.ax, (int)da2.ay, 0);
            }
        }
        image = v.a(image, -65281);
        object = new p();
        new p().G = p2.G;
        ((p)object).E = p2.E;
        ((p)object).b = image;
        ((p)object).F = p2.F;
        b.put("" + ((p)object).E, object);
    }

    public static dQ dQ_a(short s2) {
        if (s2 >= 2000) {
            dQ dQ2 = (dQ)var_java_util_Hashtable_e.get(String.valueOf(s2));
            if (dQ2 == null) {
                dQ2 = new a();
                ((dQ)new a()).aH = (short)-1;
                var_java_util_Hashtable_e.put(String.valueOf(s2), dQ2);
                aY.a().j(s2);
            }
            return dQ2;
        }
        return var_dQ_arr_a[s2];
    }

    public static void b(String string) {
        try {
            RecordStore.deleteRecordStore((String)"2.5.8".concat(String.valueOf(string)));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void b(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (j.b((short)((short)n2)).aD != -1) {
            graphics.drawImage(j.b((short)((short)n2)).b, n3, n4, n5);
        }
    }

    public static void e(byte[] byArray) throws IOException, RecordStoreException {
        X -= 1;
        var_java_util_Vector_g.removeAllElements();
        var_java_util_Vector_g = j.java_util_Vector_a(byArray);
        v.a("avatarMapItemType", byArray);
        j.H();
    }

    public static Vector a(byte[] byArray, boolean bl2) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        int n2 = 1;
        if (!bl2) {
            n2 = dataInputStream.readShort();
        }
        Vector<dS> vector = new Vector<dS>();
        for (int i2 = 0; i2 < n2; ++i2) {
            dQ dQ2;
            int n3 = dataInputStream.readShort();
            int n4 = dataInputStream.readInt();
            short s2 = dataInputStream.readShort();
            short s3 = dataInputStream.readShort();
            if (s3 == -2) {
                dQ2 = new dS();
                new dS().aH = (short)n3;
                dQ2.var_int_arr_a[0] = n4;
                dQ2.var_int_arr_a[1] = s2;
                dQ2.G = s3;
                dQ2.var_java_lang_String_a = dataInputStream.readUTF();
                dQ2.bl = dataInputStream.readByte();
                dQ2.az = dataInputStream.readShort();
                vector.addElement((dS)dQ2);
                continue;
            }
            if (s3 != -1) {
                dQ2 = new dR();
                new dR().aH = (short)n3;
                dQ2.var_int_arr_a[0] = n4;
                dQ2.var_int_arr_a[1] = s2;
                dQ2.G = s3;
                ((dR)dQ2).aI = dataInputStream.readShort();
                vector.addElement((dS)dQ2);
                continue;
            }
            dQ2 = new a();
            new a().aH = (short)n3;
            dQ2.var_int_arr_a[0] = n4;
            dQ2.var_int_arr_a[1] = s2;
            dQ2.G = s3;
            dQ2.var_java_lang_String_a = dataInputStream.readUTF();
            dQ2.bl = dataInputStream.readByte();
            dQ2.bk = dataInputStream.readByte();
            ((a)dQ2).var_byte_b = dataInputStream.readByte();
            ((a)dQ2).var_byte_a = dataInputStream.readByte();
            dQ2.az = dataInputStream.readShort();
            ((a)dQ2).var_short_arr_a = new short[15];
            ((a)dQ2).var_byte_arr_a = new byte[15];
            ((a)dQ2).var_byte_arr_b = new byte[15];
            for (n3 = 0; n3 < 15; ++n3) {
                ((a)dQ2).var_short_arr_a[n3] = dataInputStream.readShort();
                ((a)dQ2).var_byte_arr_a[n3] = dataInputStream.readByte();
                ((a)dQ2).var_byte_arr_b[n3] = dataInputStream.readByte();
            }
            vector.addElement((dS)dQ2);
        }
        return vector;
    }

    public static DataInputStream a(String string) {
        byte[] byArray;
        if ((byArray = v.byte_arr_a(string)) == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        return new DataInputStream(byteArrayInputStream);
    }

    public static void void_a(Vector vector) {
        i = vector;
    }

    private static Vector java_util_Vector_a(byte[] byArray) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        short s2 = dataInputStream.readShort();
        Vector<_do> vector = new Vector<_do>();
        int n2 = 0;
        while (n2 < s2) {
            _do do_ = new _do();
            new _do().aE = dataInputStream.readShort();
            do_.a = dataInputStream.readUTF();
            dataInputStream.readUTF();
            do_.aj = dataInputStream.readShort();
            do_.b = dataInputStream.readShort();
            do_.ae = dataInputStream.readByte();
            do_.af = dataInputStream.readByte();
            do_.cm = dataInputStream.readShort();
            if (do_.cm == 32767) {
                do_.cm = -1;
            }
            if (do_.cm >= 0) {
                do_.cm *= 1000;
            }
            do_.aF = dataInputStream.readShort();
            do_.aW = dataInputStream.readByte();
            do_.ah = new Vector();
            byte by2 = dataInputStream.readByte();
            int n3 = 0;
            while (n3 < by2) {
                h h2 = new h();
                new h().H = dataInputStream.readByte();
                h2.I = dataInputStream.readByte();
                do_.ah.addElement(h2);
                n3 = (byte)(n3 + 1);
            }
            vector.addElement(do_);
            n2 = (byte)(n2 + 1);
        }
        return vector;
    }

    public static void void_a(byte[] byArray) throws IOException, RecordStoreException {
        X -= 1;
        var_dQ_arr_a = app.j.dQ_arr_a(app.j.a(byArray, false));
        v.a("avatarPart", byArray);
        j.F();
        j.H();
    }

    public static void I() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(GameMidlet.bQ);
            dataOutputStream.writeUTF(GameMidlet.W);
            v.a("avatarSV", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static boolean boolean_a(int n2) {
        if (n2 == 10 || n2 == 20 || n2 == 30 || n2 == 40 || n2 == 50) {
            return true;
        }
        return false;
    }

    public static el el_a(Vector vector, int n2) {
        int n3 = vector.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            el el2 = (el)vector.elementAt(i2);
            if (el2.P != n2) continue;
            return el2;
        }
        return null;
    }

    private static void f(byte[] byArray) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        h = new Vector();
        short s2 = dataInputStream.readShort();
        System.out.println("readMapItem: ".concat(String.valueOf(s2)));
        int n2 = 0;
        while (n2 < s2) {
            dn dn2 = new dn();
            new dn().V = dataInputStream.readShort();
            dn2.aD = dataInputStream.readShort();
            dn2.fc = dataInputStream.readByte();
            dn2.H = dataInputStream.readByte();
            dn2.I = dataInputStream.readByte();
            h.addElement(dn2);
            n2 = (byte)(n2 + 1);
        }
    }

    public static el a(int n2, Vector vector) {
        int n3 = vector.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            el el2 = (el)vector.elementAt(i2);
            if (j.dQ_a((short)el2.P).bk != n2) continue;
            return el2;
        }
        return null;
    }

    public static void K() {
        cZ cZ2;
        String string;
        Enumeration enumeration;
        if (c.size() > 50) {
            enumeration = c.keys();
            while (enumeration.hasMoreElements()) {
                string = (String)enumeration.nextElement();
                cZ2 = (cZ)c.get(string);
                if (cZ2.aD == -1 || System.currentTimeMillis() / 1000L - (long)cZ2.aD <= (long)fd.ch) continue;
                c.remove(string);
            }
        }
        if (d.size() > 50) {
            enumeration = d.keys();
            while (enumeration.hasMoreElements()) {
                string = (String)enumeration.nextElement();
                cZ2 = (cZ)d.get(string);
                if (cZ2.aD == -1 || System.currentTimeMillis() / 1000L - (long)cZ2.aD <= (long)fd.ch) continue;
                d.remove(string);
            }
        }
    }

    private static boolean b() throws IOException {
        byte[] byArray = v.byte_arr_a("avatarPart");
        if (var_java_lang_String_f == null) {
            char[] cArray = var_java_lang_String_g.toCharArray();
            int n2 = 0;
            for (int i2 = 1; i2 < cArray.length - 1; i2 += 2) {
                int n3 = Integer.parseInt(String.valueOf(cArray[i2]));
                n2 += n3;
            }
            String string = String.valueOf(n2);
            var_java_lang_String_f = string.length() + var_java_lang_String_g.substring(0, 5) + n2 + var_java_lang_String_g.substring(5, var_java_lang_String_g.length());
        }
        if (byArray == null) {
            return false;
        }
        var_dQ_arr_a = app.j.dQ_arr_a(app.j.a(byArray, false));
        return true;
    }

    private static p p_a(int n2) {
        int n3 = var_java_util_Vector_f.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            p p2 = (p)var_java_util_Vector_f.elementAt(i2);
            if (p2.E != n2) continue;
            return p2;
        }
        return null;
    }

    public static String java_lang_String_a(dQ dQ2) {
        if (dQ2.G >= 0) {
            return j.dQ_a((short)dQ2.G).var_java_lang_String_a;
        }
        return dQ2.var_java_lang_String_a;
    }

    public static int int_a(dQ dQ2) {
        byte by2 = dQ2.G >= 0 ? ((a)j.dQ_a((short)dQ2.G)).var_byte_a : ((a)dQ2).var_byte_a;
        return by2;
    }
}

