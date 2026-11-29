package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.TimeZone;
import java.util.Vector;

public final class gr
extends fh {
    private int kw;
    private Hashtable s;
    private static boolean var_boolean_bS;
    private long ay;
    private boolean cX;
    private Hashtable w;
    private int[] Q;
    private int kr;
    private static String[] af;
    public static boolean cL;
    public static boolean cQ;
    private Hashtable v;
    private Hashtable u;
    private int kE;
    private int kG;
    private int kH;
    private int kt;
    private boolean cY;
    private boolean da;
    public static int km;
    private boolean cT;
    private int ky;
    private int[] O;
    private boolean cV;
    public static int kl;
    private boolean dc;
    private boolean cW;
    public static String fW;
    private boolean cZ;
    private int kv;
    public int kp;
    private static long aD;
    public static boolean cR;
    private int ks;
    private long aC;
    private int kL;
    private int ko;
    private Hashtable t;
    private gt[] a;
    public static boolean cK;
    private Vector aY;
    private static int[] M;
    private int kI;
    private int jR;
    private static String fZ;
    private int kB;
    private static final Hashtable q;
    private String fY = "";
    public static int kn;
    private static int[] R;
    public static String f_fU;
    private int var_int_cU = 0;
    private int kK;
    public static boolean cM;
    private int kA;
    private long aA;
    private int kF;
    public static boolean cS;
    private int[] P;
    public static String fV;
    private static int[] U;
    public static byte bT;
    private int kN;
    private long aB;
    private Vector ba;
    private int jT;
    private static int[] S;
    private String fX;
    public static boolean cN;
    private static final Hashtable o;
    private Vector aZ;
    private int kx;
    private int kM;
    public static byte bR;
    public static boolean cJ;
    private static int[] T;
    private int kC;
    private long az;
    private int jO;
    private int ku;
    private fU k;
    private int kq;
    private boolean var_boolean_cU;
    private int kD;
    public static boolean cP;
    private static short[] y;
    public static byte var_byte_bS;
    private int[] V;
    private static volatile int kJ;
    private static final Hashtable r;
    private gv[] b;
    private int[] N;
    public static boolean cO;
    public static int kk;
    private int kz;
    private boolean db;
    private static final Hashtable p;

    public gr() {
        this.cV = true;
        this.kr = -1;
        this.ks = -1;
        this.kt = -1;
        this.ku = -1;
        this.b = new gv[0];
        this.a = new gt[0];
        this.N = new int[0];
        this.O = new int[50];
        this.aY = new Vector();
        this.P = new int[12];
        this.aB = System.currentTimeMillis();
        this.u = new Hashtable();
        this.ba = new Vector();
        this.kI = -1;
        this.kM = -1;
        this.v = new Hashtable();
        this.w = new Hashtable();
        this.V = new int[12];
    }

    static {
        f_fU = "";
        fV = "";
        kk = 30000;
        var_byte_bS = (byte)2;
        bT = (byte)3;
        cJ = true;
        cK = true;
        fW = "";
        kl = 32000;
        km = 50;
        kn = 10000;
        cM = true;
        cO = true;
        M = new int[0];
        y = new short[0];
        o = new Hashtable();
        p = new Hashtable();
        q = new Hashtable();
        r = new Hashtable();
        String[] stringArray = new String[23];
        stringArray[0] = "b\u1eaft \u0111\u1ea7u";
        stringArray[1] = "nhi\u1ec7m v\u1ee5 NPC";
        stringArray[2] = "\u0111i thu\u00ea l\u00e1i bu\u00f4n";
        stringArray[3] = "l\u00e1i bu\u00f4n";
        stringArray[4] = "v\u00e0o n\u00f4ng tr\u1ea1i";
        stringArray[5] = "mua v\u1eadt ph\u1ea9m";
        stringArray[6] = "mua h\u1ea1t";
        stringArray[7] = "b\u00f3n ph\u00e2n";
        stringArray[8] = "b\u1eaft s\u00e2u";
        stringArray[9] = "thu ho\u1ea1ch";
        stringArray[10] = "tr\u1ed3ng c\u00e2y";
        stringArray[11] = "t\u01b0\u1edbi n\u01b0\u1edbc";
        stringArray[12] = "thu\u1ed1c b\u1ed5";
        stringArray[13] = "cho \u0103n";
        stringArray[14] = "thu s\u1ea3n ph\u1ea9m v\u1eadt nu\u00f4i";
        stringArray[15] = "s\u1ee9c ch\u1ee9a";
        stringArray[16] = "n\u00e2ng kh\u1ebf";
        stringArray[17] = "b\u00e1n n\u00f4ng s\u1ea3n";
        stringArray[18] = "b\u00e1n v\u1eadt nu\u00f4i";
        stringArray[19] = "b\u00f9 \u0111\u00e0n";
        stringArray[20] = "xong";
        stringArray[21] = "s\u1eeda l\u00e1i bu\u00f4n";
        stringArray[22] = "n\u1ea5u \u0103n + thu kh\u1ebf";
        af = stringArray;
        int[] nArray = new int[3];
        nArray[0] = 2;
        nArray[1] = 0;
        nArray[2] = 1;
        R = nArray;
        aD = 3000L;
        int[] nArray2 = new int[10];
        nArray2[0] = 111;
        nArray2[1] = 116;
        nArray2[2] = 117;
        nArray2[3] = 118;
        nArray2[4] = 119;
        nArray2[5] = 120;
        nArray2[6] = 121;
        nArray2[7] = 122;
        nArray2[8] = 123;
        nArray2[9] = 124;
        S = nArray2;
        T = new int[0];
        U = new int[0];
    }

    void v(gu gu2) {
        if (cR && this.kI >= 0 && !gr.boolean_a(p, gu2.y())) {
            fL.J("Giao \u0111\u01a1n h\u00e0ng");
            if (this.boolean_b(gu2)) {
                int[] nArray = this.d("\u0110\u01a1n h\u00e0ng t\u1eeb th\u00e0nh ph\u1ed1");
                gH.dR();
                if (nArray != null) {
                    fU.f(100L);
                    if (this.d(nArray)) {
                        nArray = this.d("Giao H\u00e0ng");
                        if (nArray == null) {
                            gH.dR();
                            gr.void_a(p, gu2.y());
                            return;
                        }
                        fU.f(100L);
                        if (this.d(nArray)) {
                            int n2 = 0;
                            int[][] nArray2 = this.int_arr_arr_a();
                            for (int i2 = 0; i2 < nArray2.length && this.T(); ++i2) {
                                gH.Y = null;
                                if (!this.d(nArray2[i2])) {
                                    ++n2;
                                    continue;
                                }
                                if (gH.Y == null) continue;
                                this.db = false;
                                if (this.b(gH.Y, 7000L) && !this.db) continue;
                                ++n2;
                            }
                            if (n2 == 0) {
                                gr.b(p, gu2.y());
                            }
                            gH.dR();
                        }
                    }
                }
            }
        }
    }

    boolean T() {
        if (fi.b() == this && gu.a.boolean_V()) {
            return true;
        }
        return false;
    }

    void b(gu gu2, boolean bl2) {
        while (cQ && this.kI >= 0 && !gr.boolean_a(q, gu2.y()) && this.T()) {
            int n2 = bl2 ? 1 : 0;
            if (n2 != 0) {
                fL.J("Nhi\u1ec7m v\u1ee5 luy\u1ec7n r\u1ed3ng");
            }
            if (!this.boolean_b(gu2)) {
                return;
            }
            int[] nArray = this.d("R\u1ed3ng Ng\u0169 H\u00e0nh");
            if (nArray == null) {
                return;
            }
            fU.f(100L);
            if (!this.d(nArray) || (nArray = this.d("Ch\u1ee9c n\u0103ng luy\u1ec7n r\u1ed3ng")) == null) {
                return;
            }
            fU.f(100L);
            if (!this.d(nArray)) {
                return;
            }
            String[] stringArray = this.e();
            int[] nArray2 = gH.b(0);
            int[] nArray3 = this.d("Luy\u1ec7n r\u1ed3ng");
            gH.X = null;
            if (nArray3 != null && this.d(nArray3) && gH.X != null) {
                this.cZ = false;
                if (this.b(gH.X, 10000L) && this.cZ) {
                    gr.b(q, gu2.y());
                    fL.J("Luy\u1ec7n r\u1ed3ng th\u00e0nh c\u00f4ng");
                    return;
                }
            }
            if (nArray2 != null) {
                gH.void_a(nArray2[0], (byte)nArray2[1], stringArray);
            }
            int[] nArray4 = this.d("L\u00e0m nhi\u1ec7m v\u1ee5 luy\u1ec7n r\u1ed3ng");
            gH.dR();
            if (nArray4 == null) {
                gr.void_a(q, gu2.y());
                return;
            }
            fU.f(100L);
            if (!this.d(nArray4)) {
                return;
            }
            int[][] nArray5 = this.int_arr_arr_a();
            if (nArray5.length == 0) {
                if (gH.s() > 0 && gH.X == null) {
                    gr.void_a(q, gu2.y());
                }
                return;
            }
            int n3 = 0;
            for (int i2 = 0; i2 < nArray5.length && n3 == 0 && this.T(); ++i2) {
                if (!this.d(nArray5[i2])) continue;
                String[] stringArray2 = this.e();
                int[][] nArrayArray = new int[stringArray2.length][];
                int n4 = 0;
                while (n4 < nArrayArray.length) {
                    int n5 = n4++;
                    nArrayArray[n5] = gH.b(n5);
                }
                n4 = 0;
                for (int i3 = 0; i3 < nArrayArray.length; ++i3) {
                    if (stringArray2[i3].toLowerCase().trim().endsWith("xong")) {
                        ++n4;
                        continue;
                    }
                    this.da = false;
                    if (!this.a(nArrayArray[i3], 7000L) || !this.da) continue;
                    ++n4;
                }
                n3 = n4 >= 3 ? 1 : 0;
            }
            if (n3 == 0) {
                return;
            }
            n2 = 0;
        }
    }

    @Override
    protected boolean boolean_b(String string) {
        int n2;
        if (this.Q() == 0 && (string.startsWith("B\u1ea1n \u0111\u00e3 mua") || string.startsWith("Ch\u1ebf \u0111\u1ed9 ch\u0103m s\u00f3c n\u00f4ng tr\u1ea1i nhanh \u0111\u00e3 \u0111\u01b0\u1ee3c l\u00e1i bu\u00f4n k\u00edch ho\u1ea1t"))) {
            gr.gt();
            return true;
        }
        if (string.startsWith("N\u00f4ng tr\u1ea1i c\u1ee7a b\u1ea1n hi\u1ec7n t\u1ea1i \u0111ang c\u00f3 ")) {
            String string2 = string.substring(35);
            if (string.indexOf(" \u0111\u01a1n v\u1ecb c\u00e1") != -1) {
                this.kt = gr.b(string2, " \u0111\u01a1n v\u1ecb c\u00e1");
            } else if (string.indexOf(" \u0111\u01a1n v\u1ecb v\u1eadt nu\u00f4i") != -1) {
                this.ku = gr.b(string2, " \u0111\u01a1n v\u1ecb v\u1eadt nu\u00f4i");
            }
            gr.gt();
            return true;
        }
        if (string.startsWith("B\u1ea1n c\u00f3 mu\u1ed1n n\u00e2ng c\u1ea5p c\u00e2y kh\u1ebf")) {
            int n3 = string.indexOf(" v\u1edbi ");
            int n4 = string.indexOf(" xu");
            this.kv = 0;
            if (n3 >= 0 && n4 > n3) {
                try {
                    this.kv = Integer.parseInt(string.substring(n3 + 5, n4).trim());
                }
                catch (NumberFormatException numberFormatException) {}
            }
            gw.s.fR();
            return true;
        }
        if (string.startsWith("B\u1ea1n ch\u1ec9 c\u00f3 th\u1ec3 mua t\u1ed1i \u0111a") || string.startsWith("B\u1ea1n \u0111\u00e3 mua v\u1eadt ph\u1ea9m th\u00e0nh c\u00f4ng")) {
            gw.m.fR();
            return true;
        }
        if (string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 mua th\u00eam") || string.equals("H\u1ed3 c\u00e1 \u0111\u00e3 \u0111\u1ea7y")) {
            gw.n.fR();
            return true;
        }
        if (string.startsWith("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 b\u00e1n") && string.indexOf("B\u1ea1n c\u00f2n l\u1ea1i") != -1) {
            gw.o.fR();
            return true;
        }
        int n5 = n2 = gu.a.w() == 25 ? 1 : 0;
        if (cQ && n2 != 0) {
            if (gH.dn && string.startsWith("B\u1ea1n c\u1ea7n c\u00f3 \u0111i\u1ec3m luy\u1ec7n r\u1ed3ng \u0111\u1ec3 luy\u1ec7n r\u1ed3ng")) {
                gw.q.fR();
                return true;
            }
            if (string.equals("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 ho\u00e0n th\u00e0nh nhi\u1ec7m v\u1ee5 n\u00e0y")) {
                this.da = true;
                gr.gt();
                return true;
            }
            if (string.startsWith("Luy\u1ec7n r\u1ed3ng th\u00e0nh c\u00f4ng") || string.startsWith("Luy\u1ec7n r\u1ed3ng th\u1ea5t b\u1ea1i")) {
                this.cZ = string.startsWith("Luy\u1ec7n r\u1ed3ng th\u00e0nh c\u00f4ng");
                gr.gt();
                return true;
            }
        }
        if (cR && n2 != 0) {
            if (gH.dn && string.startsWith("Ch\u1ee9c n\u0103ng ch\u1ec9 d\u00e0nh cho n\u00f4ng tr\u1ea1i \u0111\u00e3 \u0111\u1ee7")) {
                gw.q.fR();
                return true;
            }
            if (string.startsWith("Ch\u00fac m\u1eebng b\u1ea1n \u0111\u00e3 giao th\u00e0nh c\u00f4ng \u0111\u01a1n h\u00e0ng") || string.startsWith("\u0111\u01a1n h\u00e0ng n\u00e0y \u0111\u00e3 giao xong")) {
                gr.gt();
                return true;
            }
            if (string.startsWith("B\u1ea1n kh\u00f4ng \u0111\u1ee7 nguy\u00ean li\u1ec7u")) {
                this.db = true;
                gr.gt();
                return true;
            }
        }
        if (string.indexOf("\u0111i\u1ec3m chuy\u00ean c\u1ea7n") == -1 && !string.startsWith("B\u1ea1n \u0111\u00e3 nh\u1eadn qu\u00e0 b\u00e1o danh") && string.indexOf("ho\u00e0n th\u00e0nh") == -1) {
            return super.boolean_b(string);
        }
        gr.gt();
        return true;
    }

    boolean Z() {
        if (this.aZ != null) {
            return true;
        }
        return false;
    }

    public static gr gr_a() {
        gr.dl();
        gr gr2 = new gr();
        fi.void_a(gr2);
        return gr2;
    }

    boolean d(int[] nArray) {
        int n2 = gw.q.H();
        gH.dn = true;
        gH.dR();
        gH.e(nArray);
        boolean bl2 = gw.q.b(n2, 10000L) && this.T() ? true : false;
        gH.dn = false;
        if (bl2) {
            this.eG();
        }
        return bl2;
    }

    static int b(String string, String string2) {
        int n2;
        if ((n2 = string.indexOf(string2)) < 0) {
            return -1;
        }
        try {
            return Integer.parseInt(string.substring(0, n2).trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    gt gt_a(gu gu2, int n2) {
        gt[] gtArray = gu2.gt_arr_a();
        for (int i2 = 0; i2 < gtArray.length; ++i2) {
            if (gtArray[i2].kQ != n2) continue;
            return gtArray[i2];
        }
        return null;
    }

    Hashtable java_util_Hashtable_a(gu gu2) {
        int n2;
        Hashtable<Integer, Boolean> hashtable = new Hashtable<Integer, Boolean>();
        for (int i2 = 0; i2 < this.aZ.size(); ++i2) {
            n2 = gu2.o((String)this.aZ.elementAt(i2));
            if (n2 == -1) continue;
            hashtable.put(n2, Boolean.TRUE);
        }
        Enumeration enumeration = this.t.keys();
        while (enumeration.hasMoreElements()) {
            n2 = gu2.o((String)enumeration.nextElement());
            if (n2 == -1) continue;
            hashtable.put(n2, Boolean.TRUE);
        }
        Enumeration enumeration2 = this.u.keys();
        while (enumeration2.hasMoreElements()) {
            int n3 = gu2.t((String)enumeration2.nextElement());
            short[] sArray = n3 == -1 ? null : gu2.a(n3);
            for (int i3 = 0; sArray != null && i3 < sArray.length; ++i3) {
                int n4 = gI.d(gu2, sArray[i3]);
                if (n4 == -1) continue;
                hashtable.put(n4, Boolean.TRUE);
            }
        }
        return hashtable;
    }

    public static String q(String string) {
        String string2 = "";
        if (string.length() > 0) {
            if (string.indexOf(59) != -1) {
                string = string.replace((char)59, (char)44);
            }
            int[] nArray = gr.int_arr_b(string);
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (nArray[i2] == -1) continue;
                int n2 = 0;
                for (int i3 = 0; i3 < i2; ++i3) {
                    if (nArray[i3] == -1 || nArray[i3] != nArray[i2]) continue;
                    n2 = 1;
                    break;
                }
                if (n2 != 0) continue;
                string2 = string2 + (string2.length() > 0 ? "," : "") + nArray[i2];
            }
        }
        return string2;
    }

    void E(gu gu2) {
        if (gu2.S() != gu2.y()) {
            this.bn(15);
            return;
        }
        if (this.jR == 0) {
            this.a = gu2.gt_arr_a();
            this.gs();
        }
        this.cX = false;
        while (this.jR < this.a.length) {
            int n2 = this.jR;
            this.jR = n2 + 1;
            gt gt2 = this.a[n2];
            if (gr.A(gt2.kR) && gt2.k >= 0 && gt2.f > gt2.k * 60) {
                this.ag(gt2.kQ, gt2.kR);
            }
            if (gt2.h <= 0 || !gr.B(gt2.kR)) continue;
            if (gr.c(gt2.kR, gt2.f, this.kp)) {
                this.ag(gt2.kQ, gt2.kR);
            }
            gu2.bt(gt2.kQ);
        }
        this.bn(15);
    }

    boolean boolean_a(gu gu2) {
        int n2;
        if ((n2 = gu2.w()) != 24 && n2 != 25) {
            long l2;
            if (gu2.F() && (l2 = System.currentTimeMillis() - this.F) < 2000L) {
                fU.f(2000L - l2);
            }
            fr.B("FARM \u0111i n\u00f4ng tr\u1ea1i t\u1eeb map ".concat(String.valueOf(n2)));
            if (gu2.Q()) {
                fU.f(3000L);
            }
            return true;
        }
        return false;
    }

    void F(gu gu2) {
        if (this.Q() != 0) {
            this.bn(22);
            return;
        }
        if (this.jO == 0) {
            this.jO = 1;
            gu2.gE();
            this.a(gw.s, 10000L);
            return;
        }
        if (this.jO == 1) {
            this.jO = 2;
            gu2.gF();
            this.a(gw.s, 10000L);
            return;
        }
        this.bn(22);
    }

    boolean boolean_b(gu gu2) {
        int n2;
        if ((n2 = this.int_c(gu2)) < 0 || !this.T()) {
            return false;
        }
        if (gH.I(n2)) {
            return true;
        }
        int n3 = gw.q.H();
        gH.dn = true;
        gH.dR();
        gu2.aU(n2);
        int n4 = gw.q.b(n3, 10000L) && this.T() ? 1 : 0;
        gH.dn = false;
        if (n4 != 0) {
            gH.hs();
            this.eG();
        }
        if (gH.s() > 0) {
            return true;
        }
        return false;
    }

    @Override
    protected void A(String string) {
        if (string.startsWith("N\u00f4ng tr\u1ea1i b\u1ea1n \u0111\u00e3 \u0111\u01b0\u1ee3c ch\u0103m s\u00f3c")) {
            gw.fA();
            if (this.Q() != 0 && !this.Z()) {
                this.cY = true;
                if (this.cT) {
                    fJ.eA();
                    fQ.d(16000L);
                    return;
                }
                fi.eL();
                fM.a("B\u1ea1n c\u00e0i \u0111\u1eb7t ch\u1ebf \u0111\u1ed9 Farm th\u01b0\u1eddng nh\u01b0ng L\u00e1i bu\u00f4n \u0111ang \u0111\u01b0\u1ee3c k\u00edch ho\u1ea1t c\u1ea7n ph\u1ea3i \u0111\u0103ng xu\u1ea5t \u0111\u1ec3 \u00e1p d\u1ee5ng!", new G("\u0110\u0103ng xu\u1ea5t", new fC()), fd.ah);
            }
        }
    }

    void bn(int n2) {
        if (fr.bX) {
            fr.B(gr.a(this.var_int_cU, System.currentTimeMillis() - this.aB, this.kx, this.aC, this.ky));
        }
        this.aB = System.currentTimeMillis();
        this.kx = 0;
        this.ky = 0;
        this.aC = 0L;
        fr.B("FARM b\u01b0\u1edbc " + (n2 >= 0 && n2 < af.length ? af[n2] : String.valueOf(n2)) + " (map " + gu.a.w() + ")");
        this.var_int_cU = n2;
        this.jR = 0;
        this.jO = 0;
        this.ko = 0;
        this.cX = false;
    }

    public static void ex() {
        var_boolean_bS = true;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(bR);
            dataOutputStream.writeUTF(f_fU);
            dataOutputStream.writeUTF(fV);
            dataOutputStream.writeInt(kk);
            dataOutputStream.writeByte(var_byte_bS);
            dataOutputStream.writeByte(bT);
            dataOutputStream.writeBoolean(cJ);
            dataOutputStream.writeBoolean(cK);
            dataOutputStream.writeUTF(fW);
            dataOutputStream.writeInt(kl);
            dataOutputStream.writeBoolean(cL);
            dataOutputStream.writeInt(km);
            dataOutputStream.writeInt(kn);
            dataOutputStream.writeBoolean(cM);
            dataOutputStream.writeBoolean(cN);
            dataOutputStream.writeBoolean(cO);
            dataOutputStream.writeBoolean(cP);
            dataOutputStream.writeBoolean(cQ);
            dataOutputStream.writeBoolean(cR);
            dataOutputStream.writeBoolean(cS);
            dataOutputStream.flush();
            fK.b("FarmSettings", byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {}
        gr.gp();
    }

    boolean b(int[] nArray, long l2) {
        int n2 = gw.s.H();
        gH.f(nArray);
        boolean bl2 = gw.s.b(n2, l2) && this.T() ? true : false;
        if (bl2) {
            this.eG();
        }
        return bl2;
    }

    public static long f() {
        gv[] gvArray = gu.a.gv_arr_a();
        long l2 = -1L;
        for (int i2 = 0; i2 < gvArray.length; ++i2) {
            long l3;
            gv gv2 = gvArray[i2];
            if (gv2.bh == -1 || gv2.bi >= 6 || gv2.k < 0 || (l3 = (long)gv2.k * 60L * 60L * 1000L - gv2.g * 1000L) <= 0L || l2 != -1L && l3 >= l2) continue;
            l2 = l3;
        }
        return l2;
    }

    void a(gu gu2, gv[] gvArray) {
        for (int i2 = this.aZ.size() - 1; i2 >= 0; --i2) {
            int n2;
            String string = (String)this.aZ.elementAt(i2);
            Integer n3 = (Integer)this.s.get(string);
            if (n3 == null) {
                this.aZ.removeElementAt(i2);
                continue;
            }
            int n4 = gu2.o(string);
            int n5 = 0;
            for (n2 = 0; n4 != -1 && n2 < gvArray.length; ++n2) {
                if (gvArray[n2].bh != n4 || gvArray[n2].bi >= 6) continue;
                ++n5;
            }
            n2 = n4 >= 0 && n4 < this.O.length && this.Q != null ? this.O[n4] - this.Q[n4] : 0;
            if (n2 < 0) {
                n2 = 0;
            }
            int n6 = gu2.w(n4);
            int n7 = n3 - n2 - (n6 > 0 ? n5 * n6 : 0);
            fr.B("FARM nhi\u1ec7m v\u1ee5 " + string + ": NPC c\u00f2n " + n3 + ", v\u1eeba thu " + n2 + ", \u0111ang m\u1ecdc " + n5 + " \u00f4 x " + n6 + " -> c\u00f2n thi\u1ebfu " + n7);
            if (n7 <= 0) {
                this.s.remove(string);
                this.aZ.removeElementAt(i2);
                continue;
            }
            this.s.put(string, n7);
        }
    }

    int R() {
        int n2 = 0;
        for (int i2 = 0; i2 < this.P.length; ++i2) {
            n2 += this.P[i2] + this.V[i2];
        }
        return n2;
    }

    void K(gu gu2) {
        int n2;
        if (this.jO == 0) {
            this.jO = 1;
            this.L(gu2);
            if (this.R() <= 0) {
                this.bn(20);
                return;
            }
            fU.f(1000L);
            gu2.gB();
            gu2.c(25, 15000L);
            if (gu2.w() != 25) {
                this.bn(20);
                return;
            }
        }
        for (n2 = 0; n2 < this.V.length; ++n2) {
            if (this.V[n2] <= 0) continue;
            int n3 = n2;
            this.V[n3] = this.V[n3] - 1;
            int n4 = n2 + 50;
            int n5 = gh.D(n4);
            fr.B("FARM nhi\u1ec7m v\u1ee5 v\u1eadt nu\u00f4i: mua lo\u00e0i " + n4 + " b\u1eb1ng " + (n5 == 2 ? "l\u01b0\u1ee3ng" : "xu") + ", c\u00f2n " + this.V[n2] + " con");
            fU.f(1000L);
            gu2.ak(n4, n5);
            this.a(gw.n, 5000L, 500L);
            return;
        }
        for (n2 = 0; n2 < this.P.length; ++n2) {
            if (this.P[n2] <= 0) continue;
            int n6 = n2;
            this.P[n6] = this.P[n6] - 1;
            int n7 = n2 + 50;
            int n8 = this.c(gu2, n7);
            if (n8 == 0) {
                return;
            }
            gu2.ak(n7, n8);
            this.a(gw.n, 5000L, 500L);
            return;
        }
        this.bn(20);
    }

    public static boolean a(gv gv2, int n2) {
        if (gv2.bh == -1 || gv2.bi >= 6 || gv2.k < 0) {
            return false;
        }
        if (n2 >= 3) {
            return false;
        }
        if (gv2.kS <= 0) {
            return false;
        }
        if (gv2.gP > gv2.k * 60 + 10) {
            return false;
        }
        if (gv2.kS <= 80 || gv2.k * 60 - 15 <= gv2.gP && gv2.kS < 95) {
            return true;
        }
        return false;
    }

    int Q() {
        if (this.var_boolean_cU) {
            return 1;
        }
        return bR;
    }

    void B(gu gu2) {
        int n2 = this.Q();
        if (this.jR == 0) {
            this.b = gu2.gv_arr_a();
            this.kq = 0;
        }
        if (n2 == 0 && this.jR > 0) {
            if (!this.cX) {
                this.bn(14);
                return;
            }
            if (this.kq >= 3) {
                fL.J("L\u1ed7i l\u00e1i bu\u00f4n h\u1ed7 tr\u1ee3!");
                this.bn(14);
                return;
            }
            this.kq += 1;
        }
        this.cX = false;
        while (this.jR < this.b.length) {
            int n3 = this.jR;
            gv gv2 = this.b[this.jR];
            this.jR += 1;
            if (!gr.b(gv2, n2)) continue;
            gu2.ai(n3, 100);
            this.a(n2 == 0 ? gw.t : gw.m, n2 == 0 ? 15000L : 2000L, n2 == 0 ? 0L : 500L);
            return;
        }
        this.bn(n2 == 0 ? 14 : 12);
    }

    @Override
    protected boolean t() {
        return true;
    }

    public static long a(boolean bl2, long l2) {
        return System.currentTimeMillis() + app.gr.a(app.gr.f(), l2);
    }

    static gt[] a(gt[] gtArray) {
        Vector<gt> vector = new Vector<gt>();
        for (int i2 = 0; i2 <= 3; ++i2) {
            for (int i3 = 0; i3 < gtArray.length; ++i3) {
                if (gr.F(gtArray[i3].kR) != i2) continue;
                vector.addElement(gtArray[i3]);
            }
        }
        gt[] objectArray = new gt[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    int int_c(gu gu2) {
        long l2 = System.currentTimeMillis() + aD;
        while (true) {
            int n2;
            if ((n2 = gu2.s("lai.buon")) >= 0) {
                fr.B("FARM l\u00e1i bu\u00f4n trong map " + gu2.w() + ": id " + n2 + " (id nh\u1edb theo t\u00ean: " + fO.h("lai.buon") + ")");
                return n2;
            }
            if (System.currentTimeMillis() >= l2 || !this.T()) {
                fr.B("FARM kh\u00f4ng th\u1ea5y l\u00e1i bu\u00f4n trong map " + gu2.w() + " sau " + aD / 1000L + " s, b\u1ecf vi\u1ec7c \u1edf l\u00e1i bu\u00f4n l\u01b0\u1ee3t n\u00e0y (id nh\u1edb theo t\u00ean: " + fO.h("lai.buon") + ")");
                return -1;
            }
            fU.f(200L);
        }
    }

    void q(gu gu2) {
        M = gr.c(fV);
        this.aY.removeAllElements();
        this.kr = -1;
        this.ks = -1;
        for (int i2 = 0; i2 < this.P.length; ++i2) {
            this.P[i2] = 0;
        }
        gr gr2 = this;
        gr2.bn(gr2.Q() == 0 ? 2 : 1);
    }

    boolean aa() {
        if (this.k == null) {
            return false;
        }
        if (this.k.H() != this.kw) {
            this.kx += 1;
            this.aC += System.currentTimeMillis() - this.aA;
            this.k = null;
            this.cX = false;
            gH.dn = false;
            this.eG();
            if (this.az > 0L) {
                fU.f(this.az);
            }
            return false;
        }
        if (System.currentTimeMillis() >= this.ay) {
            fr.B("FARM ch\u1edd g\u00f3i h\u1ebft gi\u1edd \u1edf b\u01b0\u1edbc " + this.var_int_cU + "/" + this.jO);
            this.ky += 1;
            this.aC += System.currentTimeMillis() - this.aA;
            this.k = null;
            this.cX = true;
            gH.dn = false;
            return false;
        }
        return true;
    }

    void h(gu gu2) {
        if (this.jO == 0) {
            int n2;
            if (this.Z() && this.Q == null) {
                this.Q = gr.int_arr_b(gu2);
            }
            this.b = gu2.gv_arr_a();
            this.N = new int[this.b.length];
            kJ = 0;
            int n3 = 0;
            for (n2 = 0; n2 < this.b.length; ++n2) {
                this.N[n2] = this.b[n2].bh;
            }
            for (n2 = 0; n2 < this.b.length; ++n2) {
                if (this.b[n2].bi != 5) continue;
                ++n3;
                kJ += 1;
                gu2.bs(n2);
            }
            if (n3 > 0) {
                this.jO = 1;
                this.a(gw.m, 10000L);
                return;
            }
            this.bn(10);
            return;
        }
        if (!this.cX) {
            gr.z(10000L);
        }
        this.bn(10);
    }

    @Override
    public String toString() {
        return "Auto farm";
    }

    boolean a(int[] nArray, long l2) {
        int n2 = gw.s.H();
        gH.e(nArray);
        boolean bl2 = gw.s.b(n2, l2) && this.T() ? true : false;
        if (bl2) {
            this.eG();
        }
        return bl2;
    }

    void e(gu gu2) {
        if (gu2.S() != gu2.y()) {
            this.bn(18);
            return;
        }
        if (this.jO == 0) {
            this.jO = 2;
            if (gu2.X() > 0) {
                gu2.gz();
                if (this.boolean_c(gu2)) {
                    fU.f(1500L);
                }
                if (gu2.Y() == 0) {
                    this.kK = gu2.X();
                    gu2.gA();
                    this.jO = 1;
                    this.a(gw.o, 15000L);
                    return;
                }
                gu2.fi();
                return;
            }
            if (!gr.f_fU.equals("") || this.Z() && !this.u.isEmpty()) {
                gu2.gz();
                if (this.boolean_c(gu2)) {
                    fU.f(1500L);
                }
                this.void_b(gu2, -1);
                gu2.fi();
                return;
            }
        } else {
            if (this.jO == 1) {
                this.jO = 2;
                if (!this.cX) {
                    this.void_b(gu2, this.kK);
                } else {
                    fL.J("L\u1ed7i ho\u00e0n th\u00e0nh m\u00f3n \u0103n!");
                }
                gu2.fi();
                return;
            }
            if (this.jO == 2) {
                this.jO = 3;
                if (gu2.W() > 0) {
                    gu2.gy();
                    this.a(gw.o, 5000L);
                    return;
                }
            } else {
                this.bn(18);
            }
        }
    }

    public static int E(int n2) {
        switch (n2) {
            case 50: 
            case 56: {
                return 117;
            }
            case 51: 
            case 52: 
            case 55: 
            case 58: 
            case 60: 
            case 61: {
                return 118;
            }
            case 53: {
                return 119;
            }
            case 54: 
            case 59: {
                return 116;
            }
        }
        return -1;
    }

    static boolean boolean_a(Hashtable hashtable, int n2) {
        Integer n3;
        if ((n3 = (Integer)hashtable.get(n2)) == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        if (n3.intValue() == calendar.get(5) || calendar.get(11) <= 5) {
            return true;
        }
        return false;
    }

    int[] int_arr_a(gu gu2) {
        int n2;
        int n3;
        boolean[] blArray = new boolean[50];
        Vector<Integer> vector = new Vector<Integer>();
        gv[] gvArray = gu2.gv_arr_a();
        for (n3 = 0; n3 < gvArray.length; ++n3) {
            n2 = gvArray[n3].bh;
            if (n2 < 0 || n2 >= 50 || blArray[n2]) continue;
            blArray[n2] = true;
            vector.addElement(n2);
        }
        for (n3 = 0; n3 < M.length; ++n3) {
            n2 = M[n3];
            if (n2 < 0 || n2 >= 50 || blArray[n2]) continue;
            blArray[n2] = true;
            vector.addElement(n2);
        }
        if (this.Z()) {
            int n4;
            Vector<Object> vector2 = new Vector<Object>();
            Enumeration enumeration = this.t.keys();
            while (enumeration.hasMoreElements()) {
                vector2.addElement(enumeration.nextElement());
            }
            for (int i2 = 0; i2 < this.aZ.size(); ++i2) {
                vector2.addElement(this.aZ.elementAt(i2));
            }
            int[] nArray = new int[vector2.size() + 1];
            for (int i3 = 0; i3 < vector2.size(); ++i3) {
                nArray[i3] = gu2.o((String)vector2.elementAt(i3));
            }
            nArray[vector2.size()] = gr.a(gu2, this.fX, gr.int_arr_b(gu2));
            Enumeration enumeration2 = gI.java_util_Hashtable_a(gu2, this.u).keys();
            while (enumeration2.hasMoreElements()) {
                n4 = (Integer)enumeration2.nextElement();
                if (n4 < 0 || n4 >= 50 || blArray[n4]) continue;
                blArray[n4] = true;
                vector.addElement(n4);
            }
            for (n4 = 0; n4 < nArray.length; ++n4) {
                int n5 = nArray[n4];
                if (n5 < 0 || n5 >= 50 || blArray[n5]) continue;
                blArray[n5] = true;
                vector.addElement(n5);
            }
        }
        int[] nArray = new int[vector.size()];
        for (int i4 = 0; i4 < nArray.length; ++i4) {
            nArray[i4] = (Integer)vector.elementAt(i4);
        }
        return nArray;
    }

    public static String[] a(String string, String string2) {
        Vector<String> vector = new Vector<String>();
        int n2 = 0;
        while (true) {
            int n3;
            if ((n3 = string.indexOf(string2, n2)) < 0) {
                vector.addElement(string.substring(n2));
                String[] objectArray = new String[vector.size()];
                vector.copyInto(objectArray);
                return objectArray;
            }
            vector.addElement(string.substring(n2, n3));
            n2 = n3 + string2.length();
        }
    }

    public static boolean B(int n2) {
        if (n2 == 50 || n2 == 51 || n2 == 55 || n2 == 56 || n2 == 60) {
            return true;
        }
        return false;
    }

    boolean boolean_b(gu gu2, int n2) {
        int n3;
        if ((n3 = gr.a(gu2.gy_arr_a(), n2)) >= 99 || !gu2.C(n2)) {
            return false;
        }
        int n4 = 99 - n3;
        int n5 = gu2.H(n2);
        if (n5 > 0) {
            if (gu2.K() >= n5 * n4) {
                gu2.p(n2, n4, 1);
                return true;
            }
            return false;
        }
        int n6 = gu2.I(n2);
        if (n6 > 0 && (gu2.T() >= n6 * n4 || gu2.M() >= n6 * n4)) {
            gu2.p(n2, n4, 2);
            return true;
        }
        return false;
    }

    void a(gt gt2, String string) {
        Integer n2;
        if (!this.aY.contains(n2 = Integer.valueOf(gt2.kQ))) {
            this.aY.addElement(n2);
            fr.B("FARM nhi\u1ec7m v\u1ee5 v\u1eadt nu\u00f4i: b\u00e1n con " + gt2.kQ + " (lo\u00e0i " + gt2.kR + ") v\u00ec " + string);
        }
    }

    void void_a(Hashtable hashtable) {
        Enumeration enumeration = hashtable.keys();
        while (enumeration.hasMoreElements()) {
            Integer n2 = (Integer)enumeration.nextElement();
            int n3 = n2 - 50;
            if (n3 < 0 || n3 >= this.V.length) continue;
            int n4 = n3;
            this.V[n4] = this.V[n4] + (Integer)hashtable.get(n2);
        }
    }

    void gs() {
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            int n4 = this.a[i2].kR;
            if (n4 == 54 || n4 == 59) {
                ++n3;
                continue;
            }
            n2 += gr.G(n4);
        }
        this.kr = n2;
        this.ks = n3;
    }

    static void gt() {
        gw.s.fR();
        gw.t.fR();
    }

    public static boolean c(int n2, int n3, int n4) {
        switch (n2) {
            case 50: 
            case 56: {
                if (10080 - n3 < n4 + 360) {
                    return true;
                }
                return false;
            }
            case 51: {
                if (43200 - n3 < n4 + 360) {
                    return true;
                }
                return false;
            }
            case 55: {
                if (14400 - n3 < n4 + 720) {
                    return true;
                }
                return false;
            }
            case 60: {
                if (14400 - n3 < n4 + 240) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static int a(gu gu2, String string, int[] nArray) {
        int n2 = -1;
        String[] stringArray = string == null ? new String[0] : ff.java_lang_String_arr_a(string.replace((char)59, (char)44), ",");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n3;
            String string2 = stringArray[i2].trim();
            if (string2.length() == 0) continue;
            try {
                n3 = Integer.parseInt(string2);
            }
            catch (Exception exception) {
                int n4 = n3 = gu2 == null ? -1 : gu2.o(string2);
            }
            if (n3 < 0) continue;
            if (n2 == -1) {
                n2 = n3;
            }
            if (n3 < nArray.length && nArray[n3] >= 30000) continue;
            return n3;
        }
        if (n2 == -1) {
            return 0;
        }
        return n2;
    }

    void ag(int n2, int n3) {
        this.aY.addElement(n2);
        int n4 = n3 - 50;
        if (n4 >= 0 && n4 < this.P.length) {
            int n5 = n4;
            this.P[n5] = this.P[n5] + 1;
        }
    }

    void p(gu gu2) {
        if (this.cY && this.var_int_cU >= 7 && this.var_int_cU <= 14) {
            this.bn(20);
        }
        switch (this.var_int_cU) {
            case 0: {
                this.q(gu2);
                return;
            }
            case 1: {
                this.t(gu2);
                return;
            }
            case 2: {
                this.r(gu2);
                return;
            }
            case 3: {
                this.w(gu2);
                return;
            }
            case 4: {
                this.x(gu2);
                return;
            }
            case 5: {
                this.y(gu2);
                return;
            }
            case 6: {
                this.g(gu2);
                return;
            }
            case 7: {
                this.z(gu2);
                return;
            }
            case 8: {
                this.A(gu2);
                return;
            }
            case 9: {
                this.h(gu2);
                return;
            }
            case 10: {
                this.j(gu2);
                return;
            }
            case 11: {
                this.B(gu2);
                return;
            }
            case 12: {
                this.C(gu2);
                return;
            }
            case 13: {
                this.D(gu2);
                return;
            }
            case 14: {
                this.E(gu2);
                return;
            }
            case 15: {
                this.F(gu2);
                return;
            }
            case 16: {
                this.H(gu2);
                return;
            }
            case 17: {
                this.m(gu2);
                return;
            }
            case 18: {
                this.J(gu2);
                return;
            }
            case 19: {
                this.K(gu2);
                return;
            }
            case 21: {
                this.s(gu2);
                return;
            }
            case 22: {
                this.e(gu2);
                return;
            }
        }
        this.M(gu2);
    }

    /*
     * Opcode count of 16471 triggered aggressive code reduction.  Override with --aggressivesizethreshold.
     */
    void a(gu gu2, boolean bl2) {
        while (cP && this.kI >= 0 && !gr.boolean_a(r, gu2.y()) && this.T()) {
            int n2 = bl2 ? 1 : 0;
            if (n2 != 0) {
                fL.J("Nhi\u1ec7m v\u1ee5 \u1ea5p tr\u1ee9ng r\u1ed3ng");
            }
            if (!this.boolean_b(gu2)) {
                return;
            }
            int[] nArray = this.d("R\u1ed3ng Ng\u0169 H\u00e0nh");
            if (nArray == null) {
                return;
            }
            fU.f(100L);
            if (!this.d(nArray) || (nArray = this.d("Ch\u1ee9c n\u0103ng \u1ea5p r\u1ed3ng")) == null) {
                return;
            }
            fU.f(100L);
            if (!this.d(nArray)) {
                return;
            }
            nArray = this.d("Nh\u1eadn \u0111i\u1ec3m \u1ea5p tr\u1ee9ng");
            if (nArray != null) {
                gH.dR();
                if (this.a(nArray, 10000L)) {
                    gr.b(r, gu2.y());
                }
                return;
            }
            if (n2 == 0) {
                gH.dR();
                return;
            }
            nArray = this.d("L\u00e0m nhi\u1ec7m v\u1ee5 \u1ea5p tr\u1ee9ng");
            gH.dR();
            if (nArray == null) {
                gr.void_a(r, gu2.y());
                return;
            }
            fU.f(100L);
            if (!this.d(nArray)) {
                return;
            }
            int n3 = 0;
            int[][] nArray2 = this.int_arr_arr_a();
            for (int i2 = 0; i2 < nArray2.length; ++i2) {
                if (this.a(nArray2[i2], 7000L)) continue;
                ++n3;
            }
            if (n3 != 0) {
                return;
            }
            n2 = 0;
        }
    }

    public static boolean A(int n2) {
        if (n2 == 52 || n2 == 54 || n2 == 58 || n2 == 59 || n2 == 61) {
            return true;
        }
        return false;
    }

    boolean a(gu gu2, gy[] gyArray, int n2) {
        int n3;
        if ((n3 = gr.a(gyArray, n2)) >= 99 || !gu2.D(n2)) {
            return false;
        }
        int n4 = 99 - n3;
        int n5 = gu2.L(n2);
        if (n5 > 0) {
            if (gu2.K() >= n5 * n4) {
                gu2.p(n2, n4, 1);
                return true;
            }
            return false;
        }
        int n6 = gu2.M(n2);
        if (!(n6 <= 0 || cS || gu2.T() < n6 * n4 && gu2.M() < n6 * n4)) {
            gu2.p(n2, n4, 2);
            return true;
        }
        return false;
    }

    static String a(int n2, long l2, int n3, long l3, int n4) {
        String string = n2 >= 0 && n2 < af.length ? af[n2] : String.valueOf(n2);
        return "FARM \u0111o " + string + ": " + l2 + " ms, ch\u1edd g\u00f3i " + n3 + " l\u1ea7n + h\u1ebft gi\u1edd " + n4 + " l\u1ea7n = " + l3 + " ms";
    }

    public static gr a(boolean bl2) {
        gr.dl();
        gr gr2 = new gr();
        new gr().cT = true;
        gr2.var_boolean_cU = bl2;
        return gr2;
    }

    static void z(long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (System.currentTimeMillis() < l3) {
            if (kJ <= 0) {
                fU.f(500L);
                return;
            }
            fU.f(50L);
        }
    }

    public static boolean b(gv gv2, int n2) {
        if (gv2.bh == -1 || gv2.bi >= 5) {
            return false;
        }
        if (n2 == 0 || gv2.kT != 37 && gv2.kT != 123) {
            return true;
        }
        return false;
    }

    int int_a(gu gu2) {
        int n2 = gr.a(gu2, this.fX, this.O);
        String string = "FARM nhi\u1ec7m v\u1ee5 c\u00e2y d\u1ef1 ph\u00f2ng \"" + this.fX + "\" -> id " + n2 + (n2 >= 0 && n2 < this.O.length ? " (n\u00f4ng s\u1ea3n " + this.O[n2] + ")" : "");
        if (!string.equals(this.fY)) {
            this.fY = string;
            fr.B(string);
        }
        return n2;
    }

    static int F(int n2) {
        if (n2 == 51 || n2 == 60) {
            return -1;
        }
        if (n2 == 50) {
            return 0;
        }
        if (n2 == 56) {
            return 1;
        }
        if (n2 == 55) {
            return 3;
        }
        return 2;
    }

    void void_a(gu gu2, int n2) {
        this.ba.removeAllElements();
        this.kz = 0;
        fr.B("FARM nhi\u1ec7m v\u1ee5 b\u1ea3ng thu " + this.s + " th\u1ee9 t\u1ef1 " + this.aZ + " | b\u1ea3ng tr\u1ed3ng " + this.t + " | m\u00f3n " + this.u);
        if (this.t.isEmpty()) {
            Hashtable hashtable = gI.java_util_Hashtable_a(gu2, this.u);
            if (!this.aZ.isEmpty() || !hashtable.isEmpty()) {
                this.ba = gI.a(gu2, this.b, hashtable, this.aZ, this.s, this.int_a(gu2));
                this.kz = gI.ll;
                fr.B("FARM nhi\u1ec7m v\u1ee5 chia " + this.kz + " \u00f4 cho c\u00e2y nhi\u1ec7m v\u1ee5 / " + n2 + " \u00f4");
            }
            return;
        }
        Enumeration enumeration = this.t.keys();
        while (enumeration.hasMoreElements() && this.ba.size() < n2) {
            String string = (String)enumeration.nextElement();
            int n3 = gu2.o(string);
            int n4 = (Integer)this.t.get(string);
            fr.B("FARM nhi\u1ec7m v\u1ee5 tr\u1ed3ng " + string + " -> id " + n3 + " c\u00f2n " + n4);
            for (int i2 = 0; n3 != -1 && i2 < n4 && this.ba.size() < n2; ++i2) {
                this.ba.addElement(n3);
            }
        }
        int n5 = this.int_a(gu2);
        while (this.ba.size() < n2) {
            this.ba.addElement(n5);
        }
    }

    void t(gu gu2) {
        if (gu2.w() == 25) {
            gH.hr();
            this.kI = this.int_c(gu2);
            this.u(gu2);
            this.a(gu2, true);
            this.b(gu2, true);
            this.v(gu2);
            gH.dn = false;
            gH.dR();
            this.eG();
        }
        gr gr2 = this;
        gr2.bn(gr2.Q() == 0 ? 3 : 4);
    }

    void J(gu gu2) {
        this.I(gu2);
        this.cX = false;
        if (this.jR < this.aY.size()) {
            int n2 = this.jR;
            this.jR = n2 + 1;
            int n3 = (Integer)this.aY.elementAt(n2);
            gu2.bu(n3);
            fL.J("Bye bye T.T");
            this.a(gw.n, 15000L, 500L);
            return;
        }
        this.aY.removeAllElements();
        this.bn(17);
    }

    static Hashtable java_util_Hashtable_a(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumeration = hashtable.keys();
        while (enumeration.hasMoreElements()) {
            Object k2 = enumeration.nextElement();
            hashtable2.put(k2, hashtable.get(k2));
        }
        return hashtable2;
    }

    void g(gu gu2) {
        gy[] gyArray;
        if ((gyArray = gu2.gy_arr_d()) == null) {
            this.bn(7);
            return;
        }
        int[] nArray = this.int_arr_a(gu2);
        if (this.jR >= nArray.length) {
            this.bn(7);
            return;
        }
        int n2 = this.jR;
        this.jR = n2 + 1;
        int n3 = nArray[n2];
        if (this.a(gu2, gyArray, n3)) {
            this.a(gw.m, 5000L, 500L);
        }
    }

    public static gr a(Hashtable hashtable, Vector vector, Hashtable hashtable2, String string, Hashtable hashtable3) {
        gr gr2 = gr.a(hashtable, vector, hashtable2, string);
        gr.a(hashtable, vector, hashtable2, string).u = hashtable3 == null ? new Hashtable() : gr.java_util_Hashtable_a(hashtable3);
        return gr2;
    }

    public static boolean b(gu gu2, gy gy2, boolean bl2, int n2) {
        if (gy2.l <= 0 || gy2.l < kl) {
            return false;
        }
        if (n2 != -1 && n2 != gy2.fq) {
            return false;
        }
        if (bl2) {
            if (gy2.fq >= 50 || gu2.D(gy2.fq)) {
                return true;
            }
            return false;
        }
        return gu2.C(gy2.fq);
    }

    public void a(Hashtable hashtable, Hashtable hashtable2) {
        this.v = hashtable == null ? new Hashtable() : gr.java_util_Hashtable_a(hashtable);
        this.w = hashtable2 == null ? new Hashtable() : gr.java_util_Hashtable_a(hashtable2);
    }

    public static void gr() {
        if (kJ > 0) {
            kJ -= 1;
        }
    }

    @Override
    protected void eB() {
        gu gu2;
        if ((gu2 = gu.a).boolean_V()) {
            if (this.aa()) {
                if (this.a(180000L)) {
                    this.k = null;
                    gr.eH();
                    return;
                }
            } else {
                if (this.cW) {
                    if (fv.a.E()) {
                        this.eG();
                        return;
                    }
                    this.cW = false;
                    return;
                }
                if (this.a(180000L)) {
                    fr.B("FARM 3 ph\u00fat kh\u00f4ng ti\u1ebfn tri\u1ec3n \u1edf b\u01b0\u1edbc " + this.var_int_cU);
                    gr.eH();
                    return;
                }
                if (!this.boolean_a(gu2)) {
                    this.gq();
                    this.p(gu2);
                }
            }
        }
    }

    public static int[] int_arr_b(String string) {
        if (string == null || string.trim().length() == 0) {
            return new int[0];
        }
        if (string.indexOf(59) != -1) {
            string = string.replace((char)59, (char)44);
        }
        String[] stringArray = gr.a(string, ",");
        int[] nArray = new int[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            try {
                nArray[i2] = Integer.parseInt(stringArray[i2].trim());
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nArray[i2] = -1;
            }
        }
        return nArray;
    }

    static void void_a(Hashtable hashtable, int n2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        hashtable.put(n2, new Integer(calendar.get(11) > 5 ? calendar.get(5) : calendar.get(5) - 1));
    }

    @Override
    protected boolean a(int n2, byte by2, String string) {
        if (this.var_int_cU == 17 && this.kL == 1) {
            gw.r.fR();
            return true;
        }
        this.cW = true;
        return false;
    }

    void r(gu gu2) {
        if (gu2.w() == 24) {
            fL.J("H\u00e3y ch\u1edd \u0111\u1ebfn khi farm xong");
            this.bn(21);
            return;
        }
        this.bn(1);
    }

    boolean boolean_c(gu gu2) {
        long l2 = System.currentTimeMillis() + 30000L;
        while (!gu2.G()) {
            if (System.currentTimeMillis() >= l2 || fi.b() != this) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    void I(gu gu2) {
        if (this.Z() && !this.dc) {
            this.dc = true;
            if (!(gu2.S() != gu2.y() || this.v.isEmpty() && this.w.isEmpty())) {
                int n2;
                gt[] gtArray = gu2.gt_arr_a();
                fr.B("FARM nhi\u1ec7m v\u1ee5 v\u1eadt nu\u00f4i: b\u1ea3ng mua " + this.v + " | b\u1ea3ng cho \u0103n " + this.w + " | \u0111ang nu\u00f4i " + gtArray.length + " con");
                if (!this.v.isEmpty()) {
                    int n3;
                    int n4;
                    int n5 = gu2.O() + 10;
                    n2 = gu2.P() + 2;
                    for (n4 = 0; n4 < gtArray.length; ++n4) {
                        if (gu2.x(gtArray[n4].kR) == 4) {
                            --n2;
                            continue;
                        }
                        n5 -= gr.G(gtArray[n4].kR);
                    }
                    n4 = 0;
                    int n6 = 0;
                    Enumeration enumeration = this.v.keys();
                    while (enumeration.hasMoreElements()) {
                        Integer n7 = (Integer)enumeration.nextElement();
                        n3 = (Integer)this.v.get(n7);
                        if (gu2.x(n7) == 4) {
                            n6 += n3;
                            continue;
                        }
                        n4 += gr.G(n7) * n3;
                    }
                    int n8 = Math.max(0, n4 - n5);
                    n3 = Math.max(0, n6 - n2);
                    fr.B("FARM nhi\u1ec7m v\u1ee5 v\u1eadt nu\u00f4i: chu\u1ed3ng tr\u1ed1ng " + n5 + " c\u1ea7n " + n4 + ", ao tr\u1ed1ng " + n2 + " c\u1ea7n " + n6);
                    gt[] gtArray2 = gr.a(gtArray);
                    for (int i2 = 0; i2 < gtArray2.length && (n8 > 0 || n3 > 0); ++i2) {
                        if (gu2.x(gtArray2[i2].kR) == 4) {
                            if (n3 <= 0) continue;
                            this.a(gtArray2[i2], "ao thi\u1ebfu ch\u1ed7 cho v\u1eadt nu\u00f4i nhi\u1ec7m v\u1ee5");
                            --n3;
                            continue;
                        }
                        if (n8 <= 0) continue;
                        this.a(gtArray2[i2], "chu\u1ed3ng thi\u1ebfu ch\u1ed7 cho v\u1eadt nu\u00f4i nhi\u1ec7m v\u1ee5");
                        n8 -= gr.G(gtArray2[i2].kR);
                    }
                    if (n8 > 0 || n3 > 0) {
                        fr.B("FARM nhi\u1ec7m v\u1ee5 v\u1eadt nu\u00f4i: v\u1eabn thi\u1ebfu ch\u1ed7 (chu\u1ed3ng " + n8 + ", ao " + n3 + ") v\u00ec kh\u00f4ng b\u00e1n b\u00f2/d\u00ea, v\u1eabn th\u1eed mua");
                    }
                    gr gr2 = this;
                    gr2.void_a(gr2.v);
                }
                if (!this.w.isEmpty()) {
                    gt[] gtArray3 = gr.a(gtArray);
                    for (n2 = 0; n2 < gtArray3.length; ++n2) {
                        if (this.w.containsKey(new Integer(gtArray3[n2].kR))) continue;
                        this.a(gtArray3[n2], "kh\u00e1c lo\u00e0i nhi\u1ec7m v\u1ee5 c\u1ea7n thu s\u1ea3n ph\u1ea9m");
                    }
                    gr gr3 = this;
                    gr3.void_a(gr3.w);
                }
            }
        }
    }

    void s(gu gu2) {
        if (!this.cV) {
            this.bn(9);
            return;
        }
        if (this.jO == 0) {
            this.jO = 1;
            gu2.n(27, 0, 0);
            this.a(gw.s, 10000L);
            return;
        }
        if (this.jO <= R.length) {
            gH.r(43, 1, R[this.jO - 1]);
            this.jO += 1;
            this.a(gw.s, 5000L);
            return;
        }
        this.bn(9);
    }

    void m(gu gu2) {
        if (gu2.S() != gu2.y() || kn <= 0 || y.length == 0) {
            this.bn(16);
            return;
        }
        if (this.kL == 1) {
            this.kL = 0;
            if (!this.cX) {
                int n2 = kn > this.kN ? this.kN : kn;
                gu2.b(28, (byte)0, String.valueOf(n2));
                this.kL = 2;
                this.a(gw.o, 5000L, 500L);
                return;
            }
        }
        this.kL = 0;
        this.kM = -1;
        while (this.jT < y.length) {
            gy[] gyArray;
            gy[] gyArray2 = gyArray = this.jO == 0 ? gu2.b() : gu2.c();
            while (this.jR < gyArray.length) {
                int n3 = this.jR;
                this.jR = n3 + 1;
                gy gy2 = gyArray[n3];
                if (!this.a(gu2, gy2, this.jO == 0, y[this.jT])) continue;
                this.kM = gy2.fq;
                this.kN = gy2.l;
                this.kL = 1;
                gu2.bq(gy2.fq);
                this.a(gw.r, 15000L, 500L);
                return;
            }
            this.jR = 0;
            if (this.jO == 0) {
                this.jO = 1;
                continue;
            }
            this.jO = 0;
            this.jT += 1;
        }
        this.jT = 0;
        this.bn(16);
    }

    void H(gu gu2) {
        if (cL && gu2.U() >= 0 && gu2.U() < km && gu2.U() < 50 && gu2.int_V() <= 0) {
            if (this.jO == 0) {
                this.jO = 1;
                this.kv = 0;
                gu2.gG();
                this.a(gw.s, 15000L);
                return;
            }
            if (this.jO == 1) {
                this.jO = 2;
                if (this.kv > 0 && gu2.K() > this.kv + 10000) {
                    gu2.gH();
                    this.a(gw.s, 15000L, 1000L);
                    return;
                }
            }
        }
        this.bn(19);
    }

    public static int[] c(String string) {
        int[] nArray = gr.int_arr_b(string);
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] < 0 || nArray[i2] >= 50) continue;
            ++n2;
        }
        int[] nArray2 = new int[n2];
        n2 = 0;
        for (int i3 = 0; i3 < nArray.length; ++i3) {
            if (nArray[i3] < 0 || nArray[i3] >= 50) continue;
            nArray2[n2++] = nArray[i3];
        }
        return nArray2;
    }

    public static void gp() {
        M = gr.c(fV);
        y = gr.a(fW);
    }

    void D(gu gu2) {
        if (this.jR == 0) {
            this.a = gu2.gt_arr_a();
        }
        this.cX = false;
        while (this.jR < this.a.length) {
            gt gt2 = this.a[this.jR];
            if (this.jO == 0) {
                this.jO = 1;
                int n2 = gr.E(gt2.kR);
                if (gt2.b && n2 != -1) {
                    gu2.aj(gt2.kQ, n2);
                    fL.J("No b\u1ee5ng");
                    this.a(gw.n, 5000L, 500L);
                    return;
                }
            }
            if (this.jO == 1) {
                this.jO = 2;
                if (gt2.di) {
                    gu2.aj(gt2.kQ, 121);
                    fL.J("kh\u1ecfi ti\u00eau ch\u1ea3y");
                    this.a(gw.n, 15000L, 500L);
                    return;
                }
            }
            if (this.jO == 2) {
                this.jO = 3;
                if (gt2.dj) {
                    gu2.aj(gt2.kQ, 120);
                    fL.J("kh\u1ecfi c\u00fam");
                    this.a(gw.n, 15000L, 500L);
                    return;
                }
            }
            this.jO = 0;
            this.jR += 1;
        }
        this.bn(14);
    }

    void a(fU fU2, long l2) {
        this.a(fU2, l2, 0L);
    }

    public static int[] int_arr_b(gu gu2) {
        int[] nArray = new int[50];
        gy[] gyArray = gu2.b();
        gy[] gyArray2 = gu2.c();
        for (int i2 = 0; i2 < 50; ++i2) {
            if (!gu2.D(i2)) continue;
            nArray[i2] = gu2.E(i2) ? gr.a(gyArray2, gu2.K(i2)) : gr.a(gyArray, i2);
        }
        return nArray;
    }

    public static short[] a(String string) {
        if (string == null || string.equals("")) {
            return new short[0];
        }
        if (string.equals("-1")) {
            short[] sArray = new short[1];
            sArray[0] = -1;
            return sArray;
        }
        String[] stringArray = gr.a(string, ",");
        short[] sArray = new short[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            try {
                sArray[i2] = Short.parseShort(stringArray[i2].trim());
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                sArray[i2] = -2;
            }
        }
        return sArray;
    }

    @Override
    protected void eC() {
        gH.dn = false;
    }

    void L(gu gu2) {
        int n2;
        if (this.kr < 0) {
            this.a = gu2.gt_arr_a();
            this.gs();
        }
        int n3 = this.kr;
        int n4 = this.ks;
        if (this.ku > 0 && n3 < this.ku) {
            n2 = this.ku - n3;
            if (bT == 0) {
                int n5 = 0;
                this.P[n5] = this.P[n5] + n2;
            } else if (bT == 1) {
                int n6 = 6;
                this.P[n6] = this.P[n6] + n2;
            } else if (bT == 2 && n2 >= 2) {
                int n7 = 2;
                this.P[n7] = this.P[n7] + n2 / 2;
            }
        }
        if (this.kt > 0 && n4 < this.kt) {
            n2 = this.kt - n4;
            if (var_byte_bS == 0) {
                int n8 = 4;
                this.P[n8] = this.P[n8] + n2;
                return;
            }
            if (var_byte_bS == 1) {
                int n9 = 9;
                this.P[n9] = this.P[n9] + n2;
            }
        }
    }

    public static gr b() {
        return app.gr.a(false);
    }

    static void e(fh fh2) {
        if (fh2 instanceof hl) {
            gr.e(fh2.fh_a());
            return;
        }
        if (fh2 instanceof hk) {
            ((hk)fh2).iA();
            return;
        }
        if (fh2 instanceof gK) {
            gK gK2 = (gK)fh2;
            ((gK)fh2).ap = gr.a(gK.dt, gK2.aH);
            return;
        }
        if (fh2 instanceof ha) {
            ha ha2 = (ha)fh2;
            ((ha)fh2).aO = gr.a(ha.dt, ha2.aP);
            return;
        }
        if (fh2 instanceof hN) {
            hN.fW();
            return;
        }
        if (fh2 instanceof gP) {
            gP gP2 = (gP)fh2;
            ((gP)fh2).ap = gr.a(gP.dx, gP2.aL);
        }
    }

    void gq() {
        this.kF = gw.n.H();
        this.kG = gw.o.H();
        this.kH = gw.p.H();
        this.kA = gw.m.H();
        this.kB = gw.q.H();
        this.kC = gw.r.H();
        this.kD = gw.s.H();
        this.kE = gw.t.H();
    }

    void C(gu gu2) {
        if (this.jR == 0) {
            this.a = gu2.gt_arr_a();
        }
        if (this.cX) {
            this.cX = false;
            this.ko = 0;
            this.jO += 1;
            if (this.jO < 3 && gr.a(gu2.gy_arr_a(), 122) <= 0 && this.boolean_b(gu2, 122)) {
                this.a(gw.m, 5000L, 500L);
                return;
            }
            this.jR += 1;
        }
        while (this.jR < this.a.length) {
            gt gt2;
            gt gt3 = this.a[this.jR];
            if (gr.a(gt3) && this.ko < 10 && (gt2 = this.gt_a(gu2, gt3.kQ)) != null && gt2.g < 100) {
                this.ko += 1;
                gu2.aj(gt3.kQ, 122);
                this.a(gw.n, 15000L, 500L);
                return;
            }
            this.jR += 1;
            this.ko = 0;
        }
        this.bn(13);
    }

    int[][] int_arr_arr_a() {
        Vector<int[]> vector = new Vector<int[]>();
        for (int i2 = 0; i2 < gH.s(); ++i2) {
            if (gH.m(i2).toLowerCase().trim().endsWith("xong")) continue;
            vector.addElement(gH.b(i2));
        }
        int[][] nArrayArray = new int[vector.size()][];
        vector.copyInto((Object[])nArrayArray);
        return nArrayArray;
    }

    static int int_b(gu gu2, int n2) {
        int n3;
        int n4;
        if ((n4 = (n3 = gu2.Q(n2)) < 0 ? -1 : (n3 < 50 ? (gu2.D(n3) && gu2.E(n3) ? gr.b(gu2.c(), gu2.K(n3)) : gr.b(gu2.b(), n3)) : (n3 < 100 ? gr.b(gu2.b(), n3) : gr.b(gu2.c(), n3)))) < 0) {
            return 0;
        }
        return n4;
    }

    int int_b(gu gu2) {
        if (!this.ba.isEmpty()) {
            Integer n2 = (Integer)this.ba.elementAt(0);
            this.ba.removeElementAt(0);
            return n2;
        }
        for (int i2 = 0; i2 < this.aZ.size(); ++i2) {
            String string = (String)this.aZ.elementAt(i2);
            Integer n3 = (Integer)this.s.get(string);
            if (n3 == null || n3 <= 0) continue;
            int n4 = gu2.o(string);
            fr.B("FARM nhi\u1ec7m v\u1ee5 thu " + string + " -> id " + n4 + " c\u00f2n " + n3);
            if (n4 == -1) continue;
            return n4;
        }
        return this.int_a(gu2);
    }

    String[] e() {
        String[] stringArray = new String[gH.s()];
        int n2 = 0;
        while (n2 < stringArray.length) {
            int n3 = n2++;
            stringArray[n3] = gH.m(n3);
        }
        return stringArray;
    }

    @Override
    public void eE() {
        super.eE();
        gH.dn = true;
        this.var_int_cU = 0;
        this.jR = 0;
        this.jO = 0;
    }

    static void b(Hashtable hashtable, int n2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));
        hashtable.put(n2, new Integer(calendar.get(5)));
    }

    public static boolean a(gt gt2) {
        if (gt2.k < 0) {
            return false;
        }
        if (gt2.g <= 85 || gt2.f >= gt2.k * 60 - 30 && gt2.g < 95) {
            return true;
        }
        return false;
    }

    static int b(gy[] gyArray, int n2) {
        if (gyArray != null) {
            for (int i2 = 0; i2 < gyArray.length; ++i2) {
                if (gyArray[i2] == null || gyArray[i2].fq != n2) continue;
                return gyArray[i2].l;
            }
        }
        return -1;
    }

    public static short[] short_arr_a() {
        return y;
    }

    void M(gu gu2) {
        fr.B("FARM k\u1ebft th\u00fac, connected=" + gu2.boolean_V() + " g\u1ecdi b\u1edfi auto kh\u00e1c=" + this.cT);
        if (gu2.boolean_V()) {
            gH.dn = false;
            if (gu2.S() == gu2.y()) {
                app.fV.fW();
            }
            if (gu2.S() == gu2.y() && gs.d(gu2)) {
                fU.f(1000L);
                fi.eJ();
                if (this.cT) {
                    gr.e(fi.b());
                }
                fi.b(new gs());
                return;
            }
            if (this.cT) {
                fi.eJ();
                gr.e(fi.b());
                return;
            }
            fi.eL();
            fL.K("\u0110\u00e3 ch\u0103m s\u00f3c xong!");
            fL.J("\u0110\u00e3 xong vi\u1ec7c");
        }
    }

    boolean a(gu gu2, gy gy2, boolean bl2, int n2) {
        return gr.b(gu2, gy2, bl2, n2);
    }

    void y(gu gu2) {
        if (this.jR >= S.length) {
            this.bn(6);
            return;
        }
        int n2 = this.jR;
        this.jR = n2 + 1;
        int n3 = S[n2];
        if (this.boolean_b(gu2, n3)) {
            this.a(gw.m, 5000L, 500L);
        }
    }

    public static int a(int n2, int[] nArray, int[] nArray2, int n3) {
        if (n2 >= 50) {
            return n2;
        }
        if (n2 >= 0) {
            if (nArray2.length == 0 || nArray[n2] < n3) {
                return n2;
            }
            for (int i2 = 0; i2 < nArray2.length; ++i2) {
                int n4 = nArray2[i2];
                if (n4 < 0 || n4 == n2 || nArray[n4] >= n3) continue;
                return n4;
            }
            return n2;
        }
        if (nArray2.length == 0) {
            return n2;
        }
        int n5 = -1;
        for (int i3 = 0; i3 < nArray2.length; ++i3) {
            int n6 = nArray2[i3];
            if (n6 < 0) continue;
            if (n5 == -1) {
                n5 = n6;
            }
            if (nArray[n6] >= n3) continue;
            return n6;
        }
        return n5;
    }

    gv gv_a(gu gu2, int n2) {
        gv[] gvArray = gu2.gv_arr_a();
        if (n2 >= 0 && n2 < gvArray.length) {
            return gvArray[n2];
        }
        return null;
    }

    public static gr a(Hashtable hashtable, Vector vector, Hashtable hashtable2, String string) {
        gr gr2 = app.gr.a(true);
        app.gr.a(true).s = app.gr.java_util_Hashtable_a(hashtable);
        gr2.aZ = new Vector();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            gr2.aZ.addElement(vector.elementAt(i2));
        }
        gr2.t = gr.java_util_Hashtable_a(hashtable2);
        gr2.fX = string == null ? "" : string;
        return gr2;
    }

    public static void dl() {
        if (!var_boolean_bS) {
            var_boolean_bS = true;
            byte[] byArray = fK.c("FarmSettings");
            if (byArray != null) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                    bR = dataInputStream.readByte();
                    f_fU = dataInputStream.readUTF();
                    fV = dataInputStream.readUTF();
                    kk = dataInputStream.readInt();
                    var_byte_bS = dataInputStream.readByte();
                    bT = dataInputStream.readByte();
                    cJ = dataInputStream.readBoolean();
                    cK = dataInputStream.readBoolean();
                    fW = dataInputStream.readUTF();
                    kl = dataInputStream.readInt();
                    cL = dataInputStream.readBoolean();
                    km = dataInputStream.readInt();
                    kn = dataInputStream.readInt();
                    cM = dataInputStream.readBoolean();
                    cN = dataInputStream.readBoolean();
                    cO = dataInputStream.readBoolean();
                    cP = dataInputStream.readBoolean();
                    cQ = dataInputStream.readBoolean();
                    cR = dataInputStream.readBoolean();
                    cS = dataInputStream.readBoolean();
                }
                catch (Exception exception) {}
            }
            gr.gp();
        }
    }

    int[] d(String string) {
        return gH.b(gH.v(string));
    }

    void j(gu gu2) {
        if (this.jO == 0) {
            int n2;
            Object object;
            this.O = gr.int_arr_b(gu2);
            this.b = gu2.gv_arr_a();
            int n3 = 0;
            boolean[] blArray = new boolean[this.b.length];
            if (this.Z()) {
                Hashtable hashtable = this.java_util_Hashtable_a(gu2);
                this.a(gu2, this.b);
                this.void_a(gu2, this.b.length);
                int[] objArr = gI.a(this.b, this.ba, this.kz, hashtable);
                for (n2 = 0; n2 < objArr.length; ++n2) {
                    fr.B("FARM nhi\u1ec7m v\u1ee5 cu\u1ed1c \u00f4 " + (int)objArr[n2] + " (c\u00e2y " + this.b[objArr[n2]].bh + " kh\u00f4ng c\u1ea7n)");
                    gu2.br((int)objArr[n2]);
                    blArray[objArr[n2]] = true;
                }
            }
            for (int i2 = 0; i2 < this.b.length; ++i2) {
                object = this.b[i2];
                n2 = i2 < this.N.length ? this.N[i2] : ((gv)object).bh;
                int n4 = (blArray[i2] || ((gv)object).bi >= 6 || ((gv)object).bh == -1) ? (this.Z() ? this.int_b(gu2) : gr.a(n2, this.O, M, kk)) : -1;
                if (n4 == -1) continue;
                if (((gv)object).bh != -1 && !blArray[i2]) {
                    gu2.ah(i2, -1);
                }
                gu2.ah(i2, n4);
                ++n3;
            }
            if (n3 > 0) {
                this.jO = 1;
                this.a(gw.m, 5000L);
                return;
            }
            this.bn(11);
            return;
        }
        if (!this.cX) {
            fU.f(1000L);
        }
        this.bn(11);
    }

    void void_b(gu gu2, int n2) {
        int n3;
        if (this.Z() && (n3 = gI.int_a(gu2, this.u)) != -1) {
            fr.B("FARM nhi\u1ec7m v\u1ee5 n\u1ea5u m\u00f3n ".concat(String.valueOf(n3)));
            gu2.bo(n3);
            return;
        }
        if (!gr.f_fU.equals("")) {
            if (!gr.f_fU.equals(fZ)) {
                gr.G(gu2);
            }
            if (T.length > 0) {
                for (n3 = 0; n3 < T.length; ++n3) {
                    if (T[n3] < 0 || !gr.boolean_a(gu2, T[n3]) || U[n3] >= 0 && gr.int_b(gu2, T[n3]) >= U[n3]) continue;
                    gu2.bo(T[n3]);
                    return;
                }
                return;
            }
        }
        if (n2 != -1 && gr.boolean_a(gu2, n2)) {
            gu2.bo(n2);
            return;
        }
        fL.J("Thi\u1ebfu nguy\u00ean li\u1ec7u n\u1ea5u \u0103n!");
    }

    void w(gu gu2) {
        this.cV = true;
        if (this.boolean_b(gu2)) {
            int[] nArray = this.d("Mua N\u00f4ng Ph\u1ea9m");
            int[] nArray2 = this.d("L\u00e1i bu\u00f4n h\u1ed7 tr\u1ee3");
            if (nArray2 != null) {
                fU.f(100L);
                gH.Z = null;
                this.d(nArray2);
                int n2 = gw.s.H();
                if (gH.Z != null) {
                    fr.B("FARM \u0111\u1ed3ng \u00fd thu\u00ea l\u00e1i bu\u00f4n: h\u1ed9p " + gH.Z[0] + " n\u00fat " + gH.Z[2] + " (g\u00f3i -77)");
                    gH.f(gH.Z);
                } else {
                    gu2.n(27, 0, 0);
                }
                if (gw.s.b(n2, 10000L)) {
                    this.cV = false;
                    this.eG();
                }
            }
            gH.dR();
            if (nArray != null && this.T()) {
                fU.f(100L);
                if (this.d(nArray)) {
                    int[][] nArrayArray = new int[gH.s()][];
                    int n3 = 0;
                    while (n3 < nArrayArray.length) {
                        int n4 = n3++;
                        nArrayArray[n4] = gH.b(n4);
                    }
                    for (n3 = 0; n3 < nArrayArray.length && this.T(); ++n3) {
                        int n5 = gw.s.H();
                        gH.e(nArrayArray[n3]);
                        gw.s.b(n5, 5000L);
                    }
                }
            }
        }
        gH.dn = false;
        gH.dR();
        this.eG();
        this.bn(4);
    }

    @Override
    protected boolean boolean_u() {
        return false;
    }

    public static long a(long l2, long l3) {
        if (l2 > 0L && l2 < l3) {
            return l2 + 60000L;
        }
        return l3;
    }

    void a(fU fU2, long l2, long l3) {
        this.k = fU2;
        this.az = l3;
        this.kw = fU2 == gw.n ? this.kF : (fU2 == gw.o ? this.kG : (fU2 == gw.p ? this.kH : (fU2 == gw.m ? this.kA : (fU2 == gw.q ? this.kB : (fU2 == gw.r ? this.kC : (fU2 == gw.t ? this.kE : this.kD))))));
        gH.dn = fU2 == gw.q ? true : false;
        this.aA = System.currentTimeMillis();
        this.ay = this.aA + l2;
    }

    void u(gu gu2) {
        fr.B("FARM b\u00e1o danh: b\u1eadt=" + cJ + " \u0111\u00e3 ghi s\u1ed5 h\u00f4m nay=" + gr.boolean_a(o, gu2.y()) + " NPC l\u00e1i bu\u00f4n=" + this.kI);
        if (cJ && this.kI >= 0 && !gr.boolean_a(o, gu2.y())) {
            int[] nArray;
            fL.J("B\u00e1o danh h\u00e0ng ng\u00e0y");
            if (this.boolean_b(gu2) && (nArray = this.d("B\u00e1o danh h\u00e0ng ng\u00e0y")) != null) {
                fU.f(100L);
                if (this.d(nArray)) {
                    nArray = this.d("B\u00e1o danh h\u00e0ng ng\u00e0y");
                    gH.dR();
                    if (nArray != null && this.a(nArray, 10000L)) {
                        gr.b(o, gu2.y());
                    }
                }
            }
        }
    }

    public static int a(gy[] gyArray, int n2) {
        if (gyArray == null) {
            return 0;
        }
        for (int i2 = 0; i2 < gyArray.length; ++i2) {
            if (gyArray[i2] == null || gyArray[i2].fq != n2) continue;
            return gyArray[i2].l;
        }
        return 0;
    }

    void x(gu gu2) {
        int n2;
        if ((n2 = gu2.w()) == 24 && gu2.ab() && gu2.S() == gu2.y()) {
            fL.J("H\u00e3y ch\u1edd \u0111\u1ebfn khi farm xong");
            gr gr2 = this;
            gr2.bn(gr2.Q() == 0 ? 21 : 5);
            return;
        }
        if (n2 == 25) {
            if (gu2.ab() && gu2.S() == gu2.y()) {
                fr.B("FARM m\u1edf l\u1ea1i n\u00f4ng tr\u1ea1i c\u1ee7a m\u00ecnh t\u1ea1i m\u00e1y");
                gu2.gD();
            } else {
                gu2.gC();
                gu gu3 = gu2;
                gu3.bp(gu3.y());
            }
            if (gu2.c(24, 30000L)) {
                fU.f(1000L);
                return;
            }
        } else {
            gu gu4 = gu2;
            gu4.bp(gu4.y());
            this.a(gw.p, 15000L);
        }
    }

    static boolean boolean_a(gu gu2, int n2) {
        short[] sArray = gu2.a(n2);
        short[] sArray2 = gu2.b(n2);
        if (sArray == null || sArray2 == null) {
            return false;
        }
        for (int i2 = 0; i2 < sArray.length; ++i2) {
            int n3 = gr.b(sArray[i2] < 100 ? gu2.b() : gu2.c(), (int)sArray[i2]);
            if (n3 >= 0 && n3 >= sArray2[i2]) continue;
            return false;
        }
        return true;
    }

    public static int G(int n2) {
        if (n2 == 50 || n2 == 53 || n2 == 56 || n2 == 61) {
            return 1;
        }
        if (n2 == 52 || n2 == 58 || n2 == 60) {
            return 2;
        }
        if (n2 != 51 && n2 != 55) {
            return 0;
        }
        return 3;
    }

    void A(gu gu2) {
        if (this.jR == 0) {
            this.b = gu2.gv_arr_a();
        }
        this.cX = false;
        while (this.jR < this.b.length) {
            gv gv2 = this.b[this.jR];
            int n2 = gv2.bh != -1 && gv2.bi < 6 && gv2.bi != 5 ? 1 : 0;
            if (n2 != 0 && this.jO == 0 && gv2.H) {
                this.jO = 1;
                gu2.ai(this.jR, 123);
                this.a(gw.m, 15000L, 500L);
                return;
            }
            if (n2 != 0 && this.jO <= 1 && gv2.G) {
                this.jO = 2;
                gu2.ai(this.jR, 124);
                this.a(gw.m, 15000L, 500L);
                return;
            }
            this.jR += 1;
            this.jO = 0;
        }
        this.bn(9);
    }

    static void G(gu gu2) {
        String[] stringArray = fy.b(f_fU);
        int[] nArray = new int[stringArray.length];
        int[] nArray2 = new int[stringArray.length];
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string = stringArray[i2].trim();
            nArray[i2] = -1;
            nArray2[i2] = -1;
            try {
                int n2;
                int n3 = string.indexOf(58);
                short s2 = Short.parseShort((n3 != -1 ? string.substring(0, n3) : string).trim());
                nArray2[i2] = n2 = n3 != -1 ? Integer.parseInt(string.substring(n3 + 1).trim()) : -1;
                if (s2 < 0 || !gu2.G(s2)) continue;
                nArray[i2] = s2;
                StringBuffer stringBuffer2 = stringBuffer;
                stringBuffer2.append(stringBuffer2.length() == 0 ? "" : ",").append(s2).append(n2 >= 0 ? ":".concat(String.valueOf(n2)) : "");
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nArray[i2] = -1;
                nArray2[i2] = -1;
            }
        }
        T = nArray;
        U = nArray2;
        if (!gr.f_fU.equals(stringBuffer.toString())) {
            f_fU = stringBuffer.toString();
            gr.ex();
        }
        fZ = f_fU;
    }

    int c(gu gu2, int n2) {
        if (!gu2.F(n2)) {
            return 0;
        }
        int n3 = gu2.O(n2);
        if (n3 > 0) {
            if (gu2.K() >= n3) {
                return 1;
            }
            return 0;
        }
        int n4 = gu2.P(n2);
        if (!(n4 <= 0 || cS || gu2.T() < n4 && gu2.M() < n4)) {
            return 2;
        }
        return 0;
    }

    void z(gu gu2) {
        if (this.jR == 0 && this.jO == 0) {
            this.b = gu2.gv_arr_a();
        }
        if (this.cX) {
            this.jO += 1;
            this.cX = false;
            this.ko = 0;
            if (this.jO < 3 && gr.a(gu2.gy_arr_a(), 111) <= 0 && this.boolean_b(gu2, 111)) {
                this.a(gw.m, 5000L, 500L);
                return;
            }
            this.jR += 1;
        }
        while (this.jR < this.b.length) {
            gv gv2;
            if (gr.a(this.b[this.jR], this.jO) && this.ko < 10 && (gv2 = this.gv_a(gu2, this.jR)) != null && gv2.kS < 100) {
                this.ko += 1;
                gu2.ai(this.jR, 111);
                this.a(gw.m, 10000L, 500L);
                return;
            }
            this.jR += 1;
            this.ko = 0;
        }
        this.bn(8);
    }
}

