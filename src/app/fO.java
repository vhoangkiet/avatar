package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Vector;

public final class fO {
    private static final Vector aO;
    private static final Hashtable i;
    public static boolean co;
    private static final Hashtable h;

    static {
        co = true;
        aO = new Vector();
        h = new Hashtable();
        i = new Hashtable();
    }

    public static synchronized int h(String string) {
        Integer n2;
        if ((n2 = (Integer)i.get(string)) != null) {
            return n2;
        }
        return -1;
    }

    public static synchronized void e(String string, int n2) {
        if (string != null && n2 >= 2000000000) {
            i.put(string, n2);
            if (co) {
                if (!h.containsKey(string)) {
                    aO.addElement(string);
                }
                h.put(string, n2);
            }
        }
    }

    public static synchronized String g(int n2) {
        return (String)aO.elementAt(n2);
    }

    public static synchronized int s() {
        return aO.size();
    }

    public static synchronized int p(int n2) {
        Integer n3;
        if ((n3 = (Integer)h.get(aO.elementAt(n2))) != null) {
            return n3;
        }
        return -1;
    }

    public static synchronized void dR() {
        aO.removeAllElements();
        h.clear();
    }
}

