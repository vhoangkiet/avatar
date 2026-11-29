package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class gR
extends fh {
    private int lB;
    private long aJ;
    private int lz;
    private final fU u = new fU();
    private static Hashtable y;
    private boolean dF;
    private static int[] ae;
    private int aD;
    private int lC;
    private int ly;
    private int iu;
    private int lD;
    public static int iK;
    private final Integer a;
    private final Vector bc = new Vector();
    private static final Random f;
    private long aI;
    private boolean dG;
    private String fp;
    private int lA;
    private static Vector bb;
    public gR() {
        this.lC = -1;
        this.lD = -1;
        this.a = new Integer(fv.a.y());
        this.aI = (1 + f.nextInt(45)) * 1000 + 15000;
        this.aJ = System.currentTimeMillis();
        Integer n2 = (Integer)y.get(this.a);
        this.aD = n2 != null ? n2 : 0;
        gR.hT();
    }

    static {
        int[] nArray = new int[8];
        nArray[0] = 57;
        nArray[1] = 58;
        nArray[2] = 11;
        nArray[3] = 0;
        nArray[4] = 5;
        nArray[5] = 6;
        nArray[6] = 9;
        nArray[7] = 23;
        ae = nArray;
        bb = new Vector();
        y = new Hashtable();
        f = new Random();
        iK = 10;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "S\u1ed1 l\u1ea7n HPHV: " + this.aD, n2);
    }

    private void l(fv fv2) {
        long l2;
        n n2;
        if (this.lz >= iK || this.dF) {
            this.iu = 2;
            return;
        }
        if (fv2.w() != 58) {
            this.iu = 0;
            return;
        }
        if (this.lC == -1 && (n2 = this.a("bac.thay.phu.thuy")) != null) {
            this.lC = n2.H - 40;
            fv2.Y(this.lC, ((dE)n2).I);
            fv2.c(this.lC, ((dE)n2).I, 2, 0);
        }
        if ((l2 = System.currentTimeMillis()) - this.aJ > this.aI) {
            this.aJ = l2;
            this.aI = (1 + f.nextInt(45)) * 1000 + 15000;
            fv fv3 = fv2;
            fv3.Y(fv3.z(), fv2.A());
            fv fv4 = fv2;
            fv4.c(fv4.z(), fv2.A(), 2, 0);
        }
    }

    @Override
    protected boolean a(int n2, byte by2, String string) {
        if (fv.a.w() != 58) {
            return false;
        }
        String string2 = gR.t(string);
        if (string2 == null) {
            this.eG();
            return false;
        }
        gS.a.a(n2, by2, string2);
        this.eG();
        fH.a.fR();
        return true;
    }

    private static void a(fv fv2, int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv2.B() == n2 && System.currentTimeMillis() < l3) {
            fU.f(100L);
        }
    }

    public static void hT() {
        if (bb.isEmpty()) {
            try {
                int n2;
                InputStream inputStream = gR.class.getResourceAsStream("/witch");
                if (inputStream == null) {
                    return;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] byArray = new byte[1024];
                while ((n2 = inputStream.read(byArray)) != -1) {
                    for (int i2 = 0; i2 < n2; ++i2) {
                        byArray[i2] = (byte)(byArray[i2] ^ -1);
                    }
                    byteArrayOutputStream.write(byArray, 0, n2);
                }
                inputStream.close();
                gR.ae(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                return;
            }
            catch (Exception exception) {}
        }
    }

    private n a(String string) {
        Vector vector = fv.a.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof n) || !string.equalsIgnoreCase(((n)e2).var_java_lang_String_a)) continue;
            return (n)e2;
        }
        return null;
    }

    private void hU() {
        fv.a.fg();
        this.lz = -1;
        Vector vector = fs.a(15000L);
        if (vector != null) {
            this.lz = 0;
            this.lA = 0;
            this.lB = 0;
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                Object e2 = vector.elementAt(i2);
                if (!(e2 instanceof el)) continue;
                short s2 = ((el)e2).P;
                if (s2 == 2396) {
                    this.lz += 1;
                    continue;
                }
                if (s2 == 2401) {
                    this.lA += 1;
                    continue;
                }
                if (s2 == 2399) {
                    this.lB += 1;
                    continue;
                }
                if (!fs.o(1, s2)) continue;
                fv.a.X(s2, 1);
                fU.f(50L);
            }
        }
        fv.a.eu();
    }

    @Override
    protected void h(int n2, String string) {
        if (fv.a.w() == 58 && string.equals("Tr\u00f2 ch\u01a1i b\u1eaft \u0111\u1ea7u")) {
            for (int i2 = 4; i2 <= 9; ++i2) {
                fv.a.aT(i2);
            }
        }
    }

    @Override
    protected void eB() {
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        fv fv2 = fv.a;
        if (!fv2.L()) {
            long l2;
            if ((fv2.D() || fv2.w() == -1) && (l2 = System.currentTimeMillis() - this.F) < 2000L) {
                fU.f(2000L - l2);
            }
            switch (this.iu) {
                case 1: {
                    this.l(fv2);
                    return;
                }
                case 2: {
                    this.m(fv2);
                    return;
                }
                case 3: {
                    this.n(fv2);
                    return;
                }
            }
            this.k(fv2);
        }
    }

    public static String t(String string) {
        for (int i2 = 0; i2 < bb.size(); ++i2) {
            String[] stringArray = (String[])bb.elementAt(i2);
            if (string.indexOf(stringArray[0]) == -1) continue;
            return stringArray[1];
        }
        return null;
    }

    private void k(fv fv2) {
        if (bb.isEmpty()) {
            fi.eL();
            fL.K("C\u00f3 l\u1ed7i x\u1ea3y ra!");
            return;
        }
        if (fv2.w() != 58) {
            if (fE.t(58)) {
                fU.f(1000L);
                return;
            }
        } else {
            this.hU();
            if (this.lz < 0) {
                fL.J("C\u00f3 l\u1ed7i x\u1ea3y ra!");
                return;
            }
            if (this.lA > 0) {
                this.ly = 1;
                this.iu = 3;
                return;
            }
            this.lC = -1;
            this.dF = false;
            this.iu = 1;
            if (this.lD == -1) {
                this.lD = fv2.B();
                return;
            }
            if (fv2.B() != this.lD) {
                int n2 = fv2.B();
                fv2.W(58, this.lD);
                gR.a(fv2, n2, 5000L);
            }
        }
    }

    @Override
    public String toString() {
        return "H\u00f4 Phong Ho\u00e1n V\u0169";
    }

    static void ae(String string) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 <= string.length(); ++i2) {
            char c2 = i2 < string.length() ? string.charAt(i2) : 10;
            if (c2 == 10) {
                gR.af(stringBuffer.toString());
                stringBuffer.setLength(0);
                continue;
            }
            if (c2 == 13) continue;
            stringBuffer.append(c2);
        }
    }

    @Override
    public void eE() {
        super.eE();
        this.fp = null;
        this.dF = false;
        this.dG = false;
        this.iu = 0;
        this.aJ = System.currentTimeMillis();
        this.lC = -1;
        this.bc.removeAllElements();
    }

    private static void af(String string) {
        int n2;
        if (string != null && string.length() != 0 && (n2 = string.indexOf(124)) > 0 && n2 < string.length() - 1) {
            String[] stringArray = new String[2];
            stringArray[0] = string.substring(0, n2);
            stringArray[1] = string.substring(n2 + 1);
            bb.addElement(stringArray);
        }
    }

    private void m(fv fv2) {
        if (fv2.w() != 57) {
            if (fE.t(57)) {
                fU.f(1000L);
                return;
            }
        } else {
            n n2;
            this.hU();
            if (this.lz < 0) {
                fL.J("C\u00f3 l\u1ed7i x\u1ea3y ra!");
                return;
            }
            if (this.lz == 0) {
                if (this.lA > 0) {
                    this.ly = 0;
                    this.iu = 3;
                    return;
                }
                if (this.dF) {
                    fi.eL();
                    fL.K("R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y!");
                    return;
                }
                this.iu = 0;
                return;
            }
            if (gS.a.aj() < 1000) {
                fi.eL();
                fL.K("\u0110\u00e3 h\u1ebft xu!");
                return;
            }
            int n3 = this.lz;
            if (this.dF) {
                if (this.lz < 2) {
                    fi.eL();
                    fL.K("R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y!");
                    return;
                }
                n3 = this.lz / 2;
                for (int i2 = 0; i2 < n3; ++i2) {
                    fv2.X(2396, 1);
                    fU.f(50L);
                }
                this.lz -= n3;
            }
            if ((n2 = this.a("pretty.witch")) != null) {
                int n4;
                int n5 = n2.H + 12;
                fv2.Y(n5, ((dE)n2).I);
                fv2.c(n5, ((dE)n2).I, 2, 0);
                fU.f(250L);
                this.dG = false;
                if (this.lB < this.lz) {
                    for (n4 = 0; n4 < n3 && gS.a.aj() >= 1000; ++n4) {
                        gS.a.s(n2.ag, 0, 2);
                        if (fH.e.e(5000L) && (this.dG || (this.lB += 1) >= this.lz)) break;
                    }
                }
                n4 = this.lB;
                for (int i3 = 0; i3 < n4; ++i3) {
                    gS.a.s(n2.ag, 0, 4);
                    if (!this.u.e(5000L)) continue;
                    this.lA += 1;
                    this.lB -= 1;
                    this.lz -= 1;
                }
            }
            if (this.lA > 0) {
                this.ly = 0;
                this.iu = 3;
            }
        }
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("Ta kh\u00f4ng ph\u1ea3i")) {
            fH.a.fR();
            return true;
        }
        if (!string.startsWith("\u0110\u00e3 c\u00f3 ng\u01b0\u1eddi tr\u1ea3 l\u1eddi \u0111\u00fang") && !string.startsWith("V\u00e1n ch\u01a1i \u0111\u00e3 k\u1ebft th\u00fac")) {
            if (string.startsWith("R\u01b0\u01a1ng c\u1ee7a ng\u01b0\u01a1i \u0111\u00e3 \u0111\u1ea7y") && this.iu == 1) {
                this.dF = true;
                return true;
            }
            if (string.indexOf("nh\u1eadn \u0111\u01b0\u1ee3c") != -1 && string.indexOf("Magic powder") != -1) {
                this.lz += 1;
                if (this.lz < iK) {
                    fL.K(string + " (" + this.lz + "/" + iK + ")");
                }
                return true;
            }
            if (string.indexOf("tr\u1ea3 l\u1eddi sai r\u1ed3i") != -1) {
                return true;
            }
            if (string.indexOf("mua v\u1eadt ph\u1ea9m th\u00e0nh c\u00f4ng") != -1) {
                fH.e.fR();
                return true;
            }
            if (string.indexOf("t\u1ea1o thu\u1ed1c th\u00e0nh c\u00f4ng") != -1) {
                this.u.fR();
                return true;
            }
            if (string.equals("R\u01b0\u01a1ng c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u1ea7y")) {
                this.dG = true;
                fH.e.fR();
                return true;
            }
            if (string.startsWith("B\u1ea1n c\u1ea7n thu\u1ed1c t\u1ea1o \u0111\u00e1m m\u00e2y")) {
                this.lA = 0;
                return true;
            }
            if (string.indexOf("\u0111\u00e3 ch\u1eb7n t\u01b0\u01a1ng t\u00e1c") != -1) {
                if (this.fp != null) {
                    if (!this.bc.contains(this.fp)) {
                        this.bc.addElement(this.fp);
                    }
                    this.fp = null;
                }
                this.u.fR();
                return true;
            }
            return super.boolean_b(string);
        }
        fH.a.fR();
        this.eG();
        return true;
    }

    private i a(fv fv2) {
        Vector vector = fv2.d();
        int n2 = fv2.y();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i)) continue;
            i i3 = (i)e2;
            if (i3.bi != 0 || i3.var_boolean_q || i3.P != 0 || i3.ag == n2 || i3.ag >= 2000000000 || this.bc.contains(i3.var_java_lang_String_a)) continue;
            return i3;
        }
        return null;
    }

    public static void hS() {
        gS.a.a("S\u1ed1 l\u01b0\u1ee3ng b\u1ed9t m\u1ed7i l\u1ea7n \u0111i t\u1ea1o thu\u1ed1c?", new a(), String.valueOf(iK));
    }

    private void n(fv fv2) {
        if (this.lA <= 0) {
            this.iu = 0;
            return;
        }
        if (this.ly >= ae.length) {
            this.ly = 2;
        }
        int n2 = ae[this.ly];
        if (fv2.w() != n2) {
            if (fE.t(n2)) {
                fU.f(3500L);
                return;
            }
        } else {
            i i2 = this.a(fv2);
            if (i2 == null) {
                if (this.ly < 2) {
                    this.ly = 2;
                    return;
                }
                this.ly += 1;
                return;
            }
            if (Math.abs(fv2.z() - i2.H) > 100 || Math.abs(fv2.A() - ((dE)i2).I) > 100) {
                int n3 = fv2.z() < i2.H ? i2.H - 12 : i2.H + 12;
                fv2.Y(n3, ((dE)i2).I);
                fv2.c(n3, ((dE)i2).I, 2, 0);
                fU.f(100L);
            }
            this.fp = i2.var_java_lang_String_a;
            fv2.Z(33, i2.ag);
            if (fH.c.e(5000L)) {
                this.lA -= 1;
                this.eG();
                this.aD += 1;
                y.put(this.a, this.aD);
                fU.f(1000L);
            }
        }
    }

    @Override
    public int int_u() {
        return this.aD;
    }

    static final class a
    implements be {
        a() {
        }

        static {
        }

        @Override
        public final void aT() {
            int n2 = 0;
            String string = gS.a.x();
            if (string != null && string.trim().length() > 0) {
                try {
                    n2 = Integer.parseInt(string.trim());
                }
                catch (NumberFormatException numberFormatException) {
                    n2 = 0;
                }
            }
            if (n2 > 0) {
                iK = n2;
                fi.void_a(new gR());
                return;
            }
            fL.K("Vui l\u00f2ng nh\u1eadp s\u1ed1 l\u01b0\u1ee3ng!");
        }

    }
}

