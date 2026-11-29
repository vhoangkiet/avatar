package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;

public final class hU {
    private int nu;
    public static volatile boolean fg;
    public final int[] ap;
    private Vector bu;
    public static volatile boolean dF;
    private Vector bv;
    private Hashtable E;
    private static int[] as;
    private Hashtable C;
    private int nv;
    public boolean fp;
    public final int[] aq;
    private static int[] ar;
    private boolean fj;
    private boolean fm;
    private boolean eC;
    private boolean fl;
    private boolean fk;
    private Hashtable F;
    private Hashtable G;
    private int nt;
    private boolean fr;
    private Hashtable H;
    private boolean dN;
    public final Vector bt;
    private static final Random m;
    private String gy;
    private static int[][] v;
    public static volatile boolean fh;
    public final Vector bs = new Vector();
    public static volatile boolean fi;
    private Hashtable D;
    private boolean fo;
    private boolean fn;
    private static int[][] u;
    private boolean fq;

    public hU() {
        this.bt = new Vector();
        this.ap = new int[30];
        this.aq = new int[30];
        this.C = new Hashtable();
        this.bu = new Vector();
        this.D = new Hashtable();
        this.E = new Hashtable();
        this.F = new Hashtable();
        this.G = new Hashtable();
        this.H = new Hashtable();
        this.nt = -1;
        this.nv = -1;
        this.bv = new Vector();
    }

    static {
        fg = true;
        m = new Random();
        int[][] nArrayArray = new int[4][];
        int[] nArray = new int[2];
        nArray[0] = 56;
        nArray[1] = 59;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[2];
        nArray2[0] = 57;
        nArray2[1] = 60;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[2];
        nArray3[0] = 292;
        nArray3[1] = 93;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[2];
        nArray4[0] = 18;
        nArray4[1] = 19;
        nArrayArray[3] = nArray4;
        u = nArrayArray;
        int[][] nArrayArray2 = new int[4][];
        int[] nArray5 = new int[2];
        nArray5[0] = 28;
        nArray5[1] = 26;
        nArrayArray2[0] = nArray5;
        int[] nArray6 = new int[2];
        nArray6[0] = 57;
        nArray6[1] = 26;
        nArrayArray2[1] = nArray6;
        int[] nArray7 = new int[2];
        nArray7[0] = 292;
        nArray7[1] = 93;
        nArrayArray2[2] = nArray7;
        int[] nArray8 = new int[2];
        nArray8[0] = 18;
        nArray8[1] = 19;
        nArrayArray2[3] = nArray8;
        v = nArrayArray2;
        int[] nArray9 = new int[4];
        nArray9[0] = 20;
        nArray9[1] = 10;
        nArray9[2] = 60;
        nArray9[3] = 70;
        ar = nArray9;
        int[] nArray10 = new int[1];
        nArray10[0] = 446;
        as = nArray10;
    }

    public static i a(Vector vector) {
        fv fv2 = fv.a;
        Vector vector2 = fv2.d();
        for (int i2 = 0; i2 < vector2.size(); ++i2) {
            Object e2 = vector2.elementAt(i2);
            if (!(e2 instanceof i)) continue;
            i i3 = (i)e2;
            if (i3.bi != 0 || i3.var_boolean_q || i3.P != 0 || i3.ag == fv2.y() || i3.ag >= 2000000000 || vector != null && vector.contains(i3.var_java_lang_String_a)) continue;
            return i3;
        }
        return null;
    }

    void a(hN hN2, String string) {
        boolean bl2;
        int n2;
        int[] nArray;
        if ((nArray = hU.a(n2 = hU.A(string), bl2 = hO.a.J() != 1 ? true : false)).length == 0) {
            hN2.am("Ch\u01b0a l\u00e0m \u0111\u01b0\u1ee3c: mua " + string + " (kh\u00f4ng c\u00f3 m\u00f3n \u0111\u00fang lo\u1ea1i)");
            return;
        }
        if (hN2.U(23)) {
            int n3 = nArray[m.nextInt(nArray.length)];
            hN2.am("Nhi\u1ec7m v\u1ee5: mua " + string + " (m\u00f3n " + n3 + ")");
            hO hO2 = hO.a;
            fU.f(hN.aN);
            if (n2 == 2 || n2 == 3) {
                hO2.bY(n3);
                fU.f(hN.aN / 3L);
            }
            hO2.bX(n3);
            fU.f(hN.aN);
            dF = false;
            hO2.aw(n3, 1);
            fU.f(hN.aN);
            if (dF) {
                Vector vector = fs.a(5000L);
                int n4 = vector == null ? 0 : fs.a(vector, 10, false);
                hN2.am(n4 > 0 ? "R\u01b0\u01a1ng \u0111\u1ea7y: \u0111\u00e3 b\u1ecf " + n4 + " KCX/NHB, mua l\u1ea1i " + string : "R\u01b0\u01a1ng \u0111\u1ea7y m\u00e0 kh\u00f4ng c\u00f3 KCX/NHB \u0111\u1ec3 b\u1ecf, b\u1ecf qua mua ".concat(String.valueOf(string)));
                if (n4 > 0) {
                    dF = false;
                    fU.f(hN.aN);
                    hO2.aw(n3, 1);
                    fU.f(hN.aN);
                }
            }
        }
    }

    public int ah(int n2) {
        return (Integer)this.bt.elementAt(n2);
    }

    public int ai(int n2) {
        for (int i2 = 0; i2 < this.bt.size(); ++i2) {
            if (this.ah(i2) != n2) continue;
            return i2;
        }
        return -1;
    }

    static boolean z(String string) {
        if (string == null || string.length() == 0) {
            return false;
        }
        gu gu2 = gu.a;
        if (gu2.int_arr_d().length == 0 || gu2.t(hX.y(string)) != -1) {
            return true;
        }
        return false;
    }

    void a(hR hR2) {
        int n2;
        int n3;
        if ((n3 = (n2 = hX.F(hR2.gw)) >= 0 ? hX.am(n2) : 0) > 0) {
            this.G.put(n2, n3);
            return;
        }
        String string = hX.y(hR2.gw);
        Integer n4 = (Integer)this.C.get(string);
        if (n4 == null) {
            this.C.put(string, new Integer(hR2.as()));
            this.bu.addElement(string);
            return;
        }
        this.C.put(string, new Integer(n4 + hR2.as()));
    }

    public String r(int n2) {
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < this.bs.size() && i2 < this.bv.size(); ++i2) {
            if ((Integer)this.bv.elementAt(i2) != n2) continue;
            hR hR2 = (hR)this.bs.elementAt(i2);
            n3 += hR2.mJ > 0 && hR2.nd > hR2.mJ ? hR2.mJ : hR2.nd;
            n4 += hR2.mJ;
        }
        return n3 + "/" + n4;
    }

    public static String s(int n2) {
        switch (n2) {
            case 0: {
                return "N\u00f4ng tr\u1ea1i";
            }
            case 1: {
                return "C\u00e2u c\u00e1";
            }
            case 2: {
                return "Quay s\u1ed1";
            }
            case 3: {
                return "Mua v\u1eadt ph\u1ea9m";
            }
            case 4: {
                return "Cho \u0103n xin";
            }
            case 5: {
                return "Tr\u1ea3 l\u1eddi Ti\u1ebfng Anh";
            }
            case 6: {
                return "Tr\u1ea3 l\u1eddi Ti\u1ebfng Vi\u1ec7t";
            }
            case 7: {
                return "X\u00e3 h\u1ed9i";
            }
        }
        return "nh\u00f3m ".concat(String.valueOf(n2));
    }

    int int_a(hN hN2, int n2, int n3) {
        hO hO2 = hO.a;
        hO2.k(n2, 1, 3);
        fU.f(hN.aN / 2L);
        hO2.k(n2, 1, fg ? 2 : 1);
        fU.f(hN.aN);
        int n4 = 0;
        for (int i2 = 0; i2 < n3 && hN2.T() && !fh && !fi; ++i2) {
            hO2.au(5014, hU.k(10, 180));
            ++n4;
            int n5 = 2;
            this.ap[n5] = this.ap[n5] + 1;
            hN2.am("Ti\u1ebfn \u0111\u1ed9: " + this.ap[2] + "/" + this.aq[2]);
            fU.f(hN.bD);
        }
        return n4;
    }

    public void h() {
        this.C.clear();
        this.bu.removeAllElements();
        this.D.clear();
        this.E.clear();
        this.F.clear();
        this.G.clear();
        this.H.clear();
        this.bt.removeAllElements();
        for (int i2 = 0; i2 < this.ap.length; ++i2) {
            this.ap[i2] = 0;
            this.aq[i2] = 0;
        }
        this.gy = null;
        this.fj = false;
        this.dN = false;
        this.fk = false;
        this.fl = false;
        this.eC = false;
        this.fm = false;
        this.fn = false;
        this.fo = false;
        this.fp = false;
        this.fq = false;
        this.fr = false;
        this.nt = -1;
        this.nu = 0;
    }

    boolean boolean_a(hN hN2, int n2, int n3) {
        if (!hS.n(System.currentTimeMillis())) {
            return false;
        }
        hN2.am("Nhi\u1ec7m v\u1ee5 gh\u00e9p \u0111\u00f4i: " + hS.i(n2));
        hN2.a(new hS.b(n2, n3), 0, 0x1FFFFFFFFFFFFFFFL);
        return true;
    }

    int c(hN hN2) {
        if (!hU.aU() && !hN2.U(21)) {
            return 1;
        }
        while (this.nu < 5) {
            int n2 = this.nu;
            this.nu += 1;
            if (n2 == 0 && this.fl && this.aj(10) > 0 && this.boolean_a(hN2, 0, this.aj(10))) {
                return 0;
            }
            if (n2 == 1 && this.eC && this.aj(11) > 0 && this.boolean_a(hN2, 1, this.aj(11))) {
                return 0;
            }
            if (n2 == 4 && this.fm && this.aj(12) > 0 && this.boolean_a(hN2, 2, this.aj(12))) {
                return 0;
            }
            if (n2 == 2 && this.fn && this.aj(13) > 0 && this.boolean_a(hN2, 4, this.aj(13))) {
                return 0;
            }
            if (n2 == 0 && this.fl && this.aj(10) > 0) {
                hN2.am("Nhi\u1ec7m v\u1ee5: H\u00f4n ng\u01b0\u1eddi kh\u00e1c");
                hN2.a(new hx(-1), this.aj(10), hN.bI);
                return 0;
            }
            if (n2 == 1 && this.eC && this.aj(11) > 0) {
                hN2.am("Nhi\u1ec7m v\u1ee5: \u0110\u00e1nh ng\u01b0\u1eddi kh\u00e1c");
                hN2.a(new hv(-1), this.aj(11), hN.bI);
                return 0;
            }
            if (n2 == 2 && this.fn && this.aj(13) > 0) {
                hN2.am("Nhi\u1ec7m v\u1ee5: K\u1ebft b\u1ea1n");
                hN2.a(new hW(0, this.aj(13)), this.aj(13), 0x1FFFFFFFFFFFFFFFL);
                return 0;
            }
            if (n2 == 3 && this.fo && this.aj(15) > 0) {
                hN2.am("Nhi\u1ec7m v\u1ee5: T\u1eb7ng qu\u00e0");
                hN2.a(new hW(1, this.aj(15)), this.aj(15), 0x1FFFFFFFFFFFFFFFL);
                return 0;
            }
            if (n2 != 4 || !this.fm) continue;
            hN2.am("B\u1ecf qua: \u0110\u01b0\u1ee3c ng\u01b0\u1eddi kh\u00e1c h\u00f4n (ch\u01b0a gh\u00e9p \u0111\u01b0\u1ee3c ng\u01b0\u1eddi, 10 ph\u00fat sau th\u1eed l\u1ea1i)");
        }
        return 1;
    }

    public int aj(int n2) {
        int n3;
        if ((n3 = this.aq[n2] - this.ap[n2]) > 0) {
            return n3;
        }
        return 0;
    }

    public static int A(String string) {
        String string2;
        if ((string2 = hX.x(string)).indexOf("qua cam tay") >= 0) {
            return 3;
        }
        if (string2.startsWith("mu ") || string2.equals("mu")) {
            return 2;
        }
        if (string2.equals("ao") || string2.startsWith("ao ") || string2.startsWith("cai ao")) {
            return 0;
        }
        if (!(string2.equals("quan") || string2.startsWith("quan ") || string2.startsWith("cai quan"))) {
            return -1;
        }
        return 1;
    }

    public hj a() {
        return new hj(this.fj ? this.aj(7) : 0, this.fk ? this.aj(8) : 0, this.dN ? this.aj(9) : 0);
    }

    public static boolean aU() {
        int n2;
        if ((n2 = fv.a.w()) != 25 && fE.boolean_m(n2)) {
            return true;
        }
        return false;
    }

    int d(hN hN2) {
        hN2.am("Nhi\u1ec7m v\u1ee5: Quay s\u1ed1");
        int n2 = this.aj(2);
        if (n2 <= 0) {
            return 1;
        }
        hO hO2 = hO.a;
        if (hO2.aq() == 1 && hO2.ar() == 0 && !hV.k[2]) {
            hN2.am("Level 1 + 0% kh\u00f4ng th\u1ec3 l\u00e0m nhi\u1ec7m v\u1ee5 n\u00e0y!");
            return 1;
        }
        if (!hN2.U(9)) {
            return 1;
        }
        fU.f(hN.aN);
        int n3 = fO.h("quay s\u1ed1");
        if (n3 == -1) {
            hN2.am("Ch\u01b0a th\u1ea5y NPC quay s\u1ed1, b\u1ecf qua nh\u00f3m n\u00e0y");
            return 1;
        }
        fh = false;
        fi = false;
        fv.a.Y(482, 52);
        fv.a.c(482, 52, 2, 0);
        int n4 = n2;
        int n5 = this.int_a(hN2, n3, n2);
        for (int i2 = 1; fi && hN2.T() && i2 <= 20; ++i2) {
            if (n5 > 0) {
                int n6 = 2;
                this.ap[n6] = this.ap[n6] - 1;
            }
            Vector vector = fs.a(5000L);
            int n7 = vector == null ? 0 : fs.a(vector, as);
            int n8 = n7 == 0 && vector != null ? fs.a(vector, 10, false) : 0;
            app.fr.B("NV quay s\u1ed1: r\u01b0\u01a1ng \u0111\u1ea7y l\u1ea7n " + i2 + ", b\u1ecf " + n7 + " \u0111\u1ed3 ng\u00e0y (gi\u1eef c\u1ea7n VIP)" + (n7 == 0 ? ", " + n8 + " KCX/NHB" : "") + ", quay n\u1ed1t " + (n4 -= n5 > 0 ? n5 - 1 : 0) + " l\u1ea7n");
            if (n7 + n8 == 0) {
                hN2.am("R\u01b0\u01a1ng \u0111\u1ea7y m\u00e0 kh\u00f4ng c\u00f2n \u0111\u1ed3 ng\u00e0y hay KCX/NHB \u0111\u1ec3 b\u1ecf, d\u1eebng quay s\u1ed1");
                break;
            }
            hN2.am("R\u01b0\u01a1ng \u0111\u1ea7y: \u0111\u00e3 b\u1ecf " + (n7 > 0 ? n7 + " \u0111\u1ed3 ng\u00e0y" : n8 + " KCX/NHB") + ", quay ti\u1ebfp");
            fU.f(hN.aN);
            fh = false;
            fi = false;
            n5 = this.int_a(hN2, n3, n4);
        }
        return 1;
    }

    public boolean aT() {
        if (this.fj && this.aj(7) > 0 || this.fk && this.aj(8) > 0 || this.dN && this.aj(9) > 0) {
            return true;
        }
        return false;
    }

    static int[] a(int n2, boolean bl2) {
        int[] nArray = (bl2 ? v : u)[n2];
        int[] nArray2 = new int[nArray.length];
        int n3 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n4 = hO.a.aa(nArray[i2]);
            if (n4 != -1 && n4 != ar[n2]) continue;
            nArray2[n3++] = nArray[i2];
        }
        int[] nArray3 = new int[n3];
        System.arraycopy(nArray2, 0, nArray3, 0, n3);
        return nArray3;
    }

    static int k(int n2, int n3) {
        if (n2 >= n3) {
            return n2;
        }
        return n2 + m.nextInt(n3 - n2 + 1);
    }

    public int a(int n2, hN hN2) {
        switch (n2) {
            case 0: {
                hN2.am("Nhi\u1ec7m v\u1ee5: N\u00f4ng tr\u1ea1i");
                gr gr2 = gr.a(this.C, this.bu, this.D, hV.fV, this.H);
                gr2.a(this.F, this.G);
                hN2.a(gr2, 0, hN.bH);
                return 0;
            }
            case 1: {
                hN2.am("Nhi\u1ec7m v\u1ee5: C\u00e2u c\u00e1");
                gK gK2 = gK.gK_a();
                gK2.h();
                gK2.ap = hN2.ap;
                gK2.du = true;
                gK2.ad(this.gy);
                hN2.a(gK2, this.aj(1), 0x1FFFFFFFFFFFFFFFL);
                return 0;
            }
            case 2: {
                return this.d(hN2);
            }
            case 3: {
                return this.e(hN2);
            }
            case 4: {
                hN2.am("Nhi\u1ec7m v\u1ee5: Cho \u0103n xin");
                hs hs2 = hs.hs_a();
                hN2.b(hs2, this.aj(4), 0x1FFFFFFFFFFFFFFFL);
                hs2.aR(0);
                return 0;
            }
            case 5: {
                hN2.am("Nhi\u1ec7m v\u1ee5: Tr\u1ea3 l\u1eddi Ti\u1ebfng Anh");
                hN2.a(new hK(0), this.aj(5), 0x1FFFFFFFFFFFFFFFL);
                return 0;
            }
            case 6: {
                hN2.am("Nhi\u1ec7m v\u1ee5: Tr\u1ea3 l\u1eddi Ti\u1ebfng Vi\u1ec7t");
                hN2.a(new hK(1), this.aj(5), 0x1FFFFFFFFFFFFFFFL);
                return 0;
            }
            case 7: {
                return this.c(hN2);
            }
        }
        return 1;
    }

    public int ag(int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < this.bs.size() && i2 < this.bv.size(); ++i2) {
            if ((Integer)this.bv.elementAt(i2) != n2) continue;
            hR hR2 = (hR)this.bs.elementAt(i2);
            n3 += hR2.mJ > 0 && hR2.nd > hR2.mJ ? hR2.mJ : hR2.nd;
        }
        return n3;
    }

    public String G() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < this.bs.size(); ++i2) {
            hR hR2 = (hR)this.bs.elementAt(i2);
            stringBuffer.append(hR2.gv).append(61).append(hR2.nd).append(47).append(hR2.mJ).append(59);
        }
        return stringBuffer.toString();
    }

    public void o(Vector vector) {
        this.h();
        this.bs.removeAllElements();
        this.bv.removeAllElements();
        hO hO2 = hO.a;
        boolean bl2 = hO2.aq() == 1 && hO2.ar() == 0 ? true : false;
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            hR hR2 = (hR)vector.elementAt(i2);
            this.bs.addElement(hR2);
            this.nv = -1;
            this.a(hR2, bl2);
            this.bv.addElement(this.nv);
        }
    }

    void cd(int n2) {
        this.nv = n2;
        Integer n3 = n2;
        if (!this.bt.contains(n3)) {
            if (n2 == 0) {
                this.bt.insertElementAt(n3, 0);
                return;
            }
            this.bt.addElement(n3);
        }
    }

    void a(int n2, hR hR2) {
        this.aq[n2] = hR2.mJ;
        this.ap[n2] = hR2.nd;
    }

    void ar(String string) {
        int n2;
        if ((n2 = hX.F(string)) < 0) {
            n2 = hX.G(string);
        }
        if (n2 >= 0) {
            this.cd(0);
            this.F.put(n2, new Integer(this.aq[3]));
            return;
        }
        if (hX.A(string)) {
            this.cd(0);
            return;
        }
        this.cd(3);
        this.E.put(string, new Integer(this.aq[3]));
    }

    private void a(hR hR2, boolean bl2) {
        if (hR2.aP()) {
            this.nv = hX.ak(hX.a(hR2));
        }
        if (!hR2.aP()) {
            int n2 = hX.a(hR2);
            if (n2 < 0 && hX.x(hR2.gv).equals("mua")) {
                n2 = 4;
            }
            app.fr.B("NV d\u00f2ng \"" + hR2.gv + "\" \u0111\u00edch \"" + hR2.gw + "\" c\u00f2n " + hR2.as() + " -> \u00f4 " + n2);
            if (n2 >= 0) {
                switch (n2) {
                    case 0: {
                        this.cd(0);
                        this.a(hR2);
                        break;
                    }
                    case 1: 
                    case 20: {
                        this.cd(0);
                        this.H.put(hX.y(hR2.gw), new Integer(hR2.as()));
                        break;
                    }
                    case 2: {
                        this.cd(1);
                        this.a(1, hR2);
                        this.gy = hR2.gw;
                        break;
                    }
                    case 3: {
                        if (bl2 && !hV.k[2]) break;
                        this.cd(2);
                        this.a(2, hR2);
                        break;
                    }
                    case 4: {
                        this.aq[3] = hR2.as();
                        this.ar(hX.y(hR2.gw));
                        break;
                    }
                    case 5: {
                        this.cd(4);
                        this.a(4, hR2);
                        break;
                    }
                    case 6: 
                    case 7: {
                        this.cd(5);
                        this.a(5, hR2);
                        break;
                    }
                    case 8: {
                        this.cd(6);
                        this.a(5, hR2);
                        break;
                    }
                    case 9: {
                        this.cd(0);
                        this.fj = true;
                        this.a(7, hR2);
                        break;
                    }
                    case 10: {
                        this.cd(0);
                        this.fk = true;
                        this.a(8, hR2);
                        break;
                    }
                    case 11: {
                        this.cd(0);
                        this.dN = true;
                        this.a(9, hR2);
                        break;
                    }
                    case 12: 
                    case 13: {
                        this.cd(7);
                        this.fl = true;
                        this.a(10, hR2);
                        break;
                    }
                    case 14: {
                        this.cd(7);
                        this.eC = true;
                        this.a(11, hR2);
                        break;
                    }
                    case 15: {
                        this.cd(7);
                        this.fm = true;
                        this.a(12, hR2);
                        break;
                    }
                    case 17: {
                        this.cd(7);
                        this.fn = true;
                        this.a(13, hR2);
                        break;
                    }
                    case 18: {
                        this.cd(0);
                        this.D.put(hX.z(hR2.gw), new Integer(hR2.as()));
                        break;
                    }
                    case 19: {
                        if (!hV.aV()) break;
                        this.cd(0);
                        this.fr = true;
                        int n3 = 14;
                        this.aq[n3] = this.aq[n3] + hR2.as();
                        break;
                    }
                    case 21: 
                    case 22: {
                        this.cd(0);
                        this.fp = true;
                        break;
                    }
                    case 23: {
                        this.cd(0);
                        this.fp = true;
                        this.fq = true;
                        break;
                    }
                    case 24: {
                        this.cd(7);
                        this.fo = true;
                        this.a(15, hR2);
                        break;
                    }
                    case 25: {
                        this.cd(0);
                        this.nt = 111;
                        break;
                    }
                    case 26: {
                        this.cd(0);
                        this.nt = 112;
                    }
                }
                if (n2 == 25) {
                    this.H.put(hX.y(hR2.gw), new Integer(hR2.as()));
                    return;
                }
            } else if (hU.z(hR2.gw)) {
                this.cd(0);
                this.H.put(hX.y(hR2.gw), new Integer(hR2.as()));
            }
        }
    }

    int e(hN hN2) {
        hN2.am("Nhi\u1ec7m v\u1ee5: Mua v\u1eadt ph\u1ea9m");
        hO hO2 = hO.a;
        Enumeration enumeration = this.E.keys();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            int n2 = (Integer)this.E.get(string);
            if (n2 <= 0) continue;
            if (hX.x(string).equals(hX.x("t\u1edd v\u00e9 s\u1ed1"))) {
                if (!hN2.U(11)) {
                    return 1;
                }
                fU.f(hN.aN);
                for (int i2 = 0; i2 < n2 && hN2.T(); ++i2) {
                    hO2.aw(hU.k(340, 429), n2 == 999 ? 10 : 1);
                    fU.f(hN.bD);
                }
                continue;
            }
            if (hU.A(string) >= 0) {
                this.a(hN2, string);
                continue;
            }
            hN2.am("Ch\u01b0a l\u00e0m \u0111\u01b0\u1ee3c: mua ".concat(String.valueOf(string)));
        }
        return 1;
    }
}

