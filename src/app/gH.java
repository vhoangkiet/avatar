package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gH {
    private static byte i;
    private static String[] aa;
    public static int[] X;
    private static int jm;
    public static boolean dn;
    private static String[] ah;
    public static int[] Y;
    private static int lk;
    private static byte bU;
    public static int[] Z;

    static {
        aa = new String[0];
        lk = -1;
        ah = new String[0];
    }

    public static synchronized void void_a(int n2, byte by2, String[] stringArray) {
        jm = n2;
        i = by2;
        aa = stringArray == null ? new String[0] : stringArray;
    }

    public static boolean boolean_a(int n2, byte by2, String[] stringArray) {
        if (!dn || !(fi.b() instanceof gr) && !(fi.b() instanceof gs)) {
            return false;
        }
        Class<gH> clazz = gH.class;
        synchronized (gH.class) {
            jm = n2;
            i = by2;
            aa = stringArray == null ? new String[0] : stringArray;
            // ** MonitorExit[var3_3] (shouldn't be in output)
            gw.q.fR();
            return true;
        }
    }

    public static boolean a(int n2, int n3, String string, String[] stringArray) {
        if (dn && fi.b() instanceof gr) {
            int[] nArray = new int[3];
            nArray[0] = n2;
            nArray[1] = n3;
            nArray[2] = gT.a(stringArray);
            int[] nArray2 = nArray;
            if (string.startsWith("B\u1ea1n c\u00f3 mu\u1ed1n d\u00f9ng") && string.indexOf("\u0111i\u1ec3m luy\u1ec7n r\u1ed3ng \u0111\u1ec3 luy\u1ec7n r\u1ed3ng") != -1) {
                X = nArray2;
            } else if (string.startsWith("B\u1ea1n c\u00f3 mu\u1ed1n giao \u0111\u01a1n h\u00e0ng")) {
                Y = nArray2;
            } else if (((gr)fi.b()).Q() == 0) {
                Z = nArray2;
            }
            gw.q.fR();
            return true;
        }
        return false;
    }

    public static synchronized void r(int n2, int n3, int n4) {
        gu.a.d(n2, (byte)n3, n4);
    }

    public static synchronized int s() {
        return aa.length;
    }

    public static void e(int[] nArray) {
        if (nArray != null) {
            gu.a.d(nArray[0], (byte)nArray[1], nArray[2]);
        }
    }

    public static void f(int[] nArray) {
        if (nArray != null) {
            gu.a.n(nArray[0], nArray[1], nArray[2]);
        }
    }

    public static synchronized int ad() {
        return i;
    }

    public static synchronized int ac() {
        return jm;
    }

    public static synchronized void dR() {
        aa = new String[0];
    }

    public static synchronized String m(int n2) {
        if (n2 >= 0 && n2 < aa.length) {
            return aa[n2];
        }
        return "";
    }

    public static synchronized int[] b(int n2) {
        if (n2 >= 0 && n2 < aa.length) {
            int[] nArray = new int[3];
            nArray[0] = jm;
            nArray[1] = i;
            nArray[2] = n2;
            return nArray;
        }
        return null;
    }

    public static synchronized int v(String string) {
        String string2 = string.toLowerCase().trim();
        for (int i2 = 0; i2 < aa.length; ++i2) {
            if (aa[i2] == null || !aa[i2].toLowerCase().trim().startsWith(string2)) continue;
            return i2;
        }
        return -1;
    }

    public static synchronized boolean I(int n2) {
        if (lk == n2 && ah.length > 0) {
            jm = lk;
            i = bU;
            aa = ah;
            return true;
        }
        return false;
    }

    public static synchronized void hs() {
        lk = jm;
        bU = i;
        ah = aa;
    }

    public static synchronized void hr() {
        ah = new String[0];
        lk = -1;
    }
}

