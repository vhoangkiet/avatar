package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;

public final class gg {
    private static long at;
    private static long as;
    private static final Hashtable m;
    private static boolean cC;
    static {
        String[] stringArray = new String[8];
        stringArray[0] = "diemdanhhangngay";
        stringArray[1] = "ddsk";
        stringArray[2] = "muasua";
        stringArray[3] = "aprong";
        stringArray[4] = "luyenrong";
        stringArray[5] = "giaohang";
        stringArray[6] = "dotlo";
        stringArray[7] = "doinlsk";
        m = new Hashtable();
        as = -1L;
        at = -1L;
    }

    public static long a(long l2) {
        return (l2 + 25200000L - 21600000L) / 86400000L;
    }

    public static long long_a(String string, long l2) {
        if (gg.j(string)) {
            return gg.b(l2);
        }
        return gg.a(l2);
    }

    public static boolean j(String string) {
        if ("ddsk".equals(string) || "muasua".equals(string)) {
            return true;
        }
        return false;
    }

    public static synchronized boolean boolean_a(String string, long l2) {
        gg.v(l2);
        Long l3 = (Long)m.get(string);
        if (l3 != null && l3 == gg.long_a(string, l2)) {
            return true;
        }
        return false;
    }

    public static long long_b(String string, long l2) {
        long l3 = gg.j(string) ? 60000L : 21600000L;
        long l4 = (l2 + 25200000L - l3) % 86400000L;
        return 86400000L - l4;
    }

    public static boolean boolean_b(String string, long l2) {
        if (!gg.boolean_a(string, l2)) {
            return true;
        }
        return false;
    }

    public static synchronized void void_a(String string, long l2) {
        gg.v(l2);
        m.put(string, new Long(gg.long_a(string, l2)));
    }

    public static synchronized void v(long l2) {
        long l3 = gg.a(l2);
        long l4 = gg.b(l2);
        if (!cC || l3 != as || l4 != at) {
            as = l3;
            at = l4;
            cC = true;
        }
    }

    public static long b(long l2) {
        return (l2 + 25200000L - 60000L) / 86400000L;
    }

    public static boolean k(String string) {
        return gg.boolean_b(string, System.currentTimeMillis());
    }

    public static void W(String string) {
        gg.void_a(string, System.currentTimeMillis());
    }
}

