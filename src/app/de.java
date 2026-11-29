package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class de
extends aF {
    private int C = 200 + fd.ii * 88;
    private String[][] var_java_lang_String_arr_arr_a;
    private int aF;
    private int H = (fd.var_int_C - this.C) / 2;
    private eu[] e;
    public static de var_de_a;
    private int I;
    private int dO;
    private String p;
    private int bO;

    static {
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        fd.var_dq_a.a(graphics, this.H, this.I, this.aF, this.C, 0, 0, dM.a().fQ, this.bO, dM.bj, 1, 1, dM.a().w, dM.a().v, this.p);
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            graphics.setClip(this.H + 4 * g.D, this.I, this.C - 8 * g.D, this.aF);
            int n2 = this.e[i2].var_int_H - fd.var_fc_a.a(this.var_java_lang_String_arr_arr_a[i2][0]) - 5;
            if (n2 > this.H + 4 * g.D + 5) {
                n2 = this.H + 4 * g.D + 5;
            }
            int n3 = 2;
            if (this.var_java_lang_String_arr_arr_a[i2][1].equals("")) {
                n3 = 1;
            }
            for (int i3 = 0; i3 < n3; ++i3) {
                fd.var_fc_a.a(graphics, this.var_java_lang_String_arr_arr_a[i2][i3], n2, this.e[i2].I + this.e[i2].hg / 2 - g.f_l * n3 / 2 + g.f_l * i3, 0);
            }
            this.e[i2].G(graphics);
        }
        super.paint(graphics);
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                fd.var_aF_a = null;
                return;
            }
        }
        fd.var_dF_e.d(n2, n3);
    }

    @Override
    public final void p() {
        int n2;
        for (n2 = 0; n2 < this.e.length; ++n2) {
            this.e[n2].dV();
        }
        n2 = 0;
        if (fd.k(2)) {
            this.dO -= 1;
            if (this.dO < 0) {
                this.dO = this.e.length - 1;
            }
            n2 = 1;
        } else if (fd.k(8)) {
            this.dO += 1;
            if (this.dO > this.e.length - 1) {
                this.dO = 0;
            }
            n2 = 1;
        }
        if (n2 != 0) {
            this.bn();
        }
        super.p();
    }

    @Override
    public final void void_c(int n2) {
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            if (!this.e[i2].p()) continue;
            this.e[i2].i(n2);
        }
        super.void_c(n2);
    }

    public static de a() {
        if (var_de_a == null) {
            var_de_a = new de();
            return var_de_a;
        }
        return var_de_a;
    }

    public final void a(eu[] euArray, String string, String[][] stringArray, G g2) {
        ((g)this).a = new G(et.ae, 0);
        this.b = g2;
        this.p = string;
        this.e = euArray;
        this.var_java_lang_String_arr_arr_a = stringArray;
        this.aF = dF.fp + g.f_E + g.f_l + (euArray[0].hg << 1) * euArray.length + fd.ii * 12;
        this.I = (fd.aF - fd.fp - this.aF) / 2;
        for (int i2 = 0; i2 < euArray.length; ++i2) {
            euArray[i2].hf = this.C - 50 * (fd.ii + 1) - fd.var_fc_a.a(stringArray[0][0]);
            euArray[i2].var_int_H = this.H + this.C - euArray[i2].hf - 10 * (fd.ii + 1);
            euArray[i2].I = this.I + dM.bj + g.f_E + g.f_l + (euArray[0].hg * i2 << 1);
        }
        this.bO = fd.var_fc_a.a(string) + 20 * g.D;
        if (this.bO < 50 + 20 * g.D) {
            this.bO = 50 + 20 * g.D;
        }
        this.bn();
    }

    private void bn() {
        for (int i2 = 0; i2 < this.e.length; ++i2) {
            this.e[i2].g(false);
        }
        this.e[this.dO].g(true);
        this.c = this.e[this.dO].a();
    }

}

