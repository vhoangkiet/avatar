package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import java.io.IOException;
import javax.microedition.rms.RecordStore;
import main.GameMidlet;

public final class aY
extends cV {
    private static aY a;
    static {
    }

    public final void bJ() {
        this.o((byte)-1);
        this.af(GameMidlet.im);
        this.cd();
        this.o((byte)-17);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(GameMidlet.bQ);
            Runtime runtime = Runtime.getRuntime();
            this.var_du_a.java_io_DataOutputStream_a().writeInt((int)(runtime.totalMemory() / 1024L));
            String string = System.getProperty("microedition.platform");
            if (string == null) {
                string = "null";
            }
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(aY.g());
            this.var_du_a.java_io_DataOutputStream_a().writeInt(fd.var_int_C);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(fd.aF);
            this.var_du_a.java_io_DataOutputStream_a().writeBoolean(fd.var_boolean_bP);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(g.D - 1);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF("2.5.8");
            System.out.println("setProviderAndClientType: " + eb.m + "    " + dx.m + "    " + dp.J);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(eb.m);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(dx.m);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(dp.J);
        }
        catch (IOException iOException) {}
        this.cd();
        this.o((byte)-79);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(GameMidlet.W);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.cd();
    }

    public final void S(int n2) {
        this.o((byte)-47);
        this.ae(n2);
        this.cd();
    }

    public final void Q(int n2) {
        this.o((byte)34);
        this.ae(n2);
        this.cd();
    }

    public final void R(int n2) {
        this.o((byte)61);
        this.af(n2);
        this.cd();
    }

    public final void b(byte by2, String string) {
        if (string == null) {
            string = "";
        }
        this.o((byte)-55);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.cd();
    }

    public final void b(String string, String string2, String string3) {
        this.o((byte)-56);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void d(int n2, String string) {
        this.o((byte)-6);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void l(byte by2) {
        this.o((byte)-58);
        this.af(by2);
        this.cd();
    }

    public final void Y(int n2) {
        this.o((byte)-90);
        this.af(n2);
        this.cd();
    }

    public final void n(byte by2) {
        this.o((byte)-94);
        this.af(by2);
        this.cd();
    }

    public final void aa(int n2) {
        this.o((byte)2);
        this.af(n2);
        this.cd();
    }

    public final void ac(int n2) {
        this.o((byte)-106);
        this.af(n2);
        this.cd();
    }

    public final void a(int n2, byte by2, String string) {
        this.o((byte)-60);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void i(short s2) {
        this.o((byte)-95);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dp.bc);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(0);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(s2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void Z(int n2) {
        fd.ev();
        this.o((byte)-99);
        this.af(n2);
        this.cd();
    }

    public final void b(int n2, int n3, short s2) {
        this.o((byte)-89);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(s2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void e(int n2, String string) {
        this.o((byte)-72);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public static aY a() {
        if (a == null) {
            a = new aY();
        }
        return a;
    }

    public final void bK() {
        this.o((byte)-35);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(GameMidlet.l.var_byte_b);
            int n2 = GameMidlet.l.var_java_util_Vector_b.size();
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                el el2 = (el)GameMidlet.l.var_java_util_Vector_b.elementAt(i2);
                this.var_du_a.java_io_DataOutputStream_a().writeShort(el2.P);
            }
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void a(String string, byte by2) {
        this.o((byte)-88);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(0);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void E(int n2, int n3) {
        this.o((byte)-36);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void e(String string, String string2) {
        this.o((byte)-88);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(1);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void k(byte by2) {
        this.o((byte)-51);
        this.af(by2);
        this.cd();
    }

    public final void j(short s2) {
        this.o((byte)-97);
        this.ag(s2);
        this.cd();
    }

    public final void T(int n2) {
        this.o((byte)-1);
        this.af(n2);
        this.cd();
    }

    public final void a(byte by2, short s2) {
        this.o((byte)-107);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(s2);
            this.cd();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void F(int n2, int n3) {
        System.out.println("doRequestCmdRotate: ".concat(String.valueOf(n2)));
        this.o((byte)-83);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void a(int n2, byte by2, int n3, byte by3) {
        this.o((byte)-81);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void a(short s2, byte by2) {
        this.o((byte)-48);
        this.var_du_a = new du((byte)-48);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(s2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void k(short s2) {
        this.o((byte)-98);
        this.ag(s2);
        this.cd();
    }

    public final void U(int n2) {
        this.o((byte)-49);
        System.out.println("requestShop: ".concat(String.valueOf(n2)));
        this.af(n2);
        this.cd();
    }

    public final void m(byte by2) {
        this.o((byte)-92);
        if (by2 != -1) {
            this.af(by2);
        }
        this.cd();
    }

    public final void ab(int n2) {
        this.o((byte)-102);
        this.ae(n2);
        this.cd();
    }

    public final void W(int n2) {
        this.o((byte)-53);
        this.af(n2);
        this.cd();
    }

    public final void X(int n2) {
        System.out.println("doCommunicate: ".concat(String.valueOf(n2)));
        this.o((byte)-61);
        this.ae(n2);
        this.cd();
    }

    public final void a(String string, String string2, String string3) {
        this.o((byte)-2);
        try {
            System.out.println("loginaaaaaaaaaaaaaa: " + string + "    " + string2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string2);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void a(short s2, int n2) {
        this.o((byte)-64);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(s2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void d(String string, String string2) {
        this.o((byte)-62);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string2);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void V(int n2) {
        this.o((byte)-52);
        this.ae(n2);
        this.cd();
    }

    public final void a(int n2, byte by2, int n3) {
        this.o((byte)-59);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void G(int n2, int n3) {
        fd.ev();
        this.o((byte)5);
        this.af(n2);
        this.ae(n3);
        this.cd();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int g() {
        long l2;
        block13: {
            l2 = 0L;
            RecordStore recordStore = null;
            try {
                recordStore = RecordStore.openRecordStore((String)"textrms", (boolean)true);
                l2 = recordStore.getSizeAvailable() + recordStore.getSize();
            }
            catch (Exception exception) {
                try {
                    if (recordStore != null) {
                        recordStore.closeRecordStore();
                    }
                    RecordStore.deleteRecordStore((String)"textrms");
                }
                catch (Exception exception2) {}
                break block13;
            }
            catch (Throwable throwable) {
                try {
                    if (recordStore != null) {
                        recordStore.closeRecordStore();
                    }
                    RecordStore.deleteRecordStore((String)"textrms");
                    throw throwable;
                }
                catch (Exception exception) {}
                throw throwable;
            }
            try {
                if (recordStore != null) {
                    recordStore.closeRecordStore();
                }
                RecordStore.deleteRecordStore((String)"textrms");
            }
            catch (Exception exception) {}
        }
        if (l2 <= 0L) return (int)l2;
        l2 /= 1024L;
        return (int)l2;
    }

    public final void c(String string, String string2, String string3) {
        System.out.println("doRegisterByEmail: " + string + "   " + string2 + "   " + string3);
        this.o((byte)-25);
        try {
            this.l(string);
            this.l(string2);
            this.l(string3);
            this.af(0);
            this.cd();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}

