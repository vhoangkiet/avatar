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

public final class aP {
    private String s = "";
    private boolean ai = false;
    private int cV;
    private short aj;
    private int H;
    private int cU;
    private short ak;
    private byte aC = (byte)-1;
    private Image b;
    private byte aq;
    private int I;
    public aP(int n2, int n3, int n4, int n5, Image image, int n6, int n7, int n8) {
        this.aj = (short)-1;
        this.ak = (short)-1;
        this.cV = n6;
        this.aq = (byte)n5;
        this.H = n2;
        this.I = n3;
        if (n4 > 0) {
            this.s = "+";
        }
        this.s = this.s + n4;
        if (n4 == 0) {
            this.s = "";
        }
        this.b = image;
        this.ai = false;
        this.aC = (byte)-1;
        this.aj = (short)n7;
        this.ak = (short)n8;
    }

    public aP(int n2, int n3, String string, int n4, int n5, int n6) {
        this.aj = (short)-1;
        this.ak = (short)-1;
        this.cV = n6;
        this.aq = (byte)n4;
        this.H = n2;
        this.I = n3;
        this.s = string;
        this.cU = 0;
        this.ai = true;
        this.aC = (byte)n5;
        this.aj = (short)-1;
        this.ak = (short)-1;
    }

    static {
    }

    public final void q(Graphics graphics) {
        if (fd.var_dF_e == ee.var_ee_a) {
            fd.N(graphics);
        }
        if (this.cV <= 0) {
            int n2 = g.D;
            if (fd.var_dF_e == app.s.var_s_a && (app.s.var_boolean_u || app.s.var_boolean_v) || fd.var_dF_e == ee.var_ee_a) {
                n2 = 1;
            }
            fc fc2 = fd.var_fc_e;
            if (this.ai) {
                fc2 = this.aC == 0 ? fd.f : fd.var_fc_b;
            }
            fc2.a(graphics, this.s, this.H * n2, this.I * n2, 2);
            if (this.b == null) {
                if (this.aj != -1) {
                    aG.b(graphics, this.aj, this.H * n2, (this.I - 5) * n2, 33);
                    return;
                }
                if (this.ak != -1) {
                    j.b(graphics, this.ak, this.H * n2, (this.I - 5) * n2, 33);
                    return;
                }
            } else if (!this.ai) {
                graphics.drawImage(this.b, this.H * n2, this.I * n2, 33);
            }
        }
    }

    public final void bE() {
        if (this.cV > 0) {
            this.cV -= 1;
            return;
        }
        this.cU += 1;
        if (this.cU > 40) {
            this.b = null;
            fd.aI.removeElement(this);
        }
        if (this.cU < 3) {
            this.I += -2 * this.aq;
            return;
        }
        this.I += this.aq;
    }

}

