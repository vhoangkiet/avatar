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

public final class dt
extends ds {
    private String[] var_java_lang_String_arr_a;
    private Vector var_java_util_Vector_a = new Vector();
    private int bS = 0;
    private int eQ;
    private int A;
    private int eR;
    private int bV;
    private int aF;
    private long t;
    private long var_long_a;
    private int eU;
    private static dt var_dt_a;
    private int eO;
    private int eP;
    private int aO;
    private int dO;
    private int eT;
    private int H;
    private int bT;
    private int aP;
    private long var_long_d;
    private int C;
    private int I;
    private int z;
    public static aT w;
    private String K;
    private boolean aJ;
    private boolean J = false;
    private boolean[] var_boolean_arr_d;
    private int eN;
    private int aE;
    private int eS;

    public dt() {
        this.aJ = false;
        this.C = 200 * g.D;
        this.aF = 190 * g.D;
        this.H = (fd.var_int_C - this.C) / 2;
        this.I = (fd.aF - this.aF) / 2;
        this.eP = 70 * g.D;
        this.eQ = 120 * g.D;
        this.eO = this.C - this.eQ - 12 * g.D;
        this.eS = 30 * g.D;
        this.eR = this.eS * 3 + 20 * g.D;
        this.b = new G(et.aP, 0, this);
        this.c = new G(et.ae, 1, this);
    }

    static {
        try {
            w = new aT(Image.createImage((String)(et.java_lang_String_d() + "/race/popup/tile0.png")), 20 * g.D, 20 * g.D);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    private void cY() {
        if (!this.var_boolean_arr_d[this.dO]) {
            fd.var_ds_a = null;
        } else {
            fd.ev();
        }
        ((G)this.var_java_util_Vector_a.elementAt(this.dO)).aT();
    }

    public final void a(Vector vector, int n2, String string, String string2, boolean[] blArray) {
        this.var_java_util_Vector_a = vector;
        this.var_boolean_arr_d = blArray;
        this.eN = n2;
        this.aE = vector.size() * this.eS - (this.eR - 20 * g.D);
        if (this.aE < 0) {
            this.aE = 0;
        }
        this.K = string;
        this.var_java_lang_String_arr_a = fd.var_fc_c.java_lang_String_arr_a(string2, this.C - 50 * g.D);
        fd.var_ds_a = this;
    }

    @Override
    public final void p() {
        super.p();
        ++this.var_long_d;
        int n2 = 0;
        if (fd.k(2)) {
            this.dO -= 1;
            if (this.dO < 0) {
                this.dO = this.var_java_util_Vector_a.size() - 1;
            }
            n2 = 1;
        } else if (fd.k(8)) {
            this.dO += 1;
            if (this.dO >= this.var_java_util_Vector_a.size()) {
                this.dO = 0;
            }
            n2 = 1;
        }
        if (fd.aj) {
            this.eU = fd.eU;
            this.aJ = false;
            if (fd.b(this.H + this.eO, this.I + this.eP, this.eQ, this.eR)) {
                if (this.bT != 0) {
                    this.aJ = true;
                }
                fd.aj = false;
                this.bS = this.aO;
                this.var_long_a = this.var_long_d;
                this.J = true;
            }
        }
        if (this.J) {
            int n3;
            int n4;
            int n5 = this.eU - fd.hY;
            this.eU = fd.hY;
            long l2 = this.var_long_d - this.var_long_a;
            if (fd.bI) {
                if (this.var_long_d % 2L == 0L) {
                    this.bV = fd.hY;
                    this.t = this.var_long_d;
                }
                this.bT = 0;
                if (Math.abs(n5) < 10 * g.D) {
                    n4 = this.I + this.eP + 10 * g.D;
                    n3 = this.eS;
                    if ((n4 = (this.aO + fd.hY - n4) / n3) >= 0 && n4 < this.var_java_util_Vector_a.size()) {
                        this.dO = n4;
                    }
                }
                if (v.h(fd.int_r()) >= 10 * g.D) {
                    this.f_f = true;
                } else if (l2 > 3L && l2 < 8L) {
                    n4 = this.I + this.eP + 10 * g.D;
                    n3 = this.eS;
                    if ((n4 = (this.aO + fd.hY - n4) / n3) >= 0 && n4 < this.var_java_util_Vector_a.size() && !this.aJ) {
                        this.f_f = false;
                    }
                }
                if (this.aO < 0 || this.aO > this.aE) {
                    this.bS = this.aO = this.bS + n5 / 2;
                }
                this.aP = this.aO;
            }
            if (fd.bJ && fd.b(this.H, this.I, this.C, this.aF)) {
                this.aJ = false;
                n4 = (int)(this.var_long_d - this.t);
                n3 = this.bV - fd.hY;
                if (v.h(n3) > 40 && n4 < 10 && this.aO > 0 && this.aO < this.aE) {
                    this.bT = n3 / n4 * 10;
                }
                this.t = -1L;
                if (Math.abs(n5) < 10 * g.D) {
                    if (l2 <= 4L) {
                        this.f_f = false;
                        this.eT = 5;
                    } else if (!this.f_f) {
                        this.cY();
                    }
                }
                this.J = false;
                fd.bJ = false;
            }
        } else if (fd.bJ && !fd.b(this.H, this.I, this.C, this.aF)) {
            fd.bJ = false;
            fd.var_ds_a = null;
        }
        if (n2 != 0) {
            this.aO = this.dO * this.eS - this.eR / 2 + this.eS / 2;
            if (this.aO > this.aE) {
                this.aO = this.aE;
                return;
            }
            if (this.aO < 0) {
                this.aO = 0;
            }
        }
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                this.cY();
                return;
            }
            case 1: {
                fd.var_ds_a = null;
            }
        }
    }

    public static dt a() {
        if (var_dt_a == null) {
            var_dt_a = new dt();
            return var_dt_a;
        }
        return var_dt_a;
    }

    @Override
    public final void paint(Graphics graphics) {
        int n2;
        int n3;
        fd.N(graphics);
        fd.var_dq_a.a(graphics, this.H, this.I, this.C, this.aF, 0);
        graphics.translate(this.H, this.I);
        graphics.setColor(695195);
        graphics.fillRect(12 * g.D, 12 * g.D, this.C - 24 * g.D, 50 * g.D);
        graphics.setColor(12648440);
        graphics.fillRect(15 * g.D, 15 * g.D, this.C - 30 * g.D, 44 * g.D);
        for (n3 = 0; n3 < this.var_java_lang_String_arr_a.length; ++n3) {
            fd.d.a(graphics, this.var_java_lang_String_arr_a[n3], 20 * g.D, 12 * g.D + 25 * g.D - this.var_java_lang_String_arr_a.length * g.f_j / 2 + n3 * g.f_j, 0);
        }
        i i2 = dk.b(this.eN);
        fd.var_fc_a.a(graphics, this.K, this.eO / 2, this.eP + this.eR / 2 - g.f_l - 20 * g.D, 2);
        i2.a(graphics, this.eO / 2, this.eP + this.eR / 2 + i2.aG, true);
        aT aT2 = w;
        int n4 = this.eR;
        int n5 = this.eQ;
        int n6 = this.eP;
        int n7 = this.eO;
        Graphics graphics2 = graphics;
        aT2.a(0, n7, n6, 0, graphics);
        aT2.a(2, n7 + n5 - aT2.cW, n6, 0, graphics);
        aT2.a(5, n7, n6 + n4 - aT2.cX, 0, graphics);
        aT2.a(7, n7 + n5 - aT2.cW, n6 + n4 - aT2.cX, 0, graphics);
        for (n2 = 0; n2 < (n5 - (aT2.cW << 1)) / aT2.cW; ++n2) {
            aT2.a(1, n7 + (n2 + 1) * aT2.cW, n6, 0, graphics2);
            aT2.a(6, n7 + (n2 + 1) * aT2.cW, n6 + n4 - aT2.cX, 0, graphics2);
        }
        aT2.a(1, n7 + n5 - (aT2.cW << 1), n6, 0, graphics2);
        aT2.a(6, n7 + n5 - (aT2.cW << 1), n6 + n4 - aT2.cX, 0, graphics2);
        for (n2 = 0; n2 < (n4 - (aT2.cX << 1)) / aT2.cX; ++n2) {
            aT2.a(3, n7, n6 + (n2 + 1) * aT2.cX, 0, graphics2);
            aT2.a(4, n7 + n5 - aT2.cW, n6 + (n2 + 1) * aT2.cX, 0, graphics2);
        }
        aT2.a(3, n7, n6 + n4 - (aT2.cX << 1), 0, graphics2);
        aT2.a(4, n7 + n5 - aT2.cW, n6 + n4 - (aT2.cX << 1), 0, graphics2);
        graphics2.setColor(4441283);
        graphics2.fillRect(n7 + aT2.cW, n6 + aT2.cX, n5 - (aT2.cW << 1), n4 - (aT2.cX << 1));
        graphics.translate(this.eO, this.eP);
        graphics.setClip(0, 0, this.eQ, this.eR);
        graphics.translate(0, -this.aP);
        for (n3 = 0; n3 < this.var_java_util_Vector_a.size(); ++n3) {
            G g2 = (G)this.var_java_util_Vector_a.elementAt(n3);
            if (n3 == this.dO && !this.f_f) {
                graphics.setColor(10543802);
                graphics.fillRect(4 * g.D, 10 * g.D + n3 * this.eS, this.eQ - 8 * g.D, this.eS);
            }
            fd.var_fc_a.a(graphics, g2.k, 10 * g.D, 10 * g.D + n3 * this.eS + this.eS / 2 - g.f_l / 2, 0);
        }
        super.paint(graphics);
    }

    @Override
    public final void void_b() {
        if (this.eT > 0) {
            this.eT -= 1;
            if (this.eT == 0) {
                this.cY();
            }
        }
        if (this.bT != 0) {
            if (this.aP < 0 || this.aP > this.aE) {
                this.bT -= this.bT / 4;
                this.aP += this.bT / 20;
                if (this.bT / 10 <= 1) {
                    this.bT = 0;
                }
            }
            if (this.aP < 0) {
                if (this.aP < -this.eR / 2) {
                    this.aP = -this.eR / 2;
                    this.aO = 0;
                    this.bT = 0;
                }
            } else if (this.aP > this.aE) {
                if (this.aP < this.aE + this.eR / 2) {
                    this.aP = this.aE + this.eR / 2;
                    this.aO = this.aE;
                    this.bT = 0;
                }
            } else {
                this.aP += this.bT / 10;
            }
            this.aO = this.aP;
            this.bT -= this.bT / 10;
            if (this.bT / 10 == 0) {
                this.bT = 0;
            }
        } else if (this.aP < 0) {
            this.aO = 0;
        } else if (this.aP > this.aE) {
            this.aO = this.aE;
        }
        if (this.aP != this.aO) {
            this.z = this.aO - this.aP << 2;
            this.A += this.z;
            this.aP += this.A >> 4;
            this.A &= 15;
        }
    }
}

