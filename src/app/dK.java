package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

public final class dK
extends dF {
    public int[] o;
    private int eM;
    private int fw;
    private int ft = 0;
    public static dK var_dK_a;
    private int fu;
    private int dO = 0;
    public int fv;
    private dF var_dF_a;
    private boolean[] e;
    public static boolean aT;
    public static boolean aS;

    public dK() {
        this.fu = 5;
        this.fv = 0;
        this.e = new boolean[this.fu];
    }

    static {
        aS = false;
        aT = false;
    }

    @Override
    public final void void_b() {
        this.var_dF_a.void_b();
        if (this.eM != 0) {
            this.eM += -this.eM >> 1;
            if (this.eM < 0) {
                this.eM = 0;
            }
        }
    }

    @Override
    public final void paint(Graphics graphics) {
        this.var_dF_a.b(graphics);
        this.b(graphics);
        super.paint(graphics);
    }

    public final void ar(int n2) {
        this.fv = n2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(n2);
            for (int i2 = 0; i2 < this.fu; ++i2) {
                dataOutputStream.writeByte(this.o[i2]);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        try {
            v.a("avatarShowName", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        this.U();
        eo.var_eo_a.aI(n2 / 10);
    }

    public static dK a() {
        if (var_dK_a == null) {
            var_dK_a = new dK();
        }
        return var_dK_a;
    }

    @Override
    public final void S() {
        this.dk();
        this.var_dF_a = fd.var_dF_e;
        super.S();
        this.dl();
    }

    private void at(int n2) {
        if (this.dO == 2) {
            this.fv += n2 * 10;
            if (this.fv < 0) {
                this.fv = 100;
            }
            if (this.fv > 100) {
                this.fv = 0;
                return;
            }
        } else {
            if (this.o[this.dO] == 0) {
                this.o[this.dO] = 1;
                return;
            }
            this.o[this.dO] = 0;
        }
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 0: {
                dK dK2 = this;
                dK2.ar(dK2.fv);
                this.var_dF_a.S();
            }
        }
    }

    @Override
    public final void p() {
        super.p();
        if (fd.k(2)) {
            this.as(-1);
        } else if (fd.k(8)) {
            this.as(1);
        } else if (fd.k(4)) {
            this.at(-1);
        } else if (fd.k(6)) {
            this.at(1);
        }
        if (fd.aj && fd.a(dM.a().H, dM.a().I, dM.a().C, dM.a().aF)) {
            fd.aj = false;
            if (fd.a(dM.a().H, dM.a().I, dM.a().C, dM.a().aF)) {
                int n2;
                for (int i2 = n2 = (fd.hY - (dM.a().I + dM.bj + g.f_E)) / this.fw; i2 >= 0; --i2) {
                    if (this.e[i2]) continue;
                    ++n2;
                }
                if (n2 == this.dO) {
                    if (this.o[this.dO] == 1) {
                        this.at(-1);
                    } else {
                        this.at(1);
                    }
                }
                if (n2 >= this.fu) {
                    n2 = this.fu - 1;
                }
                this.dO = n2;
            }
        }
    }

    private void as(int n2) {
        while (true) {
            this.dO += n2;
            if (this.dO < 0) {
                this.dO = this.fu - 1;
            }
            if (this.dO >= this.fu) {
                this.dO = 0;
            }
            if (this.e[this.dO]) {
                return;
            }
            int n3 = n2;
            n2 = n3 / v.h(n3);
        }
    }

    public final void dl() {
        this.dk();
        DataInputStream dataInputStream = j.a("avatarShowName");
        aS = false;
        if (dataInputStream != null) {
            try {
                this.fv = dataInputStream.readByte();
                this.o = new int[this.fu];
                for (int i2 = 0; i2 < this.fu; ++i2) {
                    this.o[i2] = dataInputStream.readByte();
                    if (this.o[i2] <= 1) continue;
                    this.o[i2] = 0;
                }
                dataInputStream.close();
            }
            catch (Exception exception) {
                j.b("avatarShowName");
            }
            this.U();
            eo.var_eo_a.aI(this.fv / 10);
        }
    }

    @Override
    public final void b(Graphics graphics) {
        Graphics graphics2 = graphics;
        graphics2.translate(-graphics2.getTranslateX(), -graphics.getTranslateY());
        graphics.translate(0, this.eM);
        dM.a().E(graphics);
        graphics.translate(fd.ib - 65, dM.a().I + dM.bj + g.f_E);
        if (this.ft >= 4) {
            this.ft = 0;
        }
        int n2 = -g.f_l / 2 + this.fw / 2;
        int n3 = 0;
        for (int i2 = 0; i2 < this.fu; ++i2) {
            if (!this.e[i2]) continue;
            fd.var_fc_a.a(graphics, et.c[i2][2], -50 * (g.D - 1), n3 + n2, 0);
            fd.var_fc_a.a(graphics, et.c[i2][this.o[i2]], 52 + 50 * g.D, n3 + n2 - 1, 2);
            int n4 = 0;
            int n5 = fd.var_fc_a.a(et.c[i2][this.o[i2]]) + 10 + 15 * (fd.ii + 1) + dM.B.cW;
            if (n5 < 25 * g.D) {
                n5 = 25 * g.D;
            }
            if (i2 == this.dO) {
                n4 = 1;
            }
            int n6 = n3 + n2 + g.f_l / 2 - dM.B.cX / 2;
            dM.B.a(n4, 52 + 50 * g.D - n5 / 2, n6, 0, graphics);
            dM.B.a(n4, 52 + 50 * g.D + n5 / 2 - dM.B.cW, n6, 2, graphics);
            n3 += this.fw;
        }
        fd.var_fc_a.a(graphics, String.valueOf(this.fv), 52 + 50 * g.D, 2 * this.fw + n2, 2);
        this.ft += 1;
    }

    private void U() {
        if (fd.bL) {
            aT = this.o[3] == 1 ? true : false;
        }
        fd.aR();
    }

    public final void dk() {
        ((g)this).a = new G(et.bU, 0);
        this.fw = dF.fh;
        this.eM = fd.aF;
        int n2 = dM.bj + (g.f_E << 1);
        if (this.e != null) {
            int n3;
            for (n3 = 0; n3 < this.e.length; ++n3) {
                if (!this.e[n3]) continue;
                n2 += this.fw;
            }
            n3 = 176;
            if (fd.var_int_C < 176) {
                n3 = fd.var_int_C;
            }
            dM.a().a(et.bc, n3 * g.D, n2, 1);
            if (fd.var_dF_e != this) {
                for (n2 = 0; n2 < 3; ++n2) {
                    this.e[n2] = true;
                }
                if (fd.bL) {
                    this.e[3] = true;
                }
                this.o = new int[this.fu];
            }
        }
    }
}

