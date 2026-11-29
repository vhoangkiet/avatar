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

public final class ho
extends Form
implements CommandListener {
    private final ChoiceGroup E;
    private final TextField N;
    private final Command var_javax_microedition_lcdui_Command_D;
    private final ChoiceGroup var_javax_microedition_lcdui_ChoiceGroup_D;
    private final ChoiceGroup C;
    public ho() {
        super("C\u00e0i \u0111\u1eb7t Auto KC");
        String[] stringArray = new String[4];
        stringArray[0] = "B\u00e1n \u0111\u00e1 khi \u0111\u1ea7y r\u01b0\u01a1ng";
        stringArray[1] = "T\u1ef1 v\u1ec1 ch\u0103m farm";
        stringArray[2] = "T\u1ef1 b\u1ecf KCX";
        stringArray[3] = "T\u1ef1 b\u1ecf NHB";
        this.C = new ChoiceGroup("T\u00f9y ch\u1ecdn", 2, stringArray, null);
        this.append((Item)this.C);
        this.N = new TextField("T.gian v\u1ec1 farm (ph\u00fat):", String.valueOf(hk.lm), 4, 2);
        this.append((Item)this.N);
        String[] stringArray2 = new String[1];
        stringArray2[0] = "Thu ho\u1ea1ch \u0111\u00fang gi\u1edd";
        this.var_javax_microedition_lcdui_ChoiceGroup_D = new ChoiceGroup("Farm th\u00f4ng minh", 2, stringArray2, null);
        this.append((Item)this.var_javax_microedition_lcdui_ChoiceGroup_D);
        String[] stringArray3 = new String[7];
        stringArray3[0] = "V\u00e0ng";
        stringArray3[1] = "Tr\u1eafng";
        stringArray3[2] = "\u0110\u1ecf";
        stringArray3[3] = "Xanh lam";
        stringArray3[4] = "Xanh l\u00e1";
        stringArray3[5] = "T\u00edm";
        stringArray3[6] = "M\u1eb7c \u0111\u1ecbnh";
        this.E = new ChoiceGroup("Th\u1ee9 t\u1ef1 \u01b0u ti\u00ean", 1, stringArray3, null);
        this.append((Item)this.E);
        this.var_javax_microedition_lcdui_Command_D = new Command("L\u01b0u", 4, 0);
        this.addCommand(this.var_javax_microedition_lcdui_Command_D);
        this.addCommand(new Command("H\u1ee7y", 7, 0));
        ho ho2 = this;
        ho2.setCommandListener(ho2);
        this.C.setSelectedIndex(0, hk.ei);
        this.C.setSelectedIndex(1, hk.ds);
        this.C.setSelectedIndex(2, hk.ej);
        this.C.setSelectedIndex(3, hk.ek);
        this.var_javax_microedition_lcdui_ChoiceGroup_D.setSelectedIndex(0, hk.dt);
        this.E.setSelectedIndex((int)hk.ca, true);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new ho());
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.var_javax_microedition_lcdui_Command_D) {
            hk.a(this.C.isSelected(0), this.C.isSelected(1), this.C.isSelected(2), this.C.isSelected(3), this.var_javax_microedition_lcdui_ChoiceGroup_D.isSelected(0), this.E.getSelectedIndex(), this.N.getString());
            fL.K("\u0110\u00e3 l\u01b0u c\u00e0i \u0111\u1eb7t!");
        }
        fM.fJ();
    }

}

