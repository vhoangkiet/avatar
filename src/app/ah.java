package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

final class ah
extends G {
    private dQ var_dQ_a;
    private int aF;
    private short Q;
    private int bC;
    private dp var_dp_a;
    public ah(dp dp2, String string, ci ci2, dQ dQ2, short s2, int n2, int n3, int n4) {
        super(string, ci2);
        this.var_dp_a = dp2;
        this.var_dQ_a = dQ2;
        this.Q = s2;
        this.aF = n2;
        this.bC = n3;
    }

    static {
    }

    @Override
    public final void b() {
        if (eb.bf && this.aF == eb.dO) {
            dQ dQ2 = this.var_dQ_a;
            if (this.var_dQ_a.aH == -1) {
                dQ2 = j.dQ_a(this.Q);
            }
            if (dQ2.aH != -1) {
                dp.a(dQ2);
                eb.dG();
                eb.q(dQ2.var_java_lang_String_a);
                if (this.bC == -1) {
                    eb.q(app.fd.a(dQ2.var_int_arr_a[0], dQ2.var_int_arr_a[1], false));
                }
                if (dQ2.G == -1) {
                    eb.q(et.s[0] + ((a)dQ2).var_byte_a);
                }
                eb.q(et.bp + GameMidlet.l.var_java_lang_String_c);
                if (dp.var_boolean_al) {
                    eb.q(et.er + GameMidlet.l.var_int_arr_b[3] + " " + et.java_lang_String_e());
                }
            }
        }
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        dQ dQ2 = this.var_dQ_a;
        if (this.var_dQ_a.aH == -1) {
            dQ2 = j.dQ_a(this.Q);
        }
        if (dQ2.aH != -1) {
            dQ2.c(graphics, n2 + eb.aF / 2, n3 + eb.aF / 2, 3);
        }
    }

}

