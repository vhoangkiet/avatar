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
        super("Cài đặt");
        ga.U(fW.b.q());
        this.e = new TextField("- Thời gian bắt đầu làm nhiệm vụ mỗi ngày (1-18 giờ)", String.valueOf(ga.jy), 2, 2);
        this.append((Item)this.e);
        this.f = new TextField("- Số lần làm mới nhiệm vụ (0,1,2)", String.valueOf(ga.jz), 1, 2);
        this.append((Item)this.f);
        this.g = new TextField("- Số nhiệm vụ làm", String.valueOf(ga.jA), 2, 2);
        this.append((Item)this.g);
        this.b = new ChoiceGroup("- Sử dụng lượng làm nhiệm vụ", 2, X, null);
        this.append((Item)this.b);
        this.c = new ChoiceGroup("- Làm xong nhiệm vụ", 1, ga.Y, null);
        this.append((Item)this.c);
        this.b.setSelectedIndex(0, ga.cv);
        this.b.setSelectedIndex(1, ga.cw);
        this.c.setSelectedIndex(ga.jB, true);
        this.s = new Command("Lưu", 4, 1);
        this.addCommand(this.s);
        this.addCommand(new Command("Trở lại", 2, 2));
        fY fY2 = this;
        fY2.setCommandListener(fY2);
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "Được dùng lượng khóa";
        stringArray[1] = "Được dùng lượng mở";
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
                fL.K(string + ". Chưa lưu cài đặt.");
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

