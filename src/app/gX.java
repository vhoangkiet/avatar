package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;

public final class gX
extends fh {
    private static final int[][] s;
    private volatile boolean dL;
    public static boolean dK;
    private static int[] af;
    public static long aN;

    static {
        int[] nArray = new int[6];
        nArray[0] = 2102;
        nArray[1] = 2103;
        nArray[2] = 2104;
        nArray[3] = 2105;
        nArray[4] = 2106;
        nArray[5] = 2107;
        af = nArray;
        s = new int[59][];
        gX.m(35, 36, 193);
        gX.m(36, 444, 193);
        gX.m(37, 492, 265);
        gX.m(38, 264, 85);
        gX.m(39, 216, 85);
        gX.m(40, 240, 277);
        gX.m(41, 420, 205);
        gX.m(42, 228, 85);
        gX.m(43, 256, 73);
        gX.m(44, 303, 313);
        gX.m(47, 508, 86);
        gX.m(50, 276, 421);
        gX.m(54, 120, 81);
        gX.dl();
    }

    public static void aD() {
        fi.void_a(new gX());
    }

    public static int Z(int n2) {
        switch (n2) {
            case 34: {
                return 35;
            }
            case 35: {
                return 36;
            }
            case 36: {
                return 40;
            }
            case 40: {
                return 41;
            }
            case 41: {
                return 42;
            }
            case 42: {
                return 43;
            }
            case 43: {
                return 54;
            }
            case 47: {
                return 50;
            }
            case 50: {
                return 44;
            }
            case 54: {
                return 47;
            }
        }
        return -1;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("B\u1ea1n \u0111\u00e3 \u0103n")) {
            fH.f.fR();
            return true;
        }
        if (!string.startsWith("B\u1ea1n ph\u1ea3i c\u00f3") && string.indexOf("B\u1ea1n kh\u00f4ng th\u1ec3") == -1) {
            if (string.startsWith("Ng\u01b0\u01a1i \u0111\u00e3 c\u00f3 1 t\u1ea5m v\u00e9")) {
                hh.z.fR();
                return true;
            }
            return super.boolean_b(string);
        }
        this.dL = true;
        fH.a.fR();
        return false;
    }

    boolean c(int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (System.currentTimeMillis() < l3) {
            if (this.dL) {
                return false;
            }
            if (fv.a.w() == n2) {
                return true;
            }
            fU.f(100L);
        }
        return false;
    }

    static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("AicapSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                aN = dataInputStream.readInt();
                dK = dataInputStream.readBoolean();
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {
                fK.I("AicapSettings");
            }
        }
    }

    @Override
    public String toString() {
        return "Auto Ai C\u1eadp";
    }

    @Override
    public void eE() {
        super.eE();
        this.dL = false;
    }

    static void ic() {
        Vector vector;
        if ((vector = fs.a(15000L)) != null) {
            block0: for (int i2 = 0; i2 < vector.size(); ++i2) {
                Object e2 = vector.elementAt(i2);
                if (!(e2 instanceof el)) continue;
                short s2 = ((el)e2).P;
                for (int i3 = 0; i3 < af.length; ++i3) {
                    if (af[i3] != s2) continue;
                    fv.a.X(s2, 1);
                    fU.f(50L);
                    continue block0;
                }
            }
        }
    }

    @Override
    protected void eB() throws Exception {
        fv fv2 = fv.a;
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (!fv2.L()) {
            if (this.dL) {
                this.dL = false;
                fU.f(2000L);
                fv2.fc();
                fU.f(2000L);
                return;
            }
            int n2 = fv2.w();
            if (n2 == 44) {
                this.ia();
                return;
            }
            int n3 = gX.Z(n2);
            if (n3 != -1) {
                int[] nArray = s[n3];
                fv2.V(nArray[0], nArray[1]);
                fv2.W(n3, -1);
                if (this.c(n3, 15000L)) {
                    fU.f(n2 == 50 ? 1000L : aN);
                }
                return;
            }
            if (n2 == 33) {
                this.ib();
                return;
            }
            long l2 = System.currentTimeMillis() - this.F;
            if (fv2.D() && l2 < 2000L) {
                fU.f(2000L - l2);
            }
            if (fE.t(33)) {
                fU.f(2500L);
            }
        }
    }

    private static void m(int n2, int n3, int n4) {
        int[] nArray = new int[2];
        nArray[0] = n3;
        nArray[1] = n4;
        gX.s[n2] = nArray;
    }

    private void ia() {
        n n2;
        if ((n2 = hg.a.b("nu.hoang")) != null) {
            int n3 = fH.a.H();
            hg.a.bF(n2.ag);
            if (fH.a.b(n3, 15000L)) {
                this.eG();
                fU.f(2000L);
            }
        }
    }

    private void ib() {
        fv fv2 = fv.a;
        hg hg2 = hg.a;
        if (dK) {
            gX.ic();
        }
        if (hg2.ak() < 100) {
            if (hg2.K() < 2000) {
                fi.eL();
                fL.K("Kh\u00f4ng \u0111\u1ee7 xu mua b\u00e1nh m\u1ef3");
                return;
            }
            if (fv2.z() != 480 && fv2.A() != 49) {
                fv2.Y(480, 49);
                fv2.c(480, 49, 2, 0);
                fU.f(500L);
            }
            int n2 = fH.f.H();
            hg hg3 = hg2;
            hg3.bH(hg3.ak() < 50 ? 8 : 7);
            if (fH.f.b(n2, 15000L)) {
                fU.f(500L);
            }
            return;
        }
        int n3 = fO.h("pharaoh");
        if (n3 < 2000000000) {
            fi.eL();
            fL.K("Kh\u00f4ng t\u00ecm th\u1ea5y npc: pharaoh");
            return;
        }
        if (hg2.K() < 3000) {
            fi.eL();
            fL.K("Kh\u00f4ng \u0111\u1ee7 xu mua v\u00e9");
            return;
        }
        int n4 = hh.z.H();
        hg2.bG(n3);
        if (hh.z.b(n4, 15000L)) {
            fU.f(500L);
            if (fE.t(34)) {
                fU.f(1000L);
            }
        }
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt((int)aN);
            dataOutputStream.writeBoolean(dK);
            dataOutputStream.flush();
            fK.b("AicapSettings", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

