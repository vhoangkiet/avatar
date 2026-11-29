package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hI
extends fh {
    private static hI a;
    private static String[] an;
    private boolean eI;
    private long by;
    private long bx = 250L;
    private int jt;
    private static final Random k;
    private int[] K = new int[5];
    private static int[] ak;
    private long bw;
    private int mD;
    private int mE = -1;
    private int lD;
    private long bt;
    private int mB;
    private int mC;
    private long bu;
    private boolean eJ;
    static {
        String[] stringArray = new String[5];
        stringArray[0] = "akaza";
        stringArray[1] = "nakime";
        stringArray[2] = "douma";
        stringArray[3] = "kokushibo";
        stringArray[4] = "muzan";
        an = stringArray;
        int[] nArray = new int[5];
        nArray[0] = 110;
        nArray[1] = 110;
        nArray[2] = 130;
        nArray[3] = 160;
        nArray[4] = 270;
        ak = nArray;
        k = new Random();
    }

    public static hI hI_a() {
        if (a == null) {
            a = new hI();
        }
        return a;
    }

    private static boolean b(fv fv2, int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv2.B() == n2) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    @Override
    protected boolean a(int n2, int n3, int n4, String string) {
        if (n4 == -1) {
            this.boolean_b(string);
            return true;
        }
        if (n4 == 100 && n2 == fv.a.y()) {
            this.jt += 1;
            fH.f.fR();
        }
        return false;
    }

    private void jj() {
        if (System.currentTimeMillis() - this.bu > 15000L + (long)((1 + k.nextInt(30)) * 1000)) {
            this.eG();
            this.bu = System.currentTimeMillis();
            fv fv2 = fv.a;
            fv2.Y(fv2.z(), fv2.A());
            fv fv3 = fv2;
            fv3.c(fv3.z(), fv2.A(), 2, 0);
            fU.f(1000L);
        }
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Focus: " + this.D(), n2);
        fz.a(graphics, "Success: " + this.jt + " / " + this.ao(), n2 + 14);
        fz.a(graphics, "Point: " + this.mB, n2 + 28);
    }

    public int ao() {
        if (this.mC < an.length) {
            return this.K[this.mC];
        }
        return 999;
    }

    public void a(boolean bl2, int n2) {
        int n3 = n2 > 0 ? n2 : 1;
        for (int i2 = 0; i2 < ak.length; ++i2) {
            this.K[i2] = ak[i2] / n3;
        }
        this.eJ = bl2;
        this.mE = fv.a.w();
        this.lD = fv.a.B();
        this.mC = 0;
        this.jt = 0;
        this.mD = 0;
        if (fd.var_long_C > 20L) {
            this.by = fd.var_long_C;
            fd.var_long_C = 20L;
        } else {
            this.by = 0L;
        }
        fB.cj = true;
        this.bw = 0L;
        this.bx = 250L;
        fi.void_a(this);
    }

    private String w(String string) {
        if (this.jt > 0) {
            return string + "\nAttacked: " + this.jt + " / " + this.ao();
        }
        return string;
    }

    @Override
    protected void eC() {
        if (this.by > 0L) {
            fd.var_long_C = this.by;
        }
    }

    private void ji() {
        this.mC += 1;
        this.jt = 0;
        this.mD = 0;
    }

    @Override
    public String toString() {
        return "\u0110\u00e1nh boss";
    }

    private void h(fv fv2) {
        if (!fv2.D() && fv2.w() != -1) {
            if (System.currentTimeMillis() - this.bt < 3500L) {
                return;
            }
        } else {
            long l2 = System.currentTimeMillis() - this.F;
            if (l2 < 2000L) {
                fU.f(2000L - l2);
            }
        }
        if (fE.t(this.mE)) {
            this.bt = System.currentTimeMillis();
            if (fv2.B() == this.lD) {
                fU.f(1500L);
                return;
            }
            fU.f(3500L);
        }
    }

    @Override
    protected void h(int n2, String string) {
        if (string.toLowerCase().equals("ta \u0111\u00e3 h\u1ed3i sinh r\u1ed3i \u0111\u00e2y")) {
            this.mC = 0;
            this.jt = 0;
            this.mD = 0;
            this.bw = 0L;
        }
    }

    @Override
    public void eE() {
        super.eE();
        this.mC = 0;
        this.jt = 0;
        this.mD = 0;
        this.bu = System.currentTimeMillis();
        this.bt = 0L;
        this.bx = 250L;
    }

    @Override
    protected void eB() {
        fv fv2;
        if (!(fv2 = fv.a).L() && !fv2.K() && this.mE == 56) {
            if (!this.eJ && this.jt >= this.ao()) {
                this.ji();
                if (this.mC >= an.length) {
                    this.mC = 0;
                    this.bw = System.currentTimeMillis() + 120000L;
                    return;
                }
            } else if (fv2.w() == this.mE) {
                if (this.mC >= an.length) {
                    this.mC = 0;
                    this.jt = 0;
                    this.mD = 0;
                    return;
                }
                if (fv2.B() != this.lD) {
                    int n2 = fv2.B();
                    fv2.W(this.mE, this.lD);
                    if (hI.b(fv2, n2, 5000L)) {
                        fU.f(1500L);
                    }
                    return;
                }
                if (!this.eI) {
                    int n3 = fv2.g("t\u1ef1 h\u1ed3i ph\u1ee5c");
                    if (n3 != -1) {
                        fv2.Z(n3, -1);
                        fH.e.e(5000L);
                        return;
                    }
                    this.eI = true;
                }
                if (System.currentTimeMillis() >= this.bw) {
                    this.w(fv2);
                    return;
                }
            } else {
                this.h(fv2);
            }
        }
    }

    @Override
    protected boolean boolean_b(String string) {
        String string2 = string.toLowerCase().trim();
        String string3 = an[an.length - 1];
        if (string2.startsWith("b\u1ea1n \u0111\u00e3 b\u1eadt") || string2.startsWith("b\u1ea1n \u0111\u00e3 t\u1eaft")) {
            if (string2.indexOf("h\u1ed3i s\u1ee9c") < 0) {
                return false;
            }
            this.eI = string2.startsWith("b\u1ea1n \u0111\u00e3 b\u1eadt");
            fH.e.fR();
            return true;
        }
        if (string2.startsWith("ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 t\u1ea5n c\u00f4ng hang qu\u1ef7")) {
            this.bw = System.currentTimeMillis() + 60000L;
            return false;
        }
        if (string2.endsWith("\u0111\u00e3 b\u1ecb ti\u00eau di\u1ec7t")) {
            if (this.mC < an.length && string2.indexOf(an[this.mC]) >= 0) {
                fL.K(this.w(string));
                this.ji();
                if (string2.startsWith(string3)) {
                    this.bw = System.currentTimeMillis() + 60000L;
                }
            }
            return true;
        }
        if (string2.startsWith("ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ti\u00eau di\u1ec7t")) {
            this.mB += string2.indexOf(string3) >= 0 ? 3 : 1;
            if (this.mC < an.length && string2.indexOf(an[this.mC]) >= 0) {
                fL.K(this.w(string));
                this.ji();
                if (string2.indexOf(string3) >= 0) {
                    this.bw = System.currentTimeMillis() + 60000L;
                }
            }
            return true;
        }
        if (string2.startsWith("t\u01b0\u1edfng \u0111\u1ee5ng v\u00e0o ta m\u00e0 d\u1ec5 \u00e0") && an.length - 1 == this.mC) {
            this.bx = 2000L;
            this.jj();
            return true;
        }
        if (string2.startsWith("b\u1ea1n c\u1ea7n c\u00f3")) {
            fL.K(this.w(string));
            fi.eL();
            return true;
        }
        if (string.startsWith("B\u1ea1n \u0111\u00e3 \u0103n")) {
            fH.f.fR();
            return true;
        }
        if (!string.startsWith("\u0110i ch\u1ea7m ch\u1eadm th\u00f4i ch\u1ee9 b\u1ea1n") && !string.startsWith("B\u1ea1n \u0111\u00e3 \u1edf khu v\u1ef1c n\u00e0y")) {
            return super.boolean_b(string);
        }
        fH.a.fR();
        return true;
    }

    public String D() {
        if (this.mC < an.length) {
            return an[this.mC];
        }
        return "NULL";
    }

    private void w(fv fv2) {
        int n2;
        String string = an[this.mC];
        i i2 = null;
        Vector vector = fv2.d();
        for (n2 = 0; n2 < vector.size(); ++n2) {
            n n3 = (n)vector.elementAt(n2);
            if (!(n3 instanceof i) || n3.ag < 2000000000 || !string.equals(n3.var_java_lang_String_a)) continue;
            i2 = (i)n3;
            break;
        }
        if (i2 == null) {
            this.jj();
            return;
        }
        n2 = fv2.z();
        int n4 = fv2.A();
        if (Math.abs(n2 - i2.H) > 100 || Math.abs(n4 - ((dE)i2).I) > 100) {
            this.bu = System.currentTimeMillis();
            int n5 = n2 < i2.H ? i2.H - 12 : i2.H + 12;
            fv2.Y(n5, ((dE)i2).I);
            fv2.c(n5, ((dE)i2).I, 2, 0);
            fU.f(100L);
        }
        fv2.j(i2);
        fv2.aU(i2.ag);
        this.mD += 1;
        if (!this.eJ && fH.f.e(this.bx) && this.bx != 250L) {
            this.bx = 250L;
        }
    }
}

