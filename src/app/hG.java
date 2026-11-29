package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.List
 *  javax.microedition.lcdui.TextField
 */
import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextField;

public final class hG
implements Runnable,
CommandListener {
    private final Command K;
    private List a;
    private TextField X;
    private final Command M;
    private final Command I = new Command("Xóa", 4, 0);
    private final Command L;
    private final boolean eH;
    private static boolean eF;
    private Form e;
    private static boolean eG;
    private final Command J = new Command("Chọn tất cả", 1, 1);
    private hG(boolean bl2) {
        this.K = new Command("Thêm", 1, 3);
        this.L = new Command("Đóng", 2, 2);
        this.M = new Command("Hủy", 2, 4);
        this.eH = bl2;
    }

    static {
    }

    private void eQ() {
        if (!(this.eH ? eG : eF) && !this.j().isEmpty()) {
            new Thread(this).start();
        } else {
            this.bb();
        }
        if (this.eH) {
            eG = true;
            return;
        }
        eF = true;
    }

    private static void jh() {
        if (fv.a.G()) {
            fv.a.fi();
        }
        fM.fJ();
    }

    public static void je() {
        new hG(false).eQ();
    }

    private void bb() {
        this.a = new List(this.eH ? "Danh sách ID tự bỏ" : "Danh sách ID tự dùng", 2);
        Vector vector = this.j();
        if (!vector.isEmpty()) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                short s2 = (Short)vector.elementAt(i2);
                this.a.append(s2 + ": " + hG.p(s2), null);
            }
            this.a.addCommand(this.I);
            this.a.addCommand(this.J);
        }
        this.a.addCommand(this.K);
        this.a.addCommand(this.L);
        this.a.setCommandListener((CommandListener)this);
        fM.a((Displayable)this.a);
    }

    private void ex() {
        if (this.eH) {
            hC.jb();
            return;
        }
        hC.ja();
    }

    @Override
    public void run() {
        fv.a.fg();
        Vector vector = this.j();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            hE.a.o(((Short)vector.elementAt(i2)).shortValue());
        }
        fU.f(2000L);
        fv.a.eu();
        this.bb();
    }

    public void commandAction(Command command, Displayable displayable) {
        if (displayable == this.e) {
            String string;
            if (command == this.K && (string = fy.e(this.X.getString().trim())).length() > 0) {
                String string2 = "";
                Vector vector = this.j();
                for (int i2 = 0; i2 < vector.size(); ++i2) {
                    string2 = string2 + (Short)vector.elementAt(i2) + ",";
                }
                hC.a(vector, string2 + string);
                this.ex();
            }
            this.bb();
            return;
        }
        if (displayable == this.a) {
            if (command == this.K) {
                this.e = new Form(this.eH ? "Thêm ID tự bỏ" : "Thêm ID tự dùng");
                this.X = new TextField("Item ID:", "", 1024, 0);
                this.e.append((Item)this.X);
                this.e.append("- Thêm nhiều ID? Mỗi ID cách nhau dấu phẩy ,");
                this.e.append(this.eH ? "- VD: 2135,2136" : "- VD: 3958,4620");
                this.e.addCommand(this.K);
                this.e.addCommand(this.M);
                this.e.setCommandListener((CommandListener)this);
                fM.a((Displayable)this.e);
                return;
            }
            if (command == this.I) {
                this.jg();
                return;
            }
            if (command == this.J) {
                for (int i3 = 0; i3 < this.a.size(); ++i3) {
                    this.a.setSelectedIndex(i3, true);
                }
                return;
            }
            hG.jh();
            return;
        }
        hG.jh();
    }

    private void jg() {
        int n2 = 0;
        String string = "";
        for (int i2 = this.a.size() - 1; i2 >= 0; --i2) {
            if (this.a.isSelected(i2)) {
                this.a.delete(i2);
                ++n2;
                continue;
            }
            String[] stringArray = ff.java_lang_String_arr_a(this.a.getString(i2), ":");
            if (!string.equals("")) {
                string = string + ",";
            }
            string = string + stringArray[0];
        }
        if (n2 > 0) {
            if (!string.equals("")) {
                hC.a(this.j(), string);
                this.ex();
                return;
            }
            this.j().removeAllElements();
            fK.e(this.eH ? "delItemLists" : "useItemLists", "-1");
        }
    }

    public static void jf() {
        new hG(true).eQ();
    }

    static String p(int n2) {
        String string;
        if ((string = hE.a.o(n2)) == null || string.equals("tròn")) {
            return "Ko có dữ liệu";
        }
        int n3 = hE.a.aa(n2);
        String string2 = n3 == 10 ? "Quần " : (n3 == 20 ? "Áo " : (n3 == 40 ? "Mắt " : (n3 == 50 ? "Tóc " : "")));
        return string2 + string;
    }

    private Vector j() {
        if (this.eH) {
            return hC.bl;
        }
        return hC.bk;
    }
}

