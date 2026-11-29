package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;

public final class ft
implements CommandListener {
    private final Command e = new Command("H\u1ee7y", 7, 0);
    private final Command d;
    private final Form a;
    private final TextField b;
    private final boolean cb;
    public ft(boolean bl2) {
        this.cb = bl2;
        this.a = new Form(bl2 ? "Xu\u1ea5t d\u1eef li\u1ec7u" : "Nh\u1eadp d\u1eef li\u1ec7u");
        this.b = new TextField("\u0110\u01b0\u1eddng d\u1eabn: ", fu.j(), 1024, 0);
        this.d = new Command(bl2 ? "Xu\u1ea5t" : "Nh\u1eadp", 4, 0);
        this.a.append((Item)this.b);
        this.a.addCommand(this.d);
        this.a.addCommand(this.e);
        this.a.setCommandListener((CommandListener)this);
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        fM.fJ();
        if (command == this.d) {
            String string = this.b.getString().trim();
            if (this.cb) {
                if (fu.b(string, ff.h())) {
                    fL.K("Xu\u1ea5t d\u1eef li\u1ec7u th\u00e0nh c\u00f4ng! File \u0111\u01b0\u1ee3c l\u01b0u t\u1ea1i: ".concat(String.valueOf(string)));
                    return;
                }
                fL.K("L\u1ed7i xu\u1ea5t file! \u0110\u01b0\u1eddng d\u1eabn l\u01b0u file kh\u00f4ng h\u1ee3p l\u1ec7 ho\u1eb7c thi\u1ebft b\u1ecb c\u1ee7a b\u1ea1n kh\u00f4ng h\u1ed7 tr\u1ee3.");
                return;
            }
            ff.dl();
            String string2 = fu.c(string);
            if (string2 != null) {
                ff.e(string2);
                fL.K("Nh\u1eadp d\u1eef li\u1ec7u th\u00e0nh c\u00f4ng! H\u00e3y x\u00f3a file d\u1eef li\u1ec7u TK \u0111\u1ec3 tr\u00e1nh b\u1ecb l\u1ed9");
                return;
            }
            fL.K("Nh\u1eadp d\u1eef li\u1ec7u th\u1ea5t b\u1ea1i! H\u00e3y ki\u1ec3m tra l\u1ea1i \u0111\u01b0\u1eddng d\u1eabn t\u1edbi file d\u1eef li\u1ec7u.");
        }
    }

    public final void fb() {
        fM.a((Displayable)this.a);
    }

}

