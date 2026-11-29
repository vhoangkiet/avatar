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
 */
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;

public final class hd
extends Form
implements CommandListener {
    private final Command B;
    private final ChoiceGroup z;
    private final ChoiceGroup y;
    public hd() {
        super("C\u00e0i \u0111\u1eb7t ch\u0103m farm b\u1ea1n b\u00e8");
        String[] stringArray = new String[4];
        stringArray[0] = "T\u01b0\u1edbi n\u01b0\u1edbc";
        stringArray[1] = "Di\u1ec7t s\u00e2u";
        stringArray[2] = "Di\u1ec7t c\u1ecf";
        stringArray[3] = "B\u00f3n ph\u00e2n";
        this.y = new ChoiceGroup("Ch\u0103m s\u00f3c c\u00e2y tr\u1ed3ng", 2, stringArray, null);
        String[] stringArray2 = new String[4];
        stringArray2[0] = "Cho \u0103n";
        stringArray2[1] = "Ch\u1eefa b\u1ec7nh c\u00fam";
        stringArray2[2] = "Ch\u1eefa b\u1ec7nh ti\u00eau ch\u1ea3y";
        stringArray2[3] = "B\u01a1m thu\u1ed1c b\u1ed5";
        this.z = new ChoiceGroup("Ch\u0103m s\u00f3c v\u1eadt nu\u00f4i", 2, stringArray2, null);
        this.B = new Command("L\u01b0u", 4, 0);
        hd hd2 = this;
        hd2.append((Item)hd2.y);
        hd hd3 = this;
        hd3.append((Item)hd3.z);
        this.append("L\u01b0u \u00fd: n\u1ebfu l\u00e1i bu\u00f4n h\u1ed7 tr\u1ee3 \u0111ang \u0111\u01b0\u1ee3c k\u00edch ho\u1ea1t. B\u1ea1n c\u1ea7n \u0111\u0103ng xu\u1ea5t ra v\u00e0 \u0111\u0103ng nh\u1eadp l\u1ea1i m\u1edbi c\u00f3 th\u1ec3 ch\u0103m farm b\u1ea1n b\u00e8!");
        hd hd4 = this;
        hd4.addCommand(hd4.B);
        this.addCommand(new Command("H\u1ee7y", 7, 0));
        hd hd5 = this;
        hd5.setCommandListener(hd5);
        this.y.setSelectedIndex(0, gY.dM);
        this.y.setSelectedIndex(1, gY.dN);
        this.y.setSelectedIndex(2, gY.dO);
        this.y.setSelectedIndex(3, gY.dP);
        this.z.setSelectedIndex(0, gY.dQ);
        this.z.setSelectedIndex(1, gY.dR);
        this.z.setSelectedIndex(2, gY.dS);
        this.z.setSelectedIndex(3, gY.dT);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new hd());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.B) {
            gY.dM = this.y.isSelected(0);
            gY.dN = this.y.isSelected(1);
            gY.dO = this.y.isSelected(2);
            gY.dP = this.y.isSelected(3);
            gY.dQ = this.z.isSelected(0);
            gY.dR = this.z.isSelected(1);
            gY.dS = this.z.isSelected(2);
            gY.dT = this.z.isSelected(3);
            gY.ex();
            fL.K("\u0110\u00e3 l\u01b0u c\u00e0i \u0111\u1eb7t!");
        }
        fM.fJ();
    }
}

