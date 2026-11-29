package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.Vector;

public final class A
extends cV {
    private static A a;
    static {
    }

    public final void a(boolean bl2) {
        try {
            this.h((byte)16);
            this.var_du_a.java_io_DataOutputStream_a().writeBoolean(bl2);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void c(Vector vector) {
        try {
            this.h((byte)21);
            if (vector.size() > 0) {
                for (int i2 = 0; i2 < vector.size(); ++i2) {
                    dX dX2 = (dX)vector.elementAt(i2);
                    this.var_du_a.java_io_DataOutputStream_a().writeByte(dX2.ga);
                    dX2.ga = 0;
                }
            }
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void a(byte by2, byte by3, String string) {
        this.o((byte)8);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by3);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void h(byte by2) throws IOException {
        super.o(by2);
        this.var_du_a.java_io_DataOutputStream_a().writeByte(s.T);
        this.var_du_a.java_io_DataOutputStream_a().writeByte(s.O);
    }

    public final void aK() {
        this.o((byte)-18);
        this.cd();
    }

    public final void v(int n2) {
        try {
            this.h((byte)56);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void aP() {
        try {
            this.h((byte)24);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.cd();
    }

    public final void i(byte by2) {
        try {
            this.h((byte)21);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void a(byte by2, byte by3) {
        try {
            this.h((byte)65);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void aI() {
        this.o((byte)6);
        this.cd();
    }

    public final void a(x[] xArray) {
        try {
            this.h((byte)65);
            int n2 = -1;
            for (int i2 = 0; i2 < 10; ++i2) {
                if (xArray[i2].Y != 0) {
                    if (xArray[i2].Y != n2 && n2 != -1) {
                        this.var_du_a.java_io_DataOutputStream_a().writeByte(-1);
                    }
                    n2 = xArray[i2].Y;
                    this.var_du_a.java_io_DataOutputStream_a().writeByte(xArray[i2].Z);
                    continue;
                }
                if (n2 == -1) continue;
                this.var_du_a.java_io_DataOutputStream_a().writeByte(-1);
                n2 = -1;
            }
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void w(int n2) {
        try {
            this.h((byte)19);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void aM() {
        try {
            this.h((byte)63);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void a(int[] nArray, int n2) {
        try {
            this.h((byte)68);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            for (n2 = 0; n2 < 5 && nArray[n2] != -1; ++n2) {
                this.var_du_a.java_io_DataOutputStream_a().writeByte(nArray[n2]);
            }
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void k(int n2, int n3) {
        try {
            this.h((byte)21);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.cd();
    }

    public final void aO() {
        try {
            this.h((byte)20);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void g(byte by2) {
        this.o((byte)7);
        this.af(by2);
        this.cd();
    }

    public final void aQ() {
        try {
            this.h((byte)49);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void e(String string) {
        try {
            this.h((byte)9);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void aJ() {
        this.o((byte)28);
        this.cd();
    }

    public final void x(int n2) {
        try {
            this.h((byte)11);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void b(int[] nArray) {
        try {
            this.h((byte)67);
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (nArray[i2] == -1) continue;
                this.var_du_a.java_io_DataOutputStream_a().writeByte(nArray[i2]);
            }
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void f(String string) {
        try {
            this.h((byte)18);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void j(byte[] byArray) {
        try {
            this.h((byte)21);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(byArray.length);
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                this.var_du_a.java_io_DataOutputStream_a().write(byArray[i2]);
            }
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void a(int[] nArray, byte by2) {
        try {
            this.h((byte)64);
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                this.var_du_a.java_io_DataOutputStream_a().writeByte(nArray[i2]);
            }
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void aN() {
        try {
            this.h((byte)15);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public static A a() {
        if (a == null) {
            a = new A();
        }
        return a;
    }

    public final void a(dZ[][] dZArray) {
        try {
            this.h((byte)64);
            for (int i2 = 0; i2 < 8; ++i2) {
                for (int i3 = 0; i3 < 8; ++i3) {
                    if (!dZArray[i2][i3].bc) continue;
                    dZArray[i2][i3].bc = false;
                    this.var_du_a.java_io_DataOutputStream_a().writeByte((i2 << 3) + i3);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.cd();
    }

    public final void aL() {
        try {
            this.h((byte)49);
        }
        catch (Exception exception) {}
        this.cd();
    }

}

