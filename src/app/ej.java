package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class ej {
    private boolean bo = false;
    private int gS;
    private static ej a;
    private int cI;
    private int gU;
    private int gV;
    private int gT;
    private int aF;
    static {
    }

    public final void S(int n2, int n3) {
        this.gV = n2;
        this.aF = n3;
        if (!this.bo && (v.h(n3 - n2) > 5 || fd.var_w_a.aV != 0 || fd.var_w_a.C)) {
            n3 = this.gT * 100 / 100;
            n2 = n2 * 100 / n3;
            n3 = this.gS * 100 / 100;
            this.gU = n2 * n3;
        }
    }

    public final void d(Graphics graphics, int n2, int n3) {
        if (!this.bo && (v.h(this.aF - this.gV) > 5 || fd.var_w_a.aV != 0 || fd.var_w_a.C)) {
            graphics.setColor(6201499);
            graphics.setClip(n2 - 1, -1, 6, this.gS + 2);
            graphics.fillRect(n2, 0 + this.gU / 100, 4, this.cI);
        }
    }

    public static ej a() {
        if (a == null) {
            a = new ej();
            return a;
        }
        return a;
    }

    public final void R(int n2, int n3) {
        if (n2 < n3) {
            this.bo = true;
            return;
        }
        this.bo = false;
        this.gT = n2;
        this.gS = n3;
        int n4 = n3;
        this.cI = n4 * n4 / n2;
        if (this.cI <= 0) {
            this.cI = 1;
        }
    }

}

