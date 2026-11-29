package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class eu {
    private static fd a;
    private static String[] N;
    public String fe = "";
    private static boolean bv;
    public int hl;
    private String f_fd = "";
    private int hq;
    private static int hh;
    private static String[] M;
    public static int bp;
    public int hj;
    public static final String[] O;
    public int hp;
    private int ho;
    private static int ht;
    public static int cO;
    private static int[][] h;
    private static int hu;
    public static be e;
    public int hn;
    private String s = "";
    public int hg;
    public static int hr;
    private long var_long_z = 0L;
    public int I;
    private static int[] var_int_arr_z;
    public int var_int_H;
    public boolean aT;
    private int hx;
    private static String fg;
    private boolean bu;
    private int hv;
    public int hi;
    public String ff = "";
    private static int hm;
    private static String[] L;
    private G ad;
    public static aT var_aT_H;
    public static int hs;
    private int hk;
    private boolean ak = false;
    private int hw;
    public int hf;
    public eu() {
        this.aT = true;
        this.hi = 0;
        this.hj = 0;
        this.hk = 500;
        this.hl = 0;
        this.hn = 0;
        this.ho = 0;
        this.hp = 10;
        this.hq = 0;
        this.hv = -1;
        this.hw = 0;
        this.hx = 0;
        bp = g.f_j + 1;
        this.ad = new G(et.ca, new eY(this));
        if (a == null) {
            a = fd.var_fd_b;
        }
        this.g(false);
        this.hg = eu.var_aT_H.cX;
    }

    static {
        hh = 1;
        int[] nArray = new int[7];
        nArray[0] = 18;
        nArray[1] = 14;
        nArray[2] = 11;
        nArray[3] = 9;
        nArray[4] = 6;
        nArray[5] = 4;
        nArray[6] = 2;
        var_int_arr_z = nArray;
        bp = 0;
        String[] stringArray = new String[12];
        stringArray[0] = " 0";
        stringArray[1] = ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1";
        stringArray[2] = "abc2\u00e2\u0103";
        stringArray[3] = "def3\u0111\u00ea";
        stringArray[4] = "ghi4";
        stringArray[5] = "jkl5";
        stringArray[6] = "mno6\u00f4\u01a1";
        stringArray[7] = "pqrs7";
        stringArray[8] = "tuv8\u01b0";
        stringArray[9] = "wxyz9";
        stringArray[10] = "*";
        stringArray[11] = "#";
        L = stringArray;
        String[] stringArray2 = new String[12];
        stringArray2[0] = "0";
        stringArray2[1] = "1";
        stringArray2[2] = "abc2";
        stringArray2[3] = "def3";
        stringArray2[4] = "ghi4";
        stringArray2[5] = "jkl5";
        stringArray2[6] = "mno6";
        stringArray2[7] = "pqrs7";
        stringArray2[8] = "tuv8";
        stringArray2[9] = "wxyz9";
        stringArray2[10] = "0";
        stringArray2[11] = "0";
        M = stringArray2;
        String[] stringArray3 = new String[17];
        stringArray3[0] = " 0";
        stringArray3[1] = "er1";
        stringArray3[2] = "ty2";
        stringArray3[3] = "ui3";
        stringArray3[4] = "df4";
        stringArray3[5] = "gh5";
        stringArray3[6] = "jk6";
        stringArray3[7] = "cv7";
        stringArray3[8] = "bn8";
        stringArray3[9] = "m9";
        stringArray3[10] = "0";
        stringArray3[11] = "0";
        stringArray3[12] = "qw!";
        stringArray3[13] = "as?";
        stringArray3[14] = "zx";
        stringArray3[15] = "op.";
        stringArray3[16] = "l,";
        N = stringArray3;
        hm = -1984;
        hr = 0;
        String[] stringArray4 = new String[4];
        stringArray4[0] = "abc";
        stringArray4[1] = "Abc";
        stringArray4[2] = "ABC";
        stringArray4[3] = "123";
        O = stringArray4;
        ht = 11;
        fg = "a\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7e\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7i\u00ed\u00ec\u1ec9\u0129\u1ecbo\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee3u\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef1y\u00fd\u1ef3\u1ef7\u1ef9\u1ef5";
        int[][] nArrayArray = new int[17][];
        int[] nArray2 = new int[2];
        nArray2[0] = 32;
        nArray2[1] = 48;
        nArrayArray[0] = nArray2;
        int[] nArray3 = new int[2];
        nArray3[0] = 49;
        nArray3[1] = 69;
        nArrayArray[1] = nArray3;
        int[] nArray4 = new int[2];
        nArray4[0] = 50;
        nArray4[1] = 84;
        nArrayArray[2] = nArray4;
        int[] nArray5 = new int[2];
        nArray5[0] = 51;
        nArray5[1] = 85;
        nArrayArray[3] = nArray5;
        int[] nArray6 = new int[2];
        nArray6[0] = 52;
        nArray6[1] = 68;
        nArrayArray[4] = nArray6;
        int[] nArray7 = new int[2];
        nArray7[0] = 53;
        nArray7[1] = 71;
        nArrayArray[5] = nArray7;
        int[] nArray8 = new int[2];
        nArray8[0] = 54;
        nArray8[1] = 74;
        nArrayArray[6] = nArray8;
        int[] nArray9 = new int[2];
        nArray9[0] = 55;
        nArray9[1] = 67;
        nArrayArray[7] = nArray9;
        int[] nArray10 = new int[2];
        nArray10[0] = 56;
        nArray10[1] = 66;
        nArrayArray[8] = nArray10;
        int[] nArray11 = new int[2];
        nArray11[0] = 57;
        nArray11[1] = 77;
        nArrayArray[9] = nArray11;
        int[] nArray12 = new int[2];
        nArray12[0] = 42;
        nArray12[1] = 128;
        nArrayArray[10] = nArray12;
        int[] nArray13 = new int[2];
        nArray13[0] = 35;
        nArray13[1] = 137;
        nArrayArray[11] = nArray13;
        int[] nArray14 = new int[2];
        nArray14[0] = 33;
        nArray14[1] = 113;
        nArrayArray[12] = nArray14;
        int[] nArray15 = new int[2];
        nArray15[0] = 63;
        nArray15[1] = 97;
        nArrayArray[13] = nArray15;
        int[] nArray16 = new int[3];
        nArray16[0] = 64;
        nArray16[1] = 121;
        nArray16[2] = 122;
        nArrayArray[14] = nArray16;
        int[] nArray17 = new int[2];
        nArray17[0] = 46;
        nArray17[1] = 111;
        nArrayArray[15] = nArray17;
        int[] nArray18 = new int[2];
        nArray18[0] = 44;
        nArray18[1] = 108;
        nArrayArray[16] = nArray18;
        h = nArrayArray;
    }

    private void dT() {
        this.var_long_z = System.currentTimeMillis() / 100L;
        if (this.hv != -1) {
            this.hx += 1;
            if (this.hx >= 6) {
                this.hx = 0;
            }
            String string = this.s.substring(0, this.hv);
            String string2 = this.s.substring(this.hv + 1);
            String string3 = fg.substring(this.hw + this.hx, this.hw + this.hx + 1);
            this.s = string + string3 + string2;
            return;
        }
        for (int i2 = this.hi; i2 > 0; --i2) {
            char c2 = this.s.charAt(i2 - 1);
            for (int i3 = 0; i3 < fg.length(); ++i3) {
                char c3 = fg.charAt(i3);
                if (c2 != c3) continue;
                this.hw = i3;
                this.hx = 0;
                this.hv = i2 - 1;
                return;
            }
        }
        this.hv = -1;
    }

    public final void g(boolean bl2) {
        if (this.bu != bl2) {
            hr = 0;
        }
        hm = -1984;
        hs = fd.p();
        this.bu = bl2;
    }

    private void aM(int n2) {
        this.fe = this.hq == 2 ? this.f_fd : this.s;
        int n3 = fd.var_fc_c.a(this.fe.substring(0, this.hi));
        if (n2 == -1) {
            if (n3 + this.hl < 15 && this.hi > 0 && this.hi < this.fe.length()) {
                this.hl += fd.var_fc_c.a(this.fe.substring(this.hi, this.hi + 1));
            }
        } else if (n2 == 1) {
            if (n3 + this.hl > this.hf - 25 && this.hi < this.fe.length() && this.hi > 0) {
                this.hl -= fd.var_fc_c.a(this.fe.substring(this.hi - 1, this.hi));
            }
        } else {
            this.hl = -(n3 - (this.hf - 12));
        }
        if (this.hl > 0) {
            this.hl = 0;
            return;
        }
        if (this.hl < 0 && this.hl < -(n2 = fd.var_fc_c.a(this.fe) - (this.hf - 12))) {
            this.hl = -n2;
        }
    }

    public final String g() {
        return this.s;
    }

    public final void t(String string) {
        if (string != null) {
            hm = -1984;
            this.hn = 0;
            this.ho = 0;
            this.s = string;
            this.fe = string;
            this.dU();
            this.hi = string.length();
            this.aM(0);
        }
    }

    public final G a() {
        e = this.ad.var_be_a;
        if (fd.ii == 0) {
            return this.ad;
        }
        return null;
    }

    private void aO(int n2) {
        if (this.hq != 0 && this.hq != 2 && this.hq != 3) {
            if (this.hq == 1) {
                this.aN(n2);
                this.hn = 1;
                return;
            }
        } else {
            char c2 = 0;
            char c3;
            int c32 = n2;
            String[] stringArray = fd.bL ? N : (this.hq != 2 && this.hq != 3 ? L : M);
            if (fd.bL) {
                int string = 0;
                block0: while (true) {
                    if (string >= h.length) {
                        c3 = (char)-1;
                        break;
                    }
                    for (int i2 = 0; i2 < h[string].length; ++i2) {
                        if (h[string][i2] != n2) continue;
                        c3 = (char)(string + 48);
                        break block0;
                    }
                    ++string;
                }
                c2 = c3;
                if (c3 == -1) {
                    return;
                }
            }
            if (c2 == hm) {
                this.ho = (this.ho + 1) % stringArray[c2 - 48].length();
                c3 = stringArray[c2 - 48].charAt(this.ho);
                c3 = hr == 0 ? Character.toLowerCase(c3) : (hr == 1 ? Character.toUpperCase(c3) : (hr == 2 ? Character.toUpperCase(c3) : stringArray[c2 - 48].charAt(stringArray[c2 - 48].length() - 1)));
                String string = this.s.substring(0, this.hi - 1) + c3;
                if (this.hi < this.s.length()) {
                    string = string + this.s.substring(this.hi, this.s.length());
                }
                this.s = string;
                this.hn = var_int_arr_z[hh];
                this.dU();
            } else if (this.s.length() < this.hk) {
                if (hr == 1 && hm != -1984) {
                    hr = 0;
                }
                this.ho = 0;
                c3 = stringArray[c2 - 48].charAt(this.ho);
                c3 = hr == 0 ? Character.toLowerCase(c3) : (hr == 1 ? Character.toUpperCase(c3) : (hr == 2 ? Character.toUpperCase(c3) : stringArray[c2 - 48].charAt(stringArray[c2 - 48].length() - 1)));
                String string = this.s.substring(0, this.hi) + c3;
                if (this.hi < this.s.length()) {
                    string = string + this.s.substring(this.hi, this.s.length());
                }
                this.s = string;
                this.hn = var_int_arr_z[hh];
                this.hi += 1;
                this.dU();
                this.aM(0);
            }
            hm = c2;
        }
    }

    public static void h(boolean bl2) {
        bv = bl2;
        fd.var_fc_c.a("ABC");
    }

    static boolean a(eu eu2) {
        return eu2.bu;
    }

    public final void dR() {
        if (this.hi > 0 && this.s.length() > 0) {
            this.s = this.s.substring(0, this.hi - 1) + this.s.substring(this.hi, this.s.length());
            this.hi -= 1;
            this.aM(0);
            this.dU();
        }
    }

    private void aN(int n2) {
        if ((this.hq != 2 && this.hq != 3 || n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 90 || n2 >= 97 && n2 <= 122) && this.s.length() < this.hk) {
            String string = this.s.substring(0, this.hi) + (char)n2;
            if (this.hi < this.s.length()) {
                string = string + this.s.substring(this.hi, this.s.length());
            }
            this.s = string;
            this.hi += 1;
            this.dU();
            this.aM(0);
        }
    }

    public final void G(Graphics graphics) {
        boolean bl2 = this.bu;
        this.fe = this.hq == 2 ? this.f_fd : this.s;
        graphics.setClip(0, 0, fd.var_int_C + 20, fd.aF);
        graphics.setColor(7829367);
        fd.var_dq_a.a(graphics, this.var_int_H, this.I, this.hf, this.hg, this, bl2);
    }

    public final void aQ(int n2) {
        this.hq = n2;
    }

    public final int o() {
        return this.hk;
    }

    public final void aP(int n2) {
        this.hk = 40;
    }

    public final boolean i(int n2) {
        if (fd.bL) {
            if (n2 == 8 || n2 == 127) {
                this.dR();
            }
        } else if (n2 == 8 || n2 == -8 || n2 == 204) {
            this.dR();
            return true;
        }
        if (!fd.bL && n2 >= 65 && n2 <= 122) {
            bv = true;
        }
        if (bv && !fd.bL) {
            if (n2 == 45) {
                if (n2 == hm && this.hn < var_int_arr_z[hh]) {
                    this.fe = this.s = this.s.substring(0, this.hi - 1) + 95;
                    this.dU();
                    this.aM(0);
                    hm = -1984;
                    return false;
                }
                hm = 45;
            }
            if (n2 >= 32) {
                this.aN(n2);
                return false;
            }
        }
        if (!bv && n2 == ht) {
            eu.dS();
            this.hn = 1;
            hm = n2;
            return false;
        }
        if (n2 == hu && this.hq == 0) {
            this.dT();
            return false;
        }
        if (n2 == 42) {
            n2 = 58;
        }
        if (n2 == 35) {
            n2 = 59;
        }
        if (fd.bL && n2 >= 48) {
            if (bv) {
                this.aN(n2);
                this.hn = 1;
            } else {
                this.aO(n2);
            }
        } else if (n2 >= 48 && n2 <= 59) {
            this.aO(n2);
        } else {
            this.ho = 0;
            hm = -1984;
            if (n2 == 14) {
                if (this.hi > 0) {
                    this.hi -= 1;
                    this.aM(0);
                    this.hp = 10;
                    return false;
                }
            } else if (n2 == 15) {
                if (this.hi < this.s.length()) {
                    this.hi += 1;
                    this.aM(0);
                    this.hp = 10;
                    return false;
                }
            } else {
                if (n2 == 19) {
                    this.dR();
                    return false;
                }
                hm = n2;
            }
        }
        return true;
    }

    public final void dV() {
        this.hj += 1;
        if (this.hn > 0) {
            this.hn -= 1;
            if (this.hn == 0 || hr > 2) {
                this.ho = 0;
                if (this.bu && hr == 1 && hm != ht) {
                    hr = 0;
                }
                hm = -1984;
                this.dU();
            }
        }
        if (this.hp > 0) {
            this.hp -= 1;
        }
        if (fd.aj && fd.var_ds_a == null && fd.aj && fd.a(0, 0, fd.var_int_C, fd.aF - fd.fp / 2)) {
            if (fd.a(this.var_int_H, this.I - 6, this.hf, this.hg + 12)) {
                this.bu = true;
                fd.aj = false;
                fN.a(this);
            } else if (this.aT) {
                this.bu = false;
            }
        }
        if (this.hv != -1 && System.currentTimeMillis() / 100L - this.var_long_z > 5L) {
            this.hv = -1;
        }
        if (this.bu && fd.var_av_a == null) {
            if (fd.var_boolean_arr_g[4]) {
                if (this.hq != 2) {
                    this.hi -= 1;
                    if (this.hi < 0) {
                        this.hi = 0;
                    }
                    this.aM(-1);
                }
                fd.var_boolean_arr_g[4] = false;
                return;
            }
            if (fd.var_boolean_arr_g[6]) {
                if (this.hq != 2) {
                    this.hi += 1;
                    if (this.hi > this.s.length()) {
                        this.hi = this.s.length();
                    }
                    this.aM(1);
                }
                fd.var_boolean_arr_g[6] = false;
            }
        }
    }

    public static void dS() {
        if ((hr += 1) > 3) {
            hr = 0;
        }
        hm = ht;
        hs = fd.p();
    }

    private void dU() {
        if (this.hq == 2) {
            this.f_fd = "";
            for (int i2 = 0; i2 < this.s.length(); ++i2) {
                this.f_fd = this.f_fd + "*";
            }
            if (this.hn > 0 && this.hi > 0) {
                this.f_fd = this.f_fd.substring(0, this.hi - 1) + this.s.charAt(this.hi - 1) + this.f_fd.substring(this.hi, this.f_fd.length());
            }
        }
    }

    public final boolean p() {
        return this.bu;
    }

    public static void aL(int n2) {
        if (n2 == 1) {
            eu.L[0] = "0";
            eu.L[10] = " *";
            eu.L[11] = "#";
            ht = 35;
            hu = 42;
            return;
        }
        if (n2 == 0) {
            eu.L[0] = " 0";
            eu.L[10] = "*";
            eu.L[11] = "#";
            ht = 35;
            hu = 42;
            return;
        }
        if (n2 == 2) {
            eu.L[0] = "0";
            eu.L[10] = "*";
            eu.L[11] = " #";
            ht = 42;
            hu = 35;
        }
    }

    public final int n() {
        return this.hq;
    }
}

