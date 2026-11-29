package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hC {
    public static final Vector bl;
    public static final Vector bk;
    static {
        bk = new Vector();
        bl = new Vector();
        String string = fK.i("useItemLists");
        if (string != null && string.length() > 0) {
            if (!string.equals("-1")) {
                hC.a(bk, string);
            }
        } else {
            bk.addElement(3958);
            bk.addElement(4620);
        }
        if ((string = fK.i("delItemLists")) != null && string.length() > 0) {
            if (!string.equals("-1")) {
                hC.a(bl, string);
            }
        } else {
            for (int i2 = 5965; i2 <= 5970; ++i2) {
                bl.addElement(new Short((short)i2));
            }
        }
    }

    public static boolean a(Vector vector, int n2) {
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            if ((Short)vector.elementAt(i2) != (short)n2) continue;
            return true;
        }
        return false;
    }

    public static void ja() {
        hC.b(bk, "useItemLists");
    }

    public static void jb() {
        hC.b(bl, "delItemLists");
    }

    public static void b(Vector vector, String string) {
        String string2 = "";
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            short s2 = (Short)vector.elementAt(i2);
            if (s2 < 0) continue;
            if (!string2.equals("")) {
                string2 = string2 + ",";
            }
            string2 = string2 + s2;
        }
        fK.e(string, string2.equals("") ? "-1" : string2);
    }

    public static void a(Vector vector, String string) {
        if (!vector.isEmpty()) {
            vector.removeAllElements();
        }
        if ((string = fy.e(string)) != null && string.length() > 0) {
            String[] stringArray = fy.b(string);
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                try {
                    vector.addElement(new Short(Short.parseShort(stringArray[i2].trim())));
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    vector.addElement(-1);
                }
            }
        }
    }
}

