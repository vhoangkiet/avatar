package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import main.GameMidlet;

public final class dP
extends cV {
    private static dP a;
    static {
    }

    public final void O(int n2, int n3) {
        this.o((byte)59);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n3);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void a(boolean bl2, byte[] byArray) {
        this.o((byte)84);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeBoolean(true);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(byArray.length);
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                this.var_du_a.java_io_DataOutputStream_a().writeByte(byArray[i2]);
            }
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void l(short s2) {
        this.o((byte)-38);
        this.ag(s2);
        this.cd();
    }

    public final void aB(int n2) {
        System.out.println("doRequestYourInfo: ".concat(String.valueOf(n2)));
        this.o((byte)-22);
        this.ae(n2);
        this.cd();
    }

    public final void aA(int n2) {
        this.o((byte)-21);
        this.ae(n2);
        this.cd();
    }

    public final void N(int n2, int n3) {
        System.out.println("doJoinPark: " + n2 + "   " + n3);
        if (dI.ad == 0) {
            fd.ev();
        }
        this.o((byte)50);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(dk.ea);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(dk.dn);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.cd();
    }

    public final void d(int n2, boolean bl2) {
        this.o((byte)-19);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeBoolean(bl2);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void aC(int n2) {
        this.o((byte)89);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(0);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void b(int n2, int n3, int n4, int n5) {
        fB.fy();
        this.o((byte)54);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n4);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n5);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void dC() {
        this.o((byte)85);
        this.cd();
    }

    public final void j(int n2, int n3, int n4) {
        this.o((byte)-78);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n4);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void i(int n2, int n3, int n4) {
        this.o((byte)-77);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n4);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public static dP a() {
        if (a == null) {
            a = new dP();
        }
        return a;
    }

    public final void h(int n2, int n3, int n4) {
        System.out.println("doGiftGiving: " + n2 + "    " + GameMidlet.l.ag);
        this.o((byte)58);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeShort(n3);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n4);
        }
        catch (IOException iOException) {}
        this.cd();
    }

    public final void Q(int n2, int n3) {
        System.out.println("doRequestWedding");
        this.o((byte)93);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n3);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.cd();
    }

    public final void s(byte by2) {
        this.o((byte)60);
        this.af(by2);
        this.cd();
    }

    public final void P(int n2, int n3) {
        this.o((byte)-68);
        try {
            this.var_du_a.java_io_DataOutputStream_a().writeByte(n2);
            this.var_du_a.java_io_DataOutputStream_a().writeInt(n3);
        }
        catch (Exception exception) {}
        this.cd();
    }

    public final void p(String string) {
        fB.fy();
        if (GameMidlet.im == 10) {
            this.o((byte)77);
        } else {
            this.o((byte)55);
        }
        this.l(string);
        this.cd();
    }
}

