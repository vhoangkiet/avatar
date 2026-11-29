/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 */
package main;

import app.*;

import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

public class GameMidlet
extends MIDlet {
    private static final String[][] n = new String[][]{{"Xu So Dieu Ky", "Thanh Pho Hoan My", "Thanh Pho Dieu Ky"}};
    private static final String[][] o = new String[][]{{"112.213.85.102", "112.213.85.101"}};
    private static final int[][] j = new int[][]{{19128, 19128}};
    public static String[][][] var_java_lang_String_arr_arr_arr_a;
    public static String[][][] var_java_lang_String_arr_arr_arr_b;
    public static int[][][] var_int_arr_arr_arr_a;
    public static int im;
    public static byte bQ;
    public static String W;
    private static fd c;
    public static GameMidlet var_main_GameMidlet_a;
    public static i l;
    public static dc var_dc_b;
    public static Vector aK;
    public static int db;
    public static String fi;
    public static String fj;

    public GameMidlet() {
        var_main_GameMidlet_a = this;
        InputStream inputStream = ((Object)((Object)this)).getClass().getResourceAsStream("/provider.txt");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            int n2;
            while ((n2 = inputStream.read()) != -1) {
                stringBuffer.append((char)n2);
            }
            bQ = Byte.parseByte(stringBuffer.toString());
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (bQ == -1) {
            app.j.J();
        }
        InputStream inputStream2 = v.java_io_InputStream_a("/agent.txt");
        StringBuffer stringBuffer2 = new StringBuffer();
        try {
            int n3;
            while ((n3 = inputStream2.read()) != -1) {
                stringBuffer2.append((char)n3);
            }
            W = stringBuffer2.toString();
        }
        catch (Exception exception) {}
        c = new fd();
        c.eq();
        l = new i();
        var_dc_b = new dc();
        ep.a().S();
        c.sizeChanged(0, 0);
        c.eo();
        Display.getDisplay((MIDlet)this).setCurrent((Displayable)c);
        en.a().a(aX.a());
        String string = v.java_lang_String_a("avatar");
        if (string == null || !string.equals("2.5.8")) {
            app.j.D();
        }
    }

    public void destroyApp(boolean bl2) {
        var_main_GameMidlet_a.notifyDestroyed();
    }

    public static void ew() {
        var_main_GameMidlet_a.destroyApp(true);
    }

    protected void pauseApp() {
    }

    protected void startApp() {
        Display.getDisplay((MIDlet)this).setCurrent((Displayable)c);
    }

    public static void h(String string, String string2) {
        new Thread(new fe(string2, string)).start();
    }

    static {
        var_java_lang_String_arr_arr_arr_a = new String[][][]{n, n};
        var_java_lang_String_arr_arr_arr_b = new String[][][]{o, o};
        var_int_arr_arr_arr_a = new int[][][]{j, j};
        im = 8;
        bQ = (byte)-1;
    }
}

