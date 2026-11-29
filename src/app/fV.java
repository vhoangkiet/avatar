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
                fV.this.B("popup -77 id=" + n2 + " kiểu=" + by2 + ": " + string + " | nút: " + fV.a(stringArray));
                return false;
            }

            @Override
            public boolean g(String string) {
                fV.this.B("chữ server: ".concat(String.valueOf(string)));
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
        stringArray[0] = "tìm vợ/chồng";
        stringArray[1] = "chờ giờ";
        stringArray[2] = "về Khu cưới";
        stringArray[3] = "cập nhật nhiệm vụ";
        stringArray[4] = "hỏi chủ hôn";
        stringArray[5] = "chờ danh sách";
        stringArray[6] = "làm việc";
        stringArray[7] = "quay lại Khu cưới";
        stringArray[8] = "nhắn tin";
        stringArray[9] = "câu cá";
        stringArray[10] = "về nhà";
        stringArray[11] = "chờ vợ vào nhà";
        stringArray[12] = "đánh/hôn/mua";
        stringArray[13] = "chăm sóc farm vợ";
        stringArray[14] = "ra Khu ngoại ô";
        stringArray[15] = "chờ vợ tới";
        stringArray[16] = "tặng quà";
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
                this.B("tiến độ " + d2.fD + " không tăng sau khi làm (" + d2.jK + "/" + d2.jL + "), lần " + this.J[i2]);
                if (this.J[i2] < (i2 != 5 && i2 != 6 ? 2 : 1)) continue;
                string = "đã làm \"" + d2.fD + "\" mà tiến độ vẫn " + d2.jK + "/" + d2.jL;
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
                fV2.B("tắt");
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
                this.B("gửi lại vợ vì chưa trả lời: " + this.fu);
                fV fV2 = this;
                fV2.N(fV2.fu);
            }
            if (this.cU == 9 && this.jb == 2 && this.jo + this.jq >= this.jp) {
                this.B("đủ cá " + this.jo + " của mình + " + this.jq + " của vợ / " + this.jp + ", lấy lại quyền");
                this.var_fW_a.d(this);
                return;
            }
            if (this.cU == 1 && this.jb == 1 && l2 >= this.Q) {
                this.B("tới giờ làm nhiệm vụ, lấy lại quyền");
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
            fV2.B("gói -81 \"" + string + "\" tiêu đề \"" + a2.p + "\" id=" + a2.fq + " trang=" + a2.jC + ":" + stringBuffer + " | nút: " + fV.a(a2.aa));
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
            this.B("dừng vì không thấy vợ/chồng trong danh sách bạn");
            this.var_fW_a.K("Không tìm thấy vợ hoặc chồng trong danh sách bạn bè!");
            this.var_fW_a.eL();
            fV.fS();
            return;
        }
        this.ja = (Integer)objectArray[0];
        this.fs = (String)objectArray[1];
        this.ah = this.var_fW_a.c();
        this.B("vợ/chồng: " + this.fs + " (" + this.ja + ")");
        if (this.cs) {
            this.l(fX.a("DONE", this.ft, this.fs) == 1 ? 1 : 0);
            this.l(1, "");
            return;
        }
        this.l(20, "");
    }

    @Override
    public String toString() {
        return "Nhiệm vụ cặp đôi";
    }

    public static void fW() {
        fV fV2;
        if ((fV2 = fV.fV_a()) != null) {
            fV2.ap = fV2.var_fW_a.long_d();
            fV2.B("farm xong, hẹn về farm sau " + (fV2.ap - fV2.var_fW_a.c()) / 1000L + " s");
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
                this.B("server từ chối đánh/hôn: ".concat(String.valueOf(string)));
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
                    this.l(2, "tới giờ");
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
                this.l(7, "hết hàng đợi");
                return;
            }
            case 7: {
                if (this.boolean_g(l2)) break;
                if (this.I() == 1) {
                    this.S("Đã xong nhiệm vụ hôm nay");
                    return;
                }
                this.a(l2, 1);
                return;
            }
            case 8: {
                if (this.fv == null && l2 < this.ak && !this.f(l2)) break;
                if (this.fv == null) {
                    this.B("vợ chưa trả lời tin nhắn, làm việc kế");
                }
                this.h(l2);
                return;
            }
            case 9: {
                if (n2 == 2) {
                    int n4 = this.jo + this.jq;
                    this.B((n4 >= this.jp ? "câu cá xong " : "auto câu cá trả quyền khi mới ") + n4 + "/" + this.jp + " (mình " + this.jo + ", vợ " + this.jq + ")");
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
                this.B("chăm sóc farm vợ xong");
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
        this.B("kết thúc hôm nay: ".concat(String.valueOf(string)));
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
            fV2.B("bật, nick " + fW2.q() + (fW2.J() == 1 ? " (nam: điều phối)" : " (nữ: đi theo chồng)"));
            fi.void_a(fV2);
            fV2.fT();
            fW2.J("Bật Auto: Nhiệm vụ cặp đôi");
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
        this.B("gửi vợ: " + this.fu);
        fV fV2 = this;
        fV2.N(fV2.fu);
    }

    boolean d(String string, String string2) {
        if ("Cá".equals(string)) {
            if (this.cs && this.cU == 9) {
                this.jo += 1;
                this.B("cá " + this.jo + " + vợ " + this.jq + " / " + this.jp);
            } else if (!this.cs && this.cU == 22) {
                this.js += 1;
            }
            return false;
        }
        if (gb.i(string2)) {
            this.B("gói -58 \"" + string + "\": " + string2.replace((char)10, (char)124));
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
                this.B("vợ báo đã câu " + n2 + " con (lệnh " + this.jr + ")");
            }
            return;
        }
        if (stringArray.length >= 4 && "r".equals(stringArray[0])) {
            if (fV.i(stringArray[1]) == this.jd && fV.i(stringArray[2]) == this.je) {
                this.fv = string.substring(stringArray[0].length() + stringArray[1].length() + stringArray[2].length() + 3);
                this.B("vợ trả lời lệnh " + this.je + ": " + this.fv);
                return;
            }
            this.B("bỏ trả lời cũ: ".concat(String.valueOf(string)));
        }
    }

    void i(long l2) {
        if (l2 >= this.ak) {
            int n2 = fX.a("SLNV", this.ft, this.fs);
            if (n2 >= ga.jA) {
                this.S("Đã làm xong " + ga.jA + " nhiệm vụ");
                return;
            }
            if (this.I() == 1) {
                this.S("Đã xong nhiệm vụ hôm nay");
                return;
            }
            this.l(4, "NV " + n2 + "/" + ga.jA);
        }
    }

    void m(int n2, String string) {
        if (this.ja <= 0 || n2 != this.ja) {
            this.B("bỏ tin của id " + n2 + " vì không phải vợ/chồng: " + string);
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
            return "rảnh";
        }
        if (n2 == 21) {
            return "đứng chờ chồng";
        }
        if (n2 == 22) {
            return "câu cá theo chồng";
        }
        return String.valueOf(n2);
    }

    void T(String string) {
        this.B("DỪNG: ".concat(String.valueOf(string)));
        this.O("nghi");
        this.var_fW_a.K("Auto Nhiệm vụ cặp đôi dừng: ".concat(String.valueOf(string)));
        this.var_fW_a.eL();
        fV.fS();
    }

    @Override
    public void eE() {
        super.eE();
        if (this.cs && this.cU >= 2 && this.cU != 1) {
            this.l(7, "vào lại game");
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
                this.l(9, "cần " + this.jp + " con");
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
                        this.n(5, "mua đồ: " + this.var_gb$b_a.fC);
                        this.var_gb$b_a = null;
                    }
                }
                if (this.jt + this.ju == 0 && this.var_gb$b_a == null) {
                    this.h(l2);
                    return;
                }
                this.jl = 0;
                this.l(10, "đánh " + this.jt + ", hôn " + this.ju + (this.var_gb$b_a != null ? ", mua " + this.var_gb$b_a.jF + " món " + this.var_gb$b_a.jD : ""));
                return;
            }
            case 4: {
                int n3 = gb.u(c2.K[4]);
                this.l(13, "chăm " + n3 + " lần");
                this.jb = 3;
                this.var_fW_a.b(this.var_fW_a.a(n3));
                return;
            }
            case 5: {
                this.var_gb$b_a = gb.b(c2.K[6], c2.ab[6], this.var_fW_a.K(), this.var_fW_a.L(), this.var_fW_a.M(), ga.cv, ga.cw);
                if (this.var_gb$b_a.fC != null) {
                    this.n(6, "tặng quà: " + this.var_gb$b_a.fC);
                    this.h(l2);
                    return;
                }
                this.jl = 0;
                this.l(14, "tặng " + this.var_gb$b_a.t());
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
            this.B("về chăm farm (tới hẹn) ở bước " + fV.i(this.cU));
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
                    this.B("bỏ lệnh cũ: ".concat(String.valueOf(string)));
                    return;
                }
                this.jf = n2;
                this.jg = n3;
                this.fw = null;
                this.B("chồng giao: ".concat(String.valueOf(string)));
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
            this.B("sức khỏe " + this.var_fW_a.N() + " < 30: đi ăn bánh mỳ trước khi đánh/hôn");
            String string = this.var_fW_a.s();
            if (string != null) {
                this.S(string);
                return;
            }
        }
        int n3 = n2 = this.jt + this.ju > 0 ? 1 : 0;
        if (!this.var_fW_a.U()) {
            if ((this.jl += 1) > 3) {
                this.T("không vào được nhà đôi");
                return;
            }
            this.var_fW_a.f(R);
            return;
        }
        if (n2 != 0) {
            this.O("nhadoi");
            this.al = l2 + aa;
            this.l(11, "chờ vợ vào nhà đôi");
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
            this.l(16, "vợ đã tới");
            return;
        }
        if (l2 >= this.al || this.f(l2)) {
            this.S("Vợ không phản hồi");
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
            this.B("chồng mất liên lạc, chuyển sang làm xong nhiệm vụ");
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
        if (string.startsWith("Bạn đã ăn")) {
            fH.f.fR();
            return true;
        }
        if (string.startsWith("Bạn không thể đánh nhau") && string.indexOf("sức khỏe nhỏ hơn") != -1) {
            this.cu = true;
            return true;
        }
        if (this.cU == 16 && string.startsWith("Người nhận đang có")) {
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
                this.T("không tới được Khu cưới");
                return;
            }
            this.var_fW_a.f(R);
            return;
        }
        this.jl = 0;
        this.jm = -1;
        this.var_fW_a.d(12, 0, 0, 1);
        this.ak = l2 + var_long_V;
        this.l(3, "đã bấm Cập nhật");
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
                this.B("cất " + n4 + " món đang mặc cùng ô với quà " + stringArray[6] + " vào rương (máy chủ chặn tặng khi đang có món tương tự)");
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
        this.B("đã gửi tặng " + this.var_gb$b_a.t() + " cho " + this.fs + ", xu " + n3 + " -> " + this.var_fW_a.K() + ", lượng mở " + n4 + " -> " + this.var_fW_a.L() + (this.ct ? " (máy chủ từ chối)" : ""));
        if (this.ct) {
            this.n(6, "máy chủ từ chối quà (vợ đang có món tương tự)");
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
            this.B("đã gửi đánh " + this.jt + ", hôn " + this.ju + ", server xác nhận " + this.jv);
        }
        if (this.cu) {
            this.B("server báo sức khỏe dưới 5% giữa lúc đánh/hôn: đi ăn bánh mỳ, rồi cập nhật lại nhiệm vụ");
            String string = this.var_fW_a.s();
            if (string != null) {
                this.S(string);
                return;
            }
            this.l(7, "đã ăn bánh mỳ");
            return;
        }
        if (this.var_gb$b_a != null) {
            if (this.var_fW_a.w() != 110 && !this.var_fW_a.U()) {
                this.T("không vào được nhà đôi để mua");
                return;
            }
            n2 = this.var_fW_a.K();
            for (int i2 = 0; i2 < this.var_gb$b_a.jF && this.T(); ++i2) {
                this.var_fW_a.af(this.var_gb$b_a.jD, this.var_gb$b_a.jE);
                this.var_fW_a.f(X);
            }
            this.B("đã mua trong nhà đôi (map " + this.var_fW_a.w() + ") " + this.var_gb$b_a.jF + " món " + this.var_gb$b_a.jD + " (loại tiền " + this.var_gb$b_a.jE + "), xu " + n2 + " -> " + this.var_fW_a.K());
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
            this.l(12, "vợ đã vào nhà");
            return;
        }
        if (l2 >= this.al || this.f(l2)) {
            this.S("Vợ không phản hồi");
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
                    this.B("chưa thấy danh sách mới sau khi nhận quà, bấm Cập nhật lại");
                    this.var_fW_a.d(12, 0, 0, 1);
                    return;
                }
                this.an = 0L;
                return;
            }
        } else {
            if (this.cU == 1) {
                this.var_gb$a_a = null;
                this.B("bỏ danh sách vì đang chờ giờ");
                return;
            }
            this.var_gb$a_a = null;
            this.an = 0L;
            int n2 = gb.int_a(a2);
            if (n2 >= 0) {
                int n3 = fX.a("SLNV", this.ft, this.fs) + 1;
                fX.a("SLNV", this.ft, this.fs, n3);
                this.B("nhận quà dòng " + n2 + ": " + a2.j(n2) + " (NV " + n3 + ")");
                this.var_fW_a.d(a2.fq, a2.jC, n2, a2.b("Nhận Thưởng", 0));
                this.jn = 0;
                this.an = l2 + var_long_V;
                this.ak = Math.max(this.ak, this.an);
                return;
            }
            if (gb.b(a2)) {
                int n4 = fX.a("RESET", this.ft, this.fs);
                if (n4 < ga.jz) {
                    fX.a("RESET", this.ft, this.fs, ++n4);
                    int n5 = this.jm >= 0 ? this.jm : this.var_fW_a.j("chủ hôn");
                    this.B("đã nhận hết quà, làm mới lần " + n4 + "/" + ga.jz + " (chủ hôn " + n5 + ")");
                    if (n5 >= 0) {
                        this.var_fW_a.n(n5, 2, 0);
                    }
                    return;
                }
                this.S("Đã nhận hết quà, hết lượt làm mới");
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
        this.B("bước " + fV.i(this.cU) + " -> " + fV.i(n2) + (string.length() > 0 ? " (" + string + ")" : ""));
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
        this.B("hẹn bắt đầu sau " + (this.Q - l2) / 1000L + " s (" + ga.jy + " giờ)");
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
                this.S("Đã làm hết việc làm được hôm nay; bỏ: " + this.fy);
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (int i2 = 0; i2 < this.var_gb$c_a.aS.size(); ++i2) {
                stringBuffer.append(this.var_gb$c_a.v(i2)).append(32);
            }
            this.B("nhiệm vụ " + this.aQ.size() + " dòng, hàng đợi: " + stringBuffer + (this.var_gb$c_a.jI > 0 ? ", " + this.var_gb$c_a.jI + " dòng không rõ loại" : ""));
            if (this.var_gb$c_a.aS.size() == 0) {
                if ((this.jk += 1) >= 3) {
                    fV fV3 = this;
                    fV3.T(fV3.aQ.size() == 0 ? "lời chủ hôn không có dòng \"Vợ chồng\"" : "không có việc nào làm được");
                    return;
                }
                this.l(7, "không có việc, cập nhật lại");
                return;
            }
            this.jk = 0;
            this.jh = 0;
            this.h(l2);
            return;
        }
        if (l2 >= this.ak) {
            if ((this.ji += 1) >= 3) {
                this.T("chủ hôn không trả danh sách nhiệm vụ");
                return;
            }
            this.l(4, "chưa có danh sách, hỏi lại");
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
                fr.B("[UPNHAN] bỏ tin của " + string + " vì chưa bật: " + string2);
            }
            return true;
        }
        return false;
    }

    void n(int n2, String string) {
        if (!this.j[n2]) {
            this.j[n2] = true;
            this.fy = this.fy + (this.fy.length() > 0 ? "; " : "") + string;
            this.B("bỏ việc hôm nay: ".concat(String.valueOf(string)));
            this.var_fW_a.J("Bỏ qua: ".concat(String.valueOf(string)));
        }
    }

    void k(long l2) {
        int n2;
        if ((n2 = this.var_fW_a.j("chủ hôn")) < 0) {
            this.B("không thấy chủ hôn, NPC trong map: " + this.var_fW_a.r());
            if ((this.jj += 1) > 3) {
                this.T("không thấy NPC chủ hôn ở Khu cưới");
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
        this.l(5, "đã hỏi chủ hôn ".concat(String.valueOf(n2)));
    }

    public static int int_a(Graphics graphics, int n2) {
        fV fV2;
        if ((fV2 = fV.fV_a()) != null && fV2.ja > 0) {
            long l2 = fV2.var_fW_a.c();
            fz.a(graphics, (fV2.cs ? "Vợ: " : "Chồng: ") + fV2.fs + " " + (fV2.f(l2) ? "Offline" : "Online"), n2);
            n2 += 14;
            if (fV2.cs) {
                if (fV2.cU == 1) {
                    long l3 = (fV2.Q - l2) / 1000L;
                    fz.a(graphics, "Hẹn giờ: " + fQ.h(l3 > 0L ? (int)l3 : 0), n2);
                    n2 += 14;
                }
                int n3 = fX.a("DONE", fV2.ft, fV2.fs);
                fz.a(graphics, "Làm mới: " + fX.a("RESET", fV2.ft, fV2.fs) + "/" + ga.jz + " NV: " + fX.a("SLNV", fV2.ft, fV2.fs) + "/" + ga.jA + (n3 == 1 ? " (Xong)" : ""), n2);
                n2 += 14;
                Vector vector = fV2.aQ;
                for (int i2 = 0; i2 < vector.size(); ++i2) {
                    gb.d d2 = (gb.d)vector.elementAt(i2);
                    fz.a(graphics, d2.fD + ": " + d2.jK + "/" + d2.jL, n2);
                    n2 += 14;
                }
                if (fV2.cU == 9) {
                    fz.a(graphics, "Cá: " + (fV2.jo + fV2.jq) + "/" + fV2.jp + " (vợ " + fV2.jq + ")", n2);
                    n2 += 14;
                }
            }
            fz.a(graphics, "Bước: " + fV.i(fV2.cU), n2);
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
        this.B("làm xong nhiệm vụ: " + ga.Y[n2] + (fV.S() ? ", về farm sau " + Math.max(0L, this.ap - this.var_fW_a.c()) / 1000L + " s" : ""));
        this.jb = 1;
        int n3 = ga.t(n2);
        if (n3 > 0) {
            if (this.var_fW_a.z(n3)) {
                return;
            }
            this.B("không bật được " + ga.Y[n2] + ", chuyển sang câu cá");
            n2 = 0;
        }
        fh fh2 = n2 == 0 ? this.var_fW_a.b(false) : (n2 == 1 ? this.var_fW_a.fh_d() : this.var_fW_a.f());
        this.var_fW_a.a(fh2, this.ap);
        this.var_fW_a.b(fh2);
    }

    void p(long l2) {
        if (!this.var_fW_a.u(17) || this.var_fW_a.w() != 17) {
            if ((this.jl += 1) > 3) {
                this.T("không tới được Khu ngoại ô");
                return;
            }
            this.var_fW_a.f(R);
            return;
        }
        fV fV2 = this;
        fV2.O(fV2.p());
        this.al = l2 + aa;
        this.l(15, "chờ vợ tới khu " + this.var_fW_a.B());
    }

    void P(String string) {
        this.fw = "r " + this.jf + " " + this.jg + " " + string;
        this.B("trả chồng: " + this.fw);
        fV fV2 = this;
        fV2.N(fV2.fw);
    }
}

