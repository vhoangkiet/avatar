package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Alert
 *  javax.microedition.lcdui.AlertType
 *  javax.microedition.lcdui.ChoiceGroup
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;

public final class hr
extends Form
implements CommandListener {
    private final ChoiceGroup F;
    private final Command E;
    private final TextField Q;
    private final TextField P;
    private final TextField O = new TextField("T.gian b\u00e1n (ph\u00fat):", String.valueOf(hl.lX), 4, 2);
    private final TextField R;
    public hr() {
        super("C\u00e0i \u0111\u1eb7t b\u00e1n \u0111\u00e1");
        this.append((Item)this.O);
        this.P = new TextField("Qu\u00e3ng ngh\u1ec9 (ms):", String.valueOf(hl.aF), 6, 2);
        this.append((Item)this.P);
        this.Q = new TextField("Khu b\u00e1n t\u1eeb khu:", String.valueOf(hl.lY), 3, 2);
        this.R = new TextField("\u0110\u1ebfn khu:", String.valueOf(hl.lZ), 3, 2);
        String[] stringArray = new String[4];
        stringArray[0] = "Reset time khi b\u00e1n dc NHB";
        stringArray[1] = "Reset time khi b\u00e1n dc KCX";
        stringArray[2] = "B\u1ecf NHB n\u1ebfu ko b\u00e1n dc";
        stringArray[3] = "B\u1ecf KCX n\u1ebfu ko b\u00e1n dc";
        this.F = new ChoiceGroup("T\u00f9y ch\u1ecdn", 2, stringArray, null);
        this.append((Item)this.F);
        this.E = new Command("Save", 4, 0);
        this.addCommand(this.E);
        this.addCommand(new Command("Cancel", 7, 0));
        hr hr2 = this;
        hr2.setCommandListener(hr2);
        this.F.setSelectedIndex(0, hl.ev);
        this.F.setSelectedIndex(1, hl.eu);
        this.F.setSelectedIndex(2, hl.et);
        this.F.setSelectedIndex(3, hl.es);
    }

    static {
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.E) {
            if (!hl.a(this.O.getString(), this.P.getString(), this.Q.getString(), this.R.getString(), this.F.isSelected(0), this.F.isSelected(1), this.F.isSelected(2), this.F.isSelected(3))) {
                fM.a((Displayable)new Alert("L\u1ed7i", "C\u00f3 l\u1ed7i x\u1ea3y ra. H\u00e3y xem l\u1ea1i c\u00e0i \u0111\u1eb7t!", null, AlertType.ERROR));
                return;
            }
            fL.K("L\u01b0u c\u00e0i \u0111\u1eb7t th\u00e0nh c\u00f4ng");
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new hr());
    }

}

