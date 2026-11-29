package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class at
extends aF {
    private long i;
    public static at a;
    private static int aO;
    private int bV;
    private static int bP;
    private static int bQ;
    private static int z;
    private Hashtable f;
    private Vector x;
    private static int aP;
    private int bS;
    private int H;
    private int bU;
    private int C;
    private int aD;
    private int bM;
    private int bR;
    private int bN;
    private int bL;
    private int bT;
    private int bO;
    private int aF;
    private String q = "";
    private boolean J;
    private String p = "";
    private Vector w = new Vector();
    private static int aE;
    private byte al;
    private static int A;
    private int I;

    public at() {
        this.x = new Vector();
        this.bM = 5;
        this.bN = 5;
        this.bO = 30;
        this.bR = 0;
        this.bS = 0;
        this.J = false;
        this.aU();
        this.c = new G(et.ae, 0);
        bQ = g.f_j;
    }

    static {
        bQ = 14;
    }

    private void g(String string) {
        int n2;
        if ((n2 = string.indexOf("\u0118")) != -1) {
            String string2 = string.substring(0, n2);
            this.b(string2, "");
            string = string.substring(n2 + 1);
            n2 = string.indexOf("\n");
            if (n2 != -1) {
                string2 = string.substring(0, n2);
                this.b(string2, "\u0118");
                string = string.substring(n2 + 1);
                this.g(string);
                return;
            }
            this.b(string, "\u0118");
            return;
        }
        this.b(string, "");
    }

    @Override
    public final void paint(Graphics graphics) {
        Object object;
        int n2;
        fd.N(graphics);
        fd.var_dq_a.a(graphics, this.H, this.I, this.aF, this.C, 0, 0, dM.a().fQ, this.bO, dM.bj, 1, 1, dM.a().w, dM.a().v, this.p);
        graphics.setClip(this.H + 4, this.I + dM.bj + 4 * g.D, this.C - 8, this.aF - dM.bj - 8 * g.D);
        graphics.translate(this.H + this.bL, this.I + dM.bj);
        graphics.translate(0, -aP);
        graphics.setColor(0);
        for (n2 = 0; n2 < this.w.size(); ++n2) {
            int n3;
            object = (er)this.w.elementAt(n2);
            if (((dE)object).I <= aP - 10 || ((dE)object).I >= aP + this.aF) continue;
            if (((er)object).O.length() > 2 && ((er)object).O.substring(0, 1).equals("\u00b6")) {
                n3 = Integer.parseInt(((er)object).O.substring(1, ((er)object).O.length()), 16);
                dM.c(((dE)object).H, ((dE)object).I, fd.var_int_C - (((dE)object).H << 1), 1, n3, graphics);
                continue;
            }
            n3 = ((dE)object).H;
            if (((er)object).he == 2) {
                n3 += (this.C - 30) / 2 + 4;
            } else if (((er)object).he == 1) {
                n3 += this.C - 30 + 10;
            }
            if (((er)object).O.length() > 2 && ((er)object).O.substring(0, 1).equals("\u0118")) {
                fd.d.a(graphics, ((er)object).O.substring(1, ((er)object).O.length()), n3, ((dE)object).I, ((er)object).he);
                continue;
            }
            if (((er)object).O.length() > 1 && ((er)object).O.substring(0, 1).equals("0")) {
                graphics.setColor(8654855);
                int n4 = fd.var_fc_c.a(((er)object).O.substring(1)) + 20;
                graphics.fillRect(n3 - n4 / 2, ((dE)object).I + g.f_l / 2 - g.m / 2 - 1, n4, fd.var_fc_c.f());
                fd.var_fc_c.a(graphics, ((er)object).O.substring(1), n3, ((dE)object).I + g.f_l / 2 - g.f_j / 2, ((er)object).he);
                continue;
            }
            fd.var_fc_a.a(graphics, ((er)object).O, n3, ((dE)object).I, ((er)object).he);
        }
        for (n2 = 0; n2 < this.x.size(); ++n2) {
            object = (dW)this.x.elementAt(n2);
            if (((dW)object).ac + ((dW)object).cZ <= aP || ((dW)object).ac >= aP + this.aF) continue;
            graphics.drawImage((Image)this.f.get(String.valueOf(((dW)object).bI)), ((dW)object).bJ * ((this.C - (this.bL << 1)) / 2), ((dW)object).ac, ((dW)object).ad);
        }
        super.paint(graphics);
    }

    @Override
    public final void p() {
        if (System.currentTimeMillis() - this.i >= 1000L) {
            this.i = System.currentTimeMillis();
        }
        this.aD += 1;
        int n2 = 0;
        if (bP != 0) {
            int n3 = bP;
            bP = n3 + (-n3 >> 1);
        }
        if (bP == -1) {
            bP = 0;
        }
        if (fd.aj && fd.a(this.H, this.I, this.C, this.aF) && !this.J) {
            this.bS = aP;
            this.J = true;
            this.bT = 0;
        }
        if (this.J) {
            int n4 = fd.int_r();
            if (fd.bI) {
                if (fd.ia % 3 == 0) {
                    this.bV = fd.hY;
                    this.bU = this.aD;
                }
                aO = this.bS + n4;
                this.bT = 0;
                if (aO < 0 || aO > aE) {
                    aO = this.bS + n4 / 2;
                }
                aP = aO;
            }
            if (fd.bJ) {
                this.J = false;
                int n5 = this.aD - this.bU;
                int n6 = this.bV - fd.hY;
                if (v.h(n6) > 40 && n5 < 10 && aO > 0 && aO < aE) {
                    this.bT = n6 / n5 * 10;
                }
                this.bU = -1;
                if (Math.abs(n4) < 10) {
                    aO = this.bS + n4;
                }
            }
        }
        if (fd.i[2]) {
            aO -= 14;
            n2 = 1;
        } else if (fd.i[8]) {
            n2 = 1;
            aO += 14;
        }
        if (n2 != 0) {
            if (aO < 0) {
                aO = 0;
            }
            if (aO > aE) {
                aO = aE;
            }
        }
        if (this.bT != 0) {
            if (aP < 0 || aP > aE) {
                this.bT -= this.bT / 4;
                aP += this.bT / 20;
                if (this.bT / 10 <= 1) {
                    this.bT = 0;
                }
            }
            if (aP < 0) {
                if (aP < -this.aF / 2) {
                    aP = -this.aF / 2;
                    aO = 0;
                    this.bT = 0;
                }
            } else if (aP > aE) {
                if (aP < aE + this.aF / 2) {
                    aP = aE + this.aF / 2;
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
        super.p();
    }

    private void aU() {
        this.C = fd.var_int_C - 20;
        this.aF = fd.aF - fd.fp - 20;
    }

    public final void a(Hashtable hashtable, String string, String string2, byte by2) {
        int n2;
        this.aD = 0;
        this.b = null;
        if (by2 != -1) {
            this.b = new G(et.aP, 1);
        }
        this.al = by2;
        this.bR = 0;
        this.bO = fd.var_fc_a.a(string) + 20 * g.D;
        if (this.bO < 50 + 20 * g.D) {
            this.bO = 50 + 20 * g.D;
        }
        this.f = hashtable;
        this.p = string;
        this.q = string2;
        this.w.removeAllElements();
        this.x.removeAllElements();
        int n3 = 0;
        this.bM = 0;
        this.bN = -10;
        block2: while ((n2 = string2.indexOf("\u00b5")) != -1) {
            String string3;
            String string4 = string2.substring(0, n2);
            string2 = string2.substring(n2 + 1, string2.length());
            if (n3 != 0) {
                n2 = string4.indexOf(",");
                string3 = string4.substring(0, n2);
                string4 = string4.substring(n2 + 1, string4.length());
                n2 = string4.indexOf(",");
                int n4 = Integer.parseInt(string4.substring(0, n2));
                boolean bl2 = Integer.parseInt(string4.substring(n2 + 1, string4.length())) != 0 ? true : false;
                Image image = (Image)this.f.get(string3);
                int n5 = 0;
                if (n4 == 17) {
                    n5 = 1;
                } else if (n4 == 24) {
                    n5 = 2;
                }
                dW dW2 = new dW(this, Integer.parseInt(string3), n5, this.bN + bQ + 5, n4, bl2);
                image.getWidth();
                dW2.cZ = image.getHeight();
                if (bl2) {
                    dW dW3 = (dW)this.x.elementAt(this.x.size() - 1);
                    n4 = ((Image)this.f.get(String.valueOf(dW3.bI))).getHeight();
                    if (image.getHeight() > n4) {
                        dW3.ac += image.getHeight() - n4;
                    }
                    dW2.ac = dW3.ac + n4 - image.getHeight();
                }
                this.bN = dW2.ac + image.getHeight() - 10;
                this.x.addElement(dW2);
                string4 = "";
            }
            int n6 = n3 = n3 == 0 ? 1 : 0;
            while (true) {
                if ((n2 = string4.indexOf("\u00b6")) != -1) {
                    string3 = string4.substring(0, n2);
                    string4 = string4.substring(n2 + 1, string4.length());
                    try {
                        Integer.parseInt(string3, 16);
                        this.g("\u00b6".concat(String.valueOf(string3)));
                        this.bN -= bQ / 2;
                    }
                    catch (Exception exception) {
                        this.g(string3);
                    }
                    continue;
                }
                if (!string4.equals("")) {
                    this.g(string4.substring(0, string4.length() - 1));
                }
                if (string2.indexOf("\u00b5") != -1 || string2.indexOf("\u00b6") == -1) continue block2;
                string4 = string2;
                string2 = "";
            }
        }
        this.g(string2);
        this.bL = 9 * g.D;
        if (this.bR < 140 * g.D) {
            this.bR = 140 * g.D;
        }
        if (this.bR >= 120 && this.bR < this.C - 30) {
            this.C = this.bR + 20 * g.D;
            this.bL = 10 * g.D;
        }
        if (this.bN + 10 + (bQ << 1) < this.aF - 30) {
            this.aF = this.bN + 10 + (bQ << 1) + 20;
        }
        if (this.aF < 80 * g.D + dF.fp) {
            this.aF = 80 * g.D + dF.fp;
        }
        if ((aE = this.bN - (this.aF - dM.bj - 2 * g.f_E - (bQ << 1))) < 0) {
            aE = 0;
        }
        aO = 0;
        aP = 0;
        this.H = (fd.var_int_C - this.C) / 2;
        this.I = (fd.aF - fd.fp - this.aF) / 2;
        this.i = System.currentTimeMillis();
    }

    private void a(String string, String string2, int n2) {
        String[] stringArray;
        int n3 = 0;
        if (string.indexOf("tem") != -1) {
            n3 = 1;
            stringArray = fd.d.java_lang_String_arr_a(string, this.C - 30 - 8 * g.D);
        } else {
            stringArray = fd.var_fc_a.java_lang_String_arr_a(string, this.C - 30 - 8 * g.D);
        }
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n4 = n3 != 0 ? fd.d.a(stringArray[i2]) : fd.var_fc_a.a(stringArray[i2]);
            if (n4 > this.bR) {
                this.bR = n4;
            }
            er er2 = new er(this.bM, this.bN += bQ, string2 + stringArray[i2]);
            new er(this.bM, this.bN += bQ, string2 + stringArray[i2]).he = n2;
            this.w.addElement(er2);
        }
    }

    public static at a() {
        if (a == null) {
            a = new at();
            return a;
        }
        return a;
    }

    public final void aV() {
        this.aU();
        at at2 = this;
        at2.a(at2.f, this.p, this.q, this.al);
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.w.removeAllElements();
                this.x.removeAllElements();
                this.f.clear();
                fd.var_aF_a = null;
                fd.eu();
                a = null;
                return;
            }
            case 1: {
                aY.a().l(this.al);
            }
        }
    }

    private void b(String string, String string2) {
        if (!string.equals("")) {
            int n2 = string.indexOf("\u0119");
            if (n2 != -1) {
                String string3 = string.substring(0, n2);
                if (!string3.equals("")) {
                    this.a(string3, string2, 0);
                }
                int n3 = Integer.parseInt(string.substring(n2 + 1, n2 + 2));
                if ((n2 = (string = string.substring(n2 + 2, string.length())).indexOf("\n")) != -1) {
                    this.a(string.substring(0, n2), string2, n3);
                    this.b(string.substring(n2 + 1), string2);
                    return;
                }
                this.a(string, string2, n3);
                return;
            }
            this.a(string, string2, 0);
        }
    }

}

