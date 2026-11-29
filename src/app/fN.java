package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.TextBox
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;

public final class fN
implements CommandListener {
    private final TextBox a;
    private final Command o = new Command("OK", 4, 1);
    private final eu h;
    private final Command p = new Command("H\u1ee7y", 2, 2);

    private fN(eu eu2) {
        this.h = eu2;
        String string = eu2.g() == null ? "" : eu2.g();
        this.a = new TextBox("Nh\u1eadp", string, Math.max(eu2.o(), string.length()), fN.o(eu2.n()));
        this.a.addCommand(this.o);
        this.a.addCommand(this.p);
        this.a.setCommandListener((CommandListener)this);
    }

    static {
    }

    public static int o(int n2) {
        if (n2 == 2) {
            return 65536;
        }
        return 0;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.o) {
            this.h.t(this.a.getString());
        }
        fM.fJ();
    }

    public static void a(eu eu2) {
        fr.B("\u00d4 NH\u1eacP m\u1edf: \u00f4 y=" + eu2.I + " cao=" + eu2.hg + " ki\u1ec3u=" + eu2.n() + ", ch\u1ea1m " + fd.hX + "," + fd.hY);
        try {
            fM.a((Displayable)new fN((eu)eu2).a);
            return;
        }
        catch (Throwable throwable) {
            fr.a("m\u1edf \u00f4 nh\u1eadp g\u1ed1c", throwable);
            return;
        }
    }
}

