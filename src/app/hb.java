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

public final class hb
extends Form
implements CommandListener {
    private final Command A;
    private final ChoiceGroup x;
    private final TextField L = new TextField("T.gian chuy\u1ec3n map (ms):", String.valueOf(gX.aN), 5, 2);
    public hb() {
        super("C\u00e0i \u0111\u1eb7t Auto Ai C\u1eadp");
        String[] stringArray = new String[2];
        stringArray[0] = "Nh\u1eadn \u0111\u1ed3 Pharaoh";
        stringArray[1] = "B\u1ecf \u0111\u1ed3 Pharaoh";
        this.x = new ChoiceGroup("C\u00f3 nh\u1eadn qu\u00e0 kh\u00f4ng?", 1, stringArray, null);
        this.A = new Command("L\u01b0u", 4, 0);
        hb hb2 = this;
        hb2.append((Item)hb2.L);
        hb hb3 = this;
        hb3.append((Item)hb3.x);
        hb hb4 = this;
        hb4.addCommand(hb4.A);
        this.addCommand(new Command("H\u1ee7y", 7, 0));
        hb hb5 = this;
        hb5.setCommandListener(hb5);
        this.x.setSelectedIndex(gX.dK ? 1 : 0, true);
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.A) {
            gX.dK = this.x.isSelected(1);
            try {
                gX.aN = Long.parseLong(this.L.getString().trim());
            }
            catch (NumberFormatException numberFormatException) {}
            gX.ex();
            fL.K("\u0110\u00e3 l\u01b0u c\u00e0i \u0111\u1eb7t!");
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new hb());
    }

}

