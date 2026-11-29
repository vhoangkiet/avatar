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

public final class hb
extends Form
implements CommandListener {
    private final Command A;
    private final ChoiceGroup x;
    private final TextField L = new TextField("T.gian chuyển map (ms):", String.valueOf(gX.aN), 5, 2);
    public hb() {
        super("Cài đặt Auto Ai Cập");
        String[] stringArray = new String[2];
        stringArray[0] = "Nhận đồ Pharaoh";
        stringArray[1] = "Bỏ đồ Pharaoh";
        this.x = new ChoiceGroup("Có nhận quà không?", 1, stringArray, null);
        this.A = new Command("Lưu", 4, 0);
        hb hb2 = this;
        hb2.append((Item)hb2.L);
        hb hb3 = this;
        hb3.append((Item)hb3.x);
        hb hb4 = this;
        hb4.addCommand(hb4.A);
        this.addCommand(new Command("Hủy", 7, 0));
        hb hb5 = this;
        hb5.setCommandListener(hb5);
        this.x.setSelectedIndex(gX.dK ? 1 : 0, true);
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.A) {
            gX.dK = this.x.isSelected(1);
            try {
                gX.aN = Long.parseLong(this.L.getString().trim());
            }
            catch (NumberFormatException numberFormatException) {}
            gX.ex();
            fL.K("Đã lưu cài đặt!");
        }
        fM.fJ();
    }

    public static void eQ() {
        fM.a((Displayable)new hb());
    }

}

