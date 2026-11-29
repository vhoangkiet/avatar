package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.List
 */
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.List;

public final class gU
implements CommandListener {
    private final List b = new List("Ch\u1ecdn m\u1ed9t ho\u1eb7c nhi\u1ec1u Kirby", 2);
    private final Command x = new Command("B\u1eaft \u0111\u1ea7u", 4, 0);
    public gU() {
        for (int i2 = 0; i2 < gT.bd.size(); ++i2) {
            this.b.append(((gT.c)gT.bd.elementAt((int)i2)).a, null);
        }
        this.b.addCommand(this.x);
        this.b.addCommand(new Command("\u0110\u00f3ng", 7, 0));
        this.b.setCommandListener((CommandListener)this);
    }

    static {
    }

    List a() {
        return this.b;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.x) {
            Vector<Integer> vector = new Vector<Integer>();
            for (int i2 = 0; i2 < this.b.size(); ++i2) {
                if (!this.b.isSelected(i2)) continue;
                vector.addElement(i2);
            }
            if (vector.isEmpty()) {
                fL.K("B\u1ea1n kh\u00f4ng ch\u1ecdn b\u1ea5t k\u1ef3 Kirby n\u00e0o!");
            } else {
                int[] nArray = new int[vector.size()];
                for (int i3 = 0; i3 < nArray.length; ++i3) {
                    nArray[i3] = (Integer)vector.elementAt(i3);
                }
                gT.g(nArray);
            }
        }
        fM.fJ();
    }
}

