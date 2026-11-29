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
            fr.B("GHÉP nhận riêng từ " + string + " (" + n2 + "): " + string2);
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
            fr.B("GHÉP tự đồng ý kết bạn với ".concat(String.valueOf(n2)));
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
            fL.J("Đã tắt bot hỗ trợ nhiệm vụ");
        } else {
            fi.eL();
            fi.void_a(new a());
            fL.K("Đã bật bot hỗ trợ nhiệm vụ: ra Khu ngoại ô khu 10-11 chờ người cùng bản mod (gõ lại \"bot\" để tắt). Nhà riêng đừng đặt mật khẩu.");
        }
        return true;
    }

    public static boolean aQ() {
        if (hO.a.aO()) {
            return true;
        }
        if (!hO.a.R()) {
            fr.B("GHÉP chưa tới được Khu nhà ở");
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
            fr.B("GHÉP về nhà riêng: đã vào");
            return true;
        }
        hO.a.jz();
        fr.B("GHÉP về nhà riêng: chưa vào được");
        return false;
    }

    static String i(int n2) {
        if (n2 == 0) {
            return "Hôn người khác";
        }
        if (n2 == 1) {
            return "Đánh người khác";
        }
        if (n2 == 4) {
            return "Kết bạn";
        }
        return "Được người khác hôn";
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
                        fr.B("GHÉP nghe bot " + n2 + " đáp" + (n3 > 0 ? ", giới ".concat(String.valueOf(n3)) : ""));
                    }
                    return;
                }
            }
            if ("nst can bot".equals(string2) && fi.b() instanceof a) {
                fr.B("BOT nghe " + n2 + " hỏi tìm bot");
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
        fr.B("GHÉP ảnh nền nhà chưa nạp xong, chưa gửi -65");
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
            fr.B("BOT phục vụ " + this.nf + " xong: " + string);
            if (!this.fd && this.nf > 0) {
                hO.a.t(this.nf, "nst xong");
            }
            this.nj += 1;
            this.nf = -1;
            this.cU = 0;
        }

        @Override
        protected boolean boolean_b(String string) {
            if (string.indexOf("đang cần sự yên tĩnh") >= 0) {
                this.cf = System.currentTimeMillis() + bO;
                fr.B("BOT máy chủ báo hôn nhanh quá (" + string + "), lùi " + bO + " ms");
                return true;
            }
            return super.boolean_b(string);
        }

        void B(long l2) {
            if (hS.b(this.nf, "xong")) {
                this.ao("khách báo xong");
                return;
            }
            if (this.cV != null) {
                this.ao("máy chủ game từ chối: " + this.cV);
                return;
            }
            if (l2 >= this.cc) {
                this.ao("quá giờ");
                return;
            }
            if (!hS.x(this.nf) && l2 - (this.cc - bV) > 10000L) {
                this.ao("khách đã đi");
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
                fr.B("BOT bị rời Khu ngoại ô khu " + this.lD + ", quay lại");
                this.cU = 0;
                return;
            }
            if (fc && l2 - this.ce >= bX) {
                fc = false;
                this.ce = l2;
                hO.a.an("nstbot " + hO.a.J());
                fr.B("BOT đáp nstbot (giới " + hO.a.J() + ") ở khu " + this.lD);
            }
            if ((objectArray = hS.a("nha")) != null) {
                int n3 = (Integer)objectArray[0];
                int[] nArray = hS.e((String)objectArray[1]);
                i i2 = hS.d(n3);
                int n2 = nArray != null && nArray[2] > 0 ? nArray[2] : (i2 == null ? 0 : i2.var_byte_b);
                if (nArray == null || i2 == null || !hS.e(nArray[0], hO.a.J(), n2)) {
                    fr.B("BOT từ chối " + n3 + ": " + (nArray == null ? "lời nhờ sai" : (i2 == null ? "không đứng cùng khu" : "cùng giới không hôn được")));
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
                    fr.B("BOT nhận khách " + n3 + ": " + hS.i(this.ng) + " " + this.nh + ", về nhà riêng");
                    this.cU = 2;
                    return;
                }
                fr.B("BOT nhận khách " + n3 + ": " + hS.i(this.ng) + " " + this.nh + ", làm tại chỗ");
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
                    fr.B("BOT đứng ở Khu ngoại ô khu " + n2 + (this.ao == null ? "" : " chỗ " + this.ao[0] + "," + this.ao[1]));
                    hS.jE();
                    this.cU = 1;
                    return;
                }
                fr.B("BOT không vào được khu " + n2 + " (đầy hoặc lỗi), thử khu khác");
                this.lD = -1;
                if ((this.ne += 1) >= this.E.length) {
                    this.ne = 0;
                    this.cd = l2 + bW;
                }
            }
        }

        @Override
        public String toString() {
            return "Bot hỗ trợ nhiệm vụ";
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
                        this.ao("khách không vào nhà");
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
                fr.B("GHÉP chọn bot " + i3.var_java_lang_String_a + " (" + this.nm + ") ở khu " + fv.a.B());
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
            fr.B("GHÉP khu " + fv.a.B() + ": " + nArray.length + " bot đáp, không có bot hợp (" + hS.i(this.nk) + "), sang khu khác");
            this.cU = 0;
        }

        void aq(String string) {
            hO hO2;
            int n2;
            if ((n2 = (hO2 = hO.a).af(this.nm)) >= 0) {
                fr.B("GHÉP xoá bạn " + this.nm + " (vị trí " + n2 + ") " + string);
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
            fr.B("GHÉP xong: ".concat(String.valueOf(string)));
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
                    fr.B("GHÉP chưa bot nào đáp, hỏi lại");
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
                            fr.B("GHÉP bot " + this.nm + " đã về nhà, vào nhà bot");
                            this.cU = 4;
                            return;
                        }
                        fr.B("GHÉP bot " + this.nm + " sẵn sàng, hôn tại Khu ngoại ô");
                        this.cc = l2 + aa;
                        this.cU = 5;
                        return;
                    }
                    if (!hS.b(this.nm, "ban") && l2 < this.cc) break;
                    fr.B("GHÉP bot " + this.nm + " bận hoặc không trả lời, tìm bot khác");
                    this.bo.addElement(this.nm);
                    this.nm = -1;
                    this.cU = 2;
                    return;
                }
                case 4: {
                    if (!fE.u(21)) {
                        this.aj("không tới được Khu nhà ở");
                        return;
                    }
                    if (!hS.aR()) {
                        hO.a.jz();
                        this.aj("chưa nạp xong ảnh nền nhà");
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
                    this.aj("không vào được nhà bot " + this.nm);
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
                this.aj("đủ kết bạn " + this.nn + "/" + this.nl);
                return;
            }
            if (this.cV != null) {
                this.aj("máy chủ game từ chối: " + this.cV);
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
                        this.aq("trước khi kết");
                        this.np = 2;
                        return;
                    }
                    case 2: {
                        hO2.bZ(this.nm);
                        this.mx += 1;
                        fr.B("GHÉP gửi kết bạn " + this.nm + " lần " + this.mx + "/" + this.nl);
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
                this.aq("để kết lại");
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
                fr.B("GHÉP bot hôn mình lần " + this.no + "/" + this.nl);
                return false;
            }
            if (this.cU != 6) {
                return false;
            }
            if (n4 == -1) {
                this.cV = string;
                fr.B("GHÉP máy chủ từ chối: ".concat(String.valueOf(string)));
                return true;
            }
            int n5 = hO.a.y();
            if (n2 == n5 && n4 == this.am()) {
                this.nn += 1;
                this.cg = System.currentTimeMillis();
                fr.B("GHÉP máy chủ xác nhận " + hS.i(this.nk) + " lần " + this.nn + "/" + this.nl + " (đã gửi " + this.mx + ")");
            } else if (n2 == this.nm && n3 == n5 && n4 == 101) {
                this.no += 1;
            }
            return false;
        }

        void C(long l2) {
            if (this.aS()) {
                if (this.ne >= this.E.length) {
                    this.ap("quét Khu ngoại ô khu 10-11 không thấy bot rảnh");
                    return;
                }
                int n2 = this.ne;
                this.ne = n2 + 1;
                int n3 = this.E[n2];
                if (!hO.a.r(17, n3)) {
                    fr.B("GHÉP không vào được Khu ngoại ô khu " + n3 + " (đầy hoặc lỗi)");
                    return;
                }
                fU.f(bY);
                hS.jF();
                this.nq = 1;
                hO.a.an("nst can bot");
                fr.B("GHÉP hỏi bot ở Khu ngoại ô khu ".concat(String.valueOf(n3)));
                this.cc = System.currentTimeMillis() + bP;
                this.cU = 1;
            }
        }

        @Override
        protected boolean boolean_b(String string) {
            if (string.indexOf("đang cần sự yên tĩnh") >= 0) {
                this.cf = System.currentTimeMillis() + bO;
                fr.B("GHÉP máy chủ báo hôn nhanh quá (" + string + "), lùi " + bO + " ms");
                return true;
            }
            if (string.startsWith("Bạn đã ăn")) {
                fH.f.fR();
                return true;
            }
            if (string.startsWith("Bạn không thể đánh nhau") && string.indexOf("sức khỏe nhỏ hơn") != -1) {
                this.cu = true;
                return true;
            }
            if (this.nk == 4 && this.cU == 7 && string.indexOf("kết bạn quá nhiều") >= 0) {
                this.cV = string;
                return true;
            }
            return super.boolean_b(string);
        }

        @Override
        public String toString() {
            return "Nhiệm vụ ghép đôi: " + hS.i(this.nk);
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
                fr.B("GHÉP server báo sức khỏe dưới 5% giữa lúc " + hS.i(this.nk) + ": đi ăn bánh mỳ, Nhiệm vụ đọc lại tiến độ rồi làm nốt");
                String string = hA.C();
                this.aj(string != null ? string : "hết sức khỏe, đã ăn bánh mỳ, được " + this.int_u() + "/" + this.nl);
                return;
            }
            if (this.int_u() >= this.nl) {
                this.aj("đủ " + this.int_u() + "/" + this.nl);
                return;
            }
            if (this.cV != null) {
                this.aj("máy chủ game từ chối: " + this.cV);
                return;
            }
            if (l2 >= this.cc) {
                this.aj("quá giờ, được " + this.int_u() + "/" + this.nl);
                return;
            }
            if (this.nk == 2) {
                if (this.fe) {
                    this.aj("bot đã hôn xong, được hôn " + this.no + "/" + this.nl);
                    return;
                }
            } else if (this.mx - this.nn >= 3) {
                if (l2 - Math.max(this.cg, this.cf) > bb) {
                    this.aj("máy chủ game không xác nhận");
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
                fr.B("GHÉP gửi " + this.nm + ": xong");
                hO.a.t(this.nm, "nst xong");
            }
        }

        boolean aS() {
            if (!(this.ff || this.nk != 1 && this.nk != 0 || hE.a.N() >= 30)) {
                this.ff = true;
                fr.B("GHÉP sức khỏe " + hE.a.N() + " < 30: đi ăn bánh mỳ trước khi " + hS.i(this.nk));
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

