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

public final class gV
extends Form
implements CommandListener {
    private final Command y;
    private final boolean dJ = gP.dx;
    private final ChoiceGroup w;
    private final TextField H;
    private final ChoiceGroup t;
    private final ChoiceGroup v;
    private final ChoiceGroup u;
    private final ChoiceGroup s = new ChoiceGroup("Xu \u0111\u1eb7t c\u01b0\u1ee3c", 1, gP.aj, null);
    public gV() {
        super("C\u00e0i \u0111\u1eb7t \u0111ua pet");
        this.t = new ChoiceGroup("Ch\u1ecdn c\u1eeda \u0111\u1eb7t", 2, gP.ak, null);
        String[] stringArray = new String[2];
        stringArray[0] = "B\u1eadt";
        stringArray[1] = "T\u1eaft";
        this.u = new ChoiceGroup("T\u1ef1 v\u1ec1 ch\u0103m Farm", 1, stringArray, null);
        this.H = new TextField("T.gian v\u1ec1 farm (ph\u00fat):", String.valueOf(gP.lm), 4, 2);
        String[] stringArray2 = new String[1];
        stringArray2[0] = "Thu ho\u1ea1ch \u0111\u00fang gi\u1edd";
        this.v = new ChoiceGroup("Farm th\u00f4ng minh", 2, stringArray2, null);
        String[] stringArray3 = new String[2];
        stringArray3[0] = "B\u1ecf X2/X5 quay s\u1ed1";
        stringArray3[1] = "B\u1ecf X2/X5 n\u00e2ng c\u1ea5p";
        this.w = new ChoiceGroup("B\u1ecf v\u1eadt ph\u1ea9m", 2, stringArray3, null);
        this.y = new Command("L\u01b0u", 4, 0);
        gV gV2 = this;
        gV2.append((Item)gV2.s);
        gV gV3 = this;
        gV3.append((Item)gV3.t);
        gV gV4 = this;
        gV4.append((Item)gV4.u);
        gV gV5 = this;
        gV5.append((Item)gV5.H);
        gV gV6 = this;
        gV6.append((Item)gV6.v);
        gV gV7 = this;
        gV7.append((Item)gV7.w);
        gV gV8 = this;
        gV8.addCommand(gV8.y);
        this.addCommand(new Command("H\u1ee7y", 7, 0));
        gV gV9 = this;
        gV9.setCommandListener(gV9);
        this.s.setSelectedIndex((int)gP.bY, true);
        this.u.setSelectedIndex(gP.dw ? 0 : 1, true);
        this.v.setSelectedIndex(0, gP.dx);
        this.w.setSelectedIndex(0, gP.dy);
        this.w.setSelectedIndex(1, gP.dz);
        for (int i2 = 0; i2 < gP.m.length; ++i2) {
            this.t.setSelectedIndex(i2, gP.m[i2]);
        }
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.y) {
            gP.bY = (byte)this.s.getSelectedIndex();
            gP.dw = this.u.isSelected(0);
            gP.dx = true;
            gP.dy = this.w.isSelected(0);
            gP.dz = this.w.isSelected(1);
            try {
                gP.lm = Integer.parseInt(this.H.getString().trim());
            }
            catch (NumberFormatException numberFormatException) {}
            if (!this.dJ && gP.dx && gP.gP_a().ap != 0L) {
                gP.gP_a().ap = 0L;
            }
            for (int i2 = 0; i2 < gP.m.length; ++i2) {
                gP.m[i2] = this.t.isSelected(i2);
            }
            gP.ex();
            fL.K("\u0110\u00e3 l\u01b0u c\u00e0i \u0111\u1eb7t!");
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new gV());
    }

}

