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
import main.GameMidlet;

public final class dJ
extends dF {
    public static dJ a;
    public static boolean aR;
    public static Image F;
    public int fs = 0;

    static {
    }

    @Override
    public final void void_b() {
        if (this.fs > 21) {
            dk.ea = GameMidlet.l.H;
            dk.dn = ((dE)GameMidlet.l).I;
            dI.a().S();
        } else if (this.fs == 0) {
            fd.var_dq_a.bY();
        }
        this.fs += 1;
    }

    @Override
    public final void S() {
        fd.aH.removeAllElements();
        fd.ig = 0;
        fd.var_fd_b.eo();
        dI.aQ = true;
        try {
            F = Image.createImage((String)(et.java_lang_String_d() + "/on/logo.on"));
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        super.S();
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.var_dq_a.t(graphics);
        if (this.fs > 1) {
            graphics.drawImage(F, fd.ib, fd.id / 2, 3);
        }
        fd.L(graphics);
    }

    public static dJ a() {
        if (a == null) {
            a = new dJ();
            return a;
        }
        return a;
    }

}

