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
    private final Command F = new Command("H\u1ee7y", 3, 2);
    private final TextField T;
    private final Command G = new Command("L\u01b0u", 4, 0);
    final Form d;
    final TextField V;
    private static hB a;
    final TextField W;
    private final Command H = new Command("L\u1ea5y m\u00e3 ph\u00edm", 1, 1);
    final TextField U;

    private hB() {
        this.c = new Form("C\u00e0i \u0111\u1eb7t Auto Click");
        this.d = new Form("\u0110\u1eb7t m\u00e3 ph\u00edm");
        this.S = new TextField("D\u1eef li\u1ec7u AutoClick:", "", 1024, 0);
        this.T = new TextField("Ph\u00edm b\u1eadt/t\u1eaft auto:", "35", 4, 0);
        this.U = new TextField("M\u00e3 ph\u00edm:", "", 4, 0);
        this.V = new TextField("Nh\u1ea5n ph\u00edm n\u00e0y sau (s):", "0", 4, 2);
        this.W = new TextField("Nh\u1ea5n gi\u1eef trong (ms):", "0", 5, 2);
        this.c.append((Item)this.S);
        this.c.append((Item)this.T);
        this.c.append("- Nh\u1ea5n gi\u1eef ph\u00edm b\u1eadt/t\u1eaft auto s\u1ebd m\u1edf c\u00e0i \u0111\u1eb7t. Ph\u00edm b\u1eadt/t\u1eaft auto m\u1eb7c \u0111\u1ecbnh 35 l\u00e0 ph\u00edm #");
        this.c.append("- N\u1ebfu b\u1ea1n kh\u00f4ng bi\u1ebft c\u00e0i \u0111\u1eb7t th\u1ebf n\u00e0o h\u00e3y nh\u1ea5n v\u00e0o menu \"L\u1ea5y m\u00e3 ph\u00edm\" \u0111\u1ec3 \u0111\u1eb7t ph\u00edm. L\u1eb7p l\u1ea1i thao t\u00e1c \u0111\u1ec3 \u0111\u1eb7t ph\u00edm ti\u1ebfp theo!");
        this.c.addCommand(this.G);
        this.c.addCommand(this.H);
        this.c.addCommand(this.F);
        this.c.setCommandListener((CommandListener)this);
        this.d.append((Item)this.U);
        this.d.append((Item)this.V);
        this.d.append((Item)this.W);
        this.d.append("- C\u00e0i \u0111\u1eb7t nh\u1ea5n gi\u1eef gi\u00fap \u0111i\u1ec1u khi\u1ec3n nh\u00e2n v\u1eadt di chuy\u1ec3n. Th\u1eddi gian t\u00ednh b\u1eb1ng ms (1s = 1000ms)");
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
                fL.K("\u0110\u00e3 l\u01b0u c\u00e0i \u0111\u1eb7t!");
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
            graphics.drawString("Nh\u1ea5n ph\u00edm \u0111\u1ec3 l\u1ea5y m\u00e3...", this.getWidth() / 2, this.getHeight() / 2, 65);
        }

        public void keyPressed(int n2) {
            this.b.U.setString(String.valueOf(n2));
            this.b.V.setString("0");
            this.b.W.setString("0");
            fM.a((Displayable)this.b.d);
        }

    }
}

