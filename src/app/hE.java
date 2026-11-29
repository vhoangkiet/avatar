package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

public class hE {
    public static hE a;
    static {
        a = new hE();
    }

    public void ae(int n2, int n3) {
        dP.a().O(n2, n3);
    }

    public void al(String string) {
        fd.w(string);
    }

    public int an() {
        return GameMidlet.var_dc_b.aI;
    }

    public int N() {
        return GameMidlet.var_dc_b.aN;
    }

    public void bQ(int n2) {
        GameMidlet.var_dc_b.aN = (byte)n2;
    }

    public boolean aG() {
        if (!hB.b(Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).getCurrent())) {
            return true;
        }
        return false;
    }

    public i a() {
        return dp.var_i_h;
    }

    public void au(int n2, int n3) {
        aY.a().a((short)n2, n3);
    }

    public void g(int n2, boolean bl2) {
        fd fd2;
        if ((fd2 = fd.var_fd_b) != null) {
            ht.eB = true;
            try {
                if (bl2) {
                    fd2.keyPressed(n2);
                } else {
                    fd2.keyReleased(n2);
                }
                return;
            }
            finally {
                ht.eB = false;
            }
        }
    }

    public String o(int n2) {
        dQ dQ2;
        if ((dQ2 = j.dQ_a((short)n2)) == null) {
            return "";
        }
        return j.java_lang_String_a(dQ2);
    }

    public void jc() {
        fd.x(et.ac);
    }

    public void bC(int n2) {
        aY.a().a((short)n2, 1);
    }

    public void ak(String string) {
        fd.h(string);
    }

    public void bS(int n2) {
        aY.a().E(n2, 1);
    }

    public void bP(int n2) {
        dP.a().l((short)n2);
    }

    public void jd() {
        dP.a().b(GameMidlet.l.H, ((dE)GameMidlet.l).I, 2, 0);
    }

    public int y() {
        return GameMidlet.l.ag;
    }

    public void bR(int n2) {
        GameMidlet.var_dc_b.aI = (byte)n2;
    }

    public int aa(int n2) {
        dQ dQ2;
        if ((dQ2 = j.dQ_a((short)n2)) == null) {
            return -1;
        }
        return dQ2.bk;
    }

    public int aj() {
        return GameMidlet.l.var_int_arr_b[0];
    }

    public void s(int n2, int n3, int n4) {
        dP.a().j(n2, n3, n4);
    }

    public boolean V() {
        return en.a().bq;
    }
}

