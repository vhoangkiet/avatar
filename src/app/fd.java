package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 *  javax.microedition.lcdui.List
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

public final class fd
extends Canvas
implements Runnable,
CommandListener {
    public static int ia;
    public static int ib;
    public static int hZ;
    public static fc d;
    public static h y;
    private static Command var_javax_microedition_lcdui_Command_b;
    private static Vector aJ;
    public static boolean aj;
    public static int id;
    public static w var_w_a;
    public static int cfr_renamed_1;
    public static boolean bI;
    public static int ii;
    public static long var_long_C;
    private long D = 0L;
    private static boolean bR;
    public static Image K;
    private static boolean bK;
    public static byte var_byte_bP;
    public static boolean bJ;
    public static int hY;
    public static boolean bO;
    public static av var_av_a;
    public static boolean bL;
    private int ij;
    public static int var_int_C;
    public static int aF;
    public static fc var_fc_b;
    public static dq var_dq_a;
    public static fc f;
    public static h[] l;
    public static fc var_fc_c;
    public static boolean[] var_boolean_arr_h;
    public static fc var_fc_e;
    public static Vector aI;
    public static fc var_fc_g;
    public static dF var_dF_e;
    public static aF var_aF_a;
    public static int eU;
    private int il;
    public static eB var_eB_b;
    public static G ah;
    public static fc var_fc_h;
    private int ik;
    public static int ih;
    public static dk var_dk_a;
    public static Vector aG;
    public static Vector aH;
    public static boolean[] i;
    public static boolean var_boolean_bP;
    private static aU var_aU_a;
    private static Object var_java_lang_Object_a;
    public static Image L;
    private static long[] var_long_arr_a;
    public static int hX;
    public static int ch;
    private static boolean bH;
    private static Command var_javax_microedition_lcdui_Command_c;
    public static int fp;
    public static boolean bN;
    public static fc var_fc_a;
    public static boolean[] var_boolean_arr_g;
    public static int ic;
    public static dD var_dD_a;
    private static boolean bM;
    public static int ig;
    public static dd var_dd_a;
    public static boolean bQ;
    private static int ie;
    public static ds var_ds_a;
    public static fd var_fd_b;

    public fd() {
        String string;
        this.setFullScreenMode(true);
        var_int_C = this.getWidth();
        id = aF = this.getHeight();
        new et();
        g.D = 1;
        if (v.java_lang_String_a(GameMidlet.fi) == null) {
            app.aG.I();
        }
        ii = 0;
        var_fc_a = new fc(0);
        var_fc_b = new fc(1);
        var_fc_c = new fc(2);
        d = new fc(3);
        var_fc_e = new fc(4);
        f = new fc(5);
        var_fc_g = new fc(6);
        var_fc_h = new fc(7);
        var_dq_a = new dq();
        dF.fm = var_fc_a.f() + 6;
        g.f_j = (byte)d.f();
        g.k = (byte)var_fc_b.f();
        g.f_l = (byte)var_fc_a.f();
        g.m = (byte)f.f();
        this.eo();
        ib = var_int_C / 2;
        ic = aF / 2;
        var_fd_b = this;
        System.gc();
        eu.aL(0);
        bK = this.getKeyCode(8) == -20 ? true : false;
        if ((int)(bK ? 1 : 0) != 0) {
            eu.aL(1);
        }
        bL = (string = System.getProperty("microedition.platform")).indexOf("RIM") == 0 || string.indexOf("BlackBerry") == 0 ? true : false;
        bM = string.indexOf("NX") == 0 ? true : false;
        bN = string.indexOf("NokiaN7") == 0 ? true : false;
        var_boolean_bP = this.hasPointerEvents();
        if (bL) {
            ie = 5;
            if (string.indexOf("BlackBerry") == 0) {
                ie = 1;
            }
            eu.aL(3);
            fd fd2 = this;
            fd2.setCommandListener(fd2);
            var_javax_microedition_lcdui_Command_c = new Command(et.ae, 2, 1);
            var_javax_microedition_lcdui_Command_b = new Command(et.ad, 1, 1);
            this.addCommand(var_javax_microedition_lcdui_Command_b);
            this.addCommand(var_javax_microedition_lcdui_Command_c);
        }
        if (bM) {
            ie = 2;
        }
        if (bL || bM) {
            var_long_arr_a = new long[4];
        }
        eu.h((var_fd_b.getGameAction(48) == 0 && var_fd_b.getGameAction(49) == 0 && var_fd_b.getGameAction(50) == 0 && var_fd_b.getGameAction(51) == 0 && var_fd_b.getGameAction(52) == 0 && var_fd_b.getGameAction(53) == 0 && var_fd_b.getGameAction(54) == 0 && var_fd_b.getGameAction(55) == 0 && var_fd_b.getGameAction(56) == 0 && var_fd_b.getGameAction(57) == 0 ? 1 : 0) != 0);
        v.U();
        var_ds_a = new dr();
        var_dD_a = new dD();
        new j();
        var_dd_a = new dd();
        var_dk_a = new dk();
        var_w_a = new w();
        dK.a().dk();
        var_dq_a.bW();
        if (this.hasPointerEvents()) {
            aJ = new Vector();
        }
        fd.aR();
        ch = (int)(Runtime.getRuntime().totalMemory() / 1024L) / 17;
        if (ch < 60) {
            ch = 60;
        }
    }

    static {
        var_long_C = fw.a();
        var_boolean_arr_g = new boolean[14];
        var_boolean_arr_h = new boolean[14];
        i = new boolean[14];
        var_int_C = 0;
        aG = new Vector();
        aH = new Vector();
        var_boolean_bP = false;
        bQ = false;
        cfr_renamed_1 = -1;
        var_java_lang_Object_a = new Object();
        fp = 0;
        ii = 1;
        bR = false;
        var_byte_bP = (byte)0;
        aI = new Vector();
        l = new h[3];
    }

    public static String a(int n2, int n3, int n4, boolean bl2) {
        String string = "";
        if (n2 > 0) {
            string = string + fd.a(n2) + et.aD;
        }
        if (n3 > 0) {
            if (n2 > 0) {
                string = string + " - ";
            }
            string = string + fd.a(n3) + et.aE;
        }
        if (n4 >= 0) {
            if (!string.equals("")) {
                string = string + " - ";
            }
            string = string + fd.a(n4) + et.aF;
        }
        return string;
    }

    public static void es() {
        bJ = false;
        bI = false;
        for (int i2 = 0; i2 < 14; ++i2) {
            fd.i[i2] = false;
        }
    }

    public static String a(int n2) {
        String string = "";
        int n3 = n2 / 1000 + 1;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (n2 < 1000) {
                string = n2 + string;
                break;
            }
            int n4 = n2 % 1000;
            string = n4 == 0 ? ".000".concat(String.valueOf(string)) : (n4 < 10 ? ".00" + n4 + string : (n4 < 100 ? ".0" + n4 + string : "." + n4 + string));
            n2 /= 1000;
        }
        return string;
    }

    public static void b(int n2, int n3, int n4, int n5, int n6) {
        aI.addElement(new aP(n3, n4, n2, -1, null, n6, -1, -1));
    }

    public static void a(int n2, int n3, be be2, be be3, be be4) {
        String string = "";
        Vector<G> vector = new Vector<G>();
        if (n2 > 0) {
            vector.addElement(new G(n3 <= 0 ? et.ap : et.aD, be2));
            string = " " + n2 + et.aD;
        }
        if (n3 > 0) {
            vector.addElement(new G(n2 <= 0 ? et.ap : et.aE, be3));
            string = " " + n3 + et.aE;
        }
        string = vector.size() == 1 ? et.dG + string + " " + et.aq + " ?" : et.bH + " \n" + n2 + et.aD + " - " + n3 + " " + et.aE;
        if (be4 == null) {
            vector.addElement(ah);
        } else {
            vector.addElement(new G(et.aq, be4));
        }
        fd.a(string, vector);
    }

    public final void eo() {
        var_int_C = this.getWidth();
        aF = this.getHeight();
        g.F = 20;
        if (var_int_C < 176) {
            g.F = 4;
        }
        if (dK.aS && var_boolean_bP) {
            var_aU_a = new aU();
        } else {
            bO = false;
            var_aU_a = null;
        }
        id = aF;
        ib = var_int_C / 2;
        var_dq_a.bW();
        ic = aF / 2;
        var_dq_a.U();
        if (var_ds_a != null) {
            var_ds_a = null;
        }
        if (dl.b != null) {
            dl.a().cr();
        }
        app.f.a().b(dk.dR);
        if (eb.var_eb_a != null) {
            eb.U();
        }
        if (dM.var_dM_a != null) {
            dM.a().dB();
        }
        if (var_dD_a != null) {
            var_dD_a.dh();
            dD dD2 = var_dD_a;
            dD2.d(dD2.aP);
        }
        if (var_dF_e != null) {
            if (var_dF_e == ee.var_ee_a) {
                ee.a();
            }
            if (s.var_s_a == var_dF_e) {
                s.var_s_a.U();
            }
            if (dw.var_dw_a != null) {
                dw.var_dw_a.da();
            }
            if (dx.b != null) {
                dx.a().dc();
            }
            if (ei.a == var_dF_e) {
                ei.a.dK();
            }
            if (r.a == var_dF_e) {
                r.a.ap();
            }
        }
        if (var_dd_a != null) {
            var_dd_a.ce();
        }
        if (E.var_E_a != null) {
            E.a().aS();
        }
        if (at.a != null) {
            at.a().aV();
        }
        if (var_boolean_bP && dF.C == null) {
            aL.i(et.bx);
            dF.C = aL.a("bpa");
            dF.D = aL.a("icon_chat");
            aL.h();
        }
        if (var_dF_e != null) {
            if (var_dF_e == em.var_em_a) {
                em.a().dM();
            }
            if (var_dF_e == dK.var_dK_a) {
                dK.a().dk();
            }
            if (var_dF_e == dj.a()) {
                dj.a().cg();
            }
            if (var_dF_e == dC.a()) {
                dC.a().de();
            }
            if (var_aF_a != null) {
                var_aF_a = null;
            }
        }
    }

    @Override
    public final void run() {
        bH = true;
        while (bH) {
            try {
                if (this.ij > 0) {
                    this.ij -= 1;
                    if (this.ij == 0) {
                        Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).vibrate(0);
                    }
                }
                long l2 = System.currentTimeMillis();
                if ((ia += 1) > 10000) {
                    ia = 0;
                }
                if (cfr_renamed_1 != -1) {
                    if (cfr_renamed_1 == 1) {
                        this.ik += 15;
                    } else {
                        this.il += 1;
                        if (this.il >= 8) {
                            this.il = 0;
                        }
                    }
                    if (this.ik >= ic) {
                        this.ik = 0;
                        cfr_renamed_1 = -1;
                    }
                }
                if (cfr_renamed_1 != 0) {
                    int n2;
                    if (var_aU_a != null) {
                        var_aU_a.bF();
                    }
                    if (var_eB_b != null && var_av_a == null) {
                        var_eB_b.p();
                    }
                    if (aG.size() > 0) {
                        for (n2 = 0; n2 < aG.size(); ++n2) {
                            ((aA)aG.elementAt(n2)).j();
                        }
                    }
                    if (var_dF_e != null) {
                        Object object;
                        if (E.z) {
                            E.a().p();
                        }
                        if (aH.size() <= 0) {
                            if (var_byte_bP > 0) {
                                var_byte_bP = (byte)(var_byte_bP - 1);
                            }
                        } else {
                            if (var_byte_bP < g.k) {
                                var_byte_bP = (byte)(var_byte_bP + 1);
                            }
                            object = (er)aH.elementAt(0);
                            ((dE)object).H -= 2;
                            if (((dE)object).H < ((er)object).hd) {
                                aH.removeElementAt(0);
                            }
                        }
                        var_dF_e.void_b();
                        fA.eB();
                        if (!(var_dF_e instanceof dl) && en.a().bq) {
                            fP.c(System.currentTimeMillis());
                        }
                        if (fd.var_w_a.var_boolean_z) {
                            object = var_w_a;
                            if (var_ds_a == null && var_av_a == null) {
                                if (((w)object).aV == 0) {
                                    if (w.aO < 0) {
                                        w.aP = 0;
                                    } else if (w.aO > ((w)object).aE) {
                                        w.aP = ((w)object).aE;
                                    }
                                } else {
                                    if (w.aO < 0 || w.aO > ((w)object).aE) {
                                        if (((w)object).aV > 500) {
                                            ((w)object).aV = 500;
                                        } else if (((w)object).aV < -500) {
                                            ((w)object).aV = -500;
                                        }
                                        ((w)object).aV -= ((w)object).aV / 5;
                                        if (v.h(((w)object).aV / 10) <= 10) {
                                            ((w)object).aV = 0;
                                        }
                                    }
                                    w.aP = w.aO += ((w)object).aV / 15;
                                    ((w)object).aV -= ((w)object).aV / 20;
                                }
                                if (((w)object).aW == 0) {
                                    if (w.aQ < 0) {
                                        w.aR = 0;
                                    } else if (w.aQ > ((w)object).aN) {
                                        w.aR = ((w)object).aN;
                                    }
                                } else {
                                    if (w.aQ < 0 || w.aQ > ((w)object).aN) {
                                        if (((w)object).aW > 500) {
                                            ((w)object).aW = 500;
                                        } else if (((w)object).aW < -500) {
                                            ((w)object).aW = -500;
                                        }
                                        ((w)object).aW -= ((w)object).aW / 5;
                                        if (v.h(((w)object).aW / 10) <= 10) {
                                            ((w)object).aW = 0;
                                        }
                                    }
                                    w.aR = w.aQ += ((w)object).aW / 15;
                                    ((w)object).aW -= ((w)object).aW / 20;
                                }
                                if (w.aO != w.aP) {
                                    ((w)object).var_int_z = w.aP - w.aO << 2;
                                    ((w)object).var_int_A += ((w)object).var_int_z;
                                    w.aO += ((w)object).var_int_A >> 4;
                                    ((w)object).var_int_A &= 15;
                                }
                                if (w.aQ != w.aR) {
                                    ((w)object).x = w.aR - w.aQ << 2;
                                    ((w)object).y += ((w)object).x;
                                    w.aQ += ((w)object).y >> 4;
                                    ((w)object).y &= 15;
                                }
                            }
                        }
                        if (var_av_a != null) {
                            var_av_a.p();
                        } else if (var_aF_a != null) {
                            if (var_eB_b == null) {
                                var_aF_a.p();
                            }
                        } else if (var_ds_a != null) {
                            var_ds_a.p();
                            if (var_ds_a != null) {
                                var_ds_a.void_b();
                            }
                        } else {
                            if (var_aF_a == null && !E.z) {
                                var_dF_e.p();
                            }
                            if (fd.var_w_a.var_boolean_z && var_aF_a == null) {
                                var_w_a.aF();
                            }
                        }
                        if (ia % 20 == 10) {
                            j.K();
                            app.aG.K();
                            if ((byte)(Runtime.getRuntime().freeMemory() / 1024L) < 100) {
                                System.gc();
                            }
                        }
                    }
                    if (var_eB_b != null) {
                        var_eB_b.void_b();
                    }
                    aj = false;
                    bJ = false;
                    for (n2 = 0; n2 < aI.size(); ++n2) {
                        ((aP)aI.elementAt(n2)).bE();
                    }
                    if (bL || bM) {
                        for (n2 = 0; n2 < 4; ++n2) {
                            if (!i[(n2 << 1) + 2] || System.currentTimeMillis() / 100L - var_long_arr_a[n2] <= (long)ie) continue;
                            fd.i[(n2 << 1) + 2] = false;
                        }
                    }
                }
                this.repaint();
                if (bL) {
                    Object object = var_java_lang_Object_a;
                    synchronized (object) {
                        try {
                            var_java_lang_Object_a.wait(1000L);
                        }
                        catch (InterruptedException interruptedException) {
                            interruptedException.printStackTrace();
                        }
                    }
                }
                this.serviceRepaints();
                long l3 = System.currentTimeMillis() - l2;
                try {
                    if (l3 < var_long_C) {
                        Thread.sleep(var_long_C - l3);
                        continue;
                    }
                    Thread.sleep(1L);
                }
                catch (InterruptedException interruptedException) {
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public static String a(String string, int n2) {
        String string2 = "";
        for (int i2 = 0; i2 < string.length(); ++i2) {
            string2 = string2 + (char)(string.charAt(i2) + n2);
        }
        return string2;
    }

    public static boolean boolean_q() {
        if (dF.C != null && var_av_a == null && var_ds_a == null && var_dF_e == dp.a()) {
            return true;
        }
        return false;
    }

    public static void h(String string) {
        if (!dI.aQ && !string.equals("")) {
            er er2 = new er(string, -var_fc_a.a(string));
            new er(string, -var_fc_a.a(string)).H = var_int_C + 10;
            aH.addElement(er2);
            if (var_byte_bP == 0) {
                var_byte_bP = (byte)1;
            }
        }
    }

    protected final void pointerReleased(int n2, int n3) {
        fA.fv();
        bI = false;
        bJ = true;
        hX = n2;
        hY = n3;
    }

    public static void x(String string) {
        var_dD_a.a(string, null, null);
        var_dD_a.d(1);
    }

    public static void ev() {
        fd.x(et.ac);
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command != null && command != List.SELECT_COMMAND) {
            if (command == null) {
                if (var_dF_e == ep.a) {
                    dI.a().S();
                } else {
                    dp.a().S();
                }
                Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent((Displayable)this);
                this.setFullScreenMode(true);
                dJ.aR = false;
            }
        } else {
            List list = (List)displayable;
            if (list != null && list.getSelectedIndex() != 0) {
                dI.aQ = true;
                dI.a().S();
            }
            dJ.aR = false;
            Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent((Displayable)this);
            this.setFullScreenMode(true);
        }
        if (command == var_javax_microedition_lcdui_Command_b) {
            fd.var_boolean_arr_g[12] = true;
            return;
        }
        if (command == var_javax_microedition_lcdui_Command_c) {
            fd.var_boolean_arr_g[13] = true;
        }
    }

    public final void keyPressed(int n2) {
        block44: {
            long l2;
            block46: {
                block45: {
                    if (cfr_renamed_1 != -1) break block44;
                    this.D = System.currentTimeMillis();
                    if (!bK) break block45;
                    switch (this.getGameAction(n2)) {
                        case 1: {
                            fd.i[2] = true;
                            fd.var_boolean_arr_g[2] = true;
                            return;
                        }
                        case 2: {
                            fd.i[4] = true;
                            fd.var_boolean_arr_g[4] = true;
                            return;
                        }
                        default: {
                            if (n2 == -21) {
                                n2 = -6;
                            } else if (n2 == -22) {
                                n2 = -7;
                            }
                            break block46;
                        }
                        case 5: {
                            fd.i[6] = true;
                            fd.var_boolean_arr_g[6] = true;
                            return;
                        }
                        case 6: {
                            fd.i[8] = true;
                            fd.var_boolean_arr_g[8] = true;
                            return;
                        }
                        case 8: {
                            fd.i[5] = true;
                            fd.var_boolean_arr_g[5] = true;
                            return;
                        }
                    }
                }
                if (bL) {
                    l2 = System.currentTimeMillis() / 100L;
                    switch (n2) {
                        case -8: {
                            fd.i[5] = true;
                            fd.var_boolean_arr_g[5] = true;
                            return;
                        }
                        default: {
                            break;
                        }
                        case 1: {
                            fd.var_long_arr_a[0] = l2;
                            fd.i[2] = true;
                            fd.var_boolean_arr_g[2] = true;
                            return;
                        }
                        case 2: {
                            fd.var_long_arr_a[1] = l2;
                            fd.i[4] = true;
                            fd.var_boolean_arr_g[4] = true;
                            return;
                        }
                        case 5: {
                            fd.var_long_arr_a[2] = l2;
                            fd.i[6] = true;
                            fd.var_boolean_arr_g[6] = true;
                            return;
                        }
                        case 6: {
                            fd.var_long_arr_a[3] = l2;
                            fd.i[8] = true;
                            fd.var_boolean_arr_g[8] = true;
                            return;
                        }
                    }
                }
            }
            if (var_av_a != null) {
                var_av_a.void_c(n2);
            } else if (var_aF_a != null) {
                var_aF_a.void_c(n2);
            } else if (var_ds_a == null) {
                if (E.z) {
                    E.a().y(n2);
                } else {
                    var_dF_e.void_c(n2);
                }
            }
            if (bM) {
                l2 = System.currentTimeMillis() / 100L;
                switch (n2) {
                    case -39: 
                    case -2: {
                        fd.var_long_arr_a[3] = l2;
                        break;
                    }
                    case -38: 
                    case -1: {
                        fd.var_long_arr_a[0] = l2;
                        break;
                    }
                    case -4: {
                        fd.var_long_arr_a[2] = l2;
                        break;
                    }
                    case -3: {
                        fd.var_long_arr_a[1] = l2;
                    }
                }
            }
            switch (n2) {
                case -39: 
                case -2: {
                    fd.i[8] = true;
                    fd.var_boolean_arr_g[8] = true;
                    return;
                }
                case -38: 
                case -1: {
                    fd.i[2] = true;
                    fd.var_boolean_arr_g[2] = true;
                    return;
                }
                case -22: 
                case -7: {
                    fd.i[13] = true;
                    fd.var_boolean_arr_g[13] = true;
                    return;
                }
                case -21: 
                case -6: {
                    fd.i[12] = true;
                    fd.var_boolean_arr_g[12] = true;
                    return;
                }
                case -5: 
                case 10: {
                    fd.i[5] = true;
                    fd.var_boolean_arr_g[5] = true;
                    return;
                }
                case -4: {
                    fd.i[6] = true;
                    fd.var_boolean_arr_g[6] = true;
                }
                default: {
                    return;
                }
                case -3: {
                    fd.i[4] = true;
                    fd.var_boolean_arr_g[4] = true;
                    return;
                }
                case 35: {
                    fd.i[11] = true;
                    fd.var_boolean_arr_g[11] = true;
                    return;
                }
                case 42: 
            }
            fd.i[10] = true;
            fd.var_boolean_arr_g[10] = true;
        }
    }

    public static void er() {
        bJ = false;
        for (int i2 = 0; i2 < 14; ++i2) {
            fd.var_boolean_arr_g[i2] = false;
        }
    }

    public static void a(String string, be be2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.ap, be2));
        vector.addElement(ah);
        fd.a(string, vector);
    }

    public static void b(String string, int n2, g g2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.aA, n2, g2));
        fd.a(string, vector);
    }

    public static boolean b(int n2, int n3, int n4, int n5) {
        if (hX >= n2 && hX <= n2 + n4 && hY >= n3 && hY <= n3 + n5) {
            return true;
        }
        return false;
    }

    protected final void pointerPressed(int n2, int n3) {
        fA.aa(n2, n3);
        aj = true;
        bI = true;
        hZ = n2;
        eU = n3;
        hX = n2;
        hY = n3;
    }

    public final void eq() {
        if (!bR) {
            new Thread(this).start();
        }
        bR = true;
        en.a().dO();
    }

    public static void a(String string, Vector vector) {
        if (dI.aQ) {
            var_dD_a.a(string, null, vector);
            return;
        }
        var_dD_a.a(string, new G("", -1), vector);
    }

    public final void sizeChanged(int n2, int n3) {
        this.setFullScreenMode(true);
        this.eo();
    }

    public static void M(Graphics graphics) {
        graphics.drawImage(K, 0, 1, 0);
    }

    public static void y(String string) {
        var_dD_a.a(string, new G(et.df, -1), null);
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        aI.addElement(new aP(n3, n4, n2, -1, null, 0, n7, -1));
    }

    public final void keyReleased(int n2) {
        block29: {
            block28: {
                if (ht.N(n2)) {
                    return;
                }
                if (!bK) break block28;
                switch (this.getGameAction(n2)) {
                    case 1: {
                        fd.i[2] = false;
                        return;
                    }
                    case 2: {
                        fd.i[4] = false;
                        return;
                    }
                    default: {
                        if (n2 == -21) {
                            n2 = -6;
                        } else if (n2 == -22) {
                            n2 = -7;
                        }
                        break block29;
                    }
                    case 5: {
                        fd.i[6] = false;
                        return;
                    }
                    case 6: {
                        fd.i[8] = false;
                        return;
                    }
                    case 8: {
                        fd.i[5] = false;
                        return;
                    }
                }
            }
            if (bL && n2 == 27) {
                n2 = -7;
            }
        }
        switch (n2) {
            case -39: 
            case -2: {
                if (!bM && !bL) {
                    fd.i[8] = false;
                }
                fd.var_boolean_arr_h[8] = true;
                return;
            }
            case -38: 
            case -1: {
                if (!bM && !bL) {
                    fd.i[2] = false;
                }
                fd.var_boolean_arr_h[2] = true;
                return;
            }
            case -22: 
            case -7: {
                fd.i[13] = false;
                fd.var_boolean_arr_h[13] = true;
                return;
            }
            case -21: 
            case -6: {
                fd.i[12] = false;
                fd.var_boolean_arr_h[12] = true;
                return;
            }
            case -5: 
            case 10: {
                fd.i[5] = false;
                fd.var_boolean_arr_h[5] = true;
                return;
            }
            case -4: {
                if (!bM && !bL) {
                    fd.i[6] = false;
                }
                fd.var_boolean_arr_h[6] = true;
            }
            default: {
                return;
            }
            case -3: {
                if (!bM && !bL) {
                    fd.i[4] = false;
                }
                fd.var_boolean_arr_h[4] = true;
                return;
            }
            case 35: {
                fd.i[11] = false;
                fd.var_boolean_arr_h[11] = true;
                return;
            }
            case 42: 
        }
        fd.i[10] = false;
        fd.var_boolean_arr_h[10] = true;
    }

    public static int p() {
        return (int)(System.currentTimeMillis() / 1000L);
    }

    public static void a(String string, int n2, int n3, int n4, int n5, int n6) {
        aI.addElement(new aP(n2, n3, string, -1, n5, n6));
    }

    protected final void pointerDragged(int n2, int n3) {
        fA.ab(n2, n3);
        aJ.addElement(new h(n2, n3));
        hX = n2;
        hY = n3;
    }

    public static void a(int n2, int n3, int n4, int n5, Image image, int n6) {
        aI.addElement(new aP(n3, n4, n2, -1, image, n6, -1, -1));
    }

    public static void L(Graphics graphics) {
        graphics.drawImage(K, 0, 1, 0);
    }

    public static void b(String string, be be2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.aA, be2));
        fd.a(string, vector);
    }

    public static boolean k(int n2) {
        if (var_boolean_arr_g[n2]) {
            fd.var_boolean_arr_g[n2] = false;
            return true;
        }
        return false;
    }

    public static int int_q() {
        return hZ - hX;
    }

    public static void a(String string, int n2, g g2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.ap, n2, g2));
        vector.addElement(ah);
        fd.a(string, vector);
    }

    public static boolean boolean_r() {
        if (dF.D != null && var_av_a == null && var_ds_a == null && var_dF_e == dp.a()) {
            return true;
        }
        return false;
    }

    public static void w(String string) {
        var_dD_a.a(string, new G(et.aA, -1), null);
    }

    public static void et() {
        bI = false;
        for (int i2 = 0; i2 < 14; ++i2) {
            fd.var_boolean_arr_h[i2] = false;
        }
    }

    protected final void paint(Graphics graphics) {
        Object object;
        graphics.translate(0, 0);
        if (cfr_renamed_1 != 0) {
            int n2;
            if (var_dF_e != null) {
                var_dF_e.paint(graphics);
            }
            if (aG.size() > 0 && var_dF_e != ei.a && var_dF_e != r.a) {
                for (int i2 = 0; i2 < aG.size(); ++i2) {
                    ((aA)aG.elementAt(i2)).paint(graphics);
                }
            }
            if (E.z) {
                E.a().paint(graphics);
            }
            if (var_aF_a != null) {
                var_aF_a.paint(graphics);
            }
            if (var_av_a != null) {
                var_av_a.paint(graphics);
            } else if (var_ds_a != null) {
                var_ds_a.paint(graphics);
            }
            if (var_eB_b != null) {
                var_eB_b.paint(graphics);
            }
            object = graphics;
            fd.N(graphics);
            graphics.translate(-app.f.a().r, -app.f.a().s);
            for (n2 = 0; n2 < aI.size(); ++n2) {
                ((aP)aI.elementAt(n2)).q((Graphics)object);
            }
            if (var_byte_bP > 0) {
                Graphics g1074 = graphics;
                Graphics graphics2 = graphics;
                graphics2.translate(-graphics2.getTranslateX(), -graphics.getTranslateY());
                graphics.setClip(0, 0, var_int_C, aF);
                graphics.setColor(0);
                for (n2 = 0; n2 < var_int_C / 30 + 1; ++n2) {
                    g1074.drawImage(L, n2 * 30, var_byte_bP - 30, 0);
                }
                g1074.fillRect(0, (int)var_byte_bP, var_int_C, 1);
                if (aH.size() > 0) {
                    fd.N(g1074);
                    n2 = var_byte_bP / 2 - g.k / 2;
                    g1074.setClip(0, n2, var_int_C, g.k + 2);
                    er er2 = (er)aH.elementAt(0);
                    var_fc_b.a(g1074, er2.O, er2.H, n2, 0);
                    fd.N(g1074);
                }
            }
        }
        if (cfr_renamed_1 != -1) {
            fd.N(graphics);
            graphics.setColor(1);
            graphics.fillRect(0, 0, var_int_C, ic - this.ik);
            graphics.fillRect(0, ic + this.ik, var_int_C, ic - this.ik + 2 + fp);
            if (cfr_renamed_1 != 1) {
                dD.z.a(this.il, ib, ic, 0, 3, graphics);
            }
        }
        if (var_aU_a != null) {
            var_aU_a.r(graphics);
        }
        fd.N(graphics);
        if (bL) {
            object = var_java_lang_Object_a;
            synchronized (object) {
                var_java_lang_Object_a.notify();
                return;
            }
        }
    }

    public final void keyRepeated(int n2) {
        ht.O(n2);
    }

    public static boolean a(int n2, int n3, int n4, int n5) {
        if (!bI && !bJ) {
            return false;
        }
        return fd.b(n2, n3, n4, n5);
    }

    public static String a(int n2, int n3, boolean bl2) {
        String string = "";
        if (n2 > 0) {
            string = string + fd.a(n2) + (bl2 ? et.aD : et.aU);
        }
        if (n3 > 0) {
            if (n2 > 0) {
                string = string + " - ";
            }
            string = string + fd.a(n3) + et.aE;
        }
        return string;
    }

    public static void aR() {
        ah = new G(et.aq, -1);
        dr.a().o();
        if (var_dF_e != null) {
            var_dF_e.o();
        }
    }

    public static void eu() {
        var_dD_a.d(0);
        var_av_a = null;
    }

    public static void ep() {
        if (!en.a().o()) {
            int n2 = em.a().fn - 1;
            if (n2 < 0) {
                n2 = 0;
            }
            String string = "socket://" + GameMidlet.var_java_lang_String_arr_arr_arr_b[dK.a().o[4]][em.a().gW][n2] + ":" + GameMidlet.var_int_arr_arr_arr_a[dK.a().o[4]][em.a().gW][n2];
            if (bL) {
                string = dK.aT ? string + ";interface=wifi" : string + ";deviceside=true";
            }
            en.a().s(string);
            aY.a().bJ();
        }
    }

    public static int int_r() {
        return eU - hY;
    }

    public static void d(String string, int n2) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(et.ap, n2));
        vector.addElement(ah);
        fd.a(string, vector);
    }

    public static void N(Graphics graphics) {
        Graphics graphics2 = graphics;
        graphics2.translate(-graphics2.getTranslateX(), -graphics.getTranslateY());
        graphics.translate(0, 0);
        graphics.setClip(0, 0, var_int_C, id);
    }
}

