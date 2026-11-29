package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public class G {
    public be var_be_a;
    public g var_g_a;
    public String k;
    public short N = (short)-1;
    public byte ag;
    public G(String string, be be2) {
        this.k = string;
        this.var_be_a = be2;
    }

    public G(String string, int n2) {
        this.k = string;
        this.ag = (byte)n2;
    }

    public G(String string, int n2, g g2) {
        this.k = string;
        this.ag = (byte)n2;
        this.var_g_a = g2;
    }

    public G(String string, int n2, int n3) {
        this.k = string;
        this.ag = (byte)n2;
        this.N = (byte)n3;
    }

    static {
    }

    public final void aT() {
        if (this.var_be_a != null) {
            this.var_be_a.aT();
            return;
        }
        if (this.var_g_a != null) {
            this.var_g_a.d(this.ag);
            return;
        }
        if (E.z) {
            E.a().d(this.ag, this.N);
            return;
        }
        fd.var_dF_e.d(this.ag, this.N);
    }

    public void b(Graphics graphics, int n2, int n3) {
        fd.var_fc_b.a(graphics, this.k, n2, n3, 2);
    }

    public void b() {
    }
}

