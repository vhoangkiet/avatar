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

public final class hf
extends Form
implements CommandListener {
    private final ChoiceGroup B;
    private final ChoiceGroup A;
    private final Command C;
    private final TextField M;
    public hf() {
        super("C\u00e0i \u0111\u1eb7t Auto Treo Nick");
        String[] stringArray = new String[2];
        stringArray[0] = "\u0110\u0103ng xu\u1ea5t";
        stringArray[1] = "\u0110\u1ee9ng c\u01b0\u1eddi";
        this.A = new ChoiceGroup("T\u00f9y ch\u1ecdn", 1, stringArray, null);
        this.M = new TextField("T.gian v\u1ec1 farm (ph\u00fat):", String.valueOf(ha.lI), 4, 2);
        String[] stringArray2 = new String[1];
        stringArray2[0] = "Thu ho\u1ea1ch \u0111\u00fang gi\u1edd";
        this.B = new ChoiceGroup("Farm th\u00f4ng minh", 2, stringArray2, null);
        this.C = new Command("L\u01b0u", 4, 0);
        hf hf2 = this;
        hf2.append((Item)hf2.A);
        hf hf3 = this;
        hf3.append((Item)hf3.M);
        hf hf4 = this;
        hf4.append((Item)hf4.B);
        hf hf5 = this;
        hf5.addCommand(hf5.C);
        this.addCommand(new Command("H\u1ee7y", 7, 0));
        hf hf6 = this;
        hf6.setCommandListener(hf6);
        this.A.setSelectedIndex((int)ha.bZ, true);
        this.B.setSelectedIndex(0, ha.dt);
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.C) {
            ha.bZ = (byte)this.A.getSelectedIndex();
            ha.dt = true;
            try {
                ha.lI = Integer.parseInt(this.M.getString().trim());
                ha.ha_a().aP = (long)ha.lI * 60000L;
            }
            catch (NumberFormatException numberFormatException) {}
            ha.ex();
            fL.K("\u0110\u00e3 l\u01b0u c\u00e0i \u0111\u1eb7t!");
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new hf());
    }

}

