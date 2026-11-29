package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;

public final class hS {
    static long bP;
    static Random b;
    static long bY;
    static long aa;
    static long bR;
    static volatile boolean fc;
    static long bX;
    static long bb;
    private static long cb;
    private static final Vector bq;
    static long bW;
    private static final Hashtable B;
    private static final Vector br;
    static long bV;
    static long W;
    private static long bS;
    static long bT;
    static long aR;
    private static long ca;
    static volatile long bZ;
    static long bU;
    static long bQ;
    static long bO;
    static {
        W = 1000L;
        bO = 3000L;
        bP = 4000L;
        bQ = 60000L;
        aa = 90000L;
        bR = 180000L;
        bb = 5000L;
        bS = 600000L;
        bT = 1000L;
        aR = 2000L;
        bU = 90000L;
        bV = 240000L;
        bW = 10000L;
        bX = 2000L;
        bY = 1500L;
        b = new Random();
        bq = new Vector();
        br = new Vector();
        B = new Hashtable();
        ca = 15000L;
        cb = 20000L;
    }

    public static boolean b(int n2, String string, String string2) {
        if (fV.a(n2, string, string2)) {
            return true;
        }
        if (string2 != null && string2.startsWith("nst ")) {
            fr.B("GH\u00c9P nh\u1eadn ri\u00eang t\u1eeb " + string + " (" + n2 + "): " + string2);
            Vector vector = bq;
            synchronized (vector) {
                Object[] objectArray = new Object[2];
                objectArray[0] = n2;
                objectArray[1] = string2.substring(4).trim();
                bq.addElement(objectArray);
            }
            return true;
        }
        return false;
    }

    static int[] h() {
        int n2 = b.nextInt(2);
        int[] nArray = new int[2];
        for (int i2 = 0; i2 < 2; ++i2) {
            nArray[i2] = 10 + (n2 + i2) % 2;
        }
        return nArray;
    }

    public static boolean W(int n2) {
        fh fh2;
        boolean bl2;
        if (bl2 = (fh2 = fi.b()) instanceof a || fh2 instanceof b && ((b)fh2).nk == 4 && ((b)fh2).nm == n2 ? true : false) {
            fr.B("GH\u00c9P t\u1ef1 \u0111\u1ed3ng \u00fd k\u1ebft b\u1ea1n v\u1edbi ".concat(String.valueOf(n2)));
            hO.a.cb(n2);
        }
        return bl2;
    }

    static int[] e(String string) {
        String[] stringArray;
        if ((stringArray = app.hY.a(string, (char)32)).length >= 3 && "nha".equals(stringArray[0])) {
            try {
                int[] nArray = new int[3];
                nArray[0] = Integer.parseInt(stringArray[1]);
                nArray[1] = Integer.parseInt(stringArray[2]);
                nArray[2] = stringArray.length >= 4 ? hS.f(stringArray[3], -1) : -1;
                return nArray;
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public static boolean d(String string) {
        if (string == null || !"bot".equalsIgnoreCase(string.trim())) {
            return false;
        }
        if (fi.b() instanceof a) {
            fi.eL();
            fL.J("\u0110\u00e3 t\u1eaft bot h\u1ed7 tr\u1ee3 nhi\u1ec7m v\u1ee5");
        } else {
            fi.eL();
            fi.void_a(new a());
            fL.K("\u0110\u00e3 b\u1eadt bot h\u1ed7 tr\u1ee3 nhi\u1ec7m v\u1ee5: ra Khu ngo\u1ea1i \u00f4 khu 10-11 ch\u1edd ng\u01b0\u1eddi c\u00f9ng b\u1ea3n mod (g\u00f5 l\u1ea1i \"bot\" \u0111\u1ec3 t\u1eaft). Nh\u00e0 ri\u00eang \u0111\u1eebng \u0111\u1eb7t m\u1eadt kh\u1ea9u.");
        }
        return true;
    }

    public static boolean aQ() {
        if (hO.a.aO()) {
            return true;
        }
        if (!hO.a.R()) {
            fr.B("GH\u00c9P ch\u01b0a t\u1edbi \u0111\u01b0\u1ee3c Khu nh\u00e0 \u1edf");
            return false;
        }
        if (!hS.aR()) {
            hO.a.jz();
            return false;
        }
        hO.a.jy();
        long l2 = System.currentTimeMillis() + ca;
        while (!hO.a.aO() && System.currentTimeMillis() < l2) {
            fU.f(100L);
        }
        if (hO.a.aO()) {
            fr.B("GH\u00c9P v\u1ec1 nh\u00e0 ri\u00eang: \u0111\u00e3 v\u00e0o");
            return true;
        }
        hO.a.jz();
        fr.B("GH\u00c9P v\u1ec1 nh\u00e0 ri\u00eang: ch\u01b0a v\u00e0o \u0111\u01b0\u1ee3c");
        return false;
    }

    static String i(int n2) {
        if (n2 == 0) {
            return "H\u00f4n ng\u01b0\u1eddi kh\u00e1c";
        }
        if (n2 == 1) {
            return "\u0110\u00e1nh ng\u01b0\u1eddi kh\u00e1c";
        }
        if (n2 == 4) {
            return "K\u1ebft b\u1ea1n";
        }
        return "\u0110\u01b0\u1ee3c ng\u01b0\u1eddi kh\u00e1c h\u00f4n";
    }

    static boolean e(int n2, int n3, int n4) {
        if (n2 == 1 || n2 == 4 || n3 != n4 && (n3 == 1 || n3 == 2) && (n4 == 1 || n4 == 2)) {
            return true;
        }
        return false;
    }

    static boolean x(int n2) {
        if (hS.d(n2) != null) {
            return true;
        }
        return false;
    }

    static Object[] a(String string) {
        Vector vector = bq;
        synchronized (vector) {
            for (int i2 = 0; i2 < bq.size(); ++i2) {
                Object[] objectArray = (Object[])bq.elementAt(i2);
                if (!((String)objectArray[1]).startsWith(string)) continue;
                bq.removeElementAt(i2);
                return objectArray;
            }
            return null;
        }
    }

    static i d(int n2) {
        Vector vector = fv.a.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i) || ((i)e2).ag != n2) continue;
            return (i)e2;
        }
        return null;
    }

    public static boolean n(long l2) {
        if (bZ == 0L || l2 - bZ >= bS) {
            return true;
        }
        return false;
    }

    static int f(String string, int n2) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n2;
        }
    }

    public static void u(int n2, String string) {
        if (string != null && n2 != hO.a.y()) {
            String string2 = string.trim();
            if ("nstbot".equals(string2) || string2.startsWith("nstbot ")) {
                int n3 = string2.length() > 6 ? hS.f(string2.substring(6).trim(), -1) : -1;
                Vector vector = br;
                synchronized (vector) {
                    Integer n4 = n2;
                    if (n3 == 1 || n3 == 2) {
                        B.put(n4, n3);
                    }
                    if (!br.contains(n4)) {
                        br.addElement(n4);
                        fr.B("GH\u00c9P nghe bot " + n2 + " \u0111\u00e1p" + (n3 > 0 ? ", gi\u1edbi ".concat(String.valueOf(n3)) : ""));
                    }
                    return;
                }
            }
            if ("nst can bot".equals(string2) && fi.b() instanceof a) {
                fr.B("BOT nghe " + n2 + " h\u1ecfi t\u00ecm bot");
                fc = true;
            }
        }
    }

    static void jF() {
        Vector vector = br;
        synchronized (vector) {
            br.removeAllElements();
            B.clear();
            return;
        }
    }

    static boolean b(int n2, String string) {
        Vector vector = bq;
        synchronized (vector) {
            for (int i2 = 0; i2 < bq.size(); ++i2) {
                Object[] objectArray = (Object[])bq.elementAt(i2);
                if ((Integer)objectArray[0] != n2 || !string.equals(objectArray[1])) continue;
                bq.removeElementAt(i2);
                return true;
            }
            return false;
        }
    }

    static int a(int n2, i i2) {
        Vector vector = br;
        synchronized (vector) {
            Integer n3 = (Integer)B.get(n2);
            return n3 != null ? n3 : (i2 == null ? 0 : (int)i2.var_byte_b);
        }
    }

    static void jE() {
        Vector vector = bq;
        synchronized (vector) {
            bq.removeAllElements();
            return;
        }
    }

    static boolean aR() {
        long l2 = System.currentTimeMillis() + cb;
        while (!hO.a.aN() && System.currentTimeMillis() < l2) {
            fU.f(100L);
        }
        if (hO.a.aN()) {
            return true;
        }
        fr.B("GH\u00c9P \u1ea3nh n\u1ec1n nh\u00e0 ch\u01b0a n\u1ea1p xong, ch\u01b0a g\u1eedi -65");
        return false;
    }

    static int[] g() {
        Vector vector = br;
        synchronized (vector) {
            int[] nArray = new int[br.size()];
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                nArray[i2] = (Integer)br.elementAt(i2);
            }
            return nArray;
        }
    }

    public static final class a
    extends fh {
        private boolean fd;
        private long cc;
        private int cU;
        private int ne;
        private volatile String cV;
        private long ce;
        private int lD = -1;
        private int[] E;
        private int[] ao;
        private int nf = -1;
        private int nh;
        private long cf;
        private int mx;
        private int nj;
        private long cd;
        private int ng;
        private volatile int ni;
        static {
        }

        void ao(String string) {
            fr.B("BOT ph\u1ee5c v\u1ee5 " + this.nf + " xong: " + string);
            if (!this.fd && this.nf > 0) {
                hO.a.t(this.nf, "nst xong");
            }
            this.nj += 1;
            this.nf = -1;
            this.cU = 0;
        }

        @Override
        protected boolean boolean_b(String string) {
            if (string.indexOf("\u0111ang c\u1ea7n s\u1ef1 y\u00ean t\u0129nh") >= 0) {
                this.cf = System.currentTimeMillis() + bO;
                fr.B("BOT m\u00e1y ch\u1ee7 b\u00e1o h\u00f4n nhanh qu\u00e1 (" + string + "), l\u00f9i " + bO + " ms");
                return true;
            }
            return super.boolean_b(string);
        }

        void B(long l2) {
            if (hS.b(this.nf, "xong")) {
                this.ao("kh\u00e1ch b\u00e1o xong");
                return;
            }
            if (this.cV != null) {
                this.ao("m\u00e1y ch\u1ee7 game t\u1eeb ch\u1ed1i: " + this.cV);
                return;
            }
            if (l2 >= this.cc) {
                this.ao("qu\u00e1 gi\u1edd");
                return;
            }
            if (!hS.x(this.nf) && l2 - (this.cc - bV) > 10000L) {
                this.ao("kh\u00e1ch \u0111\u00e3 \u0111i");
                return;
            }
            if (this.ng == 2) {
                if (this.ni >= this.nh) {
                    if (!this.fd) {
                        this.fd = true;
                        hO.a.t(this.nf, "nst xong");
                        return;
                    }
                } else if (l2 >= this.cf && this.mx - this.ni < 3) {
                    hE.a.ae(this.nf, 101);
                    this.mx += 1;
                    this.cf = l2 + bO;
                }
            }
        }

        void n(long l2) {
            Object[] objectArray;
            fv fv2;
            if ((fv2 = fv.a).w() != 17 || fv2.B() != this.lD) {
                fr.B("BOT b\u1ecb r\u1eddi Khu ngo\u1ea1i \u00f4 khu " + this.lD + ", quay l\u1ea1i");
                this.cU = 0;
                return;
            }
            if (fc && l2 - this.ce >= bX) {
                fc = false;
                this.ce = l2;
                hO.a.an("nstbot " + hO.a.J());
                fr.B("BOT \u0111\u00e1p nstbot (gi\u1edbi " + hO.a.J() + ") \u1edf khu " + this.lD);
            }
            if ((objectArray = hS.a("nha")) != null) {
                int n3 = (Integer)objectArray[0];
                int[] nArray = hS.e((String)objectArray[1]);
                i i2 = hS.d(n3);
                int n2 = nArray != null && nArray[2] > 0 ? nArray[2] : (i2 == null ? 0 : i2.var_byte_b);
                if (nArray == null || i2 == null || !hS.e(nArray[0], hO.a.J(), n2)) {
                    fr.B("BOT t\u1eeb ch\u1ed1i " + n3 + ": " + (nArray == null ? "l\u1eddi nh\u1edd sai" : (i2 == null ? "kh\u00f4ng \u0111\u1ee9ng c\u00f9ng khu" : "c\u00f9ng gi\u1edbi kh\u00f4ng h\u00f4n \u0111\u01b0\u1ee3c")));
                    hO.a.t(n3, "nst ban");
                    return;
                }
                this.nf = n3;
                this.ng = nArray[0];
                this.nh = Math.min(nArray[1], 50);
                this.ni = 0;
                this.mx = 0;
                this.fd = false;
                this.cV = null;
                if (this.ng == 1) {
                    fr.B("BOT nh\u1eadn kh\u00e1ch " + n3 + ": " + hS.i(this.ng) + " " + this.nh + ", v\u1ec1 nh\u00e0 ri\u00eang");
                    this.cU = 2;
                    return;
                }
                fr.B("BOT nh\u1eadn kh\u00e1ch " + n3 + ": " + hS.i(this.ng) + " " + this.nh + ", l\u00e0m t\u1ea1i ch\u1ed7");
                hO.a.t(n3, "nst vao");
                this.cc = l2 + bV;
                this.cU = 4;
            }
        }

        @Override
        public boolean s() {
            return true;
        }

        void jG() {
            Object[] objectArray;
            while ((objectArray = hS.a("nha")) != null) {
                int n2 = (Integer)objectArray[0];
                if (n2 == this.nf) continue;
                hO.a.t(n2, "nst ban");
            }
        }

        void A(long l2) {
            if (l2 >= this.cd) {
                int n2;
                if (this.lD > 0 && fv.a.w() == 17 && fv.a.B() == this.lD && this.ao != null) {
                    hO.a.ax(this.ao[0], this.ao[1]);
                    this.cU = 1;
                    return;
                }
                int n3 = n2 = this.lD > 0 ? this.lD : this.E[this.ne];
                if (hO.a.r(17, n2)) {
                    this.lD = n2;
                    fU.f(bY);
                    this.ao = hO.a.a(b);
                    if (this.ao != null) {
                        hO.a.ax(this.ao[0], this.ao[1]);
                    }
                    fr.B("BOT \u0111\u1ee9ng \u1edf Khu ngo\u1ea1i \u00f4 khu " + n2 + (this.ao == null ? "" : " ch\u1ed7 " + this.ao[0] + "," + this.ao[1]));
                    hS.jE();
                    this.cU = 1;
                    return;
                }
                fr.B("BOT kh\u00f4ng v\u00e0o \u0111\u01b0\u1ee3c khu " + n2 + " (\u0111\u1ea7y ho\u1eb7c l\u1ed7i), th\u1eed khu kh\u00e1c");
                this.lD = -1;
                if ((this.ne += 1) >= this.E.length) {
                    this.ne = 0;
                    this.cd = l2 + bW;
                }
            }
        }

        @Override
        public String toString() {
            return "Bot h\u1ed7 tr\u1ee3 nhi\u1ec7m v\u1ee5";
        }

        @Override
        protected void eB() {
            long l2 = System.currentTimeMillis();
            fv fv2 = fv.a;
            this.eG();
            if (!fv2.L()) {
                if (this.cU != 1 && this.cU != 0) {
                    this.jG();
                }
                switch (this.cU) {
                    case 0: {
                        this.A(l2);
                        return;
                    }
                    case 1: {
                        this.n(l2);
                        return;
                    }
                    case 2: {
                        if (hS.aQ()) {
                            hO.a.t(this.nf, "nst vao");
                            this.cc = l2 + bU;
                            this.cU = 3;
                            return;
                        }
                        hO.a.t(this.nf, "nst ban");
                        this.nf = -1;
                        this.cU = 0;
                        return;
                    }
                    case 3: {
                        if (!hO.a.aO()) {
                            hS.aQ();
                            return;
                        }
                        if (hS.x(this.nf)) {
                            this.cc = l2 + bV;
                            this.cU = 4;
                            return;
                        }
                        if (l2 < this.cc) break;
                        this.ao("kh\u00e1ch kh\u00f4ng v\u00e0o nh\u00e0");
                        return;
                    }
                    case 4: {
                        this.B(l2);
                    }
                }
            }
        }

        @Override
        public void eE() {
            super.eE();
            this.cU = 0;
            this.lD = -1;
            this.E = hS.h();
            this.ne = 0;
            this.nf = -1;
            fc = false;
            hS.jE();
            fB.cj = true;
        }

        @Override
        protected void eC() {
            if (this.nf > 0 && !this.fd) {
                hO.a.t(this.nf, "nst xong");
            }
        }

        @Override
        public int int_u() {
            return this.nj;
        }

        @Override
        protected boolean a(int n2, int n3, int n4, String string) {
            if (this.cU != 4) {
                return false;
            }
            if (n4 == -1) {
                this.cV = string;
                return true;
            }
            if (n2 == hO.a.y() && n3 == this.nf && n4 == 101) {
                this.ni += 1;
            }
            return false;
        }
    }

    public static final class b
    extends fh {
        private boolean fd;
        private volatile String cV;
        private long cf;
        private int nq;
        private long cg;
        private int cU;
        private String gg = "";
        int nm;
        private int[] E;
        private Vector bo = new Vector();
        private int np;
        private long ch;
        private int mx;
        private volatile int no;
        private int nl;
        private long cc;
        private boolean fe;
        private volatile int nn;
        private int ne;
        final int nk;
        private volatile boolean cu;
        private boolean ff;

        public b(int n2, int n3) {
            this.nm = -1;
            this.nk = n2;
            this.nl = n3;
        }

        static {
        }

        @Override
        public void eE() {
            super.eE();
            this.cU = 0;
            this.E = hS.h();
            this.ne = 0;
            this.bo.removeAllElements();
            this.nm = -1;
            this.nn = 0;
            this.no = 0;
            this.mx = 0;
            this.fd = false;
            this.fe = false;
            this.cV = null;
            this.cu = false;
            this.ff = false;
            this.np = 0;
            hS.jE();
        }

        void D(long l2) {
            int[] nArray = hS.g();
            int n2 = hO.a.J();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                i i3 = hS.d(nArray[i2]);
                if (i3 == null || this.bo.contains(new Integer(nArray[i2])) || !hS.e(this.nk, n2, hS.a(nArray[i2], i3))) continue;
                this.nm = nArray[i2];
                fr.B("GH\u00c9P ch\u1ecdn bot " + i3.var_java_lang_String_a + " (" + this.nm + ") \u1edf khu " + fv.a.B());
                if (this.nk == 4) {
                    this.np = 0;
                    this.ch = 0L;
                    this.cU = 7;
                    return;
                }
                hS.jE();
                hO.a.t(this.nm, "nst nha " + this.nk + " " + this.nl + " " + n2);
                this.cc = l2 + bQ;
                this.cU = 3;
                return;
            }
            fr.B("GH\u00c9P khu " + fv.a.B() + ": " + nArray.length + " bot \u0111\u00e1p, kh\u00f4ng c\u00f3 bot h\u1ee3p (" + hS.i(this.nk) + "), sang khu kh\u00e1c");
            this.cU = 0;
        }

        void aq(String string) {
            hO hO2;
            int n2;
            if ((n2 = (hO2 = hO.a).af(this.nm)) >= 0) {
                fr.B("GH\u00c9P xo\u00e1 b\u1ea1n " + this.nm + " (v\u1ecb tr\u00ed " + n2 + ") " + string);
                hO2.ca(n2);
            }
            hO2.jx();
        }

        int am() {
            if (this.nk == 1) {
                return 100;
            }
            return 101;
        }

        void aj(String string) {
            this.gg = string;
            fr.B("GH\u00c9P xong: ".concat(String.valueOf(string)));
            this.jH();
            fi.eJ();
        }

        @Override
        protected void eB() {
            long l2 = System.currentTimeMillis();
            switch (this.cU) {
                case 0: {
                    this.C(l2);
                    return;
                }
                case 1: {
                    this.eG();
                    if (l2 >= this.cc) {
                        this.cU = 2;
                        return;
                    }
                    if (this.nq != 1 || hS.g().length != 0 || this.cc - l2 >= bP / 2L) break;
                    this.nq = 2;
                    hO.a.an("nst can bot");
                    fr.B("GH\u00c9P ch\u01b0a bot n\u00e0o \u0111\u00e1p, h\u1ecfi l\u1ea1i");
                    return;
                }
                case 2: {
                    this.D(l2);
                    return;
                }
                case 3: {
                    this.eG();
                    if (hS.b(this.nm, "vao")) {
                        if (this.nk == 1) {
                            fr.B("GH\u00c9P bot " + this.nm + " \u0111\u00e3 v\u1ec1 nh\u00e0, v\u00e0o nh\u00e0 bot");
                            this.cU = 4;
                            return;
                        }
                        fr.B("GH\u00c9P bot " + this.nm + " s\u1eb5n s\u00e0ng, h\u00f4n t\u1ea1i Khu ngo\u1ea1i \u00f4");
                        this.cc = l2 + aa;
                        this.cU = 5;
                        return;
                    }
                    if (!hS.b(this.nm, "ban") && l2 < this.cc) break;
                    fr.B("GH\u00c9P bot " + this.nm + " b\u1eadn ho\u1eb7c kh\u00f4ng tr\u1ea3 l\u1eddi, t\u00ecm bot kh\u00e1c");
                    this.bo.addElement(this.nm);
                    this.nm = -1;
                    this.cU = 2;
                    return;
                }
                case 4: {
                    if (!fE.u(21)) {
                        this.aj("kh\u00f4ng t\u1edbi \u0111\u01b0\u1ee3c Khu nh\u00e0 \u1edf");
                        return;
                    }
                    if (!hS.aR()) {
                        hO.a.jz();
                        this.aj("ch\u01b0a n\u1ea1p xong \u1ea3nh n\u1ec1n nh\u00e0");
                        return;
                    }
                    hO.a.cc(this.nm);
                    this.cc = System.currentTimeMillis() + aa;
                    this.cU = 5;
                    return;
                }
                case 5: {
                    if (hS.x(this.nm)) {
                        this.eG();
                        this.cc = l2 + bR;
                        this.cU = 6;
                        return;
                    }
                    if (l2 < this.cc) break;
                    this.aj("kh\u00f4ng v\u00e0o \u0111\u01b0\u1ee3c nh\u00e0 bot " + this.nm);
                    return;
                }
                case 6: {
                    this.E(l2);
                    return;
                }
                case 7: {
                    this.F(l2);
                }
            }
        }

        @Override
        public int int_u() {
            if (this.nk == 2) {
                return this.no;
            }
            return this.nn;
        }

        void F(long l2) {
            if (this.nn >= this.nl) {
                this.aj("\u0111\u1ee7 k\u1ebft b\u1ea1n " + this.nn + "/" + this.nl);
                return;
            }
            if (this.cV != null) {
                this.aj("m\u00e1y ch\u1ee7 game t\u1eeb ch\u1ed1i: " + this.cV);
                return;
            }
            if (l2 >= this.ch) {
                hO hO2 = hO.a;
                switch (this.np) {
                    case 0: {
                        hO2.jw();
                        this.ch = l2 + bT;
                        this.np = 1;
                        return;
                    }
                    case 1: {
                        this.aq("tr\u01b0\u1edbc khi k\u1ebft");
                        this.np = 2;
                        return;
                    }
                    case 2: {
                        hO2.bZ(this.nm);
                        this.mx += 1;
                        fr.B("GH\u00c9P g\u1eedi k\u1ebft b\u1ea1n " + this.nm + " l\u1ea7n " + this.mx + "/" + this.nl);
                        this.ch = l2 + aR;
                        this.np = 3;
                        return;
                    }
                    case 3: {
                        hO2.jw();
                        this.ch = l2 + aR;
                        this.np = 4;
                        return;
                    }
                }
                this.aq("\u0111\u1ec3 k\u1ebft l\u1ea1i");
                this.nn += 1;
                this.eG();
                this.np = 2;
            }
        }

        @Override
        protected void eC() {
            this.jH();
        }

        @Override
        protected boolean a(int n2, int n3, int n4, String string) {
            if (this.nk == 2 && this.nm > 0 && n4 == 101 && n2 == this.nm && n3 == hO.a.y()) {
                this.no += 1;
                fr.B("GH\u00c9P bot h\u00f4n m\u00ecnh l\u1ea7n " + this.no + "/" + this.nl);
                return false;
            }
            if (this.cU != 6) {
                return false;
            }
            if (n4 == -1) {
                this.cV = string;
                fr.B("GH\u00c9P m\u00e1y ch\u1ee7 t\u1eeb ch\u1ed1i: ".concat(String.valueOf(string)));
                return true;
            }
            int n5 = hO.a.y();
            if (n2 == n5 && n4 == this.am()) {
                this.nn += 1;
                this.cg = System.currentTimeMillis();
                fr.B("GH\u00c9P m\u00e1y ch\u1ee7 x\u00e1c nh\u1eadn " + hS.i(this.nk) + " l\u1ea7n " + this.nn + "/" + this.nl + " (\u0111\u00e3 g\u1eedi " + this.mx + ")");
            } else if (n2 == this.nm && n3 == n5 && n4 == 101) {
                this.no += 1;
            }
            return false;
        }

        void C(long l2) {
            if (this.aS()) {
                if (this.ne >= this.E.length) {
                    this.ap("qu\u00e9t Khu ngo\u1ea1i \u00f4 khu 10-11 kh\u00f4ng th\u1ea5y bot r\u1ea3nh");
                    return;
                }
                int n2 = this.ne;
                this.ne = n2 + 1;
                int n3 = this.E[n2];
                if (!hO.a.r(17, n3)) {
                    fr.B("GH\u00c9P kh\u00f4ng v\u00e0o \u0111\u01b0\u1ee3c Khu ngo\u1ea1i \u00f4 khu " + n3 + " (\u0111\u1ea7y ho\u1eb7c l\u1ed7i)");
                    return;
                }
                fU.f(bY);
                hS.jF();
                this.nq = 1;
                hO.a.an("nst can bot");
                fr.B("GH\u00c9P h\u1ecfi bot \u1edf Khu ngo\u1ea1i \u00f4 khu ".concat(String.valueOf(n3)));
                this.cc = System.currentTimeMillis() + bP;
                this.cU = 1;
            }
        }

        @Override
        protected boolean boolean_b(String string) {
            if (string.indexOf("\u0111ang c\u1ea7n s\u1ef1 y\u00ean t\u0129nh") >= 0) {
                this.cf = System.currentTimeMillis() + bO;
                fr.B("GH\u00c9P m\u00e1y ch\u1ee7 b\u00e1o h\u00f4n nhanh qu\u00e1 (" + string + "), l\u00f9i " + bO + " ms");
                return true;
            }
            if (string.startsWith("B\u1ea1n \u0111\u00e3 \u0103n")) {
                fH.f.fR();
                return true;
            }
            if (string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 \u0111\u00e1nh nhau") && string.indexOf("s\u1ee9c kh\u1ecfe nh\u1ecf h\u01a1n") != -1) {
                this.cu = true;
                return true;
            }
            if (this.nk == 4 && this.cU == 7 && string.indexOf("k\u1ebft b\u1ea1n qu\u00e1 nhi\u1ec1u") >= 0) {
                this.cV = string;
                return true;
            }
            return super.boolean_b(string);
        }

        @Override
        public String toString() {
            return "Nhi\u1ec7m v\u1ee5 gh\u00e9p \u0111\u00f4i: " + hS.i(this.nk);
        }

        void ap(String string) {
            bZ = System.currentTimeMillis();
            this.aj(string);
        }

        void E(long l2) {
            if (hS.b(this.nm, "xong")) {
                this.fe = true;
            }
            if (this.cu) {
                this.jH();
                fr.B("GH\u00c9P server b\u00e1o s\u1ee9c kh\u1ecfe d\u01b0\u1edbi 5% gi\u1eefa l\u00fac " + hS.i(this.nk) + ": \u0111i \u0103n b\u00e1nh m\u1ef3, Nhi\u1ec7m v\u1ee5 \u0111\u1ecdc l\u1ea1i ti\u1ebfn \u0111\u1ed9 r\u1ed3i l\u00e0m n\u1ed1t");
                String string = hA.C();
                this.aj(string != null ? string : "h\u1ebft s\u1ee9c kh\u1ecfe, \u0111\u00e3 \u0103n b\u00e1nh m\u1ef3, \u0111\u01b0\u1ee3c " + this.int_u() + "/" + this.nl);
                return;
            }
            if (this.int_u() >= this.nl) {
                this.aj("\u0111\u1ee7 " + this.int_u() + "/" + this.nl);
                return;
            }
            if (this.cV != null) {
                this.aj("m\u00e1y ch\u1ee7 game t\u1eeb ch\u1ed1i: " + this.cV);
                return;
            }
            if (l2 >= this.cc) {
                this.aj("qu\u00e1 gi\u1edd, \u0111\u01b0\u1ee3c " + this.int_u() + "/" + this.nl);
                return;
            }
            if (this.nk == 2) {
                if (this.fe) {
                    this.aj("bot \u0111\u00e3 h\u00f4n xong, \u0111\u01b0\u1ee3c h\u00f4n " + this.no + "/" + this.nl);
                    return;
                }
            } else if (this.mx - this.nn >= 3) {
                if (l2 - Math.max(this.cg, this.cf) > bb) {
                    this.aj("m\u00e1y ch\u1ee7 game kh\u00f4ng x\u00e1c nh\u1eadn");
                    return;
                }
            } else if (l2 >= this.cf) {
                hE.a.ae(this.nm, this.am());
                this.mx += 1;
                this.eG();
                this.cf = l2 + (this.nk == 1 ? W : bO);
            }
        }

        void jH() {
            if (!this.fd && this.nm > 0) {
                this.fd = true;
                fr.B("GH\u00c9P g\u1eedi " + this.nm + ": xong");
                hO.a.t(this.nm, "nst xong");
            }
        }

        boolean aS() {
            if (!(this.ff || this.nk != 1 && this.nk != 0 || hE.a.N() >= 30)) {
                this.ff = true;
                fr.B("GH\u00c9P s\u1ee9c kh\u1ecfe " + hE.a.N() + " < 30: \u0111i \u0103n b\u00e1nh m\u1ef3 tr\u01b0\u1edbc khi " + hS.i(this.nk));
                String string = hA.C();
                if (string != null) {
                    this.aj(string);
                    return false;
                }
            }
            return true;
        }
    }
}

