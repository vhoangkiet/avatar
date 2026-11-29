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
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import main.GameMidlet;

public final class bb
extends dF
implements cP {
    private int H;
    private int cfr_renamed_0;
    private int aS = -1;
    public int bp;
    private int f_dk;
    public static bb var_bb_a;
    private G C;
    private short[] var_short_arr_p;
    private byte aD;
    private int dl;
    public static boolean var_boolean_an;
    private h r;
    private Vector O;
    private short ao;
    private G h;
    public static boolean am;
    private Vector Q;
    private int[] f_j;
    public byte var_byte_p = (byte)-1;
    private int dm;
    private Image var_javax_microedition_lcdui_Image_s;
    public int f_dj;
    public int aC;
    private int dn;
    private static short var_short_an;
    private p var_p_a;
    private int I;
    private int di = -1;
    private Vector P;
    private h var_h_s;
    private G B;
    private ex[] var_ex_arr_a;
    private short ap;

    public bb() {
        this.f_dj = -1;
        this.dl = -1;
        this.dm = -1;
        int[] nArray = new int[2];
        nArray[0] = 1688583;
        nArray[1] = 14744065;
        this.f_j = nArray;
        this.ao = (short)69;
        this.ap = (short)68;
        this.dn = 0;
        this.B = new G(et.dH, 0);
        this.C = new G(et.dr, 1);
        this.h = new G(et.ad, 2);
        aL.i(et.bw);
        this.var_javax_microedition_lcdui_Image_s = aL.a("hand");
        aL.h();
    }

    static {
        var_short_an = (short)0;
        am = false;
        var_boolean_an = false;
    }

    private void d(Graphics graphics, int n2, int n3, int n4, int n5) {
        graphics.setColor(this.f_j[n4]);
        graphics.drawRect(n2 * g.D, n3 * g.D, (n5 - 1) * g.D, (n5 - 1) * g.D);
    }

    @Override
    public final void S() {
        super.S();
        this.bL();
    }

    static void a(bb bb2, int n2) {
        bb2.H = n2;
    }

    private void d(dn dn2) {
        int n2 = 0;
        for (int i2 = 0; i2 < this.O.size(); ++i2) {
            dn dn3 = (dn)this.O.elementAt(i2);
            if (dn3.H / 24 != dn2.H / 24 || dn3.I / 24 != dn2.I / 24) continue;
            ++n2;
        }
        if (n2 == 1) {
            _do do_ = j.do_a((int)dn2.aD);
            for (int i3 = 0; i3 < do_.ah.size(); ++i3) {
                h h2 = (h)do_.ah.elementAt(i3);
                dk.r[(dn2.I / 24 + h2.I) * dk.aB + dn2.H / 24 + h2.H] = 80;
            }
        }
    }

    private void k(String string) {
        this.void_h();
        Vector<U> vector = new Vector<U>();
        for (int i2 = 0; i2 < j.var_java_util_Vector_g.size(); ++i2) {
            _do do_ = (_do)j.var_java_util_Vector_g.elementAt(i2);
            int n2 = do_.a.indexOf(string);
            if (do_.aW == 0 || n2 == -1 || (this.var_byte_p == 4 || do_.aW != 1 && do_.aW != 2) && this.var_byte_p != 4) continue;
            String string2 = do_.a.substring(do_.a.indexOf(":") + 1);
            String string3 = app.fd.a(do_.cm, (int)do_.aF, true);
            vector.addElement(new U(this, "", new bP(this, i2, string), do_, 90, string3, string2));
        }
        if (vector.size() > 0) {
            dr.a().a(vector, fd.ib, 90, 90);
            dr.var_cf_a = new cf(this);
        }
    }

    public final void a(short s2, String string) {
        fd.eu();
        if (s2 == 0) {
            Vector<G> vector = new Vector<G>();
            vector.addElement(new G(et.ap, 50));
            vector.addElement(new G(et.aq, 51));
            fd.a(string, vector);
            return;
        }
        fd.w(string);
        if (s2 == 2) {
            dk.q = this.var_short_arr_p;
        }
        this.var_short_arr_p = null;
        dO.L();
        GameMidlet.l.H = this.var_h_s.H;
        ((dE)GameMidlet.l).I = this.var_h_s.I;
        this.b = dp.a().L;
        f.a().b(70 + this.var_byte_p);
    }

    static int int_c(bb bb2) {
        return bb2.H;
    }

    public final void a(byte by2, String string, String[] stringArray, short[] sArray, short[] sArray2, String[] stringArray2, String[] stringArray3, int[] nArray, short[] sArray3) {
        dp.a();
        dp.i(GameMidlet.l);
        Vector<aj> vector = new Vector<aj>();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            vector.addElement(new aj(this, et.aP, new cx(this, by2, sArray2[i2], stringArray3[i2]), i2, stringArray[i2], sArray[i2], sArray2[i2], stringArray2[i2], nArray == null ? -1 : nArray[i2], stringArray3[i2], sArray3[i2]));
        }
        if (vector.size() > 0) {
            eb.a().S();
            eb.bg = true;
            String[] stringArray4 = new String[1];
            stringArray4[0] = string;
            Vector[] vectorArray = new Vector[1];
            vectorArray[0] = vector;
            eb.a().a(stringArray4, vectorArray, null);
        }
    }

    static int int_b(bb bb2) {
        return bb2.dm;
    }

    public final void bS() {
        this.P = null;
        this.Q = null;
        dP.a().N(21, 0);
        dk.dT = -1;
    }

    private void bO() {
        ba.L();
        this.H = GameMidlet.l.H / 24;
        this.I = ((dE)GameMidlet.l).I / 24;
        dk.d(GameMidlet.l);
    }

    public final void e(dn dn2) {
        dn dn3;
        dn dn4 = dn2;
        bb bb2 = this;
        int n2 = 0;
        while (true) {
            if (n2 >= bb2.O.size()) {
                dn3 = null;
                break;
            }
            dn dn5 = (dn)bb2.O.elementAt(n2);
            if (dn5.H / 24 == dn4.H && dn5.I / 24 == dn4.I && dn5.aD == dn4.aD) {
                dn3 = dn5;
                break;
            }
            ++n2;
        }
        dk.X.removeElement(dn3);
        this.O.removeElement(dn3);
        this.d(dn3);
        dO.L();
        fd.eu();
    }

    public final void a(int n2, int n3, short s2, Vector vector) {
        int n4;
        if (n2 != 0) {
            for (n2 = 0; n2 < vector.size(); ++n2) {
                i i2 = (i)vector.elementAt(n2);
                i i3 = dj.b(i2.ag);
                if (i2 == null || i3 == null) continue;
                i3.var_byte_p = i2.var_byte_p;
            }
            fd.eu();
            this.bR();
            return;
        }
        GameMidlet.l.var_byte_p = (byte)n3;
        dp.a().S();
        if (this.var_p_a == null) {
            this.p_a();
            if (this.var_p_a != null && s2 == this.var_p_a.F) {
                n4 = 1;
            } else {
                if (this.var_p_a == null) {
                    this.var_p_a = new p();
                    this.var_p_a.F = s2;
                }
                l l2 = l.a();
                l2.o(-73);
                l2.cd();
                n4 = 0;
            }
        } else {
            n4 = 1;
        }
        if (n4 != 0) {
            if (dp.f_dk != -1) {
                l.a().m(dp.f_dk);
                dp.f_dk = -1;
                return;
            }
            fd.cfr_renamed_1 = 1;
            fd.eu();
            return;
        }
        fd.cfr_renamed_1 = 1;
    }

    public static void bT() {
        fd.var_dd_a.c(et.cH, 101, 2);
    }

    @Override
    public final void p() {
        super.p();
        if (!var_boolean_an) {
            fd.var_dk_a.cj();
            GameMidlet.l.r();
            return;
        }
        int n2 = 0;
        if (fd.k(2)) {
            if (!bb.i(this.H, this.I - 1)) {
                this.I -= 1;
            }
            if (this.I < 0) {
                this.I = 0;
            }
            n2 = 1;
        } else if (fd.k(4)) {
            if (!bb.i(this.H - 1, this.I)) {
                this.H -= 1;
            }
            if (this.H < 0) {
                this.H = 0;
            }
            n2 = 1;
            ((n)GameMidlet.l).N = n.M;
        } else if (fd.k(6)) {
            if (!bb.i(this.H + 1, this.I)) {
                this.H += 1;
            }
            if (this.H >= dk.aB) {
                this.H = dk.aB - 1;
            }
            n2 = 1;
            ((n)GameMidlet.l).N = (byte)0;
        } else if (fd.k(8)) {
            if (!bb.i(this.H, this.I + 1)) {
                this.I += 1;
            }
            if (this.I >= dk.aC) {
                this.I = dk.aC - 1;
            }
            n2 = 1;
        }
        if (fd.bJ) {
            int n3 = (f.a().r + fd.hX) / (dk.C * g.D);
            int n4 = (f.a().s + fd.hY) / (dk.C * g.D);
            if (n3 == this.H && n4 == this.I && this.b != null) {
                this.b.aT();
            }
            this.H = n3;
            this.I = n4;
            n2 = 1;
            fd.bJ = false;
        }
        if (n2 != 0) {
            GameMidlet.l.H = this.H * 24 + 12;
            ((dE)GameMidlet.l).I = this.I * 24 + 12;
            if (this.f_dj != -1 && this.O.size() > 0) {
                dn dn2 = (dn)this.O.elementAt(this.f_dj);
                ((dn)this.O.elementAt(this.f_dj)).H = this.H * 24;
                dn2.I = this.I * 24;
                dk.a(dk.X);
            }
        }
    }

    @Override
    public final void void_b() {
        dp.a().void_b();
        if (!var_boolean_an && !am && this.c == null && dp.a().c != null) {
            this.c = dk.F;
        }
    }

    private static boolean i(int n2, int n3) {
        if (dk.q[n3 * dk.aB + n2] == dk.o.cY - 2 || dk.q[n3 * dk.aB + n2] == -1) {
            return true;
        }
        return false;
    }

    public final void b(boolean bl2, String string) {
        if (!bl2) {
            fd.w(string);
            return;
        }
        int n2 = eb.f_fd;
        int n3 = eb.dO;
        if (n2 == 0) {
            el el2 = (el)this.Q.elementAt(n3);
            this.P.addElement(el2);
            this.Q.removeElement(el2);
        } else {
            el el3 = (el)this.P.elementAt(n3);
            this.Q.addElement(el3);
            this.P.removeElement(el3);
        }
        this.bU();
        fd.eu();
    }

    public final void a(Vector vector, Vector vector2, int n2, byte by2) {
        this.Q = vector;
        this.P = vector2;
        this.cfr_renamed_0 = n2;
        this.aD = by2;
        Vector vector3 = dp.a().a(vector, GameMidlet.l.ag, 3);
        vector2 = dp.a().a(vector2, GameMidlet.l.ag, 2);
        if (fd.var_dF_e != app.dm.var_dm_a) {
            eb.a().be = true;
            String[] stringArray = new String[2];
            stringArray[0] = et.cv;
            stringArray[1] = et.dh;
            Vector[] vectorArray = new Vector[2];
            vectorArray[0] = vector3;
            vectorArray[1] = vector2;
            eb.a().a(stringArray, vectorArray, null);
            G g2 = dp.a().a(vector, 1, 1, false);
            G g3 = new G(et.ad, new cQ(this));
            eb.a().a(g2, 0);
            eb.a().a(g3, 1);
            if (fd.var_dF_e != eb.a()) {
                eb.a().S();
            }
        }
    }

    static void void_b(bb bb2) {
        bb2.bQ();
    }

    static void e(bb bb2, int n2) {
        bb2.dm = n2;
    }

    public final void bU() {
        int n2 = eb.f_fd;
        int n3 = eb.dO;
        eb.a().i();
        bb bb2 = this;
        bb2.a(bb2.Q, this.P, this.cfr_renamed_0, this.aD);
        eb.f_fd = n2;
        eb.a().dD();
        int n4 = eb.a().b[n2].size();
        if (n3 >= n4) {
            n3 = n4 > 0 ? n4 - 1 : 0;
        }
        eb.dO = n3;
        eb.a().dF();
        fd.var_w_a.u(eb.dO);
    }

    static boolean a(bb bb2, _do do_) {
        return bb2.a(do_);
    }

    static void a(bb bb2, int n2, String string) {
        _do do_;
        if (!bb2.a(do_ = (_do)j.var_java_util_Vector_g.elementAt(n2))) {
            fd.a(do_.cm, do_.aF, new bm(bb2, do_, string), new bn(bb2, do_, string), new bo(bb2));
        }
    }

    public final void a(byte[] byArray, int n2) {
        var_short_an = (short)n2;
        this.var_p_a.b = v.javax_microedition_lcdui_Image_a(byArray);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(this.var_p_a.F);
            dataOutputStream.writeShort(n2);
            dataOutputStream.write(byArray);
            v.a("avatarTileMap", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (dp.f_dk != -1) {
            l.a().m(dp.f_dk);
            dp.f_dk = -1;
            return;
        }
        fd.eu();
    }

    private void bP() {
        this.bO();
        if (this.var_short_arr_p == null) {
            this.var_short_arr_p = new short[dk.q.length];
            for (int i2 = 0; i2 < dk.q.length; ++i2) {
                this.var_short_arr_p[i2] = dk.q[i2];
            }
        }
        am = false;
        this.b = this.B;
        this.c = this.C;
        ((g)this).a = new G(et.aP, 5);
        Vector<Y> vector = new Vector<Y>();
        for (int i3 = 0; i3 < this.var_ex_arr_a.length; ++i3) {
            if (this.var_ex_arr_a[i3].cm == -1 && this.var_ex_arr_a[i3].cn == -1) continue;
            int n2 = i3;
            vector.addElement(new Y(this, this.var_ex_arr_a[i3].a + "(" + app.fd.a(this.var_ex_arr_a[i3].cm, this.var_ex_arr_a[i3].cn, true) + ")", 17, n2, n2));
        }
        if (vector.size() > 0) {
            dr.a().a(vector, fd.ib, 27 * g.D, 27 * g.D);
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.aS == -1) {
                    return;
                }
                n3 = this.I * dk.aB + this.H;
                if (this.var_ex_arr_a[dk.q[n3]].cn == -1 && this.var_ex_arr_a[dk.q[n3]].cm == -1) {
                    fd.w(et.dQ);
                    return;
                }
                if (!(this.aS < var_short_an && dk.q[n3] >= var_short_an || this.aS >= var_short_an && dk.q[n3] < var_short_an)) {
                    this.dl = this.H;
                    this.dm = this.I;
                    dk.q[this.I * dk.aB + this.H] = (short)this.aS;
                    return;
                }
                fd.w(et.dQ);
                return;
            }
            case 1: {
                this.aS = -1;
                this.di = -1;
                this.dl = -1;
                this.dm = -1;
                int n4 = 0;
                for (n3 = 0; n3 < this.var_short_arr_p.length; ++n3) {
                    if (this.var_short_arr_p[n3] == dk.q[n3]) continue;
                    n4 = 1;
                    break;
                }
                if (n4 != 0) {
                    l.a().a(dk.q, 0);
                    fd.ev();
                }
                this.bM();
                var_boolean_an = false;
                this.bL();
                this.c = null;
                return;
            }
            case 2: {
                Vector<G> vector = new Vector<G>();
                if (this.f_dk == GameMidlet.l.ag) {
                    vector.addElement(new G(et.dh, 1));
                    vector.addElement(new G(et.dI, 2));
                    n2 = 0;
                    for (int i2 = 0; i2 < dk.Y.size(); ++i2) {
                        if (((dE)dk.Y.elementAt((int)i2)).bi != 0) continue;
                        ++n2;
                    }
                    if (n2 > 1) {
                        vector.addElement(new G(et.aw, 3));
                    }
                    vector.addElement(new G(et.au, 4));
                }
                vector.addElement(new G(et.ay, 5));
                dr.a().a(vector, 0);
                return;
            }
            case 3: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G(et.dN, 11));
                vector.addElement(new G(et.dO, 12));
                vector.addElement(new G(et.cf, 13));
                dr.a().a(vector, 2);
                dr dr2 = dr.a();
                int n5 = this.H * 24 * g.D - f.a().r - dr.a().eK / 2 + 12;
                int n6 = this.I * 24 * g.D - f.a().s - dr.a().eL - 12;
                dr2.eI = n5;
                dr2.eJ = n6;
                if (dr2.eI < 0) {
                    dr2.eI = 0;
                }
                if (dr2.eJ < 0) {
                    dr2.eJ = 0;
                }
                return;
            }
            case 4: {
                this.void_h();
                return;
            }
            case 5: {
                this.bP();
                return;
            }
            case 8: {
                de.a();
                fd.var_aF_a = null;
                return;
            }
            case 50: {
                l.a().a(dk.q, 1);
                fd.ev();
                return;
            }
            case 51: {
                dk.q = this.var_short_arr_p;
                this.var_short_arr_p = null;
                dO.L();
                return;
            }
            case 53: {
                aY.a().Y(0);
                fd.ev();
                return;
            }
            case 100: {
                l.a().a(fd.var_dd_a.java_lang_String_b(), 0, 0);
                fd.eu();
                return;
            }
            case 101: {
                aY.a().a(fd.var_dd_a.java_lang_String_b(), (byte)0);
            }
        }
    }

    @Override
    public final void void_c(int n2) {
        E.a().a(n2, this);
        super.void_c(n2);
    }

    @Override
    public final void b(Graphics graphics) {
        Object object;
        fd.var_dk_a.w(graphics);
        if (var_boolean_an && fd.var_ds_a == null) {
            object = graphics;
            bb bb2 = this;
            if (!am && this.f_dj == -1) {
                if (this.aS != -1) {
                    int n2 = 0;
                    while (true) {
                        if (n2 >= dk.r.length) {
                            dk.o.a(bb2.aS, bb2.H * 24 * g.D, bb2.I * 24 * g.D, 0, 0, (Graphics)object);
                            break;
                        }
                        if (bb2.di == 0 && dk.q[n2] >= var_short_an && dk.q[n2] < bb2.var_ex_arr_a.length && (bb2.var_ex_arr_a[dk.q[n2]].cn != -1 || bb2.var_ex_arr_a[dk.q[n2]].cm != -1) || bb2.di == 1 && dk.q[n2] < var_short_an) {
                            bb2.d((Graphics)object, 2 + n2 % dk.aB * 24, 2 + n2 / dk.aB * 24, 0, 20);
                        }
                        ++n2;
                    }
                }
            } else if (this.aS != -1) {
                _do do_ = (_do)j.var_java_util_Vector_g.elementAt(this.aS);
                if (do_.aW != 2 && do_.aW != 4) {
                    for (int i2 = 0; i2 < dk.r.length; ++i2) {
                        if (dk.r[i2] != 80 || i2 % dk.aB == bb2.H && i2 / dk.aB == bb2.I) continue;
                        bb2.d((Graphics)object, 2 + i2 % dk.aB * 24, 2 + i2 / dk.aB * 24, 0, 20);
                    }
                } else {
                    for (int i3 = 0; i3 < dk.q.length; ++i3) {
                        if (i3 <= 0 || dk.q[i3] >= var_short_an || dk.q[i3 - dk.aB] < var_short_an) continue;
                        bb2.d((Graphics)object, 2 + i3 % dk.aB * 24, 2 + i3 / dk.aB * 24, 0, 20);
                    }
                }
            }
            bb2.d((Graphics)object, bb2.H * 24, bb2.I * 24, 1, 24);
        }
        fd.var_dk_a.y(graphics);
        if (var_boolean_an) {
            if (am && this.aS != -1) {
                _do doObj = (_do)j.var_java_util_Vector_g.elementAt(this.aS);
                j.b(graphics, doObj.aj, (this.H * 24 + doObj.ae) * g.D, (this.I * 24 + doObj.af) * g.D, 0);
            }
            if (fd.var_ds_a == null) {
                graphics.drawImage(this.var_javax_microedition_lcdui_Image_s, (this.H * 24 + 12) * g.D, (this.I * 24 + this.dn) * g.D, 33);
            }
            if (this.di != -1) {
                app.fd.var_fc_b.a(graphics, this.var_ex_arr_a[this.aS].a + "(" + app.fd.a(this.var_ex_arr_a[this.aS].cm, this.var_ex_arr_a[this.aS].cn, true) + ")", (this.H * 24 + 12) * g.D, (this.I * 24 - 40) * g.D, 2);
            }
            this.dn += 1;
            if (this.dn > 5) {
                this.dn = 0;
            }
        }
        fd.N(graphics);
        dk.v(graphics);
        fz.paint(graphics);
    }

    @Override
    public final void void_c(int n2, int n3) {
        dn dn2;
        int n4;
        int n5 = -1;
        for (n4 = 0; n4 < this.O.size(); ++n4) {
            dn2 = (dn)this.O.elementAt(n4);
            if (dn2.H / 24 != this.H || dn2.I / 24 != this.I) continue;
            n5 = n4;
            break;
        }
        dn2 = null;
        if (n5 != -1) {
            dn2 = (dn)this.O.elementAt(n5);
        }
        switch (n2) {
            case 1: {
                aY aY2 = aY.a();
                aY2.o((byte)-87);
                aY2.cd();
                return;
            }
            case 2: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G(et.dJ, 6));
                vector.addElement(new G(et.dK, 7));
                if (this.O.size() > 0) {
                    vector.addElement(new G(et.dL, 8));
                }
                dr.a().a(vector, 2);
                return;
            }
            case 3: {
                bb.aA();
                return;
            }
            case 4: {
                fd.var_dd_a.c(et.cH + ":", 100, 2);
                return;
            }
            case 5: {
                dp.a().cE();
                return;
            }
            case 6: {
                this.bQ();
                return;
            }
            case 7: {
                var_boolean_an = true;
                if (this.var_ex_arr_a == null) {
                    if (this.var_ex_arr_a == null) {
                        ba.L();
                        l l2 = l.a();
                        l2.o(-43);
                        l2.cd();
                        fd.ev();
                    }
                    return;
                }
                this.bP();
                return;
            }
            case 8: {
                this.bN();
                return;
            }
            default: {
                return;
            }
            case 11: {
                if (n5 == -1) {
                    fd.w(et.dM);
                    return;
                }
                this.f_dj = n5;
                for (n2 = 0; n2 < j.var_java_util_Vector_g.size(); ++n2) {
                    if (((_do)j.var_java_util_Vector_g.elementAt((int)n2)).aE != dn2.aD) continue;
                    this.aS = n2;
                    break;
                }
                ((g)this).a = null;
                this.c = null;
                this.d(dn2);
                this.r = new h(this.H, this.I, dn2.aD);
                this.b = new G(et.aA, new eR(this, dn2));
                return;
            }
            case 12: {
                if (n5 == -1) {
                    fd.w(et.dM);
                    return;
                }
                dn2.aq = dn2.aq == 0 ? (byte)2 : (byte)0;
                l.a().a(dn2.aD, this.H, this.I, this.H, this.I, dn2.aq);
                return;
            }
            case 13: {
                if (n5 != -1 && dn2.aD != this.ao) {
                    fd.a(et.dP, new cr(this, dn2));
                    return;
                }
                fd.w(et.dM);
                return;
            }
            case 14: {
                eb.a().i();
                fd.d(et.dB, 53);
                return;
            }
            case 15: {
                eu[] euArray = new eu[3];
                for (n3 = 0; n3 < 3; ++n3) {
                    euArray[n3] = new eu();
                    euArray[n3].aQ(2);
                }
                euArray[0].g(true);
                G g2 = new G(et.dr, new bG(this, euArray));
                eb.a().i();
                de.a().a(euArray, et.dq, et.b, g2);
                fd.var_aF_a = de.a();
                ((g)de.a()).a = new G(et.ae, 8);
                return;
            }
            case 16: {
                if (n3 >= dk.Y.size()) break;
                n n6 = (n)dk.Y.elementAt(n3);
                l.a().o(n6.ag);
                return;
            }
            case 17: {
                for (n2 = 0; n2 < this.var_ex_arr_a.length; ++n2) {
                    if (n2 != n3) continue;
                    if (this.dl != -1) {
                        this.H = this.dl;
                        this.I = this.dm;
                        GameMidlet.l.H = this.dl * 24;
                        ((dE)GameMidlet.l).I = this.dm * 24;
                        f.a().a(GameMidlet.l.H * g.D, ((dE)GameMidlet.l).I * g.D);
                    }
                    this.aS = n2;
                    this.di = this.aS < var_short_an ? 1 : 0;
                }
                return;
            }
            case 18: {
                for (n2 = 0; n2 < j.var_java_util_Vector_g.size(); ++n2) {
                    if (n2 != n3) continue;
                    _do do_ = (_do)j.var_java_util_Vector_g.elementAt(n2);
                    if (do_.aW == 0 || (this.var_byte_p == 4 || do_.aW != 1 && do_.aW != 2) && this.var_byte_p != 4 || (n4 = do_.a.indexOf(":")) == -1) continue;
                    String string = do_.a.substring(0, n4);
                    this.k(string);
                }
            }
        }
    }

    public static bb bb_a() {
        if (var_bb_a == null) {
            var_bb_a = new bb();
        }
        return var_bb_a;
    }

    public final void f(dn dn2) {
        _do do_ = j.do_a((int)dn2.aD);
        int n2 = 88;
        if (do_.aE == this.ap) {
            n2 = 112;
        } else if (do_.aE == this.ao) {
            n2 = 111;
        } else if (do_.b == 1) {
            n2 = 79;
        } else if (do_.b == 2) {
            n2 = 67;
        }
        for (int i2 = 0; i2 < do_.ah.size(); ++i2) {
            h h2 = (h)do_.ah.elementAt(i2);
            dk.r[(dn2.I / 24 + h2.I) * dk.aB + dn2.H / 24 + h2.H] = (short)n2;
        }
    }

    public final void a(byte by2, int n2, short[] sArray, byte by3, Vector vector, Vector vector2) {
        Object object;
        int n3;
        int n4;
        this.var_byte_p = by2;
        this.f_dk = n2;
        this.O = vector;
        dk.aB = by3;
        dk.aC = (short)(sArray.length / by3);
        dk.q = sArray;
        if (this.var_byte_p == 4) {
            fd.var_dk_a.ah(111);
        } else {
            fd.var_dk_a.ah(68 + this.var_byte_p);
        }
        dk.dT = -1;
        int n5 = -1;
        n2 = 0;
        for (n4 = 0; n4 < by3; ++n4) {
            for (n3 = 0; n3 < dk.aC; ++n3) {
                dk.r[n3 * by3 + n4] = (short)(dk.q[n3 * by3 + n4] < var_short_an ? 80 : 88);
            }
            if (dk.q[(dk.aC - 1) * by3 + n4] != this.var_p_a.b.getHeight() / (24 * g.D) - 1) continue;
            dk.q[(dk.aC - 1) * by3 + n4] = dk.q[(dk.aC - 2) * by3 + n4];
            dk.r[(dk.aC - 1) * by3 + n4] = 21;
            ++n2;
            if (n5 != -1) continue;
            n5 = n4 * 24;
        }
        this.var_h_s = new h(n5 + n2 * 24 / 2, dk.aC * 24 - 30);
        fr.a(this.var_byte_p, this.var_p_a.F, this.var_p_a.b.getHeight(), by3, dk.aC, dk.q, n5, n2);
        GameMidlet.l.H = this.var_h_s.H;
        ((dE)GameMidlet.l).I = this.var_h_s.I;
        dT dT2 = dk.dT_a(GameMidlet.l.ag);
        if (dT2 != null) {
            dT2.i(GameMidlet.l.H, ((dE)GameMidlet.l).I);
            dT2.h();
        }
        f.a().b(70 + this.var_byte_p);
        dk.o = new aT(this.var_p_a.b, 24 * g.D, 24 * g.D);
        for (n3 = 0; n3 < vector2.size(); ++n3) {
            object = (i)vector2.elementAt(n3);
            ((n)object).ai = ((dE)object).H;
            ((n)object).aj = ((dE)object).I;
            if (((n)object).ag == GameMidlet.l.ag) continue;
            dk.c((i)object);
        }
        n3 = 0;
        by2 = (byte)0;
        for (n2 = 0; n2 < this.O.size(); ++n2) {
            object = (dn)this.O.elementAt(n2);
            if (((dE)object).H == 0 && ((dE)object).I == 0) {
                int n6 = 0;
                for (int i2 = 0; i2 < dk.q.length; ++i2) {
                    if (dk.r[i2] != 80) continue;
                    ((dE)object).H = i2 % dk.aB * 24;
                    ((dE)object).I = i2 / dk.aB * 24;
                    n3 = ((dE)object).H;
                    by2 = (byte)((dE)object).I;
                    n6 = 1;
                    this.f((dn)object);
                    l.a().a(((dn)object).aD, 0, 0, ((dE)object).H / 24, ((dE)object).I / 24, ((dn)object).aq);
                    break;
                }
                if (n6 == 0) {
                    ((dE)object).H = n3;
                    ((dE)object).I = by2;
                    l.a().a(((dn)object).aD, 0, 0, ((dE)object).H / 24, ((dE)object).I / 24, ((dn)object).aq);
                }
            }
            if (!bb.a((dn)object)) continue;
            ((dE)object).I += 1;
        }
        dp.a().cM();
        object = this.O;
        bb bb2 = this;
        for (n4 = 0; n4 < ((Vector)object).size(); ++n4) {
            dn dn2 = (dn)((Vector)object).elementAt(n4);
            dk.X.addElement(dn2);
            bb2.f(dn2);
        }
        dk.a(dk.X);
        this.S();
        fd.eu();
    }

    public final void bR() {
        if (dj.W == null) {
            fd.ev();
            A.a().aK();
            dj.var_byte_aS = (byte)2;
            return;
        }
        if (dj.ao) {
            dj.ao = false;
            fd.ev();
            l.a().n(1);
            return;
        }
        Vector<i> vector = new Vector<i>();
        for (int i2 = 0; i2 < dj.W.size(); ++i2) {
            i i3 = (i)dj.W.elementAt(i2);
            if (i3.var_byte_p != this.var_byte_p) continue;
            vector.addElement(i3);
        }
        if (vector.size() == 0) {
            if (fd.var_dF_e == dj.a()) {
                dj.a().b.S();
            }
            fd.w(et.dT);
            return;
        }
        dj.a().S();
        dj.V = vector;
        dj.a().cf();
        dj.a().ch();
    }

    static void void_a(bb bb2) {
        bb2.bO();
    }

    @Override
    public final void i() {
        dp.a().cE();
    }

    public final void c(dn dn2) {
        if (bb.a(dn2)) {
            dn2.I += 1;
        }
        this.O.addElement(dn2);
        dk.X.addElement(dn2);
        this.f(dn2);
        dk.a(dk.X);
    }

    private boolean a(_do do_) {
        if (do_.aW != 2 && do_.aW != 4) {
            if (dk.r[this.I * dk.aB + this.H] != 80) {
                fd.w(et.dQ);
                return true;
            }
            for (int i2 = 0; i2 < do_.ah.size(); ++i2) {
                h h2 = (h)do_.ah.elementAt(i2);
                if (dk.r[(this.I + h2.I) * dk.aB + this.H + h2.H] == 80) continue;
                fd.w(et.dQ);
                return true;
            }
        } else {
            int n2;
            String string = "";
            for (n2 = 0; n2 < this.O.size(); ++n2) {
                dn dn2 = (dn)this.O.elementAt(n2);
                if (n2 == this.f_dj || dn2.aD != do_.aE || this.H != dn2.H / 24 || this.I != dn2.I / 24) continue;
                string = et.dR;
                break;
            }
            if (!string.equals("")) {
                fd.w(string);
                return true;
            }
            if (!(do_.aW != 2 && do_.aW != 4 || dk.q[n2 = (this.I - 1) * dk.aB + this.H] >= var_short_an && dk.q[this.I * dk.aB + this.H] < var_short_an)) {
                fd.w(et.dS);
                return true;
            }
        }
        return false;
    }

    private p p_a() {
        DataInputStream dataInputStream;
        if ((dataInputStream = j.a("avatarTileMap")) == null) {
            return null;
        }
        this.var_p_a = new p();
        try {
            this.var_p_a.F = dataInputStream.readShort();
            var_short_an = dataInputStream.readShort();
            byte[] byArray = new byte[dataInputStream.available()];
            dataInputStream.read(byArray);
            this.var_p_a.b = v.javax_microedition_lcdui_Image_a(byArray);
            dataInputStream.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return this.var_p_a;
    }

    @Override
    public final void d(String string) {
        if (!string.trim().equals("")) {
            dP.a().p(string);
        }
    }

    static void b(bb bb2, int n2) {
        bb2.I = n2;
    }

    static void d(bb bb2, int n2) {
        bb2.dl = n2;
    }

    static void a(bb bb2, String string) {
        bb2.k(string);
    }

    private static void aA() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < dk.Y.size(); ++i2) {
            n n2 = (n)dk.Y.elementAt(i2);
            if (n2.bi != 0 || n2.ag == GameMidlet.l.ag) continue;
            vector.addElement(new G(n2.var_java_lang_String_a, 16, i2));
        }
        dr.a().a(vector, 0);
    }

    static void void_d(bb bb2) {
        bb2.void_h();
    }

    private void void_h() {
        this.f_dj = -1;
        this.aS = -1;
        var_boolean_an = false;
        am = false;
        this.bL();
        this.c = null;
        if (dk.b(GameMidlet.l.ag) == null) {
            this.bM();
        }
    }

    public final void a(ex[] exArray) {
        this.var_ex_arr_a = exArray;
        this.bP();
        fd.eu();
    }

    static void c(bb bb2, int n2) {
        bb2.aS = n2;
    }

    static int int_a(bb bb2) {
        return bb2.dl;
    }

    private void bQ() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < j.var_java_util_Vector_g.size(); ++i2) {
            int n2;
            _do do_ = (_do)j.var_java_util_Vector_g.elementAt(i2);
            if (do_.aW == 0 || (this.var_byte_p == 4 || do_.aW != 1 && do_.aW != 2) && this.var_byte_p != 4 || (n2 = do_.a.indexOf(":")) == -1) continue;
            int n3 = 0;
            String string = do_.a.substring(0, n2);
            for (n2 = 0; n2 < vector.size(); ++n2) {
                if (!((G)vector.elementAt((int)n2)).k.equals(string)) continue;
                n3 = 1;
            }
            if (n3 != 0 && vector.size() != 0) continue;
            vector.addElement(new G(string, 18, i2));
        }
        dr.a().a(vector, 2);
    }

    static h h_a(bb bb2) {
        return bb2.r;
    }

    static void void_c(bb bb2) {
        bb2.bN();
    }

    static boolean a(bb bb2, dn dn2) {
        return bb.a(dn2);
    }

    static int int_d(bb bb2) {
        return bb2.I;
    }

    public static boolean k() {
        bb bb2 = bb.bb_a();
        if (bb2.var_p_a != null && bb2.var_p_a.b != null) {
            return true;
        }
        return false;
    }

    private void bM() {
        dk.c(GameMidlet.l);
        GameMidlet.l.H = this.var_h_s.H;
        ((dE)GameMidlet.l).I = this.var_h_s.I;
        ((n)GameMidlet.l).L = (byte)0;
        f.a().a(this.var_h_s.H * g.D, this.var_h_s.I * g.D);
    }

    public final int int_h() {
        return this.aD;
    }

    private static boolean a(dn dn2) {
        int n2;
        if (j.do_a((int)dn2.aD).aW != 2 && j.do_a((int)dn2.aD).aW != 4 && dk.q[n2 = (dn2.I / 24 - 1) * dk.aB + dn2.H / 24] >= var_short_an && dk.q[dn2.I / 24 * dk.aB + dn2.H / 24] < var_short_an) {
            return true;
        }
        return false;
    }

    @Override
    public final void paint(Graphics graphics) {
        this.b(graphics);
        super.paint(graphics);
        fd.L(graphics);
    }

    private void bL() {
        if (this.f_dk == GameMidlet.l.ag) {
            this.b = dp.a().L;
            this.b.k = et.aP;
            ((g)this).a = this.h;
            return;
        }
        ((g)this).a = this.h;
        if (fd.ii == 0) {
            this.b = dp.a().L;
        }
    }

    private void bN() {
        this.b = new G(et.aP, 3);
        this.c = new G(et.dr, 4);
        ((g)this).a = null;
        var_boolean_an = true;
        this.H = GameMidlet.l.H / 24;
        this.I = ((dE)GameMidlet.l).I / 24;
        dk.d(GameMidlet.l);
    }
}

