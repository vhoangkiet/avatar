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
 */
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;

public final class hd
extends Form
implements CommandListener {
    private final Command B;
    private final ChoiceGroup z;
    private final ChoiceGroup y;
    public hd() {
        super("Cài đặt chăm farm bạn bè");
        String[] stringArray = new String[4];
        stringArray[0] = "Tưới nước";
        stringArray[1] = "Diệt sâu";
        stringArray[2] = "Diệt cỏ";
        stringArray[3] = "Bón phân";
        this.y = new ChoiceGroup("Chăm sóc cây trồng", 2, stringArray, null);
        String[] stringArray2 = new String[4];
        stringArray2[0] = "Cho ăn";
        stringArray2[1] = "Chữa bệnh cúm";
        stringArray2[2] = "Chữa bệnh tiêu chảy";
        stringArray2[3] = "Bơm thuốc bổ";
        this.z = new ChoiceGroup("Chăm sóc vật nuôi", 2, stringArray2, null);
        this.B = new Command("Lưu", 4, 0);
        hd hd2 = this;
        hd2.append((Item)hd2.y);
        hd hd3 = this;
        hd3.append((Item)hd3.z);
        this.append("Lưu ý: nếu lái buôn hỗ trợ đang được kích hoạt. Bạn cần đăng xuất ra và đăng nhập lại mới có thể chăm farm bạn bè!");
        hd hd4 = this;
        hd4.addCommand(hd4.B);
        this.addCommand(new Command("Hủy", 7, 0));
        hd hd5 = this;
        hd5.setCommandListener(hd5);
        this.y.setSelectedIndex(0, gY.dM);
        this.y.setSelectedIndex(1, gY.dN);
        this.y.setSelectedIndex(2, gY.dO);
        this.y.setSelectedIndex(3, gY.dP);
        this.z.setSelectedIndex(0, gY.dQ);
        this.z.setSelectedIndex(1, gY.dR);
        this.z.setSelectedIndex(2, gY.dS);
        this.z.setSelectedIndex(3, gY.dT);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new hd());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.B) {
            gY.dM = this.y.isSelected(0);
            gY.dN = this.y.isSelected(1);
            gY.dO = this.y.isSelected(2);
            gY.dP = this.y.isSelected(3);
            gY.dQ = this.z.isSelected(0);
            gY.dR = this.z.isSelected(1);
            gY.dS = this.z.isSelected(2);
            gY.dT = this.z.isSelected(3);
            gY.ex();
            fL.K("Đã lưu cài đặt!");
        }
        fM.fJ();
    }
}

