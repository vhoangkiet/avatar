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

public final class hQ
extends Form
implements CommandListener {
    private final ChoiceGroup N;
    private final TextField ad;
    private final TextField aj;
    private static String[] ar;
    private final ChoiceGroup M;
    private final ChoiceGroup O;
    private static String[] au;
    private final Command P;
    private static String[] at;
    private final TextField af;
    private final ChoiceGroup L;
    private static String[] as;
    private final TextField ag;
    private final ChoiceGroup K;
    private final TextField ai;
    private final TextField ah;
    private static String[] av;
    private final boolean fb;
    private static String[] aw;
    private final TextField ae;
    public hQ(boolean bl2) {
        super("Cài đặt Auto Nhiệm vụ");
        int n2;
        hV.U(hO.a.q());
        this.fb = bl2;
        this.K = new ChoiceGroup("- Chức năng", 2, ar, null);
        this.append((Item)this.K);
        this.L = new ChoiceGroup("- Tùy chọn", 2, bl2 ? at : as, null);
        this.append((Item)this.L);
        this.M = new ChoiceGroup("- Nhiệm bán nông sản", 1, au, null);
        this.append((Item)this.M);
        if (bl2) {
            this.ad = null;
        } else {
            this.ad = new TextField("- Cây trồng dự phòng (id hoặc tên: 13,ớt,...)", hV.fV, 200, 0);
            this.append((Item)this.ad);
        }
        this.ae = new TextField("- DS Vật nuôi dự phòng (ID:SL)", hV.gz, 200, 0);
        this.append((Item)this.ae);
        this.af = new TextField("- Món ăn dự phòng (ID:SL,...) hoặc (id1,id2,...)", hV.fU, 200, 0);
        this.append((Item)this.af);
        if (bl2) {
            this.ag = null;
            this.ah = null;
        } else {
            this.ag = new TextField("- Bán NSDP khi số lượng (Nhập 0 = không bán) ", String.valueOf(hV.nw), 5, 2);
            this.append((Item)this.ag);
            this.ah = new TextField("- Số lượng bán (Nhập 0 = bán hết)", String.valueOf(hV.kn), 5, 2);
            this.append((Item)this.ah);
        }
        this.N = new ChoiceGroup("- Thời gian rảnh", 1, av, null);
        this.append((Item)this.N);
        this.O = new ChoiceGroup("- Khu cô giáo", 1, aw, null);
        this.append((Item)this.O);
        if (bl2) {
            this.ai = new TextField("- Số lần làm mới nhiệm vụ", String.valueOf(hV.jz), 3, 2);
            this.append((Item)this.ai);
        } else {
            this.ai = null;
        }
        this.aj = new TextField("** Hẹn giờ về chăm nông trại (phút)", String.valueOf(hV.lm), 5, 2);
        this.append((Item)this.aj);
        this.P = new Command("Lưu", 4, 1);
        this.addCommand(this.P);
        this.addCommand(new Command("Trở lại", 2, 2));
        hQ hQ2 = this;
        hQ2.setCommandListener(hQ2);
        for (n2 = 0; n2 < ar.length; ++n2) {
            this.K.setSelectedIndex(n2, hV.n[n2]);
        }
        for (n2 = 0; n2 < this.L.size(); ++n2) {
            this.L.setSelectedIndex(n2, hV.k[n2]);
        }
        this.M.setSelectedIndex(hQ.h(hV.nz, au.length), true);
        this.N.setSelectedIndex(hQ.h(hV.nx, av.length), true);
        this.O.setSelectedIndex(hQ.h(hV.ny, aw.length), true);
    }

    static {
        String[] stringArray = new String[7];
        stringArray[0] = "Thu tim";
        stringArray[1] = "Chăm em bé";
        stringArray[2] = "Nâng cấp em bé";
        stringArray[3] = "Ấp rồng";
        stringArray[4] = "Luyện rồng";
        stringArray[5] = "Giao đơn hàng";
        stringArray[6] = "Đốt lò VQBĐ";
        ar = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "Nấu nhanh bằng lượng";
        stringArray2[1] = "Bán nông sản nhiệm vụ dư (Tổng số nông sản >= 32000 sẽ bán tương ứng)";
        stringArray2[2] = "Quay số acc Level 1 (Mảnh cú)";
        as = stringArray2;
        String[] stringArray3 = new String[2];
        stringArray3[0] = "Nấu nhanh bằng lượng";
        stringArray3[1] = "Bán nông sản nhiệm vụ dư (Tổng số nông sản >= 32000 sẽ bán tương ứng)";
        at = stringArray3;
        String[] stringArray4 = new String[2];
        stringArray4[0] = "Không làm";
        stringArray4[1] = "Tự động tính toán và bán món ăn, nông sản cây trồng";
        au = stringArray4;
        String[] stringArray5 = new String[4];
        stringArray5[0] = "Câu cá";
        stringArray5[1] = "Kim cương";
        stringArray5[2] = "Đợi ở khu nhà ở";
        stringArray5[3] = "Thần Tài";
        av = stringArray5;
        String[] stringArray6 = new String[2];
        stringArray6[0] = "Khu trống đầu tiên";
        stringArray6[1] = "Ngẫu nhiên";
        aw = stringArray6;
    }

    public static void jD() {
        fM.a((Displayable)new hQ(true));
    }

    public static void jC() {
        fM.a((Displayable)new hQ(false));
    }

    static int a(TextField textField, int n2) {
        if (textField == null) {
            return n2;
        }
        try {
            return Integer.parseInt(textField.getString().trim());
        }
        catch (Exception exception) {
            return n2;
        }
    }

    public void commandAction(Command command, Displayable displayable) {
        if (command == this.P) {
            int n2;
            for (n2 = 0; n2 < ar.length; ++n2) {
                hV.n[n2] = this.K.isSelected(n2);
            }
            for (n2 = 0; n2 < this.L.size(); ++n2) {
                hV.k[n2] = this.L.isSelected(n2);
            }
            hV.nz = this.M.getSelectedIndex();
            if (!this.fb) {
                hV.fV = this.ad.getString().trim();
                hV.nw = hQ.a(this.ag, hV.nw);
                hV.kn = hQ.a(this.ah, hV.kn);
            } else {
                hV.jz = hQ.a(this.ai, hV.jz);
            }
            hV.gz = this.ae.getString().trim();
            hV.fU = this.af.getString().trim();
            hV.nx = this.N.getSelectedIndex();
            hV.ny = this.O.getSelectedIndex();
            hV.lm = hQ.a(this.aj, hV.lm);
            hV.h(hO.a.q());
        }
        fM.fJ();
    }

    static int h(int n2, int n3) {
        if (n2 >= 0 && n2 < n3) {
            return n2;
        }
        return 0;
    }
}

