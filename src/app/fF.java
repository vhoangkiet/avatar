package app;
/*
 * Decompiled with CFR 0.152.
 */
public abstract class fF {
    private static fF a;
    static {
    }

    public static synchronized fF a() {
        return a;
    }

    public static synchronized void a(fF fF2) {
        a = fF2;
    }

    public boolean c(String string, String string2) {
        return false;
    }

    public static boolean b(int n2, byte by2, String string, String[] stringArray) {
        fF fF2;
        if ((fF2 = fF.a()) != null && fF2.a(n2, by2, string, stringArray)) {
            return true;
        }
        return false;
    }

    public boolean a(byte by2, int n2, byte by3, String string, short[] sArray, String[] stringArray) {
        return false;
    }

    public static boolean b(String string) {
        fF fF2;
        if ((fF2 = fF.a()) != null && string != null && fF2.g(string)) {
            return true;
        }
        return false;
    }

    public static boolean b(int n2, byte by2, String[] stringArray, String string, String string2) {
        fF fF2;
        if ((fF2 = fF.a()) != null && stringArray != null && fF2.a(n2, by2, stringArray, string, string2)) {
            return true;
        }
        return false;
    }

    public static boolean d(String string, String string2) {
        fF fF2;
        if ((fF2 = fF.a()) != null && string != null && string2 != null && fF2.c(string, string2)) {
            return true;
        }
        return false;
    }

    public void ac(int n2, int n3) {
    }

    public boolean g(String string) {
        return false;
    }

    public static void ad(int n2, int n3) {
        fF fF2;
        if ((fF2 = fF.a()) != null) {
            fF2.ac(n2, n3);
        }
    }

    public boolean a(int n2, byte by2, String string, String[] stringArray) {
        return false;
    }

    public static synchronized void b(fF fF2) {
        if (a == fF2) {
            a = null;
        }
    }

    public static boolean b(byte by2, int n2, byte by3, String string, short[] sArray, String[] stringArray) {
        fF fF2;
        if ((fF2 = fF.a()) != null && stringArray != null && fF2.a(by2, n2, by3, string, sArray, stringArray)) {
            return true;
        }
        return false;
    }

    public boolean a(int n2, byte by2, String[] stringArray, String string, String string2) {
        return false;
    }
}

