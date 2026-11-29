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
    private final TextField I = new TextField("Xu khởi điểm:", String.valueOf((int)gQ.a), 10, 2);
    private final StringItem a;
    private final Command z;
    private final TextField J = new TextField("Tỷ lệ nhân tiền cược:", String.valueOf(gQ.b), 10, 0);
    private final TextField K = new TextField("Thử tính số lần thua liên tiếp:", "10", 2, 2);
    public gW() {
        super("Cài đặt Auto TX");
        this.a = new StringItem("KQ thử tính toán:", gQ.a(gQ.a, gQ.b, 10));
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
                        fM.a((Displayable)new Alert("Lỗi", "Tỷ lệ nhân ko hợp lệ!", null, AlertType.ERROR));
                        return;
                    }
                } else {
                    fM.a((Displayable)new Alert("Lỗi", "Xu cược ko hợp lệ!", null, AlertType.ERROR));
                    return;
                }
                gQ.a = f2;
                gQ.b = f3;
                gQ.ex();
                fL.K("Lưu cài đặt thành công");
            }
            catch (Exception exception) {
                fM.a((Displayable)new Alert("Lỗi", "Có lỗi xảy ra. Hãy xem lại cài đặt!", null, AlertType.ERROR));
                return;
            }
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new gW());
    }
}

