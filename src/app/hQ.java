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
        super("C\u00e0i \u0111\u1eb7t Auto Nhi\u1ec7m v\u1ee5");
        int n2;
        hV.U(hO.a.q());
        this.fb = bl2;
        this.K = new ChoiceGroup("- Ch\u1ee9c n\u0103ng", 2, ar, null);
        this.append((Item)this.K);
        this.L = new ChoiceGroup("- T\u00f9y ch\u1ecdn", 2, bl2 ? at : as, null);
        this.append((Item)this.L);
        this.M = new ChoiceGroup("- Nhi\u1ec7m b\u00e1n n\u00f4ng s\u1ea3n", 1, au, null);
        this.append((Item)this.M);
        if (bl2) {
            this.ad = null;
        } else {
            this.ad = new TextField("- C\u00e2y tr\u1ed3ng d\u1ef1 ph\u00f2ng (id ho\u1eb7c t\u00ean: 13,\u1edbt,...)", hV.fV, 200, 0);
            this.append((Item)this.ad);
        }
        this.ae = new TextField("- DS V\u1eadt nu\u00f4i d\u1ef1 ph\u00f2ng (ID:SL)", hV.gz, 200, 0);
        this.append((Item)this.ae);
        this.af = new TextField("- M\u00f3n \u0103n d\u1ef1 ph\u00f2ng (ID:SL,...) ho\u1eb7c (id1,id2,...)", hV.fU, 200, 0);
        this.append((Item)this.af);
        if (bl2) {
            this.ag = null;
            this.ah = null;
        } else {
            this.ag = new TextField("- B\u00e1n NSDP khi s\u1ed1 l\u01b0\u1ee3ng (Nh\u1eadp 0 = kh\u00f4ng b\u00e1n) ", String.valueOf(hV.nw), 5, 2);
            this.append((Item)this.ag);
            this.ah = new TextField("- S\u1ed1 l\u01b0\u1ee3ng b\u00e1n (Nh\u1eadp 0 = b\u00e1n h\u1ebft)", String.valueOf(hV.kn), 5, 2);
            this.append((Item)this.ah);
        }
        this.N = new ChoiceGroup("- Th\u1eddi gian r\u1ea3nh", 1, av, null);
        this.append((Item)this.N);
        this.O = new ChoiceGroup("- Khu c\u00f4 gi\u00e1o", 1, aw, null);
        this.append((Item)this.O);
        if (bl2) {
            this.ai = new TextField("- S\u1ed1 l\u1ea7n l\u00e0m m\u1edbi nhi\u1ec7m v\u1ee5", String.valueOf(hV.jz), 3, 2);
            this.append((Item)this.ai);
        } else {
            this.ai = null;
        }
        this.aj = new TextField("** H\u1eb9n gi\u1edd v\u1ec1 ch\u0103m n\u00f4ng tr\u1ea1i (ph\u00fat)", String.valueOf(hV.lm), 5, 2);
        this.append((Item)this.aj);
        this.P = new Command("L\u01b0u", 4, 1);
        this.addCommand(this.P);
        this.addCommand(new Command("Tr\u1edf l\u1ea1i", 2, 2));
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
        stringArray[1] = "Ch\u0103m em b\u00e9";
        stringArray[2] = "N\u00e2ng c\u1ea5p em b\u00e9";
        stringArray[3] = "\u1ea4p r\u1ed3ng";
        stringArray[4] = "Luy\u1ec7n r\u1ed3ng";
        stringArray[5] = "Giao \u0111\u01a1n h\u00e0ng";
        stringArray[6] = "\u0110\u1ed1t l\u00f2 VQB\u0110";
        ar = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "N\u1ea5u nhanh b\u1eb1ng l\u01b0\u1ee3ng";
        stringArray2[1] = "B\u00e1n n\u00f4ng s\u1ea3n nhi\u1ec7m v\u1ee5 d\u01b0 (T\u1ed5ng s\u1ed1 n\u00f4ng s\u1ea3n >= 32000 s\u1ebd b\u00e1n t\u01b0\u01a1ng \u1ee9ng)";
        stringArray2[2] = "Quay s\u1ed1 acc Level 1 (M\u1ea3nh c\u00fa)";
        as = stringArray2;
        String[] stringArray3 = new String[2];
        stringArray3[0] = "N\u1ea5u nhanh b\u1eb1ng l\u01b0\u1ee3ng";
        stringArray3[1] = "B\u00e1n n\u00f4ng s\u1ea3n nhi\u1ec7m v\u1ee5 d\u01b0 (T\u1ed5ng s\u1ed1 n\u00f4ng s\u1ea3n >= 32000 s\u1ebd b\u00e1n t\u01b0\u01a1ng \u1ee9ng)";
        at = stringArray3;
        String[] stringArray4 = new String[2];
        stringArray4[0] = "Kh\u00f4ng l\u00e0m";
        stringArray4[1] = "T\u1ef1 \u0111\u1ed9ng t\u00ednh to\u00e1n v\u00e0 b\u00e1n m\u00f3n \u0103n, n\u00f4ng s\u1ea3n c\u00e2y tr\u1ed3ng";
        au = stringArray4;
        String[] stringArray5 = new String[4];
        stringArray5[0] = "C\u00e2u c\u00e1";
        stringArray5[1] = "Kim c\u01b0\u01a1ng";
        stringArray5[2] = "\u0110\u1ee3i \u1edf khu nh\u00e0 \u1edf";
        stringArray5[3] = "Th\u1ea7n T\u00e0i";
        av = stringArray5;
        String[] stringArray6 = new String[2];
        stringArray6[0] = "Khu tr\u1ed1ng \u0111\u1ea7u ti\u00ean";
        stringArray6[1] = "Ng\u1eabu nhi\u00ean";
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

