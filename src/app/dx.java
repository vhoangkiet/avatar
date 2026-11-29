package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.TextField
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

public final class dx
extends dF {
    private byte be;
    public aT var_aT_x;
    public static byte bh;
    private static Image var_javax_microedition_lcdui_Image_y;
    public static be var_be_d;
    public static boolean f_aL;
    private static int aO;
    private static int var_int_y;
    private Vector ap;
    private byte bf;
    private static Vector aq;
    public int aS;
    boolean aM;
    private static int aN;
    private boolean J;
    public G P;
    public cd a;
    private static int A;
    public static dx b;
    private int bS;
    private static aT var_aT_y;
    private static int aE;
    private long u;
    public static int aR;
    public static String m;
    private int eW;
    public static int aP;
    private aT o;
    private static Image var_javax_microedition_lcdui_Image_x;
    private byte bg = (byte)16;
    private static int var_int_x;
    private int eX;
    private static int z;
    private G Q;
    public int I;
    public int H;
    private int bV;
    public static Image[] f_g;
    private long var_long_d;
    private int bT;
    private int eV;
    private byte[] w;
    private static int aQ;

    public dx() {
        this.aM = false;
        aL.i(et.bx);
        this.var_aT_x = aT.a("up", 13 * g.D, 11 * g.D);
        aL.h();
        aL.i(et.bw);
        var_javax_microedition_lcdui_Image_x = aL.a("sIc");
        var_javax_microedition_lcdui_Image_y = aL.a("b_p");
        aL.h();
        ((g)this).a = this.P = new G(et.ad, 0);
    }

    static {
        f_aL = false;
        f_g = new Image[2];
        aq = new Vector();
    }

    private static void n() {
        if (aO < 0) {
            aO = 0;
        }
        if (aO > aE) {
            aO = aE;
        }
        if (aQ < 0) {
            aQ = 0;
        }
        if (aQ > aN) {
            aQ = aN;
        }
    }

    public static void cg() {
        aJ.f_f = "e";
        eb.m = "f";
        dl.var_java_lang_String_G = "a";
        dp.J = fd.a(m, -2);
    }

    public final void a(byte by2, String string, String string2, String string3) {
        System.out.println("onRegisterByEmail: " + string2 + "   " + string3);
        if (by2 == 0) {
            var_be_d = new cn(this, string);
            return;
        }
        if (by2 == 1) {
            var_be_d = new cm(this, string);
            return;
        }
        if (by2 == 2) {
            dl.a().c.t(string2);
            dl.a().d.t(string3);
            dl.a().cx();
            fd.w("\u0110\u0103ng k\u00fd th\u00e0nh c\u00f4ng.");
            var_be_d = null;
        }
    }

    public static dx a() {
        if (b == null) {
            b = new dx();
            return b;
        }
        return b;
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 1: {
                dK.a().S();
                return;
            }
            case 2: {
                aY.a().b((byte)6, "");
                return;
            }
            case 3: {
                dp.a().cS();
                return;
            }
            case 4: {
                Form form = new Form(et.dy);
                TextField textField = new TextField(et.dz, "", 50, 3);
                form.append((Item)textField);
                form.append(et.dA);
                Command command = new Command(et.aA, 4, 1);
                form.addCommand(command);
                Command command2 = new Command(et.ae, 2, 1);
                form.addCommand(command2);
                form.setCommandListener((CommandListener)new dy(this, command, textField));
                Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent((Displayable)form);
                return;
            }
            case 5: {
                aY.a().b((byte)3, null);
                return;
            }
            case 6: {
                dp.a().cT();
                return;
            }
            case 7: {
                eB.em();
                fd.var_eB_b = new eB();
                fd.var_eB_b.ee();
                ((g)this).a = null;
            }
        }
    }

    @Override
    public final void S() {
        super.S();
        if (!aW.al) {
            fd.eu();
        }
        if (dk.dV != -1) {
            fd.eu();
        }
        ((g)this).a = this.P;
        if (fd.bQ) {
            fd.var_eB_b = new eB();
            fd.var_eB_b.ee();
            ((g)this).a = null;
        } else if (dF.fo > 0 && bh == 1) {
            dw.a().a(fd.var_dF_e);
        }
        if (fd.cfr_renamed_1 == 0) {
            fd.cfr_renamed_1 = 1;
        }
        fd.aG.removeAllElements();
        this.dd();
        dp.eC = -1;
    }

    @Override
    public final void i() {
        if (!f_aL && fd.var_dF_e != em.var_em_a) {
            dp.a().S();
            var_aT_y = null;
            return;
        }
        dp.a().cT();
    }

    @Override
    public final void p() {
        ++this.var_long_d;
        if (fd.var_eB_b == null || !eB.bE) {
            super.p();
        }
        this.aM = false;
        if (fd.a(0, 0, fd.var_int_C, fd.aF)) {
            ec ec2;
            int n2;
            int n3 = fd.int_q();
            int n4 = fd.int_r();
            if (fd.var_eB_b == null && fd.aj) {
                fd.aj = false;
                for (n2 = 0; n2 < this.ap.size(); ++n2) {
                    ec2 = (ec)this.ap.elementAt(n2);
                    if (!fd.a(this.H + ec2.bu * this.bg + this.bg / 2 - 24 * g.D - aR, this.I + ec2.bv * this.bg - 56 * g.D - aP, 48 * g.D, 56 * g.D)) continue;
                    this.aS = n2;
                    return;
                }
            }
            if (fd.bI) {
                if (fd.ia % 3 == 0) {
                    this.bV = fd.hY;
                    this.eX = fd.hX;
                    this.u = this.var_long_d;
                }
                this.bT = 0;
                this.eV = 0;
                if (!this.J) {
                    this.J = true;
                    this.bS = aR;
                    this.eW = aP;
                }
                aO = this.eW + n4;
                aQ = this.bS + n3;
                dx.n();
                aP = aO;
                aR = aQ;
            }
            if (fd.bJ) {
                n2 = (int)(this.var_long_d - this.u);
                int n5 = this.bV - fd.hY;
                if (n2 < 10) {
                    if (aO >= 0 && aO < aE) {
                        this.bT = n5 / n2 * 10;
                    }
                    n5 = this.eX - fd.hX;
                    if (aQ >= 0 && aQ < aN) {
                        this.eV = n5 / n2 * 10;
                    }
                }
                this.u = -1L;
                this.J = false;
                if (v.h(n3) < 10 && v.h(n4) < 10) {
                    ec2 = (ec)this.ap.elementAt(this.aS);
                    if (fd.a(this.H + ec2.bu * this.bg + this.bg / 2 - 24 * g.D - aR, this.I + ec2.bv * this.bg - 56 * g.D - aP, 48 * g.D, 56 * g.D)) {
                        this.Q.aT();
                        return;
                    }
                    aQ = fd.hX + aR - fd.ib;
                    aO = fd.hY + aP - fd.ic;
                    dx.n();
                }
            }
        }
        if (this.a == null) {
            if (!fd.k(2) && !fd.k(4)) {
                if (fd.k(8) || fd.k(6)) {
                    this.aS += 1;
                    if (this.aS >= this.ap.size()) {
                        this.aS = 0;
                    }
                    this.aM = true;
                }
            } else {
                this.aS -= 1;
                if (this.aS < 0) {
                    this.aS = this.ap.size() - 1;
                }
                this.aM = true;
            }
        } else if (fd.var_eB_b == null) {
            this.a.aT();
        }
        if (this.aM) {
            this.dd();
        }
    }

    public final void dc() {
        this.H = (fd.var_int_C - this.be * this.bg) / 2;
        this.I = (fd.id - fd.fp - this.bf * this.bg) / 2;
        if (this.H < 0) {
            this.H = 0;
        }
        if (this.I < 0) {
            this.I = 0;
        }
        aN = this.be * this.bg - fd.var_int_C;
        aE = this.bf * this.bg - fd.id;
        if (aN < 0) {
            aR = 0;
            aN = 0;
        }
        if (aE < 0) {
            aP = 0;
            aE = 0;
        }
    }

    @Override
    public final void b(Graphics graphics) {
        Object object;
        int n2;
        int n3;
        fd.N(graphics);
        graphics.setColor(0);
        graphics.fillRect(0, 0, fd.var_int_C, fd.id);
        graphics.translate(this.H, this.I);
        graphics.translate(-aR, -aP);
        for (n3 = 0; n3 < this.w.length; ++n3) {
            byte by2 = this.w[n3];
            n2 = by2 / this.o.cY;
            this.o.b(n2, by2 % this.o.cY, n3 % this.be * this.bg, n3 / this.be * this.bg, graphics);
        }
        for (n3 = 0; n3 < this.ap.size(); ++n3) {
            ec ec2 = (ec)this.ap.elementAt(n3);
            if (n3 == this.aS) {
                graphics.drawImage(var_javax_microedition_lcdui_Image_y, ec2.bu * this.bg + this.bg / 2, ec2.bv * this.bg, 33);
                if (f_aL) {
                    var_aT_y.a(n3, ec2.bu * this.bg + this.bg / 2, ec2.bv * this.bg - 12 * g.D, 0, 33, graphics);
                    continue;
                }
                j.b(graphics, ec2.aM, ec2.bu * this.bg + this.bg / 2, ec2.bv * this.bg - 12 * g.D, 33);
                continue;
            }
            graphics.drawImage(var_javax_microedition_lcdui_Image_x, ec2.bu * this.bg + this.bg / 2, ec2.bv * this.bg - ec2.cZ / 3, 33);
            ec2.cZ += 1;
            if (ec2.cZ < 9) continue;
            ec2.cZ = 0;
        }
        Graphics graphics2 = graphics;
        dx dx2 = this;
        for (n2 = 0; n2 < dx2.ap.size(); ++n2) {
            ec objEc = (ec)dx2.ap.elementAt(n2);
            int n4 = objEc.bu * dx2.bg;
            int n5 = objEc.bv * dx2.bg;
            if (n5 < aP + 50) {
                n5 = aP + 50;
            }
            if (n5 > aP + fd.id - 20) {
                n5 = aP + fd.id - 20;
            }
            if (n4 < aR + 20) {
                n4 = aR + 20;
            }
            if (n4 > aR + fd.var_int_C - 47) {
                n4 = aR + fd.var_int_C - 47;
            }
            fd.var_fc_b.a(graphics2, objEc.u, n4 + 10, n5 - (n2 == dx2.aS ? 70 * g.D : 35 * g.D) - objEc.cZ / 3, 2);
        }
        for (n2 = 0; n2 < aq.size(); ++n2) {
            h h2 = (h)aq.elementAt(n2);
            if (h2.H <= aR - 30 || h2.H >= aR + 30 + fd.var_int_C || h2.I <= aP - 20 || h2.I >= aP + 20 + fd.aF) continue;
            graphics.drawImage(f_g[h2.J], h2.H, h2.I, 3);
        }
        fd.N(graphics);
        fz.paint(graphics);
    }

    @Override
    public final void void_b() {
        if (this.bT != 0) {
            if (aP < 0 || aP > aE) {
                this.bT -= this.bT / 4;
                aP += this.bT / 20;
                if (this.bT / 10 <= 1) {
                    this.bT = 0;
                }
            }
            aO = aP += this.bT / 10;
            this.bT -= this.bT / 10;
            if (this.bT / 10 == 0) {
                this.bT = 0;
            }
        }
        if (aP < 0) {
            aO = 0;
            this.bT = 0;
        } else if (aP > aE) {
            aO = aE;
            this.bT = 0;
        }
        if (this.eV != 0) {
            if (aR < 0 || aR > aN) {
                this.eV -= this.eV / 4;
                aR += this.eV / 20;
                if (this.eV / 10 <= 1) {
                    this.eV = 0;
                }
            }
            this.eV -= this.eV / 10;
            aQ = aR += this.eV / 10;
            if (this.eV / 10 == 0) {
                this.eV = 0;
            }
        }
        if (aR < 0) {
            aQ = 0;
            this.eV = 0;
        } else if (aR > aN) {
            aQ = aN;
            this.eV = 0;
        }
        if (aP != aO) {
            z = aO - aP << 2;
            aP += (A += z) >> 4;
            A &= 15;
        }
        if (aR != aQ) {
            var_int_x = aQ - aR << 2;
            aR += (var_int_y += var_int_x) >> 4;
            var_int_y &= 15;
        }
        if (aO < 0 || aP < 0) {
            aP = 0;
            aO = 0;
        }
        if (aO > aE || aP > aE) {
            aO = aP = aE;
        }
        if (aQ < 0 || aR < 0) {
            aR = 0;
            aQ = 0;
        }
        if (aQ > aN || aR > aN) {
            aQ = aR = aN;
        }
        for (int i2 = 0; i2 < aq.size(); ++i2) {
            h h2 = (h)aq.elementAt(i2);
            h2.H = h2.H - (h2.J + (fd.ia % 5 == 1 ? 1 : 0));
            if (h2.H >= -this.H - 50) continue;
            h2.H = this.H + v.g(4) * 50 + this.be * this.bg;
            h2.I = v.g(10) * (this.bf * this.bg / 10) + 10;
            h2.J = v.g(2);
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (fd.var_eB_b == null || !eB.bE) {
                    Vector<G> vector = new Vector<G>();
                    fI.m(vector);
                    if (var_be_d != null) {
                        vector.addElement(new G("\u0110\u0103ng k\u00fd", var_be_d));
                    }
                    if (fd.ii == 0) {
                        vector.addElement(dp.a().M);
                    }
                    vector.addElement(new G(et.bc, 1));
                    vector.addElement(new G(et.dp, 2));
                    if (!dl.aw) {
                        vector.addElement(new G(et.dq, 3));
                    }
                    vector.addElement(new G(et.ay, 6));
                    dr.a().a(vector, 0);
                }
                return;
            }
            case 1: {
                dp.a().S();
                var_aT_y = null;
            }
        }
    }

    public final void a(aT aT2, byte[] byArray, Vector vector, byte by2, int n2, G g2) {
        j.b(839);
        GameMidlet.l.var_boolean_q = false;
        this.bg = (byte)n2;
        this.o = aT2;
        this.w = byArray;
        this.ap = vector;
        this.be = (byte)34;
        this.Q = g2;
        if (fd.ii == 0) {
            ((g)this).b = g2;
        }
        this.bf = (byte)(byArray.length / this.be);
        this.c = null;
        this.dc();
        this.a = null;
        aq.removeAllElements();
        for (int i2 = 0; i2 < 7; ++i2) {
            aq.addElement(new h(i2 * this.be * this.bg / 10 + 50, v.g(10) * (this.bf * this.bg / 10) + 20, v.g(2)));
        }
        aQ = this.aS = 0;
        aR = this.aS;
        aP = this.aS;
        aO = this.aS;
        this.dd();
        if (f_aL) {
            aL.i(et.bw);
            var_aT_y = new aT(aL.a("k"), 40 * g.D, 40 * g.D);
            aL.h();
        }
    }

    private void dd() {
        ec ec2 = (ec)this.ap.elementAt(this.aS);
        aQ = ec2.bu * this.bg - fd.var_int_C / 2;
        aO = ec2.bv * this.bg - fd.id / 2;
        dx.n();
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        if (fd.var_eB_b == null || !eB.bE) {
            super.paint(graphics);
        }
        fd.L(graphics);
    }
}

