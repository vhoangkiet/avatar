package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.ChoiceGroup
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;

public final class hL
extends Form
implements CommandListener {
    private static int mR;
    private final Command N;
    private final TextField Y;
    private final ChoiceGroup G;
    private static boolean eS;

    public hL() {
        super("C\u00e0i \u0111\u1eb7t \u0111\u00e1nh boss");
        String[] stringArray = new String[1];
        stringArray[0] = "\u0110\u00e2y l\u00e0 acc ch\u00ednh";
        this.G = new ChoiceGroup("Buff nick n\u00e0y?", 2, stringArray, null);
        this.Y = new TextField("S\u1ed1 l\u01b0\u1ee3ng acc c\u1ee7a b\u1ea1n:", String.valueOf(mR), 2, 2);
        this.N = new Command("\u0110\u00e1nh", 4, 0);
        hL hL2 = this;
        hL2.append((Item)hL2.G);
        hL hL3 = this;
        hL3.append((Item)hL3.Y);
        hL hL4 = this;
        hL4.addCommand(hL4.N);
        this.addCommand(new Command("H\u1ee7y", 7, 0));
        hL hL5 = this;
        hL5.setCommandListener(hL5);
        this.G.setSelectedIndex(0, eS);
    }

    static {
        eS = true;
        mR = 20;
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.N) {
            eS = this.G.isSelected(0);
            try {
                mR = Integer.parseInt(this.Y.getString().trim());
            }
            catch (NumberFormatException numberFormatException) {
                mR = 0;
            }
            hI.hI_a().a(eS, mR);
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new hL());
    }

}

