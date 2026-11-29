package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class aU {
    private String[] g;
    private byte[] n;
    private boolean ak;
    private int dc;
    private int am = -1;
    private int bp;
    private int cZ;
    private int db;
    private String[] e;
    private byte[] var_byte_arr_o;
    private int ad;
    private int ac;
    private String[] i;
    private int aW;
    private String[] f;
    private int bC;
    private int ar;
    private boolean aj = false;
    private int da;
    private long var_long_o;
    private int bI;
    private String[] d;
    private int aF;
    private int aC;
    private String[] h;
    private int aV;
    public aU() {
        this.ak = false;
        String[] stringArray = new String[4];
        stringArray[0] = "Top";
        stringArray[1] = "Down";
        stringArray[2] = "Left";
        stringArray[3] = "Right";
        this.i = stringArray;
        byte[] byArray = new byte[4];
        byArray[0] = 4;
        byArray[1] = 7;
        byArray[2] = 0;
        byArray[3] = 2;
        this.var_byte_arr_o = byArray;
        if (fd.aF >= fd.var_int_C) {
            fd.bO = false;
            this.cZ = fd.aF / 6 << 1;
            this.ac = 0;
            this.ad = (fd.aF -= this.cZ) + 4;
            this.cZ -= 4;
            this.bI = fd.var_int_C;
            this.bp = this.bI / 4;
            this.aC = this.cZ / 2;
            this.aF = this.ac;
            this.bC = this.ad;
            this.ar = this.cZ / 3;
            this.da = this.bI / 4;
            this.db = 4;
            this.dc = 2;
            this.aV = 4;
            this.aW = 3;
            String[] stringArray2 = new String[8];
            stringArray2[0] = "-";
            stringArray2[1] = "Top";
            stringArray2[2] = "ABC";
            stringArray2[3] = "-";
            stringArray2[4] = "Left";
            stringArray2[5] = "Down";
            stringArray2[6] = "Right";
            stringArray2[7] = "OK";
            this.d = stringArray2;
            String[] stringArray3 = new String[12];
            stringArray3[0] = ".,?!1";
            stringArray3[1] = "abc2";
            stringArray3[2] = "def3";
            stringArray3[3] = et.ca;
            stringArray3[4] = "ghi4";
            stringArray3[5] = "jkl5";
            stringArray3[6] = "mno6";
            stringArray3[7] = et.dr;
            stringArray3[8] = "pqrs7";
            stringArray3[9] = "tuv8";
            stringArray3[10] = "wxyz9";
            stringArray3[11] = "0";
            this.e = stringArray3;
            this.f = new String[12];
            for (int i2 = 0; i2 < 12; ++i2) {
                this.f[i2] = this.e[i2].toUpperCase();
            }
            this.f[3] = this.e[3];
            String[] stringArray4 = new String[12];
            stringArray4[0] = "1";
            stringArray4[1] = "2";
            stringArray4[2] = "3";
            stringArray4[3] = et.ca;
            stringArray4[4] = "4";
            stringArray4[5] = "5";
            stringArray4[6] = "6";
            stringArray4[7] = et.dr;
            stringArray4[8] = "7";
            stringArray4[9] = "8";
            stringArray4[10] = "9";
            stringArray4[11] = "0";
            this.g = stringArray4;
            byte[] byArray2 = new byte[8];
            byArray2[0] = -6;
            byArray2[1] = -1;
            byArray2[2] = 0;
            byArray2[3] = -7;
            byArray2[4] = -3;
            byArray2[5] = -2;
            byArray2[6] = -4;
            byArray2[7] = -5;
            this.n = byArray2;
        } else {
            fd.bO = true;
            this.bI = fd.var_int_C / 6 << 1;
            this.ad = 1;
            this.cZ = fd.var_fd_b.getHeight();
            this.ac = (fd.var_int_C -= this.bI + 1) + 4;
            this.bI -= 4;
            this.bp = this.bI / 2;
            this.aC = this.cZ / 4;
            this.aF = this.ac;
            this.bC = this.ad;
            this.ar = this.cZ / 4;
            this.da = this.bI / 3;
            this.db = 2;
            this.dc = 4;
            this.aV = 3;
            this.aW = 4;
            String[] stringArray5 = new String[8];
            stringArray5[0] = "-";
            stringArray5[1] = "OK";
            stringArray5[2] = "ABC";
            stringArray5[3] = "Top";
            stringArray5[4] = "Left";
            stringArray5[5] = "Right";
            stringArray5[6] = "-";
            stringArray5[7] = "Down";
            this.d = stringArray5;
            String[] stringArray6 = new String[12];
            stringArray6[0] = ".,?!1";
            stringArray6[1] = "abc2";
            stringArray6[2] = "def3";
            stringArray6[3] = "ghi4";
            stringArray6[4] = "jkl5";
            stringArray6[5] = "mno6";
            stringArray6[6] = "pqrs7";
            stringArray6[7] = "tuv8";
            stringArray6[8] = "wxyz9";
            stringArray6[9] = et.dr;
            stringArray6[10] = "0";
            stringArray6[11] = et.ca;
            this.e = stringArray6;
            this.f = new String[12];
            for (int i3 = 0; i3 < 11; ++i3) {
                this.f[i3] = this.e[i3].toUpperCase();
            }
            this.f[11] = this.e[11];
            String[] stringArray7 = new String[12];
            stringArray7[0] = "1";
            stringArray7[1] = "2";
            stringArray7[2] = "3";
            stringArray7[3] = "4";
            stringArray7[4] = "5";
            stringArray7[5] = "6";
            stringArray7[6] = "7";
            stringArray7[7] = "8";
            stringArray7[8] = "9";
            stringArray7[9] = et.dr;
            stringArray7[10] = "0";
            stringArray7[11] = et.ca;
            this.g = stringArray7;
            byte[] byArray3 = new byte[8];
            byArray3[0] = -7;
            byArray3[1] = -5;
            byArray3[2] = 0;
            byArray3[3] = -1;
            byArray3[4] = -3;
            byArray3[5] = -4;
            byArray3[6] = -6;
            byArray3[7] = -2;
            this.n = byArray3;
        }
        this.var_long_o = -1L;
        this.I();
    }

    static {
    }

    public final void r(Graphics graphics) {
        Graphics graphics2 = graphics;
        graphics2.translate(-graphics2.getTranslateX(), -graphics.getTranslateY());
        graphics.setClip(this.ac - 4, this.ad - 4, this.bI + 4, this.cZ + 4);
        if (this.aj) {
            int n2;
            Graphics graphics3 = graphics;
            aU aU2 = this;
            graphics.setClip(this.ac, this.ad, this.bI, this.cZ);
            dM.c(this.aF, this.bC, this.bI, this.cZ, 8705740, graphics);
            graphics.setColor(1);
            graphics.drawRect(this.aF, this.bC, this.bI - 1, this.cZ - 1);
            for (n2 = 1; n2 < aU2.aV; ++n2) {
                graphics3.fillRect(aU2.aF + n2 * aU2.da, aU2.bC, 1, aU2.cZ);
            }
            for (n2 = 1; n2 < aU2.aW; ++n2) {
                graphics3.fillRect(aU2.aF, aU2.bC + n2 * aU2.ar, aU2.bI, 1);
            }
            for (n2 = 0; n2 < aU2.f.length; ++n2) {
                int n3 = aU2.bC + n2 / aU2.aV * aU2.ar;
                graphics3.setClip(aU2.aF + n2 % aU2.aV * aU2.da, n3 - 5, aU2.da, aU2.ar + 5);
                if (aU2.am == n2) {
                    graphics3.setColor(14279153);
                    graphics3.fillRect(aU2.aF + n2 % aU2.aV * aU2.da + 1, n3 + 1, aU2.da - 2, aU2.ar - 2);
                }
                fd.var_fc_a.a(graphics3, aU2.h[n2], aU2.aF + n2 % aU2.aV * aU2.da + aU2.da / 2, n3 - 5 + aU2.ar / 2, 2);
            }
        } else {
            int n4;
            Graphics graphics4 = graphics;
            aU aU3 = this;
            graphics.setClip(this.ac - 4, this.ad - 4, this.bI + 4, this.cZ + 4);
            dM.c(this.ac, this.ad, this.bI, this.cZ, 8705740, graphics);
            graphics.setColor(0);
            graphics.drawRect(this.ac, this.ad, this.bI - 1, this.cZ - 1);
            for (n4 = 1; n4 < aU3.db + 1; ++n4) {
                graphics4.fillRect(aU3.ac + n4 * aU3.bp, aU3.ad, 1, aU3.cZ);
            }
            for (n4 = 1; n4 < aU3.dc; ++n4) {
                graphics4.fillRect(aU3.ac, aU3.ad + n4 * aU3.aC, aU3.bI, 1);
            }
            for (n4 = 0; n4 < aU3.d.length; ++n4) {
                if (aU3.am == n4) {
                    graphics4.setColor(14279153);
                    graphics4.fillRect(aU3.ac + n4 % aU3.db * aU3.bp + 1, aU3.ad + n4 / aU3.db * aU3.aC + 1, aU3.bp - 2, aU3.aC - 2);
                }
                int n5 = aU3.ac + n4 % aU3.db * aU3.bp + aU3.bp / 2;
                int n6 = aU3.ad + n4 / aU3.db * aU3.aC + aU3.aC / 2;
                if (aU3.d[n4].equals("ABC")) {
                    fd.var_fc_a.a(graphics4, eu.O[eu.hr], n5, n6 - 5, 2);
                    continue;
                }
                for (int i2 = 0; i2 < 4; ++i2) {
                    if (!aU3.d[n4].equals(aU3.i[i2])) continue;
                    dM.B.a(0, n5, n6, aU3.var_byte_arr_o[i2], 3, graphics4);
                }
            }
        }
        graphics.setClip(this.ac - 4, this.ad - 4, this.bI + 4, this.cZ + 4);
        graphics.setColor(2378578);
        if (fd.bO) {
            graphics.drawRect(this.ac - 4, this.ad, 4, this.cZ);
            graphics.setColor(6201499);
            graphics.fillRect(this.ac - 4 + 1, this.ad + 1, 3, this.cZ - 2);
            graphics.setColor(2716523);
            graphics.fillRect(this.ac - 4 + 3, this.ad + 1, 1, this.cZ - 1);
            return;
        }
        graphics.drawRect(this.ac, this.ad - 4, this.bI, 4);
        graphics.setColor(6201499);
        graphics.fillRect(this.ac + 1, this.ad - 4 + 1, this.bI - 2, 3);
        graphics.setColor(2716523);
        graphics.fillRect(this.ac + 1, this.ad - 4 + 3, this.bI - 1, 1);
    }

    private void I() {
        switch (eu.hr) {
            case 0: 
            case 1: {
                this.h = this.e;
                return;
            }
            case 2: {
                this.h = this.f;
                return;
            }
            case 3: {
                this.h = this.g;
            }
        }
    }

    private static void G() {
        if (fd.ii > 0) {
            eu.e.aT();
            return;
        }
        if (E.z) {
            E.a().c.aT();
            return;
        }
        if (fd.var_dF_e.c != null && fd.var_dF_e.c.k.equals(et.ca)) {
            fd.var_dF_e.c.var_be_a.aT();
        }
    }

    public final void bF() {
        if (!this.aj) {
            if (this.ak && fd.bJ) {
                this.ak = false;
                if (System.currentTimeMillis() / 10L - this.var_long_o > 40L) {
                    eu.dS();
                    this.I();
                } else {
                    this.am = -1;
                    this.aj = true;
                }
            }
            if (fd.a(this.ac, this.ad, this.bI, this.cZ)) {
                int n2;
                if (fd.bI) {
                    int n3 = (fd.hX - this.ac) / this.bp;
                    n2 = (fd.hY - this.ad) / this.aC;
                    this.am = n2 * this.db + n3;
                    if ((n2 = this.am) == 2) {
                        this.var_long_o = System.currentTimeMillis() / 10L;
                        this.ak = true;
                    } else {
                        fd.var_fd_b.keyPressed(this.n[n2]);
                    }
                    fd.bI = false;
                }
                if (fd.bJ && this.am != -1) {
                    n2 = this.am;
                    if (n2 != 2 && n2 < this.n.length) {
                        fd.var_fd_b.keyReleased(this.n[n2]);
                    }
                    this.am = -1;
                    fd.bJ = false;
                    return;
                }
            }
        } else if (fd.a(this.aF, this.bC, this.bI, this.cZ)) {
            if (fd.bI) {
                int n4 = (fd.hX - this.aF) / this.da;
                int n5 = (fd.hY - this.bC) / this.ar;
                n5 = this.am = n5 * this.aV + n4;
                if (fd.bO && n5 < 9) {
                    fd.var_fd_b.keyPressed(n5 + 49);
                } else if (!fd.bO && n5 % 4 != 3) {
                    fd.var_fd_b.keyPressed(n5 + 49 - n5 / 4);
                } else {
                    switch (n5) {
                        case 3: {
                            aU.G();
                        }
                        default: {
                            break;
                        }
                        case 7: 
                        case 9: {
                            this.aj = false;
                            break;
                        }
                        case 10: {
                            fd.var_fd_b.keyPressed(48);
                            break;
                        }
                        case 11: {
                            if (fd.bO) {
                                aU.G();
                                break;
                            }
                            fd.var_fd_b.keyPressed(48);
                        }
                    }
                }
                fd.bI = false;
            }
            if (fd.bJ && this.am != -1) {
                this.am = -1;
                fd.bJ = false;
            }
        }
    }
}

