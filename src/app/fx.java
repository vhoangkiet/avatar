package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public final class fx {
    static {
    }

    public static void fp() {
        fk.U();
    }

    public static boolean f(String string) {
        if (fF.b(string)) {
            return true;
        }
        fh fh2 = fi.b();
        if (fh2 != null && fh2.t()) {
            fh2.boolean_b(string);
            return true;
        }
        return false;
    }

    public static void fm() {
        if (fi.b() instanceof hs) {
            hs.C.fR();
        }
    }

    public static void H(String string) {
        fn.D(string);
    }

    public static void fn() {
        fh fh2;
        if ((fh2 = fi.b()) != null) {
            fh2.eD();
        }
        fH.fz();
    }

    static void fr() {
        i i2;
        if ((i2 = GameMidlet.l) != null) {
            fS.ba(i2.var_int_arr_b[0]);
        }
    }

    public static void r(byte[] byArray) {
        fn.q(byArray);
    }

    public static void fs() {
        fr.B("MẤT KẾT NỐI server game, 16 s sau vào lại");
        hu.iX();
        hy.iX();
        fQ.d(16000L);
    }

    public static void G(String string) {
        fh fh2;
        if ((fh2 = fi.b()) != null) {
            fr.B("CHỮ NỔI ".concat(String.valueOf(string)));
            fh2.A(string);
        }
    }

    public static void k(String string, String string2) {
        fh fh2;
        if ((fh2 = fi.b()) != null && string != null && string2 != null) {
            fh2.j(string, string2);
        }
    }

    public static void ft() {
        fr.B("KẾT NỐI HỎNG, 16 s sau thử lại");
        hu.iX();
        hy.iX();
        fQ.d(16000L);
    }

    public static boolean a(Vector vector) {
        if (fH.b(vector)) {
            return true;
        }
        fh fh2 = fi.b();
        if (fh2 instanceof hz && ((hz)fh2).d(vector)) {
            return true;
        }
        return false;
    }

    public static void l(Vector vector) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            i i3 = (i)vector.elementAt(i2);
            fO.e(i3.var_java_lang_String_a, i3.ag);
            if (i3.ag < 2000000000 || !"tho.kim.hoan".equals(i3.var_java_lang_String_a)) continue;
            gT.jm = i3.ag;
            gT.lE = i3.H;
            gT.lF = ((dE)i3).I;
            hl.jm = i3.ag;
            hl.lE = i3.H;
            hl.lF = ((dE)i3).I;
        }
    }

    public static void i(int n2, String string) {
        fh fh2;
        if (n2 < 2000000000) {
            hS.u(n2, string);
        }
        if ((fh2 = fi.b()) != null && n2 >= 2000000000) {
            fh2.h(n2, string);
        }
    }

    public static void fo() {
        fx.fp();
        fq.eZ();
        fQ.eZ();
        i i2 = GameMidlet.l;
        fS.a(i2.ag, i2.var_java_lang_String_a, i2.var_int_arr_b[0]);
        gj.X(i2.var_java_lang_String_a);
        fi.eM();
    }

    public static boolean e(String string) {
        boolean bl2;
        if (gA.n(string)) {
            fr.B("HỘP (Nông trại chuyển acc nuốt) ".concat(String.valueOf(string)));
            return true;
        }
        if (hy.s(string)) {
            fr.B("HỘP (Auto Nâng cấp nuốt) ".concat(String.valueOf(string)));
            return true;
        }
        if (fF.b(string)) {
            fr.B("HỘP (bộ điều phối nuốt) ".concat(String.valueOf(string)));
            return true;
        }
        fh fh2 = fi.b();
        boolean bl3 = bl2 = fh2 != null && fi.bT && string != null ? fh2.boolean_b(string) : false;
        if (fh2 != null) {
            fr.B("HỘP " + (bl2 ? "(nuốt) " : "") + string);
        }
        return bl2;
    }

    public static boolean b(int n2, int n3, int n4, String string) {
        fh fh2;
        if ((fh2 = fi.b()) != null && fh2.a(n2, n3, n4, string)) {
            return true;
        }
        return false;
    }

    static void fq() {
        i i2;
        if ((i2 = GameMidlet.l) != null) {
            fS.aZ(i2.var_int_arr_b[0]);
        }
    }

    public static boolean a(int n2, byte by2, String string, fl fl2) {
        fh fh2 = fi.b();
        boolean bl2 = fl2 != null && fh2 != null && fh2.boolean_u() && fo.A() ? true : false;
        fr.B("NHẬP id=" + n2 + " type=" + by2 + " \"" + string + "\"" + (fl2 != null ? " ảnh " + fl2.ir + "x" + fl2.is : "") + " auto=" + fh2 + " tựgiải=" + bl2);
        if (bl2) {
            fh2.var_fl_a = fl2;
            fH.a.fR();
            fH.d.fR();
            return true;
        }
        if (fh2 != null && fh2.a(n2, by2, string)) {
            return true;
        }
        return false;
    }

}

