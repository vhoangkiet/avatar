package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hN
extends fh {
    private int jR;
    private boolean eX;
    public static long bD;
    public volatile long ap;
    private static hN var_hN_a;
    private static long bG;
    private boolean eV;
    private static long bJ;
    private final a var_hN$a_a;
    private hU var_hU_a = new hU();
    private long bL;
    private int mW;
    private volatile int cU;
    public static final String[] aq;
    private long ak;
    private boolean eY;
    private String gt = "";
    public static long bH;
    private fh e;
    private boolean eW;
    private volatile int nb;
    private int mX;
    private int mZ;
    private volatile int in;
    public static long bI;
    private String gr = "";
    private int mV;
    private static long bF;
    public static final int[] al;
    private int mT;
    private volatile String gp;
    private Vector be;
    public static long bK;
    private volatile boolean bT;
    private volatile String gq;
    private int hr;
    private static long bE;
    private static int mS;
    private int mY;
    private int ji;
    private int na;
    private final Vector bo;
    private boolean eT;
    private static final Hashtable A;
    private fF b;
    private volatile long bM;
    private static long bC;
    private int mU;
    private boolean eU;
    private boolean fa;
    private String gs = "";
    public static long aN;
    private volatile boolean eZ;

    public hN() {
        this.var_hN$a_a = new a(this);
        this.be = new Vector();
        this.mT = -1;
        this.mU = -1;
        this.mZ = -1;
        this.bo = new Vector();
    }

    static {
        int[] nArray = new int[5];
        nArray[0] = 10;
        nArray[1] = 11;
        nArray[2] = 13;
        nArray[3] = 14;
        nArray[4] = 15;
        al = nArray;
        aN = 1500L;
        bC = 1000L;
        bD = 800L;
        bE = 3000L;
        bF = 12000L;
        bG = 900000L;
        bH = 600000L;
        bI = 300000L;
        bJ = 120000L;
        bK = 300L;
        mS = 5;
        A = new Hashtable();
        String[] stringArray = new String[5];
        stringArray[0] = "Nhi\u1ec7m v\u1ee5 th\u00e1ng";
        stringArray[1] = "Nhi\u1ec7m v\u1ee5 nh\u00e0 n\u00f4ng";
        stringArray[2] = "NV Th\u00e1ng - Nh\u00e0 n\u00f4ng";
        stringArray[3] = "Nhi\u1ec7m v\u1ee5 th\u1ee7y t\u1ed5";
        stringArray[4] = "Nhi\u1ec7m v\u1ee5 c\u00e1 nh\u00e2n";
        aq = stringArray;
    }

    public static void bT(int n2) {
        if (n2 == 15 && hO.a.aq() == 1 && hO.a.ar() == 0) {
            fL.K("Level 1 + 0% kh\u00f4ng th\u1ec3 l\u00e0m nhi\u1ec7m v\u1ee5 n\u00e0y!");
            return;
        }
        hN.T(n2);
    }

    int ad(int n2) {
        int n3;
        if ((n3 = this.var_hU_a.ai(n2)) < 0) {
            return this.mV;
        }
        if (n2 == 0) {
            return n3 + 1;
        }
        if (this.var_hU_a.ag(n2) > this.na) {
            fr.B("NV nh\u00f3m " + hU.s(n2) + " ch\u01b0a xong (" + this.var_hU_a.r(n2) + "), l\u01b0\u1ee3t v\u1eeba r\u1ed3i c\u00f3 ti\u1ebfn \u0111\u1ed9: l\u00e0m ti\u1ebfp nh\u00f3m n\u00e0y");
            return n3;
        }
        if (!this.bo.contains(n2)) {
            this.bo.addElement(n2);
        }
        fr.B("NV b\u1ecf qua nh\u00f3m " + hU.s(n2) + " t\u1edbi l\u1ea7n v\u1ec1 farm sau: l\u00e0m m\u1ed9t l\u01b0\u1ee3t m\u00e0 ti\u1ebfn \u0111\u1ed9 kh\u00f4ng t\u0103ng (" + this.var_hU_a.r(n2) + ")");
        return n3 + 1;
    }

    public boolean V(int n2) {
        return this.bo.contains(n2);
    }

    private void hS() {
        this.gp = null;
        this.gq = null;
        this.mT = -1;
        this.e = null;
        this.ak = System.currentTimeMillis() + bF;
        this.cU = 2;
        if (this.hr == 16) {
            this.U(25);
            return;
        }
        hO.a.k(hN.ab(this.hr), hN.ac(this.hr), 0);
    }

    static /* synthetic */ boolean boolean_a(hN hN2) {
        return hN2.bT;
    }

    public static int ap() {
        hN hN2;
        if ((hN2 = hN.hN_a()) == null) {
            return 0;
        }
        return hN2.hr;
    }

    private void jr() {
        if (this.gq != null) {
            Vector vector = hY.a(this.gq, (this.hr == 10 || this.hr == 17 ? 1 : 0) != 0);
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                this.be.addElement(vector.elementAt(i2));
            }
        }
        this.js();
    }

    boolean w(String string) {
        if (string != null && string.length() != 0) {
            if (this.cU == 2 && this.gp == null) {
                this.gp = string;
                return true;
            }
            if (this.cU == 3 && this.gq == null) {
                this.gq = string;
                return true;
            }
            return false;
        }
        return false;
    }

    static boolean x(String string) {
        if (string != null && string.equalsIgnoreCase("Nhi\u1ec7m V\u1ee5 H\u1eb1ng Ng\u00e0y")) {
            return true;
        }
        return false;
    }

    public static void jo() {
        hN hN2;
        if ((hN2 = hN.hN_a()) != null) {
            int n2 = 1;
            hN2.var_hU_a.ap[n2] = hN2.var_hU_a.ap[n2] + 1;
            fr.B("NV c\u00e1 nhi\u1ec7m v\u1ee5 " + hN2.var_hU_a.ap[1] + "/" + hN2.var_hU_a.aq[1]);
        }
    }

    static boolean b(fh fh2) {
        if (fh2 instanceof gr || fh2 instanceof hj) {
            return true;
        }
        return false;
    }

    public static void fW() {
        hN hN2;
        if ((hN2 = hN.hN_a()) != null) {
            hN2.ap = app.gr.a(1, (long)hV.lm * 60000L);
            fr.B("NV farm xong, h\u1eb9n v\u1ec1 farm sau " + (hN2.ap - System.currentTimeMillis()) / 1000L + " s");
        }
    }

    public static synchronized void s(int n2, String string) {
        if (string != null && string.trim().length() > 0) {
            A.put(n2, string.trim());
        }
    }

    boolean b(fh fh2, long l2) {
        int n2;
        if ((n2 = hN.a(fh2)) != this.nb) {
            this.nb = n2;
            this.bM = l2;
            return false;
        }
        if (!this.eU && !hN.b(fh2) && l2 - this.bM > bG) {
            return true;
        }
        return false;
    }

    public static int ab(int n2) {
        switch (n2) {
            case 11: {
                return 36;
            }
            case 14: {
                return 42;
            }
            case 15: {
                return 10;
            }
            case 17: {
                return 106;
            }
        }
        return 16;
    }

    public static boolean T(int n2) {
        if (n2 == 15 && hO.a.aq() == 1 && hO.a.ar() == 0) {
            return false;
        }
        hV.U(hO.a.q());
        hN hN2 = new hN();
        new hN().hr = n2;
        Class<hN> clazz = hN.class;
        synchronized (hN.class) {
            var_hN_a = hN2;
            // ** MonitorExit[var2_2] (shouldn't be in output)
            fi.void_a(hN2);
            return true;
        }
    }

    static int ae(int n2) {
        switch (n2) {
            case 1: {
                return 2;
            }
            case 2: {
                return 3;
            }
            case 4: {
                return 5;
            }
            case 5: {
                return 6;
            }
            case 6: {
                return 8;
            }
        }
        return -1;
    }

    public static int b(Graphics graphics, int n2) {
        hN hN2;
        if ((hN2 = hN.hN_a()) != null && fi.b() != hN2) {
            fz.a(graphics, hN2.toString() + " - Ti\u1ebfn \u0111\u1ed9: " + hN2.E(), n2);
            n2 += 14;
            n2 = hN.a(graphics, hN2.var_hU_a, n2);
        }
        return n2;
    }

    boolean a(fh fh2, long l2) {
        if (!this.eU && this.m(l2) && !hN.b(fh2) && !(fh2 instanceof hS.b)) {
            if ((fh2 instanceof gK || fh2 instanceof hk ? 1 : 0) == 0 || l2 >= this.ap + bJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void a(fh fh2, int n2, long l2) {
        this.b(fh2, n2, l2);
        fi.void_a(fh2);
    }

    static /* synthetic */ int a(hN hN2, int n2) {
        hN2.cU = n2;
        return hN2.cU;
    }

    void bW(int n2) {
        String string;
        this.mZ = n2;
        this.eX = true;
        this.fa = false;
        String string2 = string = n2 < 0 ? "t\u1eeb nh\u00f3m \u0111\u1ea7u" : "nh\u00f3m " + hU.s(n2);
        if (this.var_hU_a.ai(0) >= 0) {
            fr.B("NV t\u1edbi gi\u1edd v\u1ec1 farm: ch\u0103m farm nhi\u1ec7m v\u1ee5 r\u1ed3i l\u00e0m ti\u1ebfp ".concat(String.valueOf(string)));
            this.var_hU_a.a(0, this);
        } else {
            fr.B("NV t\u1edbi gi\u1edd v\u1ec1 farm: danh s\u00e1ch kh\u00f4ng c\u00f3 vi\u1ec7c n\u00f4ng tr\u1ea1i, ch\u0103m farm th\u01b0\u1eddng r\u1ed3i l\u00e0m ti\u1ebfp ".concat(String.valueOf(string)));
            this.a(app.gr.a(false), 0, bH);
        }
        this.eV = false;
        this.am("V\u1ec1 ch\u0103m farm, xong l\u00e0m ti\u1ebfp " + (n2 < 0 ? "nhi\u1ec7m v\u1ee5" : hU.s(n2)));
    }

    public boolean aK() {
        if (!this.bT) {
            return false;
        }
        fh fh2 = fi.b();
        if (fh2 == null || !fi.boolean_a(this)) {
            this.fS();
            return false;
        }
        if (fh2 == this) {
            return true;
        }
        fh fh3 = this.e;
        long l2 = System.currentTimeMillis();
        if (fh3 != null && fh2 == fh3 && this.mX > 0 && hN.a(fh3) - this.mY >= this.mX) {
            fi.c(this);
        } else if (fh3 != null && this.a(fh3, l2)) {
            if (!this.eZ) {
                this.eZ = true;
                fr.B("NV t\u1edbi gi\u1edd v\u1ec1 farm: ng\u1eaft " + fh3 + " (nh\u00f3m " + hU.s(this.mU) + "), ch\u0103m farm xong l\u00e0m ti\u1ebfp nh\u00f3m n\u00e0y");
            }
            fi.c(this);
        } else if (l2 >= this.bL) {
            fi.c(this);
        } else if (fh3 != null && this.b(fh3, l2)) {
            if (!this.eZ) {
                this.eZ = true;
                fr.B("NV " + fh3 + " \u0111\u1ee9ng y\u00ean " + bG / 60000L + " ph\u00fat kh\u00f4ng ra ti\u1ebfn \u0111\u1ed9: l\u1ea5y l\u1ea1i quy\u1ec1n");
            }
            fi.c(this);
        }
        return true;
    }

    private void js() {
        this.var_hU_a.o(this.be);
        String string = this.var_hU_a.G();
        if (string.equals(this.gt) && !this.eV) {
            this.mW += 1;
        } else {
            this.mW = 0;
            this.gt = string;
        }
        this.eV = false;
        if (this.eY) {
            this.eY = false;
            int n2 = this.var_hU_a.ai(this.mZ);
            this.jR = n2 >= 0 ? n2 : 0;
            this.eT = false;
            this.eW = true;
        } else if (this.eT) {
            this.jR = this.ad(this.mU);
            this.eT = false;
            this.eW = true;
        } else {
            this.jR = 0;
            this.eW = false;
        }
        fr.B("NV danh s\u00e1ch: " + this.var_hU_a.bt.size() + " nh\u00f3m, b\u1eaft \u0111\u1ea7u t\u1eeb nh\u00f3m " + this.jR + ", v\u00f2ng kh\u00f4ng \u0111\u1ed5i " + this.mW);
        this.cU = 4;
    }

    private void ju() {
        if (this.m(System.currentTimeMillis())) {
            this.bW(-1);
            return;
        }
        if (this.aL() || this.mW >= 3) {
            this.eW = false;
            this.jv();
            return;
        }
        if (this.eW) {
            this.eW = false;
            this.jR = 0;
            this.cU = 4;
            return;
        }
        this.eT = false;
        this.cU = 1;
    }

    @Override
    public void eB() throws Exception {
        if (!fv.a.L()) {
            switch (this.cU) {
                case 0: {
                    if (this.hr == 16) {
                        this.U(25);
                    }
                    this.cU = 1;
                    return;
                }
                case 1: {
                    this.hS();
                    return;
                }
                case 2: {
                    if (this.gp != null) {
                        this.jq();
                        return;
                    }
                    if (System.currentTimeMillis() <= this.ak) break;
                    if ((this.ji += 1) >= mS && this.boolean_w()) {
                        this.am("H\u1ecfi NPC " + mS + " l\u1ea7n kh\u00f4ng ra danh s\u00e1ch nhi\u1ec7m v\u1ee5, \u0111i vi\u1ec7c l\u00fac r\u1ea3nh r\u1ed3i h\u1ecfi l\u1ea1i");
                        this.ji = 0;
                        this.jv();
                        return;
                    }
                    if (this.ji >= mS) {
                        this.am("H\u1ecfi NPC " + mS + " l\u1ea7n kh\u00f4ng ra danh s\u00e1ch nhi\u1ec7m v\u1ee5, t\u1eaft auto");
                        fi.eL();
                        return;
                    }
                    this.am("Kh\u00f4ng nh\u1eadn \u0111\u01b0\u1ee3c danh s\u00e1ch nhi\u1ec7m v\u1ee5, h\u1ecfi l\u1ea1i NPC");
                    this.cU = 1;
                    return;
                }
                case 3: {
                    if (this.gq == null && System.currentTimeMillis() <= this.ak) break;
                    this.jr();
                    return;
                }
                case 4: {
                    this.jt();
                    return;
                }
                case 5: {
                    this.jp();
                    return;
                }
                case 6: {
                    if (System.currentTimeMillis() < this.bL) break;
                    this.eT = false;
                    this.cU = 1;
                }
            }
        }
    }

    static int ac(int n2) {
        if (n2 == 15) {
            return 1;
        }
        return 0;
    }

    public static synchronized hN hN_a() {
        if (var_hN_a != null && hN.var_hN_a.bT) {
            return var_hN_a;
        }
        return null;
    }

    static /* synthetic */ void void_a(hN hN2) {
        hN2.eG();
    }

    public void am(String string) {
        this.gs = string;
        fL.J(string);
        fr.B("NV ".concat(String.valueOf(string)));
    }

    static /* synthetic */ int b(hN hN2, int n2) {
        hN2.mW = n2;
        return hN2.mW;
    }

    private void jp() {
        long l2 = System.currentTimeMillis();
        fh fh2 = this.e;
        if (hN.b(fh2)) {
            if (!this.eU && fh2 instanceof gr && this.var_hU_a.aT()) {
                this.am("Nhi\u1ec7m v\u1ee5: N\u00f4ng tr\u1ea1i b\u1ea1n b\u00e8 (gi\u00fap " + this.var_hU_a.aj(7) + ", di\u1ec7t c\u1ecf " + this.var_hU_a.aj(8) + ", di\u1ec7t s\u00e2u " + this.var_hU_a.aj(9) + ")");
                hN hN2 = this;
                hN2.a(hN2.var_hU_a.a(), 0, 0x1FFFFFFFFFFFFFFFL);
                this.eV = false;
                return;
            }
            if (this.ap <= l2) {
                this.ap = l2 + (long)hV.lm * 60000L;
                fr.B("NV farm tr\u1ea3 quy\u1ec1n m\u00e0 ch\u01b0a h\u1eb9n gi\u1edd c\u00e2y ch\u00edn (b\u1ecb ng\u1eaft ho\u1eb7c l\u1ed7i): h\u1eb9n v\u1ec1 farm sau " + hV.lm + " ph\u00fat");
            }
            this.bo.removeAllElements();
            if (this.eX) {
                this.eX = false;
                this.eY = true;
                fr.B("NV ch\u0103m farm xong: h\u1ecfi l\u1ea1i NPC, l\u00e0m ti\u1ebfp nh\u00f3m " + hU.s(this.mZ));
                this.eU = false;
                this.eT = false;
                this.cU = 1;
                return;
            }
        } else if (!this.eU && this.m(l2)) {
            hN hN3 = this;
            hN3.bW(hN3.mU);
            return;
        }
        int n2 = (this.eT = !this.eU ? true : false) ? 1 : 0;
        if (this.eU) {
            fr.B("NV h\u1ebft th\u1eddi gian r\u1ea3nh: h\u1ecfi l\u1ea1i NPC, l\u00e0m l\u1ea1i t\u1eeb nh\u00f3m \u0111\u1ea7u");
        }
        this.eU = false;
        this.cU = 1;
    }

    @Override
    protected void eC() {
        this.fS();
    }

    public String E() {
        int n2;
        if ((n2 = hX.al(hN.ae(this.mU))) < 0) {
            int n3 = 0;
            for (int i2 = 0; i2 < this.var_hU_a.bs.size(); ++i2) {
                if (((hR)this.var_hU_a.bs.elementAt(i2)).aP()) continue;
                ++n3;
            }
            return this.var_hU_a.bs.size() - n3 + "/" + this.var_hU_a.bs.size();
        }
        return this.var_hU_a.ap[n2] + "/" + this.var_hU_a.aq[n2];
    }

    @Override
    public void eE() {
        super.eE();
        this.bT = true;
        this.in += 1;
        this.cU = 0;
        this.eT = false;
        this.eU = false;
        this.eW = false;
        this.eX = false;
        this.eY = false;
        this.jR = 0;
        this.mU = -1;
        fF fF2 = fF.a();
        if (fF2 != this.var_hN$a_a) {
            this.b = fF2;
        }
        fF.a(this.var_hN$a_a);
        hN hN2 = this;
        hN2.bV(hN2.in);
    }

    private void bV(final int n2) {
        new Thread(new Runnable(){
            @Override
            public void run() {
                while (hN.int_a(hN.this) == n2 && hN.this.aK()) {
                    fU.f(bK);
                }
            }
        }).start();
    }

    private void jq() {
        Vector vector;
        String string = this.gp;
        this.ji = 0;
        this.be = vector = this.hr == 16 ? app.hY.b(string) : app.hY.a(string, false);
        if (this.hr == 11 || this.hr == 13 || this.hr == 14) {
            this.gr = hY.A(string);
        }
        if (this.hr == 10 || this.hr == 17) {
            this.mT = hY.J(string);
            if (this.mT != -1) {
                fU.f(bC / 2L);
                hO.a.d(this.hr == 17 ? 26 : 22, 0, this.mT, -1);
                this.ak = System.currentTimeMillis() + bC + bF / 4L;
                this.cU = 3;
                return;
            }
        }
        if (this.hr == 13) {
            fU.f(bC);
            hO.a.k(36, 0, 0);
            this.ak = System.currentTimeMillis() + bC + bF / 4L;
            this.cU = 3;
            return;
        }
        this.js();
    }

    @Override
    public String toString() {
        switch (this.hr) {
            case 16: {
                return "Auto Nhi\u1ec7m v\u1ee5 H\u1eb1ng Ng\u00e0y (L\u1ec5 h\u1ed9i)";
            }
            case 17: {
                return "Auto Nhi\u1ec7m v\u1ee5 Hugo";
            }
        }
        return hN.q(this.hr);
    }

    public boolean U(int n2) {
        if (fv.a.w() == n2 || fE.t(n2)) {
            return true;
        }
        return false;
    }

    static boolean y(String string) {
        if (string != null && string.startsWith("Nhi\u1ec7m v\u1ee5 ng\u00e0y ")) {
            return true;
        }
        return false;
    }

    public boolean T() {
        if (this.bT && fi.b() != null) {
            return true;
        }
        return false;
    }

    static int a(Graphics graphics, hU hU2, int n2) {
        for (int i2 = 0; i2 < hU2.bs.size() && i2 < 8; ++i2) {
            fz.a(graphics, ((hR)hU2.bs.elementAt(i2)).F(), n2);
            n2 += 13;
        }
        return n2;
    }

    void fS() {
        this.bT = false;
        this.in += 1;
        this.e = null;
        if (fF.a() == this.var_hN$a_a && this.b != null) {
            fF.a(this.b);
        } else {
            fF.b(this.var_hN$a_a);
        }
        this.b = null;
    }

    long h() {
        long l2;
        if (this.ap > (l2 = System.currentTimeMillis())) {
            return this.ap;
        }
        return l2 + (long)hV.lm * 60000L;
    }

    public static void bU(int n2) {
        if (hN.hN_a() != null) {
            fi.eL();
            fL.J("T\u1eaft Auto");
            return;
        }
        hN.bT(n2);
    }

    public static String q(int n2) {
        if (n2 == 16) {
            return "Nhi\u1ec7m v\u1ee5 h\u1eb1ng ng\u00e0y (L\u1ec5 h\u1ed9i)";
        }
        if (n2 == 17) {
            return "Nhi\u1ec7m v\u1ee5 Hugo";
        }
        for (int i2 = 0; i2 < al.length; ++i2) {
            if (al[i2] != n2) continue;
            return aq[i2];
        }
        return "";
    }

    static /* synthetic */ int b(hN hN2) {
        return hN2.hr;
    }

    boolean aM() {
        if (this.bT && fi.b() == this && (this.cU == 2 || this.cU == 3)) {
            return true;
        }
        return false;
    }

    static /* synthetic */ int int_a(hN hN2) {
        return hN2.in;
    }

    private void jv() {
        int n2;
        if ((n2 = hV.nx) == 0 && this.var_hU_a.fp) {
            n2 = 1;
        }
        long l2 = this.h();
        fr.B("NV th\u1eddi gian r\u1ea3nh t\u1edbi khi v\u1ec1 farm: " + (l2 - System.currentTimeMillis()) / 1000L + " s");
        switch (n2) {
            case 1: {
                this.am("Th\u1eddi gian r\u1ea3nh: X\u1ebfp kim c\u01b0\u01a1ng");
                hk hk2 = (hk)hk.j();
                ((hk)hk.j()).be = l2;
                this.a(hk2, 0, 0x1FFFFFFFFFFFFFFFL);
                this.eU = true;
                this.eV = false;
                return;
            }
            case 2: {
                this.am("Th\u1eddi gian r\u1ea3nh: \u0110\u1ee3i \u1edf khu nh\u00e0 \u1edf");
                this.U(21);
                this.bL = l2;
                this.cU = 6;
                return;
            }
            case 3: {
                this.am("Th\u1eddi gian r\u1ea3nh: Th\u1ea7n T\u00e0i");
                this.U(5);
                this.bL = l2;
                this.cU = 6;
                return;
            }
        }
        this.am("Th\u1eddi gian r\u1ea3nh: C\u00e2u c\u00e1");
        gK gK2 = gK.gK_a();
        gK2.h();
        gK2.ap = l2;
        gK2.du = true;
        this.a(gK2, 0, l2 - System.currentTimeMillis() + bJ);
        this.eU = true;
        this.eV = false;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Ti\u1ebfn \u0111\u1ed9: " + this.E(), n2);
        n2 += 14;
        if (this.gs.length() > 0) {
            fz.a(graphics, this.gs, n2);
            n2 += 14;
        }
        hN.a(graphics, this.var_hU_a, n2);
    }

    boolean m(long l2) {
        if (l2 >= this.ap) {
            return true;
        }
        return false;
    }

    public static int a(fh fh2) {
        if (fh2 instanceof hs) {
            String string = ((hs)fh2).B();
            int n2 = string.indexOf(58);
            int n3 = string.indexOf(47);
            if (n2 >= 0 && n3 > n2) {
                try {
                    return Integer.parseInt(string.substring(n2 + 1, n3).trim());
                }
                catch (Exception exception) {
                    return 0;
                }
            }
        }
        if (fh2 instanceof gK) {
            return ((gK)fh2).lq;
        }
        return fh2.int_u();
    }

    private void jt() {
        if (this.jR >= this.var_hU_a.bt.size()) {
            this.ju();
            return;
        }
        fU.f(bE);
        if (this.T()) {
            int n2 = this.var_hU_a.ah(this.jR);
            long l2 = System.currentTimeMillis();
            if (n2 == 0 && !this.m(l2)) {
                if (!this.fa) {
                    this.fa = true;
                    fr.B("NV nh\u00f3m N\u00f4ng tr\u1ea1i ch\u01b0a t\u1edbi gi\u1edd v\u1ec1 farm (c\u00f2n " + (this.ap - l2) / 1000L + " s): l\u00e0m nh\u00f3m k\u1ebf");
                }
                this.jR += 1;
                return;
            }
            if (n2 != 0 && this.m(l2)) {
                this.bW(n2);
                return;
            }
            if (n2 != 0 && this.V(n2)) {
                fr.B("NV b\u1ecf qua nh\u00f3m " + hU.s(n2) + ": l\u01b0\u1ee3t tr\u01b0\u1edbc kh\u00f4ng ra ti\u1ebfn \u0111\u1ed9, ch\u1edd sau l\u1ea7n v\u1ec1 farm");
                this.jR += 1;
                return;
            }
            this.mU = n2;
            this.mV = this.jR;
            this.na = this.var_hU_a.ag(n2);
            if (this.var_hU_a.a(n2, this) != 0) {
                this.jR += 1;
                this.cU = 4;
            }
        }
    }

    boolean aL() {
        for (int i2 = 0; i2 < this.var_hU_a.bt.size(); ++i2) {
            int n2 = this.var_hU_a.ah(i2);
            if (n2 == 0 || this.V(n2)) continue;
            return false;
        }
        return true;
    }

    public void b(fh fh2, int n2, long l2) {
        this.e = fh2;
        this.mX = n2;
        this.mY = fh2.int_u();
        long l3 = System.currentTimeMillis();
        this.bL = l3 + l2;
        this.nb = hN.a(fh2);
        this.bM = l3;
        this.eZ = false;
        this.eV = this.mU != 0 ? true : false;
        this.cU = 5;
    }

    final class a
    extends fF {
        private /* synthetic */ hN b;
        private a(hN hN2) {
            this.b = hN2;
        }

        @Override
        public boolean a(int n2, byte by2, String[] stringArray, String string, String string2) {
            if (!hN.boolean_a(this.b)) {
                return false;
            }
            hN.s(n2, string);
            if (this.b.aM() && string2 != null && string2.indexOf("- ") >= 0 && this.b.w(string2)) {
                return true;
            }
            return false;
        }

        @Override
        public void ac(int n2, int n3) {
            if (hN.boolean_a(this.b) && hN.b(this.b) == 16 && n2 == 25) {
                hN.void_a(this.b);
            }
        }

        @Override
        public boolean c(String string, String string2) {
            if (!hN.boolean_a(this.b)) {
                return false;
            }
            if (fi.b() == null) {
                this.b.fS();
                return false;
            }
            fr.B("NV h\u1ed9p \"" + string + "\" / " + string2);
            if (hN.b(this.b) == 16 && fi.b() == this.b && !this.b.aM() && (hN.x(string) || hN.y(string2))) {
                hN.a(this.b, 2);
            }
            if (this.b.aM() && this.b.w(string2)) {
                return true;
            }
            return false;
        }

        @Override
        public boolean g(String string) {
            if (hN.boolean_a(this.b) && string != null) {
                if (hX.h(string, "ho\u00e0n th\u00e0nh h\u1ebft chu\u1ed7i nhi\u1ec7m v\u1ee5")) {
                    this.b.am("\u0110\u00e3 h\u1ebft chu\u1ed7i nhi\u1ec7m v\u1ee5 h\u00f4m nay");
                    hN.b(this.b, 3);
                } else if (hX.h(string, "th\u1ebb quay s\u1ed1 mi\u1ec5n ph\u00ed")) {
                    hU.fg = false;
                    hU.fh = true;
                } else if (hX.h(string, "\u00f4 tr\u1ed1ng trong r\u01b0\u01a1ng")) {
                    hU.fi = true;
                } else if (hX.h(string, "R\u01b0\u01a1ng \u0111\u00e3 \u0111\u1ea7y") || hX.h(string, "R\u01b0\u01a1ng c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u1ea7y")) {
                    hU.dF = true;
                    hU.fi = true;
                }
            }
            return false;
        }

    }
}

