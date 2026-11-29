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
 *  javax.microedition.lcdui.ItemStateListener
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemStateListener;
import javax.microedition.lcdui.TextField;

public final class gB
extends Form
implements CommandListener,
ItemStateListener {
    private final ChoiceGroup l;
    private final ChoiceGroup j;
    private final TextField y;
    private final TextField A;
    private final TextField x;
    private final ChoiceGroup i;
    private final TextField B;
    private final Command v;
    private final TextField w;
    private final ChoiceGroup k;
    private final ChoiceGroup m;
    private final TextField C;
    private final TextField z;

    public gB() {
        super("Cài đặt Auto Farm");
        String[] stringArray = new String[2];
        stringArray[0] = "Lái buôn hỗ trợ";
        stringArray[1] = "Farm bình thường";
        this.i = new ChoiceGroup("Cơ chế Auto", 1, stringArray, null);
        this.append((Item)this.i);
        this.w = new TextField("Món ăn dự bị (id1,id2,..)", gr.f_fU, 1024, 0);
        this.append((Item)this.w);
        this.x = new TextField("Cây trồng dự bị (id1,id2,..)", gr.fV, 1024, 0);
        this.append((Item)this.x);
        this.y = new TextField("Thay thế cây khi đạt số lượng:", String.valueOf(gr.kk), 5, 2);
        this.append((Item)this.y);
        this.z = new TextField("Bán nông sản: -1 (all) or (id1,id2,...)", gr.fW, 1024, 0);
        this.append((Item)this.z);
        this.A = new TextField("Bán nông sản khi đạt số lượng:", String.valueOf(gr.kl), 5, 2);
        this.append((Item)this.A);
        this.B = new TextField("Số lượng nông sản khi bán:", String.valueOf(gr.kn), 5, 2);
        this.append((Item)this.B);
        String[] stringArray2 = new String[6];
        stringArray2[0] = "Báo danh hàng ngày";
        stringArray2[1] = "Nâng cấp cây khế";
        stringArray2[2] = "Nhiệm vụ ấp rồng";
        stringArray2[3] = "Nhiệm vụ luyện rồng";
        stringArray2[4] = "Giao đơn hàng";
        stringArray2[5] = "Ko tự mua (hạt giống/vật nuôi) dùng lượng";
        this.j = new ChoiceGroup("Tùy chọn", 2, stringArray2, null);
        this.append((Item)this.j);
        this.C = new TextField("Nâng cây khế đến cấp:", String.valueOf(gr.km), 2, 2);
        this.append((Item)this.C);
        String[] stringArray3 = new String[4];
        stringArray3[0] = "Thu hoạch tim";
        stringArray3[1] = "Cho em bé ăn";
        stringArray3[2] = "Mua sữa lượng khi ko đủ NS";
        stringArray3[3] = "Nâng cấp em bé";
        this.k = new ChoiceGroup("Chức năng vợ chồng", 2, stringArray3, null);
        this.append((Item)this.k);
        String[] stringArray4 = new String[3];
        stringArray4[0] = "Cá";
        stringArray4[1] = "Rùa";
        stringArray4[2] = "Không";
        this.l = new ChoiceGroup("Bổ sung hồ cá nếu chưa full", 1, stringArray4, null);
        this.append((Item)this.l);
        String[] stringArray5 = new String[4];
        stringArray5[0] = "Gà";
        stringArray5[1] = "Vịt";
        stringArray5[2] = "Heo";
        stringArray5[3] = "Không";
        this.m = new ChoiceGroup("Bổ sung vật nuôi nếu chưa full", 1, stringArray5, null);
        this.append((Item)this.m);
        this.v = new Command("Save", 4, 0);
        this.addCommand(this.v);
        this.addCommand(new Command("Cancel", 7, 0));
        gB gB2 = this;
        gB2.setCommandListener(gB2);
        gB gB3 = this;
        gB3.setItemStateListener(gB3);
        this.i.setSelectedIndex((int)gr.bR, true);
        this.l.setSelectedIndex((int)gr.var_byte_bS, true);
        this.m.setSelectedIndex((int)gr.bT, true);
        this.j.setSelectedIndex(0, gr.cJ);
        this.j.setSelectedIndex(1, gr.cL);
        this.j.setSelectedIndex(2, gr.cP);
        this.j.setSelectedIndex(3, gr.cQ);
        this.j.setSelectedIndex(4, gr.cR);
        this.j.setSelectedIndex(5, gr.cS);
        this.k.setSelectedIndex(0, gr.cK);
        this.k.setSelectedIndex(1, gr.cM);
        this.k.setSelectedIndex(2, gr.cN);
        this.k.setSelectedIndex(3, gr.cO);
    }

    static {
    }

    public final void itemStateChanged(Item item) {
        if (item == this.k) {
            if (this.k.isSelected(3) && !this.k.isSelected(1)) {
                this.k.setSelectedIndex(1, true);
                return;
            }
            if (!this.k.isSelected(1) && this.k.isSelected(2)) {
                this.k.setSelectedIndex(2, false);
            }
        }
    }

    public static void eQ() {
        gr.dl();
        fM.a((Displayable)new gB());
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.v) {
            gr.bR = (byte)this.i.getSelectedIndex();
            gr.f_fU = this.w.getString().trim();
            try {
                gr.kk = Integer.parseInt(this.y.getString().trim());
            }
            catch (NumberFormatException numberFormatException) {
                gr.kk = 30000;
            }
            gr.fV = gr.q(this.x.getString().trim());
            String string = this.z.getString().trim();
            gr.fW = string.equals("-1") ? string : gr.q(string);
            try {
                gr.kl = Integer.parseInt(this.A.getString().trim());
                if (gr.kl > 32000) {
                    gr.kl = 32000;
                }
            }
            catch (NumberFormatException numberFormatException) {
                gr.kl = 32000;
            }
            try {
                gr.kn = Integer.parseInt(this.B.getString().trim());
            }
            catch (NumberFormatException numberFormatException) {
                gr.kn = 0;
            }
            gr.var_byte_bS = (byte)this.l.getSelectedIndex();
            gr.bT = (byte)this.m.getSelectedIndex();
            gr.cJ = this.j.isSelected(0);
            gr.cL = this.j.isSelected(1);
            gr.cP = this.j.isSelected(2);
            gr.cQ = this.j.isSelected(3);
            gr.cR = this.j.isSelected(4);
            gr.cS = this.j.isSelected(5);
            gr.cK = this.k.isSelected(0);
            gr.cN = this.k.isSelected(2);
            gr.cO = this.k.isSelected(3);
            gr.cM = gr.cO || this.k.isSelected(1);
            try {
                gr.km = Integer.parseInt(this.C.getString().trim());
                if (gr.km < 0 || gr.km > 50) {
                    gr.km = 50;
                }
            }
            catch (NumberFormatException numberFormatException) {
                gr.km = 50;
            }
            gr.ex();
            fL.K("Lưu cài đặt thành công");
        }
        fM.fJ();
    }
}

