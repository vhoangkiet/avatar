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
 *  javax.microedition.lcdui.ItemStateListener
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
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.TextField;

public final class gN
extends Form
implements CommandListener,
ItemStateListener {
    private final Command w;
    private final TextField D;
    private final TextField G;
    private final ChoiceGroup q;
    private final ChoiceGroup p;
    private final ChoiceGroup o;
    private final ChoiceGroup r;
    private final TextField F;
    private final TextField E;
    private final ChoiceGroup n;
    public gN() {
        super("C\u00e0i \u0111\u1eb7t Auto Fish");
        String[] stringArray = new String[3];
        stringArray[0] = "C\u00e1 r\u00f4, ch\u00e9p v\u00e0ng, l\u00f2ng tong";
        stringArray[1] = "C\u00e1 l\u00f3c, c\u00e1 n\u00f3c, cua";
        stringArray[2] = "C\u00e1 m\u1eadp, chim, \u0111u\u1ed1i, ng\u1ef1a";
        this.n = new ChoiceGroup("Ch\u1ecdn map c\u00e2u c\u00e1", 1, stringArray, null);
        String[] stringArray2 = new String[3];
        stringArray2[0] = "T\u1ef1 mua v\u00e9 c\u00e2u";
        stringArray2[1] = "V\u1ec1 ch\u0103m farm";
        stringArray2[2] = "B\u00e1n kim c\u01b0\u01a1ng xanh";
        this.o = new ChoiceGroup("T\u00f9y ch\u1ecdn", 2, stringArray2, null);
        this.D = new TextField("T.gian v\u1ec1 farm (ph\u00fat):", String.valueOf(gK.lm), 4, 2);
        String[] stringArray3 = new String[1];
        stringArray3[0] = "Thu ho\u1ea1ch \u0111\u00fang gi\u1edd";
        this.p = new ChoiceGroup("Farm th\u00f4ng minh", 2, stringArray3, null);
        this.E = new TextField("B\u00e1n KCX khi \u0111\u1ea1t s\u1ed1 l\u01b0\u1ee3ng:", String.valueOf(gK.ln), 3, 2);
        String[] stringArray4 = new String[4];
        stringArray4[0] = "Kh\u00f4ng t\u1ef1 mua";
        stringArray4[1] = "Mua c\u1ea7n VIP";
        stringArray4[2] = "Mua c\u1ea7n S\u1eaft";
        stringArray4[3] = "Mua c\u1ea7n Tre";
        this.q = new ChoiceGroup("T\u1ef1 mua c\u1ea7n c\u00e2u?", 1, stringArray4, null);
        this.F = new TextField("S\u1ed1 m\u1ed3i c\u00e2u mua 1 l\u1ea7n (100 = mua \u0111\u1ea7y r\u01b0\u01a1ng):", String.valueOf(gK.lo), 3, 2);
        String[] stringArray5 = new String[3];
        stringArray5[0] = "B\u00e1n t\u1ea1i ch\u1ed7";
        stringArray5[1] = "B\u00e1n khu sinh th\u00e1i";
        stringArray5[2] = "B\u1ecf c\u00e1";
        this.r = new ChoiceGroup("C\u00e0i \u0111\u1eb7t b\u00e1n c\u00e1", 1, stringArray5, null);
        this.G = new TextField("Ngo\u1ea1i tr\u1eeb:", gK.gd, 1024, 0);
        this.n.setSelectedIndex((int)gK.bV, true);
        this.q.setSelectedIndex((int)gK.bX, true);
        this.r.setSelectedIndex((int)gK.bW, true);
        this.o.setSelectedIndex(0, gK.dq);
        this.o.setSelectedIndex(1, gK.ds);
        this.o.setSelectedIndex(2, gK.dr);
        this.p.setSelectedIndex(0, gK.dt);
        this.gp();
        this.w = new Command("Save", 4, 0);
        this.addCommand(this.w);
        this.addCommand(new Command("Cancel", 3, 0));
        gN gN2 = this;
        gN2.setCommandListener(gN2);
        gN gN3 = this;
        gN3.setItemStateListener(gN3);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new gN());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.w) {
            try {
                gK.bV = (byte)this.n.getSelectedIndex();
                gK.bX = (byte)this.q.getSelectedIndex();
                gK.bW = (byte)this.r.getSelectedIndex();
                gK.gd = this.G.getString().trim();
                gK.dq = this.o.isSelected(0);
                gK.ds = this.o.isSelected(1);
                gK.dr = this.o.isSelected(2);
                gK.lm = Integer.parseInt(this.D.getString().trim());
                gK.ln = Integer.parseInt(this.E.getString().trim());
                gK.dt = true;
                gK.lo = Math.max(1, Math.min(100, Integer.parseInt(this.F.getString().trim())));
                gK.gK_a().aH = (long)gK.lm * 60000L;
                gK.gK_a().ap = 0L;
                gK.am();
                fL.K("L\u01b0u c\u00e0i \u0111\u1eb7t th\u00e0nh c\u00f4ng");
            }
            catch (Exception exception) {
                fM.a((Displayable)new Alert("L\u1ed7i", "C\u00f3 l\u1ed7i x\u1ea3y ra. H\u00e3y xem l\u1ea1i c\u00e0i \u0111\u1eb7t!", null, AlertType.ERROR));
                return;
            }
        }
        fM.fJ();
    }

    public static String[] a(boolean bl2, boolean bl3, boolean bl4) {
        String[] stringArray = new String[9];
        stringArray[0] = "Ch\u1ecdn map c\u00e2u c\u00e1";
        stringArray[1] = "T\u00f9y ch\u1ecdn";
        stringArray[2] = "T.gian v\u1ec1 farm (ph\u00fat):";
        stringArray[3] = "Farm th\u00f4ng minh";
        stringArray[4] = "B\u00e1n KCX khi \u0111\u1ea1t s\u1ed1 l\u01b0\u1ee3ng:";
        stringArray[5] = "T\u1ef1 mua c\u1ea7n c\u00e2u?";
        stringArray[6] = "S\u1ed1 m\u1ed3i c\u00e2u mua 1 l\u1ea7n (100 = mua \u0111\u1ea7y r\u01b0\u01a1ng):";
        stringArray[7] = "C\u00e0i \u0111\u1eb7t b\u00e1n c\u00e1";
        stringArray[8] = "Ngo\u1ea1i tr\u1eeb:";
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[9];
        blArray[0] = true;
        blArray[1] = true;
        blArray[2] = bl2;
        blArray[3] = bl2;
        blArray[4] = bl3;
        blArray[5] = true;
        blArray[6] = true;
        blArray[7] = true;
        blArray[8] = bl4;
        boolean[] blArray2 = blArray;
        int n2 = 0;
        for (int i2 = 0; i2 < blArray2.length; ++i2) {
            if (!blArray2[i2]) continue;
            ++n2;
        }
        String[] stringArray3 = new String[n2];
        n2 = 0;
        for (int i3 = 0; i3 < blArray2.length; ++i3) {
            if (!blArray2[i3]) continue;
            stringArray3[n2++] = stringArray2[i3];
        }
        return stringArray3;
    }

    public final void itemStateChanged(Item item) {
        if (item == this.o || item == this.r) {
            this.gp();
        }
    }

    private void gp() {
        String[] stringArray = gN.a(this.o.isSelected(1), this.o.isSelected(2), this.r.getSelectedIndex() == 2);
        this.deleteAll();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            gN gN2 = this;
            gN2.append(gN2.a(stringArray[i2]));
        }
    }

    private Item a(String string) {
        if ("Ch\u1ecdn map c\u00e2u c\u00e1".equals(string)) {
            return this.n;
        }
        if ("T\u00f9y ch\u1ecdn".equals(string)) {
            return this.o;
        }
        if ("T.gian v\u1ec1 farm (ph\u00fat):".equals(string)) {
            return this.D;
        }
        if ("Farm th\u00f4ng minh".equals(string)) {
            return this.p;
        }
        if ("B\u00e1n KCX khi \u0111\u1ea1t s\u1ed1 l\u01b0\u1ee3ng:".equals(string)) {
            return this.E;
        }
        if ("T\u1ef1 mua c\u1ea7n c\u00e2u?".equals(string)) {
            return this.q;
        }
        if ("S\u1ed1 m\u1ed3i c\u00e2u mua 1 l\u1ea7n (100 = mua \u0111\u1ea7y r\u01b0\u01a1ng):".equals(string)) {
            return this.F;
        }
        if ("C\u00e0i \u0111\u1eb7t b\u00e1n c\u00e1".equals(string)) {
            return this.r;
        }
        return this.G;
    }
}

