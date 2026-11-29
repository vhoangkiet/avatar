package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gj {
    private static volatile String fK;
    private static volatile String fI;
    private static long ax;
    private static String fq;
    private static volatile String fJ;
    static {
        fI = "";
        fJ = "";
        fK = "";
        ax = -1L;
    }

    public static synchronized void X(String string) {
        if (fq != null && !fq.equals(string)) {
            fI = "";
            fJ = "";
            fK = "";
        }
        fq = string;
    }

    public static void a(String string, String string2, long l2) {
        if (string != null && string2 != null && string.equalsIgnoreCase("admin")) {
            fr.B("TIN ADMIN ".concat(String.valueOf(string2)));
            gj.w(l2);
            String string3 = string2.toLowerCase();
            String string4 = gn.p(string2);
            if (string3.indexOf("fish") != -1) {
                if (string4.length() > 0) {
                    fK = string4;
                    return;
                }
            } else if (string3.indexOf("tree") != -1 && string4.length() > 0) {
                fJ = string4;
            }
        }
    }

    public static void a(String string, int n2, long l2) {
        if (n2 != 14 && n2 != 15 && n2 != 16) {
            gj.w(l2);
            fI = gn.p(string);
        }
    }

    public static boolean h(long l2) {
        return gn.l(gj.c(l2));
    }

    public static String e(long l2) {
        gj.w(l2);
        return fK;
    }

    public static String d(long l2) {
        gj.w(l2);
        return fJ;
    }

    static synchronized void w(long l2) {
        long l3;
        if (ax != (l3 = gg.b(l2))) {
            if (ax != -1L) {
                fr.B("S\u1ef0 KI\u1ec6N sang ng\u00e0y m\u1edbi, xo\u00e1 m\u1ed1c qu\u00e0 NPC/FARM/FISH");
            }
            ax = l3;
            fI = "";
            fJ = "";
            fK = "";
        }
    }

    public static String c(long l2) {
        gj.w(l2);
        return fI;
    }

    public static boolean i(long l2) {
        return gn.l(gj.e(l2));
    }
}

