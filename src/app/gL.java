package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import java.util.Vector;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public class gL {
    public static gL a;
    static {
        a = new gL();
    }

    public int ah() {
        Vector vector;
        if ((vector = GameMidlet.l.var_java_util_Vector_b) != null) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                short s2;
                Object e2 = vector.elementAt(i2);
                if (!(e2 instanceof el) || (s2 = ((el)e2).P) != 446 && s2 != 445 && s2 != 442) continue;
                return s2;
            }
        }
        return -1;
    }

    public void fk() {
        dI.a().d(1, -1);
    }

    public boolean w(int n2, int n3) {
        GameMidlet.l.i(n2, n3);
        return fd.var_dk_a.j(GameMidlet.l.H, ((dE)GameMidlet.l).I);
    }

    public boolean I() {
        return fd.var_dF_e instanceof dI;
    }

    public int X(int n2) {
        if (n2 >= 0 && n2 < fG.K.length) {
            return fG.K[n2];
        }
        return -1;
    }

    public boolean V() {
        return en.a().bq;
    }

    public int T() {
        return GameMidlet.l.var_int_arr_b[2];
    }

    public void hL() {
        aO.a().d(0, 0);
    }

    public int M() {
        return GameMidlet.l.K;
    }

    public void ff() {
        aO.a().d(2, 0);
    }

    public int K() {
        return GameMidlet.l.var_int_arr_b[0];
    }

    public void bC(int n2) {
        aY.a().a((short)n2, 1);
    }

    public boolean an() {
        return fd.var_dF_e instanceof aO;
    }

    public void hM() {
        dP.a().dC();
    }

    public void ap(int n2, int n3) {
        l.a().h(n2, n3);
    }

    public int[][] a(byte[] byArray) {
        Image image;
        if ((image = v.javax_microedition_lcdui_Image_a(byArray)) == null) {
            return null;
        }
        return gJ.a(image);
    }

    public void bB(int n2) {
        aO.a().M(n2);
    }
}

