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

public final class ee
extends dF
implements cP {
    private int gL;
    private int gA;
    private boolean bm;
    public static ee var_ee_a;
    private int gK;
    public boolean bk;
    private boolean bl;
    private short aN;
    private int gM;
    private int gu;
    private G var_G_ab;
    public static Image[] j;
    private byte bz;
    private int gw;
    private aT C;
    private byte bD;
    private int gs;
    private long k;
    private byte bB;
    public static Image[] i;
    private D c;
    private int gI;
    private int gC;
    private boolean var_boolean_ab;
    private int gD;
    private G X;
    private int gt;
    public static byte[][] b;
    public byte bw = (byte)0;
    private aT D;
    private int[] y;
    private int gG;
    private byte bA;
    public static Image H;
    public long x;
    private int gv;
    private byte bC;
    public G Z;
    public byte by;
    private long d;
    private short aP;
    private int gJ;
    public static Image G;
    private G ac;
    private int gB;
    public fb var_fb_a;
    private int gE;
    public Vector aw;
    private short aQ;
    private int gy;
    private G Y;
    private aT E;
    private G aa;
    private long var_long_a;
    private int gz;
    public byte bx = (byte)1;
    private aT F;
    public short aO;
    private boolean P;
    private byte bE;
    public dU[] var_dU_arr_a;
    private int gF;
    private String V;
    private int gH;
    private int gx;
    private boolean bj;

    public ee() {
        this.bl = false;
        this.bz = (byte)0;
        this.aO = (short)0;
        this.aw = new Vector();
        this.gK = -1;
        this.gL = 0;
        this.gM = 0;
        this.var_boolean_ab = false;
        int[] nArray = new int[9];
        nArray[0] = 100;
        nArray[1] = 500;
        nArray[2] = 1000;
        nArray[3] = 2000;
        nArray[4] = 5000;
        nArray[5] = 10000;
        nArray[6] = 20000;
        nArray[7] = 30000;
        nArray[8] = 50000;
        this.y = nArray;
        this.bm = false;
        byte[][] byArrayArray = new byte[3][];
        b = byArrayArray;
        byte[] byArray = new byte[12];
        byArray[0] = 0;
        byArray[1] = 0;
        byArray[2] = 0;
        byArray[3] = 1;
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 0;
        byArray[7] = 0;
        byArray[8] = 0;
        byArray[9] = 1;
        byArray[10] = 1;
        byArray[11] = 1;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[12];
        byArray2[0] = 2;
        byArray2[1] = 2;
        byArray2[2] = 2;
        byArray2[3] = 3;
        byArray2[4] = 3;
        byArray2[5] = 3;
        byArray2[6] = 2;
        byArray2[7] = 2;
        byArray2[8] = 2;
        byArray2[9] = 3;
        byArray2[10] = 3;
        byArray2[11] = 3;
        ee.b[1] = byArray2;
        byte[] byArray3 = new byte[12];
        byArray3[0] = 4;
        byArray3[1] = 4;
        byArray3[2] = 4;
        byArray3[3] = 4;
        byArray3[4] = 4;
        byArray3[5] = 4;
        byArray3[6] = 4;
        byArray3[7] = 4;
        byArray3[8] = 4;
        byArray3[9] = 4;
        byArray3[10] = 4;
        byArray3[11] = 4;
        ee.b[2] = byArray3;
        this.X = new G(et.cw, 3, this);
        this.aa = new G(et.eN, 1, this);
        this.Y = new G(et.ad, 7, this);
        this.var_G_ab = new G(et.aA, 6, this);
        this.ac = new G(et.ae, 8, this);
        this.Z = new G(et.ay, 2, this);
        this.gs = 220 * g.D;
        this.gt = 240 * g.D;
        this.gw = 8 * g.D;
        ee ee2 = this;
        ee2.gx = ee2.gB = 23 * g.D;
        this.gy = 105 * g.D;
        ee ee3 = this;
        ee3.gz = ee3.gD = 211 * g.D;
        this.gC = 95 * g.D;
        this.gA = this.gs - this.gC - 8 * g.D;
        this.gG = 180 * g.D + 10 * g.D + 10 * g.D;
        this.gH = 110 * g.D;
        this.gE = (fd.var_int_C - this.gG) / 2;
        this.gF = (fd.aF - this.gH) / 2;
    }

    static {
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                aY aY2 = aY.a();
                aY2.o((byte)8);
                aY2.cd();
                fd.ev();
                return;
            }
            case 1: {
                if (this.gL < 0) break;
                this.bl = true;
                ((g)this).b = this.var_G_ab;
                ((g)this).a = null;
                ((g)this).c = this.ac;
                return;
            }
            case 2: {
                bc bc2 = new bc(this);
                if (this.bk) {
                    fd.a(et.fb, bc2);
                    return;
                }
                fd.a(et.eP, bc2);
                return;
            }
            case 3: {
                f f2 = f.a();
                dU[] dUArray = this.var_dU_arr_a;
                byte by2 = this.by;
                this.by = (byte)(by2 + 1);
                f2.var_n_a = dUArray[by2];
                if (this.by >= 6) {
                    this.by = (byte)0;
                    return;
                }
            }
            default: {
                return;
            }
            case 5: {
                if (this.bk || !this.bj) {
                    ((g)this).a = this.X;
                }
                ((g)this).c = null;
                return;
            }
            case 6: {
                aY.a().G(this.var_dU_arr_a[this.gL].ag, this.y[this.gM]);
                this.d(8);
                return;
            }
            case 7: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G(et.eO, 0, this));
                vector.addElement(new G(et.ay, 2, this));
                dr.a().a(vector, 0);
                return;
            }
            case 8: {
                ((g)this).b = this.aa;
                ((g)this).a = this.Y;
                ((g)this).c = null;
                this.bl = false;
            }
        }
    }

    public final void a(short s2, String string, short s3, byte by2, byte by3, byte by4) {
        this.bm = true;
        this.aP = s2;
        this.V = string;
        this.aQ = s3;
        this.bC = by2;
        this.bD = by3;
        this.bE = by4;
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        fd.N(graphics);
        if (this.bj) {
            int n2;
            fd.var_dq_a.a(graphics, this.gu, this.gv, this.gs, this.gt, dM.j[2], dM.j[3], 1);
            graphics.translate(this.gu, this.gv);
            fd.var_fc_a.a(graphics, et.eN, this.gs / 2, 6 * g.D, 2);
            ee.a(graphics, this.gw, this.gx, this.gy, this.gz, this.C, -1);
            ee.a(graphics, this.gA, this.gB, this.gC, this.gD, dt.w, -12335933);
            for (n2 = 0; n2 < 6; ++n2) {
                this.D.a(this.gK == n2 ? 1 : 0, this.gA + 32 * g.D / 2, this.gB + 3 * g.D + this.bA * n2 + 31 * g.D / 2, 0, 3, graphics);
                app.j.b(graphics, this.var_dU_arr_a[n2].az, this.gA + 32 * g.D / 2, this.gB + 3 * g.D + this.bA * n2 + 31 * g.D / 2, 3);
                fd.var_fc_c.a(graphics, "x" + this.var_dU_arr_a[n2].bm, this.gA + 32 * g.D / 2 + this.D.cW / 2 - 5 * g.D, this.gB + 3 * g.D + this.bA * n2 + 31 * g.D / 2 + this.D.cX / 2 - g.f_j, 2);
                this.F.a(this.gL == n2 ? 1 : 0, this.gA + this.gC - 1 * g.D - this.F.cW, this.gB + 7 * g.D + this.bA * n2, 0, graphics);
                if (this.var_dU_arr_a[n2].an > 0) {
                    fd.var_fc_a.a(graphics, "" + this.var_dU_arr_a[n2].an, this.gA + this.gC - 1 * g.D - this.F.cW / 2, this.gB + 7 * g.D + this.bA * n2 + this.F.cX / 2 - g.f_l / 2 - g.D - 1, 2);
                    continue;
                }
                fd.var_fc_a.a(graphics, et.eN, this.gA + this.gC - 1 * g.D - this.F.cW / 2, this.gB + 7 * g.D + this.bA * n2 + this.F.cX / 2 - g.f_l / 2 - g.D - 1, 2);
            }
            if (this.bm && this.var_dU_arr_a != null) {
                fd.var_fc_a.a(graphics, this.V, this.gw + this.gy / 2, this.gx + 6 * g.D, 2);
                app.j.b(graphics, this.aP, this.gw + this.gy / 2, this.gx + 40 * g.D, 3);
                n2 = this.gx + 70 * g.D;
                fd.var_fc_a.a(graphics, et.bO, this.gw + 5 * g.D, n2, 0);
                fd.d.a(graphics, this.aQ + "%", this.gw + this.gy - 8 * g.D, n2 + g.f_l / 2 - g.f_j / 2, 1);
                fd.var_fc_a.a(graphics, et.eR, this.gw + 5 * g.D, n2 += g.f_l, 0);
                fd.d.a(graphics, "X" + this.bC, this.gw + this.gy - 8 * g.D, n2 + g.f_l / 2 - g.f_j / 2, 1);
                fd.var_fc_a.a(graphics, et.eS, this.gw + 5 * g.D, n2 += g.f_l, 0);
                fd.d.a(graphics, et.I[this.bD], this.gw + this.gy - 8 * g.D, n2 + g.f_l / 2 - g.f_j / 2, 1);
                fd.var_fc_a.a(graphics, et.fc, this.gw + 5 * g.D, n2 += g.f_l, 0);
                fd.d.a(graphics, et.I[this.bE], this.gw + this.gy - 8 * g.D, n2 + g.f_l / 2 - g.f_j / 2, 1);
                this.E.a(0, this.gw + this.E.cW / 2 + 8 * g.D, this.gx + this.gz - g.k - this.E.cX - 8 * g.D, 0, 3, graphics);
                fd.var_fc_a.a(graphics, String.valueOf(this.aN), this.gw + 8 * g.D + this.E.cW + 2 * g.D, this.gx + this.gz - g.k - this.E.cX - 8 * g.D - fd.var_fc_a.f() / 2, 0);
                this.E.a(1, this.gw + this.E.cW / 2 + 8 * g.D, this.gx + this.gz - g.k - g.D, 0, 3, graphics);
                fd.var_fc_a.a(graphics, String.valueOf(GameMidlet.l.var_int_arr_b[0]), this.gw + 8 * g.D + this.E.cW + 2 * g.D, this.gx + this.gz - g.k - g.D - g.f_l / 2, 0);
            }
            if (this.bl) {
                this.F(graphics);
            }
        } else if (this.bk && this.bw > 0) {
            cZ cZ2 = app.j.b((short)1065);
            if (cZ2.aD != -1) {
                int n3 = cZ2.av / 4;
                graphics.drawRegion(cZ2.b, 0, (3 - this.bw / 12) * n3, (int)cZ2.au, n3, 0, fd.var_int_C / 2, fd.aF / 2, 3);
            }
        }
        fd.N(graphics);
        if (this.c != null && this.c.var_java_lang_String_arr_b != null) {
            this.c.k(graphics);
        }
        if (fd.var_eB_b == null || !eB.bE) {
            super.paint(graphics);
        }
        if ((this.bk || !this.bj) && fd.var_av_a == null && this.P) {
            fd.var_fc_b.a(graphics, String.valueOf(this.aO), fd.ib, 5, 2);
        }
        fd.L(graphics);
    }

    @Override
    public final void void_c(int n2) {
        app.E.a().a(n2, this);
        super.void_c(n2);
    }

    private void F(Graphics graphics) {
        fd.N(graphics);
        fd.var_dq_a.a(graphics, this.gE, this.gF, this.gG, this.gH, dM.j[2], dM.j[3], 1);
        graphics.translate(this.gE, this.gF);
        fd.var_fc_a.a(graphics, et.eQ, this.gG / 2, 10 * g.D, 2);
        for (int i2 = 0; i2 < 9; ++i2) {
            this.F.a(this.gM == i2 ? 1 : 0, 5 * g.D + i2 % 3 * (5 * g.D + this.F.cW), this.gH - 29 * g.D * 3 + i2 / 3 * 29 * g.D, 0, graphics);
            fd.var_fc_g.a(graphics, String.valueOf(this.y[i2]), 5 * g.D + i2 % 3 * (5 * g.D + this.F.cW) + this.F.cW / 2, this.gH - 29 * g.D * 3 + i2 / 3 * 29 * g.D + this.F.cX / 2 - g.m / 2, 2);
        }
    }

    @Override
    public final void void_b() {
        int n2;
        if (this.bB >= 0) {
            this.bB = (byte)(this.bB - 1);
            if (this.bB == 0) {
                this.cY();
            }
        }
        if ((this.bk || !this.bj) && System.currentTimeMillis() - this.x >= 1000L) {
            this.x = System.currentTimeMillis();
            this.aO = (short)(this.aO - 1);
            if (this.aO < 0) {
                this.aO = (short)0;
            }
        }
        GameMidlet.l.i(f.a().r + fd.ib, f.a().s + fd.aF - 40 * g.D);
        if (System.currentTimeMillis() - this.k >= 1000L) {
            this.k = System.currentTimeMillis();
            this.aN = (short)(this.aN - 1);
            if (this.aN < 0) {
                this.aN = (short)0;
            } else {
                this.gJ += 1;
                if (this.bj && !this.bk && this.gJ > 0) {
                    this.gJ = 0;
                    if (this.gL >= 0 && this.var_dU_arr_a != null && this.gL < 6 && this.var_dU_arr_a[this.gL] != null && this.var_dU_arr_a[this.gL].ag != this.gI) {
                        this.gI = this.var_dU_arr_a[this.gL].ag;
                        aY.a().aa(this.gI);
                    }
                }
            }
        }
        if (this.var_dU_arr_a != null) {
            int n3;
            n2 = 0;
            for (n3 = 0; n3 < 6; ++n3) {
                if (!this.bk && this.bj || this.var_dU_arr_a[n3].G < this.var_dU_arr_a[n3].u.length) continue;
                ++n2;
            }
            if (!this.P && n2 == 6) {
                this.P = true;
                for (n3 = 0; n3 < 6; ++n3) {
                    dk.a(this.var_dU_arr_a[n3]);
                }
            }
            if (this.P && this.var_fb_a != null) {
                this.P = false;
                fd.var_aF_a = this.var_fb_a;
                int n4 = 0;
                GameMidlet.l.var_int_arr_b[n4] = GameMidlet.l.var_int_arr_b[n4] + this.var_fb_a.hW;
                fd.b(this.var_fb_a.hW, fd.ib, fd.aF - 30 * g.D, -1, -1);
                this.var_fb_a = null;
            }
        }
        fd.var_dk_a.ck();
        if (this.bk && this.bw > 0) {
            this.bw = (byte)(this.bw - 1);
        }
        if (this.c != null && this.c.c()) {
            this.c.var_java_lang_String_arr_b = null;
        }
        if (this.bk || !this.bj) {
            for (n2 = 0; n2 < dk.Y.size(); ++n2) {
                n n5 = (n)dk.Y.elementAt(n2);
                if (n5.bi != 9) continue;
                i i2 = (i)n5;
                if (System.currentTimeMillis() / 1000L - (long)i2.O <= (long)i2.A) continue;
                i2.O = (int)(System.currentTimeMillis() / 1000L);
                i2.A = (short)(v.g(10) + 6);
                int n6 = v.g(6);
                if (n6 == 1) {
                    i2.b((byte)0);
                    continue;
                }
                if (n6 == 3) {
                    i2.b((byte)0);
                    i2.u();
                    continue;
                }
                if (n6 == 2) {
                    i2.b((byte)7);
                    continue;
                }
                i2.b((byte)2);
            }
        }
    }

    private void cY() {
        if (this.gM != -1) {
            aY.a().G(this.var_dU_arr_a[this.gL].ag, this.y[this.gM]);
            this.gM = -1;
            this.gL = -1;
            this.bl = false;
            this.d(8);
            return;
        }
        if (this.bz > 0) {
            this.bz = (byte)0;
            this.bl = false;
            this.gL = -1;
            return;
        }
        if (this.gK != -1) {
            aY.a().aa(this.var_dU_arr_a[this.gK].ag);
            this.gK = -1;
            return;
        }
        if (this.gL != -1) {
            this.bl = true;
            ((g)this).b = this.var_G_ab;
            ((g)this).a = null;
            ((g)this).c = this.ac;
        }
    }

    private void aF(int n2) {
        Object object;
        Object object2;
        int n3;
        Vector<Object> vector = new Vector<Object>();
        Vector<Object> vector2 = new Vector<Object>();
        Vector<Object> vector3 = new Vector<Object>();
        Vector<Object> vector4 = new Vector<Object>();
        Vector<Object> vector5 = new Vector<Object>();
        for (n3 = 0; n3 < app.j.var_dQ_arr_a.length; ++n3) {
            object2 = app.j.var_dQ_arr_a[n3];
            if (((dQ)object2).G != -1 || ((dQ)object2).aH >= 2000 || ((dQ)object2).bl <= 0) continue;
            object = (a)object2;
            if (((a)object).var_byte_b != n2 && ((a)object).var_byte_b != 0) continue;
            if (((dQ)object).bk == 10) {
                vector.addElement(object);
                continue;
            }
            if (((dQ)object2).bk == 20) {
                vector2.addElement(object);
                continue;
            }
            if (((dQ)object2).bk == 30) {
                vector3.addElement(object);
                continue;
            }
            if (((dQ)object2).bk == 40) {
                vector4.addElement(object);
                continue;
            }
            if (((dQ)object2).bk != 50) continue;
            vector5.addElement(object);
        }
        for (n3 = 0; n3 < 10; ++n3) {
            object2 = new i();
            ((i)object2).var_byte_b = (byte)n2;
            object = new el();
            Vector<Object> vector6 = vector;
            ((el)object).P = ((dQ)vector6.elementAt((int)v.g((int)vector6.size()))).aH;
            ((i)object2).a((el)object);
            object = new el();
            Vector<Object> vector7 = vector2;
            ((el)object).P = ((dQ)vector7.elementAt((int)v.g((int)vector7.size()))).aH;
            ((i)object2).a((el)object);
            object = new el();
            Vector<Object> vector8 = vector3;
            ((el)object).P = ((dQ)vector8.elementAt((int)v.g((int)vector8.size()))).aH;
            ((i)object2).a((el)object);
            object = new el();
            Vector<Object> vector9 = vector4;
            ((el)object).P = ((dQ)vector9.elementAt((int)v.g((int)vector9.size()))).aH;
            ((i)object2).a((el)object);
            object = new el();
            Vector<Object> vector10 = vector5;
            ((el)object).P = ((dQ)vector10.elementAt((int)v.g((int)vector10.size()))).aH;
            ((i)object2).a((el)object);
            ((i)object2).v();
            this.aw.addElement(object2);
        }
    }

    public final void a(dU[] dUArray, short s2, boolean bl2, boolean bl3) {
        int n2;
        this.P = false;
        this.bx = (byte)1;
        this.gI = -1;
        fd.var_av_a = null;
        fd.var_aF_a = null;
        this.bl = false;
        if (G == null) {
            try {
                this.C = new aT(Image.createImage((String)(et.java_lang_String_d() + "/race/popup/tile1.png")), 20 * g.D, 20 * g.D);
                this.D = new aT(Image.createImage((String)(et.java_lang_String_d() + "/race/popup/bt1.png")), 31 * g.D, 31 * g.D);
                this.F = new aT(Image.createImage((String)(et.java_lang_String_d() + "/race/popup/bt0.png")), 60 * g.D, 24 * g.D);
                this.E = new aT(Image.createImage((String)(et.java_lang_String_d() + "/race/popup/time.png")), 14 * g.D, 14 * g.D);
                G = Image.createImage((String)(et.java_lang_String_d() + "/race/28.png"));
                H = Image.createImage((String)(et.java_lang_String_d() + "/race/29.png"));
                i = new Image[5];
                for (n2 = 0; n2 < 5; ++n2) {
                    ee.i[n2] = Image.createImage((String)(et.java_lang_String_d() + "/race/bui/d0" + n2 + ".png"));
                }
                j = new Image[3];
                for (n2 = 0; n2 < 3; ++n2) {
                    ee.j[n2] = Image.createImage((String)(et.java_lang_String_d() + "/race/bui/w" + n2 + ".png"));
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        if (!bl2) {
            Object object;
            if (bl3) {
                for (n2 = 0; n2 < dk.Y.size(); ++n2) {
                    object = (dE)dk.Y.elementAt(n2);
                    if (((dE)object).bi != 10) continue;
                    dk.a((dE)object);
                }
            }
            if (var_ee_a != fd.var_dF_e) {
                dk.a(dk.Y);
                ee.a().S();
                dk.dT = -1;
                this.aF(1);
                this.aF(2);
                fd.var_dk_a.ah(108);
                dk.d(GameMidlet.l);
                object = ee.a();
                f.a().b(dk.dR);
                ((ee)object).gu = (fd.var_int_C - ((ee)object).gs) / 2;
                ((ee)object).gv = (fd.aF - ((ee)object).gt) / 2;
                ((ee)object).bA = (byte)(35 * g.D);
                if (fd.var_fd_b.getHeight() <= 240) {
                    ((ee)object).bA = (byte)30;
                    ((ee)object).gt = 215;
                    Object object2 = object;
                    ((ee)object2).gz = ((ee)object2).gD = 185;
                }
                f.e = false;
            }
            this.var_dU_arr_a = null;
            this.var_dU_arr_a = dUArray;
            if (dUArray != null) {
                for (n2 = 0; n2 < 6; ++n2) {
                    this.var_dU_arr_a[n2].H = 20;
                    ((dE)this.var_dU_arr_a[n2]).I = 80 + n2 * 12;
                    dk.Y.addElement(this.var_dU_arr_a[n2]);
                }
                f.a().var_n_a = this.var_dU_arr_a[2];
                this.by = (byte)3;
            }
            i i2 = GameMidlet.l;
            i2.H = i2.ai = 0;
        }
        i i3 = GameMidlet.l;
        ((dE)i3).I = i3.aj = 96 * g.D;
        this.bk = bl2;
        this.bj = bl3;
        this.aN = s2;
        this.k = System.currentTimeMillis();
        if (bl2) {
            this.bw = (byte)48;
            ((g)this).b = null;
            ((g)this).c = this.X;
            ((g)this).a = this.Y;
        } else {
            ((g)this).a = this.Y;
            ((g)this).c = null;
            ((g)this).b = null;
            if (!bl3) {
                ((g)this).c = this.X;
                block6: for (n2 = 0; n2 < 6; ++n2) {
                    int n3 = 0;
                    for (int i4 = 0; i4 < this.var_dU_arr_a[n2].t.length; ++i4) {
                        this.var_dU_arr_a[n2].H += this.var_dU_arr_a[n2].u[i4] * this.var_dU_arr_a[n2].t[i4];
                        this.var_dU_arr_a[n2].G = (byte)(this.var_dU_arr_a[n2].G + 1);
                        if ((n3 += this.var_dU_arr_a[n2].t[i4]) >= (s2 - 4) * 20) continue block6;
                    }
                }
            } else {
                aY.a().aa(this.var_dU_arr_a[0].ag);
                ((g)this).b = this.aa;
            }
        }
        this.c = new D();
        gP.a(this.var_dU_arr_a, this.aN, this.bk, this.bj);
    }

    @Override
    public final void b(Graphics graphics) {
        fd.N(graphics);
        fd.var_dk_a.w(graphics);
        for (int i2 = 0; i2 < 6; ++i2) {
            int n2 = 4 * dk.C;
            if (f.a().r <= n2 * g.D) {
                dk.o.b(0, i2 % 2 == 0 ? 2 : 3, 3 * dk.C * g.D, (i2 + 6) * dk.C * g.D, 0, graphics);
            }
            if (f.a().r + fd.var_int_C < (dk.aB - 3) * dk.C * g.D) continue;
            dk.o.b(0, i2 % 2 == 0 ? 2 : 3, (dk.aB - 3) * dk.C * g.D, (i2 + 6) * dk.C * g.D, 0, graphics);
        }
        fd.var_dk_a.y(graphics);
        fd.N(graphics);
    }

    public static ee a() {
        if (var_ee_a == null) {
            var_ee_a = new ee();
            return var_ee_a;
        }
        return var_ee_a;
    }

    @Override
    public final void p() {
        super.p();
        ++this.d;
        if (fd.var_eB_b == null || !eB.bE) {
            super.p();
        }
        if (fd.k(2)) {
            if (this.bl) {
                if (this.gM / 3 > 0) {
                    this.gM -= 3;
                }
            } else {
                this.gL -= 1;
                if (this.gL < 0) {
                    this.gL = 0;
                }
            }
        } else if (fd.k(8)) {
            if (this.bl) {
                if (this.gM / 3 < 2) {
                    this.gM += 3;
                }
            } else {
                this.gL += 1;
                if (this.gL > 5) {
                    this.gL = 5;
                }
            }
        } else if (fd.k(4)) {
            if (this.bl && this.gM % 3 > 0) {
                this.gM -= 1;
            }
        } else if (fd.k(6) && this.bl && this.gM % 3 < 2) {
            this.gM += 1;
        }
        if (fd.aj && this.var_dU_arr_a != null && !this.bk && this.bj) {
            if (this.bl) {
                if (fd.b(this.gE + this.gG - 30 * g.D, this.gF, 30 * g.D, 30 * g.D)) {
                    fd.aj = false;
                    this.bz = (byte)5;
                    this.var_boolean_ab = true;
                    this.var_long_a = this.d;
                } else {
                    for (int i2 = 0; i2 < 9; ++i2) {
                        if (!fd.b(this.gE + 5 * g.D + i2 % 3 * (5 * g.D + this.F.cW), this.gF + (this.gH - 29 * g.D * 3) + i2 / 3 * 29 * g.D - 1 * g.D, 60 * g.D, 26 * g.D)) continue;
                        this.gM = i2;
                        fd.aj = false;
                        this.var_boolean_ab = true;
                        this.var_long_a = this.d;
                        break;
                    }
                }
            } else {
                for (int i3 = 0; i3 < 6; ++i3) {
                    if (fd.b(this.gu + this.gA + 32 * g.D / 2 - 15 * g.D, this.gv + this.gB + 3 * g.D + 35 * g.D * i3 + 31 * g.D / 2 - 15 * g.D, 31 * g.D, 31 * g.D)) {
                        this.gK = i3;
                        this.var_boolean_ab = true;
                        fd.aj = false;
                        this.var_long_a = this.d;
                    } else {
                        if (!fd.b(this.gu + this.gA + this.gC - 1 * g.D - this.F.cW, this.gv + this.gB + 3 * g.D + 35 * g.D * i3 + 31 * g.D / 2 - 15 * g.D, 60 * g.D, 31 * g.D)) continue;
                        this.gL = i3;
                        this.var_boolean_ab = true;
                        fd.aj = false;
                        this.var_long_a = this.d;
                    }
                    break;
                }
            }
        }
        if (this.var_boolean_ab) {
            if (fd.bI) {
                if (this.gM != -1) {
                    if (!fd.b(this.gE + 5 * g.D + this.gM % 3 * (5 * g.D + this.F.cW), this.gF + (this.gH - 29 * g.D * 3) + this.gM / 3 * 29 * g.D - 1 * g.D, 60 * g.D, 26 * g.D)) {
                        this.gM = -1;
                    }
                } else if (this.bz != 0) {
                    if (!fd.b(this.gE + this.gG - 30 * g.D, this.gF, 30 * g.D, 30 * g.D)) {
                        this.bz = (byte)0;
                    }
                } else if (this.gK != -1) {
                    if (!fd.b(this.gu + this.gA + 32 * g.D / 2 - 15 * g.D, this.gv + this.gB + 3 * g.D + 35 * g.D * this.gK + 31 * g.D / 2 - 15 * g.D, 31 * g.D, 31 * g.D)) {
                        this.gK = -1;
                    }
                } else if (this.gL != -1 && !this.bl && !fd.b(this.gu + this.gA + this.gC - 1 * g.D - this.F.cW, this.gv + this.gB + 3 * g.D + 35 * g.D * this.gL + 31 * g.D / 2 - 15 * g.D, 60 * g.D, 31 * g.D)) {
                    this.gL = -1;
                }
            }
            if (fd.bJ) {
                if (this.d - this.var_long_a <= 4L) {
                    this.bB = (byte)5;
                } else {
                    this.cY();
                }
                this.var_boolean_ab = false;
                fd.bJ = false;
            }
        }
        if (this.bk || !this.bj) {
            fd.var_dk_a.cj();
        }
    }

    @Override
    public final void d(String string) {
        if (!string.equals("")) {
            this.c = new D(50, string, (byte)0);
            this.c.bl = fd.ib;
            this.c.bm = fd.aF - this.c.aF - dF.fp - app.E.a().var_eu_a.hg;
            aY aY2 = aY.a();
            aY2.o((byte)9);
            aY2.l(string);
            aY2.cd();
        }
    }

    @Override
    public final void S() {
        super.S();
    }

    public final void r(String string) {
        int n2;
        Vector<n> vector = new Vector<n>();
        int n3 = f.a().t;
        if (this.bk || !this.bj) {
            n3 += fd.var_int_C / 3;
        }
        for (n2 = 0; n2 < dk.Y.size(); ++n2) {
            n n4 = (n)dk.Y.elementAt(n2);
            if (n4.bi != 9 || n4.H * g.D <= n3 || n4.H * g.D >= n3 + fd.var_int_C) continue;
            vector.addElement(n4);
        }
        if (vector.size() > 0) {
            n2 = v.g(vector.size());
            ((i)vector.elementAt((int)n2)).var_D_a = new D(50, string, (byte)0);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5, aT aT2, int n6) {
        int n7;
        aT2.a(0, n2, n3, 0, graphics);
        aT2.a(2, n2 + n4 - aT2.cW, n3, 0, graphics);
        aT2.a(5, n2, n3 + n5 - aT2.cX, 0, graphics);
        aT2.a(7, n2 + n4 - aT2.cW, n3 + n5 - aT2.cX, 0, graphics);
        for (n7 = 0; n7 < (n4 - (aT2.cW << 1)) / aT2.cW; ++n7) {
            aT2.a(1, n2 + (n7 + 1) * aT2.cW, n3, 0, graphics);
            aT2.a(6, n2 + (n7 + 1) * aT2.cW, n3 + n5 - aT2.cX, 0, graphics);
        }
        aT2.a(1, n2 + n4 - (aT2.cW << 1), n3, 0, graphics);
        aT2.a(6, n2 + n4 - (aT2.cW << 1), n3 + n5 - aT2.cX, 0, graphics);
        for (n7 = 0; n7 < (n5 - (aT2.cX << 1)) / aT2.cX; ++n7) {
            aT2.a(3, n2, n3 + (n7 + 1) * aT2.cX, 0, graphics);
            aT2.a(4, n2 + n4 - aT2.cW, n3 + (n7 + 1) * aT2.cX, 0, graphics);
        }
        aT2.a(3, n2, n3 + n5 - (aT2.cX << 1), 0, graphics);
        aT2.a(4, n2 + n4 - aT2.cW, n3 + n5 - (aT2.cX << 1), 0, graphics);
        if (n6 != -1) {
            graphics.setColor(n6);
            graphics.fillRect(n2 + aT2.cW, n3 + aT2.cX, n4 - (aT2.cW << 1), n5 - (aT2.cX << 1));
        }
    }
}

