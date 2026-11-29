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

public final class fY
extends Form
implements CommandListener {
    private final TextField e;
    private final TextField f;
    private final ChoiceGroup c;
    private static String[] X;
    private final ChoiceGroup b;
    private final Command s;
    private final TextField g;
    public fY() {
        super("C\u00e0i \u0111\u1eb7t");
        ga.U(fW.b.q());
        this.e = new TextField("- Th\u1eddi gian b\u1eaft \u0111\u1ea7u l\u00e0m nhi\u1ec7m v\u1ee5 m\u1ed7i ng\u00e0y (1-18 gi\u1edd)", String.valueOf(ga.jy), 2, 2);
        this.append((Item)this.e);
        this.f = new TextField("- S\u1ed1 l\u1ea7n l\u00e0m m\u1edbi nhi\u1ec7m v\u1ee5 (0,1,2)", String.valueOf(ga.jz), 1, 2);
        this.append((Item)this.f);
        this.g = new TextField("- S\u1ed1 nhi\u1ec7m v\u1ee5 l\u00e0m", String.valueOf(ga.jA), 2, 2);
        this.append((Item)this.g);
        this.b = new ChoiceGroup("- S\u1eed d\u1ee5ng l\u01b0\u1ee3ng l\u00e0m nhi\u1ec7m v\u1ee5", 2, X, null);
        this.append((Item)this.b);
        this.c = new ChoiceGroup("- L\u00e0m xong nhi\u1ec7m v\u1ee5", 1, ga.Y, null);
        this.append((Item)this.c);
        this.b.setSelectedIndex(0, ga.cv);
        this.b.setSelectedIndex(1, ga.cw);
        this.c.setSelectedIndex(ga.jB, true);
        this.s = new Command("L\u01b0u", 4, 1);
        this.addCommand(this.s);
        this.addCommand(new Command("Tr\u1edf l\u1ea1i", 2, 2));
        fY fY2 = this;
        fY2.setCommandListener(fY2);
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "\u0110\u01b0\u1ee3c d\u00f9ng l\u01b0\u1ee3ng kh\u00f3a";
        stringArray[1] = "\u0110\u01b0\u1ee3c d\u00f9ng l\u01b0\u1ee3ng m\u1edf";
        X = stringArray;
    }

    public static void eQ() {
        fM.a((Displayable)new fY());
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.s) {
            String string = ga.c(this.e.getString(), this.f.getString(), this.g.getString());
            if (string != null) {
                fM.fJ();
                fL.K(string + ". Ch\u01b0a l\u01b0u c\u00e0i \u0111\u1eb7t.");
                return;
            }
            ga.jy = ga.l(this.e.getString());
            ga.jz = ga.l(this.f.getString());
            ga.jA = ga.l(this.g.getString());
            ga.cv = this.b.isSelected(0);
            ga.cw = this.b.isSelected(1);
            ga.jB = this.c.getSelectedIndex();
            ga.h(fW.b.q());
        }
        fM.fJ();
    }

}

