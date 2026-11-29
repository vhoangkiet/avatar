package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class em
extends dF {
    private int bS;
    private boolean bp;
    private int cr;
    private int bT;
    private static int z;
    private static int A;
    private static int aE;
    private boolean var_boolean_I = false;
    private static int aO;
    private long d;
    private static int H;
    private int gY = 0;
    private static int gX;
    public static em var_em_a;
    private long t;
    private static int var_int_I;
    private Image b;
    private static int aP;
    private long var_long_a;
    public int gW;

    public em() {
        aL.i(et.bw);
        this.b = aL.a("tp");
        aL.h();
        this.o();
        v.G();
    }

    static {
    }

    private void dN() {
        if ((aO = (this.gW + (this.var_boolean_I ? this.fn : 0)) * dF.fh - gX / 2 + dF.fh / 2) < 0) {
            aO = 0;
        }
        if (aO > aE) {
            aO = aE;
        }
    }

    private void N(int n2) {
        this.gW = n2;
        if (this.gW >= GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length) {
            this.gW = 0;
        }
        if (this.gW < 0) {
            this.gW = GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length - 1;
        }
    }

    @Override
    public final void a(int n2, boolean bl2) {
        this.fn = n2;
        if (this.fn >= GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length || this.fn <= 0) {
            this.fn = 0;
            if (bl2) {
                this.var_boolean_I = false;
                this.dM();
            }
        }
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
            if (aP < 0) {
                if (aP < -gX / 2) {
                    aP = -gX / 2;
                    aO = 0;
                    this.bT = 0;
                }
            } else if (aP > aE) {
                if (aP < aE + gX / 2) {
                    aP = aE + gX / 2;
                    aO = aE;
                    this.bT = 0;
                }
            } else {
                aP += this.bT / 10;
            }
            aO = aP;
            this.bT -= this.bT / 10;
            if (this.bT / 10 == 0) {
                this.bT = 0;
            }
        } else if (aP < 0) {
            aO = 0;
        } else if (aP > aE) {
            aO = aE;
        }
        if (aP != aO) {
            z = aO - aP << 2;
            aP += (A += z) >> 4;
            A &= 15;
        }
        fd.var_dk_a.ck();
    }

    public final void dM() {
        if (fd.ii > 0) {
            this.f_f = true;
        }
        int n2 = 176;
        if (176 > fd.var_int_C) {
            n2 = fd.var_int_C;
        }
        dM.a().a(et.cI, n2 * g.D, dF.fh * 6, 1);
        H = dM.a().H + 4;
        var_int_I = dM.a().I + dM.bj + g.f_E;
        gX = dM.a().aF - (dM.bj + (g.f_E << 1));
        aE = GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length * dF.fh + (this.var_boolean_I ? GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length * dF.fh : 0) - gX;
        aO = 0;
        aP = 0;
        if (aE < 0) {
            aE = 0;
        }
    }

    @Override
    public final void S() {
        super.S();
        this.dM();
        this.gY = 0;
        if (((g)this).b == null) {
            this.o();
        }
        this.dN();
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dk_a.w(graphics);
        fd.var_dk_a.y(graphics);
        fd.N(graphics);
        dM.a().E(graphics);
        if (GameMidlet.l != null && !GameMidlet.l.var_java_lang_String_a.equals("")) {
            fd.var_fc_b.a(graphics, et.em + ", " + GameMidlet.l.var_java_lang_String_a, dM.a().H + dM.a().C / 2, dM.a().I - g.k, 2);
        }
        graphics.translate(H, var_int_I);
        graphics.setClip(0, 0, dM.a().C - 9, dM.a().aF - (dM.bj + (g.f_E << 1)));
        graphics.translate(0, -aP);
        if (!this.f_f) {
            fd.var_dq_a.g(graphics, 2 * g.D, this.gW * dF.fh + (this.var_boolean_I ? this.fn * dF.fh : 0), dM.a().C - 8 - 4 * g.D, dF.fh);
        }
        int n2 = (dF.fh - g.f_l) / 2;
        for (int i2 = 0; i2 < GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length; ++i2) {
            fd.var_fc_a.a(graphics, GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][i2][0], 24 * g.D, n2, 0);
            dM.A.a(0, 14 * g.D, n2 + g.f_l / 2, 5, 3, graphics);
            n2 += dF.fh;
            if (!this.var_boolean_I || this.gW != i2) continue;
            for (int i3 = 1; i3 < GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][i2].length; ++i3) {
                fd.var_fc_a.a(graphics, GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][i2][i3], 36 * g.D, n2, 0);
                graphics.drawImage(this.b, 24 * g.D, n2 + g.f_l / 2, 3);
                n2 += dF.fh;
            }
        }
        super.paint(graphics);
        fd.L(graphics);
    }

    @Override
    public final void o() {
        if (et.aP != null) {
            if (fd.ii == 0) {
                ((g)this).b = new G(et.aP, 0);
            }
            this.c = new G(et.ej, 2);
        }
    }

    public static em a() {
        if (var_em_a == null) {
            var_em_a = new em();
            return var_em_a;
        }
        return var_em_a;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.var_boolean_I && this.fn > 0) {
                    fd.y(et.aO);
                    dl.a().p = System.currentTimeMillis();
                    dl.a().cz();
                    return;
                }
                if (!this.var_boolean_I) {
                    this.var_boolean_I = true;
                    this.dM();
                    this.fn = 1 + v.g(GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length - 1);
                    this.dN();
                    return;
                }
                this.var_boolean_I = false;
                return;
            }
            case 2: {
                this.var_boolean_I = false;
                this.gW = 0;
                this.fn = 0;
                dl.a().S();
            }
        }
    }

    @Override
    public final void p() {
        ++this.d;
        int n2 = 0;
        if (fd.k(8)) {
            n2 = 1;
            if (!this.var_boolean_I) {
                em em2 = this;
                em2.N(em2.gW + 1);
            } else {
                em em3 = this;
                em3.a(em3.fn + 1, true);
            }
        } else if (fd.k(2)) {
            n2 = 1;
            if (!this.var_boolean_I) {
                em em4 = this;
                em4.N(em4.gW - 1);
            } else {
                em em5 = this;
                em5.a(em5.fn - 1, true);
            }
        }
        if (fd.aj && fd.b(H, var_int_I, dM.a().C, gX)) {
            fd.aj = false;
            this.bS = aP;
            this.bp = true;
            this.var_long_a = System.currentTimeMillis() / 10L;
        }
        if (this.bp) {
            int n3;
            long l2 = System.currentTimeMillis() / 10L - this.var_long_a;
            int n4 = fd.int_r();
            if (fd.bI) {
                if (fd.ia % 3 == 0) {
                    this.cr = fd.hY;
                    this.t = this.d;
                }
                this.bT = 0;
                n3 = (aO + fd.hY - var_int_I) / dF.fh;
                if (this.var_boolean_I) {
                    this.fn = n3 - this.gW;
                } else if (n3 >= 0 && n3 < GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length) {
                    this.gW = n3;
                }
                if (v.h(n4) >= 20 * g.D) {
                    this.f_f = true;
                } else if (l2 > 10L && l2 < 20L) {
                    this.f_f = false;
                }
                aO = this.bS + n4;
                if (aO < 0 || aO > aE) {
                    aO = this.bS + n4 / 2;
                }
                aP = aO;
            }
            if (fd.bJ && fd.b(H, var_int_I, dM.a().C, gX)) {
                n3 = (int)(this.d - this.t);
                int n5 = this.cr - fd.hY;
                if (v.h(n5) > 40 && n3 < 10 && aO > 0 && aO < aE) {
                    this.bT = n5 / n3 * 10;
                }
                this.t = -1L;
                if (Math.abs(n4) < 20 * g.D) {
                    if (l2 <= 10L) {
                        this.f_f = false;
                    }
                    if (!this.f_f) {
                        int n6 = (aO + fd.hY - var_int_I) / dF.fh;
                        if (this.var_boolean_I) {
                            if (n6 - this.gW > 0 && n6 - this.gW < GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length) {
                                this.fn = n6 - this.gW;
                                this.d(0, -1);
                            } else {
                                if (n6 - this.gW <= 0) {
                                    this.var_boolean_I = false;
                                    this.fn = 0;
                                    this.gW = n6;
                                    n2 = 1;
                                }
                                if (n6 >= GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length - this.gW && n6 < GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length - 1 + GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length) {
                                    this.var_boolean_I = false;
                                    this.fn = 0;
                                    this.gW = n6 - GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]][this.gW].length + 1;
                                    n2 = 1;
                                }
                            }
                        } else if (n6 >= 0 && n6 < GameMidlet.var_java_lang_String_arr_arr_arr_a[dK.a().o[4]].length) {
                            this.gW = n6;
                            this.d(0, -1);
                        }
                    }
                }
            }
        }
        if (fd.bJ) {
            this.bp = false;
        }
        if (n2 != 0) {
            this.dN();
        }
        super.p();
    }

}

