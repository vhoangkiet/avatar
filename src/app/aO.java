package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class aO
extends dF {
    private G A;
    private short ai;
    private int cS;
    public aT var_aT_n;
    private G p;
    private Image[] b;
    private aM var_aM_a = new aM();
    private int bj = 0;
    private int bC;
    private int ar;
    private static aO var_aO_a;
    private G z = new G(et.ds, 0);
    private int aF;
    private int cR;
    public Image q;
    private byte[] l;
    private int cT;
    private long var_long_n;

    public aO() {
        this.A = new G(et.dr, 1);
        this.p = new G(et.ae, 2);
        ((g)this).b = this.z;
        aL.i(et.bw);
        this.q = aL.a("cucphao");
        this.var_aT_n = aT.a("ca", 14 * g.D, 14 * g.D);
        aL.h();
        this.ar = 530;
    }

    static {
    }

    public static void D(int n2, int n3) {
        i i2;
        if ((i2 = dk.b(n2)) != null && (((n)i2).L == 2 || ((n)i2).L == 13)) {
            aM aM2 = new aM();
            dp.ai.addElement(aM2);
            aM2.a(i2);
            aM2.bB();
            aM2.d[aM2.aA - 1].H = i2.H + 70 + (g.D - 1) * 35 + v.g(25);
            aM2.d[aM2.aA - 1].I = ((dE)i2).I;
            aM2.cL = 1;
            aM2.cM = -1;
            aM2.L(1);
            if (n3 == 2) {
                aM2.ae = true;
                return;
            }
            if (n3 == 3) {
                aM2.ae = true;
                aM2.af = true;
                aM2.c = 2;
            }
        }
    }

    public final void P(int n2) {
        aM aM2 = aO.a(n2);
        if (n2 == GameMidlet.l.ag) {
            ((g)this).b = this.z;
            this.c = this.p;
            fd.eu();
            if (aM2 != null && gK.al()) {
                ((g)this).b = null;
            }
        }
        if (aM2 != null) {
            dp.ai.removeElement(aM2);
        }
    }

    @Override
    public final void p() {
        if (this.var_aM_a.ae && !this.var_aM_a.af) {
            if (fd.k(2)) {
                this.N(2);
            } else if (fd.k(4)) {
                this.N(1);
            } else if (fd.k(6)) {
                this.N(3);
            } else if (fd.k(8)) {
                this.N(4);
            }
        }
        super.p();
    }

    public static aO a() {
        if (var_aO_a == null) {
            var_aO_a = new aO();
            return var_aO_a;
        }
        return var_aO_a;
    }

    @Override
    public final void void_c(int n2) {
        if (this.var_aM_a.ae && !this.var_aM_a.af) {
            switch (n2) {
                case 50: 
                case 52: 
                case 54: 
                case 56: {
                    fd.var_boolean_arr_g[n2 - 48] = true;
                }
            }
            return;
        }
        dp.a().void_c(n2);
    }

    public final void M(int n2) {
        if (this.var_aM_a.ae && !this.var_aM_a.af) {
            this.N(n2);
        }
    }

    public static aM a(int n2) {
        for (int i2 = 0; i2 < dp.ai.size(); ++i2) {
            aM aM2 = (aM)dp.ai.elementAt(i2);
            if (aM2.var_i_e.ag != n2) continue;
            return aM2;
        }
        return null;
    }

    public final void a(int n2, int n3, short s2, byte[][] byArray) {
        aM aM2;
        if ((aM2 = aO.a(n2)) != null && aM2.cL != 0) {
            if (((n)aM2.var_i_e).L != 13 && ((n)aM2.var_i_e).L != 2 || aM2.ae) {
                return;
            }
            aM2.ae = true;
            aM2.L(0);
            ((n)aM2.var_i_e).L = (byte)2;
            aM2.cN = n3;
            if (s2 != -1) {
                fd.a(et.dt, aM2.var_i_e.H, ((dE)aM2.var_i_e).I - 60, -1, 1, -1);
            }
            if (n2 == GameMidlet.l.ag) {
                this.var_long_n = System.currentTimeMillis();
                this.bj = 0;
                this.cR = 2;
                this.b = new Image[byArray.length];
                this.l = new byte[byArray.length];
                for (n2 = 0; n2 < this.b.length; ++n2) {
                    this.b[n2] = v.javax_microedition_lcdui_Image_a(byArray[n2]);
                }
                this.ai = s2;
                this.aF = this.var_aM_a.var_h_arr_e[this.var_aM_a.aA - 2].H;
                this.bC = this.var_aM_a.var_h_arr_e[this.var_aM_a.aA - 2].I - 30;
                if (s2 == -1) {
                    this.N(0);
                }
                if (s2 != -1) {
                    gK.c(byArray);
                }
            }
        }
    }

    public final void C(int n2, int n3) {
        aM aM2;
        if ((aM2 = aO.a(n2)) != null) {
            if (((n)aM2.var_i_e).L != 2 && ((n)aM2.var_i_e).L != 13) {
                dp.ai.removeElement(aM2);
                return;
            }
            if (n3 < 0 && (aM2.var_i_e.ag != GameMidlet.l.ag || gK.b() == null)) {
                fd.a(et.du, aM2.var_i_e.H, ((dE)aM2.var_i_e).I - 60, -1, 1, -1);
            }
            aM2.cN = n3;
            aM2.af = true;
            aM2.L(0);
            if (aM2.var_i_e.ag == GameMidlet.l.ag) {
                fd.eu();
                if (gK.b() != null) {
                    this.c = null;
                    gK.o(true);
                    return;
                }
                this.c = this.A;
                return;
            }
        } else if (n2 == GameMidlet.l.ag && gK.b() != null) {
            this.bD();
            gK.o(false);
        }
    }

    @Override
    public final void void_b() {
        dp.a().void_b();
        if (this.var_aM_a.ae && !this.var_aM_a.af) {
            if (this.l != null && this.bj < this.l.length && System.currentTimeMillis() - this.var_long_n > (long)this.ai) {
                this.N(0);
            }
            if (((n)GameMidlet.l).L == 2) {
                this.cR -= 1;
                if (this.cR < 0) {
                    this.cR = 0;
                    this.var_aM_a.L(1);
                }
            }
        }
    }

    public final void a(boolean bl2, String string) {
        if (bl2) {
            this.var_aM_a.bA();
            ((g)this).b = this.z;
            this.S();
            f.a(fd.var_int_C / 3);
            fd.eu();
            return;
        }
        fd.b(string, 0, this);
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (((n)GameMidlet.l).L != 2 && ((n)GameMidlet.l).L != 13) {
                    dp.a().S();
                }
                dP dP2 = dP.a();
                dP2.o((byte)82);
                dP2.cd();
                fd.ev();
                ((g)this).b = null;
                return;
            }
            case 1: {
                dP.a().dC();
                fd.ev();
                return;
            }
            case 2: {
                this.bD();
                dP.a().dC();
            }
        }
    }

    private void bD() {
        GameMidlet.l.s();
        GameMidlet.l.H = ((n)GameMidlet.l).N == 0 ? (GameMidlet.l.H -= 18) : (GameMidlet.l.H += 18);
        ((dE)GameMidlet.l).I -= 10;
        f.a(fd.var_int_C / 10);
        dp.ai.removeElement(this.var_aM_a);
        dp.a().S();
    }

    @Override
    public final void void_c(int n2, int n3) {
    }

    @Override
    public final void paint(Graphics graphics) {
        dp.a().b(graphics);
        if (gK.b() == null && this.var_aM_a.ae && !this.var_aM_a.af && this.ai != -1) {
            fd.N(graphics);
            graphics.translate(-f.a().r, -f.a().s);
            graphics.setColor(8575990);
            if (this.b != null && this.bj < this.b.length) {
                if (System.currentTimeMillis() - this.var_long_n > 50L) {
                    graphics.setColor(1423411);
                } else {
                    graphics.setColor(15612731);
                }
                graphics.fillRoundRect(this.aF - 1, this.bC * g.D - 1, this.b[this.bj].getWidth() + 2, this.b[this.bj].getHeight() + 2, 5, 5);
                graphics.drawImage(this.b[this.bj], this.aF, this.bC * g.D, 0);
            }
        }
        super.paint(graphics);
    }

    public final void a(int n2, byte by2, byte by3, int n3, short s2) {
        i i2;
        if ((i2 = dk.b(n2)) == null && dj.V != null) {
            for (int i3 = 0; i3 < dj.V.size(); ++i3) {
                i i4 = (i)dj.V.elementAt(i3);
                if (i4.ag != n2) continue;
                i2 = i4;
            }
        }
        if (i2 != null) {
            Vector<T> vector = new Vector<T>();
            vector.addElement(new T(this, null, 0, i2, by2, by3, n3, s2));
            String[] stringArray = new String[1];
            stringArray[0] = et.dp;
            eb.a().a(stringArray, new Vector[1], vector);
            eb.a().S();
        }
        fd.eu();
    }

    public final boolean h(int n2, int n3) {
        int n4 = fd.aF;
        this.cT = n4 - n4 / 4;
        if (this.cT > fd.aF - 70 * g.D) {
            this.cT = fd.aF - 70 * g.D;
        }
        this.cS = 60;
        if (this.cS < (fd.var_int_C - dk.aB * 24) / 2 + 50 * g.D) {
            this.cS = (fd.var_int_C - dk.aB * 24) / 2 + 50 * g.D;
        }
        this.bj = 0;
        int n5 = dk.e(n2, n3);
        if (dk.q[n5 + 1] != 100 && dk.q[n5 + 1] != 16 && dk.q[n5 + 1] != 13) {
            ((n)GameMidlet.l).N = n.M;
        } else {
            ((n)GameMidlet.l).N = (byte)0;
            this.cS = fd.var_int_C - this.cS;
        }
        GameMidlet.l.c(n2, n3);
        dP dP2 = dP.a();
        dP2.o((byte)86);
        dP2.cd();
        fd.ev();
        this.c = this.p;
        fd.es();
        return true;
    }

    public final void O(int n2) {
        i i2;
        if ((i2 = dk.b(n2)) != null) {
            aM aM2 = aO.a(i2.ag);
            if (aM2 != null) {
                dp.ai.removeElement(aM2);
            }
            aM aM3 = new aM();
            if (i2.ag == GameMidlet.l.ag) {
                fd.eu();
                this.var_aM_a = aM3;
            } else {
                aM3 = new aM();
            }
            dp.ai.addElement(aM3);
            if (((n)i2).L != 2) {
                if (i2.ag != GameMidlet.l.ag) {
                    aM3.var_i_e = i2;
                    aM3.ag = true;
                }
                return;
            }
            aM3.a(i2);
        }
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                this.bD();
            }
        }
    }

    private void N(int n2) {
        this.var_long_n = System.currentTimeMillis();
        if (this.bj < this.l.length) {
            this.l[this.bj] = (byte)n2;
        }
        this.bj += 1;
        if (((n)GameMidlet.l).L != 2) {
            this.var_aM_a.L(0);
            this.cR = 2;
        }
        if (this.bj >= this.l.length) {
            this.var_aM_a.L(0);
            this.var_aM_a.af = true;
            dP.a().a(true, this.l);
            fd.ev();
        }
    }
}

