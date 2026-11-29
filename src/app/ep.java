package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Image
 */
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ep
extends dF {
    public static ep a;
    private static Image I;
    private static int fs;

    static {
        fs = 20;
        try {
            I = Image.createImage((String)(et.java_lang_String_d() + "/lg.png"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    @Override
    public final void void_b() {
        if (fs > 51) {
            if (dI.ad != 0) {
                if (dI.ad == 2) {
                    dp.a().S();
                    I = null;
                    dI.ad = 0;
                    fd.var_dq_a.bZ();
                }
            } else if (fs == 52) {
                dl.a().cy();
                dK.a().dl();
                if (!dl.au) {
                    dl.au = true;
                    j.b("avatarSV");
                    ep.aJ(0);
                } else {
                    dl.a().cq();
                    if (em.a() != fd.var_dF_e) {
                        dl.a().S();
                    }
                    I = null;
                }
            }
        } else if (dI.ad != 0 && fs == 0) {
            dp.a().S();
            I = null;
            dI.ad = 0;
            fd.var_dq_a.bZ();
        }
        fs += 1;
    }

    @Override
    public final void d(int n2, int n3) {
        switch (n2) {
            case 50: {
                ep.aJ(0);
                return;
            }
            case 51: {
                ep.aJ(1);
            }
        }
    }

    @Override
    public final void S() {
        dI.aQ = false;
        fs = 0;
        if (dI.ad != 0) {
            I = dF.z;
        }
        super.S();
    }

    @Override
    public final void paint(Graphics graphics) {
        dM.c(0, 0, fd.var_int_C, fd.var_fd_b.getHeight(), 0, graphics);
        if (fs > 1 && I != null) {
            graphics.drawImage(I, fd.var_int_C >> 1, fd.aF >> 1, 3);
        }
        fd.L(graphics);
    }

    public static ep a() {
        if (a == null) {
            a = new ep();
            return a;
        }
        return a;
    }

    private static void aJ(int n2) {
        fd.ev();
        dK.a().o[4] = n2;
        dK.a().ar(0);
        dl.a().cq();
        dl.a().S();
        I = null;
    }
}

