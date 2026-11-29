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

public final class ev
extends s {
    public static ev a;
    private byte[] C;
    private boolean by;
    private Vector aE;
    private int hA;
    private int hB;
    private boolean bw = false;
    private byte[] D;
    private static int hz;
    private boolean bx;
    private byte bM;
    private boolean bz;
    private G ae;
    private G af;
    private static int hy;
    public boolean bA;
    private Vector aF;
    private int dW;
    private int ch;
    private Vector aD;
    private byte bL;

    public ev() {
        this.hA = -1;
        this.bx = false;
        this.by = false;
        this.ch = 0;
        this.bz = false;
        this.bA = true;
        this.af = new G(et.aG, 20);
        this.ae = new G(et.aC, 21);
        this.dW();
    }

    static {
        v.a.setSeed(System.currentTimeMillis());
    }

    public final void a(int n2, int n3, boolean bl2) {
        if (bl2) {
            dF.di();
        }
        i i2 = s.i_a(n2);
        String string = i2.var_java_lang_String_a.equals("") ? et.av : et.aC;
        s.b(string, 60, i2.ag);
        this.as = n3;
        if (bl2) {
            this.aD = new Vector();
            this.bL = (byte)-1;
            this.C = new byte[0];
        }
        ((g)this).c = this.as == GameMidlet.l.ag ? (this.byte_arr_b().length == 0 ? this.ae : s.k) : null;
        s.var_long_b = System.currentTimeMillis() + (long)(s.av * 1000);
    }

    private void dW() {
        this.dW = fd.aF - fd.fp;
        if (fd.var_int_C < 150) {
            hy = 26;
            hz = 32;
            this.dW = fd.id - fd.fp - 10;
        } else {
            hy = 54;
            hz = 72;
        }
        if (g.D == 2) {
            hy = 144;
            hz = 194;
        }
        String[] stringArray = new String[13];
        stringArray[0] = "3";
        stringArray[1] = "4";
        stringArray[2] = "5";
        stringArray[3] = "6";
        stringArray[4] = "7";
        stringArray[5] = "8";
        stringArray[6] = "9";
        stringArray[7] = "10";
        stringArray[8] = "J";
        stringArray[9] = "Q";
        stringArray[10] = "K";
        stringArray[11] = "A";
        stringArray[12] = "Heo";
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected final void af() {
        block25: {
            super.af();
            int var1_1 = 0;
            if (this.bz) {
                var1_1 = 0;
                for (int var2_2 = 0; var2_2 < this.D.length; ++var2_2) {
                    if (this.D[var2_2] != 0) continue;
                    var1_1 = 1;
                }
                if (var1_1 == 0) {
                    s.a(GameMidlet.l.ag, et.aS);
                    return;
                }
                this.bz = false;
            }
            if (this.aD == null || this.aD.size() == 0) break block25;
            int var2_2 = this.bL;
            byte[] var3_3 = this.C;
            int var4_4 = this.bM;
            byte[] var5_5 = this.D;
            switch (var2_2) {
                case -1: {
                    if (var4_4 != -1) {
                        var1_1 = 1;
                        break;
                    }
                }
                case 0: {
                    if (var4_4 == 0 && var5_5[0] > var3_3[0]) {
                        var1_1 = 1;
                        break;
                    }
                    if (var3_3[0] / 4 == 12 && (var4_4 == 4 || var4_4 == 5 || var4_4 == 6)) {
                        var1_1 = 1;
                        break;
                    }
                    var1_1 = 0;
                    break;
                }
                case 1: {
                    if (var4_4 == 1 && var5_5.length == var3_3.length && var5_5[var5_5.length - 1] > var3_3[var3_3.length - 1]) {
                        var1_1 = 1;
                        break;
                    }
                    var1_1 = 0;
                    break;
                }
                case 2: {
                    if (var4_4 == 2 && var5_5[1] > var3_3[1]) {
                        var1_1 = 1;
                        break;
                    }
                    if (var3_3[0] / 4 == 12 && (var4_4 == 6 || var4_4 == 5)) {
                        var1_1 = 1;
                        break;
                    }
                    var1_1 = 0;
                    break;
                }
                case 3: {
                    if (var4_4 == 3 && var5_5[2] > var3_3[2]) {
                        var1_1 = 1;
                        break;
                    }
                    var1_1 = 0;
                    break;
                }
                case 4: {
                    if (var4_4 == 4 && var5_5[5] > var3_3[5] || var4_4 == 6 || var4_4 == 5) {
                        var1_1 = 1;
                        break;
                    }
                    var1_1 = 0;
                    break;
                }
                case 5: {
                    if (var4_4 == 5 && var5_5[7] > var3_3[7]) {
                        var1_1 = 1;
                        break;
                    }
                    var1_1 = 0;
                    break;
                }
                case 6: {
                    if (var4_4 == 6 && var5_5[3] > var3_3[3] || var4_4 == 5) {
                        var1_1 = 1;
                        break;
                    }
                }
                default: {
                    var1_1 = 0;
                }
            }
            if (var1_1 == 0) {
                s.a(GameMidlet.l.ag, et.aT);
                return;
            }
        }
        A.a().j(this.D);
        this.as = -1;
        ((g)this).c = null;
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        super.paint(graphics);
    }

    @Override
    public final void at() {
        System.out.println("resetCard");
        this.aD = new Vector();
        this.bL = (byte)-1;
        this.C = new byte[0];
        this.at = -1;
        this.D = new byte[0];
        this.bM = (byte)-1;
        this.as = -1;
        this.aE = new Vector();
        super.at();
    }

    private void I(Graphics graphics) {
        if (this.aE != null && this.aE.size() != 0) {
            int n2 = this.aE.size();
            int n3 = (fd.var_int_C - 60) / n2 + 1;
            if (n3 > 12) {
                n3 = 12;
            }
            int n4 = fd.ib - (n3 * n2 >> 1) + 6;
            int n5 = (fd.aF + fd.fp) / 2;
            for (int i2 = 0; i2 < n2; ++i2) {
                x x2 = (x)this.aE.elementAt(i2);
                ((x)this.aE.elementAt(i2)).H = n4;
                x2.I = n5;
                n4 += n3 * g.D;
                if (fd.var_int_C < 150) {
                    x2.a(graphics, false);
                    continue;
                }
                if (i2 == n2 - 1) {
                    x2.j(graphics);
                    continue;
                }
                x2.h(graphics);
            }
        }
    }

    private void e(boolean bl2) {
        int n2;
        if (this.aF.size() > 0 && !bl2) {
            n2 = 12;
            if (fd.var_boolean_bP && (n2 = (fd.var_int_C - hy / 2) / this.aF.size()) > hy / 3 << 1) {
                n2 = hy / 3 << 1;
            }
            this.ax = (fd.var_int_C - 60) / this.aF.size() + 1;
            if (this.ax > n2) {
                this.ax = n2;
            }
            if (this.ax < 9) {
                this.ax = 9;
            }
            if (fd.var_boolean_bP) {
                this.ax = n2;
            }
            this.hB = (fd.var_int_C - (this.ax * this.aF.size() + (hy - this.ax)) >> 1) + hy / 2;
            if (this.hB < hy / 2) {
                this.hB = hy / 2;
            }
        }
        n2 = this.aF.size();
        int n3 = this.hB;
        for (int i2 = 0; i2 < n2; ++i2) {
            x x2 = (x)this.aF.elementAt(i2);
            int n4 = 0;
            if (x2.E) {
                n4 = -8 * (fd.ii + 1);
            }
            int n5 = this.dW + n4;
            x2.t = n3;
            x2.u = n5;
            x2.c = v.a(x2.H, x2.I, x2.t, x2.u);
            if (i2 == this.hA && !fd.var_boolean_bP) {
                x2.u += 8 * (fd.ii + 1);
            }
            n3 += this.ax;
            if (!bl2) continue;
            x2.H = x2.t;
            x2.I = x2.u;
        }
    }

    public final void u(String string) {
        s.b(string, 100, GameMidlet.l.ag);
        this.as = GameMidlet.l.ag;
    }

    @Override
    public final void aw() {
        this.at();
        super.aw();
    }

    public static void dY() {
        s.w = true;
    }

    private void y(int n2) {
        if (this.hA == -1) {
            this.at += n2;
            if (this.at >= this.aF.size()) {
                this.at = 0;
            }
            if (this.at < 0) {
                this.at = this.aF.size() - 1;
                return;
            }
        } else {
            if (this.hA > 0 || this.hA < this.aF.size() - 1) {
                x x2 = (x)this.aF.elementAt(this.hA + n2);
                this.aF.setElementAt(this.aF.elementAt(this.hA), this.hA + n2);
                this.aF.setElementAt(x2, this.hA);
                this.hA += n2;
                this.at = this.hA;
            }
            this.e(true);
        }
    }

    public final void a(int n2, byte[] byArray) {
        i i2 = s.i_a(n2);
        y.i(byArray);
        this.aE = new Vector();
        for (int i3 = 0; i3 < byArray.length; ++i3) {
            this.aE.addElement(new x(byArray[i3]));
        }
        if (i2 != null && i2.ag == n2 && this.aF != null) {
            this.aF.removeAllElements();
        }
    }

    @Override
    public final void void_b() {
        int n2;
        super.void_b();
        if (s.var_boolean_u && this.aF != null && this.aF.size() > 0) {
            x x2;
            for (int i2 = this.aF.size() - 1; i2 >= 0 && (n2 = (x2 = (x)this.aF.elementAt(i2)).c()) != 1; --i2) {
                if (n2 != -1) continue;
                x2.z = false;
            }
        }
        if (s.var_long_b != 0L && (s.c = System.currentTimeMillis()) > s.var_long_b) {
            if (this.as == GameMidlet.l.ag) {
                A.a().aL();
                this.as = -1;
            }
            s.var_long_b = 0L;
        }
        if (!s.var_boolean_u && !s.var_boolean_v) {
            this.ax();
            ((g)this).c = null;
            return;
        }
        if (this.hA != -1) {
            ((g)this).a = null;
            ((g)this).c = null;
            if (fd.ii == 0) {
                ((g)this).b = this.af;
                return;
            }
        } else {
            if (s.w) {
                ((g)this).a = null;
                ((g)this).b = s.j;
                ((g)this).c = null;
            } else if (this.as == GameMidlet.l.ag) {
                ((g)this).c = this.ae;
                ((g)this).b = this.byte_arr_b().length > 0 ? (this.bM != -1 ? s.k : null) : null;
            } else {
                ((g)this).c = null;
                ((g)this).b = null;
            }
            ev ev2 = this;
            if (this.aD != null && this.bw) {
                for (int i3 = 0; i3 < ev2.aD.size(); ++i3) {
                    x x3 = (x)ev2.aD.elementAt(i3);
                    if (x3 == null) continue;
                    n2 = x3.c();
                    if (i3 != ev2.aD.size() - 1 || n2 != 0) continue;
                    ev2.bw = false;
                }
            }
        }
    }

    public static void a(int n2, byte by2, int n3, int n4) {
        i i2;
        if ((i2 = s.i_a(n2)) != null) {
            i2.var_boolean_g = false;
            if ((n4 += i2.O) < 0) {
                n4 = 0;
            }
            i2.h(n4);
            i i3 = i2;
            i3.f(i3.int_b() + n3);
            if (i2.ag == GameMidlet.l.ag) {
                GameMidlet.l.f(i2.int_b());
            }
        }
        s.a(n2, et.aX + (by2 + 1));
    }

    public final void a(int n2, byte by2, Vector vector) {
        int n3;
        dF.di();
        this.dW();
        super.aD();
        s.var_boolean_u = true;
        this.bz = false;
        if (this.bA && n2 == GameMidlet.l.ag) {
            for (n3 = 0; n3 < vector.size(); ++n3) {
                if (((x)vector.elementAt((int)n3)).Z != 0) continue;
                this.bz = true;
                break;
            }
        }
        this.aE = null;
        this.aD = new Vector();
        this.bL = (byte)-1;
        this.C = new byte[0];
        s.w = false;
        this.aF = vector;
        ev.k(vector);
        for (n3 = 0; n3 < this.aF.size(); ++n3) {
            x x2 = (x)this.aF.elementAt(n3);
            ((x)this.aF.elementAt(n3)).H = fd.ib;
            x2.I = (fd.aF + fd.fp) / 2;
            x2.z = true;
        }
        for (int i2 = 0; i2 < s.aB; ++i2) {
            s.vec_s.elementAt(i2);
        }
        s.av = by2;
        s.var_long_b = System.currentTimeMillis() + (long)(by2 * 1000);
        if (n2 == GameMidlet.l.ag) {
            ((g)this).c = this.ae;
        }
        i i3 = s.i_a(n2);
        s.b(i3.var_java_lang_String_a + et.aV, 20, i3.ag);
        this.bL = (byte)-1;
        this.C = new byte[0];
        this.at = 2;
        this.as = n2;
        this.aj();
        this.e(false);
    }

    private void H(Graphics graphics) {
        if (s.var_boolean_u && this.aF != null && this.aF.size() > 0) {
            int n2 = this.aF.size();
            int n3 = 0;
            int n4 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                x x2 = (x)this.aF.elementAt(i2);
                x x3 = new x((byte)-1, false);
                new x((byte)-1, false).H = x2.H;
                x3.I = x2.I;
                if (!x2.z) {
                    x3 = (x)this.aF.elementAt(i2);
                }
                if (fd.var_int_C < 150) {
                    x3.a(graphics, false);
                } else if (!(i2 == n2 - 1 || i2 == this.hA || x2.E || i2 == this.hA - 1 || x3 != null && x3.E)) {
                    if (this.ax <= 14 && x3.H == x3.t && x3.I == x3.u) {
                        x3.h(graphics);
                    } else {
                        x3.i(graphics);
                    }
                } else {
                    x3.j(graphics);
                }
                if (i2 == this.at) {
                    n4 = x3.I - hz / 2 - 2 + (fd.ia % 10 > 4 ? 2 : 0);
                    n3 = x3.H - hy / 2 + 5 * g.D;
                }
                if (fd.ii != 0 || i2 != this.hA || fd.ia % 10 <= 6 || g.D != 1) continue;
                dM.B.a(0, x2.H - 40, x2.I - 30, 0, graphics);
                dM.B.a(0, x2.H - 10, x2.I - 30, 3, graphics);
            }
            if (fd.ii == 0) {
                dx.a().var_aT_x.a(0, n3, n4, 0, 33, graphics);
            }
        }
    }

    @Override
    public final void d(Graphics graphics) {
        for (int i2 = 0; i2 < s.aB; ++i2) {
            i i3 = (i)s.vec_s.elementAt(i2);
            if (i3.ag == -1) continue;
            if (i3.ag != GameMidlet.l.ag || !s.var_boolean_u) {
                i3.a(graphics, i3.H, ((dE)i3).I, false);
            }
            i3.a(graphics, i3.H, ((dE)i3).I);
            s.a(graphics, i3.H, ((dE)i3).I - 50, 3, i3);
        }
    }

    @Override
    public final void b(Graphics graphics) {
        int n2;
        ev ev2;
        Graphics graphics2;
        super.b(graphics);
        this.d(graphics);
        if ((s.var_boolean_u || s.var_boolean_v) && this.aD != null && this.aD.size() != 0) {
            graphics2 = graphics;
            ev2 = this;
            n2 = this.aD.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                x x2 = (x)ev2.aD.elementAt(i2);
                if (fd.var_int_C < 150) {
                    x2.a(graphics2, false);
                    continue;
                }
                if (i2 == n2 - 1) {
                    x2.j(graphics2);
                    continue;
                }
                x2.h(graphics2);
            }
            if (!this.bw) {
                this.bw = true;
            }
        }
        if (s.var_boolean_u || s.var_boolean_v) {
            graphics2 = graphics;
            ev2 = this;
            for (n2 = 0; n2 < 4; ++n2) {
                i i3 = (i)s.vec_s.elementAt(n2);
                if (i3.ag == -1) continue;
                int n3 = 0;
                int n4 = 0;
                if (s.d[n2] == 2) {
                    n3 = -80;
                }
                if (s.d[n2] == 1) {
                    n4 = -10;
                } else if (s.d[n2] == 3) {
                    n4 = 10;
                }
                if (fd.var_int_C > 160) {
                    fd.var_fc_g.a(graphics2, i3.int_b() + " " + et.java_lang_String_e(), s.var_h_arr_b[s.d[n2]].H + n4, s.var_h_arr_b[s.d[n2]].I + 5 + n3, s.var_h_arr_b[s.d[n2]].J);
                }
                if (i3.ag != ev2.as || ((g)ev2).b == s.j) continue;
                String string = "";
                if (s.var_long_b != 0L) {
                    long l2 = (s.c - s.var_long_b) / 1000L;
                    string = string + -l2;
                }
                int n5 = s.var_h_arr_b[s.d[n2]].H;
                int n6 = s.var_h_arr_b[s.d[n2]].I + 13 * g.D;
                if (s.d[n2] == 2) {
                    n6 = ev2.dW - hz / 2 - 20 * g.D;
                }
                dM.c(n5 - 10 * g.D, n6, 20 * g.D, g.f_j, 16776365, graphics2);
                graphics2.setColor(332544);
                graphics2.drawRect(n5 - 10 * g.D, n6, 20 * g.D, (int)g.f_j);
                fd.d.a(graphics2, string, n5, n6 + 1, 2);
            }
        }
        if (s.var_boolean_u) {
            this.H(graphics);
        }
        if (s.var_boolean_u || s.var_boolean_v) {
            this.I(graphics);
        }
        s.e(graphics);
        fd.N(graphics);
    }

    private void i(boolean bl2) {
        ((x)this.aF.elementAt((int)this.at)).E = bl2;
        this.D = this.byte_arr_b();
        this.bM = y.a(this.D);
        this.e(false);
    }

    public final void a(int n2, byte[] byArray, int n3) {
        this.bz = false;
        if (n2 != -1) {
            int n4;
            int n5 = s.int_b(n2);
            int n6 = s.d[n5];
            byte[] byArray2 = byArray;
            ev ev2 = this;
            int n7 = 0;
            int n8 = 0;
            switch (n6) {
                case 0: {
                    n7 = fd.ib;
                    n8 = -27;
                    break;
                }
                case 1: {
                    n7 = -10;
                    n8 = (fd.aF + fd.fp) / 2 - 20;
                    break;
                }
                case 2: {
                    n7 = fd.ib;
                    n8 = fd.aF + fd.fp - 20;
                    block6: for (n6 = this.aF.size() - 1; n6 >= 0; --n6) {
                        x x2 = (x)ev2.aF.elementAt(n6);
                        for (n4 = 0; n4 < byArray2.length; ++n4) {
                            if (x2.Z != byArray2[n4]) continue;
                            n7 = x2.H;
                            n8 = x2.I;
                            continue block6;
                        }
                    }
                    break;
                }
                case 3: {
                    n7 = fd.var_int_C + 10;
                    n8 = (fd.aF + fd.fp) / 2 - 20;
                }
            }
            n6 = fd.ib + v.a.nextInt(20);
            int n9 = fd.aF / 2 - 20 * g.D + v.a.nextInt(25);
            n4 = byArray2.length;
            int n10 = (fd.var_int_C - 60) / n4 + 1;
            if (n10 > 12) {
                n10 = 12;
            }
            int n11 = (n10 * n4 >> 1) + 6;
            ev2.bw = true;
            ev2.aD = new Vector();
            ev2.C = byArray2;
            for (int i2 = 0; i2 < n4; ++i2) {
                x x3 = new x(byArray2[i2]);
                new x(byArray2[i2]).H = n7 + i2 * ev2.ax;
                x3.I = n8;
                x3.t = n6 - n11;
                x3.u = n9;
                n11 -= n10 * g.D;
                ev2.aD.addElement(x3);
            }
            ev2.bL = y.a(ev2.C);
        }
        if (n2 == GameMidlet.l.ag) {
            this.p(byArray);
            this.at = 0;
            this.e(false);
        }
        this.as = n3;
        ((g)this).c = this.as == GameMidlet.l.ag ? (this.byte_arr_b().length == 0 ? this.ae : s.k) : null;
        if (s.av == 0) {
            s.av = 30;
        }
        s.var_long_b = System.currentTimeMillis() + (long)(s.av * 1000);
    }

    private void dX() {
        ((x)this.aF.elementAt((int)this.at)).E = !((x)this.aF.elementAt((int)this.at)).E ? true : false;
        this.D = this.byte_arr_b();
        this.bM = y.a(this.D);
        if (this.bM != -1) {
            s.b(et.K[this.bM], 10, -1);
        }
        this.e(false);
    }

    public static ev a() {
        if (a == null) {
            a = new ev();
            return a;
        }
        return a;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 20: {
                this.hA = -1;
                break;
            }
            case 21: {
                fd.d(et.aR, 70);
                break;
            }
            case 70: {
                this.as = -1;
                this.bz = false;
                A.a().aL();
                fd.eu();
            }
        }
        super.d(n2, n3);
    }

    private static void k(Vector vector) {
        int n2 = vector.size();
        for (int i2 = 0; i2 < n2 - 1; ++i2) {
            for (int i3 = i2 + 1; i3 < n2; ++i3) {
                x x2 = (x)vector.elementAt(i2);
                x x3 = (x)vector.elementAt(i3);
                if (x2.Z <= x3.Z) continue;
                Object e2 = vector.elementAt(i3);
                Vector vector2 = vector;
                vector2.setElementAt(vector2.elementAt(i2), i3);
                vector.setElementAt(e2, i2);
            }
        }
    }

    private byte[] byte_arr_b() {
        Object object;
        int n2;
        Vector<x> vector = new Vector<x>();
        int n3 = this.aF.size();
        for (n2 = 0; n2 < n3; ++n2) {
            x x2 = (x)this.aF.elementAt(n2);
            if (!x2.E) continue;
            vector.addElement(x2);
        }
        n2 = vector.size();
        byte[] objArr = new byte[n2];
        for (n3 = 0; n3 < n2; ++n3) {
            objArr[n3] = ((x)vector.elementAt((int)n3)).Z;
        }
        y.i(objArr);
        return objArr;
    }

    @Override
    public final void U() {
        super.U();
        this.dW();
        if (s.var_boolean_u) {
            this.e(false);
        }
        this.aD = null;
    }

    public static void j(boolean bl2) {
        dF.di();
        s.var_boolean_u = false;
    }

    @Override
    public final void p() {
        super.p();
        if (s.var_boolean_u) {
            int n2 = this.aF.size();
            if (this.aF != null && n2 > 0) {
                if (fd.aj && fd.a(this.hB - hy / 2, this.dW - hz / 2 - 30, this.ax * (n2 - 1) + hy, hz + 15)) {
                    this.by = true;
                    fd.aj = false;
                    this.ch = (fd.hZ - (this.hB - hy / 2)) / this.ax;
                    this.bx = true;
                    this.at = this.ch;
                }
                if (this.by) {
                    n2 = fd.int_q();
                    int n3 = fd.int_r();
                    if (fd.bI) {
                        if (n3 > 10) {
                            this.i(true);
                        } else if (n3 < -10) {
                            this.i(false);
                        } else if (v.h(n2) > 10) {
                            if (this.bx) {
                                this.hA = this.at;
                            }
                            this.bx = false;
                            int n4 = (fd.hX - (this.hB - hy / 2)) / this.ax;
                            if (this.at != n4) {
                                if (this.hA != -1) {
                                    if (n4 < this.hA) {
                                        this.y(-1);
                                    } else if (n4 > this.hA) {
                                        this.y(1);
                                    }
                                    this.at = this.hA;
                                    this.bx = true;
                                    return;
                                }
                                this.bx = false;
                            }
                            this.at = n4;
                            if (this.at < 0) {
                                this.at = 0;
                            }
                            if (this.at >= this.aF.size()) {
                                this.at = this.aF.size() - 1;
                            }
                            this.e(true);
                        }
                    }
                    if (fd.bJ) {
                        this.by = false;
                        this.hA = -1;
                        if (v.h(n2) <= 10 && v.h(n3) <= 10) {
                            ev ev2 = this;
                            ev2.i(!((x)ev2.aF.elementAt((int)this.at)).E);
                        }
                    }
                }
            }
            if (fd.k(6)) {
                this.y(1);
            } else if (fd.k(4)) {
                this.y(-1);
            }
            if (fd.k(2)) {
                if (this.hA != -1) {
                    this.hA = -1;
                    this.e(true);
                    return;
                }
                this.dX();
                this.e(true);
            }
            if (fd.k(8)) {
                if (((x)this.aF.elementAt((int)this.at)).E) {
                    this.dX();
                    this.e(true);
                    return;
                }
                this.hA = this.at;
                this.e(true);
            }
        }
    }

    private void p(byte[] byArray) {
        for (int i2 = this.aF.size() - 1; i2 >= 0; --i2) {
            x x2 = (x)this.aF.elementAt(i2);
            for (int i3 = 0; i3 < byArray.length; ++i3) {
                if (x2.Z != byArray[i3]) continue;
                this.aF.removeElementAt(i2);
            }
        }
    }
}

