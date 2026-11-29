package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public final class fX {
    private static Hashtable k;
    private static Hashtable l;

    static {
    }

    static String b(String string, String string2, String string3) {
        String string4;
        String string5 = string2 == null ? "" : string2.trim().toLowerCase();
        String string6 = string4 = string3 == null ? "" : string3.trim().toLowerCase();
        if (string5.length() == 0 || string4.length() == 0) {
            return string + "~" + string5 + string4;
        }
        if (string5.compareTo(string4) <= 0) {
            return string + "~" + string5 + "+" + string4;
        }
        return string + "~" + string4 + "+" + string5;
    }

    private static void fY() {
        long l2 = fX.e();
        Vector vector = new Vector();
        Enumeration enumeration = l.keys();
        while (enumeration.hasMoreElements()) {
            Object k2 = enumeration.nextElement();
            if ((Long)l.get(k2) == l2) continue;
            vector.addElement(k2);
        }
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            k.remove(vector.elementAt(i2));
            l.remove(vector.elementAt(i2));
        }
    }

    private static void ex() {
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration enumeration = k.keys();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            if (stringBuffer.length() > 0) {
                stringBuffer.append(10);
            }
            stringBuffer.append(string).append(61).append(k.get(string)).append(61).append(l.get(string));
        }
        fK.e("DailyCache_cp", stringBuffer.toString());
    }

    static boolean f(String string, String string2) {
        int n2 = string.indexOf(126);
        String[] stringArray = ff.java_lang_String_arr_a(string.substring(n2 + 1), "+");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!stringArray[i2].equals(string2)) continue;
            return true;
        }
        return false;
    }

    public static synchronized void a(String string, String string2, String string3, int n2) {
        fX.ey();
        fX.fY();
        String string4 = fX.b(string, string2, string3);
        k.put(string4, n2);
        l.put(string4, new Long(fX.e()));
        fX.ex();
    }

    private static void ey() {
        if (k == null) {
            k = new Hashtable();
            l = new Hashtable();
            String string = fK.i("DailyCache_cp");
            if (string != null) {
                String[] stringArray = ff.java_lang_String_arr_a(string, "\n");
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    String[] stringArray2 = ff.java_lang_String_arr_a(stringArray[i2], "=");
                    if (stringArray2.length != 3) continue;
                    try {
                        k.put(stringArray2[0], new Integer(Integer.parseInt(stringArray2[1])));
                        l.put(stringArray2[0], new Long(Long.parseLong(stringArray2[2])));
                        continue;
                    }
                    catch (Exception exception) {}
                }
            }
        }
    }

    public static synchronized int k(String string) {
        fX.ey();
        String string2 = string == null ? "" : string.trim().toLowerCase();
        int n2 = 0;
        Enumeration enumeration = k.keys();
        Vector<String> vector = new Vector<String>();
        while (enumeration.hasMoreElements()) {
            String string3 = (String)enumeration.nextElement();
            if (!string3.startsWith("DONE~") && !string3.startsWith("RESET~") || !fX.f(string3, string2)) continue;
            vector.addElement(string3);
        }
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            k.remove(vector.elementAt(i2));
            l.remove(vector.elementAt(i2));
            ++n2;
        }
        fX.ex();
        return n2;
    }

    public static synchronized int a(String string, String string2, String string3) {
        fX.ey();
        String string4 = fX.b(string, string2, string3);
        Long l2 = (Long)l.get(string4);
        if (l2 == null) {
            return 0;
        }
        if (l2 != fX.e()) {
            k.remove(string4);
            l.remove(string4);
            fX.ex();
            return 0;
        }
        return (Integer)k.get(string4);
    }

    public static long e() {
        return (fX.c() + 25200000L) / 86400000L;
    }

    static long c() {
        if (0L > 0L) {
            return 0L;
        }
        return System.currentTimeMillis();
    }
}

