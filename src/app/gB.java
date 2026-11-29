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
        super("C\u00e0i \u0111\u1eb7t Auto Farm");
        String[] stringArray = new String[2];
        stringArray[0] = "L\u00e1i bu\u00f4n h\u1ed7 tr\u1ee3";
        stringArray[1] = "Farm b\u00ecnh th\u01b0\u1eddng";
        this.i = new ChoiceGroup("C\u01a1 ch\u1ebf Auto", 1, stringArray, null);
        this.append((Item)this.i);
        this.w = new TextField("M\u00f3n \u0103n d\u1ef1 b\u1ecb (id1,id2,..)", gr.f_fU, 1024, 0);
        this.append((Item)this.w);
        this.x = new TextField("C\u00e2y tr\u1ed3ng d\u1ef1 b\u1ecb (id1,id2,..)", gr.fV, 1024, 0);
        this.append((Item)this.x);
        this.y = new TextField("Thay th\u1ebf c\u00e2y khi \u0111\u1ea1t s\u1ed1 l\u01b0\u1ee3ng:", String.valueOf(gr.kk), 5, 2);
        this.append((Item)this.y);
        this.z = new TextField("B\u00e1n n\u00f4ng s\u1ea3n: -1 (all) or (id1,id2,...)", gr.fW, 1024, 0);
        this.append((Item)this.z);
        this.A = new TextField("B\u00e1n n\u00f4ng s\u1ea3n khi \u0111\u1ea1t s\u1ed1 l\u01b0\u1ee3ng:", String.valueOf(gr.kl), 5, 2);
        this.append((Item)this.A);
        this.B = new TextField("S\u1ed1 l\u01b0\u1ee3ng n\u00f4ng s\u1ea3n khi b\u00e1n:", String.valueOf(gr.kn), 5, 2);
        this.append((Item)this.B);
        String[] stringArray2 = new String[6];
        stringArray2[0] = "B\u00e1o danh h\u00e0ng ng\u00e0y";
        stringArray2[1] = "N\u00e2ng c\u1ea5p c\u00e2y kh\u1ebf";
        stringArray2[2] = "Nhi\u1ec7m v\u1ee5 \u1ea5p r\u1ed3ng";
        stringArray2[3] = "Nhi\u1ec7m v\u1ee5 luy\u1ec7n r\u1ed3ng";
        stringArray2[4] = "Giao \u0111\u01a1n h\u00e0ng";
        stringArray2[5] = "Ko t\u1ef1 mua (h\u1ea1t gi\u1ed1ng/v\u1eadt nu\u00f4i) d\u00f9ng l\u01b0\u1ee3ng";
        this.j = new ChoiceGroup("T\u00f9y ch\u1ecdn", 2, stringArray2, null);
        this.append((Item)this.j);
        this.C = new TextField("N\u00e2ng c\u00e2y kh\u1ebf \u0111\u1ebfn c\u1ea5p:", String.valueOf(gr.km), 2, 2);
        this.append((Item)this.C);
        String[] stringArray3 = new String[4];
        stringArray3[0] = "Thu ho\u1ea1ch tim";
        stringArray3[1] = "Cho em b\u00e9 \u0103n";
        stringArray3[2] = "Mua s\u1eefa l\u01b0\u1ee3ng khi ko \u0111\u1ee7 NS";
        stringArray3[3] = "N\u00e2ng c\u1ea5p em b\u00e9";
        this.k = new ChoiceGroup("Ch\u1ee9c n\u0103ng v\u1ee3 ch\u1ed3ng", 2, stringArray3, null);
        this.append((Item)this.k);
        String[] stringArray4 = new String[3];
        stringArray4[0] = "C\u00e1";
        stringArray4[1] = "R\u00f9a";
        stringArray4[2] = "Kh\u00f4ng";
        this.l = new ChoiceGroup("B\u1ed5 sung h\u1ed3 c\u00e1 n\u1ebfu ch\u01b0a full", 1, stringArray4, null);
        this.append((Item)this.l);
        String[] stringArray5 = new String[4];
        stringArray5[0] = "G\u00e0";
        stringArray5[1] = "V\u1ecbt";
        stringArray5[2] = "Heo";
        stringArray5[3] = "Kh\u00f4ng";
        this.m = new ChoiceGroup("B\u1ed5 sung v\u1eadt nu\u00f4i n\u1ebfu ch\u01b0a full", 1, stringArray5, null);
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
            fL.K("L\u01b0u c\u00e0i \u0111\u1eb7t th\u00e0nh c\u00f4ng");
        }
        fM.fJ();
    }
}

