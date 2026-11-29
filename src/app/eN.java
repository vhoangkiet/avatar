package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

final class eN
extends G {
    private final i k;
    private final er c;
    private final dT a;
    eN(String string, be be2, i i2, dT dT2, er er2) {
        super(null, null);
        this.k = i2;
        this.a = dT2;
        this.c = er2;
    }

    static {
    }

    @Override
    public final void b(Graphics graphics, int n2, int n3) {
        block10: {
            String string;
            StringBuffer stringBuffer;
            Graphics graphics2;
            fc fc2;
            block11: {
                block9: {
                    this.k.a(graphics, eb.C / 2, 37 * g.D, true);
                    if (this.a != null) {
                        this.a.d(graphics, eb.C / 2 + 15 * g.D, 37 * g.D, this.k.var_short_o);
                    }
                    n2 = 40 * g.D;
                    n3 = 15 * g.D;
                    fd.d.a(graphics, et.bB + this.k.var_java_lang_String_a, 0, n2, 0);
                    if (this.k.ag != GameMidlet.l.ag) break block9;
                    if (GameMidlet.var_dc_b.Q <= 0 && GameMidlet.var_dc_b.aP <= 0) break block10;
                    fc2 = fd.d;
                    graphics2 = graphics;
                    stringBuffer = new StringBuffer(String.valueOf(et.s[0])).append(GameMidlet.var_dc_b.Q).append(" + ").append(GameMidlet.var_dc_b.aP);
                    string = "%";
                    break block11;
                }
                if (this.k.var_short_h <= 0 && this.k.var_byte_r <= 0) break block10;
                fc2 = fd.d;
                graphics2 = graphics;
                stringBuffer = new StringBuffer(String.valueOf(et.s[0])).append(this.k.var_short_h).append(" + ");
                string = this.k.var_byte_r > 0 ? this.k.var_byte_r + "%" : "";
            }
            fc2.a(graphics2, stringBuffer.append(string).toString(), 0, n2 += n3, 0);
        }
        if (this.k.var_short_g > 0 || this.k.var_byte_s > 0) {
            fd.d.a(graphics, et.s[1] + this.k.var_short_g + " + " + (this.k.var_byte_s > 0 ? this.k.var_byte_s + "%" : ""), 0, n2 += n3, 0);
        }
        int n4 = 0;
        if (this.c.hd > 125 * g.D) {
            this.c.aK(100 * g.D);
            if (this.c.cI >= 0) {
                n4 = this.c.cI;
            }
        }
        fd.d.a(graphics, this.c.O, 0 - n4, n2 += n3, 0);
        if (dp.var_boolean_al) {
            fd.d.a(graphics, et.er + this.k.var_int_arr_b[3] + et.java_lang_String_f(), 0, n2 + n3, 0);
        }
    }

}

