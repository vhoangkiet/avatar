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
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class gP
extends fh {
    public long aL;
    public static boolean dy;
    private static gP a;
    private boolean dD;
    private static boolean dA;
    public static boolean dw;
    public static final String[] ak;
    public static final String[] aj;
    private boolean dC = true;
    private static dU[] b;
    private static int[] ad;
    private static boolean dB;
    public static byte bY;
    public static boolean dx;
    public static final boolean[] m;
    public static boolean dz;
    public long ap;
    private static long aK;
    public static int lm;
    public gP() {
        this.dD = true;
    }

    static {
        int[] nArray = new int[9];
        nArray[0] = 100;
        nArray[1] = 500;
        nArray[2] = 1000;
        nArray[3] = 2000;
        nArray[4] = 5000;
        nArray[5] = 10000;
        nArray[6] = 20000;
        nArray[7] = 30000;
        nArray[8] = 50000;
        ad = nArray;
        String[] stringArray = new String[9];
        stringArray[0] = "100";
        stringArray[1] = "500";
        stringArray[2] = "1000";
        stringArray[3] = "2000";
        stringArray[4] = "5000";
        stringArray[5] = "10000";
        stringArray[6] = "20000";
        stringArray[7] = "30000";
        stringArray[8] = "50000";
        aj = stringArray;
        String[] stringArray2 = new String[8];
        stringArray2[0] = "X2";
        stringArray2[1] = "X3";
        stringArray2[2] = "X4";
        stringArray2[3] = "X5";
        stringArray2[4] = "X6";
        stringArray2[5] = "X7";
        stringArray2[6] = "X8";
        stringArray2[7] = "X9 tr\u1edf l\u00ean";
        ak = stringArray2;
        bY = (byte)2;
        dw = true;
        lm = 60;
        dx = true;
        m = new boolean[8];
        dA = true;
        for (int i2 = 0; i2 < m.length; ++i2) {
            gP.m[i2] = true;
        }
        gP.dl();
    }

    public static void aD() {
        gP gP2 = gP.gP_a();
        fi.void_a(gP2);
        gP2.hP();
    }

    static void el() {
        gr gr2 = app.gr.a(false);
        app.gr.a(false).kp = lm;
        fi.b(gr2);
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        int n3 = (int)((this.ap - System.currentTimeMillis()) / 1000L);
        fz.a(graphics, "Farming: " + (n3 > 0 ? fQ.h(n3) : "xin ch\u1edd..."), n2);
    }

    @Override
    public String toString() {
        return "Auto \u0111ua pet";
    }

    private void j(fv fv2) {
        if (Math.abs(fv2.z() - 720) > 50 || Math.abs(fv2.A() - 50) > 50) {
            fv2.V(720, 50);
            fv2.Y(720, 50);
            fv2.c(720, 50, 2, 0);
            fU.f(500L);
        }
        fv2.fg();
        gS.a.bD(fv2.w());
        fv2.T(12);
        long l2 = System.currentTimeMillis() + 15000L;
        while (!gS.a.ao()) {
            if (System.currentTimeMillis() >= l2) {
                return;
            }
            fU.f(200L);
        }
        this.eG();
    }

    private void hR() {
        if (!(dy && this.dC || dz && this.dD)) {
            return;
        }
        this.dC = false;
        this.dD = false;
        Vector vector = fs.a(5000L);
        if (vector != null) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                Object e2 = vector.elementAt(i2);
                if (!(e2 instanceof el)) continue;
                short s2 = ((el)e2).P;
                if ((s2 == 2182 || s2 == 2183) && dy) {
                    fv.a.X(s2, 1);
                    fU.f(50L);
                    continue;
                }
                if (s2 != 2184 && s2 != 2185 || !dz) continue;
                fv.a.X(s2, 1);
                fU.f(50L);
            }
        }
    }

    @Override
    protected void A(String string) {
        if ((dy || dz) && string.startsWith("Ch\u00fac m\u1eebng b\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c") && (string.indexOf("th\u1ebb x5") != -1 || string.indexOf("th\u1ebb x2") != -1)) {
            if (string.indexOf("quay s\u1ed1") != -1) {
                this.dC = true;
                return;
            }
            if (string.indexOf("n\u00e2ng c\u1ea5p") != -1) {
                this.dD = true;
            }
        }
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(bY);
            dataOutputStream.writeBoolean(dw);
            dataOutputStream.writeInt(lm);
            dataOutputStream.writeBoolean(dx);
            dataOutputStream.writeBoolean(dy);
            dataOutputStream.writeBoolean(dz);
            for (int i2 = 0; i2 < m.length; ++i2) {
                dataOutputStream.writeBoolean(m[i2]);
            }
            dataOutputStream.flush();
            fK.b("_PetRacing", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static gP gP_a() {
        if (a == null) {
            a = new gP();
        }
        return a;
    }

    public static void a(dU[] dUArray, int n2, boolean bl2, boolean bl3) {
        b = dUArray;
        dB = !bl2 && bl3 && dUArray != null ? true : false;
        aK = System.currentTimeMillis() + (long)n2 * 1000L;
        dA = !dB ? true : false;
    }

    public void hP() {
        this.dC = true;
        this.dD = true;
        this.aL = (long)lm * 60000L;
        if (dw && !dx && this.ap == 0L) {
            this.ap = System.currentTimeMillis() + this.aL;
        }
        dA = !gS.a.ao() || !dB ? true : false;
    }

    @Override
    protected void eB() {
        if (this.a(300000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        fv fv2 = fv.a;
        if (!fv2.L()) {
            long l2 = System.currentTimeMillis();
            if (gS.a.ao()) {
                if (!dA) {
                    if (dw && l2 > this.ap) {
                        this.ap = l2 + this.aL;
                        gP.el();
                        return;
                    }
                    dA = true;
                    fU.f(1500L);
                    this.hQ();
                    this.hR();
                    return;
                }
            } else {
                if (dw && l2 > this.ap) {
                    this.ap = l2 + this.aL;
                    gP.el();
                    return;
                }
                if (fv2.w() != 9) {
                    long l3;
                    if (fv2.D() && (l3 = l2 - this.F) < 2000L) {
                        fU.f(2000L - l3);
                    }
                    if (fE.t(9)) {
                        fU.f(3000L);
                        return;
                    }
                } else {
                    this.j(fv2);
                }
            }
        }
    }

    public static int Y(int n2) {
        if (n2 >= 2 && n2 <= 8) {
            return n2 - 2;
        }
        return 7;
    }

    static int ai() {
        int n2 = bY >= 0 && bY < ad.length ? (int)bY : 0;
        return ad[n2];
    }

    private void hQ() {
        dU[] dUArray = b;
        if (dB && dUArray != null) {
            for (int i2 = 0; i2 < 6 && i2 < dUArray.length && System.currentTimeMillis() < aK; ++i2) {
                dU dU2 = dUArray[i2];
                if (dU2 == null || !m[gP.Y(dU2.bm)] || dU2.an > 0) continue;
                gS.a.hV();
                gS.a.aq(dU2.ag, gP.ai());
                if (!fH.f.e(5000L)) continue;
                this.eG();
                fU.f(250L);
            }
        }
    }

    @Override
    public void eE() {
        super.eE();
        dA = true;
    }

    static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("_PetRacing")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                bY = dataInputStream.readByte();
                dw = dataInputStream.readBoolean();
                lm = dataInputStream.readInt();
                dataInputStream.readBoolean();
                dx = true;
                dy = dataInputStream.readBoolean();
                dz = dataInputStream.readBoolean();
                for (int i2 = 0; i2 < m.length; ++i2) {
                    gP.m[i2] = dataInputStream.readBoolean();
                }
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {
                fK.I("_PetRacing");
            }
        }
    }
}

