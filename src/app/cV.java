package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

public class cV {
    protected du var_du_a;
    private en var_en_a = en.a();

    public final void l(String string) {
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    protected final void ae(int n2) {
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    protected final void af(int n2) {
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    public final void cd() {
        this.var_en_a.e(this.var_du_a);
        this.var_du_a.cZ();
    }

    protected final void ag(int n2) {
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    public final void o(byte by2) {
        this.var_du_a = new du(by2);
    }
}

