package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class du {
    public byte bd;
    private ByteArrayOutputStream var_java_io_ByteArrayOutputStream_a = null;
    private DataInputStream b = null;
    private ByteArrayInputStream var_java_io_ByteArrayInputStream_a = null;
    private DataOutputStream var_java_io_DataOutputStream_a = null;

    public du() {
    }

    public du(byte by2) {
        this.bd = by2;
        this.var_java_io_ByteArrayOutputStream_a = new ByteArrayOutputStream();
        this.var_java_io_DataOutputStream_a = new DataOutputStream(this.var_java_io_ByteArrayOutputStream_a);
    }

    public du(byte by2, byte[] byArray) {
        this.bd = by2;
        this.var_java_io_ByteArrayInputStream_a = new ByteArrayInputStream(byArray);
        this.b = new DataInputStream(this.var_java_io_ByteArrayInputStream_a);
    }

    public final byte[] byte_arr_a() {
        return this.var_java_io_ByteArrayOutputStream_a.toByteArray();
    }

    public final DataInputStream java_io_DataInputStream_a() {
        return this.b;
    }

    public final void cZ() {
        try {
            if (this.b != null) {
                this.b.close();
            }
            if (this.var_java_io_DataOutputStream_a != null) {
                this.var_java_io_DataOutputStream_a.close();
                return;
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final DataOutputStream java_io_DataOutputStream_a() {
        return this.var_java_io_DataOutputStream_a;
    }
}

