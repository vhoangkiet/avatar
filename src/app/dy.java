package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.TextField
 *  javax.microedition.midlet.MIDlet
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextField;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

final class dy
implements CommandListener {
    private final TextField var_javax_microedition_lcdui_TextField_a;
    private final Command var_javax_microedition_lcdui_Command_a;
    dy(dx dx2, Command command, TextField textField) {
        this.var_javax_microedition_lcdui_Command_a = command;
        this.var_javax_microedition_lcdui_TextField_a = textField;
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.var_javax_microedition_lcdui_Command_a) {
            if (this.var_javax_microedition_lcdui_TextField_a.getString().equals("")) {
                return;
            }
            aY.a().b((byte)2, this.var_javax_microedition_lcdui_TextField_a.getString());
        }
        fd.var_fd_b.setFullScreenMode(true);
        Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent((Displayable)fd.var_fd_b);
    }
}

