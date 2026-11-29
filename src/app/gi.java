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
        super("Cài đặt Auto Sự kiện");
        String[] stringArray = new String[3];
        stringArray[0] = "Theo cài đặt (*)";
        stringArray[1] = "Nhóm 1";
        stringArray[2] = "Nhóm 2";
        this.d = new ChoiceGroup("- Nuôi trồng theo nhóm nông sản", 1, stringArray, null);
        this.h = new TextField("- (*) Danh sách cây trồng (ID1:SL1, ID2:SL2,...)", gm.fO, 200, 0);
        this.i = new TextField("- (*) Danh sách vật nuôi (ID1:SL1, ID2:SL2,...)I", gm.fP, 200, 0);
        this.j = new TextField("- Đổi nhóm nông sản 1", String.valueOf(gm.kd), 5, 2);
        this.k = new TextField("- Đổi nhóm nông sản 2", String.valueOf(gm.ke), 5, 2);
        this.l = new TextField("- Đổi bằng xu", String.valueOf(gm.kf), 5, 2);
        this.m = new TextField("- Đổi bằng lượng", String.valueOf(gm.kg), 5, 2);
        this.n = new TextField("- Điểm danh (Có thể chat nhiều câu a/b/c, Để trống không điểm danh)", gm.fM, 300, 0);
        this.o = new TextField("- Danh sách món ăn (ID:SL,...) hoặc (ID1,ID2,...)", gm.fN, 300, 0);
        String[] stringArray2 = new String[2];
        stringArray2[0] = "Có";
        stringArray2[1] = "Không";
        this.e = new ChoiceGroup("- Tìm NPC sự kiện", 1, stringArray2, null);
        String[] stringArray3 = new String[2];
        stringArray3[0] = "Câu cá";
        stringArray3[1] = "Kim cương";
        this.f = new ChoiceGroup("- Hành động khi rảnh", 1, stringArray3, null);
        String[] stringArray4 = new String[7];
        stringArray4[0] = "Thu tim";
        stringArray4[1] = "Chăm em bé";
        stringArray4[2] = "Nâng cấp em bé";
        stringArray4[3] = "Ấp rồng";
        stringArray4[4] = "Luyện rồng";
        stringArray4[5] = "Giao đơn hàng";
        stringArray4[6] = "Đốt lò VQBD";
        this.g = new ChoiceGroup("- Tùy chọn", 2, stringArray4, null);
        this.t = new Command("Lưu", 4, 1);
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
        this.addCommand(new Command("Trở lại", 2, 2));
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

