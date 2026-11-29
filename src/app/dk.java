package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class dk {
    private int ec;
    public static short aC;
    private dE c;
    private static int[] n;
    private int eb;
    private static int dW;
    private static int dX;
    public static int dn;
    private static t var_t_a;
    public static int ei;
    public static aT o;
    public static int dY;
    private static int dU;
    public static G F;
    public static Vector X;
    public static int ea;
    private int ed;
    public static short[] q;
    private static aT p;
    public static Image var_javax_microedition_lcdui_Image_u;
    public static int dV;
    public static Vector ac;
    public static int dR;
    private dZ var_dZ_a;
    public static short[] r;
    public static int C;
    public static Vector var_java_util_Vector_ae;
    private static int dS;
    private h[] h;
    public static Vector aa;
    private static byte aU;
    public static Image t;
    public static int dT;
    public static Vector ad;
    public static Vector ag;
    private dE var_dE_b;
    public static byte aT;
    public static short aB;
    private boolean ar;
    public static Vector af;
    public static int cO;
    public static byte[] var_byte_arr_u;
    private static int ee;
    public static int eg;
    public static h var_h_b;
    public static byte var_byte_ae;
    public static Vector Y;
    private static Vector ab;
    public static int ef;
    private static int[] m;
    public static dE var_dE_a;
    private static int dZ;
    public static Vector Z;
    public static int eh;

    public dk() {
        F = new G(et.cw, new ce(this));
        dS = v.g(3);
        C = 24;
        aL.i(et.bw);
        aL.a("den");
        var_javax_microedition_lcdui_Image_u = aL.a("s0");
        if (fd.var_boolean_bP) {
            p = fd.ii == 0 ? new aT(aL.a("focus"), 21 * g.D, 15 * g.D) : new aT(aL.a("focus"), 32 * g.D, 11 * g.D);
            var_h_b = new h();
        }
        aL.h();
    }

    static {
        dR = -1;
        byte[] byArray = new byte[26];
        byArray[0] = 1;
        byArray[1] = 1;
        byArray[2] = 1;
        byArray[3] = 1;
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 1;
        byArray[7] = 1;
        byArray[8] = 1;
        byArray[9] = 0;
        byArray[10] = 0;
        byArray[11] = 1;
        byArray[12] = 3;
        byArray[13] = 3;
        byArray[14] = 3;
        byArray[15] = 3;
        byArray[16] = 3;
        byArray[17] = 2;
        byArray[18] = -1;
        byArray[19] = -1;
        byArray[20] = -1;
        byArray[21] = 0;
        byArray[22] = 0;
        byArray[23] = 0;
        byArray[24] = 2;
        byArray[25] = 2;
        var_byte_arr_u = byArray;
        C = 24;
        var_byte_ae = (byte)0;
        aT = (byte)-1;
        X = new Vector();
        Y = new Vector();
        Z = new Vector();
        dS = 0;
        ab = new Vector();
        int[] nArray = new int[4];
        nArray[0] = 15853390;
        nArray[1] = 15006199;
        nArray[2] = 8183509;
        nArray[3] = 12254198;
        m = nArray;
        int[] nArray2 = new int[2];
        nArray2[0] = 6143735;
        nArray2[1] = 21;
        n = nArray2;
        dT = -1;
        dU = -1;
        dV = -1;
        var_t_a = new t();
        dY = -1;
        dZ = 3;
        ea = -1;
        dn = -1;
        ee = 0;
        ef = 0;
        eg = -1;
        eh = -1;
        ei = -1;
    }

    public final void cj() {
        if (app.eb.a() != fd.var_dF_e && fd.var_boolean_bP) {
            if (fd.var_av_a != null || fd.var_aF_a != null || fd.var_ds_a != null) {
                return;
            }
            if (fd.b(0, 0, fd.var_int_C, fd.aF)) {
                int n2 = fd.int_q();
                int n3 = fd.int_r();
                if (fd.aj) {
                    fd.aj = false;
                    dW = f.a().r;
                    dX = f.a().s;
                    this.ar = true;
                }
                if (this.ar) {
                    if (fd.bI && (v.h(n2) > 20 || v.h(n3) > 20)) {
                        f.a().t = dW + n2;
                        f.a().u = dX + n3;
                        f.a().a(f.a().t + fd.ib, f.a().u + fd.ic);
                        f.a().var_long_a = System.currentTimeMillis() / 100L;
                    }
                    if (fd.bJ) {
                        fd.bJ = false;
                        this.ar = false;
                        if (v.h(n2) < 10 && v.h(n3) < 10 && !dp.aE) {
                            dk.var_h_b.H = fd.hX + f.a().r;
                            dk.var_h_b.I = fd.hY + f.a().s;
                            if (dk.var_h_b.I < 0) {
                                dk.var_h_b.I = 0;
                            }
                            GameMidlet.l.var_h_b = var_h_b;
                            GameMidlet.l.A();
                        }
                    }
                }
            }
        }
    }

    private static void H(int n2, int n3) {
        if (dV == -1) {
            db db2 = new db(n2, dk.i(n3) + dk.int_a(n3, q), dk.j(n3) + C - 4, 0);
            X.addElement(db2);
        }
    }

    private void cn() {
        this.h = null;
        if (var_byte_ae != 1) {
            this.h = new h[4];
            for (int i2 = 0; i2 < this.h.length; ++i2) {
                int n2 = f.a().r + v.g(fd.var_int_C / 20 + 5) * 20;
                int n3 = -110 - v.g(3) * 10;
                this.h[i2] = new h(n2, n3);
            }
            v.I();
        }
    }

    public static dT dT_a(int n2) {
        for (int i2 = 0; i2 < Y.size(); ++i2) {
            dE dE2 = (dE)Y.elementAt(i2);
            if (dE2.bi != 4 || ((dT)dE2).f_j.ag != n2) continue;
            return (dT)dE2;
        }
        return null;
    }

    public static void d(i i2) {
        Y.removeElement(i2);
        dT dT2 = dk.dT_a(i2.ag);
        if (dT2 != null) {
            Y.removeElement(dT2);
        }
    }

    private static void ai(int n2) {
        Object object;
        int n3;
        for (n3 = 0; n3 < j.h.size(); ++n3) {
            object = (dn)j.h.elementAt(n3);
            if (((es)object).fc != n2) continue;
            _do do_ = j.do_a((int)((dn)object).aD);
            dk.a((dn)object, do_);
            X.addElement(new dn(((es)object).fc, ((dE)object).H * C, ((dE)object).I * C, ((dn)object).V, ((dn)object).aD));
        }
        if (j.i != null) {
            for (n3 = 0; n3 < j.i.size(); ++n3) {
                object = (dH)j.i.elementAt(n3);
                for (int i2 = 0; i2 < ((dH)object).at.size(); ++i2) {
                    h h2 = (h)((dH)object).at.elementAt(i2);
                    if (h2.J != n2) continue;
                    if (h2.I * aB + h2.H >= 0 && h2.I * aB + h2.H < r.length) {
                        dk.r[h2.I * dk.aB + h2.H] = 83;
                    }
                    dk.d(((dH)object).p, h2.H * C + C / 2, h2.I * C + C / 2);
                }
            }
        }
    }

    public static boolean f(int n2) {
        if (n2 >= -125 && n2 < 0) {
            return true;
        }
        if (n2 == 55 || n2 == 93 || n2 == 78 || n2 == 89 || n2 == 27 || n2 == 28 || n2 == 29 || n2 == 84 || n2 == 85 || n2 == 86 || n2 == 83 || n2 == 87 || n2 == 54 || n2 == 71 || n2 == 52 || n2 == 94 || n2 == 95 || n2 == 96 || n2 == 97 || n2 == 98 || n2 == 100 || n2 == 103 || n2 == 101 || n2 == 104 || n2 == 23) {
            return true;
        }
        return false;
    }

    private static void cl() {
        block5: {
            ab.removeAllElements();
            if (var_byte_ae == 0 || dS == 0 || aT != -1) break block5;
            if (dR != 9 && dR != 12) {
                int n2 = v.g(fd.var_int_C / 10);
                for (int i2 = 0; i2 < n2; ++i2) {
                    ab.addElement(new h(v.g(aB * C), -(38 + v.g(fd.ic)), v.g(4)));
                }
            } else {
                int n3 = v.g(fd.var_int_C / 10);
                for (int i3 = 0; i3 < n3; ++i3) {
                    ab.addElement(new h(v.g(aB * C), -(98 + v.g(fd.ic)), v.g(4)));
                }
            }
        }
    }

    private static void b(int n2, byte by2) {
        dk.r[n2] = by2;
        if (n2 / aB == 0) {
            dk.q[n2] = 43;
            return;
        }
        dk.q[n2] = 6;
    }

    public final void ah(int n2) {
        InputStream inputStream;
        Object object;
        Object object2;
        Object object3;
        if (en.a().o()) {
            fd.cfr_renamed_1 = 0;
            fd.eu();
        }
        if (fd.var_eB_b != null) {
            fd.var_eB_b = null;
        }
        fd.var_fd_b.eo();
        GameMidlet.l.T = 0;
        dV = -1;
        dk.F.k = et.cw;
        fd.aG.removeAllElements();
        GameMidlet.l.var_boolean_q = false;
        app.t.x = false;
        f.d = false;
        GameMidlet.l.b((byte)0);
        dk.co();
        dp.ai.removeAllElements();
        var_dE_a = null;
        dp.var_i_h = null;
        int n3 = Calendar.getInstance().get(11);
        var_byte_ae = n3 < 18 && n3 >= 6 ? (byte)0 : (byte)1;
        cO = n[var_byte_ae];
        n3 = n2 - 1;
        if (n3 != 107 && (n3 < 0 || n3 >= var_byte_arr_u.length || var_byte_arr_u[n3] == -1)) {
            dU = -1;
            t = null;
        } else if (n3 == 107 || dU != var_byte_arr_u[n3] || dT != var_byte_ae) {
            int n4 = n3 == 107 ? 0 : var_byte_arr_u[n3];
            dU = n4;
            aL.i(et.bt);
            object3 = aL.a(String.valueOf(n4) + var_byte_ae);
            object2 = aL.a(String.valueOf(var_byte_ae));
            t = Image.createImage((int)(96 * g.D), (int)(96 * g.D));
            object = t.getGraphics();
            Graphics g329 = (Graphics)object;
            dM.c(0, 0, 96 * g.D, 10 * g.D, n[var_byte_ae], g329);
            g329.drawImage((Image)object2, 0, 69 * g.D, 36);
            g329.drawImage((Image)object3, 0, 96 * g.D, 36);
            aL.h();
        }
        if (dT != var_byte_ae || o == null) {
            if (n3 == 19) {
                try {
                    dT = -1;
                    o = new aT(Image.createImage((String)(et.java_lang_String_d() + "/wedding.png")), C * g.D, C * g.D);
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            } else if (n3 != 107) {
                C = 24;
                dT = var_byte_ae;
                InputStream inputStream2 = v.java_io_InputStream_a(et.java_lang_String_d() + "/data/h" + var_byte_ae);
                object3 = v.java_io_InputStream_a(et.java_lang_String_d() + "/data/data");
                try {
                    object2 = new byte[inputStream2.available()];
                    inputStream2.read((byte[])object2);
                    object = new byte[((InputStream)object3).available()];
                    ((InputStream)object3).read((byte[])object);
                    o = new aT(v.a((byte[])object2, (byte[])object), C * g.D, C * g.D);
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            } else {
                try {
                    C = 12;
                    dT = -1;
                    o = new aT(Image.createImage((String)(et.java_lang_String_d() + "/tileDuaXe.png")), C * g.D, C * g.D);
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
        if ((inputStream = dk.java_io_InputStream_a(n2)) != null) {
            aC = (short)8;
            switch (n3) {
                case 9: {
                    aC = (short)8;
                    break;
                }
                case 10: {
                    aC = (short)9;
                }
                default: {
                    break;
                }
                case 17: {
                    aC = (short)6;
                    break;
                }
                case 18: {
                    aC = (short)10;
                    break;
                }
                case 19: {
                    aC = (short)13;
                    break;
                }
                case 20: 
                case 57: 
                case 58: 
                case 59: 
                case 62: 
                case 63: 
                case 64: 
                case 100: 
                case 101: 
                case 103: 
                case 104: 
                case 109: {
                    aC = (short)11;
                    break;
                }
                case 21: {
                    aC = (short)7;
                    break;
                }
                case 25: {
                    aC = (short)7;
                    break;
                }
                case 60: 
                case 61: 
                case 65: {
                    aC = (short)5;
                    break;
                }
                case 107: {
                    aC = (short)16;
                    break;
                }
                case 108: {
                    aC = (short)8;
                }
            }
        }
        this.a(inputStream, n2, true);
        dR = n3;
        System.out.println("index: " + dR);
        if (aT != -1 && dR < var_byte_arr_u.length && var_byte_arr_u[dR] != -1) {
            object3 = new e(aT, 0);
            fd.aG.addElement(object3);
        }
        this.cn();
        dk.cl();
        if (en.a().o() && GameMidlet.l.var_java_util_Vector_b != null) {
            dk.c(GameMidlet.l);
        }
        if (fd.cfr_renamed_1 == 0) {
            fd.cfr_renamed_1 = 1;
        }
        System.gc();
    }

    private static int j(int n2) {
        return n2 / aB * C;
    }

    public final void ck() {
        try {
            int n2;
            int n3;
            f.a().m();
            if ((fd.ii == 0 || fd.var_dF_e != dm.a()) && Y.size() > 0) {
                n3 = 0;
                while (true) {
                    if (n3 >= Y.size()) {
                        dk.a(Y);
                        break;
                    }
                    ((dE)Y.elementAt(n3)).void_b();
                    ++n3;
                }
            }
            if (Z.size() > 0) {
                dk.a(Z);
                for (n3 = 0; n3 < Z.size(); ++n3) {
                    ((dE)Z.elementAt(n3)).void_b();
                }
            }
            if (X.size() > 0) {
                for (n3 = 0; n3 < X.size(); ++n3) {
                    ((dE)X.elementAt(n3)).void_b();
                }
            }
            dk dk2 = this;
            if (this.h != null) {
                for (n2 = 0; n2 < dk2.h.length; ++n2) {
                    dk2.h[n2].H -= 1;
                    if (dk2.h[n2].H >= f.a().r - 100) continue;
                    dk2.h[n2].H = f.a().r + fd.var_int_C + 30 + v.g(10) * 50;
                    dk2.h[n2].I = -110 - v.g(6) * 10;
                }
            }
            if (!(fd.ia % 4 != 2 || aJ.var_boolean_I || dR == 24 && fd.ii != 0 || aJ.var_byte_L != -1 || aJ.X || app.ee.var_ee_a == fd.var_dF_e || dR == -1 || fd.var_dF_e == dm.var_dm_a || fd.var_ds_a != null)) {
                if (var_dE_a == null) {
                    for (n2 = 0; n2 < Y.size() && !dk.c(n2); ++n2) {
                    }
                } else if (v.h(dk.var_dE_a.H - GameMidlet.l.H) / C >= (dk.var_dE_a.bi == 7 ? dZ << 1 : dZ) || v.h(dk.var_dE_a.I - ((dE)GameMidlet.l).I) / C >= (dk.var_dE_a.bi == 7 ? dZ << 1 : dZ)) {
                    var_dE_a = null;
                    dp.var_i_h = null;
                }
            }
            if (app.t.x) {
                var_t_a.aE();
            }
            if (var_java_util_Vector_ae != null) {
                for (n2 = 0; n2 < var_java_util_Vector_ae.size(); ++n2) {
                    n n4;
                    aC aC2 = (aC)var_java_util_Vector_ae.elementAt(n2);
                    if (j.aB_a(aC2.V) == null) continue;
                    if (aC2.at == 0) {
                        n4 = dk.b(aC2.cl);
                        if (n4 == null) {
                            var_java_util_Vector_ae.removeElement(aC2);
                            continue;
                        }
                        aC2.Z = (short)n4.H;
                        aC2.aa = (short)((dE)n4).I;
                    }
                    if (aC2.ab == aC2.X) {
                        aC2.ab = (short)0;
                        n4 = new aD();
                        ((aD)n4).V = aC2.V;
                        ((aD)n4).cl = aC2.cl;
                        ((aD)n4).at = aC2.at;
                        switch (aC2.au) {
                            case 0: {
                                n4.H = aC2.Z;
                                ((dE)n4).I = aC2.aa;
                                break;
                            }
                            case 1: {
                                int n5 = v.g(aC2.Y);
                                int n6 = v.g(360);
                                int n7 = n5 * v.d(v.e(n6)) >> 10;
                                n5 = -(n5 * v.c(v.e(n6))) >> 10;
                                n4.H = aC2.Z;
                                ((dE)n4).I = aC2.aa;
                                ((aD)n4).ae = (short)n7;
                                ((aD)n4).af = (short)n5;
                                break;
                            }
                            case 2: {
                                n4.H = aC2.Z;
                                ((dE)n4).I = aC2.aa;
                                if (aC2.at == 0) {
                                    ((aD)n4).ae = aC2.h[aC2.ad];
                                    ((aD)n4).af = aC2.i[aC2.ad];
                                    break;
                                }
                                n4.H += aC2.h[aC2.ad];
                                ((dE)n4).I += aC2.i[aC2.ad];
                            }
                        }
                        aC2.ac = (short)(aC2.ac + 1);
                        aC2.ad = (short)(aC2.ad + 1);
                        if (aC2.h != null && aC2.ad >= aC2.h.length) {
                            aC2.ad = (short)0;
                        }
                        if (aC2.W != -1 && aC2.ac >= aC2.W) {
                            var_java_util_Vector_ae.removeElement(aC2);
                        }
                        switch (aC2.at) {
                            case 0: {
                                Y.addElement(n4);
                                Y = dk.a(Y);
                                break;
                            }
                            case 1: {
                                X.addElement(n4);
                                X = dk.a(X);
                                break;
                            }
                            case 2: {
                                if (ac == null) {
                                    ac = new Vector();
                                }
                                ac.addElement(n4);
                                break;
                            }
                            case 3: {
                                if (ad == null) {
                                    ad = new Vector();
                                }
                                ad.addElement(n4);
                            }
                        }
                    }
                    aC2.ab = (short)(aC2.ab + 1);
                }
            }
            if (ac != null) {
                for (n2 = 0; n2 < ac.size(); ++n2) {
                    ((aD)ac.elementAt(n2)).void_b();
                }
            }
            if (ad != null) {
                for (n2 = 0; n2 < ad.size(); ++n2) {
                    ((aD)ad.elementAt(n2)).void_b();
                }
            }
            if (p != null && dY != -1 && GameMidlet.l.T > 0) {
                dk.var_h_b.J += 1;
                if (dk.var_h_b.J >= 10) {
                    dk.var_h_b.J = 0;
                }
            }
            if ((ee += 1) >= 6) {
                ee = 0;
                return;
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void c(int n2, byte by2, int n3) {
        block3: {
            block4: {
                if (by2 != 0) break block3;
                if (n2 + 1 >= q.length || q[n2] != q[n2 + 1]) break block4;
                for (int i2 = n2; i2 < q.length; ++i2) {
                    if (q[i2] == q[i2 + 1]) continue;
                    dk.d(n3 != 1 ? et.br : "thoat", dk.i(n2) + (i2 - n2 + 1) * C / 2, dk.j(n2) + (dV == -1 ? C / 2 : C) + (n3 == 2 ? C / 2 : 0));
                    return;
                }
                break block3;
            }
            if (n2 + aB >= q.length || q[n2] != q[n2 + aB]) break block3;
            for (int i3 = n2; i3 < q.length; i3 += aB) {
                if (q[i3] == q[i3 + aB]) continue;
                dk.d(n3 != 1 ? et.br : "thoat", dk.i(n2) + 3, dk.j(n2) + ((i3 - n2) / aB + 1) * C / 2);
                return;
            }
        }
    }

    public static Vector a(Vector vector) {
        try {
            int n2 = vector.size();
            for (int i2 = 0; i2 < n2 - 1; ++i2) {
                dE dE2 = (dE)vector.elementAt(i2);
                for (int i3 = i2 + 1; i3 < n2; ++i3) {
                    dE dE3 = (dE)vector.elementAt(i3);
                    if (dE2.I <= dE3.I) continue;
                    vector.setElementAt(dE2, i3);
                    vector.setElementAt(dE3, i2);
                    dE2 = dE3;
                }
            }
        }
        catch (Exception exception) {}
        return vector;
    }

    public final void w(Graphics graphics) {
        fd.N(graphics);
        fd.N(graphics);
        graphics.translate(-f.a().r, -f.a().s);
        this.x(graphics);
    }

    public static _do do_a(int n2) {
        int n3 = af.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            _do do_ = (_do)af.elementAt(i2);
            if (do_.aE != n2) continue;
            return do_;
        }
        return null;
    }

    public static boolean e(int n2) {
        if (n2 >= -125 && n2 < 0) {
            return true;
        }
        if (n2 == 55 || n2 == 93 || n2 == 78 || n2 == 89 || n2 == 27 || n2 == 28 || n2 == 29 || n2 == 84 || n2 == 85 || n2 == 86 || n2 == 83 || n2 == 87 || n2 == 54 || n2 == 67 || n2 == 81 || n2 == 71 || n2 == 79 || n2 == 92 || n2 == 52 || n2 == 94 || n2 == 95 || n2 == 96 || n2 == 97 || n2 == 98 || n2 == 100 || n2 == 103 || n2 == 101 || n2 == 104 || n2 == 23) {
            return true;
        }
        return false;
    }

    private static void d(String string, int n2, int n3) {
        if (en.a().bq) {
            X.addElement(new ea(string, n2, n3));
        }
    }

    public static int d(int n2, int n3) {
        if (n2 >= 0 && n2 <= aB * C && n3 / C * aB + n2 / C >= 0 && n3 / C * aB + n2 / C < r.length) {
            return r[n3 / C * aB + n2 / C];
        }
        return -2;
    }

    private static int i(int n2) {
        return n2 % aB * C;
    }

    public static void b(i i2) {
        if (i2.var_short_n != -1) {
            dT dT2 = new dT(i2);
            Y.addElement(dT2);
        }
    }

    public static InputStream java_io_InputStream_a(int n2) {
        aL.var_aL_a = new aL("/a.clazz");
        String string = String.valueOf(n2);
        byte[] byArray = aL.var_aL_a.byte_arr_b(string);
        ByteArrayInputStream byteArrayInputStream = null;
        if (byArray != null) {
            try {
                byteArrayInputStream = new ByteArrayInputStream(byArray);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return byteArrayInputStream;
    }

    private static void co() {
        fd.aG.removeAllElements();
        X.removeAllElements();
        Y.removeAllElements();
        Z.removeAllElements();
        ac = null;
        ad = null;
        var_java_util_Vector_ae = null;
        System.gc();
    }

    public static void cm() {
        if (ag != null && af != null) {
            for (int i2 = 0; i2 < ag.size(); ++i2) {
                dn dn2 = (dn)ag.elementAt(i2);
                _do do_ = dk.do_a(dn2.aD);
                dk.a(dn2, do_);
                dn dn3 = new dn(dn2.fc, dn2.H * C, dn2.I * C, dn2.V, dn2.aD);
                new dn(dn2.fc, dn2.H * C, dn2.I * C, dn2.V, dn2.aD).aB = dn2.aB;
                X.addElement(dn3);
            }
            dk.a(X);
        }
    }

    public final boolean j(int n2, int n3) {
        int n4 = dk.d(n2, n3);
        if ((fd.var_eB_b == null || eB.j(n4)) && n4 != -2) {
            switch (n4) {
                case -1: {
                    dp.a().cM();
                    if (dR == 25) {
                        aJ.aJ_a();
                    }
                    if (t != null) {
                        var_t_a.f((byte)-1);
                        break;
                    }
                    dp.a().cE();
                    break;
                }
                case 0: 
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: 
                case 7: 
                case 8: 
                case 11: 
                case 13: 
                case 14: 
                case 15: 
                case 16: 
                case 18: {
                    dp.a().cM();
                    dP.a().N(n4, -1);
                    break;
                }
                case 9: {
                    this.cg();
                    break;
                }
                case 10: {
                    fd.ev();
                    dp.a().cM();
                    dT = -1;
                    dP.a().N(10, -1);
                    break;
                }
                case 12: {
                    this.cg();
                    break;
                }
                case 17: {
                    this.cg();
                    break;
                }
                case 19: {
                    fd.ev();
                    dp.a().cM();
                    dT = -1;
                    dP.a().N(19, -1);
                    break;
                }
                case 20: {
                    aY.a().i((short)0);
                    fd.ev();
                    break;
                }
                case 21: {
                    bb.bb_a().bS();
                    break;
                }
                default: {
                    if (n4 >= -125 && n4 < 0) {
                        fd.ev();
                        eg = n4;
                        aY.a().i((short)(n4 - -125));
                        break;
                    }
                    if (!((n)GameMidlet.l).r && n3 / C == 0 && n4 == 88) {
                        if (dp.aD) {
                            ((n)GameMidlet.l).r = true;
                        } else {
                            dP dP2 = dP.a();
                            if (!dp.aC) {
                                dp.aC = true;
                                dP2.o((byte)92);
                                dP2.cd();
                            }
                        }
                    }
                    return false;
                }
                case 23: {
                    aY.a().T(9);
                    fd.ev();
                    break;
                }
                case 24: {
                    if (aJ.D != null && aJ.co == GameMidlet.l.ag) {
                        aJ.aJ_a().a(aJ.co, aJ.D, aJ.J, aJ.ay, aJ.az, aJ.ah, aJ.cB);
                        break;
                    }
                    fd.ev();
                    aJ.aJ_a().c(GameMidlet.l.ag, true);
                    break;
                }
                case 25: {
                    aJ.aJ_a().bt();
                    break;
                }
                case 27: 
                case 56: {
                    if (dR == 18 || dR == 109 || dR == 108) break;
                    dp.a().cW();
                    break;
                }
                case 28: {
                    aJ.aJ_a().br();
                    break;
                }
                case 29: {
                    fd.ev();
                    dP.a().s(dp.T);
                    break;
                }
                case 52: {
                    aJ.aJ_a().bq();
                    break;
                }
                case 53: {
                    aJ.aJ_a();
                    aJ.bw();
                    break;
                }
                case 54: {
                    return aO.a().h(n2, n3);
                }
                case 55: {
                    fd.ev();
                    aY aY2 = aY.a();
                    aY2.o((byte)-23);
                    aY2.cd();
                    break;
                }
                case 57: {
                    dp.a().cM();
                    dp.a().q((byte)1);
                    break;
                }
                case 58: {
                    dp.a().q((byte)2);
                    break;
                }
                case 59: {
                    dp.a().q((byte)3);
                    break;
                }
                case 62: {
                    dp.a().cM();
                    dp.a().q((byte)6);
                    break;
                }
                case 63: {
                    dp.a().q((byte)7);
                    break;
                }
                case 64: {
                    dp.a().q((byte)8);
                    break;
                }
                case 68: 
                case 69: 
                case 70: {
                    dp.a();
                    dp.an(n4 - 67);
                    break;
                }
                case 71: {
                    fd.ev();
                    aY.a().m((byte)-1);
                    break;
                }
                case 78: {
                    dp.a().b(et.dD, 5);
                    break;
                }
                case 83: {
                    int n5 = n2 / C;
                    n4 = n3 / C;
                    n3 = n5;
                    dk dk2 = fd.var_dk_a;
                    if (j.i == null) break;
                    for (int i2 = 0; i2 < j.i.size(); ++i2) {
                        dH dH2 = (dH)j.i.elementAt(i2);
                        for (int i3 = 0; i3 < dH2.at.size(); ++i3) {
                            h h2 = (h)dH2.at.elementAt(i3);
                            if (h2.H != n3 || h2.I != n4 || dR + 1 != h2.J) continue;
                            Vector<G> vector = new Vector<G>();
                            vector.addElement(new G(et.aA, new bf(dk2, dH2)));
                            vector.addElement(new G(et.ae, new eS(dk2)));
                            fd.a(dH2.s, vector);
                            return true;
                        }
                    }
                    break;
                }
                case 84: {
                    aJ.aJ_a().b((byte)2, (byte)5);
                    break;
                }
                case 85: {
                    aJ.aJ_a().b((byte)3, (byte)5);
                    break;
                }
                case 86: {
                    n2 = dk.e(n2, n3);
                    n3 = dk.e(B.e.H, B.e.I);
                    aJ.aJ_a().b(2, n2 - n3, aJ.var_java_util_Vector_I);
                    break;
                }
                case 87: {
                    n2 = dk.e(n2, n3);
                    n3 = dk.e(app.F.f.H, app.F.f.I);
                    aJ.aJ_a().b(1, n2 - n3, aJ.H);
                    break;
                }
                case 89: {
                    int n6 = dR != 108 && dR != 109 ? (dR == 13 ? 2 : 3) : 1;
                    aY.a().X(n6);
                    fd.ev();
                    break;
                }
                case 93: {
                    dp.a().b(et.dD, 4);
                    break;
                }
                case 94: {
                    aY.a().X(4);
                    fd.ev();
                    break;
                }
                case 95: {
                    fd.ev();
                    aJ.cz = GameMidlet.l.H;
                    aJ.cA = ((dE)GameMidlet.l).I;
                    aK.a().y(0, 0);
                    break;
                }
                case 96: {
                    fd.ev();
                    aJ.cz = GameMidlet.l.H;
                    aJ.cA = ((dE)GameMidlet.l).I;
                    aK.a().z(0, 0);
                    break;
                }
                case 97: {
                    aJ.aJ_a().bu();
                    break;
                }
                case 98: {
                    aJ.aJ_a().bv();
                    break;
                }
                case 100: {
                    dp.a();
                    dp.ap(5);
                    break;
                }
                case 101: {
                    dp.a();
                    dp.ap(6);
                    break;
                }
                case 103: {
                    dp.a();
                    dp.ap(3);
                    break;
                }
                case 104: {
                    dp.a();
                    dp.ap(4);
                    break;
                }
                case 107: {
                    fd.ev();
                    dp.ew = dR;
                    aY.a().T(12);
                    break;
                }
                case 108: 
                case 109: {
                    ea = GameMidlet.l.H;
                    dn = ((dE)GameMidlet.l).I;
                    fd.ev();
                    dp.bc = (byte)1;
                    dp.bb = (byte)0;
                    aY.a().i((short)4);
                    break;
                }
                case 110: {
                    fd.ev();
                    l.a().q(GameMidlet.l.ag);
                    break;
                }
                case 111: {
                    fd.ev();
                    aY aY3 = aY.a();
                    aY3.o((byte)-105);
                    aY3.cd();
                    break;
                }
                case 112: {
                    if (((n)GameMidlet.l).L == 14) break;
                    bb.bb_a().aC = ((dE)GameMidlet.l).I;
                    bb.bb_a().bp = (n2 = n2 / C * C + C / 2 + 1) < GameMidlet.l.H ? n2 + C : n2 - C;
                    GameMidlet.l.i(n2, n3 / C * C + 5);
                    dp.a();
                    dp.a(GameMidlet.l.H, ((dE)GameMidlet.l).I, ((n)GameMidlet.l).N, GameMidlet.l.var_short_r);
                    GameMidlet.l.a((byte)14);
                    l.a().l(14);
                }
            }
            return true;
        }
        return false;
    }

    public static void a(dE dE2) {
        if (var_dE_a == dE2) {
            var_dE_a = null;
        }
        Y.removeElement(dE2);
    }

    private static void void_a(int n2, short[] sArray) {
        if (n2 % aB == 0) {
            sArray[n2] = sArray[n2 + 1];
            return;
        }
        sArray[n2] = sArray[n2 - 1];
    }

    public static void v(Graphics graphics) {
        if (ad != null) {
            for (int i2 = 0; i2 < ad.size(); ++i2) {
                ((aD)ad.elementAt(i2)).paint(graphics);
            }
        }
    }

    public static void g(int n2, int n3, int n4) {
        if (dV == -1) {
            es es2 = n2 > 0 ? new db(n2, n3, n4, 0) : new es(n2, n3, n4, 0);
            X.addElement(es2);
        }
    }

    public static void I() {
        if (var_dE_a != null) {
            int n2;
            int n3 = 0;
            int n4 = Y.size();
            for (n2 = 0; n2 < n4; ++n2) {
                dE dE2 = (dE)Y.elementAt(n2);
                if (dE2.bi == 4 || dE2 != var_dE_a) continue;
                n3 = n2;
                break;
            }
            var_dE_a = null;
            for (n2 = n3 + 1; n2 < n4 && !dk.c(n2); ++n2) {
            }
            if (var_dE_a == null) {
                for (n2 = 0; n2 <= n3 && !dk.c(n2); ++n2) {
                }
            }
        }
    }

    public final void a(byte by2, byte[] byArray) {
        dV = by2;
        o = new aT(v.javax_microedition_lcdui_Image_a(byArray), C * g.D, g.D * C);
        this.cp();
        fd.cfr_renamed_1 = 0;
    }

    private void cg() {
        fd.a(et.aQ, new bF(this));
    }

    private static h h_a(int n2) {
        block6: {
            block5: {
                if (n2 + 1 >= r.length || r[n2] != r[n2 + 1]) break block5;
                for (int i2 = n2; i2 < r.length; ++i2) {
                    if (r[i2] == r[i2 + 1]) continue;
                    int n3 = C;
                    if (n2 / aB == aC - 1) {
                        n3 = -C;
                    }
                    return new h(dk.i(n2) + (i2 - n2 + 1) * C / 2, dk.j(n2) + C / 2 + n3);
                }
                break block6;
            }
            if (n2 + aB >= r.length || r[n2] != r[n2 + aB]) break block6;
            for (int i3 = n2; i3 < r.length; i3 += aB) {
                if (r[i3] == r[i3 + aB]) continue;
                int n4 = -C;
                if (n2 % aB == 0) {
                    n4 = C;
                }
                return new h(dk.i(n2) + C / 2 + n4, dk.j(n2) + ((i3 - n2) / aB + 1) * C / 2);
            }
        }
        return null;
    }

    public final void y(Graphics graphics) {
        Graphics graphics2 = graphics;
        dk dk2 = this;
        this.eb = 0;
        this.ec = 0;
        this.ed = 0;
        while (dk2.eb < Y.size() || dk2.ec < X.size() || dk2.ed < Z.size()) {
            dk dk3 = dk2;
            dk2.var_dZ_a = null;
            dk3.c = null;
            dk3.var_dE_b = null;
            if (dk2.eb < Y.size()) {
                dk2.var_dE_b = (dE)Y.elementAt(dk2.eb);
            }
            if (dk2.ec < X.size()) {
                dk2.c = (dE)X.elementAt(dk2.ec);
            }
            if (dk2.ed < Z.size()) {
                dk2.var_dZ_a = (dZ)Z.elementAt(dk2.ed);
            }
            if (!(dk2.var_dE_b == null || dk2.c != null && dk2.var_dE_b.I >= dk2.c.I || dk2.var_dZ_a != null && dk2.var_dE_b.I >= dk2.var_dZ_a.I)) {
                dk2.var_dE_b.paint(graphics2);
                dk2.eb += 1;
                continue;
            }
            if (dk2.c != null && (dk2.var_dZ_a == null || dk2.c.I < dk2.var_dZ_a.I)) {
                dk2.c.paint(graphics2);
                dk2.ec += 1;
                continue;
            }
            if (dk2.var_dZ_a == null) continue;
            ((dE)dk2.var_dZ_a).paint(graphics2);
            dk2.ed += 1;
        }
        if (fd.ii == 0 && var_dE_a != null) {
            graphics.drawImage(dp.var_javax_microedition_lcdui_Image_v, dk.var_dE_a.H * g.D, (dk.var_dE_a.I - (dk.var_dE_a.bi == 7 ? 10 : dk.var_dE_a.aG)) * g.D - ee / 2, 3);
        }
        if (app.t.x) {
            var_t_a.g(graphics);
        }
    }

    public final void x(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        Graphics graphics2 = graphics;
        dk dk2 = this;
        if (t == null) {
            graphics.setColor(1);
            graphics.fillRect(f.a().r, f.a().s, fd.var_int_C, fd.aF);
        } else {
            h h2;
            graphics.setColor(cO);
            graphics.fillRect(f.a().r, f.a().s, fd.var_int_C, fd.aF);
            int n7 = f.a().r * 30 / 210;
            n6 = (f.a().r - n7) / (96 * g.D);
            n5 = -(94 - C + C / 2) * g.D;
            if (dR == 107) {
                n5 += 41 * g.D;
            }
            for (n4 = n6; n4 <= n6 + fd.var_int_C / (96 * g.D) + 1; ++n4) {
                graphics2.drawImage(t, n7 + n4 * 96 * g.D, n5, 0);
            }
            if (aa != null) {
                for (n4 = 0; n4 < aa.size(); ++n4) {
                    h2 = (h)aa.elementAt(n4);
                    n3 = f.a().r * (30 + h2.e * 3) / 210;
                    j.b(graphics2, h2.J, h2.H + n3, h2.I, 33);
                }
            }
            if ((n4 = ab.size()) > 0) {
                for (n2 = 0; n2 < n4; ++n2) {
                    h2 = (h)ab.elementAt(n2);
                    graphics2.setColor(m[h2.J]);
                    graphics2.fillRect(h2.H + n7, h2.I, 1, 1);
                }
            }
            if (this.h != null) {
                for (n2 = 0; n2 < dk2.h.length; ++n2) {
                    graphics2.drawImage(dx.f_g[0], dk2.h[n2].H, dk2.h[n2].I, 0);
                }
            }
            if (fd.aG.size() > 0) {
                for (n2 = 0; n2 < fd.aG.size(); ++n2) {
                    fd.aG.elementAt(n2);
                }
            }
            if (ac != null) {
                for (n2 = 0; n2 < ac.size(); ++n2) {
                    ((aD)ac.elementAt(n2)).paint(graphics2);
                }
            }
            if (fd.var_int_C > aB * C) {
                graphics2.setColor(0);
                graphics2.fillRect(f.a().r, f.a().s, -f.a().r, fd.aF);
                graphics2.fillRect(aB * C * g.D, f.a().s, -f.a().r, fd.aF);
            }
        }
        Graphics graphics3 = graphics;
        n6 = (f.a().r + fd.var_int_C) / C + 1;
        if (n6 > aB) {
            n6 = aB;
        }
        if ((n5 = (f.a().s + fd.aF) / C + 1) > aC) {
            n5 = aC;
        }
        if ((n4 = f.a().r / (C * g.D)) < 0) {
            n4 = 0;
        }
        for (n2 = 0; n2 < n5; ++n2) {
            for (n3 = n4; n3 < n6; ++n3) {
                short s2 = q[n2 * aB + n3];
                if (s2 == -1) continue;
                int n8 = s2 / dk.o.cY;
                o.b(n8, s2 % dk.o.cY, n3 * C * g.D, n2 * C * g.D, graphics3);
            }
        }
        if (p != null && dY != -1 && GameMidlet.l.T > 0) {
            p.a(dk.var_h_b.J / 2, dk.var_h_b.H, dk.var_h_b.I, dY, 3, graphics);
        }
    }

    public static void p(byte by2) {
        for (int i2 = 0; i2 < fd.aG.size(); ++i2) {
            ((aA)fd.aG.elementAt((int)i2)).V = true;
        }
        if (by2 != -1) {
            e e2 = new e(by2, 0);
            fd.aG.addElement(e2);
        }
        aT = by2;
    }

    private static void b(int n2, byte by2, int n3) {
        dk.r[n2] = by2;
        dk.q[n2] = (short)n3;
    }

    public static boolean d(int n2) {
        if (n2 >= -125 && n2 < 0) {
            return true;
        }
        if (n2 == -1 || n2 == 108 || n2 == 109 || n2 == 57 || n2 == 62 || n2 == 0 || n2 == 1 || n2 == 2 || n2 == 3 || n2 == 4 || n2 == 5 || n2 == 6 || n2 == 7 || n2 == 8 || n2 == 12 || n2 == 11 || n2 == 14 || n2 == 15 || n2 == 16 || n2 == 13 || n2 == 25 || n2 == 24 || n2 == 52 || n2 == 53 || n2 == 9 || n2 == 58 || n2 == 63 || n2 == 59 || n2 == 64 || n2 == 56 || n2 == 21 || n2 == 68 || n2 == 69 || n2 == 70 || n2 == 17 || n2 == 18 || n2 == 51 || n2 == 71 || n2 == 95 || n2 == 96 || n2 == 107 || n2 == 10 || n2 == 19) {
            return true;
        }
        return false;
    }

    private static boolean c(int n2) {
        dE dE2 = (dE)Y.elementAt(n2);
        if (dE2.bi != 4 && dE2 != GameMidlet.l && dE2.bi != 6 && Math.abs(dE2.H - GameMidlet.l.H) / C < (dE2.bi == 7 ? dZ << 1 : dZ) && Math.abs(dE2.I - ((dE)GameMidlet.l).I) / C < (dE2.bi == 7 ? dZ << 1 : dZ)) {
            if (dE2.bi != 0 || !((i)dE2).var_boolean_q) {
                var_dE_a = dE2;
            }
            if (dE2.bi == 0 && !((i)dE2).var_boolean_q) {
                dp.var_i_h = (i)Y.elementAt(n2);
            }
            return true;
        }
        return false;
    }

    public static void a(byte by2, byte by3, int n2, int n3) {
        eh = n2;
        ei = n3;
        dV = -1;
        fd.ev();
        if (GameMidlet.im != 9) {
            aY.a().T(9);
        }
        dP.a().N(by2, by3);
    }

    public static int e(int n2, int n3) {
        if (n2 >= 0 && n2 <= aB * C && n3 / C * aB + n2 / C < r.length) {
            return n3 / C * aB + n2 / C;
        }
        return -1;
    }

    public static void a(int n2, int n3, byte by2) {
        dk.r[n3 * dk.aB + n2] = 51;
    }

    public static i b(int n2) {
        for (int i2 = 0; i2 < Y.size(); ++i2) {
            dE dE2 = (dE)Y.elementAt(i2);
            if (dE2.bi != 0 || ((n)dE2).ag != n2) continue;
            return (i)dE2;
        }
        return null;
    }

    public final void a(InputStream inputStream, int n2, boolean bl2) {
        int n3;
        int n4;
        block163: {
            n4 = 0;
            byte by2 = 0;
            byte by3 = 0;
            byte by4 = 0;
            byte by5 = 0;
            byte by6 = 0;
            byte by7 = 0;
            byte by8 = 0;
            int n5 = 0;
            int n6 = 0;
            int n7 = 0;
            byte by9 = 0;
            byte by10 = 0;
            byte by11 = 0;
            int n8 = 0;
            int n9 = 0;
            int n10 = 0;
            int n11 = 0;
            int n12 = 0;
            int n13 = 0;
            int n14 = 0;
            byte by12 = 0;
            byte by13 = 0;
            byte by14 = 0;
            int n15 = 0;
            byte by15 = 0;
            int n16 = 0;
            int n17 = 0;
            int n18 = 0;
            int n19 = 0;
            byte by16 = 0;
            int n20 = 0;
            byte by17 = 0;
            byte by18 = 0;
            int n21 = 0;
            int n22 = 0;
            int n23 = 0;
            int n24 = 0;
            int n25 = 0;
            int n26 = 0;
            aU = (byte)0;
            byte[] byArray = new byte[13];
            try {
                i i2;
                int n27;
                if (inputStream != null) {
                    aB = (short)(inputStream.available() / aC);
                    q = new short[aC * aB];
                }
                if (bl2) {
                    r = new short[aC * aB];
                }
                for (n27 = 0; n27 < aC * aB; ++n27) {
                    if (inputStream == null) continue;
                    dk.q[n27] = (short)inputStream.read();
                    if (q[n27] != 255) continue;
                    dk.q[n27] = -1;
                }
                if (n2 - 1 == 19) {
                    byte by19;
                    int n28;
                    int n29;
                    i i3;
                    i i4;
                    Object object;
                    dp.var_java_util_Vector_al = new Vector();
                    for (n27 = 0; n27 < q.length; ++n27) {
                        dk.r[n27] = (short)(q[n27] < 32 ? 80 : 88);
                        if (q[n27] == 65) {
                            dk.r[n27] = 10;
                            dk.q[n27] = 1;
                            if (n27 == 1) {
                                int n30;
                                int n31;
                                dk.q[n27] = 16;
                                object = GameMidlet.l;
                                i4 = GameMidlet.l;
                                i4.ai = n31 = dk.i(n27) + C;
                                ((dE)object).H = n31;
                                i i5 = GameMidlet.l;
                                i3 = GameMidlet.l;
                                i3.aj = n30 = dk.j(n27) + 12;
                                ((dE)i5).I = n30;
                                dk.d(et.br, dk.i(n27) + C / 2, dk.j(n27) + 12);
                            }
                            n27 = (byte)(n27 + 1);
                            continue;
                        }
                        if (q[n27] != 27) continue;
                        object = new h();
                        ((h)object).H = dk.i(n27);
                        ((h)object).I = dk.j(n27);
                        ((h)object).f = (short)((5 - dp.var_java_util_Vector_al.size() % 6 << 1) + dp.var_java_util_Vector_al.size() / 6);
                        dp.var_java_util_Vector_al.addElement(object);
                    }
                    i iObj1 = new i();
                    i4 = new i();
                    i i6 = iObj1;
                    i6.ai = n29 = 26 * C;
                    i4.H = n29;
                    i3 = iObj1;
                    i2 = iObj1;
                    i2.aj = n28 = 8 * C + C / 2;
                    ((dE)i3).I = n28;
                    ((n)iObj1).var_java_lang_String_a = "chu hon";
                    ((n)iObj1).ag = -100;
                    iObj1.a(new el((short)2480));
                    iObj1.var_byte_t = by19 = app.n.M;
                    ((n)iObj1).N = by19;
                    Y.addElement(iObj1);
                    break block163;
                }
                if (n2 - 1 == 107) {
                    for (n27 = 0; n27 < aC * aB; ++n27) {
                        i dE2;
                        if (q[n27] == 61 && v.g(2) == 1) {
                            int n32;
                            int n33;
                            dE2 = new i();
                            i i7 = (i)app.ee.a().aw.elementAt(v.g(app.ee.a().aw.size()));
                            dE2.var_java_util_Vector_b = i7.var_java_util_Vector_b;
                            i dE3 = dE2;
                            i dE4 = dE2;
                            dE4.ai = n33 = dk.i(n27) + 12;
                            dE3.H = n33;
                            i2 = dE2;
                            i dE5 = dE2;
                            dE5.aj = n32 = dk.j(n27) + 12;
                            ((dE)i2).I = n32;
                            ((n)dE2).L = (byte)2;
                            dE2.bi = (byte)9;
                            Y.addElement(dE2);
                        }
                        if (q[n27] == 59) {
                            db db2 = new db(1084, dk.i(n27) + C, dk.j(n27), 0);
                            X.addElement(db2);
                            continue;
                        }
                        if (q[n27] != 60) continue;
                        db db3 = new db(1085, dk.i(n27) + C, dk.j(n27), 0);
                        X.addElement(db3);
                    }
                    break block163;
                }
                block77: for (n27 = 0; n27 < aC * aB; ++n27) {
                    block166: {
                        block164: {
                            block165: {
                                if (q[n27] == -4) break block164;
                                if (q[n27] != -5) break block165;
                                dk.r[n27] = 88;
                                break block166;
                            }
                            if (q[n27] == -3 || q[n27] == -6) break block166;
                            short s2 = (short)(q[n27] >= 120 && q[n27] <= 123 ? 80 : (short)(dk.r[n27] = (short)(q[n27] >= 114 && q[n27] <= 119 ? 80 : (q[n27] == 67 || q[n27] == 85 ? 92 : (q[n27] >= 20 && q[n27] <= 23 ? 79 : (q[n27] < 7 ? 80 : 88))))));
                            if (q[n27] >= 44 && q[n27] <= 55) {
                                dk.r[n27] = 80;
                            }
                            if (q[n27] == 62 && n2 - 1 != 62 && n2 - 1 != 101 && n2 - 1 != 104 && n2 - 1 != 103 && n2 - 1 != 100 && n2 - 1 != 101) {
                                dk.r[n27] = 56;
                            }
                            if (q[n27] != 111 && q[n27] != 112) break block166;
                        }
                        dk.r[n27] = 80;
                    }
                    if (inputStream == null && GameMidlet.im == 11) continue;
                    switch (q[n27]) {
                        case -1: {
                            dk.r[n27] = 88;
                            continue block77;
                        }
                        case 24: 
                        case 25: 
                        case 26: {
                            if (!bl2) continue block77;
                            dk.g(845, dk.i(n27) + 11, dk.j(n27));
                            continue block77;
                        }
                        case 27: {
                            if (!bl2) continue block77;
                            dk.g(844, dk.i(n27) + 11, dk.j(n27) + 1);
                            continue block77;
                        }
                        case 28: {
                            if (!bl2) continue block77;
                            if (!en.a().o()) {
                                dk.q[n27] = 4;
                                continue block77;
                            }
                            dk.g(0, dk.i(n27) + C / 2, dk.j(n27) + C - 2);
                            continue block77;
                        }
                        case 127: {
                            if (by16 == 0) {
                                dk.g(830, dk.i(n27) + 36, dk.j(n27) + C - 2);
                                byte by20 = by16;
                                by16 = (byte)(by20 + 1);
                                dk.c(n27, by20, 2);
                            }
                            dk.b(n27, (byte)108, 96);
                            continue block77;
                        }
                        case 128: {
                            if (n4 == 0) {
                                dk.H(828, n27);
                                byte by21 = (byte)n4;
                                n4 = (byte)(by21 + 1);
                                dk.c(n27, by21, 2);
                            }
                            dk.b(n27, (byte)55, 5);
                            q[n27] = q[n27 + aB];
                            continue block77;
                        }
                        case 129: 
                        case 160: {
                            if (by2 == 0) {
                                if (n2 - 1 == 17) {
                                    dk.H(836, n27);
                                } else {
                                    dk.H(829, n27);
                                }
                                byte by22 = by2;
                                by2 = (byte)(by22 + 1);
                                dk.c(n27, by22, 2);
                            }
                            dk.b(n27, (byte)(q[n27] == 129 ? 57 : 62), 96);
                            continue block77;
                        }
                        case 130: 
                        case 131: 
                        case 132: 
                        case 133: 
                        case 134: 
                        case 135: 
                        case 136: 
                        case 137: 
                        case 138: {
                            int n34;
                            int n35 = n34 = q[n27] - 130;
                            byte by23 = byArray[n34];
                            byArray[n34] = (byte)(by23 + 1);
                            dk.c(n27, by23, 0);
                            dk.b(n27, (byte)n35);
                            continue block77;
                        }
                        case 153: {
                            if (by15 == 0) {
                                byte by24 = by15;
                                by15 = (byte)(by24 + 1);
                                dk.c(n27, by24, 0);
                            }
                            dk.b(n27, (byte)11);
                            continue block77;
                        }
                        case 139: {
                            dk.r[n27] = -1;
                            byte by25 = by14;
                            by14 = (byte)(by25 + 1);
                            dk.c(n27, by25, 0);
                            if (dR == -1 && n2 != 21 && t != null) {
                                app.t.c = new h(dk.i(n27) + C / 2, dk.j(n27) - C / 2);
                                var_t_a.f((byte)1);
                            }
                            dk.void_a(n27, q);
                            continue block77;
                        }
                        case 140: {
                            byte by26 = by13;
                            by13 = (byte)(by26 + 1);
                            dk.c(n27, by26, 0);
                            dk.b(n27, (byte)25, 55);
                            by13 = (byte)(by13 + 1);
                            continue block77;
                        }
                        case 141: {
                            if (by4 == 0) {
                                dk.H(840, n27);
                                byte by27 = by4;
                                by4 = (byte)(by27 + 1);
                                dk.c(n27, by27, 0);
                            }
                            dk.b(n27, (byte)24, 5);
                            q[n27] = q[n27 + aB];
                            continue block77;
                        }
                        case 142: {
                            dk.b(n27, (byte)80, 7);
                            aJ.aJ_a().c[n7] = new h(n27 % aB, n27 / aB, 0);
                            n7 = (byte)(n7 + 1);
                            continue block77;
                        }
                        case 143: {
                            if (by3 == 0) {
                                dk.H(831, n27);
                                byte by28 = by3;
                                by3 = (byte)(by28 + 1);
                                dk.c(n27, by28, 2);
                            }
                            dk.b(n27, (byte)52, 51);
                            q[n27] = q[n27 + aB];
                            continue block77;
                        }
                        case 144: {
                            if (by5 == 0) {
                                dk.H(841, n27);
                                byte by29 = by5;
                                by5 = (byte)(by29 + 1);
                                dk.c(n27, by29, 2);
                            }
                            dk.b(n27, (byte)53, 5);
                            continue block77;
                        }
                        case 145: {
                            byte by30 = aU;
                            aU = (byte)(by30 + 1);
                            dk.c(n27, by30, 0);
                            if (n2 - 1 == 109 || n2 - 1 == 57 && dR == 17) {
                                dk.b(n27, (byte)17, -1);
                                continue block77;
                            }
                            if (dR == 23) {
                                dk.b(n27, (byte)23, -1);
                                continue block77;
                            }
                            dk.b(n27, (byte)9, -1);
                            if (n2 - 1 != 100) continue block77;
                            dk.q[n27] = 47;
                            continue block77;
                        }
                        case 147: 
                        case 161: {
                            if (by6 == 0) {
                                dk.H(832, n27);
                                byte by31 = by6;
                                by6 = (byte)(by31 + 1);
                                dk.c(n27, by31, 2);
                            }
                            dk.b(n27, (byte)(q[n27] == 147 ? 58 : 63), 96);
                            continue block77;
                        }
                        case 148: 
                        case 162: {
                            if (by7 == 0) {
                                if (n2 == 18) {
                                    dk.g(836, dk.i(n27) + 24, dk.j(n27) + C - 2);
                                } else {
                                    dk.g(833, dk.i(n27) + 48, dk.j(n27) + C - 2);
                                }
                                byte by32 = by7;
                                by7 = (byte)(by32 + 1);
                                dk.c(n27, by32, 2);
                            }
                            dk.b(n27, (byte)(q[n27] == 148 ? 59 : 64), 96);
                            continue block77;
                        }
                        case 149: {
                            if (by8 == 0) {
                                dk.H(834, n27);
                                if (GameMidlet.l.ag == aJ.co) {
                                    dk.c(n27, by8, 2);
                                }
                                by8 = (byte)(by8 + 1);
                            }
                            dk.b(n27, (byte)28, 4);
                            continue block77;
                        }
                        case 150: {
                            if (n19 == 0) {
                                dk.H(842, n27);
                            }
                            dk.b(n27, (byte)93, 0);
                            if (n2 == 26) {
                                dk.q[n27] = 4;
                            }
                            n19 = (byte)(n19 + 1);
                            continue block77;
                        }
                        case 151: {
                            if (n20 == 0) {
                                dk.H(843, n27);
                            }
                            dk.b(n27, (byte)78, 0);
                            n20 = (byte)(n20 + 1);
                            continue block77;
                        }
                        case 152: {
                            if (n5 == 0) {
                                dk.H(835, n27);
                            }
                            dk.b(n27, (byte)81, n2 - 1 == 25 ? 55 : 0);
                            n5 = (byte)(n5 + 1);
                            continue block77;
                        }
                        case 155: {
                            dk.b(n27, (byte)80, 55);
                            if (B.aa <= 0) continue block77;
                            dk.b(n27, (byte)84, 112);
                            dk.g(-5, dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            B.d = new h(dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            continue block77;
                        }
                        case 156: {
                            dk.b(n27, (byte)80, 5);
                            if (ay.ao <= 0) continue block77;
                            dk.b(n27, (byte)85, 5);
                            dk.g(-6, dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            ay.h = new h(dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            continue block77;
                        }
                        case 157: {
                            dk.b(n27, (byte)80, 111);
                            B.e = new h(dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            continue block77;
                        }
                        case 158: {
                            dk.b(n27, (byte)80, 5);
                            if (app.F.bn <= 0) continue block77;
                            app.F.f = new h(dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            continue block77;
                        }
                        case 159: {
                            int n36 = 4;
                            if (n2 - 1 == 25) {
                                n36 = 5;
                            } else if (n2 - 1 == 108 || n2 - 1 == 109) {
                                n36 = 47;
                            } else if (n2 - 1 == 13) {
                                n36 = 0;
                            }
                            dk.b(n27, (byte)89, n36);
                            dk.H(848, n27);
                            continue block77;
                        }
                        case 163: {
                            byte by33 = aU;
                            aU = (byte)(by33 + 1);
                            dk.c(n27, by33, 0);
                            dk.b(n27, (byte)12, -1);
                            continue block77;
                        }
                        case 164: {
                            dk.c(n27, byArray[9], 0);
                            int n37 = 9;
                            byArray[n37] = (byte)(byArray[n37] + 1);
                            dk.b(n27, (byte)13, 6);
                            continue block77;
                        }
                        case 165: {
                            dk.c(n27, byArray[10], 0);
                            dk.b(n27, (byte)14, 0);
                            int n38 = 10;
                            byArray[n38] = (byte)(byArray[n38] + 1);
                            continue block77;
                        }
                        case 166: {
                            dk.c(n27, byArray[11], 0);
                            dk.b(n27, (byte)15, 0);
                            int n39 = 11;
                            byArray[n39] = (byte)(byArray[n39] + 1);
                            continue block77;
                        }
                        case 167: {
                            dk.c(n27, byArray[12], 0);
                            int n40 = 12;
                            byArray[n40] = (byte)(byArray[n40] + 1);
                            dk.b(n27, (byte)16, 43);
                            continue block77;
                        }
                        case 172: {
                            dk.b(n27, (byte)88, 96);
                            if (n16 % 3 == 0) {
                                dk.g(836, dk.i(n27) + 37, dk.j(n27) + C);
                            }
                            n16 = (byte)(n16 + 1);
                            continue block77;
                        }
                        case 173: {
                            dk.b(n27, (byte)88, 96);
                            if (n17 % 4 == 0) {
                                dk.g(837, dk.i(n27) + 48, dk.j(n27) + C);
                            }
                            n17 = (byte)(n17 + 1);
                            continue block77;
                        }
                        case 174: {
                            dk.b(n27, (byte)88, 96);
                            if (n18 % 4 == 0) {
                                dk.g(838, dk.i(n27) + 48, dk.j(n27) + C);
                            }
                            n18 = (byte)(n18 + 1);
                            continue block77;
                        }
                        case 175: {
                            byte by34 = by9;
                            by9 = (byte)(by34 + 1);
                            dk.c(n27, by34, 0);
                            dk.b(n27, (byte)68, 96);
                            continue block77;
                        }
                        case 176: {
                            byte by35 = by10;
                            by10 = (byte)(by35 + 1);
                            dk.c(n27, by35, 0);
                            dk.b(n27, (byte)69, 96);
                            continue block77;
                        }
                        case 177: {
                            byte by36 = by11;
                            by11 = (byte)(by36 + 1);
                            dk.c(n27, by36, 0);
                            dk.b(n27, (byte)70, 96);
                            continue block77;
                        }
                        case 178: {
                            if (by16 == 0) {
                                dk.g(830, dk.i(n27) + C, dk.j(n27) + C - 2);
                                byte by37 = by16;
                                by16 = (byte)(by37 + 1);
                                dk.c(n27, by37, 2);
                            }
                            dk.b(n27, (byte)109, 96);
                            continue block77;
                        }
                        case 179: {
                            if (by11 == 0) {
                                byte by38 = by11;
                                by11 = (byte)(by38 + 1);
                                dk.c(n27, by38, 2);
                                dk.H(837, n27);
                            }
                            dk.b(n27, (byte)18, 96);
                            continue block77;
                        }
                        case 180: {
                            byte by39 = by11;
                            by11 = (byte)(by39 + 1);
                            dk.c(n27, by39, 0);
                            dk.b(n27, (byte)17, 77);
                            if (n2 - 1 != 101) continue block77;
                            dk.q[n27] = 0;
                            continue block77;
                        }
                        case 181: {
                            if (n2 - 1 == 101 || n2 - 1 == 104 || n2 - 1 == 103 || n2 - 1 == 100 || n2 - 1 == 101) continue block77;
                            if (by17 == 0) {
                                dk.d(et.br, dk.i(n27) + C / 2, dk.j(n27) + C / 2);
                            }
                            by17 = (byte)(by17 + 1);
                            dk.b(n27, (byte)56, 46);
                            continue block77;
                        }
                        case 182: {
                            aJ.var_h_k = new h(dk.i(n27), dk.j(n27));
                            dk.b(n27, (byte)80, 39);
                            continue block77;
                        }
                        case 183: {
                            aJ.var_h_l = new h(dk.i(n27) + 24, dk.j(n27) + 24);
                            dk.b(n27, (byte)88, 13);
                            continue block77;
                        }
                        case 184: {
                            continue block77;
                        }
                        case 185: {
                            if (by18 == 1 && n2 == 18) {
                                dk.g(975, dk.i(n27) + 24, dk.j(n27) + 24);
                            }
                            if (n2 == 18) {
                                dk.b(n27, (byte)71, 43);
                                if (by18 == 2) {
                                    dk.d(et.br, dk.i(n27), dk.j(n27) + 25);
                                }
                            } else {
                                byte by40 = by18;
                                by18 = (byte)(by40 + 1);
                                dk.c(n27, by40, 0);
                                dk.b(n27, (byte)71, 47);
                            }
                            by18 = (byte)(by18 + 1);
                            continue block77;
                        }
                        case 186: {
                            byte by41 = (byte)(n21 + 1);
                            n21 = by41;
                            if ((byte)by41 == 3) {
                                dk.d(et.br, dk.i(n27), dk.j(n27) + 24);
                            }
                            dk.b(n27, (byte)94, 17);
                            if (n21 != 2) continue block77;
                            dk.g(974, dk.i(n27) + 24, dk.j(n27) + 24);
                            continue block77;
                        }
                        case 187: {
                            if (n22 == 0 && aJ.co == GameMidlet.l.ag) {
                                X.addElement(new es(-10, dk.i(n27) + 20, dk.j(n27) + 20, aJ.n.getWidth()));
                            }
                            n22 = (byte)(n22 + 1);
                            dk.b(n27, (byte)(aJ.co == GameMidlet.l.ag ? 95 : 80), 4);
                            continue block77;
                        }
                        case 188: {
                            if (aJ.co == GameMidlet.l.ag) {
                                X.addElement(new es(-10, dk.i(n27) + 20, dk.j(n27) + 20, aJ.n.getWidth()));
                            }
                            dk.b(n27, (byte)(aJ.co == GameMidlet.l.ag ? 96 : 80), 4);
                            continue block77;
                        }
                        case 189: {
                            aJ.var_eq_a.H = dk.i(n27) + 12;
                            aJ.var_eq_a.I = dk.j(n27) + 12;
                            if (GameMidlet.l.ag == aJ.co) {
                                dk.r[n27] = 97;
                            }
                            dk.q[n27] = 4;
                            X.addElement(aJ.var_eq_a);
                            if (GameMidlet.l.ag != aJ.co) continue block77;
                            continue block77;
                        }
                        case 190: {
                            dk.r[n27] = 98;
                            dk.q[n27] = 4;
                            if (n23 == 0) {
                                dk.g(1029, dk.i(n27) + 36, dk.j(n27) + 20);
                                aJ.cD = dk.i(n27) + 26;
                                aJ.cE = dk.j(n27) + 10;
                                if (aJ.co == GameMidlet.l.ag) {
                                    dk.d(et.br, dk.i(n27) + 36, dk.j(n27) + 24);
                                }
                            }
                            n23 = (byte)(n23 + 1);
                            continue block77;
                        }
                        case 191: {
                            dk.r[n27] = 23;
                            if (n2 - 1 == 104) {
                                dk.q[n27] = 0;
                                if (n8 == 1) {
                                    dk.d(et.br, dk.i(n27) + 12, dk.j(n27) + 12);
                                }
                            } else {
                                dk.q[n27] = (short)(n8 % 2 == 0 ? 46 : 44);
                                if (n8 == 1) {
                                    dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 12);
                                }
                            }
                            n8 = (byte)(n8 + 1);
                            continue block77;
                        }
                        case 192: {
                            dk.r[n27] = 99;
                            dk.q[n27] = 4;
                            if (n13 == 0) {
                                dk.g(1034, dk.i(n27) + 36, dk.j(n27) + 24);
                            }
                            n13 = (byte)(n13 + 1);
                            continue block77;
                        }
                        case 193: {
                            dk.r[n27] = 100;
                            dk.q[n27] = 4;
                            if (n12 == 1) {
                                dk.g(1032, dk.i(n27) + 24, dk.j(n27) + 24);
                                dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 30);
                            }
                            n12 = (byte)(n12 + 1);
                            continue block77;
                        }
                        case 194: {
                            dk.r[n27] = 106;
                            dk.q[n27] = 4;
                            if (n14 == 0) {
                                dk.g(1030, dk.i(n27) + 24, dk.j(n27) + 24);
                            }
                            n14 = (byte)(n14 + 1);
                            continue block77;
                        }
                        case 195: {
                            dk.r[n27] = 102;
                            dk.q[n27] = 4;
                            if (n10 == 1) {
                                dk.g(1037, dk.i(n27) + 24, dk.j(n27) + 24);
                            }
                            n10 = (byte)(n10 + 1);
                            continue block77;
                        }
                        case 196: {
                            dk.r[n27] = 103;
                            dk.q[n27] = 4;
                            if (n9 == 1) {
                                dk.g(1035, dk.i(n27) + 24, dk.j(n27) + 24);
                                dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 30);
                            }
                            n9 = (byte)(n9 + 1);
                            continue block77;
                        }
                        case 197: {
                            dk.r[n27] = 104;
                            dk.q[n27] = 4;
                            if (n11 == 1) {
                                dk.g(1033, dk.i(n27) + 12, dk.j(n27) + 24);
                                dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 30);
                            }
                            n11 = (byte)(n11 + 1);
                            continue block77;
                        }
                        case 198: {
                            dk.r[n27] = 105;
                            dk.q[n27] = 4;
                            dk.g(1036, dk.i(n27) + 12, dk.j(n27) + 20);
                            continue block77;
                        }
                        case 199: {
                            dk.r[n27] = 101;
                            dk.q[n27] = 4;
                            if (n6 == 1) {
                                dk.g(1031, dk.i(n27) + 24, dk.j(n27) + 24);
                                dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 30);
                            }
                            n6 = (byte)(n6 + 1);
                            continue block77;
                        }
                        case 200: {
                            dk.r[n27] = 107;
                            if (n24 == 1) {
                                dk.g(1075, dk.i(n27) + 24, dk.j(n27) + 24);
                                dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 30);
                            }
                            n24 = (byte)(n24 + 1);
                            dk.q[n27] = 5;
                            continue block77;
                        }
                        case 201: {
                            dk.r[n27] = 19;
                            dk.q[n27] = 5;
                            if (n25 == 1) {
                                dk.g(1094, dk.i(n27) + 24, dk.j(n27) + 20);
                                dk.d(et.br, dk.i(n27) + 24, dk.j(n27) + 30);
                            }
                            n25 = (byte)(n25 + 1);
                            continue block77;
                        }
                        case 202: {
                            dk.b(n27, (byte)88, 96);
                            if (n26 % 4 == 0) {
                                dk.g(4, dk.i(n27) + (C << 1), dk.j(n27) + C);
                            }
                            n26 = (byte)(n26 + 1);
                            continue block77;
                        }
                        case 203: {
                            byte by42 = by17;
                            by17 = (byte)(by42 + 1);
                            dk.c(n27, by42, 0);
                            dk.b(n27, (byte)110, 96);
                            continue block77;
                        }
                        case 204: {
                            dk.q[n27] = 43;
                            dk.r[n27] = 10;
                            if (n25 == 1) {
                                dk.d(et.br, dk.i(n27), dk.j(n27) + 30);
                            }
                            n25 = (byte)(n25 + 1);
                            continue block77;
                        }
                        case 63: 
                        case 65: {
                            if (n2 - 1 == 101 || n2 - 1 == 104 || n2 - 1 == 103 || n2 - 1 == 100 || n2 - 1 == 101) continue block77;
                            dk.r[n27] = 56;
                            byte by43 = by12;
                            by12 = (byte)(by43 + 1);
                            dk.c(n27, by43, 0);
                            if (n2 - 1 == 57 || n2 - 1 == 62) {
                                dk.d(et.br, dk.i(n27) - 12, dk.j(n27) + 12);
                                continue block77;
                            }
                            if (n2 - 1 == 58 || n2 - 1 == 63) {
                                dk.d(et.br, dk.i(n27) + 12, dk.j(n27) + 36);
                                continue block77;
                            }
                            dk.d(et.br, dk.i(n27) - 12, dk.j(n27) + 12);
                            continue block77;
                        }
                        case 97: {
                            dk.r[n27] = 54;
                            continue block77;
                        }
                        case 98: {
                            dk.r[n27] = 29;
                            dk.H(846, n27);
                            if (n2 - 1 != 108 && n2 - 1 != 109) continue block77;
                            dk.q[n27] = 56;
                            continue block77;
                        }
                        case 102: {
                            dk.r[n27] = 92;
                            s.var_java_util_Vector_u.addElement(new h(dk.i(n27) + C / 2, dk.j(n27) + C));
                            h h2 = new h(-20, dk.j(n27) + C);
                            if (n15 % 2 == (n2 != 66 ? 1 : 0)) {
                                h2.H = (fd.var_int_C + 20) / g.D;
                            }
                            s.var_java_util_Vector_v.addElement(h2);
                            n15 = (byte)(n15 + 1);
                            continue block77;
                        }
                        case 110: {
                            aJ.var_h_j = new h(dk.i(n27) - C + 8, dk.j(n27) - 2);
                            dk.g(847, dk.i(n27) + 11, dk.j(n27));
                            continue block77;
                        }
                        default: {
                            by18 = 0;
                            by14 = 0;
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        dk.ai(n2);
        dk.a(X);
        if (dR == 24 && aJ.co != GameMidlet.l.ag) {
            dR = 53;
        }
        if ((n3 = dR) != -1 && dV != -1) {
            n3 = ef;
        }
        if (n2 - 1 != 19) {
            for (int i8 = 0; i8 < r.length; ++i8) {
                int n41 = i8 / aB;
                int n42 = i8 % aB;
                n4 = (short)n3;
                if (r[n41 * aB + n42] != n4) continue;
                h h3 = dk.h_a(i8);
                if (h3 == null) break;
                GameMidlet.l.H = h3.H;
                ((dE)GameMidlet.l).I = h3.I;
                break;
            }
        }
        if (n2 == 60) {
            GameMidlet.l.H = 150;
            ((dE)GameMidlet.l).I = aC * C - C;
        }
        if (eg != -1) {
            ef = eg;
        }
        f.a().var_n_a = GameMidlet.l;
        f.a().b(n2);
        if (fd.var_boolean_bP) {
            GameMidlet.l.C();
        }
    }

    public static void c(i i2) {
        Y.addElement(i2);
        i2.x();
    }

    private static void a(dn dn2, _do do_) {
        int n2 = 88;
        if (do_.b == 1) {
            n2 = 79;
        } else if (do_.b == 2) {
            n2 = 67;
        }
        for (int i2 = 0; i2 < do_.ah.size(); ++i2) {
            h h2 = (h)do_.ah.elementAt(i2);
            dk.r[(dn2.I + h2.I) * dk.aB + dn2.H + h2.H] = (short)n2;
        }
    }

    public static boolean k(int n2, int n3) {
        int n4;
        if ((n4 = dk.d(n2, n3)) != 80 && n4 != 51) {
            if (GameMidlet.l.P == -5 && (n4 == 79 || n4 == 81 || n4 == 92 || n4 == 67)) {
                return true;
            }
            return false;
        }
        return true;
    }

    private static int int_a(int n2, short[] sArray) {
        for (int i2 = n2; i2 < sArray.length; ++i2) {
            if (sArray[i2] == sArray[i2 + 1]) continue;
            return (i2 - n2 + 1) * C / 2;
        }
        return 0;
    }

    public final void cp() {
        int n2;
        app.t.x = false;
        dk.co();
        dk.c(GameMidlet.l);
        short[] sArray = new short[q.length];
        r = new short[q.length];
        byte[] byArray = new byte[100];
        byte by2 = 0;
        for (n2 = 0; n2 < q.length; ++n2) {
            sArray[n2] = q[n2];
        }
        for (n2 = 0; n2 < q.length; ++n2) {
            db db2;
            if (q[n2] < dk.o.cY) {
                dk.q[n2] = -4;
                continue;
            }
            if (q[n2] < dk.o.cY << 1) {
                dk.q[n2] = -5;
                continue;
            }
            int n3 = q[n2] - (dk.o.cY << 1);
            switch (n3) {
                case 0: {
                    dk.q[n2] = 98;
                    db2 = new db(846, dk.i(n2) + C / 2, dk.j(n2) + C / 2, 0);
                    X.addElement(db2);
                    break;
                }
                default: {
                    dk.c(n2, byArray[n3], 0);
                    dk.r[n2] = (byte)(n3 + -125);
                    dk.q[n2] = -3;
                    break;
                }
                case 2: {
                    dk.q[n2] = 139;
                    break;
                }
                case 3: {
                    dk.q[n2] = 152;
                    break;
                }
                case 12: {
                    dk.q[n2] = 150;
                    break;
                }
                case 13: {
                    dk.q[n2] = 151;
                    break;
                }
                case 14: {
                    dk.c(n2, by2, 0);
                    by2 = (byte)(by2 + 1);
                    dk.q[n2] = 184;
                    sArray[n2] = 33;
                    break;
                }
                case 15: {
                    sArray[n2] = 0;
                    dk.q[n2] = 185;
                }
            }
            if (n3 > 0 && byArray[n3] == 0 && n3 - 1 < dp.b.length && dp.b[n3 - 1] != -1) {
                db2 = new db(dp.b[n3 - 1], dk.i(n2) + dk.int_a(n2, sArray), dk.j(n2) + C - 4, 0);
                X.addElement(db2);
            }
            if (n3 != 14) {
                dk.void_a(n2, sArray);
            }
            int n4 = n3;
            byArray[n4] = (byte)(byArray[n4] + 1);
        }
        f.d = false;
        ((n)GameMidlet.l).L = (byte)0;
        this.a(null, dp.T + 1, false);
        dR = dp.T;
        q = sArray;
        f.a().b(dp.T + 1);
        fd.eu();
        dU = -1;
        dT = -1;
        dk.cm();
        dP.a().N(dp.T, -1);
    }
}

