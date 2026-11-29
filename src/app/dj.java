package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dj
extends dF {
    private String a;
    private G q;
    public static Vector W;
    public static Hashtable f_g;
    private boolean aq;
    public static String var_java_lang_String_E;
    private int dO = 0;
    public static byte var_byte_aS;
    public int var_int_aS;
    public dF b;
    private boolean ap = false;
    public static Vector V;
    private G var_G_E;
    private int dQ;
    public static boolean ao;
    private static dj c;
    private int dP;

    public dj() {
        this.aq = false;
        this.dQ = -20;
        this.dP = 40 * g.D;
    }

    static {
        V = new Vector();
        var_byte_aS = (byte)0;
        ao = false;
        var_java_lang_String_E = "friendlist";
        f_g = new Hashtable();
    }

    @Override
    public final void p() {
        if (dI.aQ && fd.ii != 0) {
            return;
        }
        super.p();
    }

    @Override
    public final void S() {
        this.var_int_aS = 0;
        ((g)this).c = this.var_G_E = new G(et.ae, 1);
        this.b = null;
        if (fd.var_dF_e != dm.a() && fd.var_dF_e != eb.a() && fd.var_dF_e != dj.a()) {
            this.b = fd.var_dF_e;
        }
        this.cg();
        super.S();
        if (fd.ii > 0) {
            this.aq = true;
        }
    }

    @Override
    public final void void_b() {
        if (this.b != null) {
            this.b.void_b();
        }
        ej.a().S(w.aO, w.aP);
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 50: {
                A.a().aK();
            }
        }
    }

    private void a(int n2, Vector vector, dF dF2) {
        if (fd.var_dF_e != dj.a()) {
            this.b = dF2;
        }
        switch (this.dO) {
            case 0: {
                ao = true;
                W = vector;
                if (var_byte_aS == 1) {
                    dp.a();
                    dp.h(dp.var_i_h);
                } else if (var_byte_aS == 2) {
                    ao = false;
                    fd.ev();
                    l.a().n(1);
                } else if (fd.var_dF_e != this) {
                    this.S();
                }
                var_byte_aS = (byte)0;
            }
        }
        V = null;
        V = vector;
        if (this.dO != 5) {
            for (n2 = 0; n2 < V.size(); ++n2) {
                i i2 = (i)V.elementAt(n2);
                i2.w();
                i2.v();
            }
        }
        this.var_int_aS = 0;
        ((g)this).c = this.var_G_E;
        this.cf();
    }

    public final void ch() {
        this.q = new G(et.aP, 3);
        if (fd.ii == 0) {
            ((g)this).b = this.q;
        }
    }

    static boolean a(dj dj2) {
        return dj2.ap;
    }

    @Override
    public final void a(int n2, boolean bl2) {
        if (bl2 && n2 == this.var_int_aS) {
            dj dj2 = this;
            dj2.b(dj2.q);
        }
        this.dQ = -20;
        if (n2 >= 0 && n2 < V.size()) {
            this.var_int_aS = n2;
        }
    }

    public final void cg() {
        if (fd.ii == 0) {
            dM.a().a(this.a, fd.var_int_C - 20, fd.id - fd.fp - 20, 1);
        } else {
            dM.a().a(this.a, fd.var_int_C - 20 * g.D, fd.aF - fd.var_byte_bP - fd.fp - 10 + (dI.aQ ? 7 * g.D : 0), 1);
        }
        dM.a().I = 10 + fd.var_byte_bP;
        if (V != null) {
            this.cf();
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        int n2;
        graphics.setClip(0, 0, fd.var_int_C, fd.aF);
        if (this.b != null) {
            this.b.b(graphics);
        } else {
            dp.a().b(graphics);
        }
        dM.a().E(graphics);
        graphics.translate(0, dM.a().I + dM.bj + g.f_E);
        graphics.setClip(0, 0, fd.var_int_C, fd.aF);
        int n3 = w.aO / this.dP;
        if (n3 < 0) {
            n3 = 0;
        }
        if ((n2 = n3 + (fd.aF - 40) / this.dP + 1) > V.size()) {
            n2 = V.size();
        }
        if (this.dO == 5) {
            int n4 = n2;
            Graphics graphics2 = graphics;
            dj dj2 = this;
            int n5 = 0 + this.dP * n3;
            for (int i2 = n3; i2 < n4; ++i2) {
                graphics2.setClip(10 * g.D + 4 + g.D, 0, dM.a().C - 8 - (g.D << 1), dM.a().aF - 5 - (dM.bj + 2 * g.f_E));
                graphics2.translate(0, -w.aO);
                er er2 = (er)V.elementAt(i2);
                int n6 = 0;
                if (!dj2.aq && i2 == dj2.var_int_aS) {
                    fd.var_dq_a.g(graphics2, 10 * g.D + 3 + 2 * g.D, n5 + 2, fd.var_int_C - 20 * g.D - 6 - 4 * g.D, dj2.dP - 4);
                    if (er2.hd > dM.a().C - 40) {
                        dj2.dQ += 2;
                        if (dj2.dQ > er2.hd - (dM.a().C - 40)) {
                            dj2.dQ = -20;
                        }
                    }
                    n6 = dj2.dQ;
                    if (dj2.dQ < 0) {
                        n6 = 0;
                    }
                }
                int n7 = j.b((short)((short)er2.cI)).av + 4;
                j.b(graphics2, er2.cI, 10 * g.D + 10 + n7 / 2, n5 + dj2.dP / 2 - 12 * g.D + g.f_l / 2, 3);
                fd.var_fc_a.a(graphics2, er2.O, 10 * g.D + 10 + n7, n5 + dj2.dP / 2 - 12 * g.D, 0);
                fd.d.a(graphics2, er2.aa, 10 * g.D + 10 - n6, n5 + dj2.dP / 2 + 3 * g.D, 0);
                n5 += dj2.dP;
                graphics2.translate(0, w.aO);
            }
        } else if (this.dO == 6 || this.dO == 0) {
            int n8 = n2;
            Graphics graphics3 = graphics;
            dj dj3 = this;
            int n9 = 0;
            int n10 = 0 + this.dP * n3;
            for (int i3 = n3; i3 < n8; ++i3) {
                int n11;
                int n12;
                int n13;
                graphics3.setClip(10 * g.D + 4, 0, dM.a().C - 8, dM.a().aF - 5 - (dM.bj + 2 * g.f_E));
                graphics3.translate(0, -w.aO);
                i i4 = (i)V.elementAt(i3);
                int n14 = 0;
                if (!dj3.aq && i3 == dj3.var_int_aS) {
                    fd.var_dq_a.g(graphics3, 10 * g.D + 3 + 2 * g.D, n10 + 2, fd.var_int_C - 20 * g.D - 6 - 4 * g.D, dj3.dP - 4);
                    n12 = n13 = fd.d.a(i4.var_java_lang_String_e);
                    n11 = g.D - 1;
                    if (n12 > dM.a().C - (57 + n11 * 30)) {
                        dj3.dQ += 2;
                        int n15 = g.D - 1;
                        if (dj3.dQ > n13 - (dM.a().C - (57 + n15 * 30))) {
                            dj3.dQ = -20;
                        }
                    }
                    n14 = dj3.dQ;
                    if (dj3.dQ < 0) {
                        n14 = 0;
                    }
                }
                i4.a(graphics3, 10 * g.D + 25 + (g.D - 1) * 20, n10 + dj3.dP - 5 * g.D, false);
                n13 = 0;
                if (i4.var_short_p != -1) {
                    n13 = 6 * g.D;
                    j.b(graphics3, i4.var_short_p, 60 + (g.D - 1) * 30 + n13, n10 + dj3.dP / 2 - 12 * g.D + g.f_l / 2, 3);
                }
                n12 = 60 + (g.D - 1) * 30;
                n11 = g.D - 1;
                graphics3.setClip(n12, w.aO, dM.a().C - (47 + n11 * 30), dM.a().aF - 5 - (dM.bj + 2 * g.f_E));
                fd.var_fc_a.a(graphics3, i4.var_java_lang_String_a, 60 + (n13 << 1) + (g.D - 1) * 30, n10 + dj3.dP / 2 - 12 * g.D, 0);
                if (i4.var_short_s != -1) {
                    j.b(graphics3, i4.var_short_s, 60 + 6 * g.D + (n13 << 1) + (g.D - 1) * 30 + fd.var_fc_a.a(i4.var_java_lang_String_a), n10 + dj3.dP / 2 - 12 * g.D + g.f_l / 2, 3);
                }
                if (i4.var_short_t != -1) {
                    n9 = 12 * g.D;
                    j.b(graphics3, i4.var_short_t, 60 - n14 + (g.D - 1) * 30 + 6 * g.D, n10 + dj3.dP / 2 + 3 * g.D + g.f_j / 2, 3);
                }
                fd.d.a(graphics3, i4.var_java_lang_String_e, 60 - n14 + (g.D - 1) * 30 + n9, n10 + dj3.dP / 2 + 3 * g.D, 0);
                n10 += dj3.dP;
                graphics3.translate(0, w.aO);
            }
        }
        ej.a().d(graphics, fd.var_int_C - 10 * g.D - 9 - g.D, 0);
        fd.N(graphics);
        if (dI.aQ) {
            dI.c(graphics, ((g)this).a, ((g)this).b, ((g)this).c);
            return;
        }
        super.paint(graphics);
    }

    public final boolean a(String string) {
        byte[] byArray = (byte[])f_g.get(string);
        fd.eu();
        if (byArray == null) {
            return false;
        }
        this.a(byArray, string);
        return true;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.var_int_aS < 0 || this.var_int_aS >= V.size()) break;
                i i2 = (i)V.elementAt(this.var_int_aS);
                dw.a().g(i2.ag, i2.var_java_lang_String_a);
                dw.a().a(this.b);
                return;
            }
            case 1: {
                ((g)this).b = null;
                ((g)this).c = null;
                ((g)this).a = null;
                V = null;
                fd.var_w_a.var_boolean_z = false;
                if (this.b != null) {
                    this.b.S();
                    return;
                }
                dp.a().S();
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                i i3 = (i)V.elementAt(dj.a().var_int_aS);
                l.a().m(i3.ag);
                fd.ev();
                return;
            }
            case 4: {
                fd.ev();
                aJ.aJ_a().c(((i)dj.W.elementAt((int)this.var_int_aS)).ag, true);
            }
        }
    }

    public static i b(int n2) {
        int n3 = W.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            i i3 = (i)W.elementAt(i2);
            if (i3.ag != n2) continue;
            return i3;
        }
        return null;
    }

    @Override
    public final void b(boolean bl2) {
        this.aq = bl2;
    }

    public final void a(byte[] byArray, String string) {
        String[] stringArray = null;
        byte[] byArray2 = null;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            byte by2;
            int n2;
            dE dE2;
            String string2 = dataInputStream.readUTF();
            int n3 = dataInputStream.readInt();
            int n4 = dataInputStream.readByte();
            byte by3 = dataInputStream.readByte();
            short s2 = dataInputStream.readShort();
            Vector<dE> vector = new Vector<dE>();
            if (n4 == 0) {
                this.dO = 5;
                for (n4 = 0; n4 < s2; ++n4) {
                    dE2 = new er();
                    ((er)dE2).cI = dataInputStream.readShort();
                    ((er)dE2).O = dataInputStream.readUTF();
                    ((er)dE2).aa = dataInputStream.readUTF();
                    ((er)dE2).hd = fd.d.a(((er)dE2).aa);
                    vector.addElement(dE2);
                }
            } else {
                this.dO = 6;
                for (n4 = 0; n4 < s2; ++n4) {
                    dE2 = new i();
                    ((n)new i()).N = (byte)0;
                    n2 = dataInputStream.readByte();
                    ((i)dE2).var_java_util_Vector_b = new Vector();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        ((i)dE2).a(new el(dataInputStream.readShort()));
                    }
                    ((n)dE2).ag = dataInputStream.readInt();
                    ((i)dE2).var_short_p = dataInputStream.readShort();
                    if (string.equals(var_java_lang_String_E)) {
                        ((i)dE2).var_short_s = dataInputStream.readShort();
                        ((i)dE2).var_short_t = dataInputStream.readShort();
                    }
                    ((n)dE2).var_java_lang_String_a = dataInputStream.readUTF();
                    ((i)dE2).var_java_lang_String_e = dataInputStream.readUTF();
                    vector.addElement(dE2);
                }
            }
            if ((by2 = dataInputStream.readByte()) > 0) {
                stringArray = new String[by2];
                byArray2 = new byte[by2];
                for (n2 = 0; n2 < by2; ++n2) {
                    byArray2[n2] = dataInputStream.readByte();
                    stringArray[n2] = dataInputStream.readUTF();
                }
            }
            if (string.equals(var_java_lang_String_E)) {
                this.dO = 0;
            }
            dj.a().a(this.dO, vector, fd.var_dF_e);
            this.a = string2;
            this.cg();
            if (fd.var_dF_e != this) {
                this.S();
            }
            ((g)this).a = null;
            if (by2 > 0) {
                ((g)this).a = new G(et.ad, new bY(this, string, stringArray, n3, by3, byArray2));
            }
            if (!this.ap) {
                if (string.equals(var_java_lang_String_E)) {
                    this.q = new G(et.aM, 0);
                    if (fd.ii == 0) {
                        ((g)this).b = this.q;
                    }
                } else if (!this.ap) {
                    this.q = new G(et.aP, new cl(this, n3, by3));
                    if (fd.ii == 0) {
                        ((g)this).b = this.q;
                    }
                }
            }
            this.ap = false;
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    public static void ci() {
        f_g.remove(var_java_lang_String_E);
        W = null;
    }

    public static dj a() {
        if (c == null) {
            c = new dj();
        }
        return c;
    }

    public final void c(boolean bl2) {
        this.dO = 0;
        if (W == null) {
            fd.ev();
            A.a().aK();
        } else {
            this.b = fd.var_dF_e;
            this.a(var_java_lang_String_E);
            if (fd.var_dF_e != this) {
                this.S();
            }
        }
        if (bl2) {
            this.ap = true;
            this.q = new G(et.aP, 4);
            if (fd.ii == 0) {
                ((g)this).b = this.q;
            }
        }
    }

    public final void cf() {
        fd.var_w_a.a(20, dM.a().I + dM.bj + g.f_E, fd.var_int_C - 40, this.dP, fd.var_int_C - 40, V.size() * this.dP, fd.var_int_C - 40, dM.a().aF - 5 - (dM.bj + 2 * g.f_E), V.size());
        if (V.size() > 0) {
            ej.a().R(V.size() * this.dP, dM.a().aF - 5 - (dM.bj + 2 * g.f_E));
        }
    }
}

