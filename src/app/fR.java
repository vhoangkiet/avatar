package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Image
 *  javax.microedition.lcdui.List
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;

public final class fR
implements be,
CommandListener {
    private final Command r;
    private List a;
    private final Command q = new Command("Ch\u1ecdn", 4, 0);
    public fR() {
        this.r = new Command("\u0110\u00f3ng", 7, 0);
    }

    static {
    }

    @Override
    public final void aT() {
        fd.eu();
        ff.dl();
        int n2 = ff.s();
        if (n2 == 0) {
            fL.K("Hi\u1ec7n ch\u01b0a c\u00f3 t\u00e0i kho\u1ea3n n\u00e0o \u0111\u01b0\u1ee3c l\u01b0u!");
            return;
        }
        Image image = null;
        try {
            image = Image.createImage((String)(et.java_lang_String_d() + "/user_go.png"));
        }
        catch (Exception exception) {}
        this.a = new List("Chuy\u1ec3n t\u00e0i kho\u1ea3n", 3);
        String string = dl.a().c.g().trim().toLowerCase();
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = ff.b(i2);
            this.a.append(string2, image);
            if (!string2.trim().toLowerCase().equals(string)) continue;
            n3 = i2;
        }
        this.a.addCommand(this.q);
        this.a.addCommand(this.r);
        this.a.setSelectedIndex(n3, true);
        this.a.setCommandListener((CommandListener)this);
        fM.a((Displayable)this.a);
        fd.eu();
    }

    public final void commandAction(Command command, Displayable displayable) {
        int n2;
        if ((command == this.q || command == List.SELECT_COMMAND) && (n2 = ff.d(this.a.getString(this.a.getSelectedIndex()))) >= 0) {
            fM.l(ff.b(n2), ff.c(n2));
        }
        fM.fJ();
    }

}

