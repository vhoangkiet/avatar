package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class fH {
    public static final fU d;
    public static boolean cm;
    public static final fU g;
    public static final fU h;
    public static final fU i;
    public static boolean cl;
    public static final fU b;
    public static Vector aN;
    public static final fU f;
    public static final fU j;
    public static final fU c;
    public static final fU a;
    public static final fU e;
    public static int[] E;

    static {
        a = new fU();
        b = new fU();
        c = new fU();
        new fU();
        d = new fU();
        e = new fU();
        f = new fU();
        g = new fU();
        h = new fU();
        i = new fU();
        j = new fU();
    }

    public static boolean c(int[] nArray) {
        if (!cm) {
            return false;
        }
        cm = false;
        E = nArray;
        g.fR();
        return true;
    }

    public static void fz() {
        aN = null;
        c.fR();
    }

    public static boolean b(Vector vector) {
        if (!cl) {
            return false;
        }
        cl = false;
        aN = vector;
        b.fR();
        return true;
    }

    public static void fA() {
        a.fR();
        b.fR();
        c.fR();
        d.fR();
        e.fR();
        f.fR();
        g.fR();
        h.fR();
        i.fR();
        j.fR();
    }

    public static int F() {
        int[] nArray = E;
        if (E != null && nArray.length > 0) {
            return nArray.length - 1;
        }
        return 0;
    }

}

