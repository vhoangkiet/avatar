package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Alert
 *  javax.microedition.lcdui.AlertType
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.ItemStateListener
 *  javax.microedition.lcdui.StringItem
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;

public final class gW
extends Form
implements CommandListener,
ItemStateListener {
    private final TextField I = new TextField("Xu kh\u1edfi \u0111i\u1ec3m:", String.valueOf((int)gQ.a), 10, 2);
    private final StringItem a;
    private final Command z;
    private final TextField J = new TextField("T\u1ef7 l\u1ec7 nh\u00e2n ti\u1ec1n c\u01b0\u1ee3c:", String.valueOf(gQ.b), 10, 0);
    private final TextField K = new TextField("Th\u1eed t\u00ednh s\u1ed1 l\u1ea7n thua li\u00ean ti\u1ebfp:", "10", 2, 2);
    public gW() {
        super("C\u00e0i \u0111\u1eb7t Auto TX");
        this.a = new StringItem("KQ th\u1eed t\u00ednh to\u00e1n:", gQ.a(gQ.a, gQ.b, 10));
        this.z = new Command("Save", 4, 0);
        gW gW2 = this;
        gW2.append((Item)gW2.I);
        gW gW3 = this;
        gW3.append((Item)gW3.J);
        gW gW4 = this;
        gW4.append((Item)gW4.K);
        gW gW5 = this;
        gW5.append((Item)gW5.a);
        gW gW6 = this;
        gW6.addCommand(gW6.z);
        this.addCommand(new Command("Cancel", 7, 0));
        gW gW7 = this;
        gW7.setCommandListener(gW7);
        gW gW8 = this;
        gW8.setItemStateListener(gW8);
    }

    static {
    }

    public final void itemStateChanged(Item item) {
        if (item == this.I || item == this.J || item == this.K) {
            try {
                float f2 = Integer.parseInt(this.I.getString().trim());
                float f3 = Float.parseFloat(this.J.getString().trim());
                int n2 = Integer.parseInt(this.K.getString().trim());
                if (f2 >= 1000.0f && f3 >= 1.0f) {
                    this.a.setText(gQ.a(f2, f3, n2));
                }
                return;
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.z) {
            try {
                float f2 = Integer.parseInt(this.I.getString().trim());
                float f3 = Float.parseFloat(this.J.getString().trim());
                if (!(f2 < 1000.0f) && !(f2 > 3.0E7f)) {
                    if (f3 < 1.0f) {
                        fM.a((Displayable)new Alert("L\u1ed7i", "T\u1ef7 l\u1ec7 nh\u00e2n ko h\u1ee3p l\u1ec7!", null, AlertType.ERROR));
                        return;
                    }
                } else {
                    fM.a((Displayable)new Alert("L\u1ed7i", "Xu c\u01b0\u1ee3c ko h\u1ee3p l\u1ec7!", null, AlertType.ERROR));
                    return;
                }
                gQ.a = f2;
                gQ.b = f3;
                gQ.ex();
                fL.K("L\u01b0u c\u00e0i \u0111\u1eb7t th\u00e0nh c\u00f4ng");
            }
            catch (Exception exception) {
                fM.a((Displayable)new Alert("L\u1ed7i", "C\u00f3 l\u1ed7i x\u1ea3y ra. H\u00e3y xem l\u1ea1i c\u00e0i \u0111\u1eb7t!", null, AlertType.ERROR));
                return;
            }
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new gW());
    }
}

