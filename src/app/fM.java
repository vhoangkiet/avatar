package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
import java.util.Vector;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import main.GameMidlet;

public final class fM {
    static {
    }

    public static void a(Displayable displayable) {
        Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent(displayable);
    }

    public static void a(String string, G g2, G g3) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(g2);
        vector.addElement(g3);
        fd.a(string, vector);
    }

    public static void l(String string, String string2) {
        dl dl2 = dl.a();
        dl2.c.t(string);
        dl2.d.t(string2);
        dl2.d(1, 0);
    }

    public static void fJ() {
        Display.getDisplay((MIDlet)GameMidlet.var_main_GameMidlet_a).setCurrent((Displayable)fd.var_fd_b);
    }
}

