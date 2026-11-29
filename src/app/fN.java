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
    private final Command p = new Command("Hủy", 2, 2);

    private fN(eu eu2) {
        this.h = eu2;
        String string = eu2.g() == null ? "" : eu2.g();
        this.a = new TextBox("Nhập", string, Math.max(eu2.o(), string.length()), fN.o(eu2.n()));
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
        fr.B("Ô NHẬP mở: ô y=" + eu2.I + " cao=" + eu2.hg + " kiểu=" + eu2.n() + ", chạm " + fd.hX + "," + fd.hY);
        try {
            fM.a((Displayable)new fN((eu)eu2).a);
            return;
        }
        catch (Throwable throwable) {
            fr.a("mở ô nhập gốc", throwable);
            return;
        }
    }
}

