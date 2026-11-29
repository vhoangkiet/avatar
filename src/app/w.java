package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class w {
    private int aL;
    private long f = 0L;
    private int aI;
    private int aY;
    private int aK;
    private boolean B;
    public int aV;
    private int aU;
    public int aN;
    public static int aO;
    private boolean D;
    public static int aP;
    private boolean var_boolean_A;
    private int aS;
    private int aM;
    public int aE;
    private int aJ;
    private long d = 0L;
    private int aF;
    public int x;
    public static int aQ;
    private int ba;
    private int aT;
    private long e = 0L;
    public int I;
    public int aW;
    public int var_int_A;
    private int aZ;
    public boolean var_boolean_z = false;
    public boolean C;
    private int aX;
    private int H;
    private long a;
    public int var_int_z;
    public int y;
    private int bb;
    public int aH;
    private int aG;
    public static int aR;

    public w() {
        this.var_boolean_A = false;
        this.aT = 0;
        this.aU = 0;
        this.C = false;
        this.D = false;
    }

    static {
    }

    public final void u(int n2) {
        this.aS = n2;
        this.aG();
    }

    private void aG() {
        if (!fd.bI) {
            aP = this.aS / this.aI * this.aL - this.aG / 2 + this.aL / 2;
            if (aP < 0) {
                aP = 0;
            }
            if (aP > this.aE) {
                aP = this.aE;
            }
            if (this.aS / this.aI > this.aJ - 1 || this.aS / this.aI == 0) {
                aO = aP;
            }
            if ((aR = this.aS % this.aI * this.aK - this.aH / 2 + this.aK / 2) < 0) {
                aR = 0;
            }
            if (aR > this.aN) {
                aR = this.aN;
            }
            if (this.aS % this.aI > this.aI - 1 || this.aS % this.aI == 0) {
                aQ = aR;
            }
        }
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        this.var_boolean_A = false;
        this.H = n2;
        this.I = n3;
        this.aJ = n7 / n5;
        this.aI = n6 / n4;
        this.aM = n10;
        this.aK = n4;
        this.aL = n5;
        this.aF = n6;
        this.aG = n9;
        this.aH = n8;
        this.aS = 0;
        aP = 0;
        aO = 0;
        this.aE = n7 - this.aG;
        if (this.aE < 0) {
            this.aE = 0;
        }
        aR = 0;
        aQ = 0;
        this.aN = n6 - this.aH;
        if (this.aN < 0) {
            this.aN = 0;
        }
        this.var_boolean_z = true;
        this.d = 0L;
    }

    public final String a() {
        return "cmy=" + aP + " cmtoY=" + aO + " cmyLim=" + this.aE + " disY=" + this.aG + " hOne=" + this.aL + " sizeW=" + this.aI + " sizeH=" + this.aJ + " size=" + this.aM + " isShow=" + this.var_boolean_z + " k\u00e9oTay=" + this.C + " gi\u1eefChu\u1ed9t=" + fd.bI;
    }

    public final void aF() {
        ++this.d;
        this.B = false;
        if (fd.var_boolean_arr_g[8]) {
            this.aS += this.aI;
            if (this.aS >= this.aM) {
                this.aS = 0;
            }
        } else if (fd.var_boolean_arr_g[2]) {
            this.aS -= this.aI;
            if (this.aS < 0) {
                this.aS = this.aM - 1;
            }
        } else if (fd.var_boolean_arr_g[6]) {
            this.aS += 1;
            if (this.aS >= this.aM) {
                this.aS = 0;
            }
        } else if (fd.var_boolean_arr_g[4]) {
            this.aS -= 1;
            if (this.aS < 0) {
                this.aS = this.aM - 1;
            }
        }
        if (fd.var_boolean_arr_g[4] || fd.var_boolean_arr_g[6] || fd.var_boolean_arr_g[8] || fd.var_boolean_arr_g[2]) {
            this.B = true;
            fd.var_dF_e.a(this.aS, false);
            fd.var_boolean_arr_g[4] = false;
            fd.var_boolean_arr_g[6] = false;
            fd.var_boolean_arr_g[8] = false;
            fd.var_boolean_arr_g[2] = false;
        }
        if (this.B) {
            this.aG();
        }
        if (fd.var_ds_a == null && fd.var_av_a == null) {
            if (this.aZ > 0) {
                this.aZ -= 1;
                if (this.aZ == 0 && fd.var_dF_e != eb.var_eb_a) {
                    fd.var_dF_e.a(this.aS, true);
                    return;
                }
            } else {
                if (fd.aj && fd.a(this.H, this.I, this.aF, this.aG)) {
                    this.bb = fd.eU;
                    this.ba = fd.hZ;
                    fd.aj = false;
                    this.a = this.d;
                    this.aT = aO;
                    this.aU = aQ;
                    this.C = true;
                    this.aV = 0;
                    this.aW = 0;
                }
                if (this.C) {
                    long l2 = this.d - this.a;
                    int n2 = this.bb - fd.hY;
                    this.bb = fd.hY;
                    int n3 = this.ba - fd.hX;
                    this.ba = fd.hX;
                    if (fd.bI) {
                        if (this.d % 2L == 0L) {
                            this.aX = fd.hY;
                            this.aY = fd.hX;
                            this.e = this.d;
                            this.f = this.d;
                        }
                        this.aV = 0;
                        this.aW = 0;
                        if (aP > 0 && aP < this.aE) {
                            this.aT = aP = this.aT + n2;
                        } else {
                            aP = this.aT + fd.int_r() / 2;
                        }
                        if (aR > 0 && aR < this.aN) {
                            this.aU = aR = this.aU + n3;
                        } else {
                            aR = this.aU + fd.int_q() / 2;
                        }
                        aO = aP;
                        aQ = aR;
                        if (l2 < 20L) {
                            n2 = (aP + fd.hY - this.I) / this.aL;
                            n3 = (aR + fd.hX - this.H) / this.aK;
                            this.aS = n2 * this.aI + n3;
                            if (this.aS < 0) {
                                this.aS = 0;
                            }
                            if (this.aS >= this.aJ * this.aI) {
                                this.aS = this.aJ * this.aI - 1;
                            }
                            fd.var_dF_e.a(this.aS, false);
                        }
                        if (v.h(fd.int_r()) < 10 * g.D && v.h(fd.int_q()) < 10 * g.D) {
                            if (l2 > 3L && l2 < 8L) {
                                this.D = false;
                                fd.var_dF_e.b(false);
                            }
                        } else {
                            fd.var_dF_e.b(true);
                        }
                    }
                    if (fd.bJ) {
                        this.C = false;
                        n2 = (int)(this.d - this.e);
                        n3 = this.aX - fd.hY;
                        int n4 = this.aY - fd.hX;
                        if (v.h(n3) > 40 && n2 < 20 && aP > 0 && aP < this.aE) {
                            this.aV = n3 / n2 * 10;
                        }
                        n2 = (int)(this.d - this.f);
                        if (v.h(n4) > 40 && n2 < 20 && aR > 0 && aR < this.aN) {
                            this.aW = n4 / n2 * 10;
                        }
                        this.e = -1L;
                        this.f = -1L;
                        if (v.h(fd.int_r()) < 10 * g.D && v.h(fd.int_q()) < 10 * g.D) {
                            if (l2 <= 4L) {
                                this.aZ = 5;
                                fd.var_dF_e.b(false);
                            } else {
                                fd.var_dF_e.a(this.aS, true);
                                if (fd.var_dF_e != eb.var_eb_a) {
                                    fd.var_dF_e.b(true);
                                }
                            }
                            this.D = false;
                        }
                        fd.bJ = false;
                    }
                }
            }
        }
    }

}

