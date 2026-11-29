package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.Form
 *  javax.microedition.lcdui.Graphics
 *  javax.microedition.lcdui.Item
 *  javax.microedition.lcdui.TextField
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.TextField;

public final class hB
implements CommandListener {
    private Form c;
    private final TextField S;
    private final Command F = new Command("Hủy", 3, 2);
    private final TextField T;
    private final Command G = new Command("Lưu", 4, 0);
    final Form d;
    final TextField V;
    private static hB a;
    final TextField W;
    private final Command H = new Command("Lấy mã phím", 1, 1);
    final TextField U;

    private hB() {
        this.c = new Form("Cài đặt Auto Click");
        this.d = new Form("Đặt mã phím");
        this.S = new TextField("Dữ liệu AutoClick:", "", 1024, 0);
        this.T = new TextField("Phím bật/tắt auto:", "35", 4, 0);
        this.U = new TextField("Mã phím:", "", 4, 0);
        this.V = new TextField("Nhấn phím này sau (s):", "0", 4, 2);
        this.W = new TextField("Nhấn giữ trong (ms):", "0", 5, 2);
        this.c.append((Item)this.S);
        this.c.append((Item)this.T);
        this.c.append("- Nhấn giữ phím bật/tắt auto sẽ mở cài đặt. Phím bật/tắt auto mặc định 35 là phím #");
        this.c.append("- Nếu bạn không biết cài đặt thế nào hãy nhấn vào menu \"Lấy mã phím\" để đặt phím. Lặp lại thao tác để đặt phím tiếp theo!");
        this.c.addCommand(this.G);
        this.c.addCommand(this.H);
        this.c.addCommand(this.F);
        this.c.setCommandListener((CommandListener)this);
        this.d.append((Item)this.U);
        this.d.append((Item)this.V);
        this.d.append((Item)this.W);
        this.d.append("- Cài đặt nhấn giữ giúp điều khiển nhân vật di chuyển. Thời gian tính bằng ms (1s = 1000ms)");
        this.d.addCommand(this.G);
        this.d.addCommand(this.F);
        this.d.setCommandListener((CommandListener)this);
    }

    static {
    }

    public void eQ() {
        if (ht.bT) {
            ht.iV();
        }
        this.T.setString(ht.mf != 0 ? String.valueOf(ht.mf) : "35");
        this.S.setString(ht.gh);
        fM.a((Displayable)this.c);
    }

    private void iZ() {
        String string = this.U.getString().trim();
        String string2 = this.V.getString().trim();
        String string3 = this.W.getString().trim();
        String string4 = this.S.getString().trim();
        if (!string.equals("")) {
            String string5 = string + ":" + (string2.equals("") ? "0" : string2) + ":" + (string3.equals("") ? "0" : string3);
            if (string4.equals("")) {
                this.S.setString(string5);
                return;
            }
            this.S.setString(string4 + (string4.endsWith(",") ? "" : ",") + string5);
        }
    }

    public void commandAction(Command command, Displayable displayable) {
        if (displayable == this.d) {
            if (command == this.G) {
                this.iZ();
            }
            fM.a((Displayable)this.c);
            return;
        }
        if (displayable == this.c) {
            if (command == this.H) {
                fM.a((Displayable)new a(this));
                return;
            }
            if (command == this.G) {
                try {
                    ht.mf = Integer.parseInt(this.T.getString().trim());
                }
                catch (NumberFormatException numberFormatException) {
                    ht.mf = 0;
                }
                String string = this.S.getString().trim();
                ht.gh = string.equals("") ? "" : string.replace((char)59, (char)44);
                ht.ex();
                fL.K("Đã lưu cài đặt!");
            }
            fM.fJ();
        }
    }

    public static synchronized hB a() {
        if (a == null) {
            a = new hB();
        }
        return a;
    }

    static synchronized boolean b(Object object) {
        if (a != null && (object == hB.a.c || object == hB.a.d) || object instanceof a) {
            return true;
        }
        return false;
    }

    static final class a
    extends Canvas {
        private final hB b;

        a(hB hB2) {
            this.b = hB2;
            this.setFullScreenMode(true);
        }

        static {
        }

        public void paint(Graphics graphics) {
            graphics.setColor(16777215);
            graphics.fillRect(0, 0, this.getWidth(), this.getHeight());
            graphics.setColor(0);
            graphics.drawString("Nhấn phím để lấy mã...", this.getWidth() / 2, this.getHeight() / 2, 65);
        }

        public void keyPressed(int n2) {
            this.b.U.setString(String.valueOf(n2));
            this.b.V.setString("0");
            this.b.W.setString("0");
            fM.a((Displayable)this.b.d);
        }

    }
}

