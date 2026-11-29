package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class i
extends n {
    public boolean[][] var_boolean_arr_arr_a;
    private int var_int_b;
    public short var_short_s;
    public short var_short_u;
    public String var_java_lang_String_c;
    public boolean var_boolean_h;
    public static aT var_aT_d;
    public byte var_byte_o;
    private boolean var_boolean_i;
    public int M;
    public boolean var_boolean_g;
    public byte var_byte_p;
    private boolean var_boolean_j;
    public int P;
    public byte var_byte_s;
    private dh var_dh_a;
    public byte var_byte_t;
    public int O;
    public int Q;
    public Vector var_java_util_Vector_c;
    public String var_java_lang_String_d;
    public int N;
    public short var_short_i;
    private byte var_byte_n;
    public String var_java_lang_String_e;
    private short[] var_short_arr_e;
    public short var_short_p;
    private byte var_byte_x;
    public short var_short_j;
    public byte var_byte_v;
    private short m;
    public short y;
    private short B;
    public short var_short_v;
    private static byte[] var_byte_arr_c;
    public short var_short_x;
    public short var_short_n;
    private int S;
    private short[] var_short_arr_c;
    public static aT var_aT_e;
    public boolean var_boolean_k;
    public short var_short_o;
    public static aT var_aT_c;
    public byte var_byte_b;
    public h var_h_b;
    public i var_i_a;
    public byte var_byte_u;
    public short var_short_w;
    public Vector var_java_util_Vector_b;
    public int L;
    public short var_short_r;
    private short[] var_short_arr_d;
    public int T;
    public Vector var_java_util_Vector_d;
    public short var_short_h;
    private byte var_byte_q;
    public int K;
    public short var_short_t;
    public int[] var_int_arr_b;
    public String[] var_java_lang_String_arr_a;
    public short z;
    public short C;
    public byte var_byte_w;
    private static byte[][] var_byte_arr_arr_b;
    public short var_short_q;
    private short l;
    private int R;
    public byte var_byte_r;
    public short A;
    public short var_short_g;
    public short var_short_k;

    public i() {
        int[] nArray = new int[4];
        nArray[0] = 0;
        nArray[1] = -1;
        nArray[2] = 0;
        nArray[3] = 0;
        this.var_int_arr_b = nArray;
        this.var_java_lang_String_c = "";
        this.var_java_util_Vector_d = new Vector();
        this.var_boolean_h = false;
        this.var_byte_p = (byte)-1;
        this.var_boolean_i = false;
        this.var_boolean_j = false;
        this.P = 0;
        this.Q = -1;
        this.R = 0;
        this.var_short_i = (short)4;
        this.var_short_j = (short)0;
        this.var_short_n = (short)-1;
        this.var_short_p = (short)-1;
        this.var_short_r = (short)0;
        this.var_short_s = (short)-1;
        this.var_short_t = (short)-1;
        this.var_int_b = 0;
        this.var_byte_u = (byte)-1;
        this.var_byte_v = (byte)0;
        this.var_byte_w = (byte)-1;
        this.var_short_u = (short)1000;
        this.var_short_v = (short)300;
        this.var_short_w = (short)0;
        this.var_short_x = (short)0;
        this.y = (short)1000;
        this.z = (short)1000;
        this.var_byte_x = (byte)0;
        this.C = (short)0;
        this.T = 0;
        this.bi = (byte)0;
        this.aG = (short)42;
        this.var_byte_n = (byte)v.g(9);
        this.var_byte_q = (byte)(v.g(30) + 10);
    }

    static {
        byte[][] byArrayArray = new byte[15][];
        byte[] byArray = new byte[10];
        byArray[0] = 0;
        byArray[1] = 0;
        byArray[2] = 0;
        byArray[3] = 0;
        byArray[4] = 0;
        byArray[5] = 1;
        byArray[6] = 1;
        byArray[7] = 1;
        byArray[8] = 1;
        byArray[9] = 1;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[10];
        byArray2[0] = 0;
        byArray2[1] = 0;
        byArray2[2] = 0;
        byArray2[3] = 0;
        byArray2[4] = 0;
        byArray2[5] = 2;
        byArray2[6] = 2;
        byArray2[7] = 2;
        byArray2[8] = 2;
        byArray2[9] = 2;
        byArrayArray[1] = byArray2;
        byte[] byArray3 = new byte[10];
        byArray3[0] = 3;
        byArray3[1] = 3;
        byArray3[2] = 3;
        byArray3[3] = 3;
        byArray3[4] = 3;
        byArray3[5] = 3;
        byArray3[6] = 3;
        byArray3[7] = 3;
        byArray3[8] = 3;
        byArray3[9] = 3;
        byArrayArray[2] = byArray3;
        byte[] byArray4 = new byte[10];
        byArray4[0] = 4;
        byArray4[1] = 4;
        byArray4[2] = 4;
        byArray4[3] = 4;
        byArray4[4] = 4;
        byArray4[5] = 4;
        byArray4[6] = 4;
        byArray4[7] = 4;
        byArray4[8] = 4;
        byArray4[9] = 4;
        byArrayArray[3] = byArray4;
        byte[] byArray5 = new byte[10];
        byArray5[0] = 5;
        byArray5[1] = 5;
        byArray5[2] = 5;
        byArray5[3] = 5;
        byArray5[4] = 5;
        byArray5[5] = 5;
        byArray5[6] = 5;
        byArray5[7] = 5;
        byArray5[8] = 5;
        byArray5[9] = 5;
        byArrayArray[4] = byArray5;
        byte[] byArray6 = new byte[10];
        byArray6[0] = 6;
        byArray6[1] = 6;
        byArray6[2] = 6;
        byArray6[3] = 6;
        byArray6[4] = 6;
        byArray6[5] = 6;
        byArray6[6] = 6;
        byArray6[7] = 6;
        byArray6[8] = 6;
        byArray6[9] = 6;
        byArrayArray[5] = byArray6;
        byte[] byArray7 = new byte[10];
        byArray7[0] = 7;
        byArray7[1] = 7;
        byArray7[2] = 7;
        byArray7[3] = 7;
        byArray7[4] = 7;
        byArray7[5] = 7;
        byArray7[6] = 7;
        byArray7[7] = 7;
        byArray7[8] = 7;
        byArray7[9] = 7;
        byArrayArray[6] = byArray7;
        byte[] byArray8 = new byte[10];
        byArray8[0] = 8;
        byArray8[1] = 8;
        byArray8[2] = 8;
        byArray8[3] = 8;
        byArray8[4] = 8;
        byArray8[5] = 8;
        byArray8[6] = 8;
        byArray8[7] = 8;
        byArray8[8] = 8;
        byArray8[9] = 8;
        byArrayArray[7] = byArray8;
        byte[] byArray9 = new byte[10];
        byArray9[0] = 9;
        byArray9[1] = 9;
        byArray9[2] = 9;
        byArray9[3] = 9;
        byArray9[4] = 9;
        byArray9[5] = 9;
        byArray9[6] = 9;
        byArray9[7] = 9;
        byArray9[8] = 9;
        byArray9[9] = 9;
        byArrayArray[8] = byArray9;
        byte[] byArray10 = new byte[10];
        byArray10[0] = 10;
        byArray10[1] = 10;
        byArray10[2] = 10;
        byArray10[3] = 10;
        byArray10[4] = 10;
        byArray10[5] = 10;
        byArray10[6] = 10;
        byArray10[7] = 10;
        byArray10[8] = 10;
        byArray10[9] = 10;
        byArrayArray[9] = byArray10;
        byte[] byArray11 = new byte[10];
        byArray11[0] = 11;
        byArray11[1] = 11;
        byArray11[2] = 11;
        byArray11[3] = 11;
        byArray11[4] = 11;
        byArray11[5] = 11;
        byArray11[6] = 11;
        byArray11[7] = 11;
        byArray11[8] = 11;
        byArray11[9] = 11;
        byArrayArray[10] = byArray11;
        byte[] byArray12 = new byte[10];
        byArray12[0] = 12;
        byArray12[1] = 12;
        byArray12[2] = 12;
        byArray12[3] = 12;
        byArray12[4] = 12;
        byArray12[5] = 12;
        byArray12[6] = 12;
        byArray12[7] = 12;
        byArray12[8] = 12;
        byArray12[9] = 12;
        byArrayArray[11] = byArray12;
        byte[] byArray13 = new byte[10];
        byArray13[0] = 13;
        byArray13[1] = 13;
        byArray13[2] = 13;
        byArray13[3] = 13;
        byArray13[4] = 13;
        byArray13[5] = 13;
        byArray13[6] = 13;
        byArray13[7] = 13;
        byArray13[8] = -2;
        byArray13[9] = 13;
        byArrayArray[12] = byArray13;
        byte[] byArray14 = new byte[10];
        byArray14[0] = 14;
        byArray14[1] = 14;
        byArray14[2] = 14;
        byArray14[3] = 14;
        byArray14[4] = 14;
        byArray14[5] = 14;
        byArray14[6] = 14;
        byArray14[7] = 14;
        byArray14[8] = 14;
        byArray14[9] = 14;
        byArrayArray[13] = byArray14;
        byte[] byArray15 = new byte[10];
        byArray15[0] = 0;
        byArray15[1] = 0;
        byArray15[2] = 0;
        byArray15[3] = 0;
        byArray15[4] = 0;
        byArray15[5] = 1;
        byArray15[6] = 1;
        byArray15[7] = 1;
        byArray15[8] = 1;
        byArray15[9] = 1;
        byArrayArray[14] = byArray15;
        var_byte_arr_arr_b = byArrayArray;
        byte[] byArray16 = new byte[3];
        byArray16[0] = -3;
        byArray16[1] = 0;
        byArray16[2] = 1;
        var_byte_arr_c = byArray16;
    }

    public final void C() {
        short s2 = dk.aB;
        short s3 = dk.aC;
        this.var_boolean_arr_arr_a = new boolean[s2][s3];
        this.var_short_arr_c = new short[s2 * s3];
        this.var_short_arr_d = new short[s2 * s3];
        this.var_short_arr_e = new short[s2 * s3];
    }

    @Override
    public final void void_b() {
        int n2;
        if (this.var_dh_a != null) {
            dh dh2 = this.var_dh_a;
            for (n2 = 0; n2 < 3; ++n2) {
                int n3 = n2;
                dh2.l[n3] = dh2.l[n3] - 1;
                if (dh2.l[n2] < -60) {
                    dh2.l[n2] = 0;
                    dh2.t[n2] = 6;
                }
                int n4 = n2;
                dh2.r[n4] = (byte)(dh2.r[n4] + 1);
                if (dh2.r[n2] == 6) {
                    dh2.r[n2] = 0;
                }
                int n5 = n2;
                dh2.k[n5] = dh2.k[n5] + (dh2.s[n2] << 1);
                if (dh2.s[n2] == 1) {
                    if (dh2.k[n2] <= 10 - v.h(dh2.l[n2] / 10)) continue;
                    dh2.s[n2] = -1;
                    if (dh2.t[n2] <= 0) continue;
                    int n6 = n2;
                    dh2.t[n6] = (byte)(dh2.t[n6] - 1);
                    continue;
                }
                if (dh2.k[n2] < -(10 - v.h(dh2.l[n2] / 10))) {
                    dh2.s[n2] = 1;
                }
                if (dh2.t[n2] <= 0) continue;
                int n7 = n2;
                dh2.t[n7] = (byte)(dh2.t[n7] - 1);
            }
        }
        if (this.var_boolean_i && fd.ia % 20 == 10) {
            this.v();
        }
        if (this.var_boolean_h && (!dp.aE || this.ag != dp.eA && this.ag != dp.eB) && this.var_java_util_Vector_d.size() == 0 && this.H == this.ai && ((dE)this).I == this.aj) {
            dk.d(this);
            if (dp.var_i_h != null && dp.var_i_h.ag == this.ag) {
                dp.var_i_h = null;
                dk.var_dE_a = null;
            }
        }
        if (this.ai == this.H && this.aj == ((dE)this).I && this.T >= 0) {
            this.T -= 1;
            if (this.T < 0) {
                this.T = -1;
                this.var_boolean_j = false;
                this.P = 0;
                if (this == GameMidlet.l) {
                    dk.dY = -1;
                }
            } else {
                n2 = (this.var_short_arr_e[this.T] & 255) * dk.C + dk.C / 2;
                int n8 = (this.var_short_arr_e[this.T] >> 8) * dk.C + dk.C / 2;
                if (this.T == 1) {
                    GameMidlet.l.var_boolean_j = true;
                    n2 = this.var_h_b.H / g.D;
                    n8 = this.var_h_b.I / g.D;
                    this.T = 0;
                }
                if (this != GameMidlet.l) {
                    ((n)this).L = (byte)1;
                    this.void_e(n2, n8);
                } else if (!this.a(n2 - this.H, n8 - ((dE)this).I) && !this.b(n2 - this.H, n8 - ((dE)this).I)) {
                    if (!dk.f(dk.d(n2, n8))) {
                        ((n)this).L = (byte)1;
                        this.void_e(n2, n8);
                    }
                } else {
                    this.T = 0;
                    this.z();
                    this.var_boolean_j = false;
                }
            }
        }
        this.q();
        if (this.var_java_util_Vector_c != null) {
            for (int i2 = 0; i2 < this.var_java_util_Vector_c.size(); ++i2) {
                aE aE2 = (aE)this.var_java_util_Vector_c.elementAt(i2);
                if (aE2.K != this.C) continue;
                this.C = (short)0;
                this.var_short_i = aE2.E;
                this.var_java_util_Vector_c.removeElement(aE2);
                break;
            }
            this.C = (short)(this.C + 1);
        }
    }

    public final void h(int n2) {
        this.O = n2;
        int n3 = 1;
        while (true) {
            int n4 = n3 * 100;
            int n5 = n2;
            if ((n2 -= n4) < 0) {
                this.var_short_h = (byte)n3;
                this.var_byte_r = (byte)(n5 * 100 / (n3 * 100));
                return;
            }
            ++n3;
        }
    }

    public final void B() {
        int n2;
        int n3;
        int n4;
        int n5;
        if (this.H / dk.C == this.var_h_b.H / (n5 = dk.C * g.D) && ((dE)this).I / dk.C == this.var_h_b.I / n5) {
            i i2 = this;
            i2.void_e(i2.var_h_b.H / n5 * dk.C + this.var_h_b.H % n5 / 2, this.var_h_b.I / n5 * dk.C + this.var_h_b.I % n5 / 2);
            return;
        }
        int n6 = this.H / dk.C;
        int n7 = ((dE)this).I / dk.C;
        int n8 = this.var_h_b.H / n5;
        int n9 = this.var_h_b.I / n5;
        int n10 = n8;
        i i3 = this;
        int n11 = 1;
        int n12 = 0;
        int[] nArray = new int[4];
        nArray[0] = 0;
        nArray[1] = -1;
        nArray[2] = 1;
        nArray[3] = 0;
        int[] nArray2 = nArray;
        int[] nArray3 = new int[4];
        nArray3[0] = -1;
        nArray3[1] = 0;
        nArray3[2] = 0;
        nArray3[3] = 1;
        int[] nArray4 = nArray3;
        int n13 = 0;
        for (n4 = 0; n4 < i3.var_boolean_arr_arr_a.length * i3.var_boolean_arr_arr_a[0].length; ++n4) {
            i3.var_short_arr_c[n4] = 0;
            i3.var_short_arr_d[n4] = 0;
            i3.var_short_arr_e[n4] = 0;
            i3.var_boolean_arr_arr_a[n4 % dk.aB][n4 / dk.aB] = dk.r[n4] != 80 && !dk.d(dk.r[n4]) ? true : false;
        }
        if (dk.e(dk.d(n8 * dk.C, n9 * dk.C))) {
            i3.var_boolean_arr_arr_a[n8][n9] = false;
        }
        i3.var_short_arr_c[0] = (short)((n7 << 8) + n6);
        while (n13 == 0 && n12 < n11) {
            n3 = i3.var_short_arr_c[n12] & 255;
            int n14 = i3.var_short_arr_c[n12] >> 8;
            for (n2 = 0; n2 < 4 && n13 == 0; ++n2) {
                n4 = n3 + nArray2[n2];
                int n15 = n14 + nArray4[n2];
                if (n4 >= 0 && n4 < i3.var_boolean_arr_arr_a.length && n15 >= 0 && n15 < i3.var_boolean_arr_arr_a[0].length && !i3.var_boolean_arr_arr_a[n4][n15]) {
                    i3.var_short_arr_d[n11] = i3.var_short_arr_c[n12];
                    i3.var_short_arr_c[n11++] = (short)((n15 << 8) + n4);
                    i3.var_boolean_arr_arr_a[n4][n15] = true;
                    if (n10 == n4 && n9 == n15) {
                        n13 = 1;
                    }
                }
                if (n11 < i3.var_boolean_arr_arr_a.length * i3.var_boolean_arr_arr_a[0].length) continue;
                n13 = 1;
                break;
            }
            ++n12;
        }
        i3.T = 0;
        if (n13 != 0) {
            GameMidlet.l.y();
            n2 = n11 - 1;
            int n16 = i3.T;
            i3.T = n16 + 1;
            i3.var_short_arr_e[n16] = i3.var_short_arr_c[n2];
            block3: while (n2 > 0) {
                for (n3 = 0; n3 < n11; ++n3) {
                    if (i3.var_short_arr_c[n3] != i3.var_short_arr_d[n2]) continue;
                    n2 = n3;
                    int n17 = i3.T;
                    i3.T = n17 + 1;
                    i3.var_short_arr_e[n17] = i3.var_short_arr_c[n3];
                    continue block3;
                }
            }
        }
        i3.T -= 1;
        if (n13 == 0) {
            this.T = 0;
            if (this == GameMidlet.l) {
                dk.dY = -1;
            }
        }
    }

    public final void y() {
        this.J = (byte)0;
        ((n)this).K = (byte)0;
        ((n)this).L = (byte)0;
    }

    public final void b(el el2) {
        dQ dQ2;
        if ((dQ2 = j.dQ_a(el2.P)) != null && dQ2.G != -2) {
            el el3 = j.a(dQ2.bk, this.var_java_util_Vector_b);
            if (el3 != null) {
                this.var_java_util_Vector_b.removeElement(el3);
            }
            this.var_java_util_Vector_b.addElement(el2);
        }
    }

    public final int a() {
        return this.var_int_arr_b[0];
    }

    public final void b(byte by2) {
        ((n)this).L = by2;
    }

    public final void a(byte by2) {
        if (((n)this).L != 10) {
            if (by2 != 2 && by2 != 13 && by2 != 4) {
                if (((n)this).L != 14) {
                    ((n)this).L = (byte)0;
                }
            } else {
                short s2 = dk.r[(((dE)this).I - 15) / dk.C * dk.aB + this.H / dk.C];
                if (s2 != 79 && s2 != 81 && s2 != 54) {
                    if (s2 == 92 || s2 == 67) {
                        this.var_byte_o = (byte)-10;
                    }
                } else {
                    this.var_byte_o = (byte)-6;
                    if (s2 == 81) {
                        this.var_byte_o = (byte)(-6 * dE.D);
                    }
                }
                ((n)this).L = by2;
            }
            if (by2 == 10) {
                this.u();
                return;
            }
            if (this.ag != GameMidlet.l.ag) {
                this.var_java_util_Vector_d.addElement(new h(-1, -1, by2));
                return;
            }
            ((n)this).L = by2;
        }
    }

    private void f(int n2, int n3) {
        if (((n)this).L == 4) {
            if (dk.e(this.H, ((dE)this).I - 18) == -1) {
                return;
            }
            if (dk.d(this.H + n2 * 12, ((dE)this).I + n3 * 12 - 10) == 80) {
                ((n)this).L = (byte)0;
                this.var_byte_o = (byte)0;
            }
        }
    }

    public final void i(int n2) {
        this.var_short_i = (short)n2;
    }

    public final void q() {
        int n2;
        if (this.m <= 0) {
            this.m = (short)(10 + v.g(70) / (this.var_byte_b + 1));
        }
        this.m = (short)(this.m - 1);
        this.var_byte_n = (byte)(this.var_byte_n + 1);
        if (this.var_byte_n >= 10) {
            this.var_byte_n = (byte)0;
        }
        if (((n)this).L < 0) {
            this.ah = var_byte_arr_arr_b[0][this.var_byte_n];
        } else if (((n)this).L < var_byte_arr_arr_b.length) {
            this.ah = var_byte_arr_arr_b[((n)this).L][this.var_byte_n];
        }
        if (this.var_short_j != 0 || this.var_short_i == 11 || this.var_short_i == 7 || this.var_short_i == 9) {
            if (this.var_short_j == 0) {
                this.var_short_k = this.var_short_i;
            }
            this.var_short_j = (short)(this.var_short_j + 1);
            if (this.var_short_j % 10 > 5) {
                if (this.var_short_j > 45) {
                    this.var_short_j = (short)0;
                }
                this.var_short_i = (short)4;
            } else {
                n2 = this.var_short_k;
                this.var_short_i = (short)n2;
            }
        }
        if ((this != GameMidlet.l || this.P != 0 || fd.var_dF_e == s.var_s_a) && ((n)this).L != 10) {
            if (v.a(this.H, ((dE)this).I + this.D, this.ai, this.aj) <= this.am) {
                Object object;
                if (((n)this).r && this.B == 0) {
                    this.B = (short)0;
                    ((n)this).r = false;
                    this.D = (short)0;
                }
                if (this.var_i_a != null && this.var_byte_x == 0) {
                    if (this.P == -2) {
                        this.var_byte_x = (byte)20;
                    } else if (this.P == 11) {
                        this.var_byte_x = (byte)30;
                        this.var_short_i = (short)107;
                        this.var_i_a.var_short_i = (short)107;
                        i i2 = this;
                        this.var_dh_a = new dh(i2, i2.H, ((dE)this).I);
                    }
                }
                if (this.P == -5) {
                    this.var_byte_t = ((n)this).N;
                    this.H = this.ai;
                    ((dE)this).I = this.aj;
                    if (this.T <= 0) {
                        this.P = 0;
                    }
                    if (fd.var_av_a == null) {
                        dp.a();
                        dp.a(this.H, ((dE)this).I, ((n)this).N, this.D);
                    }
                    if (dp.aE && GameMidlet.l.ag == this.ag) {
                        ((n)this).N = (byte)0;
                    }
                } else {
                    if (this.ag != GameMidlet.l.ag) {
                        this.ai = this.H;
                        this.aj = ((dE)this).I + this.D;
                    }
                    if (this.var_java_util_Vector_d.size() == 0) {
                        if (((n)this).L == 1) {
                            ((n)this).L = (byte)0;
                        }
                        ((n)this).N = this.var_byte_t;
                    } else {
                        object = (h)this.var_java_util_Vector_d.elementAt(0);
                        this.void_e(((h)object).H, ((h)object).I + ((h)object).e);
                        this.B = ((h)object).e;
                        if (((h)object).e != 0) {
                            ((n)this).r = true;
                        }
                        if (this.ai == -1 && this.aj == -1) {
                            this.ai = this.H;
                            this.aj = ((dE)this).I + this.D;
                            if (((n)this).L == 14) {
                                dk.r[((dE)this).I / dk.C * dk.aB + this.H / dk.C] = 112;
                            }
                            ((n)this).L = (byte)((h)object).J;
                            if (((n)this).L == 14) {
                                ((dE)this).I = this.aj;
                                this.H = this.ai;
                                dk.r[((dE)this).I / dk.C * dk.aB + this.H / dk.C] = 90;
                            }
                            if ((((n)this).L == 2 || ((n)this).L == 13 || ((n)this).L == 4) && (n2 = (((dE)this).I - dk.C) / dk.C * dk.aB + this.H / dk.C) >= 0 && n2 < dk.r.length) {
                                if (((n)this).L == 4 && dk.r[n2] == 67) {
                                    this.var_byte_o = (byte)-10;
                                }
                                int n3 = dk.e(this.H, ((dE)this).I - 10);
                                this.aj = ((dE)this).I;
                                if (n3 != -1) {
                                    short s2 = dk.r[n3];
                                    if (s2 == 92) {
                                        this.var_byte_o = (byte)-10;
                                    }
                                    if (s2 == 79 || s2 == 92 || s2 == 90 || s2 == 54) {
                                        dk.r[n3] = 90;
                                    }
                                }
                            }
                        } else {
                            ((n)this).N = this.var_byte_t = (byte)((h)object).J;
                        }
                        this.var_java_util_Vector_d.removeElementAt(0);
                    }
                }
                if (this.P != 0 && this.P != -5) {
                    if (this.ag == this.M && dk.b(this.L) == null) {
                        this.P = 0;
                        this.L = -1;
                    } else if (this.L != -1 && this.M != -1) {
                        object = dk.b(this.L);
                        i i3 = dk.b(this.M);
                        if (i3 != null && object != null) {
                            if (i3.H > ((dE)object).H) {
                                i i4 = i3;
                                ((n)i4).N = i4.var_byte_t = n.M;
                                Object object2 = object;
                                int n4 = 0;
                                ((i)object2).var_byte_t = (byte)n4;
                                ((n)object2).N = (byte)n4;
                            } else {
                                i i5 = i3;
                                int n5 = 0;
                                i5.var_byte_t = (byte)n5;
                                ((n)i5).N = (byte)n5;
                                Object object3 = object;
                                ((n)object3).N = ((i)object3).var_byte_t = n.M;
                            }
                            if (this.ag == this.L) {
                                if (this.var_short_q > 0) {
                                    this.var_short_q = (short)(this.var_short_q - 1);
                                } else {
                                    switch (this.P) {
                                        case -3: {
                                            if (dk.aT == -1) {
                                                e e2 = new e(2, 0);
                                                fd.aG.addElement(e2);
                                            }
                                            this.P = 0;
                                            i3.P = 0;
                                            break;
                                        }
                                        case 9: {
                                            if (this == GameMidlet.l) {
                                                dp.a();
                                                app.dp.a((byte)9);
                                            } else if (GameMidlet.l.P == 8 && this.ag == GameMidlet.l.L) {
                                                dp.a();
                                                app.dp.a((byte)8);
                                                GameMidlet.l.P = 0;
                                            }
                                            dp.a();
                                            dp.g(i3);
                                            this.P = 0;
                                            i3.P = 0;
                                            break;
                                        }
                                        case 12: {
                                            i3.P = 0;
                                            this.P = 0;
                                        }
                                    }
                                    this.N = -1;
                                    this.L = -1;
                                    this.M = -1;
                                }
                            }
                        } else {
                            if (object != null) {
                                ((i)object).P = 0;
                                ((n)object).var_boolean_q = false;
                            }
                            if (i3 != null) {
                                i3.P = 0;
                                i3.var_boolean_q = false;
                            }
                        }
                    }
                }
            } else {
                this.var_int_b = v.a(this.ai - this.H, -(this.aj - (((dE)this).I + this.D)));
                int n6 = this.am * v.d(this.var_int_b) >> 10;
                n2 = -(this.am * v.c(this.var_int_b)) >> 10;
                if (this.var_boolean_j && this.P == -5 && GameMidlet.l.c(this.H + n6, ((dE)this).I + this.D + n2)) {
                    this.z();
                    i i6 = this;
                    i6.ak = i6.al = 0;
                } else {
                    this.ak = n6;
                    this.al = n2;
                    this.J = (byte)0;
                    ((n)this).K = (byte)0;
                    this.var_byte_o = (byte)0;
                    i i7 = this;
                    i7.k(i7.H + n6);
                    if (this.H != this.ai) {
                        this.s();
                    }
                    if (((dE)this).I + this.D != this.aj) {
                        this.s();
                    }
                    ((n)this).L = (byte)1;
                }
            }
        }
        if (((n)this).r) {
            this.H += this.ak;
            this.D = (short)(this.D + this.al);
            if (this.ag == GameMidlet.l.ag && this.D < -this.var_short_r) {
                this.D = (short)(-this.var_short_r);
            }
        } else {
            this.H += this.ak;
            ((dE)this).I += this.al;
        }
        ((n)this).K = (byte)(((n)this).K + this.J);
        if (((n)this).L == 10) {
            this.J = (byte)(this.J + 1);
        }
        if (Math.abs(this.J) >= this.I || Math.abs(((n)this).K) > 28) {
            ((n)this).L = (byte)0;
            this.J = (byte)0;
            ((n)this).K = (byte)0;
        }
        if (this.Q != -1 && ((n)this).L == 0) {
            this.Q += 1;
            if (this.Q > this.var_byte_q) {
                this.Q = -1;
            } else if (this.Q % 6 == 0) {
                this.u();
            }
        }
        if (((n)this).L == 0) {
            this.var_byte_o = (byte)0;
        }
        if (((n)this).L == 1 && this.ak == 0 && this.al == 0) {
            ((n)this).L = (byte)0;
        }
        this.ak = 0;
        this.al = 0;
        if (this.var_byte_x > 0) {
            this.var_byte_x = (byte)(this.var_byte_x - 1);
            if (this.var_byte_x == 0) {
                if (this.P == -2) {
                    ((n)this.var_i_a).L = (byte)4;
                    this.var_i_a.var_short_i = (short)20;
                    ((n)this).L = (byte)4;
                    this.var_short_i = (short)20;
                } else if (this.P == 11) {
                    this.var_short_i = (short)12;
                    this.var_i_a.var_short_i = (short)12;
                }
                this.P = 0;
                this.var_i_a.P = 0;
                this.var_i_a = null;
                this.var_dh_a = null;
            }
        }
        if (this.var_java_lang_String_arr_a != null) {
            this.var_D_a = new D(100, this.var_java_lang_String_arr_a[this.S / 40], (byte)(this.L >= 2000000000 ? 1 : 0));
            this.S += 1;
            if (this.S >= this.var_java_lang_String_arr_a.length * 40) {
                if (this.ag >= 2000000000) {
                    this.S = 0;
                } else {
                    this.var_java_lang_String_arr_a = null;
                }
            }
        }
        super.void_b();
    }

    public final void a(short s2) {
        this.var_short_n = s2;
        dT dT2 = dk.dT_a(this.ag);
        if (dT2 != null) {
            dk.a(dT2);
            this.var_short_n = s2;
        }
        this.x();
    }

    public final void v() {
        this.var_boolean_i = false;
        try {
            for (int i2 = 0; i2 < this.var_java_util_Vector_b.size() - 1; ++i2) {
                el el2 = (el)this.var_java_util_Vector_b.elementAt(i2);
                if (j.dQ_a(el2.P) == null) continue;
                for (int i3 = i2 + 1; i3 < this.var_java_util_Vector_b.size(); ++i3) {
                    el el3 = (el)this.var_java_util_Vector_b.elementAt(i3);
                    if (j.dQ_a((short)el3.P).aH == -1) {
                        this.var_boolean_i = true;
                    }
                    if (j.dQ_a(el3.P) == null || j.dQ_a((short)el2.P).bk <= j.dQ_a((short)el3.P).bk) continue;
                    this.var_java_util_Vector_b.setElementAt(el2, i3);
                    this.var_java_util_Vector_b.setElementAt(el3, i2);
                    el2 = el3;
                }
            }
            return;
        }
        catch (Exception exception) {
            this.var_boolean_i = true;
            return;
        }
    }

    @Override
    public final void a(Graphics graphics, int n2, int n3, boolean bl2) {
        graphics.drawImage(dk.var_javax_microedition_lcdui_Image_u, n2 + (((n)this).N == n.M ? 2 : -2), n3 - 1, 3);
        if (this.var_java_util_Vector_b != null) {
            int n4 = this.var_java_util_Vector_b.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                dQ dQ2 = j.dQ_a(((el)this.var_java_util_Vector_b.elementAt((int)i2)).P);
                if (dQ2 == null) continue;
                if (dQ2.bk == 40 && this.var_short_i != 4) {
                    dQ2 = j.dQ_a(this.var_short_i);
                }
                dQ2.a(graphics, this.ah, n2, n3, ((n)this).N);
            }
        }
        if (bl2) {
            this.a(graphics, n2, n3 - g.m);
        }
        super.paint(graphics);
    }

    @Override
    public final void paint(Graphics graphics) {
        if (!((this.H + 15) * dE.D < f.a().r || (this.H - 15) * dE.D > f.a().r + fd.var_int_C || this.var_boolean_q || fd.ii > 0 && fd.var_dF_e == dm.a())) {
            dQ dQ2;
            int n2;
            if (((n)this).L != 14) {
                graphics.drawImage(dk.var_javax_microedition_lcdui_Image_u, (this.H + (((n)this).N == n.M ? 2 : -2)) * dE.D, (((dE)this).I - 1) * dE.D, 3);
            }
            int n3 = this.var_java_util_Vector_b.size();
            int n4 = 0;
            for (n2 = 0; n2 < n3; ++n2) {
                dQ2 = j.dQ_a(((el)this.var_java_util_Vector_b.elementAt((int)n2)).P);
                if (dQ2 == null || ((n)this).L == 14 && dQ2.bk != 30 && dQ2.bk != 40 && dQ2.bk != 50) continue;
                if (dQ2.bk == 40) {
                    if (this.var_short_i != 4) {
                        dQ2 = j.dQ_a(this.var_short_i);
                    } else if ((this.var_short_i == 4 || this.var_short_i == 6) && this.m < 1 + this.var_byte_b) {
                        n4 = 1;
                    }
                }
                if ((dk.dR == 24 || dk.dR == 53) && !j.boolean_a((int)dQ2.bk) && dQ2.bk != 52) continue;
                dQ2.a(graphics, this.ah, this.H * dE.D, (((dE)this).I + ((n)this).K + this.var_byte_o + this.D) * dE.D, ((n)this).N);
                if (n4 == 0) continue;
                n4 = 0;
                dQ2 = j.dQ_a((short)606);
                if ((dk.dR == 24 || dk.dR == 53) && !j.boolean_a((int)dQ2.bk) && dQ2.bk != 52) continue;
                dQ2.a(graphics, this.ah, this.H * dE.D, (((dE)this).I + ((n)this).K + this.var_byte_o + this.D) * dE.D, ((n)this).N);
            }
            if ((dK.a().o[0] == 0 || this == dk.var_dE_a) && dk.dR != 24) {
                this.a(graphics, this.H * dE.D, (((dE)this).I + this.D) * dE.D - g.m);
            }
            if (this.var_dh_a != null) {
                dh dh2 = this.var_dh_a;
                for (n2 = 0; n2 < 3; ++n2) {
                    var_aT_e.a(dh2.r[n2] / 3, (dh2.ai + dh2.k[n2]) * g.D, (dh2.aj + dh2.l[n2]) * g.D, 0, 3, graphics);
                }
            }
            if (this.var_byte_x > 0 && this.P == -2) {
                var_aT_d.a(fd.ia % 6 >= 3 ? 0 : 1, this.H * dE.D, ((dE)this).I * dE.D - this.aG / 2, 0, 3, graphics);
            }
            super.paint(graphics);
        }
    }

    public final void f(int n2) {
        if (dp.var_boolean_al) {
            this.var_int_arr_b[3] = n2;
            return;
        }
        this.var_int_arr_b[0] = n2;
    }

    public final boolean c(int n2, int n3) {
        if (((n)this).L != 0 && ((n)this).L != 1 || this.P != 0 && this.P != -5) {
            return false;
        }
        short s2 = dk.r[n3 / dk.C * dk.aB + n2 / dk.C];
        if (s2 != 79 && s2 != 81 && s2 != 54) {
            if (s2 == 92) {
                ((n)this).L = (byte)2;
                this.var_byte_o = (byte)-10;
                this.H = n2 / dk.C * dk.C + dk.C / 2;
                ((dE)this).I = n3 / dk.C * dk.C + dk.C - 1;
                dp.a();
                dp.a(this.H, n3, ((n)this).N, this.D);
                dp.a();
                app.dp.a((byte)2);
                return true;
            }
            if (s2 == 67) {
                ((n)this).L = (byte)4;
                this.var_byte_o = (byte)-10;
                this.H = n2 / dk.C * dk.C + dk.C / 2;
                dp.a();
                dp.a(this.H, n3, ((n)this).N, this.D);
                dp.a();
                app.dp.a((byte)4);
                return true;
            }
            return false;
        }
        ((n)this).L = (byte)2;
        this.var_byte_o = (byte)-6;
        this.H = n2 / dk.C * dk.C + dk.C / 2;
        ((dE)this).I = n3 / dk.C * dk.C + dk.C - 1;
        dp.a();
        dp.a(this.H, ((dE)this).I, ((n)this).N, this.D);
        dp.a();
        dp.a(((n)this).L);
        return true;
    }

    public final void j(int n2) {
        if (n2 < 0) {
            this.ah = var_byte_arr_arr_b[0][this.var_byte_n];
            return;
        }
        this.ah = var_byte_arr_arr_b[n2][this.var_byte_n];
    }

    public final void g(int n2, int n3) {
        for (int i2 = 0; i2 < this.var_java_util_Vector_b.size() - 1; ++i2) {
            el el2 = (el)this.var_java_util_Vector_b.elementAt(i2);
            dQ dQ2 = j.dQ_a(el2.P);
            if (n3 != dQ2.bk) continue;
            this.var_java_util_Vector_b.removeElement(el2);
            break;
        }
        this.a(new el((short)n2));
    }

    public final void void_e(int n2, int n3) {
        this.ai = n2;
        this.aj = n3;
        this.k(n2);
    }

    public final void x() {
        this.w();
        dk.b(this);
    }

    private void t() {
        if (((n)this).L == 14) {
            ((n)this).L = (byte)0;
            this.i(bb.bb_a().bp, bb.bb_a().aC);
            app.l.a().l(0);
            dp.a();
            dp.a(GameMidlet.l.H, ((dE)GameMidlet.l).I, ((n)GameMidlet.l).N, GameMidlet.l.var_short_r);
            fd.i[8] = false;
        }
    }

    private boolean b(int n2, int n3) {
        boolean bl2;
        if (bl2 = this.d(n2, n3)) {
            this.boolean_e(n2, n3);
        }
        return bl2;
    }

    public final void r() {
        if (((n)this).L != -1 && !this.var_boolean_q && this.P == 0 && !dp.aE) {
            this.ak = 0;
            this.al = 0;
            if (fd.i[2]) {
                f.a().var_long_a = 0L;
                this.Q = -1;
                this.t();
                if (((n)this).r) {
                    this.al = -this.am;
                } else {
                    i i2 = this;
                    if (i2.b(i2.ak, -(this.am - 1))) {
                        i i3 = this;
                        if (!i3.a(i3.ak, -(this.am - 1))) {
                            i i4 = this;
                            i4.c(i4.H + this.ak, ((dE)this).I - (this.am - 1));
                        } else {
                            this.ak = 0;
                            this.al = 0;
                        }
                    }
                }
            } else if (fd.i[8]) {
                f.a().var_long_a = 0L;
                this.Q = -1;
                this.s();
                this.f(0, 1);
                if (((n)this).r) {
                    this.al = this.am;
                    if (this.D + this.am >= 0) {
                        this.D = (short)0;
                        if (dk.d(this.H, ((dE)this).I + dk.C / 2) == 80) {
                            ((n)this).r = false;
                        } else {
                            this.al = 0;
                        }
                    }
                } else {
                    i i5 = this;
                    if (!i5.a(i5.ak, this.am - 1)) {
                        i i6 = this;
                        i6.b(i6.ak, this.am - 1);
                    } else {
                        this.ak = 0;
                        this.al = 0;
                    }
                }
            }
            if (fd.i[4]) {
                f.a().var_long_a = 0L;
                this.Q = -1;
                if (this.R == 0 && ((n)this).N == n.M) {
                    this.R = 3;
                }
                ((n)this).N = n.M;
                if (this.R > 2) {
                    if (((n)this).r) {
                        this.ak = -this.am;
                    } else {
                        i i7 = this;
                        if (!i7.a(-(i7.am + 8), this.al)) {
                            i i8 = this;
                            i8.b(-(i8.am + 8), this.al);
                            this.f(-1, 0);
                        } else {
                            this.ak = 0;
                            this.al = 0;
                        }
                    }
                }
                this.R += 1;
            } else if (fd.i[6]) {
                f.a().var_long_a = 0L;
                this.Q = -1;
                if (this.R == 0 && ((n)this).N == 0) {
                    this.R = 3;
                }
                ((n)this).N = (byte)0;
                if (this.R > 2) {
                    if (((n)this).r) {
                        this.ak = this.am;
                    } else {
                        i i9 = this;
                        if (!i9.a(i9.am + 6, this.al)) {
                            i i10 = this;
                            i10.b(i10.am + 6, this.al);
                            this.f(1, 0);
                        } else {
                            this.ak = 0;
                            this.al = 0;
                        }
                    }
                }
                this.R += 1;
            } else {
                this.R = 0;
            }
            int n2 = 0;
            if (fd.var_boolean_arr_g[2]) {
                if (fd.i[4] || fd.i[6] || fd.i[8]) {
                    n2 = 1;
                }
            } else if (fd.var_boolean_arr_g[4]) {
                if (fd.i[2] || fd.i[6] || fd.i[8]) {
                    n2 = 1;
                }
            } else if (fd.var_boolean_arr_g[6]) {
                if (fd.i[4] || fd.i[2] || fd.i[8]) {
                    n2 = 1;
                }
            } else if (fd.var_boolean_arr_g[8] && (fd.i[4] || fd.i[6] || fd.i[2])) {
                n2 = 1;
            }
            if (fd.var_boolean_arr_h[2] || fd.var_boolean_arr_h[4] || fd.var_boolean_arr_h[6] || fd.var_boolean_arr_h[8]) {
                n2 = 1;
                fd.et();
            }
            if (n2 != 0 && ((n)this).L != 2 && ((n)this).L != 13 && ((n)this).L != 4 && !fd.var_boolean_arr_h[2]) {
                dp.a();
                dp.a(this.H, ((dE)this).I, ((n)this).N, this.D);
            }
            if (this.ak == 0 && this.al == 0 && ((n)this).L == 1) {
                ((n)this).L = (byte)0;
            }
            if (((n)this).r && (this.ak != 0 || this.al != 0)) {
                ((n)this).L = (byte)1;
            }
            boolean n3 = false;
            fd.var_boolean_arr_g[8] = n3;
            fd.var_boolean_arr_g[6] = n3;
            fd.var_boolean_arr_g[4] = n3;
            fd.var_boolean_arr_g[2] = n3;
        }
    }

    public final int int_b() {
        if (dp.var_boolean_al) {
            return this.var_int_arr_b[3];
        }
        return this.var_int_arr_b[0];
    }

    public final void A() {
        if (this.var_boolean_arr_arr_a == null) {
            this.C();
        }
        int n2 = 88;
        int n3 = dk.C * g.D;
        if (this.var_h_b.I / n3 * dk.aB + this.var_h_b.H / n3 > 0 && this.var_h_b.I / n3 * dk.aB + this.var_h_b.H / n3 < dk.r.length) {
            n2 = dk.r[this.var_h_b.I / n3 * dk.aB + this.var_h_b.H / n3];
        }
        if (this != GameMidlet.l || n2 == 80 || dk.dR == 24 || dk.d(n2) || dk.e(n2)) {
            this.var_h_b.J = 0;
            if (this.P == 0 || this.P == -5) {
                this.P = -5;
                this.Q = -1;
                this.ai = this.H;
                this.aj = ((dE)this).I;
                if (this == GameMidlet.l) {
                    dk.dY = this.H > this.var_h_b.H / g.D ? (int)n.M : 0;
                }
                this.B();
            }
        }
    }

    public final void a(int n2, int n3, int n4) {
        System.out.println("updateMoney: " + n2 + "    " + n3 + "   " + n4);
        if (this.var_int_arr_b[0] != n2) {
            fd.a(n2 - this.var_int_arr_b[0] + "xu", this.H, ((dE)this).I - v.g(20), -1, 0, -1);
            this.var_int_arr_b[0] = n2;
        }
        if (this.var_int_arr_b[2] != n3) {
            fd.a(n3 - this.var_int_arr_b[2] + "luong", this.H, ((dE)this).I - v.g(20), -1, 0, -1);
            this.var_int_arr_b[2] = n3;
        }
        if (this.K != n4) {
            fd.a(n4 - this.K + "luong", this.H, ((dE)this).I - v.g(20), -1, 0, -1);
            this.K = n4;
        }
    }

    public final void a(Graphics graphics, int n2, int n3) {
        int n4 = 0;
        n3 = n3 - this.aG * dE.D + (((n)this).K + this.var_byte_o) * dE.D;
        if (this.var_short_p != -1) {
            n4 = 7;
            j.b(graphics, this.var_short_p, n2 + var_byte_arr_c[((n)this).N] * dE.D - this.l / 2, n3 + g.m / 2, 3);
        }
        n2 += (var_byte_arr_c[((n)this).N] + n4) * dE.D;
        if (this.var_short_s != -1) {
            j.b(graphics, this.var_short_s, n2 + this.l / 2 + 6 * dE.D, n3 + g.m / 2, 3);
        }
        if (this.var_byte_u != -1) {
            var_aT_c.a(this.var_byte_u, n2 + this.l / 2 + 7 * dE.D, n3 + 3, 0, 3, graphics);
        }
        if (this.ag == GameMidlet.l.ag) {
            fd.f.a(graphics, this.var_java_lang_String_a, n2, n3, 2);
            return;
        }
        fd.var_fc_g.a(graphics, this.var_java_lang_String_a, n2, n3, 2);
    }

    public final void w() {
        for (int i2 = 0; i2 < this.var_java_util_Vector_b.size(); ++i2) {
            el el2 = (el)this.var_java_util_Vector_b.elementAt(i2);
            if (j.dQ_a((short)el2.P).bk != -1) continue;
            this.var_java_util_Vector_b.removeElement(el2);
            this.var_short_n = el2.P;
        }
    }

    public final void a(el el2) {
        if (this.var_java_util_Vector_b == null) {
            this.var_java_util_Vector_b = new Vector();
        }
        this.var_java_util_Vector_b.addElement(el2);
    }

    public final void s() {
        if (((n)this).L != 2 && ((n)this).L != 13) {
            this.t();
            return;
        }
        int n2 = dk.e(this.H, ((dE)this).I - 18);
        if (n2 == -1) {
            return;
        }
        ((n)this).L = (byte)0;
        this.var_byte_o = (byte)0;
        if (dk.r[n2] == 90) {
            if (dk.q[n2] == 80) {
                dk.r[n2] = 92;
                return;
            }
            if (dk.q[n2] == 97) {
                dk.r[n2] = 54;
                return;
            }
            dk.r[n2] = 79;
            return;
        }
    }

    public final void e(int n2) {
        this.var_int_arr_b[0] = n2;
        this.var_java_lang_String_c = fd.a(this.var_int_arr_b[0]) + et.aU;
    }

    private boolean a(int n2, int n3) {
        if (this != GameMidlet.l) {
            return false;
        }
        if (((n)this).L != -1 && fd.var_av_a == null) {
            boolean bl2 = fd.var_dk_a.j(this.H + n2, ((dE)this).I + n3);
            if (bl2 && ((n)this).L == 1) {
                ((n)this).L = (byte)0;
            }
            return bl2;
        }
        return false;
    }

    private void k(int n2) {
        if (n2 > this.H) {
            ((n)this).N = (byte)0;
            return;
        }
        if (n2 < this.H) {
            ((n)this).N = n.M;
        }
    }

    public final void u() {
        if (((n)this).L == 0 || ((n)this).L == 1) {
            ((n)this).L = (byte)10;
            if (this.Q == -1) {
                this.Q = 0;
            }
            this.J = (byte)(-this.I);
        }
    }

    private void z() {
        this.T = 0;
        this.var_boolean_j = false;
        this.P = 0;
        if (this == GameMidlet.l) {
            dk.dY = -1;
            return;
        }
        this.var_h_b = null;
        this.var_short_arr_c = null;
        this.var_short_arr_d = null;
        this.var_short_arr_e = null;
        this.var_boolean_arr_arr_a = null;
    }

    public final void g(int n2) {
        this.var_int_arr_b[2] = n2;
    }

    public final void a(String string) {
        this.var_java_lang_String_a = string;
        this.var_java_lang_String_d = string.length() > 7 ? string.substring(0, 6) + ".." : string;
        this.l = (short)fd.f.a(string);
    }
}

