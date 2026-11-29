package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class dq
implements cT {
    private static aT r;
    private static Image m;
    private static int eD;
    private static Image j;
    private static aT q;
    private static aT f_s;
    private static aT[] b;
    private static Image l;
    private static aT u;
    private static int eF;
    private static int eE;
    private static int aV;
    private static Image[] var_javax_microedition_lcdui_Image_arr_e;
    private static byte[][] var_byte_arr_arr_e;
    private static aT t;
    private static Image[] f;
    private static Image k;
    private static int eG;
    public dq() {
        try {
            fd.K = Image.createImage((String)(et.java_lang_String_d() + "/12Plus.png"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        aL.i(et.bw);
        i.var_aT_d = aT.a("5", 50, 48);
        i.var_aT_e = aT.a("2", 11, 10);
        fd.L = aL.a("transtab");
        dT.h[0] = aL.a("s1");
        dT.h[1] = aL.a("s2");
        dM.A = aT.a("arrowup", 9, 6);
        dD.z = aT.a("busy", 16, 16);
        dr.v = aT.a("cmd", 24, 24);
        dp.w = aL.a("bar");
        dp.var_javax_microedition_lcdui_Image_v = aL.a("arF");
        aT.a("icon", 17, 19);
        i.var_aT_c = new aT(aL.a("dauhoathi"), 9, 9);
        r = aT.a("check", 12, 12);
        eu.var_aT_H = aT.a("tb", 4, 19);
        q = aT.a("round", 8, 8);
        dM.B = aT.a("ar2", 4, 6);
        f_s = new aT(aL.a("arW"), 6, 11);
        for (int i2 = 0; i2 < 2; ++i2) {
            dx.f_g[i2] = aL.a("cl".concat(String.valueOf(i2)));
        }
        aL.h();
        try {
            dF.B = Image.createImage((String)(et.java_lang_String_d() + "/on/msg0.on"));
            ei.G = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/stat.on")), 11, 11);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    static {
        byte[][] byArrayArray = new byte[13][];
        byte[] byArray = new byte[9];
        byArray[0] = 4;
        byArray[1] = 6;
        byArray[2] = 17;
        byArray[3] = 0;
        byArray[4] = 27;
        byArray[5] = 14;
        byArray[6] = 0;
        byArray[7] = 27;
        byArray[8] = 36;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[9];
        byArray2[0] = 4;
        byArray2[1] = 6;
        byArray2[2] = 17;
        byArray2[3] = 0;
        byArray2[4] = 17;
        byArray2[5] = 13;
        byArray2[6] = 0;
        byArray2[7] = 37;
        byArray2[8] = 13;
        byArrayArray[1] = byArray2;
        byte[] byArray3 = new byte[12];
        byArray3[0] = 4;
        byArray3[1] = 6;
        byArray3[2] = 17;
        byArray3[3] = 0;
        byArray3[4] = 17;
        byArray3[5] = 13;
        byArray3[6] = 0;
        byArray3[7] = 37;
        byArray3[8] = 13;
        byArray3[9] = 0;
        byArray3[10] = 27;
        byArray3[11] = 36;
        byArrayArray[2] = byArray3;
        byte[] byArray4 = new byte[15];
        byArray4[0] = 4;
        byArray4[1] = 6;
        byArray4[2] = 17;
        byArray4[3] = 0;
        byArray4[4] = 17;
        byArray4[5] = 13;
        byArray4[6] = 0;
        byArray4[7] = 37;
        byArray4[8] = 13;
        byArray4[9] = 0;
        byArray4[10] = 17;
        byArray4[11] = 36;
        byArray4[12] = 0;
        byArray4[13] = 37;
        byArray4[14] = 36;
        byArrayArray[3] = byArray4;
        byte[] byArray5 = new byte[18];
        byArray5[0] = 4;
        byArray5[1] = 6;
        byArray5[2] = 17;
        byArray5[3] = 0;
        byArray5[4] = 17;
        byArray5[5] = 13;
        byArray5[6] = 0;
        byArray5[7] = 37;
        byArray5[8] = 13;
        byArray5[9] = 0;
        byArray5[10] = 17;
        byArray5[11] = 36;
        byArray5[12] = 0;
        byArray5[13] = 37;
        byArray5[14] = 36;
        byArray5[15] = 0;
        byArray5[16] = 27;
        byArray5[17] = 30;
        byArrayArray[4] = byArray5;
        byte[] byArray6 = new byte[15];
        byArray6[0] = 4;
        byArray6[1] = 6;
        byArray6[2] = 17;
        byArray6[3] = 0;
        byArray6[4] = 17;
        byArray6[5] = 13;
        byArray6[6] = 0;
        byArray6[7] = 37;
        byArray6[8] = 13;
        byArray6[9] = 0;
        byArray6[10] = 17;
        byArray6[11] = 28;
        byArray6[12] = 0;
        byArray6[13] = 37;
        byArray6[14] = 28;
        byArrayArray[5] = byArray6;
        byte[] byArray7 = new byte[18];
        byArray7[0] = 4;
        byArray7[1] = 6;
        byArray7[2] = 17;
        byArray7[3] = 0;
        byArray7[4] = 17;
        byArray7[5] = 13;
        byArray7[6] = 0;
        byArray7[7] = 37;
        byArray7[8] = 13;
        byArray7[9] = 0;
        byArray7[10] = 17;
        byArray7[11] = 28;
        byArray7[12] = 0;
        byArray7[13] = 37;
        byArray7[14] = 28;
        byArray7[15] = 0;
        byArray7[16] = 27;
        byArray7[17] = 36;
        byArrayArray[6] = byArray7;
        byte[] byArray8 = new byte[18];
        byArray8[0] = 4;
        byArray8[1] = 6;
        byArray8[2] = 17;
        byArray8[3] = 0;
        byArray8[4] = 17;
        byArray8[5] = 13;
        byArray8[6] = 0;
        byArray8[7] = 37;
        byArray8[8] = 13;
        byArray8[9] = 0;
        byArray8[10] = 17;
        byArray8[11] = 28;
        byArray8[12] = 0;
        byArray8[13] = 37;
        byArray8[14] = 28;
        byArray8[15] = 0;
        byArray8[16] = 27;
        byArray8[17] = 20;
        byArrayArray[7] = byArray8;
        byte[] byArray9 = new byte[6];
        byArray9[0] = 4;
        byArray9[1] = 6;
        byArray9[2] = 17;
        byArray9[3] = 8;
        byArray9[4] = 27;
        byArray9[5] = 36;
        byArrayArray[8] = byArray9;
        byte[] byArray10 = new byte[6];
        byArray10[0] = 4;
        byArray10[1] = 6;
        byArray10[2] = 17;
        byArray10[3] = 9;
        byArray10[4] = 27;
        byArray10[5] = 36;
        byArrayArray[9] = byArray10;
        byte[] byArray11 = new byte[6];
        byArray11[0] = 4;
        byArray11[1] = 6;
        byArray11[2] = 17;
        byArray11[3] = 10;
        byArray11[4] = 27;
        byArray11[5] = 36;
        byArrayArray[10] = byArray11;
        byte[] byArray12 = new byte[6];
        byArray12[0] = 4;
        byArray12[1] = 6;
        byArray12[2] = 17;
        byArray12[3] = 0;
        byArray12[4] = 27;
        byArray12[5] = 36;
        byArrayArray[11] = byArray12;
        byte[] byArray13 = new byte[6];
        byArray13[0] = 4;
        byArray13[1] = 6;
        byArray13[2] = 17;
        byArray13[3] = 0;
        byArray13[4] = 27;
        byArray13[5] = 14;
        byArrayArray[12] = byArray13;
        var_byte_arr_arr_e = byArrayArray;
        eu.cO = 0;
        int[] nArray = new int[6];
        nArray[0] = 6201499;
        nArray[1] = 2378578;
        nArray[2] = 8705740;
        nArray[3] = 2716523;
        nArray[4] = 16701696;
        nArray[5] = 7042560;
        dM.j = nArray;
        aV = 0;
        eD = 35217;
        eE = 32382;
        eF = 23135;
        eG = 14414578;
    }

    @Override
    public final void k(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(eD);
        graphics.fillRect(2, n3, n4, n5);
    }

    @Override
    public final void a(Graphics graphics, String string, int n2, int n3, int n4) {
        fd.var_fc_a.a(graphics, string, n2, n3, n4);
    }

    private static void d(Graphics graphics, x x2) {
        int n2 = 0;
        while (n2 < 2) {
            int n3;
            if ((n3 = var_byte_arr_arr_e[x2.f[x2.bd]][n2++]) == 0 || n3 == 4) {
                n3 += x2.bc;
            }
            if (x2.bc == 0 && x2.f[x2.bd] == 11 && n3 == 0) {
                n3 = 11;
            }
            byte by2 = var_byte_arr_arr_e[x2.f[x2.bd]][n2++];
            byte by3 = var_byte_arr_arr_e[x2.f[x2.bd]][n2++];
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[n3], x2.H - 27 + by2, x2.I - 36 + by3, 3);
        }
        b[x2.be].a(x2.f[x2.bd], x2.H - 27 + 5, x2.I - 36 + 7, 0, 3, graphics);
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2) {
        int n5 = 0;
        if (n4 == 2) {
            n5 = 1;
        }
        r.a(n5, n2, n3 + g.f_l / 2, 0, graphics);
        if (bl2) {
            r.a(2, n2, n3 + g.f_l / 2, 0, graphics);
        }
        fd.var_fc_a.a(graphics, et.cJ, n2 + 15, n3 + dq.r.cX / 2, 0);
    }

    @Override
    public final void l(Graphics graphics, int n2, int n3, int n4, int n5) {
        u.a(0, n2, n3, 0, graphics);
        u.a(1, n2 + n4 - 10, n3, 0, graphics);
        u.a(2, n2, n3 + n5 - 10, 0, graphics);
        u.a(3, n2 + n4 - 10, n3 + n5 - 10, 0, graphics);
        graphics.setColor(29555);
        graphics.fillRect(n2 + 10, n3 + 1, n4 - 20, n5 - 2);
        graphics.fillRect(n2 + 1, n3 + 10, 9, n5 - 20);
        graphics.fillRect(n2 + n4 - 10, n3 + 10, 9, n5 - 20);
        graphics.setColor(16777215);
        graphics.fillRect(n2 + 10, n3, n4 - 20, 1);
        graphics.fillRect(n2 + 10, n3 + n5 - 1, n4 - 20, 1);
        graphics.fillRect(n2, n3 + 10, 1, n5 - 20);
        graphics.fillRect(n2 + n4 - 1, n3 + 10, 1, n5 - 20);
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        q.a(0 + (n8 << 2), n2, n3, 0, graphics);
        q.a(1 + (n8 << 2), n2 + n4 - 8, n3, 0, graphics);
        q.a(2 + (n8 << 2), n2, n3 + n5 - 8, 0, graphics);
        q.a(3 + (n8 << 2), n2 + n4 - 8, n3 + n5 - 8, 0, graphics);
        dM.c(n2 + 8, n3, n4 - 16, 8, n6, graphics);
        graphics.fillRect(n2 + 8, n3 + n5 - 8, n4 - 16, 7);
        graphics.fillRect(n2, n3 + 8, n4, n5 - 16);
        dM.c(n2 + 8, n3, n4 - 16, 1, n7, graphics);
        graphics.fillRect(n2 + 8, n3 + n5 - 1, n4 - 16, 1);
        graphics.fillRect(n2, n3 + 8, 1, n5 - 16);
        graphics.fillRect(n2 + n4 - 1, n3 + 8, 1, n5 - 16);
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, boolean bl2, int n5, int[] nArray) {
        int n6;
        fd.d.a(graphics, et.bW + n5, fd.ib, fd.ic + n2 * n4 / 2 - 20, 2);
        graphics.translate(fd.ib - (n2 * n3 + 10) / 2 + 4, fd.ic - n2 * n4 / 2 + 4);
        graphics.setClip(0, 3, n2 * n3 + 2, n2 * n4 - 32);
        graphics.translate(1, -w.aO);
        if (!bl2) {
            int n7 = n2;
            fd.var_dq_a.g(graphics, n5 % n3 * n2, n5 / n3 * n2, n7, n7);
        }
        if ((n6 = (n4 = w.aO / n2 * n3) + n2 * 7 / n2 * n3 + n3) > nArray.length) {
            n6 = nArray.length;
        }
        while (n4 < n6) {
            ei.G.a(nArray[n4], n4 % n3 * n2 + n2 / 2, n4 / n3 * n2 + n2 / 2, 0, 3, graphics);
            ++n4;
        }
    }

    @Override
    public final void j(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (g.D == 1) {
            graphics.setColor(eE);
            graphics.fillRect(0, n3 + 1, n4, n5 - n3 + 1);
            return;
        }
        graphics.setColor(eE);
        graphics.fillRect(0, n3 + 1, n4, n5 - n3 + 2);
    }

    @Override
    public final void a(Graphics graphics, G g2, G g3, G g4) {
        if (g2 != null && g2.k != null) {
            fd.var_fc_b.a(graphics, g2.k, fd.l[0].H + 2, fd.l[0].I + fd.fp / 2 - g.k / 2, 0);
        }
        if (g3 != null && g3.k != null) {
            fd.var_fc_b.a(graphics, g3.k, fd.l[1].H + dF.bO / 2, fd.l[1].I + fd.fp / 2 - g.k / 2, 2);
        }
        if (g4 != null && g4.k != null) {
            fd.var_fc_b.a(graphics, g4.k, fd.l[2].H + dF.bO - 2, fd.l[2].I + fd.fp / 2 - g.k / 2, 1);
        }
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, eu eu2, boolean bl2) {
        if (bl2) {
            eu.var_aT_H.a(2, n2 + 1, n3 + 1, 0, graphics);
            eu.var_aT_H.a(3, n2 + n4 - 5, n3 + 1, 0, graphics);
            dM.c(n2 + 4, n3 + 1, n4 - 8, 2, 2716523, graphics);
            graphics.fillRect(n2 + 4, n3 + 18, n4 - 8, 2);
            dM.c(n2 + 4, n3 + 3, n4 - 8, 1, 2704964, graphics);
            dM.c(n2 + 4, n3 + 4, n4 - 8, 1, 5014141, graphics);
            dM.c(n2 + 4, n3 + 5, n4 - 8, 13, 6201499, graphics);
        } else {
            eu.var_aT_H.a(0, n2 + 1, n3 + 1, 0, graphics);
            eu.var_aT_H.a(1, n2 + n4 - 5, n3 + 1, 0, graphics);
            dM.c(n2 + 4, n3 + 2, n4 - 9, 1, 11074288, graphics);
            graphics.fillRect(n2 + 4, n3 + 18, n4 - 9, 1);
            dM.c(n2 + 4, n3 + 3, n4 - 9, 1, 2704964, graphics);
            dM.c(n2 + 4, n3 + 4, n4 - 9, 1, 5014141, graphics);
            dM.c(n2 + 4, n3 + 5, n4 - 9, 13, 6201499, graphics);
        }
        graphics.setClip(n2 + 3, n3 + 1, n4 - 8, n5 - 2);
        graphics.setColor(0);
        if (eu2.fe.equals("")) {
            fd.var_fc_a.a(graphics, eu2.ff, 5 + eu2.hl + n2, n3 + (n5 - g.f_j) / 2, 0);
        } else {
            fd.var_fc_c.a(graphics, eu2.fe, 5 + eu2.hl + n2, n3 + (n5 - g.f_j) / 2 + 1, 0);
        }
        if (eu2.p() && eu2.hn == 0 && (eu2.hp > 0 || eu2.hj / 5 % 2 == 0)) {
            graphics.setColor(16777215);
            graphics.fillRect(5 + eu2.hl + n2 + fd.var_fc_c.a(eu2.fe.substring(0, eu2.hi)) - 1 + 1, n3 + (n5 - eu.bp) / 2 + 2, 1, n5 - 5 * g.D);
        }
        if (bl2 && fd.p() - eu.hs < 2) {
            int n6 = fd.var_fc_a.a(eu.O[eu.hr]);
            graphics.setClip(0, 0, fd.var_int_C, fd.aF);
            dM.c(n2 + n4 - n6 - 4, n3 + 4, n6 + 1, n5 - 6, 8969676, graphics);
            dM.c(n2 + n4 - n6 - 4, n3 + 4, n6 + 1, 1, 5614233, graphics);
            fd.var_fc_a.a(graphics, eu.O[eu.hr], n2 + n4 - 3, n3 + 3, 1);
        }
    }

    @Override
    public final int i() {
        for (int i2 = 0; i2 < 3; ++i2) {
            if (!fd.a(fd.l[i2].H, fd.l[i2].I, dF.bO, fd.fp)) continue;
            return i2;
        }
        return -1;
    }

    @Override
    public final void bY() {
        try {
            int[] nArray = new int[6];
            nArray[0] = 21080;
            nArray[1] = 12313816;
            nArray[2] = 8703190;
            nArray[3] = 2713971;
            nArray[4] = 5107863;
            nArray[5] = 4559225;
            dM.j = nArray;
            q = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/round.on")), 8, 8);
            m = Image.createImage((String)(et.java_lang_String_d() + "/on/bg.on"));
            f = new Image[8];
            for (int i2 = 0; i2 < 8; ++i2) {
                dq.f[i2] = Image.createImage((String)(et.java_lang_String_d() + "/on/imgPopup" + i2 + ".on"));
            }
            u = new aT(Image.createImage((String)(et.java_lang_String_d() + "/barMoney.png")), 10, 10);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    @Override
    public final void h(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(12442838);
        int n6 = 0;
        int n7 = 30;
        if (n2 > 0) {
            n7 = 50;
            n6 = 40;
        }
        graphics.fillRect(4, dM.bj + 20 + g.f_j / 2 + n6 - n7 / 2, dM.a().C - 8, n7);
        fd.var_fc_a.a(graphics, n3 == 1 ? et.y[0] : et.y[1], dM.a().C / 2, dM.bj + 20, 2);
        dM.A.a(0, dM.a().C / 2 - 35 - n4 / 2, dM.bj + 20 + g.f_j / 2 + n6, 4, 3, graphics);
        dM.A.a(0, dM.a().C / 2 + 35 + n5 / 2, dM.bj + 20 + g.f_j / 2 + n6, 7, 3, graphics);
        GameMidlet.l.a(graphics, dM.a().C / 2 + 1, dM.bj + 87, false);
        fd.var_fc_a.a(graphics, et.bB + GameMidlet.l.var_java_lang_String_a, dM.a().C / 2, dM.bj + 100, 2);
        fd.var_fc_a.a(graphics, et.bp + GameMidlet.l.var_java_lang_String_c, dM.a().C / 2, dM.bj + 115, 2);
    }

    @Override
    public final void i(Graphics graphics, int n2, int n3, int n4, int n5) {
        int n6;
        int n7 = f[0].getWidth();
        int n8 = f[0].getHeight();
        graphics.drawImage(f[0], n2, n3, 0);
        for (n6 = 1; n6 < n4 / n7 - 1; ++n6) {
            graphics.drawImage(f[1], n2 + n7 * n6, n3, 0);
        }
        graphics.drawImage(f[1], n2 + n4 - (n7 << 1), n3, 0);
        graphics.drawImage(f[2], n2 + n4 - n7, n3, 0);
        if (n5 / n8 > 2) {
            for (n6 = 1; n6 < n5 / n8; ++n6) {
                graphics.drawImage(f[3], n2, n3 + n8 * n6, 0);
                graphics.drawImage(f[4], n2 + n4 - n7, n3 + n8 * n6, 0);
            }
            graphics.drawImage(f[3], n2, n3 + n5 - (n8 << 1), 0);
            graphics.drawImage(f[4], n2 + n4 - n7, n3 + n5 - (n8 << 1), 0);
        }
        if (n5 > (n8 << 1) - 20 && n5 <= n8 * 3) {
            graphics.drawImage(f[3], n2, n3 + n5 / 2 - n8 / 2, 0);
            graphics.drawImage(f[4], n2 + n4 - n7, n3 + n5 / 2 - n8 / 2, 0);
        }
        graphics.drawImage(f[5], n2, n3 + n5 - n8, 0);
        for (n6 = 1; n6 < n4 / n7 - 1; ++n6) {
            graphics.drawImage(f[6], n2 + n7 * n6, n3 + n5 - n8, 0);
        }
        graphics.drawImage(f[6], n2 + n4 - (n7 << 1), n3 + n5 - n8, 0);
        graphics.drawImage(f[7], n2 + n4 - n7, n3 + n5 - n8, 0);
        graphics.setColor(eF);
        graphics.fillRect(n2 + 10, n3 + 10, n4 - 20, n5 - 20);
    }

    @Override
    public final void a(Graphics graphics, x x2, boolean bl2) {
        if (x2.Z == -1) {
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[12], x2.H - 13, x2.I - 16, 0);
            return;
        }
        graphics.drawImage(l, x2.H - 13, x2.I - 16, 0);
        b[x2.be].a(x2.f[x2.bd], x2.H - 13 + 6, x2.I - 16 + 7, 0, 3, graphics);
        if (bl2) {
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[x2.bc + 4], x2.H - 13 + 6 + 7, x2.I - 16 + 7, 3);
        } else {
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[x2.bc + 4], x2.H - 13 + 6, x2.I - 16 + 17, 3);
        }
        graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[x2.bc], x2.H - 13 + 17, x2.I - 16 + 17, 3);
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10, int n11, int n12, int[] nArray, int[] nArray2, String string) {
        int n13;
        int n14;
        int n15;
        fd.N(graphics);
        this.a(graphics, n2, n3, n5, n4, dM.j[0], dM.j[1], 0);
        for (n15 = n7; n15 < n6; ++n15) {
            int n16 = n15;
            nArray[n16] = nArray[n16] + 1;
            if (nArray[n15] > 20) {
                nArray[n15] = 0;
            }
            n14 = nArray2[n15];
            if (dM.a().w[n15] > 5) {
                n14 = 0;
            }
            n13 = n15 - n7;
            q.a(n14 + 4, n2 + 3 + n13 * n8, n3 + 3, 0, graphics);
            dM.c(n2 + 11 + n13 * n8, n3 + 3, n9 - 16, n10 - 2, dM.j[2 + n14 / 2], graphics);
            graphics.fillRect(n2 + 3 + n13 * n8, n3 + 11, n9 - 1, n10);
            dM.c(n2 + 11 + n13 * n8, n3 + 3, n9 - 16, 1, dM.j[3 + n14 / 2], graphics);
            graphics.fillRect(n2 + 3 + n13 * n8, n3 + 11, 1, n10 + 1);
            graphics.fillRect(n2 + 2 + n9 + n13 * n8, n3 + 11, 1, n10 + 1);
        }
        n15 = n11;
        if (n11 >= n12) {
            n15 = n12 + n7;
        }
        for (n14 = n15 - 1; n14 >= n6; --n14) {
            int n17 = n14;
            nArray[n17] = nArray[n17] + 1;
            if (nArray[n14] > 20) {
                nArray[n14] = 0;
            }
            n11 = nArray2[n14];
            if (nArray[n14] > 5) {
                n11 = 0;
            }
            n13 = n14 - n7;
            if (n14 == n6) {
                q.a(n11 + 4, n2 + 3 + n13 * n8, n3 + 3, 0, graphics);
            }
            q.a(n11 + 5, n2 + 3 + n9 - 8 + n13 * n8, n3 + 3, 0, graphics);
            dM.c(n2 + 11 + n13 * n8, n3 + 3, n9 - 16, 8, dM.j[2 + n11 / 2], graphics);
            graphics.fillRect(n2 + 3 + n13 * n8, n3 + 11, n9 - 1, 15);
            dM.c(n2 + 11 + n13 * n8, n3 + 3, n9 - 16, 1, dM.j[3 + n11 / 2], graphics);
            graphics.fillRect(n2 + 3 + n13 * n8, n3 + 11, 1, 20);
            graphics.fillRect(n2 + 2 + n9 + n13 * n8, n3 + 11, 1, 15);
        }
        this.a(graphics, n2 + 3, n3 + n10, n5 - 6, n4 - n10 - 3, dM.j[2], dM.j[3], 1);
        dM.c(n2 + 4 + (n6 - n7) * n8, n3 + n10 / 2, n9 - 2, n10, dM.j[2], graphics);
        fd.var_fc_a.a(graphics, string, n2 + 3 + n9 / 2 + (n6 - n7) * n8, n3 + n10 / 2 - g.f_l / 2, 2);
    }

    @Override
    public final void a(dl dl2) {
        int n2;
        dl2.em = 176;
        dl2.en = dl2.at ? 170 : 130;
        if (dl2.em > fd.var_int_C) {
            dl2.em = fd.var_int_C;
            dl2.en = 100;
        }
        dl2.es = (dl2.en - 20) / 3;
        dl2.et = 10;
        dl2.ek = fd.ib - dl2.em / 2;
        dl2.el = fd.ic - dl2.en / 2 + 5;
        dl2.c.I = n2 = dl2.el + 15 + 4;
        dl2.e.var_int_H = dl2.f.var_int_H = dl2.er;
        dl2.d.var_int_H = dl2.f.var_int_H;
        dl2.c.var_int_H = dl2.f.var_int_H;
        dl2.e.hf = dl2.f.hf = dl2.eq;
        dl2.d.hf = dl2.f.hf;
        dl2.c.hf = dl2.f.hf;
        dl2.d.I = n2 += dl2.c.hg + 15;
        dl2.e.I = n2 += dl2.c.hg + 15;
        dl2.ep = n2 - 10;
        dl2.f.I = n2 += dl2.c.hg + 15;
        dl2.eo = dl2.d.var_int_H - 40;
    }

    @Override
    public final void ca() {
        try {
            t = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/imgDoor.on")), 45, 44);
            new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/trangthai.on")), 11, 4);
            app.r.var_javax_microedition_lcdui_Image_g = Image.createImage((String)(et.java_lang_String_d() + "/on/imgSelectban.on"));
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    @Override
    public final void cb() {
        ei.a = null;
        app.r.a = null;
        s.var_s_a = null;
        ax.var_ax_a = null;
        app.m.var_m_a = null;
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, String string, int n10, int n11) {
        n6 = n2 % n3 * n4;
        n3 = (n2 / n3 + 1) * n4;
        n4 = n6 + n4 / 2;
        graphics.setClip(n4 - n5 / 2, n3, n5, n7);
        n6 = (n7 - (g.f_E << 1)) / 4;
        this.a(graphics, n4 - n5 / 2, n3, n5, n7, 0);
        n3 += g.f_E + 8;
        if (n8 == 1) {
            ((aH)aG.B.elementAt(n2)).c(graphics, n4, n3 + n6 / 2, 0, 3);
        } else {
            aG.var_ez_arr_a[n2].o(graphics, 7, n4, n3 + n6 / 2, 3);
        }
        fd.var_fc_b.a(graphics, String.valueOf(n9), n4, n3 + n6 / 2 + n6 - 2, 2);
        fd.var_fc_a.a(graphics, string, n4, n3 + n6 / 2 + (n6 << 1), 2);
        n2 = n3 + n6 / 2 + n6 + g.f_l / 2;
        f_s.a(n10 / 3, n4 - 17, n2 + 1, 2, 3, graphics);
        f_s.a(n11 / 3, n4 - 17 + 35, n2, 0, 3, graphics);
    }

    @Override
    public final void cc() {
        if (fd.aj) {
            if (fd.b(dM.a().H + dM.a().C / 2 - 20, dM.a().I + dM.bj + g.f_j / 2, 40, 40)) {
                ef.a().aG(0);
                fd.aj = false;
            } else if (fd.b(dM.a().H + dM.a().C / 2 - 20, dM.a().I + dM.bj + 95 - GameMidlet.l.aG / 2 - 20, 40, 45)) {
                ef.a().aG(1);
                fd.aj = false;
            } else if (fd.b(dM.a().H + dM.a().C / 2 - 20 - 40, dM.a().I + dM.bj + g.f_j / 2 + 50 * ef.a().bj, 40, 40)) {
                ef.a().aH(-1);
                ef.a().gN = 6;
                fd.aj = false;
            } else if (fd.b(dM.a().H + dM.a().C / 2 - 20 + 40, dM.a().I + dM.bj + g.f_j / 2 + 50 * ef.a().bj, 40, 40)) {
                ef.a().aH(1);
                ef.a().gO = 6;
                fd.aj = false;
            }
        }
        if (fd.k(2)) {
            ef.a().aG(ef.a().bj - 1);
            return;
        }
        if (fd.k(4)) {
            ef.a().aH(-1);
            ef.a().gN = 6;
            return;
        }
        if (fd.k(6)) {
            ef.a().aH(1);
            ef.a().gO = 6;
            return;
        }
        if (fd.k(8)) {
            ef.a().aG(ef.a().bj + 1);
        }
    }

    @Override
    public final void bV() {
        if (j == null) {
            try {
                int n2;
                var_javax_microedition_lcdui_Image_arr_e = new Image[14];
                b = new aT[2];
                for (n2 = 0; n2 < 14; ++n2) {
                    dq.var_javax_microedition_lcdui_Image_arr_e[n2] = Image.createImage((String)(et.java_lang_String_d() + "/card/c" + n2 + ".png"));
                }
                n2 = var_javax_microedition_lcdui_Image_arr_e[12].getWidth();
                int n3 = var_javax_microedition_lcdui_Image_arr_e[12].getHeight();
                Image image = Image.createImage((int)(n2 << 1), (int)(n3 << 1));
                Graphics graphics = image.getGraphics();
                graphics.setColor(-523560);
                graphics.fillRect(0, 0, n2 << 1, n3 << 1);
                graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[12], 0, 0, 0);
                graphics.drawRegion(var_javax_microedition_lcdui_Image_arr_e[12], 0, 0, n2, n3, 2, n2, 0, 0);
                graphics.drawRegion(var_javax_microedition_lcdui_Image_arr_e[12], 0, 0, n2, n3, 1, 0, n3, 0);
                graphics.drawRegion(var_javax_microedition_lcdui_Image_arr_e[12], 0, 0, n2, n3, 3, n2, n3, 0);
                dq.var_javax_microedition_lcdui_Image_arr_e[12] = image = v.a(image, -65315);
                dq.b[0] = new aT(Image.createImage((String)(et.java_lang_String_d() + "/card/f.png")), 8, 9);
                dq.b[1] = new aT(Image.createImage((String)(et.java_lang_String_d() + "/card/g.png")), 8, 9);
                j = Image.createImage((String)(et.java_lang_String_d() + "/card/cb.png"));
                k = Image.createImage((String)(et.java_lang_String_d() + "/card/cb1.png"));
                l = Image.createImage((String)(et.java_lang_String_d() + "/card/cb2.png"));
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        dM.B.a(n5, n2 - aV / 5, n3 - 3, 0, 3, graphics);
        dM.B.a(n6, n2 + n4 + aV / 5, n3 - 3, 3, 3, graphics);
        if ((aV += 1) >= 15) {
            aV = 0;
        }
    }

    @Override
    public final void bX() {
        int n2 = fd.aF;
        h[] hArray = new h[4];
        hArray[0] = new h(fd.ib + 5, 5, 0);
        hArray[1] = new h(5, n2 / 2, 0);
        hArray[2] = new h(fd.ib + 5, n2 - 50, 0);
        hArray[3] = new h(fd.var_int_C - 5, n2 / 2, 1);
        h[] hArray2 = new h[4];
        hArray2[0] = new h(fd.ib, 2, 3);
        hArray2[1] = new h(10, n2 / 2, 20);
        hArray2[2] = new h(fd.ib - 10, n2 - 75 - dF.fp, 3);
        hArray2[3] = new h(fd.var_int_C - 60, n2 / 2, 3);
        int n3 = fd.aF - 24;
        n2 = n2 - 15 - fd.fp;
        if (fd.var_int_C < 200) {
            h[] hArray3 = new h[4];
            hArray3[0] = new h(fd.ib, s.az / 2, 0);
            hArray3[1] = new h(s.ay / 2, n3 / 2, 0);
            hArray3[2] = new h(fd.ib, n2 - s.az + 20, 0);
            hArray3[3] = new h(fd.var_int_C - s.ay / 2 - 3, n3 / 2, 0);
            dL.j = hArray3;
            h[] hArray4 = new h[4];
            hArray4[0] = new h(fd.ib, s.az, 0);
            hArray4[1] = new h(s.ay + 3, n3 / 2, 0);
            hArray4[2] = new h(fd.ib, n2 - s.az / 2 + 20, 0);
            hArray4[3] = new h(fd.var_int_C - 3, n3 / 2, 0);
            dL.k = hArray4;
            h[] hArray5 = new h[4];
            int n4 = s.az;
            hArray5[0] = new h(fd.ib, n4 + n4 / 2 + 2, 2);
            hArray5[1] = new h(s.ay / 4 * 3 + s.ay / 2 + 5, n3 / 2, 0);
            hArray5[2] = new h(fd.ib, n2 - s.az - g.m - 5, 2);
            hArray5[3] = new h(fd.var_int_C - s.ay - 5, n3 / 2 - 5, 1);
            dL.i = hArray5;
            return;
        }
        h[] hArray6 = new h[4];
        hArray6[0] = new h(fd.ib, s.az / 2, 0);
        hArray6[1] = new h(s.ay / 2, n3 / 2, 0);
        hArray6[2] = new h(fd.ib, n2 - s.az / 2, 0);
        hArray6[3] = new h(fd.var_int_C - s.ay / 2, n3 / 2, 0);
        dL.j = hArray6;
        h[] hArray7 = new h[4];
        hArray7[0] = new h(fd.ib, 0, 0);
        hArray7[1] = new h(s.ay / 4 * 3, n3 / 2, 0);
        hArray7[2] = new h(fd.ib, n2 - s.az / 2 + s.az / 4, 0);
        hArray7[3] = new h(fd.var_int_C - s.ay / 4, n3 / 2, 0);
        dL.k = hArray7;
        h[] hArray8 = new h[4];
        hArray8[0] = new h(fd.ib, s.az + 2, 2);
        hArray8[1] = new h(s.ay / 4 * 3 + s.ay / 2 + 5, n3 / 2 - 10, 0);
        hArray8[2] = new h(fd.ib, n2 - s.az - g.m - 1, 2);
        hArray8[3] = new h(fd.var_int_C - s.ay - 5, n3 / 2 - 10, 1);
        dL.i = hArray8;
    }

    @Override
    public final void f(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(15530985);
        graphics.fillRect(0, n3, n4, n5);
    }

    @Override
    public final void c(Graphics graphics, int n2, int n3) {
        graphics.drawImage(dJ.F, n2, n3, 3);
    }

    @Override
    public final void g(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(14279153);
        graphics.fillRect(n2, n3, n4, n5);
    }

    @Override
    public final void e(Graphics graphics, int n2, int n3, int n4, int n5) {
        this.a(graphics, n2, n3, n4, n5, 0);
    }

    @Override
    public final void a(Graphics graphics, x x2) {
        if (x2.Z == -1) {
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[12], x2.H - 27, x2.I - 36, 0);
            return;
        }
        graphics.drawImage(k, x2.H - 27, x2.I - 36, 0);
        dq.d(graphics, x2);
    }

    @Override
    public final void bW() {
        dF.fh = fd.aF / 12;
        dF.fp = fd.aF / 18;
        if (dF.fp < 18) {
            dF.fp = 18;
        }
        if (dF.fp > 45) {
            dF.fp = 45;
        }
        if (fd.var_boolean_bP) {
            dF.fp = 35;
        }
        g.G = 0;
        int n2 = fd.fp = dF.fp;
        if (dF.fh < 20 || fd.var_fd_b == null || !fd.var_boolean_bP) {
            dF.fh = 20;
        }
        if (dF.fh > 50) {
            dF.fh = 50;
        }
        dF.bO = fd.var_int_C / 4;
        fd.l[0] = new h(2, fd.aF - n2, 2);
        fd.l[1] = new h(fd.ib - dF.bO / 2, fd.aF - n2, 2);
        fd.l[2] = new h(fd.var_int_C - dF.bO - 2, fd.aF - n2, 2);
        fd.y = new h(fd.var_int_C - 2, 1, 1);
    }

    @Override
    public final void s(Graphics graphics) {
        int n2 = 0;
        if (fd.var_dF_e == dl.b || fd.var_dF_e == dx.b) {
            n2 = 14;
        }
        if (dF.fo > 0 && fd.var_av_a == null) {
            graphics.drawImage(dF.B, fd.var_int_C - 8 * g.D - 2, n2 + 2, 17);
            fd.var_fc_b.a(graphics, "" + dF.fo, fd.var_int_C - 16 * g.D - 4, 1 + 6 * g.D - g.k / 2 + n2, 1);
        }
        if (fd.boolean_q()) {
            graphics.drawImage(dF.C, 25, 25, 3);
        }
        if (fd.boolean_r()) {
            graphics.drawImage(dF.D, 75, 25, 3);
        }
    }

    @Override
    public final void bZ() {
        int[] nArray = new int[6];
        nArray[0] = 6201499;
        nArray[1] = 2378578;
        nArray[2] = 8705740;
        nArray[3] = 2716523;
        nArray[4] = 16701696;
        nArray[5] = 7042560;
        dM.j = nArray;
        aL.i(et.bw);
        q = aT.a("round", 8, 8);
        aL.h();
        m = null;
        u = null;
        dI.a = null;
        ev.a = null;
        dL.var_dL_a = null;
        dJ.a = null;
        s.var_s_a = null;
        z.b = null;
    }

    @Override
    public final void U() {
        g.f_E = 5;
    }

    @Override
    public final void a(Graphics graphics, String string, String string2, String string3) {
        graphics.setClip(0, 0, fd.var_int_C, fd.aF);
        fd.var_dq_a.t(graphics);
        fd.var_fc_h.a(graphics, string, fd.ib, 2, 2);
        graphics.setColor(6192786);
        graphics.fillRect(0, 25, fd.var_int_C, dF.fm);
        fd.var_fc_c.a(graphics, string2, 10, 28, 0);
        fd.var_fc_c.a(graphics, string3, fd.var_int_C - 10, 28, 1);
    }

    @Override
    public final void b(Graphics graphics, G g2, G g3, G g4) {
        int n2 = fd.id - fd.fp / 2 - g.k / 2;
        if (g2 != null && g2.k != "") {
            fd.var_fc_b.a(graphics, g2.k, 4, n2, 0);
        }
        if (g3 != null && g3.k != "") {
            fd.var_fc_b.a(graphics, g3.k, fd.ib, n2, 2);
        }
        if (g4 != null && g4.k != "") {
            fd.var_fc_b.a(graphics, g4.k, fd.var_int_C - 4, n2, 1);
        }
    }

    @Override
    public final void ad(int n2) {
        try {
            if (n2 == 0) {
                app.r.var_aT_f = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/imgBan2.on")), 60, 46);
                return;
            }
            if (n2 == 1) {
                app.r.var_aT_f = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/imgBan4.on")), 60, 46);
                return;
            }
            app.r.var_aT_f = new aT(Image.createImage((String)(et.java_lang_String_d() + "/on/imgBan5.on")), 60, 46);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        this.a(graphics, n2, n3, n4, n5, dM.j[n6], dM.j[n6 + 1], 0);
        this.a(graphics, n2 + 3, n3 + 3, n4 - 6, n5 - 6, dM.j[2], dM.j[3], 1);
    }

    @Override
    public final void c(Graphics graphics, x x2) {
        if (x2.Z == -1) {
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[12], x2.H - 27, x2.I - 36, 0);
            return;
        }
        graphics.drawImage(j, x2.H - 27, x2.I - 36, 0);
        int n2 = 0;
        while (n2 < var_byte_arr_arr_e[x2.f[x2.bd]].length) {
            int n3;
            if ((n3 = var_byte_arr_arr_e[x2.f[x2.bd]][n2++]) == 0 || n3 == 4) {
                n3 += x2.bc;
            }
            if (x2.bc == 0 && x2.f[x2.bd] == 11 && n3 == 0) {
                n3 = 11;
            }
            byte by2 = var_byte_arr_arr_e[x2.f[x2.bd]][n2++];
            byte by3 = var_byte_arr_arr_e[x2.f[x2.bd]][n2++];
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[n3], x2.H - 27 + by2, x2.I - 36 + by3, 3);
            if (by3 >= 30) continue;
            graphics.drawRegion(var_javax_microedition_lcdui_Image_arr_e[n3], 0, 0, var_javax_microedition_lcdui_Image_arr_e[n3].getWidth(), var_javax_microedition_lcdui_Image_arr_e[n3].getHeight(), 1, x2.H + 27 - by2, x2.I + 36 - by3, 3);
        }
        b[x2.be].a(x2.f[x2.bd], x2.H - 27 + 5, x2.I - 36 + 7, 0, 3, graphics);
        b[x2.be].a(x2.f[x2.bd], x2.H + 27 - 5, x2.I + 36 - 7, 3, 3, graphics);
    }

    @Override
    public final void t(Graphics graphics) {
        for (int i2 = 0; i2 < fd.var_int_C / 50 + 1; ++i2) {
            for (int i3 = 0; i3 < fd.id / 71 + 1; ++i3) {
                graphics.drawImage(m, i2 * 50, i3 * 71, 0);
            }
        }
    }

    @Override
    public final void b(Graphics graphics, x x2) {
        if (x2.Z == -1) {
            graphics.drawImage(var_javax_microedition_lcdui_Image_arr_e[12], x2.H - 27, x2.I - 36, 0);
            return;
        }
        graphics.drawImage(j, x2.H - 27, x2.I - 36, 0);
        dq.d(graphics, x2);
    }

    @Override
    public final void u(Graphics graphics) {
        graphics.setColor(eE);
        graphics.fillRect(0, fd.id - fd.fp + 1, fd.var_int_C, fd.fp);
        graphics.setColor(eG);
        graphics.fillRect(0, fd.id - fd.fp, fd.var_int_C, 1);
    }

    @Override
    public final void a(Graphics graphics, Vector vector, int n2, int n3) {
        int n4;
        fd.N(graphics);
        graphics.translate(0, fd.var_w_a.I);
        graphics.translate(0, -w.aO);
        int n5 = (n2 - g.k) / 2;
        int n6 = w.aO / n2 - 2;
        if (n6 < 0) {
            n6 = 0;
        }
        if ((n4 = n6 + (fd.aF - 40) / n2 + 3) > vector.size()) {
            n4 = vector.size();
        }
        int n7 = 4 + n6 * n2;
        while (n6 < n4) {
            eh eh2 = (eh)vector.elementAt(n6);
            if (n6 == n3 && eh2.bG != -1) {
                fd.var_dq_a.k(graphics, 2, n7, fd.var_int_C - 4, n2);
            }
            if (eh2.bG == -1) {
                fd.var_fc_b.a(graphics, et.C[eh2.ai], 15, n7 + 8 + (fd.ii == 0 ? -4 : 0), 0);
                fd.var_dq_a.j(graphics, 0, n7 + 25, fd.var_int_C, n7 + 25);
            } else {
                t.a(0, 22, n7 + n2 / 2 + 1, 0, 3, graphics);
                fd.var_fc_c.a(graphics, et.aW + eh2.bG, 50, n7 + n5, 0);
                if (eh2.bH >= 0 && eh2.bH <= 2) {
                    ei.G.a(eh2.bH, fd.var_int_C - 20, n7 + n2 / 2, 0, 3, graphics);
                }
            }
            n7 += n2;
            ++n6;
        }
    }
}

