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
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hk
extends fh {
    private static long bh;
    private static long bj;
    private static int lV;
    private boolean el;
    public static byte ca;
    private int iu;
    private boolean eq;
    private long bi;
    public static boolean ds;
    public static boolean ej;
    private boolean en;
    private long bd = (long)lm * 60000L;
    private boolean dF;
    private final Vector var_java_util_Vector_bf = new Vector();
    private dZ[][] b;
    private boolean er;
    public static int lm;
    private static int lU;
    private static long var_long_bf;
    public long be;
    private static hk a;
    private boolean em;
    private boolean ep;
    private static long bg;
    public static boolean dt;
    private long bc;
    public static boolean ei;
    public static boolean ek;
    private int lW;
    private boolean eo;
    static {
        ei = true;
        ds = true;
        lm = 60;
        dt = true;
        ca = (byte)6;
        new Random();
        var_long_bf = 250L;
        bg = 100L;
        bh = 12000L;
        bj = 5000L;
        hk.dl();
    }

    public static void aD() {
        hk hk2 = hk.hk_a();
        hk2.h();
        fi.void_a(hk2);
    }

    private void iy() {
        if (this.dF && (ej || ek) && !this.em) {
            this.em = true;
            if (fs.a(ej && ek ? 5 : (ej ? 3 : 4), 5000L) > 0) {
                this.dF = false;
            }
        }
    }

    private static hk b() {
        fh fh2;
        if ((fh2 = fi.b()) instanceof hk) {
            return (hk)fh2;
        }
        return null;
    }

    public int ag() {
        if ((ds && System.currentTimeMillis() > this.be ? 1 : 0) == 0) {
            return 0;
        }
        if (this.eq) {
            return 2;
        }
        return 1;
    }

    @Override
    public void eB() throws Exception {
        if (this.au() && !hp.a.J()) {
            this.it();
            return;
        }
        if (this.a(300000L)) {
            fr.B("KC 5 phút không có tiến triển");
            hk.eI();
            return;
        }
        if (!hp.a.J()) {
            this.iv();
            return;
        }
        this.iw();
    }

    void iu() {
        this.bd = (long)lm * 60000L;
        this.be = 0L;
    }

    public static fh j() {
        hk hk2 = hk.hk_a();
        hk2.h();
        hk2.eq = true;
        hk2.be = System.currentTimeMillis() + hk2.bd;
        return hk2;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        if (ds) {
            int n3 = (int)((this.be - System.currentTimeMillis()) / 1000L);
            fz.a(graphics, "Farming: " + (n3 > 0 ? fQ.h(n3) : "xin chờ..."), n2);
        }
    }

    private void ix() {
        this.eG();
        int n2 = fH.a.H();
        hp.a.aN();
        if (fH.a.b(n2, 15000L)) {
            fU.f(2000L);
        }
    }

    public static void as(int n2, int n3) {
        hk hk2;
        if ((hk2 = hk.b()) != null) {
            hk2.var_java_util_Vector_bf.addElement(hn.a(n2, n3));
            hk2.eo = false;
            hk2.iu = 3;
            fr.B("KC game đổi ngược nước " + n2 + "->" + n3 + " (không ăn), chọn nước khác");
        }
    }

    public static synchronized hk hk_a() {
        if (a == null) {
            a = new hk();
        }
        return a;
    }

    private void it() {
        fr.B("KC tới hẹn giờ của Nhiệm vụ: rời bàn, thoát casino, về hỏi lại NPC");
        this.eq = false;
        fv fv2 = fv.a;
        if (fv2.w() != 23) {
            if (hp.a.J()) {
                hp.a.aN();
            }
            fU.f(1000L);
            fv2.T(9);
            fU.f(1000L);
            fU.f(500L);
        }
        fv2.fc();
        fU.f(1000L);
        fi.eJ();
    }

    public static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("DiamondSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                ei = dataInputStream.readBoolean();
                ej = dataInputStream.readBoolean();
                ek = dataInputStream.readBoolean();
                ds = dataInputStream.readBoolean();
                lm = dataInputStream.readInt();
                dataInputStream.readBoolean();
                dt = true;
                ca = dataInputStream.readByte();
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {}
        }
    }

    private void bJ(int n2) {
        int n3 = fH.a.H();
        fH.a.b(n3, bj);
        if (n2 == 1 ? hp.a.az() : hp.a.aA()) {
            fr.B("KC Chơi ngay");
            hp.a.aJ();
        }
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeBoolean(ei);
            dataOutputStream.writeBoolean(ej);
            dataOutputStream.writeBoolean(ek);
            dataOutputStream.writeBoolean(ds);
            dataOutputStream.writeInt(lm);
            dataOutputStream.writeBoolean(dt);
            dataOutputStream.writeByte(ca);
            dataOutputStream.flush();
            fK.b("DiamondSettings", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void iF() {
        hk hk2;
        if ((hk2 = hk.b()) != null) {
            hk2.en = true;
        }
    }

    public static String a(boolean bl2, int n2) {
        if (bl2) {
            if (n2 % 10 > 7) {
                return "";
            }
            return "Rương đồ đã đầy!";
        }
        return "KCX: +" + lU + " NHB: +" + lV;
    }

    static void hH() {
        hq.b var0;
        if ((var0 = hq.var_fk$4_a) == null) {
            fL.J("Chưa nối Auto Farm, không thể tự về chăm farm!");
            return;
        }
        fh fh2 = var0.a(false);
        if (fh2 != null) {
            fi.b(fh2);
        }
    }

    public static void P(Graphics graphics) {
        if (!fz.cc) {
            fd.var_fc_b.a(graphics, "Phòng: " + s.T, fd.var_int_C - 2, 16, 1);
            fd.var_fc_b.a(graphics, "Bàn: " + s.O, fd.var_int_C - 2, 30, 1);
        }
    }

    public static void c(dZ[][] dZArray) {
        hk hk2;
        if ((hk2 = hk.b()) != null && hk2.en) {
            hk2.en = false;
            hk2.var_java_util_Vector_bf.removeAllElements();
            hk2.lW = 0;
            hk2.b = dZArray;
            hk2.eo = false;
            hk2.bi = 0L;
            hk2.iu = 3;
        }
    }

    private void iw() {
        this.iy();
        if (ei && this.dF) {
            fr.B("KC rương đầy: rời bàn đi bán");
            hk.iz();
            this.dF = false;
            this.iu = 0;
            this.b = null;
            this.bi = 0L;
            fU.f(500L);
            fi.b(hl.i());
            return;
        }
        long l2 = System.currentTimeMillis();
        int n2 = this.iu;
        switch (n2) {
            case 1: 
            case 2: {
                this.iu = 0;
                this.eG();
                if (this.l(0L)) break;
                fr.B(n2 == 1 ? "KC bấm Bắt đầu" : "KC bấm Sẵn sàng");
                if (n2 == 1) {
                    hp.a.iN();
                } else {
                    hp.a.iO();
                }
                if (this.el) break;
                this.el = true;
                fs.a(1, 15000L);
                return;
            }
            case 3: {
                if (!hp.a.y()) {
                    fr.B("KC không còn lượt của mình, thôi chọn nước");
                    this.b = null;
                    this.lW = 0;
                    this.iu = 0;
                    return;
                }
                if (!hp.a.aD()) {
                    if (!this.ep) {
                        this.ep = true;
                        fr.B("KC tới lượt nhưng lưới còn chạy hiệu ứng: chờ đứng yên rồi mới chọn nước");
                    }
                    fU.f(bg);
                    return;
                }
                this.ep = false;
                if (this.eo) {
                    this.eo = false;
                    fU.f(var_long_bf);
                }
                dZ[][] dZArray = this.b;
                int[] nArray = this.b == null ? null : hn.a(hp.a.a(dZArray), (int)ca, this.var_java_util_Vector_bf);
                if ((hn.e(nArray) && hp.a.A(nArray[0], nArray[1]) ? 1 : 0) != 0) {
                    fr.B("KC đi " + nArray[0] + "->" + nArray[1]);
                    this.lW = 0;
                    this.iu = 0;
                } else if (hn.e(nArray) && (this.lW += 1) <= 3) {
                    fr.B("KC game chưa nhận nước " + nArray[0] + "->" + nArray[1] + ", thử lại " + this.lW);
                    this.eo = true;
                } else if (dZArray != null && (this.lW += 1) <= 3) {
                    this.eo = true;
                    fr.B("KC chưa thấy nước, thử lại " + this.lW);
                } else {
                    fr.B("KC bỏ lượt: lưới đã đứng yên mà không có nước ăn (demo2 Class_rs.Class_by cũng bỏ)");
                    hp.a.iT();
                    this.b = null;
                    this.lW = 0;
                    this.iu = 0;
                }
                this.eG();
                return;
            }
            case 4: {
                this.iu = 0;
                this.eG();
                fr.B("KC hết ván");
                hp.a.aE();
                if (this.l(0L)) break;
                this.bc = l2;
                hp.a.iO();
                this.bi = l2 + bh;
                return;
            }
            case 5: {
                this.iu = 0;
                this.bi = 0L;
                this.eG();
                fr.B("KC có người rời bàn: rời bàn");
                hp.a.aN();
                return;
            }
            case 6: {
                this.iu = 0;
                this.eG();
                fU.f(1000L);
                hp.a.iP();
                return;
            }
            default: {
                if (this.bi != 0L && hp.a.aB()) {
                    this.bi = 0L;
                }
                if (this.bi == 0L || l2 < this.bi) break;
                this.bi = 0L;
                fr.B("KC hết ván 12 giây chưa có ván mới: rời bàn");
                this.ix();
            }
        }
    }

    public static fh i() {
        hk hk2 = hk.hk_a();
        hk2.h();
        return hk2;
    }

    public static void e(Graphics graphics, int n2, int n3, int n4) {
        fh fh2;
        if ((fh2 = fi.b()) instanceof hk) {
            String string = hk.a(((hk)fh2).dF, fd.ia);
            fd.var_fc_b.a(graphics, string, n2 + (n4 << 3) / 2, n3 + (n4 << 3) + fd.var_fc_e.f() - 15, 2);
        }
    }

    @Override
    public boolean boolean_b(String string) {
        if (string.equals(et.aK)) {
            this.iu = 5;
            return true;
        }
        if (string.equals(et.aI)) {
            this.iu = 6;
            return true;
        }
        if (string.equals("Mã pin không chính xác")) {
            fl.eV();
            fH.d.fR();
            return true;
        }
        return super.boolean_b(string);
    }

    void h() {
        this.eq = false;
        this.er = false;
        this.iu = 0;
        this.dF = false;
        this.el = false;
        this.em = false;
        this.en = false;
        this.b = null;
        this.eo = false;
        this.bi = 0L;
        this.bd = (long)lm * 60000L;
    }

    public static void iD() {
        hk.bK(1);
    }

    public static void iB() {
        hk hk2;
        if ((hk2 = hk.b()) != null) {
            hk2.iu = 0;
            hk2.bc = 0L;
            hk2.bi = System.currentTimeMillis() + bh;
        }
        fH.a.fR();
    }

    boolean au() {
        int n2;
        if ((n2 = this.eq && ds && System.currentTimeMillis() > this.be ? 1 : 0) != 0 && !this.er && hp.a.J()) {
            this.er = true;
            fr.B("KC tới hẹn của Nhiệm vụ, đang ngồi bàn: chờ hết ván mới rời");
        }
        return n2 != 0;
    }

    private static void bK(int n2) {
        long l2;
        hk hk2;
        if ((hk2 = hk.b()) != null && hk2.iu == 0 && (l2 = System.currentTimeMillis()) - hk2.bc > 5000L) {
            hk2.bc = l2;
            hk2.iu = n2;
        }
    }

    @Override
    public String toString() {
        return "Auto kim cương";
    }

    private static void iz() {
        if (fv.a.H()) {
            fv.a.fj();
        }
    }

    private void iv() {
        if (!fJ.L()) {
            long l2;
            fv fv2 = fv.a;
            int n2 = fv2.w();
            if (fv2.H()) {
                fr.B("KC đóng màn tin nhắn");
                fv2.fj();
                return;
            }
            if (fv2.G()) {
                fr.B("KC đóng rương đồ / cửa hàng");
                fv2.fi();
                return;
            }
            if (!hp.a.ax() && !fv2.F()) {
                if (!hp.a.ay() && n2 != 24 && n2 != 53) {
                    if (hp.a.az()) {
                        this.bJ(1);
                        return;
                    }
                    if (hp.a.aA()) {
                        this.bJ(2);
                        return;
                    }
                    if (hp.a.aC()) {
                        fr.B("KC sảnh casino: chọn kim cương");
                        int n3 = fH.a.H();
                        hp.a.iR();
                        if (fH.a.b(n3, 15000L)) {
                            fU.f(2000L);
                        }
                        return;
                    }
                    if (n2 != -1 && !fE.boolean_n(n2)) {
                        fr.B("KC màn lạ ở map " + n2 + ": về màn chọn khu");
                        fv2.fc();
                        fU.f(1000L);
                        return;
                    }
                    fr.B("KC màn lạ " + fd.var_dF_e + " map " + n2);
                    hk.eH();
                    return;
                }
                fr.B("KC đang ở farm/map " + n2 + ": về màn chọn khu");
                fv2.fc();
                fU.f(1000L);
                return;
            }
            long l3 = System.currentTimeMillis();
            if (fv2.F() && (l2 = l3 - this.F) < 2000L) {
                fU.f(2000L - l2);
            }
            if (ds && l3 > this.be) {
                this.be = l3 + this.bd;
                fr.B("KC tới giờ về farm");
                hk.hH();
                return;
            }
            if (!fE.boolean_n(n2) && !fv2.D() && n2 != -1) {
                fv2.fc();
                fU.f(1000L);
                return;
            }
            this.var_fl_a = null;
            int n4 = fH.a.H();
            fr.B("KC xin vào khu kim cương (map " + n2 + ")");
            hp.a.iS();
            if (fH.a.b(n4, 90000L)) {
                this.v();
                fU.f(2000L);
            }
        }
    }

    public void iA() {
        this.be = app.gr.a(1, this.bd);
    }

    public static void a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, int n2, String string) {
        ei = bl2;
        ds = bl3;
        ej = bl4;
        ek = bl5;
        dt = true;
        ca = (byte)n2;
        try {
            lm = Integer.parseInt(string.trim());
            hk.hk_a().iu();
        }
        catch (NumberFormatException numberFormatException) {}
        if (ej && ek) {
            ei = false;
        }
        hk.ex();
    }

    private boolean l(long l2) {
        long l3 = System.currentTimeMillis();
        if (ei && this.dF) {
            hk.iz();
            this.dF = false;
            fU.f(l2);
            fi.b(hl.i());
            return true;
        }
        if (this.au()) {
            hk.iz();
            fU.f(l2);
            this.it();
            return true;
        }
        if (ds && l3 > this.be) {
            hk.iz();
            fU.f(l2);
            this.be = l3 + this.bd;
            hk.hH();
            return true;
        }
        return false;
    }

    @Override
    protected void j(String string, String string2) {
        if ("admin".equals(string)) {
            if (string2.startsWith("Rương của bạn đã đầy")) {
                this.dF = true;
                return;
            }
            if (string2.startsWith("Bạn nhận được một")) {
                if (string2.indexOf("kim cương xanh") != -1) {
                    if (ej) {
                        fv.a.X(2135, 1);
                        return;
                    }
                    lU += 1;
                    return;
                }
                if (string2.indexOf("ngọc huyền bí") != -1) {
                    if (ek) {
                        fv.a.X(2136, 1);
                        return;
                    }
                    lV += 1;
                }
            }
        }
    }

    public static void iE() {
        hk.bK(2);
    }

    public static void iC() {
        hk hk2;
        if ((hk2 = hk.b()) != null) {
            hk2.iu = 5;
        }
    }

    @Override
    protected boolean boolean_u() {
        return true;
    }

    public void hF() {
        this.be = System.currentTimeMillis() + this.bd;
    }

    public static void iG() {
        hk hk2;
        if ((hk2 = hk.b()) != null) {
            hk2.iu = 4;
        }
    }

    public static void b(dZ[][] dZArray) {
        hk hk2;
        if ((hk2 = hk.b()) != null) {
            hk2.var_java_util_Vector_bf.removeAllElements();
            hk2.lW = 0;
            hk2.b = dZArray;
            hk2.eo = true;
            hk2.bi = 0L;
            hk2.iu = 3;
        }
    }
}

