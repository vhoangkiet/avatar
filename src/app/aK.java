package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

public final class aK
extends cV {
    private static aK a;
    static {
    }

    public final void G(int n2) {
        this.o((byte)69);
        this.ae(n2);
        this.cd();
    }

    public final void v(int n2, int n3) {
        this.o((byte)74);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void u(int n2, int n3) {
        this.o((byte)70);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void g(short s2) {
        this.o((byte)82);
        this.ag(s2);
        this.cd();
    }

    public final void bx() {
        this.o((byte)55);
        this.cd();
        fd.x(et.bK);
    }

    public final void B(int n2, int n3) {
        this.o((byte)94);
        this.af(n2);
        if (n2 == 1) {
            this.af(n3);
        }
        this.cd();
    }

    public final void f(short s2) {
        this.o((byte)63);
        this.ag(s2);
        this.cd();
    }

    public final void A(int n2, int n3) {
        this.o((byte)90);
        this.af(n2);
        if (n2 == 1) {
            this.af(n3);
        }
        this.cd();
    }

    public final void a(int n2, byte by2) {
        this.o((byte)73);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void e(short s2) {
        this.o((byte)54);
        this.ag(s2);
        this.cd();
        fd.x(et.bK);
    }

    public final void H(int n2) {
        this.o((byte)84);
        this.af(n2);
        this.cd();
    }

    public final void a(short s2, byte by2, int n2) {
        this.o((byte)62);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(s2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(by2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
        }
        catch (IOException iOException) {}
        this.cd();
        fd.eu();
    }

    public static aK a() {
        if (a == null) {
            a = new aK();
        }
        return a;
    }

    public final void I(int n2) {
        this.o((byte)86);
        this.af(n2);
        this.cd();
    }

    public final void w(int n2, int n3) {
        this.o((byte)72);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void z(int n2, int n3) {
        this.o((byte)81);
        this.af(n2);
        if (n2 == 1) {
            this.af(n3);
        }
        this.cd();
    }

    public final void a(d d2, int n2) {
        fd.eu();
        this.o((byte)71);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(d2.var_byte_c);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void f(int n2, int n3, int n4) {
        System.out.println("doUsingItem: " + n3 + "    " + n4);
        this.o((byte)65);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n4);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void J(int n2) {
        this.o((byte)93);
        this.af(n2);
        this.cd();
    }

    public final void e(int n2, int n3, int n4) {
        this.o((byte)64);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n4);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void K(int n2) {
        this.o((byte)96);
        this.af(0);
        this.cd();
    }

    public final void y(int n2, int n3) {
        this.o((byte)80);
        this.af(n2);
        if (n2 == 1) {
            this.af(n3);
        }
        this.cd();
    }

    public final void t(int n2, int n3) {
        System.out.println("doHervest: " + n2 + "   " + n3);
        this.o((byte)66);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void F(int n2) {
        this.o((byte)61);
        this.ae(n2);
        this.cd();
    }

    public final void by() {
        this.o((byte)56);
        this.cd();
        fd.x(et.bK);
    }

    public final void h(short s2) {
        fd.ev();
        this.o((byte)91);
        this.ag(s2);
        this.cd();
    }

    public final void x(int n2, int n3) {
        this.o((byte)75);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void bz() {
        this.o((byte)60);
        this.cd();
    }
}

