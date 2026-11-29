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
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;

public final class ft
implements CommandListener {
    private final Command e = new Command("Hủy", 7, 0);
    private final Command d;
    private final Form a;
    private final TextField b;
    private final boolean cb;
    public ft(boolean bl2) {
        this.cb = bl2;
        this.a = new Form(bl2 ? "Xuất dữ liệu" : "Nhập dữ liệu");
        this.b = new TextField("Đường dẫn: ", fu.j(), 1024, 0);
        this.d = new Command(bl2 ? "Xuất" : "Nhập", 4, 0);
        this.a.append((Item)this.b);
        this.a.addCommand(this.d);
        this.a.addCommand(this.e);
        this.a.setCommandListener((CommandListener)this);
    }

    static {
    }

    public final void commandAction(Command command, Displayable displayable) {
        fM.fJ();
        if (command == this.d) {
            String string = this.b.getString().trim();
            if (this.cb) {
                if (fu.b(string, ff.h())) {
                    fL.K("Xuất dữ liệu thành công! File được lưu tại: ".concat(String.valueOf(string)));
                    return;
                }
                fL.K("Lỗi xuất file! Đường dẫn lưu file không hợp lệ hoặc thiết bị của bạn không hỗ trợ.");
                return;
            }
            ff.dl();
            String string2 = fu.c(string);
            if (string2 != null) {
                ff.e(string2);
                fL.K("Nhập dữ liệu thành công! Hãy xóa file dữ liệu TK để tránh bị lộ");
                return;
            }
            fL.K("Nhập dữ liệu thất bại! Hãy kiểm tra lại đường dẫn tới file dữ liệu.");
        }
    }

    public final void fb() {
        fM.a((Displayable)this.a);
    }

}

