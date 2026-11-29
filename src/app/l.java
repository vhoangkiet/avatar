package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import main.GameMidlet;

public final class l
extends cV {
    private static l a;
    static {
    }

    public final void b(dn dn2) {
        this.o((byte)-66);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(dn2.aD);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dn2.H / 24);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dn2.I / 24);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dn2.aq);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void d(short s2) {
        this.o((byte)-84);
        this.af(s2);
        this.cd();
    }

    public final void N() {
        this.o((byte)-15);
        this.cd();
        fd.x(et.bL);
    }

    public final void P() {
        this.o((byte)-37);
        this.cd();
        fd.x(et.bL);
    }

    public final void M() {
        this.o((byte)-11);
        this.ae(dl.cO);
        this.cd();
    }

    public final void R() {
        this.o((byte)-41);
        this.cd();
    }

    public final void c(short s2) {
        this.o((byte)-80);
        this.ag(s2);
        this.cd();
    }

    public final void m(int n2) {
        fd.ev();
        this.o((byte)-65);
        this.ae(n2);
        this.cd();
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.o((byte)-71);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n4);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n5);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n6);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n7);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void a(String string, int n2, int n3) {
        this.o((byte)-75);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeUTF(string);
            if (n3 == 1) {
                this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            }
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void h(int n2, int n3) {
        this.o((byte)-24);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void q(int n2) {
        this.o((byte)-104);
        this.ae(n2);
        this.cd();
    }

    public final void Q() {
        this.o((byte)-40);
        this.cd();
    }

    public final void p(int n2) {
        this.o((byte)-70);
        this.ae(n2);
        this.cd();
    }

    public final void o(int n2) {
        this.o((byte)-69);
        this.ae(n2);
        this.cd();
    }

    public final void n(int n2) {
        this.o((byte)-67);
        this.af(n2);
        this.cd();
    }

    public final void l(int n2) {
        if (GameMidlet.im == 9 || GameMidlet.im == 11) {
            this.o((byte)57);
            this.af(n2);
            this.cd();
        }
    }

    public static l a() {
        if (a == null) {
            a = new l();
        }
        return a;
    }

    public final void a(dn dn2) {
        System.out.println("doBuyItemHouse; " + dn2.aD);
        this.o((byte)-74);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(dn2.aD);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dn2.H / 24);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dn2.I / 24);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(dn2.fc);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void b(short s2) {
        this.o((byte)-14);
        this.ag(s2);
        this.cd();
        fd.x(et.bL);
    }

    public final void O() {
        this.o((byte)-16);
        this.cd();
        fd.x(et.bL);
    }

    public final void a(short[] sArray, int n2) {
        this.o((byte)-46);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(sArray.length);
            for (n2 = 0; n2 < sArray.length; ++n2) {
                this.var_du_a.java_io_DataOutputStream_a().writeByte(sArray[n2]);
            }
            this.var_du_a.java_io_DataOutputStream_a().writeShort(0);
        }
        catch (Exception exception) {}
        this.cd();
    }
}

