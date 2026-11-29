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
 *  javax.microedition.lcdui.List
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
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextField;

public final class fD
implements be,
CommandListener,
ItemStateListener {
    private Alert var_javax_microedition_lcdui_Alert_a;
    private String fp;
    private List var_javax_microedition_lcdui_List_a;
    private final Command n;
    private final Command k;
    private final Command l;
    private final Command g;
    private final TextField d;
    private static boolean ck;
    private final Command f = new Command("\u0110\u0103ng nh\u1eadp", 4, 1);
    private final Command h;
    private int bj;
    private final TextField c;
    private final Command i;
    private final Command m;
    private final Command j;
    private final ChoiceGroup var_javax_microedition_lcdui_ChoiceGroup_a;
    private final Form b;
    public fD() {
        this.g = new Command("Tho\u00e1t", 2, 2);
        this.h = new Command("X\u00f3a", 1, 2);
        this.i = new Command("S\u1eeda", 1, 2);
        this.j = new Command("Th\u00eam", 1, 2);
        this.k = new Command("L\u01b0u", 4, 1);
        this.l = new Command("H\u1ee7y", 3, 2);
        this.m = new Command("\u0110\u1ed3ng \u00fd", 4, 1);
        this.n = new Command("Kh\u00f4ng", 1, 2);
        this.c = new TextField("T\u00e0i kho\u1ea3n:", null, 32, 0);
        this.d = new TextField("M\u1eadt kh\u1ea9u:", null, 32, 65536);
        String[] stringArray = new String[1];
        stringArray[0] = "Hi\u1ec7n m\u1eadt kh\u1ea9u";
        this.var_javax_microedition_lcdui_ChoiceGroup_a = new ChoiceGroup("", 2, stringArray, null);
        this.b = new Form("");
        this.bj = -1;
        this.fp = "";
        this.b.append((Item)this.c);
        this.b.append((Item)this.d);
        this.b.append((Item)this.var_javax_microedition_lcdui_ChoiceGroup_a);
        this.b.addCommand(this.k);
        this.b.addCommand(this.l);
        if (ck) {
            this.d.setConstraints(0);
            this.var_javax_microedition_lcdui_ChoiceGroup_a.setSelectedIndex(0, true);
        }
        this.b.setCommandListener((CommandListener)this);
        this.b.setItemStateListener((ItemStateListener)this);
    }

    static {
    }

    public final void itemStateChanged(Item item) {
        if (item == this.var_javax_microedition_lcdui_ChoiceGroup_a) {
            ck = this.var_javax_microedition_lcdui_ChoiceGroup_a.isSelected(0);
            this.d.setConstraints(ck ? 0 : 65536);
            this.d.setString(this.d.getString());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void commandAction(Command command, Displayable displayable) {
        if (command == this.g) {
            fM.fJ();
            return;
        }
        if (command == this.j) {
            this.bj = -1;
            this.b.setTitle("Th\u00eam t\u00e0i kho\u1ea3n");
            this.c.setString("");
            this.d.setString("");
            fM.a((Displayable)this.b);
            return;
        }
        if (displayable == this.var_javax_microedition_lcdui_Alert_a) {
            if (command == this.m && this.bj >= 0 && this.bj < ff.s()) {
                String string = ff.b(this.bj);
                if (this.bj > 0 && this.bj == ff.s() - 1) {
                    this.bj -= 1;
                }
                ff.z(string);
            }
            this.aT();
            return;
        }
        if (displayable == this.var_javax_microedition_lcdui_List_a) {
            this.bj = this.var_javax_microedition_lcdui_List_a.getSelectedIndex();
            if (command != this.f && command != List.SELECT_COMMAND) {
                if (command == this.h) {
                    this.var_javax_microedition_lcdui_Alert_a = new Alert("C\u1ea3nh b\u00e1o", "X\u00f3a acc n\u00e0y kh\u1ecfi danh s\u00e1ch \u0111\u00e3 l\u01b0u, d\u1eef li\u1ec7u up thu\u00ea c\u1ee7a acc n\u00e0y bao g\u1ed3m ng\u00e0y up, xu up \u0111\u01b0\u1ee3c,... c\u0169ng b\u1ecb x\u00f3a theo! B\u1ea1n c\u00f3 ch\u1eafc mu\u1ed1n x\u00f3a t\u00e0i kho\u1ea3n n\u00e0y?", null, AlertType.WARNING);
                    this.var_javax_microedition_lcdui_Alert_a.setTimeout(-2);
                    this.var_javax_microedition_lcdui_Alert_a.addCommand(this.m);
                    this.var_javax_microedition_lcdui_Alert_a.addCommand(this.n);
                    this.var_javax_microedition_lcdui_Alert_a.setCommandListener((CommandListener)this);
                    fM.a((Displayable)this.var_javax_microedition_lcdui_Alert_a);
                    return;
                }
                if (command != this.i) return;
                this.b.setTitle("S\u1eeda t\u00e0i kho\u1ea3n");
                this.c.setString(ff.b(this.bj));
                this.d.setString(ff.c(this.bj));
                fM.a((Displayable)this.b);
                return;
            }
            fM.l(ff.b(this.bj), ff.c(this.bj));
            fM.fJ();
            return;
        }
        if (displayable == this.b) {
            if (command == this.l) {
                this.aT();
                return;
            }
            if (command != this.k) return;
            this.ex();
            return;
        }
        fM.fJ();
    }

    private void ex() {
        String string = this.c.getString().trim();
        String string2 = this.d.getString().trim();
        if (string.length() != 0 && string2.length() != 0) {
            this.fp = string;
            int n2 = ff.d(string);
            if (this.bj >= 0 && this.bj < ff.s()) {
                if (n2 >= 0 && n2 != this.bj) {
                    fM.a((Displayable)new Alert("L\u1ed7i", "T\u00e0i kho\u1ea3n \"" + string + "\" \u0111\u00e3 t\u1ed3n t\u1ea1i!", null, AlertType.ERROR));
                    return;
                }
                ff.b(this.bj, string, string2);
            } else if (n2 < 0) {
                ff.boolean_a(string, string2);
            } else {
                if (string2.equals(ff.c(n2))) {
                    fM.a((Displayable)new Alert("L\u1ed7i", "T\u00e0i kho\u1ea3n \"" + string + "\" \u0111\u00e3 t\u1ed3n t\u1ea1i!", null, AlertType.ERROR));
                    return;
                }
                ff.b(n2, string, string2);
            }
            this.aT();
            return;
        }
        fM.a((Displayable)new Alert("L\u1ed7i", "B\u1ea1n ch\u01b0a nh\u1eadp t\u00e0i kho\u1ea3n ho\u1eb7c m\u1eadt kh\u1ea9u!", null, AlertType.WARNING));
    }

    @Override
    public final void aT() {
        fd.ev();
        ff.dl();
        int n2 = ff.s();
        if (n2 == 0) {
            Form form = new Form("Th\u00eam t\u00e0i kho\u1ea3n");
            form.append("Danh s\u00e1ch tr\u1ed1ng!");
            form.addCommand(this.g);
            form.addCommand(this.j);
            form.setCommandListener((CommandListener)this);
            fM.a((Displayable)form);
        } else {
            this.var_javax_microedition_lcdui_List_a = new List("Qu\u1ea3n l\u00fd t\u00e0i kho\u1ea3n", 3);
            String string = dl.a().c.g().trim().toLowerCase();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string2 = ff.b(i2);
                this.var_javax_microedition_lcdui_List_a.append(i2 + 1 + ". " + string2, null);
                if (this.fp.length() > 0) {
                    if (!this.fp.equals(string2)) continue;
                    this.bj = i2;
                    continue;
                }
                if (this.bj != -1 || !string2.trim().toLowerCase().equals(string)) continue;
                this.bj = i2;
            }
            this.fp = "";
            if (this.bj < 0) {
                this.bj = 0;
            } else if (this.bj >= n2) {
                this.bj = n2 - 1;
            }
            this.var_javax_microedition_lcdui_List_a.addCommand(this.f);
            this.var_javax_microedition_lcdui_List_a.addCommand(this.i);
            this.var_javax_microedition_lcdui_List_a.addCommand(this.h);
            this.var_javax_microedition_lcdui_List_a.addCommand(this.j);
            this.var_javax_microedition_lcdui_List_a.addCommand(this.g);
            this.var_javax_microedition_lcdui_List_a.setSelectedIndex(this.bj, true);
            this.var_javax_microedition_lcdui_List_a.setCommandListener((CommandListener)this);
            fM.a((Displayable)this.var_javax_microedition_lcdui_List_a);
        }
        fd.eu();
    }
}

