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

public final class hM
extends Form
implements CommandListener {
    private final TextField ac;
    private final ChoiceGroup J;
    private final Command O;
    private final TextField Z = new TextField("Danh s\u00e1ch c\u1ea7n t\u00ecm:", hJ.fR, 1024, 0);
    private final ChoiceGroup I;
    private final ChoiceGroup H;
    private final TextField aa = new TextField("Khu b\u1eaft \u0111\u1ea7u:", String.valueOf(hJ.mo), 3, 2);
    private final TextField ab = new TextField("Khu k\u1ebft th\u00fac:", String.valueOf(hJ.mF), 3, 2);
    public hM() {
        super("C\u00e0i \u0111\u1eb7t t\u00ecm IG");
        String[] stringArray = new String[2];
        stringArray[0] = "T\u1ea5t c\u1ea3 map TP";
        stringArray[1] = "T\u1ef1 c\u00e0i \u0111\u1eb7t map";
        this.H = new ChoiceGroup("C\u00e0i \u0111\u1eb7t chuy\u1ec3n map", 1, stringArray, null);
        this.ac = new TextField("Danh s\u00e1ch ID map:", hJ.gl, 1024, 0);
        String[] stringArray2 = new String[4];
        stringArray2[0] = "B\u1ecf qua khu \u0111\u1ea7y";
        stringArray2[1] = "T\u1ef1 \u0111i\u1ec3m danh \u1edf CV";
        stringArray2[2] = "T\u1ef1 b\u1eadt Auto d\u00f9ng VP";
        stringArray2[3] = "\u0110\u00e1nh NPC";
        this.I = new ChoiceGroup("T\u00f9y ch\u1ecdn", 2, stringArray2, null);
        String[] stringArray3 = new String[3];
        stringArray3[0] = "T\u1eaft Auto";
        stringArray3[1] = "B\u1eadt Auto Fish";
        stringArray3[2] = "B\u1eadt Auto KC";
        this.J = new ChoiceGroup("Sau khi nh\u1eadn \u0111\u1ee7 qu\u00e0", 1, stringArray3, null);
        this.O = new Command("Save", 4, 0);
        hM hM2 = this;
        hM2.append((Item)hM2.Z);
        hM hM3 = this;
        hM3.append((Item)hM3.aa);
        hM hM4 = this;
        hM4.append((Item)hM4.ab);
        hM hM5 = this;
        hM5.append((Item)hM5.H);
        hM hM6 = this;
        hM6.append((Item)hM6.ac);
        hM hM7 = this;
        hM7.append((Item)hM7.I);
        hM hM8 = this;
        hM8.append((Item)hM8.J);
        this.append("- HD: M\u1ed7i nh\u00e2n v\u1eadt ho\u1eb7c map c\u00e1ch nhau d\u1ea5u ph\u1ea9y ,");
        hM hM9 = this;
        hM9.addCommand(hM9.O);
        this.addCommand(new Command("Cancel", 7, 0));
        hM hM10 = this;
        hM10.setCommandListener(hM10);
        this.I.setSelectedIndex(0, hJ.eK);
        this.I.setSelectedIndex(1, hJ.eL);
        this.I.setSelectedIndex(2, hJ.eM);
        this.I.setSelectedIndex(3, hJ.eN);
        this.J.setSelectedIndex(hJ.mH, true);
        this.H.setSelectedIndex(hJ.mG, true);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new hM());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.O) {
            try {
                String string = this.Z.getString().trim();
                int n2 = Integer.parseInt(this.aa.getString().trim());
                int n3 = Integer.parseInt(this.ab.getString().trim());
                hJ.fR = string;
                hJ.mo = n2;
                hJ.mF = n3;
                hJ.eK = this.I.isSelected(0);
                hJ.eL = this.I.isSelected(1);
                hJ.eM = this.I.isSelected(2);
                hJ.eN = this.I.isSelected(3);
                hJ.mH = this.J.getSelectedIndex();
                hJ.mG = this.H.getSelectedIndex();
                hJ.gl = fy.e(this.ac.getString().trim());
                hJ.ex();
                fM.fJ();
                fL.K("L\u01b0u c\u00e0i \u0111\u1eb7t th\u00e0nh c\u00f4ng");
                return;
            }
            catch (NumberFormatException numberFormatException) {
                fM.a((Displayable)new Alert("L\u1ed7i", "C\u00f3 l\u1ed7i x\u1ea3y ra. H\u00e3y xem l\u1ea1i c\u00e0i \u0111\u1eb7t!", null, AlertType.ERROR));
                return;
            }
        }
        fM.fJ();
    }

}

