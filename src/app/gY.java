package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.lcdui.Graphics;

public final class gY
extends hc {
    public static boolean dO;
    private volatile boolean dW;
    private int bj;
    public static boolean dR;
    public static boolean dP;
    public static boolean dN;
    public static boolean dS;
    public static boolean dQ;
    public static int jF;
    public static boolean dT;
    private final boolean dV;
    public static boolean dM;
    private final boolean dU;
    public gY() {
        this.dX = dM;
        this.dY = dN;
        this.dZ = dO;
        this.ea = dP;
        this.eb = dQ;
        this.ec = dR;
        this.ed = dS;
        this.ee = dT;
        this.gS = jF;
        this.dU = dM || dO || dN || dP ? true : false;
        this.dV = dQ || dR || dS || dT ? true : false;
    }

    static {
        dM = true;
        dN = true;
        dO = true;
        jF = -1;
        gY.dl();
    }

    static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("FarmFriendSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                dM = dataInputStream.readBoolean();
                dN = dataInputStream.readBoolean();
                dO = dataInputStream.readBoolean();
                dP = dataInputStream.readBoolean();
                dQ = dataInputStream.readBoolean();
                dR = dataInputStream.readBoolean();
                dS = dataInputStream.readBoolean();
                dT = dataInputStream.readBoolean();
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {
                fK.I("FarmFriendSettings");
            }
        }
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        String string;
        if ((string = hg.a.A()) != null) {
            fz.a(graphics, "Friend: ".concat(String.valueOf(string)), n2);
            n2 += 20;
        }
        fz.a(graphics, this.y(), n2);
        fz.a(graphics, "C\u1ecf \u0111\u00e3 di\u1ec7t: " + this.lN, n2 + 14);
        fz.a(graphics, "S\u00e2u \u0111\u00e3 di\u1ec7t: " + this.lO, n2 + 28);
    }

    static boolean k(long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (System.currentTimeMillis() < l3) {
            if (fv.a.w() != 53) {
                return true;
            }
            fU.f(100L);
        }
        return false;
    }

    @Override
    protected void eB() throws Exception {
        fv fv2 = fv.a;
        if (!this.dU && !this.dV) {
            fi.eL();
            fL.K("B\u1ea1n kh\u00f4ng b\u1eadt b\u1ea5t k\u1ef3 ch\u1ee9c n\u0103ng ch\u0103m s\u00f3c n\u00e0o. Vui l\u00f2ng xem l\u1ea1i c\u00e0i \u0111\u1eb7t!");
            return;
        }
        if (this.ar()) {
            fi.eL();
            fL.K(this.z());
            return;
        }
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (!fv2.L()) {
            if (fv2.w() == 53) {
                this.id();
                return;
            }
            if (fv2.w() == 25) {
                this.ie();
                return;
            }
            long l2 = System.currentTimeMillis() - this.F;
            if (fv2.F() && l2 < 2000L) {
                fU.f(2000L - l2);
            }
            if (fE.t(25)) {
                fU.f(3000L);
            }
        }
    }

    @Override
    public String toString() {
        return "Farm gi\u00fap b\u1ea1n";
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeBoolean(dM);
            dataOutputStream.writeBoolean(dN);
            dataOutputStream.writeBoolean(dO);
            dataOutputStream.writeBoolean(dP);
            dataOutputStream.writeBoolean(dQ);
            dataOutputStream.writeBoolean(dR);
            dataOutputStream.writeBoolean(dS);
            dataOutputStream.writeBoolean(dT);
            dataOutputStream.flush();
            fK.b("FarmFriendSettings", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    @Override
    protected boolean b(C c2) {
        if (c2.bi < 5 && c2.bh != -1) {
            return true;
        }
        return false;
    }

    private void id() {
        fv fv2;
        if ((fv2 = fv.a).E()) {
            fv2.eu();
        }
        this.bj += 1;
        if (!this.as() && !this.at()) {
            fU.f(1000L);
            hg.a.ih();
            if (!gY.k(15000L)) {
                fv2.fc();
            }
            fU.f(2000L);
        }
    }

    private boolean ap() {
        this.dW = true;
        try {
            long l2 = System.currentTimeMillis() + 30000L;
            int n2 = fH.a.H();
            while (System.currentTimeMillis() < l2) {
                if (!this.dW || fH.a.H() != n2) {
                    return false;
                }
                if (fv.a.w() == 53) {
                    return true;
                }
                fU.f(100L);
            }
            return false;
        }
        finally {
            this.dW = false;
        }
    }

    private void ie() {
        int n2;
        hg hg2;
        if (!(hg2 = hg.a).af()) {
            n2 = hh.y.H();
            hg2.aK();
            if (hh.y.b(n2, 15000L)) {
                fU.f(1000L);
            }
        }
        if (hg2.ag()) {
            hg2.ho();
        }
        n2 = -1;
        i[] iArray = hg2.i_arr_a();
        if (iArray.length > 0) {
            i i2;
            if (this.bj >= iArray.length) {
                this.bj = 0;
            }
            if ((i2 = iArray[this.bj]) != null) {
                n2 = i2.ag;
            }
        }
        if (n2 == -1) {
            hg2.hp();
            fL.K("B\u1ea1n kh\u00f4ng c\u00f3 b\u1ea5t k\u1ef3 b\u1ea1n b\u00e8 n\u00e0o!");
            fi.eL();
            return;
        }
        hg2.bp(n2);
        if (this.ap()) {
            fv.a.eu();
            fU.f(1000L);
        }
    }

    @Override
    protected boolean boolean_b(String string) {
        if (this.dW && string.equals("N\u00f4ng tr\u1ea1i \u0111ang c\u00f3 ng\u01b0\u1eddi")) {
            this.bj += 1;
            this.dW = false;
            return true;
        }
        return super.boolean_b(string);
    }

    public static void aD() {
        fi.void_a(new gY());
    }
}

