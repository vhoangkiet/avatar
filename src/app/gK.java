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
import java.io.EOFException;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class gK
extends fh {
    private byte[][] g;
    public static byte bW;
    private boolean dp;
    public int lq;
    private String ge;
    public boolean du;
    private static final int[][] q;
    public static int ln;
    public static String gd;
    public static byte bV;
    private static final String[][] var_java_lang_String_arr_arr_r;
    public static int lo;
    private int cU;
    private static final String[] ai;
    private int ls;
    public long ap;
    private int lt;
    private static final int[][] var_int_arr_arr_r;
    private static int lp;
    public static boolean dr;
    public static int lm;
    private static final int[][] p;
    public long aH;
    public static byte bX;
    public static boolean dq;
    private static gK a;
    public static boolean ds;
    private static final Random d;
    private int lv;
    private int lu;
    private static final int[] ab;
    private int lr;
    private int fg = -1;
    public static boolean dt;
    public gK() {
        this.lv = 14;
        this.E = 20L;
    }

    static {
        int[] nArray = new int[9];
        nArray[0] = 444;
        nArray[1] = 449;
        nArray[2] = 450;
        nArray[3] = 451;
        nArray[4] = 452;
        nArray[5] = 453;
        nArray[6] = 454;
        nArray[7] = 455;
        nArray[8] = 456;
        ab = nArray;
        String[] stringArray = new String[9];
        stringArray[0] = "c\u00e1 r\u00f4";
        stringArray[1] = "c\u00e1 l\u00f2ng tong";
        stringArray[2] = "c\u00e1 ch\u00e9p v\u00e0ng";
        stringArray[3] = "c\u00e1 l\u00f3c";
        stringArray[4] = "c\u00e1 n\u00f3c";
        stringArray[5] = "con cua";
        stringArray[6] = "c\u00e1 chim";
        stringArray[7] = "c\u00e1 \u0111u\u1ed1i";
        stringArray[8] = "c\u00e1 ng\u1ef1a";
        ai = stringArray;
        int[][] nArrayArray = new int[8][];
        int[] nArray2 = new int[2];
        nArray2[0] = 384;
        nArray2[1] = 95;
        nArrayArray[0] = nArray2;
        int[] nArray3 = new int[2];
        nArray3[0] = 384;
        nArray3[1] = 119;
        nArrayArray[1] = nArray3;
        int[] nArray4 = new int[2];
        nArray4[0] = 384;
        nArray4[1] = 143;
        nArrayArray[2] = nArray4;
        int[] nArray5 = new int[2];
        nArray5[0] = 384;
        nArray5[1] = 167;
        nArrayArray[3] = nArray5;
        int[] nArray6 = new int[2];
        nArray6[0] = 94;
        nArray6[1] = 95;
        nArrayArray[4] = nArray6;
        int[] nArray7 = new int[2];
        nArray7[0] = 94;
        nArray7[1] = 119;
        nArrayArray[5] = nArray7;
        int[] nArray8 = new int[2];
        nArray8[0] = 94;
        nArray8[1] = 143;
        nArrayArray[6] = nArray8;
        int[] nArray9 = new int[2];
        nArray9[0] = 94;
        nArray9[1] = 167;
        nArrayArray[7] = nArray9;
        p = nArrayArray;
        int[][] nArrayArray2 = new int[12][];
        int[] nArray10 = new int[2];
        nArray10[0] = 94;
        nArray10[1] = 71;
        nArrayArray2[0] = nArray10;
        int[] nArray11 = new int[2];
        nArray11[0] = 94;
        nArray11[1] = 95;
        nArrayArray2[1] = nArray11;
        int[] nArray12 = new int[2];
        nArray12[0] = 94;
        nArray12[1] = 119;
        nArrayArray2[2] = nArray12;
        int[] nArray13 = new int[2];
        nArray13[0] = 360;
        nArray13[1] = 71;
        nArrayArray2[3] = nArray13;
        int[] nArray14 = new int[2];
        nArray14[0] = 360;
        nArray14[1] = 95;
        nArrayArray2[4] = nArray14;
        int[] nArray15 = new int[2];
        nArray15[0] = 360;
        nArray15[1] = 119;
        nArrayArray2[5] = nArray15;
        int[] nArray16 = new int[2];
        nArray16[0] = 478;
        nArray16[1] = 71;
        nArrayArray2[6] = nArray16;
        int[] nArray17 = new int[2];
        nArray17[0] = 478;
        nArray17[1] = 95;
        nArrayArray2[7] = nArray17;
        int[] nArray18 = new int[2];
        nArray18[0] = 478;
        nArray18[1] = 119;
        nArrayArray2[8] = nArray18;
        int[] nArray19 = new int[2];
        nArray19[0] = 744;
        nArray19[1] = 71;
        nArrayArray2[9] = nArray19;
        int[] nArray20 = new int[2];
        nArray20[0] = 744;
        nArray20[1] = 95;
        nArrayArray2[10] = nArray20;
        int[] nArray21 = new int[2];
        nArray21[0] = 744;
        nArray21[1] = 119;
        nArrayArray2[11] = nArray21;
        q = nArrayArray2;
        int[][] nArrayArray3 = new int[6][];
        int[] nArray22 = new int[2];
        nArray22[0] = 216;
        nArray22[1] = 95;
        nArrayArray3[0] = nArray22;
        int[] nArray23 = new int[2];
        nArray23[0] = 216;
        nArray23[1] = 119;
        nArrayArray3[1] = nArray23;
        int[] nArray24 = new int[2];
        nArray24[0] = 216;
        nArray24[1] = 143;
        nArrayArray3[2] = nArray24;
        int[] nArray25 = new int[2];
        nArray25[0] = 430;
        nArray25[1] = 95;
        nArrayArray3[3] = nArray25;
        int[] nArray26 = new int[2];
        nArray26[0] = 430;
        nArray26[1] = 119;
        nArrayArray3[4] = nArray26;
        int[] nArray27 = new int[2];
        nArray27[0] = 430;
        nArray27[1] = 143;
        nArrayArray3[5] = nArray27;
        var_int_arr_arr_r = nArrayArray3;
        d = new Random();
        dq = true;
        dr = true;
        gd = "";
        ds = true;
        lm = 60;
        ln = 10;
        dt = true;
        lo = 50;
        String[][] stringArrayArray = new String[3][];
        String[] stringArray2 = new String[3];
        stringArray2[0] = "c\u00e1 r\u00f4";
        stringArray2[1] = "ch\u00e9p v\u00e0ng";
        stringArray2[2] = "l\u00f2ng tong";
        stringArrayArray[0] = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[0] = "c\u00e1 l\u00f3c";
        stringArray3[1] = "c\u00e1 n\u00f3c";
        stringArray3[2] = "cua";
        stringArrayArray[1] = stringArray3;
        String[] stringArray4 = new String[4];
        stringArray4[0] = "c\u00e1 m\u1eadp";
        stringArray4[1] = "c\u00e1 chim";
        stringArray4[2] = "c\u00e1 \u0111u\u1ed1i";
        stringArray4[3] = "c\u00e1 ng\u1ef1a";
        stringArrayArray[2] = stringArray4;
        var_java_lang_String_arr_arr_r = stringArrayArray;
        gK.dl();
    }

    @Override
    public final String toString() {
        return "Auto c\u00e2u c\u00e1";
    }

    void hJ() {
        if (this.ak()) {
            this.lr = 1;
            return;
        }
        this.lr = 0;
        this.eG();
        gL.a.hL();
    }

    private void hu() {
        fU.f(1000L);
        this.var_fl_a = null;
        int n2 = fH.d.H();
        int n3 = fO.h("tho.cau");
        fr.B("FISH b\u00e1n c\u00e1 " + (n3 >= 2000000000 ? "qua Th\u1ee3 c\u00e2u" : "b\u1eb1ng chat banca"));
        if (n3 >= 2000000000) {
            fv.a.k(n3, 0, 1);
        } else {
            fv.a.e("banca");
        }
        if (fH.d.b(n2, 15000L)) {
            if (!this.v()) {
                lp = 0;
            }
            fU.f(1000L);
        }
    }

    static int k(int n2, int n3) {
        if (n3 > n2) {
            return n2 + d.nextInt(n3 - n2 + 1);
        }
        return n2;
    }

    static int[][] a(int n2) {
        if (n2 == 14) {
            return p;
        }
        if (n2 == 15) {
            return q;
        }
        if (n2 == 16) {
            return var_int_arr_arr_r;
        }
        return null;
    }

    public static boolean L(int n2) {
        if (gd != null && gd.length() != 0) {
            String[] stringArray = fy.b(gd);
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                String string = stringArray[i2].trim();
                if (string.length() <= 0 || gK.x(string) != n2) continue;
                return true;
            }
            return false;
        }
        return false;
    }

    public static int w(String string) {
        String string2;
        if ((string2 = gK.s(string)).length() == 0) {
            return -1;
        }
        for (int i2 = 0; i2 < var_java_lang_String_arr_arr_r.length; ++i2) {
            for (int i3 = 0; i3 < var_java_lang_String_arr_arr_r[i2].length; ++i3) {
                if (string2.indexOf(var_java_lang_String_arr_arr_r[i2][i3]) == -1) continue;
                return i2 + 14;
            }
        }
        return -1;
    }

    private boolean ai() {
        if (gL.a.an()) {
            gL.a.ff();
            return true;
        }
        return false;
    }

    @Override
    public void eB() throws Exception {
        if (this.a(180000L)) {
            gK.eI();
            return;
        }
        if (gJ.cfr_renamed_0) {
            if (!fv.a.E()) {
                fv.a.F("\u0110ang t\u1ea3i d\u1eef li\u1ec7u...");
                return;
            }
        } else {
            if (!gJ.A()) {
                fi.eL();
                fL.K("Thi\u1ebfu d\u1eef li\u1ec7u m\u0169i t\u00ean trong jar!");
                return;
            }
            if (this.lv >= 14 && this.lv <= 16) {
                if (!fJ.L()) {
                    long l2;
                    fv fv2 = fv.a;
                    if (fv2.H() && this.cU != 3) {
                        fv2.fj();
                        return;
                    }
                    if (fv2.F() && (l2 = System.currentTimeMillis() - this.F) < 2000L) {
                        fU.f(2000L - l2);
                    }
                    if (bW == 1 && fv2.w() == 13 && lp > 0) {
                        this.hu();
                        return;
                    }
                    switch (this.cU) {
                        case 1: {
                            this.hv();
                            return;
                        }
                        case 2: {
                            this.hw();
                            return;
                        }
                        case 3: {
                            if (fv2.w() != this.lv) {
                                this.lr = 0;
                                this.g = null;
                                this.cU = 1;
                                return;
                            }
                            this.hD();
                            return;
                        }
                        case 4: {
                            this.hx();
                            return;
                        }
                        case 5: {
                            this.hy();
                            return;
                        }
                        case 6: {
                            this.hB();
                            return;
                        }
                        case 7: {
                            this.hz();
                            return;
                        }
                    }
                    this.ge();
                    return;
                }
            } else {
                fi.eL();
                fL.K("L\u1ed7i ch\u1ecdn map c\u00e2u c\u00e1!");
            }
        }
    }

    public static boolean d(String string, String string2) {
        gK gK2;
        if ((gK2 = gK.b()) != null && "C\u00e1".equals(string)) {
            int n2;
            fS.be(1);
            lp += 1;
            String string3 = string2 == null ? "" : string2.toLowerCase();
            if (string3.indexOf("c\u00e1 m\u1eadp") != -1) {
                fS.bf(1);
            }
            if (gK2.ge != null && gK2.ge.length() > 0) {
                n2 = string3.indexOf(gK2.ge) != -1 ? 1 : 0;
                if (n2 != 0) {
                    gK2.lq += 1;
                    hN.jo();
                }
                fr.B("FISH c\u00e2u \u0111\u01b0\u1ee3c: " + string2 + (n2 != 0 ? " (\u0111\u00fang c\u00e1 nhi\u1ec7m v\u1ee5, " + gK2.lq + " con l\u01b0\u1ee3t n\u00e0y)" : " (kh\u00f4ng ph\u1ea3i " + gK2.ge + ")"));
            }
            if (bW == 0) {
                fv.a.fl();
                return true;
            }
            if (bW == 2 && (n2 = gK.x(string3)) != -1 && !gK.L(n2)) {
                fv.a.X(n2, 1);
            }
            return true;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void ge() {
        fv fv2 = fv.a;
        if (this.aj()) {
            this.ap = System.currentTimeMillis() + this.aH;
            this.ai();
            fU.f(1000L);
            this.hG();
            return;
        }
        if (fv2.w() != this.lv) {
            if (fv2.w() == -1) {
                if (!fE.t(13)) return;
                fU.f(3000L);
                return;
            }
            this.hC();
            if (dr && this.lu >= ln) {
                this.lu = 0;
                this.cU = 4;
                this.hI();
                return;
            }
            this.cU = 1;
            return;
        }
        if (this.ai()) {
            fU.f(1000L);
        }
        this.hC();
        this.cU = 2;
    }

    private void hB() {
        Vector vector;
        if ((vector = fs.a(15000L)) != null && !vector.isEmpty()) {
            int n2;
            fv fv2 = fv.a;
            this.lu = 0;
            int n3 = 0;
            int n4 = 0;
            for (n2 = 0; n2 < vector.size(); ++n2) {
                Object e2 = vector.elementAt(n2);
                if (!(e2 instanceof el)) continue;
                short s2 = ((el)e2).P;
                if (s2 != 443 && s2 != 447 && s2 != 448) {
                    if (s2 == 2135) {
                        this.lu += 1;
                        continue;
                    }
                    if (bW != 2 || !gK.K(s2) || gK.L(s2)) continue;
                    ++n3;
                    fv2.X(s2, 1);
                    fU.f(50L);
                    continue;
                }
                if (s2 == 448) {
                    ++n4;
                    continue;
                }
                ++n3;
                fv2.X(s2, 1);
                fU.f(50L);
            }
            if (dr && this.lu >= ln && !this.dp) {
                this.dp = true;
                this.cU = this.lt;
                this.lt = 0;
                this.lu = 0;
                this.hI();
                return;
            }
            this.dp = false;
            if (n3 < 25) {
                n2 = fs.a(vector, 25 - n3, false);
                n3 += n2;
                this.lu = Math.max(0, this.lu - n2);
            }
            if (n3 <= 0 && n4 > 1) {
                --n4;
                n3 = 1;
            }
            if (n3 <= 0) {
                this.T("R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y. Kh\u00f4ng th\u1ec3 c\u00e2u c\u00e1!");
                return;
            }
            fv2.X(448, 1);
            if (this.lt == 3) {
                this.cU = 2;
            } else if (this.lt == 4) {
                this.cU = 1;
            } else {
                if (this.lt == 5 || this.lt == 7) {
                    if (n3 < 2 && n4 > 1) {
                        ++n3;
                    }
                    if (n3 < 2) {
                        this.T("R\u01b0\u01a1ng \u0111\u1ed3 \u0111\u00e3 \u0111\u1ea7y. Kh\u00f4ng th\u1ec3 mua c\u1ea7n!");
                        return;
                    }
                    fU.f(50L);
                    fv2.X(448, 1);
                }
                this.cU = this.lt;
            }
            this.lt = 0;
            return;
        }
        fL.J("L\u1ed7i t\u1ea3i d\u1eef li\u1ec7u t\u00fai \u0111\u1ed3!");
        fU.f(1000L);
    }

    private void hx() {
        fv fv2 = fv.a;
        if (dr && this.lu >= ln) {
            this.lu = 0;
            this.ai();
            fU.f(1000L);
            this.hI();
            return;
        }
        if (this.aj()) {
            this.ap = System.currentTimeMillis() + this.aH;
            this.ai();
            fU.f(1000L);
            this.hG();
            return;
        }
        if (fv2.w() == 13) {
            int n2 = lo > 0 ? lo : 1;
            for (int i2 = 0; i2 < n2 && fi.b() == this; ++i2) {
                gL.a.ap(448, 1);
                fU.f(10L);
            }
            fU.f(3000L);
            this.cU = 1;
            return;
        }
        this.hA();
    }

    private void hy() {
        if (fv.a.w() != 13) {
            this.hA();
            return;
        }
        gL gL2 = gL.a;
        int n2 = fH.i.H();
        if (this.lv == 14) {
            gL2.ap(458, 1);
        } else if (this.lv == 15) {
            if (gL2.K() < 10000) {
                this.T("Kh\u00f4ng \u0111\u1ee7 xu mua v\u00e9 c\u00e2u c\u00e1 l\u00f3c");
                return;
            }
            gL2.ap(459, 1);
        } else {
            if (this.lv != 16) {
                return;
            }
            if (gL2.T() < 2 && gL2.M() < 2) {
                this.T("Kh\u00f4ng \u0111\u1ee7 l\u01b0\u1ee3ng mua v\u00e9 c\u00e2u c\u00e1 m\u1eadp");
                return;
            }
            gL2.ap(460, 2);
        }
        if (fH.i.b(n2, 15000L)) {
            fU.f(500L);
        }
        if (this.cU != 6) {
            this.cU = 1;
        }
    }

    boolean aj() {
        if ((ds || this.du) && System.currentTimeMillis() > this.ap) {
            return true;
        }
        return false;
    }

    @Override
    protected void eC() {
        gJ.dR();
    }

    public static void hK() {
        gK gK2;
        if ((gK2 = gK.b()) != null) {
            gK2.cU = 3;
            gK2.hJ();
            fH.h.fR();
        }
    }

    static boolean K(int n2) {
        if (n2 == 444 || n2 >= 449 && n2 <= 456) {
            return true;
        }
        return false;
    }

    public static boolean am() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(bV);
            dataOutputStream.writeByte(bW);
            dataOutputStream.writeBoolean(dq);
            dataOutputStream.writeBoolean(dr);
            dataOutputStream.writeUTF(gd);
            dataOutputStream.writeByte(bX);
            dataOutputStream.writeBoolean(ds);
            dataOutputStream.writeInt(lm);
            dataOutputStream.writeInt(ln);
            dataOutputStream.writeBoolean(dt);
            dataOutputStream.writeInt(lo);
            dataOutputStream.flush();
            return fK.b("_fish_settings", byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static void a(byte[] byArray, int[][] nArray, int n2, int n3) {
        int[][][][] nArray2 = gJ.a();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < 4; ++i2) {
            stringBuffer.append(i2 == 0 ? "" : "/").append((int)gJ.a(nArray, nArray2[i2]));
        }
        String string = System.currentTimeMillis() + "_" + n2 + "_phim" + n3 + "_diem" + stringBuffer.toString().replace((char)47, (char)45);
        fu.a(fu.k() + "arrow_shot/" + string + ".png", byArray);
        fr.B("FISH m\u0169i t\u00ean " + n2 + " \u0111i\u1ec3m " + stringBuffer + " -> ph\u00edm " + n3);
    }

    private int ae() {
        int n2;
        if ((n2 = gL.a.X(this.lv)) > 0) {
            return gK.k(0, n2);
        }
        return -1;
    }

    private void hH() {
        fh fh2;
        if ((fh2 = gM.e()) == null) {
            fL.J("Ch\u01b0a g\u1eafn Auto Farm");
            return;
        }
        fi.b(fh2);
    }

    private int af() {
        Vector vector;
        if ((vector = fs.a(15000L)) == null) {
            return -1;
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof el)) continue;
            short s2 = ((el)e2).P;
            if (s2 == 446) {
                ++n2;
                continue;
            }
            if (s2 == 445) {
                ++n3;
                continue;
            }
            if (s2 != 442) continue;
            ++n4;
        }
        return gK.b(n2, n3, n4, bX);
    }

    private void hz() {
        gL gL2 = gL.a;
        int n2 = this.af();
        if (n2 == -1) {
            fL.J("L\u1ed7i t\u1ea3i d\u1eef li\u1ec7u t\u00fai \u0111\u1ed3!");
            fU.f(1000L);
            return;
        }
        if (gK.J(n2)) {
            int n3 = fH.c.H();
            gL2.bC(n2);
            fH.c.b(n3, 5000L);
            this.cU = 1;
            return;
        }
        if (bX == 0) {
            this.T("B\u1ea1n kh\u00f4ng c\u00f3 c\u1ea7n c\u00e2u v\u00e0 kh\u00f4ng b\u1eadt auto mua c\u1ea7n c\u00e2u!");
            return;
        }
        if (fv.a.w() != 13) {
            this.hA();
            return;
        }
        int n4 = fH.i.H();
        if (bX == 3) {
            if (gL2.K() < 10000) {
                this.T("Kh\u00f4ng \u0111\u1ee7 xu mua c\u1ea7n c\u00e2u Tre");
                return;
            }
            gL2.ap(442, 1);
        } else if (bX == 2) {
            if (gL2.T() < 25 && gL2.M() < 25) {
                this.T("Kh\u00f4ng \u0111\u1ee7 l\u01b0\u1ee3ng mua c\u1ea7n c\u00e2u S\u1eaft");
                return;
            }
            gL2.ap(445, 2);
        } else {
            if (bX != 1) {
                this.T("L\u1ed7i mua c\u1ea7n c\u00e2u!");
                return;
            }
            if (gL2.T() < 100 && gL2.M() < 100) {
                this.T("Kh\u00f4ng \u0111\u1ee7 l\u01b0\u1ee3ng mua c\u1ea7n c\u00e2u VIP");
                return;
            }
            gL2.ap(446, 2);
        }
        if (fH.i.b(n4, 15000L)) {
            fU.f(500L);
        }
        if (this.cU != 6) {
            this.cU = 1;
        }
    }

    public static boolean al() {
        gK gK2;
        if ((gK2 = gK.b()) != null && gK2.cU == 3) {
            return true;
        }
        return false;
    }

    @Override
    protected boolean boolean_u() {
        return true;
    }

    public int ag() {
        if (!this.aj()) {
            return 0;
        }
        if (this.du) {
            return 2;
        }
        return 1;
    }

    public static void aD() {
        gK gK2 = gK.gK_a();
        gK2.h();
        fi.void_a(gK2);
        fL.J("B\u1eadt auto c\u00e2u c\u00e1");
    }

    private void hw() {
        fv fv2 = fv.a;
        if (!this.ah()) {
            if (fv2.w() != this.lv) {
                this.cU = 1;
                return;
            }
            int[][] nArray = gK.a(this.lv);
            if (nArray != null && this.ls < nArray.length) {
                int[] nArray2 = nArray[gK.k(0, nArray.length - 1)];
                int n2 = fH.h.H();
                if (!gL.a.w(nArray2[0], nArray2[1])) {
                    this.ls += 1;
                    return;
                }
                if (fH.h.b(n2, 5000L)) {
                    this.ls = 0;
                    return;
                }
                this.ls += 1;
                return;
            }
            this.ls = 0;
            gK gK2 = this;
            gK2.e(gK2.ae(), true);
        }
    }

    private void hC() {
        fv fv2 = fv.a;
        fv2.fg();
        try {
            Vector vector = fs.a(15000L);
            if (vector != null) {
                int n2;
                int n3;
                this.lu = 0;
                int n4 = 0;
                int n5 = 0;
                int n6 = 0;
                for (n3 = 0; n3 < vector.size(); ++n3) {
                    Object e2 = vector.elementAt(n3);
                    if (!(e2 instanceof el)) continue;
                    n2 = ((el)e2).P;
                    if (n2 == 2135) {
                        if (!dr) continue;
                        this.lu += 1;
                        continue;
                    }
                    if (n2 == 446) {
                        ++n4;
                        continue;
                    }
                    if (n2 == 445) {
                        ++n5;
                        continue;
                    }
                    if (n2 != 442) continue;
                    ++n6;
                }
                n3 = gK.b(n4, n5, n6);
                if (n3 != -1 && gK.v(gL.a.ah(), n3)) {
                    n2 = fH.c.H();
                    gL.a.bC(n3);
                    fH.c.b(n2, 5000L);
                }
            }
            return;
        }
        finally {
            fv2.eu();
        }
    }

    public static boolean v(int n2, int n3) {
        if (n3 != -1 && (n2 == -1 || n2 < n3)) {
            return true;
        }
        return false;
    }

    static String s(String string) {
        String string2;
        if ((string2 = string == null ? "" : string.toLowerCase().trim()).startsWith("con ")) {
            return string2.substring(4).trim();
        }
        return string2;
    }

    public void hF() {
        this.ap = System.currentTimeMillis() + this.aH;
    }

    private void hA() {
        fv fv2;
        if (fE.boolean_n((fv2 = fv.a).w())) {
            int n2 = fv2.w();
            fv2.V(364, 64);
            fv2.W(13, -1);
            if (fE.a(n2, 15000L)) {
                fU.f(1000L);
            }
            return;
        }
        if (fE.t(13)) {
            fU.f(1000L);
        }
    }

    public static void c(byte[][] byArray) {
        gK gK2;
        if ((gK2 = gK.b()) != null) {
            gK2.g = byArray;
            gK2.lr = 2;
        }
    }

    @Override
    public boolean boolean_b(String string) {
        if (!string.startsWith("B\u1ea1n v\u1eeba b\u00e1n") && !string.startsWith("B\u1ea1n kh\u00f4ng c\u00f2n c\u00e1 \u0111\u1ec3 b\u00e1n")) {
            if (string.startsWith("M\u00e3 pin")) {
                fl.eV();
                fH.d.fR();
                return true;
            }
            if (string.startsWith("B\u1ea1n \u0111\u00e3 mua v\u1eadt ph\u1ea9m th\u00e0nh c\u00f4ng")) {
                if (this.cU != 4 && this.cU != 5 && this.cU != 7) {
                    return false;
                }
                fH.i.fR();
                return true;
            }
            if (string.startsWith("B\u1ea1n kh\u00f4ng th\u1ec3 ng\u1ed3i \u1edf \u0111\u00e2y")) {
                this.cU = 2;
                this.ls -= this.fg;
                gL.a.ff();
                fH.h.fR();
                return true;
            }
            if (string.indexOf("c\u1ea7n s\u1eed d\u1ee5ng c\u1ea7n c\u00e2u") == -1 && string.indexOf("ph\u1ea3i c\u00f3 c\u1ea7n") == -1) {
                if (string.indexOf("c\u1ea7n v\u00e9 c\u00e2u") != -1 || string.indexOf("ph\u1ea3i c\u00f3 v\u00e9") != -1) {
                    if (!dq) {
                        this.T(string + "\nB\u1ea1n kh\u00f4ng b\u1eadt auto mua v\u00e9 c\u00e2u!");
                    } else {
                        int n2 = this.cU;
                        this.cU = 5;
                        if (n2 == 2) {
                            gL.a.ff();
                            fH.h.fR();
                        } else if (n2 == 1) {
                            fH.j.fR();
                        }
                    }
                    return true;
                }
                if (string.indexOf("c\u1ea7n s\u1eed d\u1ee5ng m\u1ed3i c\u00e2u") == -1 && string.indexOf("ph\u1ea3i c\u00f3 m\u1ed3i") == -1) {
                    if (string.startsWith("R\u01b0\u01a1ng \u0111\u00e3 \u0111\u1ea7y")) {
                        this.lt = this.cU;
                        this.cU = 6;
                        if (this.lt == 4 || this.lt == 5 || this.lt == 7) {
                            fH.i.fR();
                        }
                        return true;
                    }
                    if ((string.startsWith("B\u1ea1n c\u1ea7n \u00edt nh\u1ea5t") || string.startsWith("B\u1ea1n ph\u1ea3i c\u00f2n d\u01b0 \u00edt nh\u1ea5t")) && string.indexOf("trong r\u01b0\u01a1ng") != -1 && string.indexOf("c\u00e2u c\u00e1") != -1) {
                        this.lt = this.cU;
                        this.cU = 6;
                        gL.a.ff();
                        fH.h.fR();
                        return true;
                    }
                    return super.boolean_b(string);
                }
                this.cU = 4;
                gL.a.ff();
                fL.J("Em \u0111i mua m\u1ed3i c\u00e2u");
                fH.h.fR();
                return true;
            }
            this.cU = 7;
            gL.a.ff();
            fH.h.fR();
            return true;
        }
        lp = 0;
        fH.d.fR();
        return true;
    }

    private void e(int n2, boolean bl2) {
        fv fv2 = fv.a;
        if (!bl2 || n2 <= 0 || fv2.B() != n2) {
            int n3 = fv2.w();
            int n4 = fv2.B();
            int n5 = fH.j.H();
            fv2.W(this.lv, n2);
            if (gK.a(n3, n4, n5, 15000L)) {
                if (fv2.w() == this.lv) {
                    fU.f(1000L);
                    return;
                }
                fU.f(3500L);
            }
        }
    }

    @Override
    protected void j(String string, String string2) {
        if ("admin".equals(string)) {
            if (string2.startsWith("B\u1ea1n nh\u1eadn \u0111\u01b0\u1ee3c m\u1ed9t kim c\u01b0\u01a1ng xanh")) {
                fS.bg(1);
                this.lu += 1;
                return;
            }
        } else if (lp > 0 && ("Fish".equals(string) || "banca".equals(string)) && string2.startsWith("B\u1ea1n v\u1eeba b\u00e1n m\u1ed9t con c\u00e1")) {
            lp = 0;
            fH.d.fR();
        }
    }

    private void hG() {
        if (this.du) {
            this.du = false;
            fr.B("FISH t\u1edbi h\u1eb9n v\u1ec1 farm c\u1ee7a Nhi\u1ec7m v\u1ee5: th\u00f4i c\u00e2u, tr\u1ea3 quy\u1ec1n cho Nhi\u1ec7m v\u1ee5");
            fi.eJ();
            return;
        }
        this.hH();
    }

    static boolean J(int n2) {
        if (n2 == 442 || n2 == 445 || n2 == 446) {
            return true;
        }
        return false;
    }

    public static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("_fish_settings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                bV = dataInputStream.readByte();
                bW = dataInputStream.readByte();
                dq = dataInputStream.readBoolean();
                dr = dataInputStream.readBoolean();
                gd = dataInputStream.readUTF();
                bX = dataInputStream.readByte();
                ds = dataInputStream.readBoolean();
                lm = dataInputStream.readInt();
                ln = dataInputStream.readInt();
                dataInputStream.readBoolean();
                dt = true;
                try {
                    lo = dataInputStream.readInt();
                    return;
                }
                catch (EOFException eOFException) {
                    return;
                }
            }
            catch (Exception exception) {
                fK.I("_fish_settings");
            }
        }
    }

    private void hE() {
        byte[][] byArray = this.g;
        this.g = null;
        if (byArray != null) {
            int n2;
            if (!gJ.A()) {
                gJ.ht();
                this.eG();
                return;
            }
            gL gL2 = gL.a;
            int[][][] nArrayArray = new int[byArray.length][][];
            int[] nArray = new int[byArray.length];
            for (n2 = 0; n2 < byArray.length; ++n2) {
                nArrayArray[n2] = gL2.a(byArray[n2]);
                nArray[n2] = gJ.b(nArrayArray[n2]);
                gL2.bB(nArray[n2]);
            }
            if (fr.bX) {
                fr.B("FISH b\u1ea5m xong " + byArray.length + " m\u0169i t\u00ean");
                for (n2 = 0; fr.bY && n2 < byArray.length; ++n2) {
                    gK.a(byArray[n2], nArrayArray[n2], n2, nArray[n2]);
                }
            }
        }
    }

    private void hI() {
        fh fh2;
        if ((fh2 = gM.h()) == null) {
            fL.J("Ch\u01b0a g\u1eafn Auto B\u00e1n \u0110\u00e1");
            return;
        }
        fi.b(fh2);
    }

    public static gK b() {
        fh fh2;
        if ((fh2 = fi.b()) instanceof gK) {
            return (gK)fh2;
        }
        return null;
    }

    public void h() {
        this.lv = bV == 2 ? 16 : (bV == 1 ? 15 : 14);
        this.cU = 0;
        this.lr = 0;
        this.lt = 0;
        this.ls = 0;
        this.fg = -1;
        this.lu = 0;
        this.g = null;
        lp = 0;
        this.aH = (long)lm * 60000L;
        this.ge = null;
        this.lq = 0;
        this.du = false;
        gJ.dR();
        gJ.ht();
    }

    public static void o(boolean bl2) {
        gK gK2;
        if ((gK2 = gK.b()) != null) {
            if (bl2) {
                gK2.eG();
                gL.a.hM();
                gK2.hJ();
                return;
            }
            gK2.cU = 2;
        }
    }

    public static String h(int n2) {
        int n3 = n2 % 60;
        int n4 = n2 / 60 % 60;
        int n5 = n2 / 3600 % 24;
        String string = (n5 < 10 ? "0" : "") + n5;
        String string2 = (n4 < 10 ? "0" : "") + n4;
        String string3 = (n3 < 10 ? "0" : "") + n3;
        if (n5 > 0) {
            return string + ":" + string2 + ":" + string3;
        }
        if (n4 > 0) {
            return string2 + ":" + string3;
        }
        return string3;
    }

    boolean ak() {
        if (dr && this.lu >= ln || this.aj()) {
            return true;
        }
        return false;
    }

    public static int x(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = string.toLowerCase().trim();
        for (int i2 = 0; i2 < ai.length; ++i2) {
            if (string2.indexOf(ai[i2]) == -1 && ai[i2].indexOf(string2) == -1) continue;
            return ab[i2];
        }
        return -1;
    }

    public static int b(int n2, int n3, int n4, int n5) {
        if (n2 > 0) {
            return 446;
        }
        if (n5 == 1) {
            return 0;
        }
        if (n3 > 0) {
            return 445;
        }
        if (n5 == 2) {
            return 0;
        }
        if (n4 > 0) {
            return 442;
        }
        return 0;
    }

    private void hD() {
        if (gL.a.V()) {
            switch (this.lr) {
                case 1: {
                    this.lr = 0;
                    this.eG();
                    if (dr && this.lu >= ln) {
                        this.lu = 0;
                        gL.a.ff();
                        fU.f(1000L);
                        this.hI();
                        return;
                    }
                    if (this.aj()) {
                        this.ap = System.currentTimeMillis() + this.aH;
                        gL.a.ff();
                        fU.f(1000L);
                        this.hG();
                        return;
                    }
                    gL.a.hL();
                    return;
                }
                case 2: {
                    this.lr = 0;
                    this.eG();
                    this.hE();
                    return;
                }
                case 3: {
                    this.lr = 0;
                    this.eG();
                    gL.a.hM();
                    return;
                }
            }
            if (this.a(30000L)) {
                if (this.ai()) {
                    fU.f(1000L);
                }
                this.lr = 0;
                this.g = null;
                this.ls -= this.fg;
                this.cU = 2;
            }
        }
    }

    private static boolean a(int n2, int n3, int n4, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv.a.w() == n2 && fv.a.B() == n3) {
            if (fH.j.H() != n4) {
                return true;
            }
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    private void T(String string) {
        if (this.boolean_w() && this.du && this.ge != null) {
            fr.B("FISH d\u1eebng c\u00e2u, tr\u1ea3 quy\u1ec1n cho " + this.fh_a() + ": " + string);
            this.du = false;
            fL.J(string);
            fi.eJ();
            return;
        }
        fi.eL();
        fJ.eA();
        fL.K(string);
    }

    private void hv() {
        fv fv2 = fv.a;
        if (!this.ah()) {
            if (fv2.w() == this.lv) {
                this.cU = 2;
                return;
            }
            if (fv2.w() != -1 && !fE.boolean_n(fv2.w())) {
                fv2.fc();
                fU.f(2000L);
                return;
            }
            if (fv2.w() == -1) {
                fv2.aS(1);
                fv2.T(9);
                if (fE.b(15000L)) {
                    fU.f(3500L);
                    return;
                }
            } else {
                if (this.lv == 14) {
                    fv2.V(460, 97);
                } else if (this.lv == 15) {
                    fv2.V(36, 97);
                } else if (this.lv == 16) {
                    fv2.V(324, 157);
                }
                gK gK2 = this;
                gK2.e(gK2.ae(), false);
            }
        }
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        if (ds) {
            int n3 = (int)((this.ap - System.currentTimeMillis()) / 1000L);
            fz.a(graphics, "Farming: " + (n3 > 0 ? gK.h(n3) : "xin ch\u1edd..."), n2);
            n2 += 20;
        }
        fz.a(graphics, "C\u00e1 c\u00e2u \u0111\u01b0\u1ee3c: " + fS.iS, n2);
        fz.a(graphics, "C\u00e1 m\u1eadp: " + fS.iT, n2 += 16);
        if (dr) {
            fz.a(graphics, "KCX: +" + fS.iU, n2 += 16);
        }
    }

    public static synchronized gK gK_a() {
        if (a == null) {
            a = new gK();
        }
        return a;
    }

    public static int b(int n2, int n3, int n4) {
        if (n2 > 0) {
            return 446;
        }
        if (n3 > 0) {
            return 445;
        }
        if (n4 > 0) {
            return 442;
        }
        return -1;
    }

    public void ad(String string) {
        int n2 = gK.w(string);
        this.ge = gK.s(string);
        this.lq = 0;
        if (n2 > 0) {
            this.lv = n2;
        }
        fr.B("FISH nhi\u1ec7m v\u1ee5 c\u1ea7n \"" + string + "\" -> map " + this.lv + (n2 > 0 ? "" : " (kh\u00f4ng tra \u0111\u01b0\u1ee3c map theo t\u00ean, gi\u1eef map c\u00e0i \u0111\u1eb7t)"));
    }

    private boolean ah() {
        if (!gL.a.I()) {
            return false;
        }
        fv fv2 = fv.a;
        int n2 = fv2.w();
        fv2.V(258, 156);
        gL.a.fk();
        if (fE.a(n2, 15000L)) {
            fU.f(3500L);
        }
        return true;
    }
}

