package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import java.util.Calendar;
import main.GameMidlet;

public final class fr {
    private static boolean bW;
    public static final boolean bX;
    public static final boolean bY;
    private static final StringBuffer a;
    private static String fo;
    private static boolean bZ;
    public static String fn;

    static {
        bX = fr.C();
        bY = bX && !bW ? true : false;
        a = new StringBuffer();
    }

    private static String e(int n2) {
        if (n2 < 10) {
            return "0".concat(String.valueOf(n2));
        }
        return String.valueOf(n2);
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, short[] sArray, int n7, int n8) {
        if (bX) {
            StringBuffer stringBuffer = new StringBuffer();
            StringBuffer stringBuffer2 = new StringBuffer();
            for (int i2 = 0; i2 < n5; ++i2) {
                stringBuffer.append(sArray[(n6 - 1) * n5 + i2]).append(32);
                if (n6 <= 1) continue;
                stringBuffer2.append(sArray[(n6 - 2) * n5 + i2]).append(32);
            }
            fr.B("NH\u00c0 lo\u1ea1i " + n2 + " ver " + n3 + " \u1ea3nhCao " + n4 + " m\u00e3C\u1eeda " + (n4 / 24 - 1) + " k\u00edchTh\u01b0\u1edbc " + n5 + "x" + n6 + " c\u1eedaX " + n7 + " s\u1ed1\u00d4C\u1eeda " + n8 + " | h\u00e0ng d\u01b0\u1edbi (\u0111\u00e3 thay c\u1eeda): " + stringBuffer + "| h\u00e0ng tr\u00ean: " + stringBuffer2);
        }
    }

    private static boolean C() {
        try {
            InputStream inputStream = fr.class.getResourceAsStream("/nst_debug");
            if (inputStream != null) {
                byte[] byArray = new byte[3];
                int n2 = inputStream.read(byArray);
                inputStream.close();
                bW = n2 == 3 && byArray[0] == 109 && byArray[1] == 101 && byArray[2] == 109 ? true : false;
                return true;
            }
        }
        catch (Throwable throwable) {}
        return false;
    }

    static String b(String string) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            int n2 = string.charAt(i2);
            stringBuffer.append((char)(n2 >= 97 && n2 <= 122 || n2 >= 65 && n2 <= 90 || n2 >= 48 && n2 <= 57 ? n2 : 95));
        }
        return stringBuffer.toString();
    }

    public static void E(String string) {
        if (bX) {
            fn = string;
            fr.B("NET ".concat(String.valueOf(string)));
        }
    }

    public static void a(String string, Throwable throwable) {
        if (bX) {
            fr.B("L\u1ed6I " + string + ": " + throwable);
        }
    }

    public static synchronized void B(String string) {
        if (bX) {
            Calendar calendar = Calendar.getInstance();
            a.append(fr.e(calendar.get(11))).append(58).append(fr.e(calendar.get(12))).append(58).append(fr.e(calendar.get(13))).append(32).append(string).append(10);
            if (a.length() > 200000) {
                a.delete(0, a.length() - 100000);
            }
            if (!bY) {
                return;
            }
            if (fo == null) {
                fo = fu.k() + "mod_log.txt";
            }
            if (!bZ && GameMidlet.l != null && GameMidlet.l.var_java_lang_String_a != null && GameMidlet.l.var_java_lang_String_a.length() > 0) {
                bZ = true;
                fo = fu.k() + "mod_log_" + fr.b(GameMidlet.l.var_java_lang_String_a) + ".txt";
            }
            fu.b(fo, a.toString());
        }
    }
}

