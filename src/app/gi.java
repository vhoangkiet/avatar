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

public final class gi
extends Form
implements CommandListener {
    private final TextField n;
    private final TextField i;
    private final ChoiceGroup d;
    private final TextField h;
    private final ChoiceGroup e;
    private final TextField o;
    private final Command t;
    private final TextField m;
    private final ChoiceGroup g;
    private final TextField l;
    private final TextField k;
    private final TextField j;
    private final ChoiceGroup f;
    public gi() {
        super("C\u00e0i \u0111\u1eb7t Auto S\u1ef1 ki\u1ec7n");
        String[] stringArray = new String[3];
        stringArray[0] = "Theo c\u00e0i \u0111\u1eb7t (*)";
        stringArray[1] = "Nh\u00f3m 1";
        stringArray[2] = "Nh\u00f3m 2";
        this.d = new ChoiceGroup("- Nu\u00f4i tr\u1ed3ng theo nh\u00f3m n\u00f4ng s\u1ea3n", 1, stringArray, null);
        this.h = new TextField("- (*) Danh s\u00e1ch c\u00e2y tr\u1ed3ng (ID1:SL1, ID2:SL2,...)", gm.fO, 200, 0);
        this.i = new TextField("- (*) Danh s\u00e1ch v\u1eadt nu\u00f4i (ID1:SL1, ID2:SL2,...)I", gm.fP, 200, 0);
        this.j = new TextField("- \u0110\u1ed5i nh\u00f3m n\u00f4ng s\u1ea3n 1", String.valueOf(gm.kd), 5, 2);
        this.k = new TextField("- \u0110\u1ed5i nh\u00f3m n\u00f4ng s\u1ea3n 2", String.valueOf(gm.ke), 5, 2);
        this.l = new TextField("- \u0110\u1ed5i b\u1eb1ng xu", String.valueOf(gm.kf), 5, 2);
        this.m = new TextField("- \u0110\u1ed5i b\u1eb1ng l\u01b0\u1ee3ng", String.valueOf(gm.kg), 5, 2);
        this.n = new TextField("- \u0110i\u1ec3m danh (C\u00f3 th\u1ec3 chat nhi\u1ec1u c\u00e2u a/b/c, \u0110\u1ec3 tr\u1ed1ng kh\u00f4ng \u0111i\u1ec3m danh)", gm.fM, 300, 0);
        this.o = new TextField("- Danh s\u00e1ch m\u00f3n \u0103n (ID:SL,...) ho\u1eb7c (ID1,ID2,...)", gm.fN, 300, 0);
        String[] stringArray2 = new String[2];
        stringArray2[0] = "C\u00f3";
        stringArray2[1] = "Kh\u00f4ng";
        this.e = new ChoiceGroup("- T\u00ecm NPC s\u1ef1 ki\u1ec7n", 1, stringArray2, null);
        String[] stringArray3 = new String[2];
        stringArray3[0] = "C\u00e2u c\u00e1";
        stringArray3[1] = "Kim c\u01b0\u01a1ng";
        this.f = new ChoiceGroup("- H\u00e0nh \u0111\u1ed9ng khi r\u1ea3nh", 1, stringArray3, null);
        String[] stringArray4 = new String[7];
        stringArray4[0] = "Thu tim";
        stringArray4[1] = "Ch\u0103m em b\u00e9";
        stringArray4[2] = "N\u00e2ng c\u1ea5p em b\u00e9";
        stringArray4[3] = "\u1ea4p r\u1ed3ng";
        stringArray4[4] = "Luy\u1ec7n r\u1ed3ng";
        stringArray4[5] = "Giao \u0111\u01a1n h\u00e0ng";
        stringArray4[6] = "\u0110\u1ed1t l\u00f2 VQBD";
        this.g = new ChoiceGroup("- T\u00f9y ch\u1ecdn", 2, stringArray4, null);
        this.t = new Command("L\u01b0u", 4, 1);
        gi gi2 = this;
        gi2.append((Item)gi2.d);
        gi gi3 = this;
        gi3.append((Item)gi3.h);
        gi gi4 = this;
        gi4.append((Item)gi4.i);
        gi gi5 = this;
        gi5.append((Item)gi5.j);
        gi gi6 = this;
        gi6.append((Item)gi6.k);
        gi gi7 = this;
        gi7.append((Item)gi7.l);
        gi gi8 = this;
        gi8.append((Item)gi8.m);
        gi gi9 = this;
        gi9.append((Item)gi9.n);
        gi gi10 = this;
        gi10.append((Item)gi10.o);
        gi gi11 = this;
        gi11.append((Item)gi11.e);
        gi gi12 = this;
        gi12.append((Item)gi12.f);
        gi gi13 = this;
        gi13.append((Item)gi13.g);
        gi gi14 = this;
        gi14.addCommand(gi14.t);
        this.addCommand(new Command("Tr\u1edf l\u1ea1i", 2, 2));
        gi gi15 = this;
        gi15.setCommandListener(gi15);
        this.d.setSelectedIndex(gi.h(gm.kc, 3), true);
        this.e.setSelectedIndex(gi.h(gm.kh, 2), true);
        this.f.setSelectedIndex(gi.h(gm.ki, 2), true);
        for (int i2 = 0; i2 < gm.k.length; ++i2) {
            this.g.setSelectedIndex(i2, gm.k[i2]);
        }
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.t) {
            gm.kc = this.d.getSelectedIndex();
            gm.fO = this.h.getString().trim();
            gm.fP = this.i.getString().trim();
            gm.kd = gi.q(this.j.getString());
            gm.ke = gi.q(this.k.getString());
            gm.kf = gi.q(this.l.getString());
            gm.kg = gi.q(this.m.getString());
            gm.fM = this.n.getString().trim();
            gm.fN = this.o.getString().trim();
            gm.kh = this.e.getSelectedIndex();
            gm.ki = this.f.getSelectedIndex();
            boolean[] blArray = new boolean[gm.k.length];
            for (int i2 = 0; i2 < blArray.length; ++i2) {
                blArray[i2] = this.g.isSelected(i2);
            }
            gm.k = blArray;
            gm.aa(gf.a.q());
            if (gm.X()) {
                go.eQ();
                return;
            }
        }
        fM.fJ();
    }

    static int h(int n2, int n3) {
        if (n2 >= 0 && n2 < n3) {
            return n2;
        }
        return 0;
    }

    static int q(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    public static void eQ() {
        gm.U(gf.a.q());
        fM.a((Displayable)new gi());
    }
}

