package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Vector;
import main.GameMidlet;

public final class aW {
    public static boolean al;
    static {
    }

    public final void a(int n2, byte by2, String[] stringArray, String string, String string2, boolean[] blArray) {
        if (fF.b(n2, by2, stringArray, string, string2)) {
            return;
        }
        if (gH.boolean_a(n2, by2, stringArray)) {
            return;
        }
        if (gT.a(n2, by2, stringArray)) {
            fd.eu();
            return;
        }
        if (fd.var_ds_a != null) {
            fd.var_ds_a = null;
        }
        fd.eu();
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            vector.addElement(new G(stringArray[i2], new cc(this, i2, n2, by2)));
        }
        if (string != null) {
            dt.a().a(vector, n2, string, string2, blArray);
            return;
        }
        dr.a().a(vector, 0);
    }

    public final void c(String string, String string2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.ae, new cL(this)));
        fd.var_dD_a.d(0);
        fd.a(string, vector);
        al = true;
    }

    public static void j(byte by2) {
        if (GameMidlet.im == 9) {
            al = false;
        }
        System.out.println("doGetHandler: " + by2 + "    " + dp.aX);
        if (aX.a().var_cS_a != null) {
            switch (by2) {
                case 3: {
                    z.aH();
                    dp.a();
                    dp.cL();
                }
                default: {
                    break;
                }
                case 8: {
                    dp.a().aG = true;
                    k.L();
                    if (dp.ez != -1) {
                        aY.a().Z(dp.ez);
                        dp.ez = -1;
                        break;
                    }
                    if (dp.aX != -1) {
                        fd.var_dk_a.ah(57 + dp.aX);
                        if (fd.bQ && dk.dR == 57) {
                            fd.var_eB_b = new eB();
                            fd.var_eB_b.e(dp.g);
                        }
                        GameMidlet.l.i(4);
                        fd.eu();
                        break;
                    }
                    dp.a().cR();
                    fd.eu();
                    break;
                }
                case 9: {
                    dO.L();
                    if (dk.eh == -1) {
                        if (!dI.aQ) {
                            if (GameMidlet.im == 12) {
                                dk.C = 24;
                                dk.dT = -1;
                                dP.a().N(dp.ew, -1);
                                break;
                            }
                            if (GameMidlet.im == 3) {
                                fd.var_dq_a.cb();
                                dP.a().N(dp.ew, -1);
                                break;
                            }
                            if (dp.aX != -1) {
                                dp.a();
                                dp.cV();
                                break;
                            }
                            if (dp.eC != -1) {
                                fd.ev();
                                dP.a().N(dp.eC, -1);
                                dp.eC = -1;
                                break;
                            }
                            dp.a().cQ();
                            break;
                        }
                        fd.var_dq_a.cb();
                        dI.a().S();
                        fd.eu();
                        break;
                    }
                    dk.dV = -1;
                    break;
                }
                case 10: {
                    if (aI.a == null) {
                        aI.a = new aI();
                    }
                    aX.a().var_cS_a = aI.a;
                    if (aG.X == -1) {
                        aK aK2 = aK.a();
                        aK2.o((byte)51);
                        aK2.l(j.var_java_lang_String_f);
                        aK2.cd();
                        break;
                    }
                    if (aJ.G == null) {
                        aK.a().bz();
                        break;
                    }
                    dP.a().N(25, 0);
                    aJ.bf();
                    aJ.aJ_a().c(GameMidlet.l.ag, false);
                    break;
                }
                case 11: {
                    ba.L();
                    dk.dR = -1;
                    dP.a().N(21, 0);
                    if (dp.f_dk == -1) break;
                    fd.ev();
                    l.a().n(0);
                    break;
                }
                case 12: {
                    if (ed.a == null) {
                        ed.a = new ed();
                    }
                    aX.a().var_cS_a = ed.a;
                    aY aY2 = aY.a();
                    fd.ev();
                    aY2.o((byte)1);
                    aY2.cd();
                }
            }
        }
        GameMidlet.im = by2;
    }

    public static void j(String string) {
        fd.w(string);
    }

    public final void a(String string, boolean bl2) {
        if (bl2) {
            fd.b(string, new bB(this));
            return;
        }
        fd.w(string);
    }

    public static void bG() {
        k.L();
        if (j.X == -1) {
            l.a().M();
        } else {
            dp.a().cR();
        }
        l.a().p(GameMidlet.l.ag);
        j.c = new Hashtable();
        j.d = new Hashtable();
    }

    public final void b(byte by2, byte by3, String string) {
        if (fq.a(by2, by3, string)) {
            return;
        }
        if (by3 == 0) {
            fd.a(string, new bt(this, by2));
            return;
        }
        fd.w(string);
    }
}

