package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class dl
extends dF {
    private String var_java_lang_String_I;
    public static boolean aw;
    private boolean ax;
    public boolean at;
    public int eo;
    public int el;
    G h;
    private byte aV;
    public int et;
    public int ep;
    public eu d;
    private boolean as;
    public int eq;
    private String F;
    G J;
    public static int cO;
    private G var_G_G;
    public long p = 0L;
    public eu f;
    public int en;
    public eu c = new eu();
    private G var_G_I;
    private int bP;
    private int ej;
    private String var_java_lang_String_H;
    public static boolean au;
    public static String var_java_lang_String_G;
    G var_G_H;
    private String[] m;
    public static boolean av;
    public static dl b;
    public int ek;
    public int es;
    public eu e;
    public int em;
    private int dO;
    public int er;

    public dl() {
        this.d = new eu();
        this.e = new eu();
        this.f = new eu();
        this.as = true;
        this.at = false;
        this.F = "19006610";
        String[] stringArray = new String[3];
        stringArray[0] = "Ch\u01a1i m\u1edbi";
        stringArray[1] = "Ch\u01a1i ti\u1ebfp";
        stringArray[2] = "\u0110\u1ed5i t\u00e0i kho\u1ea3n";
        this.m = stringArray;
        this.var_java_lang_String_H = "";
        this.var_java_lang_String_I = "";
        this.cr();
        this.c.g(true);
        this.c.aQ(0);
        this.d.aQ(2);
        this.e.aQ(2);
        this.f.aQ(0);
        this.f.ff = "T\u00f9y ch\u1ecdn";
        this.dO = 0;
        if (v.java_lang_String_a(v.j) == null) {
            j.G();
        }
    }

    static {
        cO = 0;
        au = false;
    }

    @Override
    public final void void_c(int n2) {
        if (this.c.p()) {
            this.c.i(n2);
        } else if (this.d.p()) {
            this.d.i(n2);
        } else if (this.e.p()) {
            this.e.i(n2);
        } else if (this.f.p()) {
            this.f.i(n2);
        }
        super.void_c(n2);
    }

    @Override
    public final void void_b() {
        if (!av && this == fd.var_dF_e && fd.var_ds_a == null && !av) {
            this.c.dV();
            this.d.dV();
            if (this.at) {
                this.e.dV();
                this.f.dV();
            }
            if (this.c.p()) {
                ((g)this).c = this.c.a();
            } else if (this.d.p()) {
                ((g)this).c = this.d.a();
            } else if (this.e.p()) {
                ((g)this).c = this.e.a();
            }
        } else {
            ((g)this).c = null;
        }
        if (this.ej != this.bP) {
            this.bP += this.ej - this.bP >> 1;
        }
        if (this.at) {
            ((g)this).b = this.var_G_I;
        } else if (this.dO == 2) {
            ((g)this).c = this.var_G_G;
        }
        fd.var_dk_a.ck();
    }

    @Override
    public final void o() {
        this.h = new G(app.et.ad, 0);
        this.var_G_I = new G(app.et.eg, 3);
        this.var_G_H = new G(app.et.aP, 1);
        this.var_G_G = new G(app.et.cx, 2);
        this.J = new G(app.et.aP, 104);
        this.a = this.h;
    }

    @Override
    public final void void_c(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.at = true;
                fd.var_dq_a.a(this);
                return;
            }
            case 1: {
                this.at = false;
                fd.var_dq_a.a(this);
                return;
            }
            case 2: {
                fd.d(app.et.aQ, 54);
                return;
            }
            case 3: {
                fd.b(app.et.eh, 55, null);
                return;
            }
            case 4: {
                fd.var_dd_a.c(app.et.cz, 100, 3);
                return;
            }
            case 5: {
                dK.a().S();
                return;
            }
            case 8: {
                if (!app.en.a().bq) {
                    fd.x(app.et.aN);
                    fd.ep();
                } else {
                    fd.ev();
                }
                aY.a().b((byte)5, null);
                return;
            }
            case 9: {
                fd.w(app.et.cB + app.et.cA);
                j.D();
            }
        }
    }

    public final void cx() {
        System.out.println("saveLogin");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF("2.5.8");
            dataOutputStream.writeByte(this.fn);
            dataOutputStream.writeUTF(this.F);
            dataOutputStream.writeUTF(this.var_java_lang_String_H);
            dataOutputStream.writeUTF(this.var_java_lang_String_I);
            if (this.as) {
                dataOutputStream.writeUTF(dl.a().c.g());
                dataOutputStream.writeUTF(dl.a().d.g());
            }
            dataOutputStream.writeInt(cO);
            dataOutputStream.writeBoolean(au);
            dataOutputStream.writeBoolean(aw);
            v.a("avlogin", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void f(String string, String string2) {
        System.out.println("onLoginNewGame: " + string + "   " + string2);
        this.var_java_lang_String_H = string;
        this.var_java_lang_String_I = string2;
        this.c.t("");
        this.d.t("");
        aw = true;
        av = false;
        this.cz();
    }

    public final void cr() {
        this.ej = fd.aF > 200 ? fd.ic - 80 : fd.ic - 65;
        this.bP = -50;
        this.eq = fd.var_int_C - 30;
        if (this.eq < 70) {
            this.eq = 70;
        }
        if (this.eq > 99) {
            this.eq = 99;
        }
        this.er = (fd.var_int_C - this.eq >> 1) + 29;
        if (fd.var_int_C <= 128) {
            this.eq = 80;
            this.er = (fd.var_int_C - this.eq >> 1) + 20;
        }
        this.er -= (g.D - 1) * 40;
        fd.var_dq_a.a(this);
        this.bP = this.ej = this.el / 2;
        app.f.a().var_n_a = GameMidlet.l;
        app.f.a().m();
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                fI.fB();
                return;
            }
            case 1: {
                av = true;
                this.a = this.h;
                ((g)this).b = this.J;
                this.aV = (byte)0;
                String[] stringArray = new String[3];
                stringArray[0] = "Ch\u01a1i ti\u1ebfp" + (!this.c.g().equals("") ? ", " + this.c.g() : "");
                stringArray[1] = "Ch\u01a1i m\u1edbi";
                stringArray[2] = "\u0110\u1ed5i t\u00e0i kho\u1ea3n";
                this.m = stringArray;
                return;
            }
            case 2: {
                this.cs();
                return;
            }
            case 3: {
                if (this.c.g().equals("")) {
                    fd.w(app.et.u[0]);
                    return;
                }
                if (this.d.g().equals("")) {
                    fd.w(app.et.u[1]);
                    return;
                }
                if (this.e.g().equals("")) {
                    fd.w(app.et.u[2]);
                    return;
                }
                if (!this.d.g().equals(this.e.g())) {
                    fd.w(app.et.u[3]);
                    return;
                }
                fd.eu();
                this.p = System.currentTimeMillis();
                if (this.f.g().equals("")) {
                    dl.cu();
                    return;
                }
                fd.d("B\u1ea1n n\u00ean \u0111i\u1ec1n ch\u00ednh x\u00e1c s\u1ed1 di \u0111\u1ed9ng ho\u1eb7c email. Khi qu\u00ean m\u1eadt kh\u1ea9u, b\u1ea1n s\u1ebd d\u00f9ng n\u00f3 \u0111\u1ec3 l\u1ea5y l\u1ea1i. B\u1ea1n c\u00f3 ch\u1eafc ch\u1eafn \u0111\u00e3 \u0111i\u1ec1n s\u1ed1 di \u0111\u1ed9ng / email \u0111\u00fang ch\u01b0a?", 102);
                return;
            }
            case 50: {
                fd.w(app.et.cC);
                return;
            }
            case 51: {
                this.ct();
                return;
            }
            case 52: {
                return;
            }
            case 54: {
                GameMidlet.ew();
                return;
            }
            case 55: {
                au = false;
                this.cx();
                j.b("avatarSV");
                GameMidlet.ew();
                return;
            }
            case 100: {
                String string = fd.var_dd_a.java_lang_String_b();
                if (string.equals("")) {
                    return;
                }
                new bI(this, string).aT();
                return;
            }
            case 101: {
                this.ct();
                return;
            }
            case 102: {
                dl.cu();
                return;
            }
            case 103: {
                return;
            }
            case 104: {
                this.cv();
            }
        }
    }

    public final void cz() {
        fd.ep();
        aY.a().V(dl.a().F.hashCode());
        System.out.println("login: " + av + "    " + this.aV);
        if (!(av && (this.aV == 0 && this.m.length == 2 || this.aV == 1 && this.m.length == 3))) {
            if (this.c.g().equals("")) {
                aY.a().a(this.var_java_lang_String_H, this.var_java_lang_String_I, "2.5.8");
                aw = true;
                return;
            }
            aw = false;
            this.var_java_lang_String_H = "";
            this.var_java_lang_String_I = "";
            aY.a().a(this.c.g().toLowerCase(), this.d.g(), "2.5.8");
            return;
        }
        aY aY2 = aY.a();
        System.out.println("doLoginNewGame");
        aY2.o((byte)-12);
        aY2.cd();
    }

    public final void cy() {
        DataInputStream dataInputStream;
        if ((dataInputStream = j.a("avlogin")) != null) {
            String string = "";
            try {
                string = dataInputStream.readUTF();
                this.fn = dataInputStream.readByte();
                this.F = dataInputStream.readUTF();
                this.var_java_lang_String_H = dataInputStream.readUTF();
                this.var_java_lang_String_I = dataInputStream.readUTF();
                if (this.as) {
                    this.c.t(dataInputStream.readUTF());
                    this.d.t(dataInputStream.readUTF());
                }
                cO = dataInputStream.readInt();
                au = dataInputStream.readBoolean();
                aw = dataInputStream.readBoolean();
                dataInputStream.close();
            }
            catch (Exception exception) {
                j.b("avlogin");
            }
            if (!au) {
                j.b("avatarSV");
            }
            if (!"2.5.8".equals(string)) {
                j.D();
            }
        }
    }

    private void cw() {
        bq bq2 = new bq(this);
        if (!this.var_java_lang_String_H.equals("") && this.c.g().equals("")) {
            fd.a("T\u00e0i kho\u1ea3n c\u1ee7a b\u1ea1n ch\u01b0a \u0111\u01b0\u1ee3c \u0111\u0103ng k\u00ed li\u00ean k\u1ebft v\u1edbi m\u1ed9t t\u00e0i kho\u1ea3n Team. B\u1ea1n s\u1ebd m\u1ea5t t\u00e0i kho\u1ea3n \u0111ang ch\u01a1i n\u1ebfu ti\u1ebfp t\u1ee5c. B\u1ea1n c\u00f3 mu\u1ed1n ti\u1ebfp t\u1ee5c ?", bq2);
            return;
        }
        bq2.aT();
    }

    private static void cu() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(app.et.af, 51));
        vector.addElement(new G(app.et.cE, 52));
        fd.a(app.et.cF, vector);
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        super.paint(graphics);
        fd.L(graphics);
    }

    public final void n(String string) {
        this.F = string;
    }

    @Override
    public final void i() {
        fd.d(app.et.aQ, 54);
    }

    @Override
    public final void b(Graphics graphics) {
        Object object;
        fd.var_dk_a.w(graphics);
        fd.var_dk_a.y(graphics);
        fd.N(graphics);
        if (av) {
            object = graphics;
            dl dl2 = this;
            fd.var_dq_a.a(graphics, this.ek, this.el, this.em, this.en, 0);
            graphics.translate(this.ek, this.el + this.et);
            if (this.aV != -1) {
                fd.var_dq_a.g(graphics, 5 * g.D, this.aV * this.es, this.em - 10 * g.D, this.es);
            }
            for (int i2 = 0; i2 < dl2.m.length; ++i2) {
                fd.var_fc_a.a((Graphics)object, dl2.m[i2], dl2.em / 2, i2 * dl2.es + dl2.es / 2 - fd.var_fc_a.f() / 2, 2);
            }
        } else if (fd.var_av_a == null && this == fd.var_dF_e) {
            fd.var_dq_a.a(graphics, this.ek, this.el, this.em, this.en, 0);
            graphics.setClip(this.ek + 4, this.el + 4, this.em - 8, this.en - 8);
            if (!this.F.equals("") && dK.a().o[4] == 0) {
                fd.var_dq_a.a(graphics, "Hotline: " + this.F, this.ek + this.em - 8, this.el + this.en - g.f_l - 4, 1);
            }
            this.c.G(graphics);
            graphics.setClip(this.ek + 4, this.el + 4, this.em - 8, this.en - 8);
            int n2 = fd.var_fc_a.a(app.et.cG + ":");
            n2 = n2 < this.c.var_int_H - this.ek ? (this.c.var_int_H - this.ek - n2) / 2 + g.f_E : this.c.var_int_H - n2 - 5;
            fd.var_dq_a.a(graphics, app.et.cG, this.ek + n2, this.c.I + this.c.hg / 2 - g.f_l / 2, 0);
            fd.var_dq_a.a(graphics, app.et.cH + ":", this.ek + n2, this.d.I + this.c.hg / 2 - g.f_l / 2, 0);
            if (!this.at) {
                fd.var_dq_a.a(graphics, this.eo, this.ep, this.dO, this.as);
            } else {
                fd.var_dq_a.a(graphics, app.et.dx, this.ek + n2, this.e.I + this.c.hg / 2 - g.f_l, 0);
                fd.var_dq_a.a(graphics, app.et.cH + ":", this.ek + n2, this.e.I + this.c.hg / 2, 0);
                fd.var_dq_a.a(graphics, "S\u1ed1 di \u0111\u1ed9ng", this.ek + n2, this.f.I + this.c.hg / 2 - g.f_l, 0);
                fd.var_dq_a.a(graphics, "ho\u1eb7c email:", this.ek + n2, this.f.I + this.c.hg / 2, 0);
                this.e.G(graphics);
                this.f.G(graphics);
            }
            this.d.G(graphics);
        }
        if ((object = fQ.o()) != null) {
            fd.var_fc_b.a(graphics, (String)object, this.em / 2, 3 * this.es + this.es / 2 - fd.var_fc_a.f() / 2 + 5, 2);
        }
        fd.N(graphics);
        int n3 = this.el - g.k - 3;
        if (dF.z != null && n3 < this.ej + dF.z.getHeight() / 2) {
            n3 = this.el + this.en + 4;
        }
        fd.var_fc_b.a(graphics, "Phi\u00ean b\u1ea3n \u0111\u01b0\u1ee3c t\u1ea3i \u1edf nsotien.com", fd.ib, n3, 2);
        graphics.drawImage(dF.z, fd.ib, this.bP, 3);
    }

    @Override
    public final void p() {
        if (av) {
            dl dl2 = this;
            if (fd.k(2)) {
                this.aV = (byte)(this.aV - 1);
                if (this.aV < 0) {
                    this.aV = (byte)(this.m.length - 1);
                }
            } else if (fd.k(8)) {
                this.aV = (byte)(this.aV + 1);
                if (this.aV >= this.m.length) {
                    this.aV = (byte)0;
                }
            }
            if (fd.aj) {
                for (int i2 = 0; i2 < dl2.m.length; ++i2) {
                    if (!fd.b(dl2.ek, dl2.el + dl2.et + i2 * dl2.es, dl2.em, dl2.es)) continue;
                    dl2.aV = (byte)i2;
                    fd.aj = false;
                    dl2.ax = true;
                    break;
                }
            }
            if (dl2.ax) {
                if (fd.bI && !fd.b(dl2.ek, dl2.el + dl2.et + dl2.aV * dl2.es, dl2.em, dl2.es)) {
                    dl2.aV = (byte)-1;
                }
                if (fd.bJ) {
                    fd.bJ = false;
                    dl2.ax = false;
                    if (dl2.aV != -1) {
                        dl2.cv();
                    }
                }
            }
            super.p();
            return;
        }
        if (fd.bJ && fd.a(0, 0, fd.var_int_C, fd.aF) && fd.a(this.eo - 10, this.ep, 70, dF.fm * g.D + 10)) {
            this.cs();
        }
        if (fd.var_boolean_arr_g[2]) {
            int n2 = this.dO > 0 ? (this.dO = this.dO - 1) : (this.dO = this.at ? 3 : 2);
        }
        if (fd.var_boolean_arr_g[8]) {
            int n3 = this.dO = this.dO < (this.at ? 3 : 2) ? (this.dO = this.dO + 1) : 0;
        }
        if (fd.var_boolean_arr_g[2] || fd.var_boolean_arr_g[8]) {
            fd.er();
            if (this.dO == 0) {
                this.c.g(true);
                this.d.g(false);
                this.e.g(false);
                this.f.g(false);
            } else if (this.dO == 1) {
                this.c.g(false);
                this.d.g(true);
                this.e.g(false);
                this.f.g(false);
            } else if (this.dO == 2) {
                this.c.g(false);
                this.d.g(false);
                ((g)this).c = null;
                if (this.at) {
                    this.e.g(true);
                    this.f.g(false);
                }
            } else {
                this.c.g(false);
                this.d.g(false);
                this.e.g(false);
                this.f.g(true);
            }
        }
        super.p();
    }

    @Override
    public final void S() {
        this.o();
        super.S();
        fd.eu();
        if (fd.var_boolean_bP) {
            this.aV = (byte)-1;
        }
        av = true;
        ((g)this).b = this.J;
        if (this.var_java_lang_String_H.equals("") && this.c.g().equals("")) {
            String[] stringArray = new String[2];
            stringArray[0] = "Ch\u01a1i m\u1edbi";
            stringArray[1] = "\u0110\u1ed5i t\u00e0i kho\u1ea3n";
            this.m = stringArray;
            return;
        }
        String[] stringArray = new String[3];
        stringArray[0] = "Ch\u01a1i ti\u1ebfp" + (!this.c.g().equals("") ? ", " + this.c.g() : "");
        stringArray[1] = "Ch\u01a1i m\u1edbi";
        stringArray[2] = "\u0110\u1ed5i t\u00e0i kho\u1ea3n";
        this.m = stringArray;
    }

    private void cv() {
        System.out.println("clickNewGame: " + aw + "    " + this.aV);
        switch (this.aV) {
            case 0: {
                if (this.m.length == 2) {
                    new bd(this).aT();
                    return;
                }
                if (aw) {
                    app.em.a().S();
                    return;
                }
                String string = this.c.g().toLowerCase().trim();
                String string2 = this.d.g();
                if (!string.equals("")) {
                    if (string2.equals("")) {
                        this.dO = 1;
                        this.c.g(false);
                        this.d.g(true);
                        return;
                    }
                    app.em.a().S();
                }
                return;
            }
            case 1: {
                if (this.m.length != 2) {
                    bd bd2 = new bd(this);
                    if (!this.var_java_lang_String_H.equals("") && this.c.g().equals("")) {
                        fd.a("T\u00e0i kho\u1ea3n c\u1ee7a b\u1ea1n ch\u01b0a \u0111\u01b0\u1ee3c \u0111\u0103ng k\u00ed li\u00ean k\u1ebft v\u1edbi m\u1ed9t t\u00e0i kho\u1ea3n Team. B\u1ea1n s\u1ebd m\u1ea5t t\u00e0i kho\u1ea3n \u0111ang ch\u01a1i n\u1ebfu ti\u1ebfp t\u1ee5c. B\u1ea1n c\u00f3 mu\u1ed1n ti\u1ebfp t\u1ee5c ?", bd2);
                        return;
                    }
                    bd2.aT();
                    return;
                }
            }
            case 2: {
                this.cw();
            }
        }
    }

    private void cs() {
        if (!this.as) {
            this.as = true;
            this.var_G_G.k = app.et.cD;
            return;
        }
        this.as = false;
        this.var_G_G.k = app.et.cx;
    }

    public final void cq() {
        fP.fK();
        this.p = System.currentTimeMillis();
        aL.i(app.et.bx);
        try {
            dF.z = GameMidlet.bQ == 6 ? Image.createImage((String)"/lgyeah.png") : Image.createImage((String)(app.et.java_lang_String_d() + "/l.png"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        aL.h();
        this.bP = -50;
        fd.var_dk_a.ah(26);
        i i2 = GameMidlet.l;
        i2.H = i2.ai = dk.aB * 24 / 2 + 30;
        app.f.a().r = app.f.a().t = 200;
        this.c.g(true);
        this.d.g(false);
        this.dO = 0;
        this.c.g(true);
    }

    private void ct() {
        fd.ev();
        fd.ep();
        aY.a().c(this.c.g().toLowerCase(), this.d.g().toLowerCase(), this.f.g());
        this.at = false;
        ((g)this).b = this.var_G_H;
        fd.var_dq_a.a(this);
    }

    public static dl a() {
        if (b == null) {
            b = new dl();
        }
        return b;
    }
}

