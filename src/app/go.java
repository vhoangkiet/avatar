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

public final class go
extends Form
implements CommandListener {
    private final TextField p = new TextField("- Th\u1eddi gian (gi\u1edd) b\u1eaft \u0111\u1ea7u t\u00ecm (0 - 23) c\u00f3 th\u1ec3 nh\u1eadp nhi\u1ec1u gi\u1edd (6,11,19)", gp.fQ, 200, 0);
    private final TextField r;
    private final ChoiceGroup h;
    private final TextField q = new TextField("- T\u00ean NPC (NPC 1/NPC 2)", gp.fR, 200, 0);
    private final TextField t;
    private final TextField var_javax_microedition_lcdui_TextField_u;
    private final Command var_javax_microedition_lcdui_Command_u;
    private final TextField v;
    private final TextField s;
    public go() {
        super("C\u00e0i \u0111\u1eb7t Auto T\u00ecm NPC");
        this.r = new TextField("- Danh s\u00e1ch Map ID", gp.fS, 200, 0);
        this.s = new TextField("- T\u1eeb khu", String.valueOf(gp.jU), 10, 2);
        this.t = new TextField("- \u0111\u1ebfn khu", String.valueOf(gp.jV), 10, 2);
        String[] stringArray = new String[2];
        stringArray[0] = "Nh\u1eadn qu\u00e0";
        stringArray[1] = "\u0110\u00e1nh";
        this.h = new ChoiceGroup("- T\u01b0\u01a1ng t\u00e1c NPC", 2, stringArray, null);
        this.var_javax_microedition_lcdui_TextField_u = new TextField("- L\u1ecdc th\u00f4ng b\u00e1o d\u1eebng t\u00ecm NPC (Kh\u00f4ng d\u1ea5u)", gp.fT, 300, 0);
        this.v = new TextField("- S\u1ed1 l\u1ea7n \u0111\u00e1nh", String.valueOf(gp.kj), 10, 2);
        this.var_javax_microedition_lcdui_Command_u = new Command("L\u01b0u", 4, 1);
        go go2 = this;
        go2.append((Item)go2.p);
        go go3 = this;
        go3.append((Item)go3.q);
        go go4 = this;
        go4.append((Item)go4.r);
        go go5 = this;
        go5.append((Item)go5.s);
        go go6 = this;
        go6.append((Item)go6.t);
        go go7 = this;
        go7.append((Item)go7.h);
        go go8 = this;
        go8.append((Item)go8.var_javax_microedition_lcdui_TextField_u);
        go go9 = this;
        go9.append((Item)go9.v);
        go go10 = this;
        go10.addCommand(go10.var_javax_microedition_lcdui_Command_u);
        this.addCommand(new Command("Tr\u1edf l\u1ea1i", 2, 2));
        go go11 = this;
        go11.setCommandListener(go11);
        this.h.setSelectedIndex(0, gp.l[0]);
        this.h.setSelectedIndex(1, gp.l[1]);
    }

    static {
    }

    public static void eQ() {
        gp.dl();
        fM.a((Displayable)new go());
    }

    static int f(String string, int n2) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return n2;
        }
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.var_javax_microedition_lcdui_Command_u) {
            gp.fQ = this.p.getString().trim();
            gp.fR = this.q.getString().trim();
            gp.fS = this.r.getString().trim();
            gp.jU = go.f(this.s.getString(), 0);
            gp.jV = go.f(this.t.getString(), 10);
            boolean[] blArray = new boolean[2];
            blArray[0] = this.h.isSelected(0);
            blArray[1] = this.h.isSelected(1);
            gp.l = blArray;
            gp.fT = this.var_javax_microedition_lcdui_TextField_u.getString().trim();
            gp.kj = go.f(this.v.getString(), 250);
            gp.ex();
        }
        fM.fJ();
    }

}

