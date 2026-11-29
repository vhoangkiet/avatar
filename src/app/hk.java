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
            fr.B("KC 5 ph\u00fat kh\u00f4ng c\u00f3 ti\u1ebfn tri\u1ec3n");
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
            fz.a(graphics, "Farming: " + (n3 > 0 ? fQ.h(n3) : "xin ch\u1edd..."), n2);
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
            fr.B("KC game \u0111\u1ed5i ng\u01b0\u1ee3c n\u01b0\u1edbc " + n2 + "->" + n3 + " (kh\u00f4ng \u0103n), ch\u1ecdn n\u01b0\u1edbc kh\u00e1c");
        }
    }

    public static synchronized hk hk_a() {
        if (a == null) {
            a = new hk();
        }
        return a;
    }

    private void it() {
        fr.B("KC t\u1edbi h\u1eb9n gi\u1edd c\u1ee7a Nhi\u1ec7m v\u1ee5: r\u1eddi b\u00e0n, tho\u00e1t casino, v\u1ec1 h\u1ecfi l\u1ea1i NPC");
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
            fr.B("KC Ch\u01a1i ngay");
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
            return "R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y!";
        }
        return "KCX: +" + lU + " NHB: +" + lV;
    }

    static void hH() {
        hq.b var0;
        if ((var0 = hq.var_fk$4_a) == null) {
            fL.J("Ch\u01b0a n\u1ed1i Auto Farm, kh\u00f4ng th\u1ec3 t\u1ef1 v\u1ec1 ch\u0103m farm!");
            return;
        }
        fh fh2 = var0.a(false);
        if (fh2 != null) {
            fi.b(fh2);
        }
    }

    public static void P(Graphics graphics) {
        if (!fz.cc) {
            fd.var_fc_b.a(graphics, "Ph\u00f2ng: " + s.T, fd.var_int_C - 2, 16, 1);
            fd.var_fc_b.a(graphics, "B\u00e0n: " + s.O, fd.var_int_C - 2, 30, 1);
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
            fr.B("KC r\u01b0\u01a1ng \u0111\u1ea7y: r\u1eddi b\u00e0n \u0111i b\u00e1n");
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
                fr.B(n2 == 1 ? "KC b\u1ea5m B\u1eaft \u0111\u1ea7u" : "KC b\u1ea5m S\u1eb5n s\u00e0ng");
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
                    fr.B("KC kh\u00f4ng c\u00f2n l\u01b0\u1ee3t c\u1ee7a m\u00ecnh, th\u00f4i ch\u1ecdn n\u01b0\u1edbc");
                    this.b = null;
                    this.lW = 0;
                    this.iu = 0;
                    return;
                }
                if (!hp.a.aD()) {
                    if (!this.ep) {
                        this.ep = true;
                        fr.B("KC t\u1edbi l\u01b0\u1ee3t nh\u01b0ng l\u01b0\u1edbi c\u00f2n ch\u1ea1y hi\u1ec7u \u1ee9ng: ch\u1edd \u0111\u1ee9ng y\u00ean r\u1ed3i m\u1edbi ch\u1ecdn n\u01b0\u1edbc");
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
                    fr.B("KC \u0111i " + nArray[0] + "->" + nArray[1]);
                    this.lW = 0;
                    this.iu = 0;
                } else if (hn.e(nArray) && (this.lW += 1) <= 3) {
                    fr.B("KC game ch\u01b0a nh\u1eadn n\u01b0\u1edbc " + nArray[0] + "->" + nArray[1] + ", th\u1eed l\u1ea1i " + this.lW);
                    this.eo = true;
                } else if (dZArray != null && (this.lW += 1) <= 3) {
                    this.eo = true;
                    fr.B("KC ch\u01b0a th\u1ea5y n\u01b0\u1edbc, th\u1eed l\u1ea1i " + this.lW);
                } else {
                    fr.B("KC b\u1ecf l\u01b0\u1ee3t: l\u01b0\u1edbi \u0111\u00e3 \u0111\u1ee9ng y\u00ean m\u00e0 kh\u00f4ng c\u00f3 n\u01b0\u1edbc \u0103n (demo2 Class_rs.Class_by c\u0169ng b\u1ecf)");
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
                fr.B("KC h\u1ebft v\u00e1n");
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
                fr.B("KC c\u00f3 ng\u01b0\u1eddi r\u1eddi b\u00e0n: r\u1eddi b\u00e0n");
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
                fr.B("KC h\u1ebft v\u00e1n 12 gi\u00e2y ch\u01b0a c\u00f3 v\u00e1n m\u1edbi: r\u1eddi b\u00e0n");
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
        if (string.equals("M\u00e3 pin kh\u00f4ng ch\u00ednh x\u00e1c")) {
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
            fr.B("KC t\u1edbi h\u1eb9n c\u1ee7a Nhi\u1ec7m v\u1ee5, \u0111ang ng\u1ed3i b\u00e0n: ch\u1edd h\u1ebft v\u00e1n m\u1edbi r\u1eddi");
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
        return "Auto kim c\u01b0\u01a1ng";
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
                fr.B("KC \u0111\u00f3ng m\u00e0n tin nh\u1eafn");
                fv2.fj();
                return;
            }
            if (fv2.G()) {
                fr.B("KC \u0111\u00f3ng r\u01b0\u01a1ng \u0111\u1ed3 / c\u1eeda h\u00e0ng");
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
                        fr.B("KC s\u1ea3nh casino: ch\u1ecdn kim c\u01b0\u01a1ng");
                        int n3 = fH.a.H();
                        hp.a.iR();
                        if (fH.a.b(n3, 15000L)) {
                            fU.f(2000L);
                        }
                        return;
                    }
                    if (n2 != -1 && !fE.boolean_n(n2)) {
                        fr.B("KC m\u00e0n l\u1ea1 \u1edf map " + n2 + ": v\u1ec1 m\u00e0n ch\u1ecdn khu");
                        fv2.fc();
                        fU.f(1000L);
                        return;
                    }
                    fr.B("KC m\u00e0n l\u1ea1 " + fd.var_dF_e + " map " + n2);
                    hk.eH();
                    return;
                }
                fr.B("KC \u0111ang \u1edf farm/map " + n2 + ": v\u1ec1 m\u00e0n ch\u1ecdn khu");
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
                fr.B("KC t\u1edbi gi\u1edd v\u1ec1 farm");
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
            fr.B("KC xin v\u00e0o khu kim c\u01b0\u01a1ng (map " + n2 + ")");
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
            if (string2.startsWith("R\u01b0\u01a1ng c\u1ee7a b\u1ea1n \u0111\u00e3 \u0111\u1ea7y")) {
                this.dF = true;
                return;
            }
            if (string2.startsWith("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c m\u1ed9t")) {
                if (string2.indexOf("kim c\u01b0\u01a1ng xanh") != -1) {
                    if (ej) {
                        fv.a.X(2135, 1);
                        return;
                    }
                    lU += 1;
                    return;
                }
                if (string2.indexOf("ng\u1ecdc huy\u1ec1n b\u00ed") != -1) {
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

