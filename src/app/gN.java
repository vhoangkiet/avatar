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
 *  javax.microedition.lcdui.ItemStateListener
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
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.TextField;

public final class gN
extends Form
implements CommandListener,
ItemStateListener {
    private final Command w;
    private final TextField D;
    private final TextField G;
    private final ChoiceGroup q;
    private final ChoiceGroup p;
    private final ChoiceGroup o;
    private final ChoiceGroup r;
    private final TextField F;
    private final TextField E;
    private final ChoiceGroup n;
    public gN() {
        super("Cài đặt Auto Fish");
        String[] stringArray = new String[3];
        stringArray[0] = "Cá rô, chép vàng, lòng tong";
        stringArray[1] = "Cá lóc, cá nóc, cua";
        stringArray[2] = "Cá mập, chim, đuối, ngựa";
        this.n = new ChoiceGroup("Chọn map câu cá", 1, stringArray, null);
        String[] stringArray2 = new String[3];
        stringArray2[0] = "Tự mua vé câu";
        stringArray2[1] = "Về chăm farm";
        stringArray2[2] = "Bán kim cương xanh";
        this.o = new ChoiceGroup("Tùy chọn", 2, stringArray2, null);
        this.D = new TextField("T.gian về farm (phút):", String.valueOf(gK.lm), 4, 2);
        String[] stringArray3 = new String[1];
        stringArray3[0] = "Thu hoạch đúng giờ";
        this.p = new ChoiceGroup("Farm thông minh", 2, stringArray3, null);
        this.E = new TextField("Bán KCX khi đạt số lượng:", String.valueOf(gK.ln), 3, 2);
        String[] stringArray4 = new String[4];
        stringArray4[0] = "Không tự mua";
        stringArray4[1] = "Mua cần VIP";
        stringArray4[2] = "Mua cần Sắt";
        stringArray4[3] = "Mua cần Tre";
        this.q = new ChoiceGroup("Tự mua cần câu?", 1, stringArray4, null);
        this.F = new TextField("Số mồi câu mua 1 lần (100 = mua đầy rương):", String.valueOf(gK.lo), 3, 2);
        String[] stringArray5 = new String[3];
        stringArray5[0] = "Bán tại chỗ";
        stringArray5[1] = "Bán khu sinh thái";
        stringArray5[2] = "Bỏ cá";
        this.r = new ChoiceGroup("Cài đặt bán cá", 1, stringArray5, null);
        this.G = new TextField("Ngoại trừ:", gK.gd, 1024, 0);
        this.n.setSelectedIndex((int)gK.bV, true);
        this.q.setSelectedIndex((int)gK.bX, true);
        this.r.setSelectedIndex((int)gK.bW, true);
        this.o.setSelectedIndex(0, gK.dq);
        this.o.setSelectedIndex(1, gK.ds);
        this.o.setSelectedIndex(2, gK.dr);
        this.p.setSelectedIndex(0, gK.dt);
        this.gp();
        this.w = new Command("Save", 4, 0);
        this.addCommand(this.w);
        this.addCommand(new Command("Cancel", 3, 0));
        gN gN2 = this;
        gN2.setCommandListener(gN2);
        gN gN3 = this;
        gN3.setItemStateListener(gN3);
    }

    static {
    }

    public static void eQ() {
        fM.a((Displayable)new gN());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.w) {
            try {
                gK.bV = (byte)this.n.getSelectedIndex();
                gK.bX = (byte)this.q.getSelectedIndex();
                gK.bW = (byte)this.r.getSelectedIndex();
                gK.gd = this.G.getString().trim();
                gK.dq = this.o.isSelected(0);
                gK.ds = this.o.isSelected(1);
                gK.dr = this.o.isSelected(2);
                gK.lm = Integer.parseInt(this.D.getString().trim());
                gK.ln = Integer.parseInt(this.E.getString().trim());
                gK.dt = true;
                gK.lo = Math.max(1, Math.min(100, Integer.parseInt(this.F.getString().trim())));
                gK.gK_a().aH = (long)gK.lm * 60000L;
                gK.gK_a().ap = 0L;
                gK.am();
                fL.K("Lưu cài đặt thành công");
            }
            catch (Exception exception) {
                fM.a((Displayable)new Alert("Lỗi", "Có lỗi xảy ra. Hãy xem lại cài đặt!", null, AlertType.ERROR));
                return;
            }
        }
        fM.fJ();
    }

    public static String[] a(boolean bl2, boolean bl3, boolean bl4) {
        String[] stringArray = new String[9];
        stringArray[0] = "Chọn map câu cá";
        stringArray[1] = "Tùy chọn";
        stringArray[2] = "T.gian về farm (phút):";
        stringArray[3] = "Farm thông minh";
        stringArray[4] = "Bán KCX khi đạt số lượng:";
        stringArray[5] = "Tự mua cần câu?";
        stringArray[6] = "Số mồi câu mua 1 lần (100 = mua đầy rương):";
        stringArray[7] = "Cài đặt bán cá";
        stringArray[8] = "Ngoại trừ:";
        String[] stringArray2 = stringArray;
        boolean[] blArray = new boolean[9];
        blArray[0] = true;
        blArray[1] = true;
        blArray[2] = bl2;
        blArray[3] = bl2;
        blArray[4] = bl3;
        blArray[5] = true;
        blArray[6] = true;
        blArray[7] = true;
        blArray[8] = bl4;
        boolean[] blArray2 = blArray;
        int n2 = 0;
        for (int i2 = 0; i2 < blArray2.length; ++i2) {
            if (!blArray2[i2]) continue;
            ++n2;
        }
        String[] stringArray3 = new String[n2];
        n2 = 0;
        for (int i3 = 0; i3 < blArray2.length; ++i3) {
            if (!blArray2[i3]) continue;
            stringArray3[n2++] = stringArray2[i3];
        }
        return stringArray3;
    }

    public final void itemStateChanged(Item item) {
        if (item == this.o || item == this.r) {
            this.gp();
        }
    }

    private void gp() {
        String[] stringArray = gN.a(this.o.isSelected(1), this.o.isSelected(2), this.r.getSelectedIndex() == 2);
        this.deleteAll();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            gN gN2 = this;
            gN2.append(gN2.a(stringArray[i2]));
        }
    }

    private Item a(String string) {
        if ("Chọn map câu cá".equals(string)) {
            return this.n;
        }
        if ("Tùy chọn".equals(string)) {
            return this.o;
        }
        if ("T.gian về farm (phút):".equals(string)) {
            return this.D;
        }
        if ("Farm thông minh".equals(string)) {
            return this.p;
        }
        if ("Bán KCX khi đạt số lượng:".equals(string)) {
            return this.E;
        }
        if ("Tự mua cần câu?".equals(string)) {
            return this.q;
        }
        if ("Số mồi câu mua 1 lần (100 = mua đầy rương):".equals(string)) {
            return this.F;
        }
        if ("Cài đặt bán cá".equals(string)) {
            return this.r;
        }
        return this.G;
    }
}

