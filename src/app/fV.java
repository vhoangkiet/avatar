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

public final class fV
extends fh {
    private String ft = "";
    private int ju;
    private int jl;
    private int[] J;
    private volatile String fx;
    private String fw;
    private static long X;
    private long ap;
    private static long var_long_W;
    private boolean cs;
    private int jg;
    private String fA = "";
    private static long ab;
    private int ja = -1;
    private volatile int jo;
    final fW var_fW_a;
    private static long af;
    private volatile long ah;
    private static long ad;
    private static long R;
    private volatile gb.a var_gb$a_a;
    private static final Random c;
    private int jd;
    private int jh;
    private int[] I;
    private long am;
    private static long Z;
    private int ji;
    private static long ae;
    private long al;
    private Vector aP;
    private String[] var_java_lang_String_arr_W;
    private int jn;
    private volatile int jq;
    private static long ac;
    private long aj;
    private String fy = "";
    private static long Y;
    private int jk;
    private int cU = 0;
    private int je;
    private static long var_long_V;
    private int[] H;
    private static long var_long_U;
    private boolean[] j;
    private int jj;
    private volatile String fu;
    private volatile int js;
    private volatile boolean cu;
    private long ao;
    private int jr;
    private static String[] var_java_lang_String_arr_U;
    private gb.b var_gb$b_a;
    private Vector aQ;
    private int jm;
    private static long ag;
    private int jf;
    private fF var_fV$1_a;
    private String fs = "";
    private static long aa;
    int jc;
    private long an;
    private long ai;
    private int jb;
    private volatile int jv;
    private volatile String[] var_java_lang_String_arr_V;
    private gb.c var_gb$c_a;
    private volatile String fv;
    private int jp;
    private int jt;
    private long Q;
    private String f_fz = "";
    private static fV var_fV_a;
    private volatile boolean ct;
    private long ak;
    fV(fW fW2) {
        this.aP = new Vector();
        this.jf = -1;
        this.jg = -1;
        this.aQ = new Vector();
        this.jm = -1;
        this.jr = -1;
        this.j = new boolean[7];
        this.var_java_lang_String_arr_W = new String[7];
        this.H = new int[7];
        this.I = new int[7];
        this.J = new int[7];
        this.var_fV$1_a = new fF(){
            @Override
            public boolean a(int n2, byte by2, String string, String[] stringArray) {
                fV.this.B("popup -77 id=" + n2 + " ki\u1ec3u=" + by2 + ": " + string + " | n\u00fat: " + fV.a(stringArray));
                return false;
            }

            @Override
            public boolean g(String string) {
                fV.this.B("ch\u1eef server: ".concat(String.valueOf(string)));
                return false;
            }

            @Override
            public boolean a(int n2, byte by2, String[] stringArray, String string, String string2) {
                fV.this.B("menu NPC " + string + " (" + n2 + "): " + fV.a(stringArray) + " | " + string2);
                return false;
            }

            @Override
            public boolean c(String string, String string2) {
                return fV.this.d(string, string2);
            }

        };
        this.var_fW_a = fW2;
        this.jd = (int)(fW2.c() / 1000L % 100000L);
    }

    static {
        var_long_U = 3000L;
        var_long_V = 3000L;
        var_long_W = 1000L;
        X = 1000L;
        Y = 3000L;
        Z = 10000L;
        aa = 180000L;
        ab = 120000L;
        ac = 30000L;
        ad = 60000L;
        ae = 30000L;
        af = 300000L;
        R = 5000L;
        String[] stringArray = new String[17];
        stringArray[0] = "t\u00ecm v\u1ee3/ch\u1ed3ng";
        stringArray[1] = "ch\u1edd gi\u1edd";
        stringArray[2] = "v\u1ec1 Khu c\u01b0\u1edbi";
        stringArray[3] = "c\u1eadp nh\u1eadt nhi\u1ec7m v\u1ee5";
        stringArray[4] = "h\u1ecfi ch\u1ee7 h\u00f4n";
        stringArray[5] = "ch\u1edd danh s\u00e1ch";
        stringArray[6] = "l\u00e0m vi\u1ec7c";
        stringArray[7] = "quay l\u1ea1i Khu c\u01b0\u1edbi";
        stringArray[8] = "nh\u1eafn tin";
        stringArray[9] = "c\u00e2u c\u00e1";
        stringArray[10] = "v\u1ec1 nh\u00e0";
        stringArray[11] = "ch\u1edd v\u1ee3 v\u00e0o nh\u00e0";
        stringArray[12] = "\u0111\u00e1nh/h\u00f4n/mua";
        stringArray[13] = "ch\u0103m s\u00f3c farm v\u1ee3";
        stringArray[14] = "ra Khu ngo\u1ea1i \u00f4";
        stringArray[15] = "ch\u1edd v\u1ee3 t\u1edbi";
        stringArray[16] = "t\u1eb7ng qu\u00e0";
        var_java_lang_String_arr_U = stringArray;
        ag = 600000L;
        c = new Random();
    }

    String a(Vector vector) {
        String string = null;
        for (int i2 = 0; i2 < 7; ++i2) {
            if (this.var_java_lang_String_arr_W[i2] == null) continue;
            gb.d d2 = fV.a(vector, i2);
            if (d2 != null && d2.fD.equals(this.var_java_lang_String_arr_W[i2]) && d2.jL == this.H[i2] && d2.jK <= this.I[i2]) {
                int n2 = i2;
                this.J[n2] = this.J[n2] + 1;
                this.B("ti\u1ebfn \u0111\u1ed9 " + d2.fD + " kh\u00f4ng t\u0103ng sau khi l\u00e0m (" + d2.jK + "/" + d2.jL + "), l\u1ea7n " + this.J[i2]);
                if (this.J[i2] < (i2 != 5 && i2 != 6 ? 2 : 1)) continue;
                string = "\u0111\u00e3 l\u00e0m \"" + d2.fD + "\" m\u00e0 ti\u1ebfn \u0111\u1ed9 v\u1eabn " + d2.jK + "/" + d2.jL;
                this.n(i2, string);
                continue;
            }
            this.J[i2] = 0;
        }
        this.m(0);
        return string;
    }

    void N(String string) {
        if (this.ja > 0) {
            this.var_fW_a.o(this.ja, "nst nn ".concat(String.valueOf(string)));
        }
    }

    boolean T() {
        if (this.var_fW_a.a(this) && this.var_fW_a.V()) {
            return true;
        }
        return false;
    }

    public static void fS() {
        Class<fV> clazz = fV.class;
        synchronized (fV.class) {
            fV fV2 = var_fV_a;
            var_fV_a = null;
            // ** MonitorExit[var1] (shouldn't be in output)
            if (fV2 != null) {
                fV2.jc += 1;
                fF.b(fV2.var_fV$1_a);
                fV2.B("t\u1eaft");
            }
            return;
        }
    }

    void void_g(long l2) {
        Object[] objectArray;
        if (!this.var_fW_a.a(this)) {
            fV.fS();
            return;
        }
        if (this.ja > 0 && !this.cs && this.cU == 22 && l2 >= this.ao) {
            this.ao = l2 + ae;
            this.ai = l2 + ad;
            this.N("hi ca " + this.jg + " " + this.js);
        } else if (this.ja > 0 && l2 >= this.ai) {
            this.ai = l2 + ad;
            this.N("hi");
        }
        Vector vector = this.aP;
        synchronized (vector) {
            objectArray = new String[this.aP.size()];
            this.aP.copyInto(objectArray);
            this.aP.removeAllElements();
        }
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (this.cs) {
                this.Q((String)objectArray[i2]);
                continue;
            }
            this.R((String)objectArray[i2]);
        }
        if (this.cs) {
            if (this.fu != null && this.fv == null && l2 >= this.aj && l2 < this.ak) {
                this.aj = l2 + ac;
                this.B("g\u1eedi l\u1ea1i v\u1ee3 v\u00ec ch\u01b0a tr\u1ea3 l\u1eddi: " + this.fu);
                fV fV2 = this;
                fV2.N(fV2.fu);
            }
            if (this.cU == 9 && this.jb == 2 && this.jo + this.jq >= this.jp) {
                this.B("\u0111\u1ee7 c\u00e1 " + this.jo + " c\u1ee7a m\u00ecnh + " + this.jq + " c\u1ee7a v\u1ee3 / " + this.jp + ", l\u1ea5y l\u1ea1i quy\u1ec1n");
                this.var_fW_a.d(this);
                return;
            }
            if (this.cU == 1 && this.jb == 1 && l2 >= this.Q) {
                this.B("t\u1edbi gi\u1edd l\u00e0m nhi\u1ec7m v\u1ee5, l\u1ea5y l\u1ea1i quy\u1ec1n");
                this.var_fW_a.d(this);
                return;
            }
        } else if (this.cU == 21 && this.f(l2)) {
            this.var_fW_a.d(this);
        }
    }

    public static boolean c(String string, byte[] byArray) {
        fV fV2;
        if ((fV2 = fV.fV_a()) != null && fV2.cs) {
            gb.a a2 = gb.a(string, byArray);
            if (!gb.boolean_a(a2)) {
                return false;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < a2.aR.size(); ++i2) {
                stringBuffer.append(" [").append(i2).append("] ").append(a2.j(i2));
            }
            fV2.B("g\u00f3i -81 \"" + string + "\" ti\u00eau \u0111\u1ec1 \"" + a2.p + "\" id=" + a2.fq + " trang=" + a2.jC + ":" + stringBuffer + " | n\u00fat: " + fV.a(a2.aa));
            fV2.var_gb$a_a = a2;
            return true;
        }
        return false;
    }

    void fU() {
        this.ft = this.var_fW_a.q();
        this.cs = this.var_fW_a.J() == 1 ? true : false;
        Object[] objectArray = this.var_fW_a.a();
        if (objectArray == null) {
            this.B("d\u1eebng v\u00ec kh\u00f4ng th\u1ea5y v\u1ee3/ch\u1ed3ng trong danh s\u00e1ch b\u1ea1n");
            this.var_fW_a.K("Kh\u00f4ng t\u00ecm th\u1ea5y v\u1ee3 ho\u1eb7c ch\u1ed3ng trong danh s\u00e1ch b\u1ea1n b\u00e8!");
            this.var_fW_a.eL();
            fV.fS();
            return;
        }
        this.ja = (Integer)objectArray[0];
        this.fs = (String)objectArray[1];
        this.ah = this.var_fW_a.c();
        this.B("v\u1ee3/ch\u1ed3ng: " + this.fs + " (" + this.ja + ")");
        if (this.cs) {
            this.l(fX.a("DONE", this.ft, this.fs) == 1 ? 1 : 0);
            this.l(1, "");
            return;
        }
        this.l(20, "");
    }

    @Override
    public String toString() {
        return "Nhi\u1ec7m v\u1ee5 c\u1eb7p \u0111\u00f4i";
    }

    public static void fW() {
        fV fV2;
        if ((fV2 = fV.fV_a()) != null) {
            fV2.ap = fV2.var_fW_a.long_d();
            fV2.B("farm xong, h\u1eb9n v\u1ec1 farm sau " + (fV2.ap - fV2.var_fW_a.c()) / 1000L + " s");
        }
    }

    void fX() {
        for (int i2 = 0; i2 < this.j.length; ++i2) {
            this.j[i2] = false;
        }
        this.fy = "";
    }

    public static synchronized fV fV_a() {
        return var_fV_a;
    }

    void bl(int n2) {
        gb.d d2;
        if ((d2 = fV.a(this.aQ, n2)) != null) {
            this.var_java_lang_String_arr_W[n2] = d2.fD;
            this.H[n2] = d2.jL;
            this.I[n2] = d2.jK;
        }
    }

    @Override
    protected boolean a(int n2, int n3, int n4, String string) {
        if (this.cU == 12) {
            if (n4 == -1) {
                this.B("server t\u1eeb ch\u1ed1i \u0111\u00e1nh/h\u00f4n: ".concat(String.valueOf(string)));
            } else if (n2 == this.var_fW_a.y() && (n4 == 100 || n4 == 101)) {
                this.jv += 1;
            }
        }
        return false;
    }

    @Override
    public boolean s() {
        if (this.cU == 21 || this.cU == 11 || this.cU == 15) {
            return true;
        }
        return false;
    }

    static String a(String[] stringArray) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; stringArray != null && i2 < stringArray.length; ++i2) {
            if (i2 > 0) {
                stringBuffer.append(" | ");
            }
            stringBuffer.append(stringArray[i2]);
        }
        return stringBuffer.toString();
    }

    void a(long l2, int n2) {
        this.j(l2);
        if (this.jb != 0) {
            return;
        }
        switch (this.cU) {
            case 1: {
                if (l2 >= this.Q) {
                    if (this.boolean_g(l2)) break;
                    this.aQ = new Vector();
                    this.var_gb$c_a = null;
                    this.m(1);
                    this.fX();
                    this.ji = 0;
                    this.jj = 0;
                    this.jk = 0;
                    this.jl = 0;
                    this.l(2, "t\u1edbi gi\u1edd");
                    return;
                }
                this.fV();
                return;
            }
            case 2: {
                this.a(l2, 0);
                return;
            }
            case 3: {
                this.i(l2);
                return;
            }
            case 4: {
                this.k(l2);
                return;
            }
            case 5: {
                this.l(l2);
                return;
            }
            case 6: {
                if (l2 < this.am || this.boolean_g(l2)) break;
                if (this.var_gb$c_a != null && this.jh < this.var_gb$c_a.aS.size()) {
                    fV fV2 = this;
                    int n3 = this.jh;
                    this.jh = n3 + 1;
                    fV2.a(fV2.var_gb$c_a.v(n3), l2);
                    return;
                }
                this.l(7, "h\u1ebft h\u00e0ng \u0111\u1ee3i");
                return;
            }
            case 7: {
                if (this.boolean_g(l2)) break;
                if (this.I() == 1) {
                    this.S("\u0110\u00e3 xong nhi\u1ec7m v\u1ee5 h\u00f4m nay");
                    return;
                }
                this.a(l2, 1);
                return;
            }
            case 8: {
                if (this.fv == null && l2 < this.ak && !this.f(l2)) break;
                if (this.fv == null) {
                    this.B("v\u1ee3 ch\u01b0a tr\u1ea3 l\u1eddi tin nh\u1eafn, l\u00e0m vi\u1ec7c k\u1ebf");
                }
                this.h(l2);
                return;
            }
            case 9: {
                if (n2 == 2) {
                    int n4 = this.jo + this.jq;
                    this.B((n4 >= this.jp ? "c\u00e2u c\u00e1 xong " : "auto c\u00e2u c\u00e1 tr\u1ea3 quy\u1ec1n khi m\u1edbi ") + n4 + "/" + this.jp + " (m\u00ecnh " + this.jo + ", v\u1ee3 " + this.jq + ")");
                }
                this.h(l2);
                return;
            }
            case 10: {
                this.m(l2);
                return;
            }
            case 11: {
                this.n(l2);
                return;
            }
            case 12: {
                this.o(l2);
                return;
            }
            case 13: {
                this.B("ch\u0103m s\u00f3c farm v\u1ee3 xong");
                this.h(l2);
                return;
            }
            case 14: {
                this.p(l2);
                return;
            }
            case 15: {
                this.q(l2);
                return;
            }
            case 16: {
                this.r(l2);
            }
        }
    }

    void S(String string) {
        this.f_fz = string;
        this.B("k\u1ebft th\u00fac h\u00f4m nay: ".concat(String.valueOf(string)));
        this.var_fW_a.J(string);
        fX.a("DONE", this.ft, this.fs, 1);
        this.l(1);
        this.O("nghi");
        this.l(1, string);
        this.fV();
    }

    public static void aD() {
        fW fW2 = fW.b;
        ga.U(fW2.q());
        fV fV2 = new fV(fW2);
        Class<fV> clazz = fV.class;
        synchronized (fV.class) {
            var_fV_a = fV2;
            // ** MonitorExit[var2_2] (shouldn't be in output)
            fF.a(fV2.var_fV$1_a);
            fV2.B("b\u1eadt, nick " + fW2.q() + (fW2.J() == 1 ? " (nam: \u0111i\u1ec1u ph\u1ed1i)" : " (n\u1eef: \u0111i theo ch\u1ed3ng)"));
            fi.void_a(fV2);
            fV2.fT();
            fW2.J("B\u1eadt Auto: Nhi\u1ec7m v\u1ee5 c\u1eb7p \u0111\u00f4i");
            return;
        }
    }

    void O(String string) {
        this.je += 1;
        this.fu = "c " + this.jd + " " + this.je + " " + string;
        this.fv = null;
        long l2 = this.var_fW_a.c();
        this.aj = l2 + ac;
        this.ak = l2 + ab;
        this.B("g\u1eedi v\u1ee3: " + this.fu);
        fV fV2 = this;
        fV2.N(fV2.fu);
    }

    boolean d(String string, String string2) {
        if ("C\u00e1".equals(string)) {
            if (this.cs && this.cU == 9) {
                this.jo += 1;
                this.B("c\u00e1 " + this.jo + " + v\u1ee3 " + this.jq + " / " + this.jp);
            } else if (!this.cs && this.cU == 22) {
                this.js += 1;
            }
            return false;
        }
        if (gb.i(string2)) {
            this.B("g\u00f3i -58 \"" + string + "\": " + string2.replace((char)10, (char)124));
            if (this.cs) {
                this.fx = string2;
                return true;
            }
            return false;
        }
        return false;
    }

    boolean f(long l2) {
        if (l2 - this.ah > af) {
            return true;
        }
        return false;
    }

    void Q(String string) {
        String[] stringArray;
        if ((stringArray = ff.java_lang_String_arr_a(string, " ")).length >= 4 && "hi".equals(stringArray[0]) && "ca".equals(stringArray[1])) {
            int n2 = fV.i(stringArray[3]);
            if (fV.i(stringArray[2]) == this.jr && n2 >= 0 && n2 != this.jq) {
                this.jq = n2;
                this.B("v\u1ee3 b\u00e1o \u0111\u00e3 c\u00e2u " + n2 + " con (l\u1ec7nh " + this.jr + ")");
            }
            return;
        }
        if (stringArray.length >= 4 && "r".equals(stringArray[0])) {
            if (fV.i(stringArray[1]) == this.jd && fV.i(stringArray[2]) == this.je) {
                this.fv = string.substring(stringArray[0].length() + stringArray[1].length() + stringArray[2].length() + 3);
                this.B("v\u1ee3 tr\u1ea3 l\u1eddi l\u1ec7nh " + this.je + ": " + this.fv);
                return;
            }
            this.B("b\u1ecf tr\u1ea3 l\u1eddi c\u0169: ".concat(String.valueOf(string)));
        }
    }

    void i(long l2) {
        if (l2 >= this.ak) {
            int n2 = fX.a("SLNV", this.ft, this.fs);
            if (n2 >= ga.jA) {
                this.S("\u0110\u00e3 l\u00e0m xong " + ga.jA + " nhi\u1ec7m v\u1ee5");
                return;
            }
            if (this.I() == 1) {
                this.S("\u0110\u00e3 xong nhi\u1ec7m v\u1ee5 h\u00f4m nay");
                return;
            }
            this.l(4, "NV " + n2 + "/" + ga.jA);
        }
    }

    void m(int n2, String string) {
        if (this.ja <= 0 || n2 != this.ja) {
            this.B("b\u1ecf tin c\u1ee7a id " + n2 + " v\u00ec kh\u00f4ng ph\u1ea3i v\u1ee3/ch\u1ed3ng: " + string);
            return;
        }
        this.ah = this.var_fW_a.c();
        Vector vector = this.aP;
        synchronized (vector) {
            this.aP.addElement(string);
            return;
        }
    }

    static String i(int n2) {
        if (n2 >= 0 && n2 < var_java_lang_String_arr_U.length) {
            return var_java_lang_String_arr_U[n2];
        }
        if (n2 == 20) {
            return "r\u1ea3nh";
        }
        if (n2 == 21) {
            return "\u0111\u1ee9ng ch\u1edd ch\u1ed3ng";
        }
        if (n2 == 22) {
            return "c\u00e2u c\u00e1 theo ch\u1ed3ng";
        }
        return String.valueOf(n2);
    }

    void T(String string) {
        this.B("D\u1eeaNG: ".concat(String.valueOf(string)));
        this.O("nghi");
        this.var_fW_a.K("Auto Nhi\u1ec7m v\u1ee5 c\u1eb7p \u0111\u00f4i d\u1eebng: ".concat(String.valueOf(string)));
        this.var_fW_a.eL();
        fV.fS();
    }

    @Override
    public void eE() {
        super.eE();
        if (this.cs && this.cU >= 2 && this.cU != 1) {
            this.l(7, "v\u00e0o l\u1ea1i game");
            return;
        }
        if (!this.cs && this.cU == 21) {
            this.jg = -1;
        }
    }

    void a(int n2, long l2) {
        gb.c c2 = this.var_gb$c_a;
        if (n2 == 3) {
            this.bl(2);
            this.bl(3);
            this.bl(5);
        } else {
            this.bl(n2 == 1 ? 0 : (n2 == 2 ? 1 : (n2 == 4 ? 4 : 6)));
        }
        switch (n2) {
            case 1: {
                this.O("nhantin");
                this.l(8, "");
                return;
            }
            case 2: {
                this.jp = c2.K[1];
                this.jo = 0;
                this.jq = 0;
                this.O("cauca");
                this.jr = this.je;
                this.l(9, "c\u1ea7n " + this.jp + " con");
                this.jb = 2;
                fh fh2 = this.var_fW_a.b(true);
                this.var_fW_a.a(fh2, fV.S() ? this.ap : 0x1FFFFFFFFFFFFFFFL);
                this.var_fW_a.b(fh2);
                return;
            }
            case 3: {
                this.jt = c2.K[2];
                this.ju = c2.K[3];
                this.var_gb$b_a = null;
                if (c2.K[5] > 0) {
                    this.var_gb$b_a = gb.a(c2.K[5], c2.ab[5], this.var_fW_a.K(), this.var_fW_a.L(), this.var_fW_a.M(), ga.cv, ga.cw);
                    if (this.var_gb$b_a.fC != null) {
                        this.n(5, "mua \u0111\u1ed3: " + this.var_gb$b_a.fC);
                        this.var_gb$b_a = null;
                    }
                }
                if (this.jt + this.ju == 0 && this.var_gb$b_a == null) {
                    this.h(l2);
                    return;
                }
                this.jl = 0;
                this.l(10, "\u0111\u00e1nh " + this.jt + ", h\u00f4n " + this.ju + (this.var_gb$b_a != null ? ", mua " + this.var_gb$b_a.jF + " m\u00f3n " + this.var_gb$b_a.jD : ""));
                return;
            }
            case 4: {
                int n3 = gb.u(c2.K[4]);
                this.l(13, "ch\u0103m " + n3 + " l\u1ea7n");
                this.jb = 3;
                this.var_fW_a.b(this.var_fW_a.a(n3));
                return;
            }
            case 5: {
                this.var_gb$b_a = gb.b(c2.K[6], c2.ab[6], this.var_fW_a.K(), this.var_fW_a.L(), this.var_fW_a.M(), ga.cv, ga.cw);
                if (this.var_gb$b_a.fC != null) {
                    this.n(6, "t\u1eb7ng qu\u00e0: " + this.var_gb$b_a.fC);
                    this.h(l2);
                    return;
                }
                this.jl = 0;
                this.l(14, "t\u1eb7ng " + this.var_gb$b_a.t());
                return;
            }
        }
        this.h(l2);
    }

    int I() {
        return fX.a("DONE", this.ft, this.fs);
    }

    void fT() {
        final int n2 = this.jc += 1;
        new Thread(new Runnable(){
            @Override
            public void run() {
                while (fV.this.jc == n2 && fV.fV_a() == fV.this) {
                    try {
                        fV.this.void_g(fV.this.var_fW_a.c());
                    }
                    catch (Throwable throwable) {
                        fr.a("UPNHAN poll", throwable);
                    }
                    fU.f(1000L);
                }
            }

        }, "AutoCoupleClock").start();
    }

    static int i(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return -1;
        }
    }

    /*
     * Opcode count of 17407 triggered aggressive code reduction.  Override with --aggressivesizethreshold.
     */
    boolean boolean_g(long l2) {
        if (fV.S() && l2 >= this.ap) {
            this.ap = l2 + ag;
            this.B("v\u1ec1 ch\u0103m farm (t\u1edbi h\u1eb9n) \u1edf b\u01b0\u1edbc " + fV.i(this.cU));
            this.jb = 4;
            this.var_fW_a.b(this.var_fW_a.e());
            return true;
        }
        return false;
    }

    void B(String string) {
        if (!string.equals(this.fA)) {
            this.fA = string;
            fr.B("[UPNHAN] ".concat(String.valueOf(string)));
        }
    }

    void R(String string) {
        String[] stringArray;
        if ((stringArray = ff.java_lang_String_arr_a(string, " ")).length >= 4 && "c".equals(stringArray[0])) {
            int n2 = fV.i(stringArray[1]);
            int n3 = fV.i(stringArray[2]);
            if (n2 == this.jf && n3 == this.jg) {
                if (this.fw != null) {
                    fV fV2 = this;
                    fV2.N(fV2.fw);
                    return;
                }
            } else {
                if (n2 == this.jf && n3 < this.jg) {
                    this.B("b\u1ecf l\u1ec7nh c\u0169: ".concat(String.valueOf(string)));
                    return;
                }
                this.jf = n2;
                this.jg = n3;
                this.fw = null;
                this.B("ch\u1ed3ng giao: ".concat(String.valueOf(string)));
                if ("nhantin".equals(stringArray[3])) {
                    this.P("ok");
                    return;
                }
                this.var_java_lang_String_arr_V = stringArray;
                this.var_fW_a.d(this);
            }
        }
    }

    void m(long l2) {
        int n2;
        if (this.jt + this.ju > 0 && this.var_fW_a.N() < 30) {
            this.B("s\u1ee9c kh\u1ecfe " + this.var_fW_a.N() + " < 30: \u0111i \u0103n b\u00e1nh m\u1ef3 tr\u01b0\u1edbc khi \u0111\u00e1nh/h\u00f4n");
            String string = this.var_fW_a.s();
            if (string != null) {
                this.S(string);
                return;
            }
        }
        int n3 = n2 = this.jt + this.ju > 0 ? 1 : 0;
        if (!this.var_fW_a.U()) {
            if ((this.jl += 1) > 3) {
                this.T("kh\u00f4ng v\u00e0o \u0111\u01b0\u1ee3c nh\u00e0 \u0111\u00f4i");
                return;
            }
            this.var_fW_a.f(R);
            return;
        }
        if (n2 != 0) {
            this.O("nhadoi");
            this.al = l2 + aa;
            this.l(11, "ch\u1edd v\u1ee3 v\u00e0o nh\u00e0 \u0111\u00f4i");
            return;
        }
        this.l(12, "");
    }

    String p() {
        String string = this.var_gb$b_a == null ? "" : String.valueOf(this.var_gb$b_a.jD) + (this.var_gb$b_a.jH > 0 ? "," + this.var_gb$b_a.jG : "");
        return "khu 17 " + this.var_fW_a.B() + (string.length() > 0 ? " ".concat(String.valueOf(string)) : "");
    }

    void q(long l2) {
        if (this.var_fW_a.x(this.ja)) {
            this.l(16, "v\u1ee3 \u0111\u00e3 t\u1edbi");
            return;
        }
        if (l2 >= this.al || this.f(l2)) {
            this.S("V\u1ee3 kh\u00f4ng ph\u1ea3n h\u1ed3i");
            return;
        }
        if (this.fv != null && l2 >= this.aj) {
            fV fV2 = this;
            fV2.O(fV2.p());
        }
    }

    @Override
    protected void eB() {
        long l2 = this.var_fW_a.c();
        int n2 = this.jb != 0 ? 1 : 0;
        int n3 = this.jb;
        this.jb = 0;
        if (this.cU == 0) {
            this.fU();
            return;
        }
        if (this.cs) {
            this.a(l2, n2 != 0 ? n3 : 0);
            return;
        }
        this.s(l2);
    }

    void s(long l2) {
        String[] stringArray = this.var_java_lang_String_arr_V;
        this.var_java_lang_String_arr_V = null;
        if (stringArray != null) {
            this.b(stringArray);
            return;
        }
        if (this.cU == 21 && this.f(l2)) {
            this.B("ch\u1ed3ng m\u1ea5t li\u00ean l\u1ea1c, chuy\u1ec3n sang l\u00e0m xong nhi\u1ec7m v\u1ee5");
            this.l(20, "");
            this.fV();
            return;
        }
        if (this.cU == 20 || this.cU == 22) {
            this.l(20, "");
            this.fV();
        }
    }

    static gb.d a(Vector vector, int n2) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            gb.d d2 = (gb.d)vector.elementAt(i2);
            if (d2.W() || gb.int_m(d2.fD) != n2) continue;
            return d2;
        }
        return null;
    }

    @Override
    protected boolean boolean_b(String string) {
        if (string.startsWith("B\u1ea1n \u0111\u00e3 \u0103n")) {
            fH.f.fR();
            return true;
        }
        if (string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 \u0111\u00e1nh nhau") && string.indexOf("s\u1ee9c kh\u1ecfe nh\u1ecf h\u01a1n") != -1) {
            this.cu = true;
            return true;
        }
        if (this.cU == 16 && string.startsWith("Ng\u01b0\u1eddi nh\u1eadn \u0111ang c\u00f3")) {
            this.ct = true;
            return true;
        }
        return super.boolean_b(string);
    }

    void a(long l2, boolean bl2) {
        boolean bl3;
        if ((bl3 = this.var_fW_a.u(10)) && bl2) {
            this.var_fW_a.r(10, 1 + c.nextInt(10));
        }
        if (!bl3 || this.var_fW_a.w() != 10) {
            if ((this.jl += 1) > 5) {
                this.T("kh\u00f4ng t\u1edbi \u0111\u01b0\u1ee3c Khu c\u01b0\u1edbi");
                return;
            }
            this.var_fW_a.f(R);
            return;
        }
        this.jl = 0;
        this.jm = -1;
        this.var_fW_a.d(12, 0, 0, 1);
        this.ak = l2 + var_long_V;
        this.l(3, "\u0111\u00e3 b\u1ea5m C\u1eadp nh\u1eadt");
    }

    void b(String[] stringArray) {
        String string;
        if ("cauca".equals(string = stringArray[3])) {
            this.P("ok");
            this.js = 0;
            this.ao = this.var_fW_a.c() + ae;
            this.l(22, "");
            this.jb = 2;
            fh fh2 = this.var_fW_a.b(true);
            this.var_fW_a.a(fh2, fV.S() ? this.ap : 0x1FFFFFFFFFFFFFFFL);
            this.var_fW_a.b(fh2);
            return;
        }
        if ("nhadoi".equals(string)) {
            boolean bl2 = this.var_fW_a.U();
            this.P(bl2 ? "toi" : "loi chua vao duoc nha doi");
            this.l(21, "");
            return;
        }
        if ("nha".equals(string) && stringArray.length >= 5) {
            boolean bl3 = this.var_fW_a.y(fV.i(stringArray[4]));
            this.P(bl3 ? "toi" : "loi chua vao duoc nha");
            this.l(21, "");
            return;
        }
        if ("khu".equals(string) && stringArray.length >= 6) {
            int n2 = fV.i(stringArray[4]);
            int n3 = this.var_fW_a.u(n2) && this.var_fW_a.r(n2, fV.i(stringArray[5])) ? 1 : 0;
            if (n3 != 0 && stringArray.length >= 7) {
                int n4;
                String[] stringArray2 = ff.java_lang_String_arr_a(stringArray[6], ",");
                int[] nArray = new int[stringArray2.length];
                for (n4 = 0; n4 < stringArray2.length; ++n4) {
                    nArray[n4] = fV.i(stringArray2[n4]);
                }
                n4 = this.var_fW_a.b(nArray);
                this.B("c\u1ea5t " + n4 + " m\u00f3n \u0111ang m\u1eb7c c\u00f9ng \u00f4 v\u1edbi qu\u00e0 " + stringArray[6] + " v\u00e0o r\u01b0\u01a1ng (m\u00e1y ch\u1ee7 ch\u1eb7n t\u1eb7ng khi \u0111ang c\u00f3 m\u00f3n t\u01b0\u01a1ng t\u1ef1)");
            }
            this.P(n3 != 0 ? "toi" : "loi chua toi khu");
            this.l(21, "");
            return;
        }
        if ("nghi".equals(string)) {
            this.P("ok");
            this.l(20, "");
            this.fV();
            return;
        }
        this.P("loi lenh la");
        this.l(21, "");
    }

    void r(long l2) {
        int n2;
        this.ct = false;
        int n3 = this.var_fW_a.K();
        int n4 = this.var_fW_a.L();
        for (n2 = 0; n2 < this.var_gb$b_a.jF && this.T() && !this.ct; ++n2) {
            this.var_fW_a.o(this.ja, this.var_gb$b_a.jD, this.var_gb$b_a.jE);
            this.var_fW_a.f(Y);
        }
        for (n2 = 0; n2 < this.var_gb$b_a.jH && this.T() && !this.ct; ++n2) {
            this.var_fW_a.o(this.ja, this.var_gb$b_a.jG, this.var_gb$b_a.jE);
            this.var_fW_a.f(Y);
        }
        this.B("\u0111\u00e3 g\u1eedi t\u1eb7ng " + this.var_gb$b_a.t() + " cho " + this.fs + ", xu " + n3 + " -> " + this.var_fW_a.K() + ", l\u01b0\u1ee3ng m\u1edf " + n4 + " -> " + this.var_fW_a.L() + (this.ct ? " (m\u00e1y ch\u1ee7 t\u1eeb ch\u1ed1i)" : ""));
        if (this.ct) {
            this.n(6, "m\u00e1y ch\u1ee7 t\u1eeb ch\u1ed1i qu\u00e0 (v\u1ee3 \u0111ang c\u00f3 m\u00f3n t\u01b0\u01a1ng t\u1ef1)");
        }
        this.h(l2);
    }

    void o(long l2) {
        int n2;
        this.jv = 0;
        this.cu = false;
        for (n2 = 0; n2 < this.jt && this.T() && !this.cu; ++n2) {
            this.var_fW_a.ae(this.ja, 100);
            this.var_fW_a.f(var_long_W);
        }
        for (n2 = 0; n2 < this.ju && this.T() && !this.cu; ++n2) {
            this.var_fW_a.ae(this.ja, 101);
            this.var_fW_a.f(var_long_W);
        }
        if (this.jt + this.ju > 0) {
            this.B("\u0111\u00e3 g\u1eedi \u0111\u00e1nh " + this.jt + ", h\u00f4n " + this.ju + ", server x\u00e1c nh\u1eadn " + this.jv);
        }
        if (this.cu) {
            this.B("server b\u00e1o s\u1ee9c kh\u1ecfe d\u01b0\u1edbi 5% gi\u1eefa l\u00fac \u0111\u00e1nh/h\u00f4n: \u0111i \u0103n b\u00e1nh m\u1ef3, r\u1ed3i c\u1eadp nh\u1eadt l\u1ea1i nhi\u1ec7m v\u1ee5");
            String string = this.var_fW_a.s();
            if (string != null) {
                this.S(string);
                return;
            }
            this.l(7, "\u0111\u00e3 \u0103n b\u00e1nh m\u1ef3");
            return;
        }
        if (this.var_gb$b_a != null) {
            if (this.var_fW_a.w() != 110 && !this.var_fW_a.U()) {
                this.T("kh\u00f4ng v\u00e0o \u0111\u01b0\u1ee3c nh\u00e0 \u0111\u00f4i \u0111\u1ec3 mua");
                return;
            }
            n2 = this.var_fW_a.K();
            for (int i2 = 0; i2 < this.var_gb$b_a.jF && this.T(); ++i2) {
                this.var_fW_a.af(this.var_gb$b_a.jD, this.var_gb$b_a.jE);
                this.var_fW_a.f(X);
            }
            this.B("\u0111\u00e3 mua trong nh\u00e0 \u0111\u00f4i (map " + this.var_fW_a.w() + ") " + this.var_gb$b_a.jF + " m\u00f3n " + this.var_gb$b_a.jD + " (lo\u1ea1i ti\u1ec1n " + this.var_gb$b_a.jE + "), xu " + n2 + " -> " + this.var_fW_a.K());
        }
        this.h(l2);
    }

    Vector b(Vector vector) {
        Vector<gb.d> vector2 = new Vector<gb.d>();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            gb.d d2 = (gb.d)vector.elementAt(i2);
            int n2 = gb.int_m(d2.fD);
            if (n2 >= 0 && this.j[n2]) continue;
            vector2.addElement(d2);
        }
        return vector2;
    }

    void n(long l2) {
        if (this.var_fW_a.x(this.ja)) {
            this.l(12, "v\u1ee3 \u0111\u00e3 v\u00e0o nh\u00e0");
            return;
        }
        if (l2 >= this.al || this.f(l2)) {
            this.S("V\u1ee3 kh\u00f4ng ph\u1ea3n h\u1ed3i");
            return;
        }
        if (this.fv != null && l2 >= this.aj) {
            this.O("nhadoi");
        }
    }

    void j(long l2) {
        gb.a a2;
        if ((a2 = this.var_gb$a_a) == null) {
            if (this.an > 0L && l2 >= this.an) {
                if (this.jn < 2) {
                    this.jn += 1;
                    this.an = l2 + var_long_V;
                    this.ak = Math.max(this.ak, this.an);
                    this.B("ch\u01b0a th\u1ea5y danh s\u00e1ch m\u1edbi sau khi nh\u1eadn qu\u00e0, b\u1ea5m C\u1eadp nh\u1eadt l\u1ea1i");
                    this.var_fW_a.d(12, 0, 0, 1);
                    return;
                }
                this.an = 0L;
                return;
            }
        } else {
            if (this.cU == 1) {
                this.var_gb$a_a = null;
                this.B("b\u1ecf danh s\u00e1ch v\u00ec \u0111ang ch\u1edd gi\u1edd");
                return;
            }
            this.var_gb$a_a = null;
            this.an = 0L;
            int n2 = gb.int_a(a2);
            if (n2 >= 0) {
                int n3 = fX.a("SLNV", this.ft, this.fs) + 1;
                fX.a("SLNV", this.ft, this.fs, n3);
                this.B("nh\u1eadn qu\u00e0 d\u00f2ng " + n2 + ": " + a2.j(n2) + " (NV " + n3 + ")");
                this.var_fW_a.d(a2.fq, a2.jC, n2, a2.b("Nh\u1eadn Th\u01b0\u1edfng", 0));
                this.jn = 0;
                this.an = l2 + var_long_V;
                this.ak = Math.max(this.ak, this.an);
                return;
            }
            if (gb.b(a2)) {
                int n4 = fX.a("RESET", this.ft, this.fs);
                if (n4 < ga.jz) {
                    fX.a("RESET", this.ft, this.fs, ++n4);
                    int n5 = this.jm >= 0 ? this.jm : this.var_fW_a.j("ch\u1ee7 h\u00f4n");
                    this.B("\u0111\u00e3 nh\u1eadn h\u1ebft qu\u00e0, l\u00e0m m\u1edbi l\u1ea7n " + n4 + "/" + ga.jz + " (ch\u1ee7 h\u00f4n " + n5 + ")");
                    if (n5 >= 0) {
                        this.var_fW_a.n(n5, 2, 0);
                    }
                    return;
                }
                this.S("\u0110\u00e3 nh\u1eadn h\u1ebft qu\u00e0, h\u1ebft l\u01b0\u1ee3t l\u00e0m m\u1edbi");
            }
        }
    }

    static boolean S() {
        if (ga.jB != 2) {
            return true;
        }
        return false;
    }

    void l(int n2, String string) {
        this.B("b\u01b0\u1edbc " + fV.i(this.cU) + " -> " + fV.i(n2) + (string.length() > 0 ? " (" + string + ")" : ""));
        this.cU = n2;
    }

    @Override
    protected void eC() {
        fV.fS();
    }

    void l(boolean bl2) {
        long l2;
        long l3 = l2 = this.var_fW_a.c();
        this.Q = l3 + ga.a(l3, ga.jy, bl2);
        this.B("h\u1eb9n b\u1eaft \u0111\u1ea7u sau " + (this.Q - l2) / 1000L + " s (" + ga.jy + " gi\u1edd)");
    }

    void l(long l2) {
        String string;
        if ((string = this.fx) != null) {
            this.fx = null;
            this.ji = 0;
            this.aQ = gb.a(string);
            fV fV2 = this;
            fV2.a(fV2.aQ);
            this.var_gb$c_a = gb.a(this.b(this.aQ));
            if (this.var_gb$c_a.aS.size() == 0 && this.fy.length() > 0) {
                this.S("\u0110\u00e3 l\u00e0m h\u1ebft vi\u1ec7c l\u00e0m \u0111\u01b0\u1ee3c h\u00f4m nay; b\u1ecf: " + this.fy);
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < this.var_gb$c_a.aS.size(); ++i2) {
                stringBuffer.append(this.var_gb$c_a.v(i2)).append(32);
            }
            this.B("nhi\u1ec7m v\u1ee5 " + this.aQ.size() + " d\u00f2ng, h\u00e0ng \u0111\u1ee3i: " + stringBuffer + (this.var_gb$c_a.jI > 0 ? ", " + this.var_gb$c_a.jI + " d\u00f2ng kh\u00f4ng r\u00f5 lo\u1ea1i" : ""));
            if (this.var_gb$c_a.aS.size() == 0) {
                if ((this.jk += 1) >= 3) {
                    fV fV3 = this;
                    fV3.T(fV3.aQ.size() == 0 ? "l\u1eddi ch\u1ee7 h\u00f4n kh\u00f4ng c\u00f3 d\u00f2ng \"V\u1ee3 ch\u1ed3ng\"" : "kh\u00f4ng c\u00f3 vi\u1ec7c n\u00e0o l\u00e0m \u0111\u01b0\u1ee3c");
                    return;
                }
                this.l(7, "kh\u00f4ng c\u00f3 vi\u1ec7c, c\u1eadp nh\u1eadt l\u1ea1i");
                return;
            }
            this.jk = 0;
            this.jh = 0;
            this.h(l2);
            return;
        }
        if (l2 >= this.ak) {
            if ((this.ji += 1) >= 3) {
                this.T("ch\u1ee7 h\u00f4n kh\u00f4ng tr\u1ea3 danh s\u00e1ch nhi\u1ec7m v\u1ee5");
                return;
            }
            this.l(4, "ch\u01b0a c\u00f3 danh s\u00e1ch, h\u1ecfi l\u1ea1i");
        }
    }

    void h(long l2) {
        this.am = l2 + var_long_U;
        this.l(6, "");
    }

    public static boolean a(int n2, String string, String string2) {
        if (string2 != null && string2.startsWith("nst nn ")) {
            fV fV2 = fV.fV_a();
            if (fV2 != null) {
                fV2.m(n2, string2.substring(7).trim());
            } else {
                fr.B("[UPNHAN] b\u1ecf tin c\u1ee7a " + string + " v\u00ec ch\u01b0a b\u1eadt: " + string2);
            }
            return true;
        }
        return false;
    }

    void n(int n2, String string) {
        if (!this.j[n2]) {
            this.j[n2] = true;
            this.fy = this.fy + (this.fy.length() > 0 ? "; " : "") + string;
            this.B("b\u1ecf vi\u1ec7c h\u00f4m nay: ".concat(String.valueOf(string)));
            this.var_fW_a.J("B\u1ecf qua: ".concat(String.valueOf(string)));
        }
    }

    void k(long l2) {
        int n2;
        if ((n2 = this.var_fW_a.j("ch\u1ee7 h\u00f4n")) < 0) {
            this.B("kh\u00f4ng th\u1ea5y ch\u1ee7 h\u00f4n, NPC trong map: " + this.var_fW_a.r());
            if ((this.jj += 1) > 3) {
                this.T("kh\u00f4ng th\u1ea5y NPC ch\u1ee7 h\u00f4n \u1edf Khu c\u01b0\u1edbi");
                return;
            }
            this.var_fW_a.r(10, 1 + c.nextInt(10));
            this.var_fW_a.f(R);
            return;
        }
        this.jm = n2;
        this.jj = 0;
        this.fx = null;
        this.var_fW_a.k(n2, 1, 0);
        this.ak = l2 + Z;
        this.l(5, "\u0111\u00e3 h\u1ecfi ch\u1ee7 h\u00f4n ".concat(String.valueOf(n2)));
    }

    public static int int_a(Graphics graphics, int n2) {
        fV fV2;
        if ((fV2 = fV.fV_a()) != null && fV2.ja > 0) {
            long l2 = fV2.var_fW_a.c();
            fz.a(graphics, (fV2.cs ? "V\u1ee3: " : "Ch\u1ed3ng: ") + fV2.fs + " " + (fV2.f(l2) ? "Offline" : "Online"), n2);
            n2 += 14;
            if (fV2.cs) {
                if (fV2.cU == 1) {
                    long l3 = (fV2.Q - l2) / 1000L;
                    fz.a(graphics, "H\u1eb9n gi\u1edd: " + fQ.h(l3 > 0L ? (int)l3 : 0), n2);
                    n2 += 14;
                }
                int n3 = fX.a("DONE", fV2.ft, fV2.fs);
                fz.a(graphics, "L\u00e0m m\u1edbi: " + fX.a("RESET", fV2.ft, fV2.fs) + "/" + ga.jz + " NV: " + fX.a("SLNV", fV2.ft, fV2.fs) + "/" + ga.jA + (n3 == 1 ? " (Xong)" : ""), n2);
                n2 += 14;
                Vector vector = fV2.aQ;
                for (int i2 = 0; i2 < vector.size(); ++i2) {
                    gb.d d2 = (gb.d)vector.elementAt(i2);
                    fz.a(graphics, d2.fD + ": " + d2.jK + "/" + d2.jL, n2);
                    n2 += 14;
                }
                if (fV2.cU == 9) {
                    fz.a(graphics, "C\u00e1: " + (fV2.jo + fV2.jq) + "/" + fV2.jp + " (v\u1ee3 " + fV2.jq + ")", n2);
                    n2 += 14;
                }
            }
            fz.a(graphics, "B\u01b0\u1edbc: " + fV.i(fV2.cU), n2);
            n2 += 14;
        }
        return n2;
    }

    void m(boolean bl2) {
        for (int i2 = 0; i2 < 7; ++i2) {
            this.var_java_lang_String_arr_W[i2] = null;
            if (!bl2) continue;
            this.J[i2] = 0;
        }
    }

    void fV() {
        int n2 = ga.jB;
        this.B("l\u00e0m xong nhi\u1ec7m v\u1ee5: " + ga.Y[n2] + (fV.S() ? ", v\u1ec1 farm sau " + Math.max(0L, this.ap - this.var_fW_a.c()) / 1000L + " s" : ""));
        this.jb = 1;
        int n3 = ga.t(n2);
        if (n3 > 0) {
            if (this.var_fW_a.z(n3)) {
                return;
            }
            this.B("kh\u00f4ng b\u1eadt \u0111\u01b0\u1ee3c " + ga.Y[n2] + ", chuy\u1ec3n sang c\u00e2u c\u00e1");
            n2 = 0;
        }
        fh fh2 = n2 == 0 ? this.var_fW_a.b(false) : (n2 == 1 ? this.var_fW_a.fh_d() : this.var_fW_a.f());
        this.var_fW_a.a(fh2, this.ap);
        this.var_fW_a.b(fh2);
    }

    void p(long l2) {
        if (!this.var_fW_a.u(17) || this.var_fW_a.w() != 17) {
            if ((this.jl += 1) > 3) {
                this.T("kh\u00f4ng t\u1edbi \u0111\u01b0\u1ee3c Khu ngo\u1ea1i \u00f4");
                return;
            }
            this.var_fW_a.f(R);
            return;
        }
        fV fV2 = this;
        fV2.O(fV2.p());
        this.al = l2 + aa;
        this.l(15, "ch\u1edd v\u1ee3 t\u1edbi khu " + this.var_fW_a.B());
    }

    void P(String string) {
        this.fw = "r " + this.jf + " " + this.jg + " " + string;
        this.B("tr\u1ea3 ch\u1ed3ng: " + this.fw);
        fV fV2 = this;
        fV2.N(fV2.fw);
    }
}

