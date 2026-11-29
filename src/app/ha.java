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
import javax.microedition.lcdui.Graphics;

public final class ha
extends fh {
    private int lJ;
    private int iX;
    private int lK;
    private int lL;
    private int lM;
    public static int lI;
    public long aO;
    public static byte bZ;
    public static boolean dt;
    public long aP;
    private static ha a;
    private long aM;
    private static final Random g;
    private long aQ = (g.nextInt(45) + 1) * 1000 + 15000;

    static {
        g = new Random();
        lI = 60;
        dt = true;
        ha.dl();
    }

    @Override
    public void void_a(Graphics graphics, int n2) {
        int n3 = (int)((this.aO - System.currentTimeMillis()) / 1000L);
        fz.a(graphics, "Farming: " + (n3 > 0 ? fQ.h(n3) : "xin ch\u1edd..."), n2);
    }

    public void gV() {
        fv fv2 = fv.a;
        if (bZ != 0 && !fE.boolean_m(fv2.w())) {
            fL.K("Kh\u00f4ng th\u1ec3 treo nick \u1edf map n\u00e0y!");
            return;
        }
        this.lJ = fv2.w();
        this.lK = fv2.B();
        this.lL = fv2.z();
        this.lM = fv2.A();
        this.aM = System.currentTimeMillis();
        this.aP = (long)lI * 60000L;
        if (this.iX != fv2.y()) {
            this.iX = fv2.y();
            this.aO = 0L;
        }
        fi.void_a(this);
    }

    static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("FreeTimeSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                bZ = dataInputStream.readByte();
                lI = dataInputStream.readInt();
                dataInputStream.readBoolean();
                dt = true;
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {
                fK.I("FreeTimeSettings");
            }
        }
    }

    private void a(fv fv2, long l2) {
        he var4_3;
        this.aO = l2 + this.aP;
        if (fv2.w() == 25) {
            fv2.fc();
            fU.f(2000L);
        }
        if ((var4_3 = he.a) == null) {
            fi.eL();
            fL.K("Ch\u01b0a n\u1ed1i Auto Farm v\u00e0o Treo nick!");
            return;
        }
        ((he)var4_3).k(dt);
    }

    public static ha ha_a() {
        if (a == null) {
            a = new ha();
        }
        return a;
    }

    private void b(fv fv2, long l2) {
        if (fv2.w() == this.lJ) {
            if (this.lJ != 25 && fv2.B() != this.lK) {
                fv2.V(this.lL, this.lM);
                this.aM = l2;
                fv2.W(this.lJ, this.lK);
                fH.a.e(5000L);
                return;
            }
            ha.eH();
            return;
        }
        long l3 = l2 - this.F;
        if (fv2.D() && l3 < 2000L) {
            fU.f(2000L - l3);
        }
        if (fE.t(this.lJ)) {
            if (fv2.B() == this.lK) {
                fU.f(1000L);
                this.o(fv2);
                this.aM = System.currentTimeMillis();
                return;
            }
            fU.f(3500L);
        }
    }

    private void o(fv fv2) {
        fv2.Y(this.lL, this.lM);
        fv2.c(this.lL, this.lM, 2, 0);
        fU.f(1000L);
        hg.a.bI(10);
    }

    @Override
    protected void eB() throws Exception {
        fv fv2 = fv.a;
        long l2 = System.currentTimeMillis();
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (!fv2.L()) {
            if (l2 >= this.aO) {
                this.a(fv2, l2);
                return;
            }
            if (bZ == 0) {
                fU.f(1500L);
                if (!fv2.F()) {
                    fv2.fc();
                    fU.f(1000L);
                }
                fJ.eA();
                fQ.d(this.aO - System.currentTimeMillis());
                return;
            }
            if (fv2.w() != this.lJ || fv2.B() != this.lK && this.lJ != 25) {
                this.b(fv2, l2);
                return;
            }
            if (l2 - this.aM > this.aQ) {
                this.aM = l2;
                this.eG();
                this.aQ = (g.nextInt(45) + 1) * 1000 + 15000;
                this.o(fv2);
            }
        }
    }

    @Override
    public String toString() {
        return "Treo nick";
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(bZ);
            dataOutputStream.writeInt(lI);
            dataOutputStream.writeBoolean(dt);
            dataOutputStream.flush();
            fK.b("FreeTimeSettings", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

