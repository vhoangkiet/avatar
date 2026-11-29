package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.SocketConnection
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.SocketConnection;

public final class en
implements cW {
    public boolean bq;
    boolean bs;
    public int gZ;
    private Thread var_java_lang_Thread_a;
    private byte bJ;
    public String Y = "";
    private final ek var_ek_a = new ek(this);
    public byte[] z = null;
    private byte bK;
    public DataInputStream var_java_io_DataInputStream_b;
    public static String Z;
    public cR var_cR_a;
    private DataOutputStream var_java_io_DataOutputStream_a;
    long y;
    public int aC;
    public Thread var_java_lang_Thread_b;
    private SocketConnection var_javax_microedition_io_SocketConnection_a;
    private static en var_en_b;
    public static boolean bt;
    public boolean br;

    static {
        var_en_b = new en();
        Z = "";
    }

    private void dP() {
        this.z = null;
        this.bJ = (byte)0;
        this.bK = (byte)0;
        try {
            this.bq = false;
            this.br = false;
            if (this.var_javax_microedition_io_SocketConnection_a != null) {
                this.var_javax_microedition_io_SocketConnection_a.close();
                this.var_javax_microedition_io_SocketConnection_a = null;
            }
            if (this.var_java_io_DataOutputStream_a != null) {
                this.var_java_io_DataOutputStream_a.close();
                this.var_java_io_DataOutputStream_a = null;
            }
            if (this.var_java_io_DataInputStream_b != null) {
                this.var_java_io_DataInputStream_b.close();
                this.var_java_io_DataInputStream_b = null;
            }
            this.var_java_lang_Thread_b = null;
            System.gc();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    @Override
    public final void e(du du2) {
        this.var_ek_a.g(du2);
    }

    static void void_a(en en2) {
        en2.dP();
    }

    static void a(en en2, du du2) {
        en2.h(du2);
    }

    static ek ek_a(en en2) {
        return en2.var_ek_a;
    }

    public final boolean o() {
        return this.bq;
    }

    private synchronized void h(du du2) {
        byte[] byArray = du2.byte_arr_a();
        try {
            int n2;
            if (this.bs) {
                n2 = this.a(du2.bd);
                this.var_java_io_DataOutputStream_a.writeByte(n2);
            } else {
                this.var_java_io_DataOutputStream_a.writeByte(du2.bd);
            }
            if (byArray != null) {
                int n3;
                n2 = byArray.length;
                if (this.bs) {
                    n3 = this.a((byte)(n2 >> 8));
                    this.var_java_io_DataOutputStream_a.writeByte(n3);
                    byte by2 = this.a((byte)n2);
                    this.var_java_io_DataOutputStream_a.writeByte(by2);
                } else {
                    this.var_java_io_DataOutputStream_a.writeShort(n2);
                }
                if (this.bs) {
                    for (n3 = 0; n3 < byArray.length; ++n3) {
                        byArray[n3] = this.a(byArray[n3]);
                    }
                }
                this.var_java_io_DataOutputStream_a.write(byArray);
                this.gZ += 5 + byArray.length;
            } else {
                this.var_java_io_DataOutputStream_a.writeShort(0);
                this.gZ += 5;
            }
            this.var_java_io_DataOutputStream_a.flush();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    static void a(en en2, DataOutputStream dataOutputStream) {
        en2.var_java_io_DataOutputStream_a = dataOutputStream;
    }

    public final void a(cR cR2) {
        this.var_cR_a = cR2;
    }

    public final void s(String string) {
        if (!this.bq && !this.br) {
            Z = string == null ? "" : string;
            this.bs = false;
            this.var_javax_microedition_io_SocketConnection_a = null;
            this.var_java_lang_Thread_a = new Thread(new dG(this, string));
            this.var_java_lang_Thread_a.start();
        }
    }

    static void a(en en2, SocketConnection socketConnection) {
        en2.var_javax_microedition_io_SocketConnection_a = socketConnection;
    }

    static SocketConnection javax_microedition_io_SocketConnection_a(en en2) {
        return en2.var_javax_microedition_io_SocketConnection_a;
    }

    public final void dO() {
        this.dP();
    }

    public static en a() {
        return var_en_b;
    }

    private byte a(byte by2) {
        byte[] byArray = this.z;
        byte by3 = this.bK;
        this.bK = (byte)(by3 + 1);
        by2 = (byte)(byArray[by3] & 255 ^ by2 & 255);
        if (this.bK >= this.z.length) {
            this.bK = (byte)(this.bK % this.z.length);
        }
        return by2;
    }

    static byte a(en en2, byte by2) {
        byte[] byArray = en2.z;
        byte by3 = en2.bJ;
        en2.bJ = (byte)(by3 + 1);
        by2 = (byte)(byArray[by3] & 255 ^ by2 & 255);
        if (en2.bJ >= en2.z.length) {
            en2.bJ = (byte)(en2.bJ % en2.z.length);
        }
        return by2;
    }
}

