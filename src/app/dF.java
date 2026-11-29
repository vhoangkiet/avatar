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

public abstract class dF
extends g {
    public static Image D;
    public dF f_d;
    public static Image B;
    public int fn = 0;
    public static Image z;
    public static Image C;
    public static int fo;
    public static int fm;
    public static int fp;
    public static Image img_A;
    public static int fh;
    public static int bO;

    static {
        fm = 20;
        fo = 0;
        fp = 20;
    }

    public void b(Graphics graphics) {
    }

    public void S() {
        fd.er();
        this.f_d = fd.var_dF_e;
        fd.var_dF_e = this;
        fd.var_fd_b.setFullScreenMode(true);
        fr.B("M\u00c0N " + this.getClass().getName());
        fH.a.fR();
    }

    @Override
    public void paint(Graphics graphics) {
        if (fd.var_ds_a == null && fd.var_av_a == null && fd.var_aF_a == null && !E.z) {
            super.paint(graphics);
        } else {
            fd.N(graphics);
        }
        if (!en.a().o()) {
            fd.var_fc_c.a(graphics, "2.5.8", fd.y.H, fd.y.I, fd.y.J);
        } else if (fd.var_dF_e == em.var_em_a || fd.var_dF_e == dx.b) {
            fd.var_fc_c.a(graphics, en.a().Y, fd.y.H, fd.y.I, fd.y.J);
        }
        fd.var_dq_a.s(graphics);
    }

    public static void di() {
        int n2 = fd.aF + fd.fp;
        if (img_A == null) {
            img_A = Image.createImage((int)fd.var_int_C, (int)n2);
        }
        Graphics graphics = img_A.getGraphics();
        if (fd.var_dF_e == ax.var_ax_a) {
            ax.var_ax_a.m(graphics);
            return;
        }
        if (fd.var_dF_e == ev.a || fd.var_dF_e == dL.var_dL_a) {
            int n3 = fd.var_int_C < n2 ? n2 / 10 : fd.var_int_C / 10;
            for (int i2 = 0; i2 < n3; ++i2) {
                graphics.setColor(6629892);
                graphics.drawRect(fd.ib - i2 * n3 - 1, n2 / 2 - i2 * n3, i2 * n3 << 1, i2 * n3 << 1);
                graphics.setColor(13399567);
                graphics.drawRect(fd.ib - i2 * n3, n2 / 2 - i2 * n3 + 1, i2 * n3 << 1, i2 * n3 << 1);
            }
        }
    }

    public void b(boolean bl2) {
        this.f_f = bl2;
    }

    public void i() {
    }

    @Override
    public void void_c(int n2) {
    }

    public void a(int n2, boolean bl2) {
        this.fn = n2;
    }

    @Override
    public abstract void void_b();
}

