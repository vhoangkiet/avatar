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
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hl
extends fh {
    public static boolean es;
    private boolean ex;
    private int ma;
    public static boolean eu;
    private boolean ez;
    private int mb;
    private static long bl;
    public static int lX;
    private long bo;
    public static int lE;
    public static long aF;
    public static int jm;
    private static final Random h;
    private int mc;
    public static boolean ev;
    private static long bk;
    private volatile boolean ew;
    private final Vector bg = new Vector();
    public static boolean et;
    private boolean ey;
    public static int lZ;
    private static final int[] ah;
    public static int lF;
    private long bm;
    public static int lY;
    private long bn;

    public hl() {
        long l2;
        this.mc = -1;
        this.E = 20L;
        this.bm = l2 = System.currentTimeMillis();
        this.bn = l2;
        this.bo = 0L;
        bk = (long)lX * 60000L;
        if (fv.a.w() == 23) {
            this.iH();
        }
    }

    static {
        int[] nArray = new int[11];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        nArray[3] = 3;
        nArray[4] = 4;
        nArray[5] = 5;
        nArray[6] = 6;
        nArray[7] = 7;
        nArray[8] = 8;
        nArray[9] = 10;
        nArray[10] = 11;
        ah = nArray;
        h = new Random();
        lX = 15;
        aF = 150L;
        lY = 20;
        lZ = 79;
        ev = true;
        jm = -1;
        lE = 686;
        lF = 52;
        hl.dl();
    }

    private static boolean g(int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (System.currentTimeMillis() < l3) {
            hp hp2 = hp.a;
            if (!(n2 == 0 ? hp2.J() : (n2 == 1 ? hp2.aA() : hp2.az()))) {
                return true;
            }
            fU.f(100L);
        }
        return false;
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(lX);
            dataOutputStream.writeInt((int)aF);
            dataOutputStream.writeInt(lY);
            dataOutputStream.writeInt(lZ);
            dataOutputStream.writeBoolean(es);
            dataOutputStream.writeBoolean(et);
            dataOutputStream.writeBoolean(eu);
            dataOutputStream.writeBoolean(ev);
            dataOutputStream.flush();
            fK.b("JewelSettings", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static fh i() {
        return new hl();
    }

    public static int a(int[] nArray, int n2, Vector vector, Random random) {
        int n3;
        if ((n3 = hl.a(nArray, n2, vector, random, 2)) != -1) {
            return n3;
        }
        return hl.a(nArray, n2, vector, random, 1);
    }

    public static boolean a(String string, String string2, String string3, String string4, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        try {
            int n2 = Integer.parseInt(string.trim());
            int n3 = Integer.parseInt(string2.trim());
            int n4 = Integer.parseInt(string3.trim());
            int n5 = Integer.parseInt(string4.trim());
            lX = n2;
            aF = n3;
            lY = n4;
            lZ = n5;
            ev = bl2;
            eu = bl3;
            et = bl4;
            es = bl5;
            bk = (long)lX * 60000L;
            hl.ex();
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    @Override
    public boolean boolean_b(String string) {
        if (string.startsWith("Khu v\u1ef1c \u0111\u00e3 \u0111\u1ea7y")) {
            this.eG();
            if ((this.ma += 1) >= 10) {
                this.ma = 0;
                this.iL();
                this.ex = true;
                this.ey = true;
            } else {
                if (this.mc >= 0) {
                    this.bg.addElement(this.mc);
                }
                this.ew = true;
            }
            fH.a.fR();
            return false;
        }
        String string2 = string.toLowerCase();
        if (string2.startsWith("b\u1ea1n \u0111\u00e3 h\u1ebft")) {
            if (string2.indexOf("kim c\u01b0\u01a1ng xanh") != -1) {
                this.ex = true;
            } else if (string2.indexOf("ng\u1ecdc huy\u1ec1n b\u00ed") != -1) {
                this.ey = true;
            }
        } else if ((eu || ev) && string2.startsWith("ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 b\u00e1n \u0111\u01b0\u1ee3c")) {
            if (eu && string2.indexOf("kim c\u01b0\u01a1ng xanh") != -1) {
                this.bm = System.currentTimeMillis();
            } else if (ev && string2.indexOf("ng\u1ecdc huy\u1ec1n b\u00ed") != -1) {
                this.bm = System.currentTimeMillis();
            }
        } else {
            super.boolean_b(string);
        }
        return true;
    }

    boolean M(int n2) {
        int n3 = -1;
        hp.aj = null;
        int n4 = hp.B.H();
        fH.cm = true;
        hp.a.bM(23);
        if (hp.B.b(n4, 5000L)) {
            n3 = hl.a(hp.aj, n2, this.bg, h);
            if (n3 == -1 && !this.bg.isEmpty()) {
                this.bg.removeAllElements();
                n3 = hl.a(hp.aj, n2, this.bg, h);
            }
            hp.aj = null;
        } else {
            fH.cm = false;
        }
        fU.f(3500L);
        if (n3 == -1) {
            fr.B("B\u00c1N \u0110\u00c1 kh\u00f4ng c\u00f3 khu n\u00e0o tr\u00ean " + n2 + ", xin l\u1ea1i danh s\u00e1ch");
            return false;
        }
        this.mc = n3;
        fv.a.V(594, 156);
        fv.a.W(23, n3);
        return true;
    }

    @Override
    public String toString() {
        return "Auto b\u00e1n \u0111\u00e1";
    }

    boolean aw() {
        if (hp.a.B() > hl.a(this)) {
            return true;
        }
        return false;
    }

    private void iK() {
        if (!fJ.L()) {
            fv fv2 = fv.a;
            hp hp2 = hp.a;
            int n2 = fv2.w();
            if (hp2.ax() && !fE.boolean_n(n2)) {
                fv2.fc();
                fU.f(2000L);
                return;
            }
            if (hp2.ax() || hp2.aC()) {
                this.iM();
                int n3 = fv2.B();
                hl hl2 = this;
                if (hl2.M(hl.a(hl2)) && fE.a(n2, n3, 15000L) && fv2.w() == 23 && this.aw()) {
                    fU.f(3500L);
                    this.iH();
                    this.iI();
                }
                return;
            }
            if (hp2.J()) {
                hp2.aN();
                if (hl.g(0, 15000L)) {
                    fU.f(2000L);
                    return;
                }
            } else if (hp2.aA()) {
                hp2.iQ();
                if (hl.g(1, 15000L)) {
                    fU.f(2000L);
                    return;
                }
            } else if (hp2.az()) {
                fv2.T(9);
                if (hl.g(2, 15000L)) {
                    fU.f(2000L);
                    return;
                }
            } else {
                if (fv2.F()) {
                    long l2 = System.currentTimeMillis() - this.F;
                    if (l2 < 2000L) {
                        fU.f(2000L - l2);
                    }
                    if (fE.t(23)) {
                        fU.f(3500L);
                    }
                    return;
                }
                if (this.a(60000L)) {
                    hl.eI();
                    return;
                }
                if (n2 != -1 && !fE.boolean_n(n2)) {
                    fv2.fc();
                    fU.f(2000L);
                }
            }
        }
    }

    private void iJ() {
        if (this.ew) {
            this.ew = false;
            hl hl2 = this;
            hl2.M(hl.a(hl2));
            return;
        }
        if (this.aw()) {
            this.bo = 0L;
            bl = System.currentTimeMillis() - this.bm;
            if (!this.boolean_w() || bl < bk) {
                if (jm < 2000000000) {
                    jm = fO.h("tho.kim.hoan");
                }
                if (jm >= 2000000000) {
                    fv.a.Y(lE, lF);
                    if (!this.ex) {
                        fU.f(aF);
                        hp.a.at(jm, 7);
                        this.mb += 1;
                    }
                    if (!this.ey) {
                        fU.f(aF);
                        hp.a.at(jm, 8);
                        this.mb += 1;
                    }
                    if (this.mb >= 30) {
                        this.mb = 0;
                        fv.a.c(lE, lF, 2, 0);
                    }
                    this.eG();
                    return;
                }
            } else {
                this.iL();
                this.ex = true;
                this.ey = true;
            }
            return;
        }
        this.iM();
        int n2 = fv.a.w();
        int n3 = fv.a.B();
        hl hl3 = this;
        if (hl3.M(hl.a(hl3)) && fE.a(n2, n3, 5000L)) {
            fU.f(1000L);
            this.iH();
            this.iI();
        }
    }

    @Override
    public void eB() throws Exception {
        if (this.av()) {
            return;
        }
        if (this.ex && this.ey) {
            fv.a.eu();
            fU.f(1000L);
            fi.eJ();
            return;
        }
        if (this.a(180000L)) {
            hl.eI();
            return;
        }
        if ((hp.a.ax() || fv.a.a(dp.a())) && fv.a.w() == 23) {
            this.iJ();
            return;
        }
        if (fv.a.H()) {
            fv.a.fj();
            return;
        }
        if (fv.a.G()) {
            fv.a.fi();
            return;
        }
        this.iK();
    }

    private void iH() {
        fv.a.Y(lE, lF);
        fv.a.c(lE, lF, 2, 0);
    }

    public static void aD() {
        fi.void_a(new hl());
    }

    boolean av() {
        fh fh3 = this.fh_a();
        int n2 = fh3 instanceof gK ? ((gK)fh3).ag() : (fh3 instanceof hk ? ((hk)fh3).ag() : 0);
        if (n2 == 0) {
            return false;
        }
        if (n2 == 2) {
            fr.B("BANDA t\u1edbi h\u1eb9n c\u1ee7a Nhi\u1ec7m v\u1ee5: th\u00f4i b\u00e1n, tr\u1ea3 quy\u1ec1n cho ".concat(String.valueOf(fh3)));
            fv.a.eu();
            fi.eJ();
            return true;
        }
        fh fh2 = fh3 instanceof gK ? gM.e() : (hq.var_fk$4_a == null ? null : hq.var_fk$4_a.a(false));
        if (fh3 instanceof gK) {
            ((gK)fh3).hF();
        } else {
            ((hk)fh3).hF();
        }
        if (fh2 == null) {
            fr.B("BANDA t\u1edbi gi\u1edd v\u1ec1 farm nh\u01b0ng ch\u01b0a n\u1ed1i Auto Farm, b\u00e1n ti\u1ebfp");
            return false;
        }
        fr.B("BANDA t\u1edbi gi\u1edd v\u1ec1 farm (auto g\u1ecdi: " + fh3 + "): th\u00f4i b\u00e1n, \u0111i farm; phi\u00ean b\u00e1n \u0111\u00e3 ch\u1ea1y " + (System.currentTimeMillis() - this.bm) / 1000L + " s");
        this.ez = true;
        fv.a.eu();
        fi.b(fh2);
        return true;
    }

    @Override
    protected void h(int n2, String string) {
        if (jm < 2000000000 && "tho.kim.hoan".equals(hp.a.n(n2))) {
            jm = n2;
            int[] nArray = hp.a.d(n2);
            if (nArray != null) {
                lE = nArray[0];
                lF = nArray[1];
            }
        }
    }

    void iI() {
        if (!this.ez) {
            this.bm = System.currentTimeMillis();
        }
        this.ez = false;
    }

    static int a(int[] nArray, int n2, Vector vector, Random random, int n3) {
        int n4 = 0;
        int[] nArray2 = new int[nArray == null ? 0 : nArray.length];
        for (int i2 = n2 + 1; nArray != null && i2 < nArray.length; ++i2) {
            if (nArray[i2] != n3 || vector != null && vector.contains(i2)) continue;
            nArray2[n4++] = i2;
        }
        if (n4 == 0) {
            return -1;
        }
        return nArray2[random.nextInt(n4)];
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        if (bl > 0L) {
            fz.a(graphics, "Th\u1eddi gian: " + fQ.h((int)((bk - bl) / 1000L)), n2);
            fz.a(graphics, "Khu hi\u1ec7n t\u1ea1i: " + hp.a.B(), n2 + 14);
        }
    }

    private void iM() {
        long l2 = System.currentTimeMillis();
        if (this.bo == 0L) {
            this.bo = l2;
            this.bn = l2;
            return;
        }
        if (l2 - this.bo > 180000L) {
            int n2;
            this.bo = l2;
            while ((n2 = ah[h.nextInt(ah.length)]) == fv.a.w()) {
            }
            if (fE.u(n2)) {
                fU.f(3500L);
            }
            return;
        }
        if (hp.a.ax() && l2 - this.bn > 30000L) {
            this.bn = l2;
            int n3 = fv.a.z();
            int n4 = fv.a.A();
            fv.a.Y(n3, n4);
            fv.a.c(n3, n4, 2, 0);
        }
    }

    void iL() {
        if (es && et) {
            fs.a(5, 15000L);
            return;
        }
        if (et) {
            fs.a(4, 15000L);
            return;
        }
        if (es) {
            fs.a(3, 15000L);
        }
    }

    static int a(hl hl2) {
        return 20;
    }

    public static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("JewelSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                lX = dataInputStream.readInt();
                aF = dataInputStream.readInt();
                lY = dataInputStream.readInt();
                lZ = dataInputStream.readInt();
                es = dataInputStream.readBoolean();
                et = dataInputStream.readBoolean();
                eu = dataInputStream.readBoolean();
                ev = dataInputStream.readBoolean();
                dataInputStream.close();
            }
            catch (Exception exception) {
                fK.I("JewelSettings");
            }
        }
        bk = (long)lX * 60000L;
    }
}

