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

public abstract class s
extends dF
implements cP {
    public static boolean w;
    public static byte U;
    public static h[] var_h_arr_b;
    private static G i;
    public static int ay;
    public static Vector var_java_util_Vector_u;
    public static int aB;
    public static G j;
    private static D var_D_b;
    public static s var_s_a;
    public int aA;
    public static int[] d;
    public static byte O;
    public static long c;
    public static boolean var_boolean_u;
    public int ax = 10;
    public static long var_long_b;
    public static Image var_javax_microedition_lcdui_Image_h;
    public static int au;
    public static Vector vec_s;
    public int as;
    public static int az;
    public static G k;
    private static Image[] var_javax_microedition_lcdui_Image_arr_a;
    public static G m;
    private static G var_G_h;
    private static int an;
    public static Vector var_java_util_Vector_v;
    public static int aw;
    private static G l;
    public static int av;
    public int at;
    public static byte T;
    public static boolean var_boolean_v;
    private static Vector t;

    public s() {
        this.aA = -1;
        this.U();
        var_G_h = new G(et.ad, 0);
        new G(et.aA, 1);
        i = new G(et.ao, 2);
        j = new G(et.ax, 3);
        k = new G(et.aB, 4);
        l = new G(et.ak, 5);
        m = new G(et.ac, 6);
    }

    static {
        d = new int[4];
        t = new Vector();
        aB = 4;
        var_java_util_Vector_u = new Vector();
        var_java_util_Vector_v = new Vector();
    }

    public static void s(int n2) {
        au = n2;
        i i2 = s.i_a(n2);
        if (i2 != null) {
            i2.var_boolean_g = true;
        }
    }

    @Override
    public void p() {
        if (fd.ii != 0) {
            return;
        }
        super.p();
    }

    public final void t(int n2) {
        an = n2;
        s.aC();
    }

    private static void f(Graphics graphics) {
        fd.var_dq_a.t(graphics);
        if (!var_boolean_u) {
            fd.var_fc_a.a(graphics, "P: " + T + " - B: " + O, fd.ib, fd.aF / 2 - 10 * g.D, 2);
            fd.var_fc_g.a(graphics, an + et.java_lang_String_e(), fd.ib, fd.aF / 2 + 10 * g.D, 2);
            return;
        }
        if (fd.var_dF_e == app.ax.var_ax_a) {
            app.ax.var_ax_a.m(graphics);
        }
    }

    public static i i_a(int n2) {
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag != n2) continue;
            return i3;
        }
        return null;
    }

    public final void aD() {
        this.ai();
    }

    public static void a(int n2, String string) {
        i i2 = s.i_a(n2);
        i i3 = new i();
        if (i2 != null) {
            i3.H = i2.H;
            ((dE)i3).I = ((dE)i2).I;
            i3.ag = i2.ag;
            if (i3.ag != -1) {
                if (var_boolean_u && r.i == 0) {
                    i3.H = fd.ib;
                    ((dE)i3).I = i3.ag != GameMidlet.l.ag ? 30 : fd.aF - 40;
                }
                s.b(string, 50, i3.ag);
            }
        }
    }

    public static void ar() {
        ((g)s.var_s_a).b = m;
        ((g)s.var_s_a).c = null;
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                fd.cfr_renamed_1 = 0;
                this.at();
                A.a().aN();
                A.a().g(T);
                if (aB == 2) {
                    this.c("");
                }
                s.au();
                fd.ev();
            }
        }
    }

    public final void a(int n2, i i2) {
        vec_s.setElementAt(i2, n2);
        this.ai();
        this.aj();
    }

    private void ay() {
        if (var_boolean_u && !var_boolean_v && !w) {
            fd.a(et.cfr_renamed_0, 0, this);
            return;
        }
        this.d(0);
    }

    public void aj() {
        f.a().b(0, 0);
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            i3.var_byte_o = (byte)0;
            i3.b((byte)0);
            i i4 = i3;
            i4.j(((n)i4).L);
            i i5 = i3;
            i5.ai = i5.H = s.var_h_arr_b[s.d[i2]].H;
            i i6 = i3;
            i6.aj = ((dE)i6).I = s.var_h_arr_b[s.d[i2]].I;
            if (d[i2] != 2 && d[i2] != 3) {
                i i7 = i3;
                int n2 = 0;
                i7.var_byte_t = (byte)n2;
                ((n)i7).N = (byte)n2;
                continue;
            }
            i i8 = i3;
            ((n)i8).N = i8.var_byte_t = n.M;
        }
    }

    public void aw() {
        s.au();
        dF.di();
    }

    private void aq() {
        t.removeAllElements();
        s.au();
        eg.a().dJ();
    }

    protected void af() {
    }

    @Override
    public void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                G g2 = new G(et.bc, 1);
                G g3 = new G(et.aw, 2);
                int n4 = 0;
                for (int i2 = 0; i2 < aB; ++i2) {
                    if (((i)s.vec_s.elementAt((int)i2)).ag == -1) continue;
                    ++n4;
                }
                Vector<G> vector = new Vector<G>();
                fI.n(vector);
                if (au == GameMidlet.l.ag && !var_boolean_u) {
                    vector.addElement(g2);
                    if (n4 > 1) {
                        vector.addElement(g3);
                    }
                }
                if (n4 > 1) {
                    vector.addElement(new G(et.az, 3));
                }
                vector.addElement(new G(et.ar, 4));
                vector.addElement(new G(et.av, 5));
                dr.a().a(vector, 0);
                return;
            }
            case 1: {
                var_s_a.aq();
                return;
            }
            case 2: {
                s.as();
                return;
            }
            case 3: {
                var_s_a.aw();
                return;
            }
            case 4: {
                var_s_a.af();
                return;
            }
            case 5: {
                var_s_a.ad();
                return;
            }
            case 6: {
                return;
            }
            case 50: {
                this.aw();
                this.aq();
                var_boolean_u = false;
                this.aA = -1;
                av = 0;
                return;
            }
            case 100: {
                try {
                    n2 = Integer.parseInt(fd.var_dd_a.java_lang_String_b());
                    if (n2 < 0) {
                        return;
                    }
                    fd.eu();
                    if (dp.var_boolean_al && n2 > GameMidlet.l.var_int_arr_b[3]) {
                        r.a().an();
                        return;
                    }
                    A.a().w(n2);
                    return;
                }
                catch (Exception exception) {
                    return;
                }
            }
            case 101: {
                A.a().f(fd.var_dd_a.java_lang_String_b());
                fd.w(et.aJ);
            }
        }
    }

    public void U() {
        h[] hArray = new h[4];
        hArray[0] = new h(fd.ib, 30 + 23 * g.D, 2);
        hArray[1] = new h(13 * g.D, fd.ic - 20, 0);
        hArray[2] = new h(fd.ib, fd.aF - 28, 2);
        hArray[3] = new h(fd.var_int_C - 13 * g.D, fd.ic - 20, 1);
        var_h_arr_b = hArray;
        if (fd.var_int_C < 200) {
            ay = 26;
            az = 32;
            h[] hArray2 = new h[4];
            hArray2[0] = new h(fd.ib, 30 + 23 * g.D, 2);
            hArray2[1] = new h(13 * g.D, fd.ic - 20, 0);
            hArray2[2] = new h(fd.ib, fd.id - fd.fp - 5, 2);
            hArray2[3] = new h(fd.var_int_C - 13 * g.D, fd.ic - 20, 1);
            var_h_arr_b = hArray2;
        } else {
            ay = 54;
            az = 72;
        }
        if (g.D == 2) {
            ay = 144;
            az = 194;
        }
        if (var_boolean_u || var_boolean_v) {
            this.aj();
        }
        dF.img_A = null;
    }

    @Override
    public void paint(Graphics graphics) {
        if (var_D_b != null) {
            var_D_b.k(graphics);
        }
        if (dI.aQ) {
            dI.c(graphics, ((g)this).a, ((g)this).b, ((g)this).c);
        } else {
            super.paint(graphics);
        }
        dk.v(graphics);
        fd.M(graphics);
    }

    public void d(Graphics graphics) {
        fd.N(graphics);
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            i3.a(graphics, i3.H, ((dE)i3).I);
            s.a(graphics, i3.H, ((dE)i3).I - 50 - (!var_boolean_u && dk.dV == -1 ? 10 * g.D : 0), 3, i3);
            i3.a(graphics, i3.H, ((dE)i3).I, false);
        }
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, i i2) {
        if (!var_boolean_u) {
            if (i2.ag == au) {
                graphics.drawImage(var_javax_microedition_lcdui_Image_arr_a[1], n2, n3, 3);
                return;
            }
            if (i2.var_boolean_g) {
                graphics.drawImage(var_javax_microedition_lcdui_Image_arr_a[0], n2, n3, 3);
            }
        }
    }

    public static void b(int n2, boolean bl2) {
        i i2;
        if ((i2 = s.i_a(n2)) != null) {
            i2.var_boolean_g = bl2;
        }
    }

    protected void at() {
        c = 0L;
        var_long_b = 0L;
        var_boolean_u = false;
        var_boolean_v = false;
        w = false;
    }

    public void ai() {
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            i3.b((byte)0);
            if (i3.ag == -1) continue;
            ++n2;
            if (i3.ag == GameMidlet.l.ag) continue;
            n3 = i2;
        }
        int[] nArray = new int[aB];
        int n4 = 2;
        if (n2 == 2) {
            nArray[s.U] = 2;
            nArray[n3] = 0;
        } else {
            for (n2 = (int)U; n2 < U + aB; ++n2) {
                n3 = n2;
                if (n2 > aB - 1) {
                    n3 = n2 - aB;
                }
                nArray[n3] = n4++;
                if (n4 < aB) continue;
                n4 = 0;
            }
        }
        d = nArray;
    }

    public void a(byte by2, byte by3, int n2, int n3, Vector vector) {
        if (var_javax_microedition_lcdui_Image_arr_a == null) {
            var_javax_microedition_lcdui_Image_arr_a = new Image[2];
            try {
                s.var_javax_microedition_lcdui_Image_arr_a[0] = Image.createImage((String)(et.java_lang_String_d() + "/on/ready.on"));
                s.var_javax_microedition_lcdui_Image_arr_a[1] = Image.createImage((String)(et.java_lang_String_d() + "/on/owner.on"));
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        T = by2;
        O = by3;
        an = n3;
        if (vec_s != null) {
            vec_s.removeAllElements();
        }
        vec_s = vector;
        s.s(n2);
        by2 = (byte)0;
        while (by2 < aB) {
            i i2 = (i)vec_s.elementAt(by2);
            ((n)((i)vec_s.elementAt(by2))).N = (byte)0;
            i2.b((byte)2);
            i i3 = i2;
            i3.j(((n)i3).L);
            if (i2.ag == GameMidlet.l.ag) {
                U = by2;
                break;
            }
            by2 = (byte)(by2 + 1);
        }
        this.ai();
        if (aB > 2) {
            fd.var_dq_a.bV();
        }
    }

    private static void aB() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag == GameMidlet.l.ag || i3.ag == -1) continue;
            vector.addElement(new G(i3.var_java_lang_String_a, 13, i2));
        }
        if (vector.size() == 1) {
            ((G)vector.elementAt(0)).aT();
        }
        dr.a().a(vector, 0);
    }

    public static void aC() {
        for (int i2 = 0; i2 < aB; ++i2) {
            ((i)s.vec_s.elementAt((int)i2)).var_boolean_g = false;
        }
    }

    public static void e(Graphics graphics) {
        for (int i2 = 0; i2 < vec_s.size(); ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag == -1 || i3.var_D_a == null) continue;
            i3.var_D_a.k(graphics);
        }
    }

    private static void as() {
        if (!var_boolean_u) {
            if (dp.var_boolean_al && an > GameMidlet.l.var_int_arr_b[3]) {
                r.a().an();
                return;
            }
            int n2 = 0;
            int n3 = 0;
            for (int i2 = 0; i2 < aB; ++i2) {
                i i3 = (i)vec_s.elementAt(i2);
                if (i3.ag == GameMidlet.l.ag || i3.ag == -1) continue;
                if (i3.var_boolean_g) {
                    ++n2;
                    continue;
                }
                ++n3;
            }
            if (n2 != 0 && n3 <= 0) {
                if (var_s_a == dL.var_dL_a) {
                    ((g)s.var_s_a).b = m;
                    ((g)s.var_s_a).c = null;
                } else {
                    fd.ev();
                }
                dF.di();
                A.a().aO();
                return;
            }
            fd.w(et.bS);
        }
    }

    public final void r(int n2) {
        i i2;
        if ((i2 = s.i_a(n2)) != null) {
            s.b(i2.var_java_lang_String_a + et.bT, 30, i2.ag);
            i2.ag = -1;
            i2.a("");
            i2.h(0);
            i2.var_boolean_g = false;
        }
        this.ai();
        if (var_boolean_u || var_boolean_v) {
            this.aj();
        }
    }

    @Override
    public final void d(String string) {
        if (!string.trim().equals("")) {
            A.a().e(string);
            s.a(GameMidlet.l.ag, string);
        }
    }

    @Override
    public final void void_c(int n2) {
        E.a().a(n2, this);
        super.void_c(n2);
    }

    public static boolean a(byte by2, byte by3) {
        if (T == by2 && O == by3) {
            return true;
        }
        return false;
    }

    private static void az() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < 3; ++i2) {
            vector.addElement(new G(et.p[i2], 15, i2));
        }
        dr.a().a(vector, 0);
    }

    protected void ad() {
        if (((n)s.i_a((int)GameMidlet.l.ag)).L != 1) {
            if (dp.var_boolean_al && an > GameMidlet.l.var_int_arr_b[3]) {
                r.a().an();
                return;
            }
            boolean bl2 = !((i)s.vec_s.elementAt((int)s.U)).var_boolean_g ? true : false;
            if (bl2) {
                aw = 100;
            }
            s.ar();
            fd.ev();
            A.a().a(bl2);
        }
    }

    public final void ax() {
        if (au == GameMidlet.l.ag) {
            if (((g)this).b != m) {
                ((g)this).b = i;
                s.i.k = et.ao;
            }
            int n2 = 1;
            for (int i2 = 0; i2 < aB; ++i2) {
                i i3 = (i)vec_s.elementAt(i2);
                if (i3.ag == -1) {
                    n2 = 0;
                    continue;
                }
                if (i3.ag == GameMidlet.l.ag || i3.var_boolean_g) continue;
                n2 = 0;
            }
            if (n2 != 0) {
                hk.iD();
            }
            if (n2 != 0 && fd.ia % 10 > 7) {
                s.i.k = "";
                return;
            }
            return;
        }
        if (!var_boolean_v) {
            ((g)this).b = l;
            s.l.k = et.ak;
            for (int i4 = 0; i4 < aB; ++i4) {
                i i5 = (i)vec_s.elementAt(i4);
                if (i5.ag != GameMidlet.l.ag) continue;
                if (!i5.var_boolean_g) {
                    hk.iE();
                    if (fd.ia % 10 <= 7) continue;
                    s.l.k = "";
                    continue;
                }
                s.l.k = et.al;
                ((g)this).b = aw == 0 ? l : null;
            }
        }
    }

    @Override
    public void void_b() {
        if (aw > 0) {
            aw -= 1;
        }
        if (!var_boolean_u) {
            ((g)this).a = var_G_h;
            f.a().l();
        }
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            i3.q();
        }
        if (var_D_b != null && var_D_b.c()) {
            var_D_b = null;
        }
    }

    public static void j(int n2, int n3) {
        if (n3 != 0) {
            if (!var_boolean_u) {
                n2 = s.int_b(n2);
                fd.b(n3, s.var_h_arr_b[s.d[n2]].H, s.var_h_arr_b[s.d[n2]].I, -1, -1);
                return;
            }
            i i2 = s.i_a(n2);
            fd.b(n3, i2.H, ((dE)i2).I, -1, -1);
        }
    }

    @Override
    public void S() {
        fd.er();
        super.S();
        var_s_a = this;
        hk.iB();
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 1: {
                Vector<G> vector = new Vector<G>();
                G g2 = new G(et.as, 10);
                G g3 = new G(et.at, 11);
                G g4 = new G(et.au, 12);
                vector.addElement(g2);
                if (dk.dR == 61) {
                    vector.addElement(g3);
                }
                vector.addElement(g4);
                dr.a().a(vector, 0);
                return;
            }
            case 2: {
                s.aA();
                return;
            }
            case 3: {
                s.aB();
                return;
            }
            case 4: {
                dw.a().a(var_s_a);
                return;
            }
            case 5: {
                this.ay();
                return;
            }
            default: {
                return;
            }
            case 10: {
                fd.var_dd_a.c(et.aH, 100, 1);
                return;
            }
            case 11: {
                s.az();
                return;
            }
            case 12: {
                fd.var_dd_a.c(et.au, 101, 3);
                return;
            }
            case 13: {
                if (n3 >= vec_s.size()) break;
                i i2 = (i)vec_s.elementAt(n3);
                dp.a();
                dp.h(i2);
                return;
            }
            case 14: {
                if (n3 < 0 || n3 >= vec_s.size()) break;
                i i3 = (i)vec_s.elementAt(n3);
                A.a().x(i3.ag);
                return;
            }
            case 15: {
                A.a().v(n3 + 2);
            }
        }
    }

    public static void b(String string, int n2, int n3) {
        if (n3 == -1) {
            if (var_D_b == null) {
                var_D_b = new D(n2, string, (byte)0);
                var_D_b.l(fd.ib, fd.ic - 20);
                return;
            }
            var_D_b.b(n2, string);
            return;
        }
        for (int i2 = 0; i2 < vec_s.size(); ++i2) {
            n n4 = (n)vec_s.elementAt(i2);
            if (n4.ag != n3) continue;
            if (n4.var_D_a == null) {
                n4.var_D_a = new D(n2, string, (byte)0);
                n4.var_D_a.l(n4.H, ((dE)n4).I - 45);
                continue;
            }
            n4.var_D_a.b(n2, string);
        }
    }

    @Override
    public void b(Graphics graphics) {
        fd.N(graphics);
        graphics.setClip(0, 0, fd.var_int_C, fd.aF + fd.fp);
        if (!var_boolean_u && !var_boolean_v) {
            fd.N(graphics);
            if (dI.aQ) {
                s.f(graphics);
                return;
            }
            graphics.setClip(0, 0, fd.var_int_C, fd.aF + fd.fp);
            graphics.setColor(0);
            graphics.fillRect(0, 0, fd.var_int_C, fd.aF + fd.fp);
            graphics.translate(-f.a().r, -f.a().s);
            fd.var_dk_a.x(graphics);
            if (fd.var_int_C > 150) {
                fd.d.a(graphics, ei.var_java_lang_String_p, f.a().r + fd.ib, f.a().s + fd.ic - g.f_j - g.f_j / 2 - 5, 2);
                fd.d.a(graphics, "P: " + T + " - B: " + O, f.a().r + fd.ib, f.a().s + fd.ic - g.f_j / 2 - 5, 2);
                fd.var_fc_g.a(graphics, an + et.java_lang_String_e(), f.a().r + fd.ib, f.a().s + fd.ic - 5 + g.f_j / 2, 2);
                s.e(graphics);
                return;
            }
        } else {
            s.f(graphics);
        }
    }

    private static void aA() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < aB; ++i2) {
            i i3 = (i)vec_s.elementAt(i2);
            if (i3.ag == GameMidlet.l.ag || i3.ag == -1) continue;
            vector.addElement(new G(i3.var_java_lang_String_d, 14, i2));
        }
        dr.a().a(vector, 0);
    }

    public final void av() {
        this.aj();
    }

    private static void au() {
        f.a().s = f.a().u = (dk.aC * dk.C * g.D - fd.aF) / 2;
        f.a().r = f.a().t = (dk.aB * dk.C * g.D - fd.var_int_C) / 2;
    }

    public final void c(String string) {
        ((g)this).a = null;
        ((g)this).b = null;
        fd.b(string, 50, null);
    }

    public static int int_b(int n2) {
        for (int i2 = 0; i2 < aB; ++i2) {
            if (((i)s.vec_s.elementAt((int)i2)).ag != n2) continue;
            return i2;
        }
        return -1;
    }

    @Override
    public final void i() {
        this.ay();
    }
}

