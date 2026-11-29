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
import javax.microedition.lcdui.TextField;

public final class hM
extends Form
implements CommandListener {
    private final TextField ac;
    private final ChoiceGroup J;
    private final Command O;
    private final TextField Z = new TextField("Danh sách cần tìm:", hJ.fR, 1024, 0);
    private final ChoiceGroup I;
    private final ChoiceGroup H;
    private final TextField aa = new TextField("Khu bắt đầu:", String.valueOf(hJ.mo), 3, 2);
    private final TextField ab = new TextField("Khu kết thúc:", String.valueOf(hJ.mF), 3, 2);
    public hM() {
        super("Cài đặt tìm IG");
        String[] stringArray = new String[2];
        stringArray[0] = "Tất cả map TP";
        stringArray[1] = "Tự cài đặt map";
        this.H = new ChoiceGroup("Cài đặt chuyển map", 1, stringArray, null);
        this.ac = new TextField("Danh sách ID map:", hJ.gl, 1024, 0);
        String[] stringArray2 = new String[4];
        stringArray2[0] = "Bỏ qua khu đầy";
        stringArray2[1] = "Tự điểm danh ở CV";
        stringArray2[2] = "Tự bật Auto dùng VP";
        stringArray2[3] = "Đánh NPC";
        this.I = new ChoiceGroup("Tùy chọn", 2, stringArray2, null);
        String[] stringArray3 = new String[3];
        stringArray3[0] = "Tắt Auto";
        stringArray3[1] = "Bật Auto Fish";
        stringArray3[2] = "Bật Auto KC";
        this.J = new ChoiceGroup("Sau khi nhận đủ quà", 1, stringArray3, null);
        this.O = new Command("Save", 4, 0);
        hM hM2 = this;
        hM2.append((Item)hM2.Z);
        hM hM3 = this;
        hM3.append((Item)hM3.aa);
        hM hM4 = this;
        hM4.append((Item)hM4.ab);
        hM hM5 = this;
        hM5.append((Item)hM5.H);
        hM hM6 = this;
        hM6.append((Item)hM6.ac);
        hM hM7 = this;
        hM7.append((Item)hM7.I);
        hM hM8 = this;
        hM8.append((Item)hM8.J);
        this.append("- HD: Mỗi nhân vật hoặc map cách nhau dấu phẩy ,");
        hM hM9 = this;
        hM9.addCommand(hM9.O);
        this.addCommand(new Command("Cancel", 7, 0));
        hM hM10 = this;
        hM10.setCommandListener(hM10);
        this.I.setSelectedIndex(0, hJ.eK);
        this.I.setSelectedIndex(1, hJ.eL);
        this.I.setSelectedIndex(2, hJ.eM);
        this.I.setSelectedIndex(3, hJ.eN);
        this.J.setSelectedIndex(hJ.mH, true);
        this.H.setSelectedIndex(hJ.mG, true);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new hM());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.O) {
            try {
                String string = this.Z.getString().trim();
                int n2 = Integer.parseInt(this.aa.getString().trim());
                int n3 = Integer.parseInt(this.ab.getString().trim());
                hJ.fR = string;
                hJ.mo = n2;
                hJ.mF = n3;
                hJ.eK = this.I.isSelected(0);
                hJ.eL = this.I.isSelected(1);
                hJ.eM = this.I.isSelected(2);
                hJ.eN = this.I.isSelected(3);
                hJ.mH = this.J.getSelectedIndex();
                hJ.mG = this.H.getSelectedIndex();
                hJ.gl = fy.e(this.ac.getString().trim());
                hJ.ex();
                fM.fJ();
                fL.K("Lưu cài đặt thành công");
                return;
            }
            catch (NumberFormatException numberFormatException) {
                fM.a((Displayable)new Alert("Lỗi", "Có lỗi xảy ra. Hãy xem lại cài đặt!", null, AlertType.ERROR));
                return;
            }
        }
        fM.fJ();
    }

}

