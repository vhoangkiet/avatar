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

public final class m
extends s {
    public boolean var_boolean_p;
    private boolean var_boolean_m;
    private Vector var_java_util_Vector_m;
    private G e;
    private static h[] var_h_arr_a;
    private byte E;
    private boolean[] b;
    private byte G;
    private int ab;
    private Vector var_java_util_Vector_p;
    private boolean var_boolean_n;
    private byte A;
    private Vector var_java_util_Vector_l;
    private byte B;
    private static int ae;
    private byte[] var_byte_arr_d;
    private int[] var_int_arr_c;
    private Vector k = new Vector();
    private byte y;
    public byte F;
    private G var_G_d;
    public static int ac;
    private byte D;
    private Image var_javax_microedition_lcdui_Image_a;
    public byte[][] var_byte_arr_arr_c;
    private boolean var_boolean_l;
    private Vector var_java_util_Vector_o;
    public static m var_m_a;
    private Vector var_java_util_Vector_n;
    private G f;
    private static int af;
    private int aa;
    private byte C;
    public static int ad;
    private byte H;
    private boolean var_boolean_o;
    private byte z;

    public m() {
        this.var_java_util_Vector_l = new Vector();
        this.var_java_util_Vector_m = new Vector();
        this.var_java_util_Vector_n = new Vector();
        this.var_java_util_Vector_o = new Vector();
        this.y = (byte)-1;
        this.z = (byte)-1;
        this.b = new boolean[6];
        this.var_byte_arr_arr_c = new byte[5][6];
        this.var_byte_arr_d = new byte[3];
        this.G = (byte)0;
        this.var_java_util_Vector_p = new Vector();
        try {
            this.var_javax_microedition_lcdui_Image_a = Image.createImage((String)(et.java_lang_String_d() + "/on/p.on"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.T();
        this.var_int_arr_c = null;
        this.var_G_d = new G(et.aC, 7);
        this.e = new G(et.ax, 8);
        this.f = new G(et.aC, 9);
        if (fd.var_int_C > 200) {
            ad = 23;
            ac = 23;
            af = 48;
            ae = 48;
            if (g.D == 2) {
                af = 96;
                ae = 96;
            }
        } else {
            ad = 12;
            ac = 12;
            af = 32;
            ae = 32;
        }
        this.W();
    }

    static {
    }

    private void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl2) {
        dB dB2 = new dB(n2, n3, n4, n5, n6, n7, n8, n9, false);
        this.var_java_util_Vector_l.addElement(dB2);
    }

    private void ah() {
        ((g)this).c = this.f;
        ((g)this).c.k = "Ch\u1ecdn l\u1ea1i";
    }

    public final void d(byte by2) {
        super.aD();
        fd.eu();
        this.V();
        s.aC();
        this.var_java_util_Vector_m.removeAllElements();
        this.aj();
        for (int i2 = 0; i2 < s.vec_s.size(); ++i2) {
            if (((i)s.vec_s.elementAt((int)i2)).ag == s.au) continue;
            this.var_java_util_Vector_m.addElement(String.valueOf(i2));
        }
        if (GameMidlet.l.ag != s.au) {
            this.ag();
        } else {
            ((g)this).b = null;
            ((g)this).c = null;
        }
        s.w = false;
        s.var_boolean_u = true;
        s.av = by2;
        s.c = fd.p();
    }

    @Override
    public final void p() {
        super.p();
        if (!this.b[s.int_b(GameMidlet.l.ag)] && GameMidlet.l.ag != s.au) {
            m m2 = this;
            if (!this.var_boolean_p && s.var_boolean_u && !s.w && this.var_java_util_Vector_o.size() > 0 && fd.aj) {
                fd.aj = false;
                for (int i2 = 0; i2 < m2.var_java_util_Vector_o.size(); ++i2) {
                    dX dX2 = (dX)m2.var_java_util_Vector_o.elementAt(i2);
                    if (fd.hX < dX2.H || fd.hX > dX2.H + ae || fd.hY < dX2.I || fd.hY > dX2.I + af) continue;
                    m2.A = (byte)i2;
                    if (!m2.var_boolean_l) {
                        if (m2.b[s.int_b(GameMidlet.l.ag)]) break;
                        if (m2.E < 6) {
                            m2.aa();
                        }
                        m2.E = (byte)(m2.E + 1);
                        break;
                    }
                    if (m2.z != -1) break;
                    if (m2.y == -1) {
                        m2.y = m2.A;
                        ((g)m2).b.k = "T\u1ea3";
                        m2.ah();
                        break;
                    }
                    m2.z = m2.A;
                    m2.Y();
                    break;
                }
            }
            if (fd.k(6)) {
                this.A = (byte)(this.A + 1);
                if (this.A > 5) {
                    this.A = (byte)0;
                }
                return;
            }
            if (fd.k(4)) {
                this.A = (byte)(this.A - 1);
                if (this.A < 0) {
                    this.A = (byte)5;
                }
                return;
            }
            if (fd.k(8)) {
                if (this.A / 3 <= 0) {
                    this.A = (byte)(this.A + 3);
                    return;
                }
            } else if (fd.k(2) && this.A > 2) {
                this.A = (byte)(this.A - 3);
            }
        }
    }

    private void aa() {
        ((dX)this.var_java_util_Vector_o.elementAt((int)this.A)).ga += 1;
        m m2 = this;
        for (int i2 = 0; i2 < 6; ++i2) {
            dX dX2 = (dX)m2.var_java_util_Vector_o.elementAt(i2);
            int n2 = app.m.a(m2.var_java_util_Vector_m, s.int_b(GameMidlet.l.ag));
            int n3 = dX2.H + ae / 2;
            int n4 = dX2.I + af / 2;
            int n5 = dX2.ga;
            int n6 = app.m.int_a(n2);
            dA dA2 = new dA(n3, n4, n5, n6);
            m2.k.addElement(dA2);
        }
    }

    private void T() {
        int n2;
        for (n2 = 0; n2 < this.var_byte_arr_d.length; ++n2) {
            this.var_byte_arr_d[n2] = -1;
        }
        for (n2 = 0; n2 < this.b.length; ++n2) {
            this.b[n2] = false;
        }
        for (n2 = 0; n2 < this.var_byte_arr_arr_c.length; ++n2) {
            for (int i2 = 0; i2 < this.var_byte_arr_arr_c[n2].length; ++i2) {
                this.var_byte_arr_arr_c[n2][i2] = 0;
            }
        }
    }

    @Override
    public final void aj() {
        for (int i2 = 0; i2 < s.aB; ++i2) {
            i i3 = (i)s.vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            i3.var_byte_o = (byte)0;
            i3.b((byte)0);
            i i4 = i3;
            i4.j(((n)i4).L);
            i3.i(app.m.var_h_arr_a[s.d[i2]].H, app.m.var_h_arr_a[s.d[i2]].I);
            if (s.d[i2] != 2 && s.d[i2] != 3 && s.d[i2] != 4) {
                i i5 = i3;
                int n2 = 0;
                i5.var_byte_t = (byte)n2;
                ((n)i5).N = (byte)n2;
                continue;
            }
            i i6 = i3;
            ((n)i6).N = i6.var_byte_t = n.M;
        }
    }

    public final void e(byte by2) {
        this.D = by2;
        this.b[this.D] = true;
        this.ab();
    }

    public final void h(byte[] byArray) {
        this.var_byte_arr_d = byArray;
        Vector<dX> vector = new Vector<dX>();
        for (int i2 = 0; i2 < 6; ++i2) {
            dX dX2 = new dX();
            if (i2 == this.var_byte_arr_d[0]) {
                dX2.ga = 6;
            }
            vector.addElement(dX2);
        }
        app.A.a().c(vector);
        this.X();
    }

    private void X() {
        if (this.var_java_util_Vector_n.size() <= 0) {
            if (fd.var_int_C > 200) {
                int n2 = fd.var_int_C / 2 - 64 * g.D;
                for (int i2 = 0; i2 < 3; ++i2) {
                    int n3 = i2;
                    this.a(n2 + (i2 << 6) * g.D, 10, n3, n3, false);
                }
                return;
            }
            int n4 = fd.var_int_C / 2 - 49;
            for (int i3 = 0; i3 < 3; ++i3) {
                int n5 = i3;
                this.a(n4 + i3 * 49, 0, n5, n5, false);
            }
        }
    }

    public final void a(byte by2, byte by3, byte by4) {
        if (by3 != by4) {
            this.D = by2;
            this.B = by3;
            this.C = by4;
            this.var_boolean_m = true;
            this.H = (byte)3;
        }
    }

    @Override
    public final void S() {
        this.U();
        super.S();
    }

    private void Z() {
        s.ar();
        s.var_boolean_v = true;
        app.A.a().aQ();
    }

    @Override
    public final void U() {
        super.U();
        if (fd.var_int_C > 150) {
            h[] hArray = new h[5];
            hArray[0] = new h(20 * g.D, 50 + 30 * g.D, 6);
            hArray[1] = new h(20 * g.D, fd.ic + 60, 6);
            hArray[2] = new h(fd.ib, fd.id - fd.fp - 10, 33);
            hArray[3] = new h(fd.var_int_C - 14 * g.D, fd.ic + 60, 10);
            hArray[4] = new h(fd.var_int_C - 14 * g.D, 50 + 30 * g.D, 10);
            var_h_arr_a = hArray;
            return;
        }
        h[] hArray = new h[5];
        hArray[0] = new h(20, 13, 6);
        hArray[1] = new h(20, fd.ic - 5, 6);
        hArray[2] = new h(fd.ib, fd.id - fd.fp - 10, 33);
        hArray[3] = new h(fd.var_int_C - 14, fd.ic - 5, 10);
        hArray[4] = new h(fd.var_int_C - 14, 13, 10);
        var_h_arr_a = hArray;
    }

    @Override
    public final void b(Graphics graphics) {
        int n2;
        int n3;
        int n4;
        m m2;
        Graphics graphics2;
        super.b(graphics);
        if (s.var_boolean_u || s.var_boolean_v) {
            fd.N(graphics);
            graphics2 = graphics;
            m2 = this;
            if (this.var_java_util_Vector_o.size() > 0) {
                if (this.y != -1) {
                    graphics.setColor(16777215);
                    if (fd.ia % 20 > 10) {
                        graphics.fillRect(this.aa + this.y % 3 * (ae + 10), this.ab + this.y / 3 * (af + 8), ae, af);
                    }
                }
                if (this.z != -1) {
                    graphics.setColor(1112500);
                    if (fd.ia % 20 > 10) {
                        graphics.fillRect(this.aa + this.z % 3 * (ae + 10), this.ab + this.z / 3 * (af + 8), ae, af);
                    }
                }
                for (n4 = 0; n4 < m2.var_java_util_Vector_o.size(); ++n4) {
                    dX dX2 = (dX)m2.var_java_util_Vector_o.elementAt(n4);
                    if (app.j.b((short)((short)(fd.var_int_C > 200 ? 872 : 873))).aD == -1) continue;
                    n3 = dX2.fc * af;
                    n2 = m2.aa + n4 % 3 * (ae + 10);
                    int n5 = m2.ab + n4 / 3 * (af + 8);
                    graphics2.drawRegion(app.j.b((short)((short)(fd.var_int_C > 200 ? 872 : 873))).b, 0, n3, ae, af, 0, n2, n5, 0);
                }
            }
        }
        this.d(graphics);
        if (s.var_boolean_u || s.var_boolean_v) {
            fd.N(graphics);
            graphics2 = graphics;
            m2 = this;
            for (n4 = 0; n4 < s.vec_s.size(); ++n4) {
                int n6;
                i i2 = (i)s.vec_s.elementAt(n4);
                if (i2.ag != s.au && i2.ag == -1) continue;
                if (m2.as != i2.ag || fd.ia % 10 >= 5) {
                    fd.var_fc_g.a(graphics2, i2.int_b() + et.java_lang_String_e(), i2.H, ((dE)i2).I + 5, 2);
                }
                if ((n6 = app.m.a(m2.var_java_util_Vector_m, s.int_b(i2.ag))) == -1 || app.j.b((short)871).aD == -1) continue;
                graphics2.drawRegion(app.j.b((short)871).b, 0, app.m.int_a(n6) * 12, 12, 12, 0, i2.H, ((dE)i2).I + 5 + g.m, 17);
            }
            if (s.var_boolean_u || s.var_boolean_v) {
                n2 = (int)((long)s.av - s.var_long_b);
                if (n2 > 0 && !s.w && this.var_java_util_Vector_n.size() <= 0) {
                    fd.var_fc_e.a(graphics, String.valueOf(n2), fd.ib, 10, 2);
                }
                if (this.var_boolean_n) {
                    this.G = this.G < 100 ? (byte)(this.G + 1) : (byte)100;
                    if (this.G < 50) {
                        fd.var_fc_b.a(graphics, "B\u1eaft \u0111\u1ea7u t\u1ea3", fd.ib, this.ab - 40, 2);
                    }
                }
            }
            if (this.k.size() > 0) {
                for (n2 = 0; n2 < this.k.size(); ++n2) {
                    dA dA2 = (dA)this.k.elementAt(n2);
                    if (dA2.eY <= 0) continue;
                    dA2.z(graphics);
                }
            }
            if (this.var_java_util_Vector_l.size() > 0) {
                for (n2 = 0; n2 < this.var_java_util_Vector_l.size(); ++n2) {
                    dB dB2 = (dB)this.var_java_util_Vector_l.elementAt(n2);
                    if (dB2.eY <= 0 || dB2.aN) continue;
                    fc fc2 = fd.var_fc_e;
                    if (fd.var_int_C <= 200) {
                        fc2 = fd.var_fc_g;
                    }
                    if (fd.ii > 0) {
                        fc2 = fd.var_fc_a;
                    }
                    int n7 = dB2.H + ae / 4 + dB2.eZ % 2 * ae / 2;
                    int n8 = dB2.I + af / 4 + dB2.eZ / 2 * af / 2;
                    if (app.j.b((short)((short)(fd.var_int_C > 200 ? 870 : 871))).aD != -1) {
                        n3 = dB2.eZ * ad;
                        graphics.drawRegion(app.j.b((short)((short)(fd.var_int_C > 200 ? 870 : 871))).b, 0, n3, ac, ad, 0, n7, n8, 3);
                    }
                    fc2.a(graphics, String.valueOf(dB2.eY), n7, n8 - fc2.f() / 2, 2);
                }
            }
            if (GameMidlet.l.ag != s.au && s.var_boolean_u && this.var_java_util_Vector_n.size() == 0) {
                graphics.drawImage(this.var_javax_microedition_lcdui_Image_a, this.aa + ae / 2 + this.A % 3 * (ae + 10), this.ab + af / 2 + this.A / 3 * (af + 8) + fd.ia % 4 + 5, 3);
            }
            this.a(graphics);
        }
    }

    private static int a(Vector vector, int n2) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            if (!((String)vector.elementAt(i2)).equals(String.valueOf(n2))) continue;
            return i2;
        }
        return -1;
    }

    public final void ag() {
        ((g)this).b = s.k;
        ((g)this).c = this.f;
        ((g)this).b.k = "\u0110\u1eb7t";
        ((g)this).c.k = "Xong";
    }

    public final void c(byte by2) {
        int n2 = s.int_b(GameMidlet.l.ag);
        i i2 = (i)s.vec_s.elementAt(by2);
        if (n2 == by2) {
            this.b[n2] = false;
            this.var_boolean_l = true;
            ((g)this).c = null;
            this.H = (byte)2;
            this.var_boolean_p = false;
        }
        this.as = i2.ag;
        s.av = this.F;
        s.c = fd.p();
        if (!this.var_boolean_n) {
            this.var_boolean_n = true;
        }
        if (GameMidlet.l.ag != s.au && n2 == by2) {
            ((g)this).b = s.k;
            ((g)this).b.k = "Ch\u1ecdn";
            ((g)this).c = this.var_G_d;
        }
    }

    @Override
    public final void af() {
        if (!this.var_boolean_l) {
            if (!this.b[s.int_b(GameMidlet.l.ag)]) {
                if (this.E < 6) {
                    this.aa();
                }
                this.E = (byte)(this.E + 1);
                return;
            }
        } else if (this.z == -1) {
            if (this.y == -1) {
                this.y = this.A;
                ((g)this).b.k = "T\u1ea3";
                this.ah();
                return;
            }
            this.z = this.A;
            this.Y();
        }
    }

    private void a(int n2, int n3, int n4, int n5, boolean bl2) {
        eC eC2 = new eC(n2, n3, n4, n5, false);
        this.var_java_util_Vector_n.addElement(eC2);
    }

    private void ab() {
        for (int i2 = 0; i2 < 6; ++i2) {
            dX dX2 = (dX)this.var_java_util_Vector_o.elementAt(i2);
            int n2 = app.m.a(this.var_java_util_Vector_m, (int)this.D);
            int n3 = i2;
            this.a(dX2.H, dX2.I, dX2.H, dX2.I, this.var_byte_arr_arr_c[this.D][i2], app.m.int_a(n2), n3, n3, false);
        }
    }

    @Override
    public final void void_b() {
        int n2;
        Object object;
        super.void_b();
        if (!s.var_boolean_u && !s.var_boolean_v) {
            this.ax();
            return;
        }
        s.var_long_b = (int)(System.currentTimeMillis() / 1000L - s.c);
        if (s.var_boolean_u && !s.w && !s.var_boolean_v && (long)s.av - s.var_long_b < 0L) {
            this.var_boolean_p = true;
            if (GameMidlet.l.ag != s.au) {
                if (this.H == 0) {
                    this.H = (byte)1;
                    this.ac();
                }
                if (this.H == 2) {
                    this.H = (byte)3;
                    this.Z();
                }
            }
        }
        m m2 = this;
        if (this.var_java_util_Vector_l.size() > 0 && this.var_java_util_Vector_o.size() > 0) {
            dB dB2;
            for (int i2 = 0; i2 < m2.var_java_util_Vector_l.size(); ++i2) {
                dB dB3;
                dB2 = dB3 = (dB)m2.var_java_util_Vector_l.elementAt(i2);
                if (dB3.H != dB2.t) {
                    dB2.H = dB2.t - dB2.H >> 1 == 0 ? dB2.t : (dB2.H += dB2.t - dB2.H >> 1);
                }
                if (dB2.I != dB2.fb) {
                    dB2.I = dB2.fb - dB2.I >> 1 == 0 ? dB2.fb : (dB2.I += dB2.fb - dB2.I >> 1);
                }
                if (dB2.aO && dB2.H == dB2.t && dB2.I == dB2.fb) {
                    dB2.aN = true;
                }
                if (!dB3.aN) continue;
                m2.var_java_util_Vector_l.removeElement(dB3);
                if (!m2.var_boolean_m) continue;
                dX dX2 = (dX)m2.var_java_util_Vector_o.elementAt(m2.C);
                int n3 = app.m.a(m2.var_java_util_Vector_m, (int)m2.D);
                m2.a(dX2.H, dX2.I, dX2.H, dX2.I, m2.var_byte_arr_arr_c[m2.D][m2.C], app.m.int_a(n3), m2.C, m2.C, false);
                m2.var_boolean_m = false;
            }
            object = (dX)m2.var_java_util_Vector_o.elementAt(m2.C);
            if (m2.var_boolean_m) {
                for (n2 = 0; n2 < m2.var_java_util_Vector_l.size(); ++n2) {
                    dB2 = (dB)m2.var_java_util_Vector_l.elementAt(n2);
                    if (dB2.fa != m2.B) continue;
                    dB2.t = ((dX)object).H;
                    dB2.fb = ((dX)object).I;
                    dB2.aO = true;
                }
            }
        }
        if (this.var_java_util_Vector_n.size() > 0) {
            for (int i3 = 0; i3 < this.var_java_util_Vector_n.size(); ++i3) {
                object = (eC)this.var_java_util_Vector_n.elementAt(i3);
                ((eC)object).en();
                if (!this.var_boolean_o) continue;
                ((eC)object).hN = this.var_byte_arr_d[i3];
                ((eC)object).bG = true;
            }
        }
        for (int i4 = 0; i4 < this.var_java_util_Vector_p.size(); ++i4) {
            object = (dZ)this.var_java_util_Vector_p.elementAt(i4);
            n2 = v.a(((dZ)object).aK - ((dE)object).H, -(((dZ)object).aJ - ((dE)object).I));
            if (v.h(n2 - ((dZ)object).aF) > 10) {
                ((dZ)object).aF -= ((dE)object).aG * ((dE)object).bi;
                ((dZ)object).aF = v.e(((dZ)object).aF);
            } else {
                ((dZ)object).aF = n2;
                ((dZ)object).bs = (byte)(((dZ)object).bs + 2);
            }
            if (((dZ)object).gb >= 4) {
                ((dZ)object).gb = 0;
            }
            ((dZ)object).gb += 1;
            n2 = ((dZ)object).bs * v.d(((dZ)object).aF) >> 10;
            int n4 = -(((dZ)object).bs * v.c(((dZ)object).aF)) >> 10;
            if (v.a(((dE)object).H, ((dE)object).I, ((dZ)object).aK, ((dZ)object).aJ) >= ((dZ)object).bs) {
                ((dE)object).H += n2;
                ((dE)object).I += n4;
                continue;
            }
            this.var_java_util_Vector_p.removeElement(object);
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        fd.N(graphics);
        Graphics graphics2 = graphics;
        m m2 = this;
        for (int i2 = 0; i2 < m2.var_java_util_Vector_p.size(); ++i2) {
            dZ dZ2 = (dZ)m2.var_java_util_Vector_p.elementAt(i2);
            if (dZ2.bs < 0) continue;
            fd.var_fc_e.a(graphics2, "+" + dZ2.aL, dZ2.H, dZ2.I, 2);
        }
        super.paint(graphics);
    }

    @Override
    public final void ai() {
        super.ai();
        this.var_java_util_Vector_m.removeAllElements();
        for (int i2 = 0; i2 < s.vec_s.size(); ++i2) {
            if (((i)s.vec_s.elementAt((int)i2)).ag == s.au) continue;
            this.var_java_util_Vector_m.addElement(String.valueOf(i2));
        }
    }

    private void ac() {
        s.ar();
        this.var_boolean_p = true;
        app.A.a().c(this.var_java_util_Vector_o);
        this.k.removeAllElements();
    }

    public static s a() {
        if (var_m_a == null) {
            var_m_a = new m();
            return var_m_a;
        }
        return var_m_a;
    }

    private void Y() {
        if (!this.var_boolean_m) {
            s.ar();
            this.var_boolean_p = true;
            app.A.a().a(this.y, this.z);
            s.var_boolean_v = true;
            this.as = -1;
        }
    }

    public final void a(int[] nArray) {
        this.var_int_arr_c = nArray;
        this.var_boolean_o = true;
        s.w = true;
        ((g)this).c = null;
        this.var_boolean_n = false;
        this.G = (byte)0;
        ((g)this).b = this.e;
        m m2 = this;
        int n2 = 0;
        while (n2 < 5) {
            i i2 = (i)s.vec_s.elementAt(n2);
            if (i2.ag != -1) {
                s.a(i2.ag, String.valueOf(m2.var_int_arr_c[n2]));
                i i3 = i2;
                i3.f(i3.int_b() + m2.var_int_arr_c[n2]);
            }
            n2 = (byte)(n2 + 1);
        }
    }

    private void W() {
        this.var_java_util_Vector_o.removeAllElements();
        this.aa = fd.var_int_C / 2 - ae - ae / 2 - 10;
        this.ab = fd.aF / 2 - af - 12;
        for (int i2 = 0; i2 < 6; ++i2) {
            dX dX2 = new dX();
            new dX().fc = i2;
            dX2.H = this.aa + i2 % 3 * (ae + 10);
            dX2.I = this.ab + i2 / 3 * (af + 8);
            this.var_java_util_Vector_o.addElement(dX2);
        }
    }

    private void a(Graphics graphics) {
        if (this.var_java_util_Vector_n.size() > 0) {
            for (int i2 = 0; i2 < this.var_java_util_Vector_n.size(); ++i2) {
                ((eC)this.var_java_util_Vector_n.elementAt(i2)).K(graphics);
            }
        }
    }

    @Override
    protected final void ad() {
        super.ad();
        if (!s.var_boolean_u && !s.var_boolean_v) {
            this.V();
        }
    }

    public final void a(byte by2, byte by3, int n2) {
        if (n2 != 0) {
            i i2 = (i)s.vec_s.elementAt(by2);
            i i3 = (i)s.vec_s.elementAt(by3);
            dZ dZ2 = new dZ(i2.H, ((dE)i2).I);
            new dZ(i2.H, ((dE)i2).I).aL = (short)n2;
            dZ2.gb = v.g(3);
            by3 = (byte)v.a(i3.H - i2.H, -(i3.H - ((dE)i2).I));
            dZ2.aC = by3;
            dZ2.bi = (byte)v.b(-1, 1);
            dZ2.aF = v.e(dZ2.aC + dZ2.bi * 90);
            by3 = (byte)(10 * v.d(dZ2.aF) >> 10);
            int n3 = -(10 * v.c(dZ2.aF)) >> 10;
            dZ2.aK = (short)i3.H;
            dZ2.aJ = (short)((dE)i3).I;
            dZ2.H += by3;
            dZ2.I += n3;
            dZ2.gb = 0;
            dZ2.bs = (byte)(v.g(4) + 2);
            dZ2.aG = (short)(8 + v.g(5));
            this.var_java_util_Vector_p.addElement(dZ2);
        }
    }

    public final void ae() {
        s.var_boolean_u = false;
        s.var_boolean_v = true;
        this.var_java_util_Vector_m.removeAllElements();
        this.aj();
        for (int i2 = 0; i2 < s.vec_s.size(); ++i2) {
            if (((i)s.vec_s.elementAt((int)i2)).ag == s.au) continue;
            this.var_java_util_Vector_m.addElement(String.valueOf(i2));
        }
        this.ab();
        ((g)this).b = s.m;
    }

    private void V() {
        this.y = (byte)-1;
        this.z = (byte)-1;
        this.B = (byte)0;
        this.C = (byte)0;
        this.D = (byte)0;
        this.var_boolean_l = false;
        this.var_boolean_m = false;
        this.var_boolean_n = false;
        this.G = (byte)0;
        this.var_boolean_p = false;
        this.k.removeAllElements();
        this.var_java_util_Vector_l.removeAllElements();
        this.var_java_util_Vector_n.removeAllElements();
        this.E = (byte)0;
        this.var_boolean_o = false;
        s.var_boolean_u = false;
        this.as = -1;
        this.H = (byte)0;
        s.var_boolean_v = false;
        this.T();
        for (int i2 = 0; i2 < this.var_java_util_Vector_o.size(); ++i2) {
            ((dX)this.var_java_util_Vector_o.elementAt((int)i2)).ga = 0;
        }
    }

    private static int int_a(int n2) {
        switch (n2) {
            case 0: {
                return 3;
            }
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
        }
        return -1;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 7: {
                this.Z();
                break;
            }
            case 8: {
                this.aw();
                this.var_java_util_Vector_p.removeAllElements();
                s.w = false;
                s.var_boolean_u = false;
                s.var_boolean_v = false;
                this.as = -1;
                this.var_int_arr_c = null;
                this.k.removeAllElements();
                this.var_java_util_Vector_l.removeAllElements();
                this.y = (byte)-1;
                this.z = (byte)-1;
                break;
            }
            case 9: {
                if (!this.var_boolean_l) {
                    if (this.b[s.int_b(GameMidlet.l.ag)]) break;
                    this.H = (byte)1;
                    this.ac();
                    break;
                }
                if (this.y == -1) break;
                this.y = (byte)-1;
                ((g)this).b.k = "Ch\u1ecdn";
                ((g)this).c = this.var_G_d;
            }
        }
        super.d(n2, n3);
    }
}

