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

public final class ho
extends Form
implements CommandListener {
    private final ChoiceGroup E;
    private final TextField N;
    private final Command var_javax_microedition_lcdui_Command_D;
    private final ChoiceGroup var_javax_microedition_lcdui_ChoiceGroup_D;
    private final ChoiceGroup C;
    public ho() {
        super("Cài đặt Auto KC");
        String[] stringArray = new String[4];
        stringArray[0] = "Bán đá khi đầy rương";
        stringArray[1] = "Tự về chăm farm";
        stringArray[2] = "Tự bỏ KCX";
        stringArray[3] = "Tự bỏ NHB";
        this.C = new ChoiceGroup("Tùy chọn", 2, stringArray, null);
        this.append((Item)this.C);
        this.N = new TextField("T.gian về farm (phút):", String.valueOf(hk.lm), 4, 2);
        this.append((Item)this.N);
        String[] stringArray2 = new String[1];
        stringArray2[0] = "Thu hoạch đúng giờ";
        this.var_javax_microedition_lcdui_ChoiceGroup_D = new ChoiceGroup("Farm thông minh", 2, stringArray2, null);
        this.append((Item)this.var_javax_microedition_lcdui_ChoiceGroup_D);
        String[] stringArray3 = new String[7];
        stringArray3[0] = "Vàng";
        stringArray3[1] = "Trắng";
        stringArray3[2] = "Đỏ";
        stringArray3[3] = "Xanh lam";
        stringArray3[4] = "Xanh lá";
        stringArray3[5] = "Tím";
        stringArray3[6] = "Mặc định";
        this.E = new ChoiceGroup("Thứ tự ưu tiên", 1, stringArray3, null);
        this.append((Item)this.E);
        this.var_javax_microedition_lcdui_Command_D = new Command("Lưu", 4, 0);
        this.addCommand(this.var_javax_microedition_lcdui_Command_D);
        this.addCommand(new Command("Hủy", 7, 0));
        ho ho2 = this;
        ho2.setCommandListener(ho2);
        this.C.setSelectedIndex(0, hk.ei);
        this.C.setSelectedIndex(1, hk.ds);
        this.C.setSelectedIndex(2, hk.ej);
        this.C.setSelectedIndex(3, hk.ek);
        this.var_javax_microedition_lcdui_ChoiceGroup_D.setSelectedIndex(0, hk.dt);
        this.E.setSelectedIndex((int)hk.ca, true);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new ho());
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.var_javax_microedition_lcdui_Command_D) {
            hk.a(this.C.isSelected(0), this.C.isSelected(1), this.C.isSelected(2), this.C.isSelected(3), this.var_javax_microedition_lcdui_ChoiceGroup_D.isSelected(0), this.E.getSelectedIndex(), this.N.getString());
            fL.K("Đã lưu cài đặt!");
        }
        fM.fJ();
    }

}

