package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class eg
extends av {
    public int C;
    public int I = 0;
    public int bp;
    private static eg var_eg_a;
    private boolean bn = false;
    public int H;
    public Vector var_java_util_Vector_a;
    public int aF;
    public String W = "";
    public eg() {
        this.b = new G(et.aA, 0);
    }

    static {
    }

    @Override
    public final void void_b() {
    }

    public final void dJ() {
        if (this.var_java_util_Vector_a != null && this.var_java_util_Vector_a.size() > 0) {
            fd.var_av_a = this;
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dq_a.a(graphics, this.H, this.I, this.C, this.aF, 0);
        int n2 = this.I + dM.bj + (5 + g.f_E - g.f_l / 2);
        for (int i2 = 0; i2 < this.var_java_util_Vector_a.size(); ++i2) {
            String string = (String)this.var_java_util_Vector_a.elementAt(i2);
            if (string.substring(0, 1).equals("0")) {
                fd.var_fc_g.a(graphics, string.substring(1), this.H + this.C / 2, n2 + 3 + g.f_l / 2 - g.m / 2, 2);
            } else {
                fd.var_fc_a.a(graphics, string, this.H + 15, n2 + 3, 0);
            }
            n2 += g.f_l;
        }
        super.paint(graphics);
    }

    public static eg a() {
        if (var_eg_a == null) {
            var_eg_a = new eg();
        }
        return var_eg_a;
    }

    @Override
    public final void d(int n2) {
        switch (n2) {
            case 0: {
                fd.eu();
                var_eg_a = null;
            }
        }
    }

}

