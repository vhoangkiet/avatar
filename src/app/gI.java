package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public final class gI {
    static int ll;
    static {
    }

    static boolean g(gv gv2) {
        if (gv2.k >= 0 && gv2.k * 60 - gv2.gP < 30) {
            return true;
        }
        return false;
    }

    public static Hashtable java_util_Hashtable_a(gu gu2, Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        if (hashtable != null) {
            Enumeration enumeration = hashtable.keys();
            while (enumeration.hasMoreElements()) {
                String string = (String)enumeration.nextElement();
                int n2 = gu2.t(string);
                int n3 = (Integer)hashtable.get(string);
                if (n2 == -1 || n3 <= 0) continue;
                gI.a(gu2, n2, n3, hashtable2, 0);
            }
        }
        return hashtable2;
    }

    static void a(Hashtable hashtable, int n2, int n3) {
        Integer n4;
        Integer n5;
        n5 = Integer.valueOf(n2);
        n4 = (Integer)hashtable.get(n5);
        hashtable.put(n5, new Integer((n4 == null ? 0 : n4) + n3));
    }

    public static int d(gu gu2, int n2) {
        for (int i2 = 0; i2 < 50; ++i2) {
            if (!gu2.D(i2) || (gu2.E(i2) ? gu2.K(i2) : i2) != n2) continue;
            return i2;
        }
        return -1;
    }

    public static int int_a(gu gu2, Hashtable hashtable) {
        if (hashtable != null) {
            Enumeration enumeration = hashtable.keys();
            while (enumeration.hasMoreElements()) {
                int n2;
                String string = (String)enumeration.nextElement();
                int n3 = gu2.t(string);
                if (n3 == -1 || (Integer)hashtable.get(string) <= 0 || (n2 = gI.a(gu2, n3, 0)) == -1) continue;
                return n2;
            }
        }
        return -1;
    }

    public static boolean f(gv gv2) {
        if (gv2.bi >= 6 || gv2.bh == -1) {
            return true;
        }
        return false;
    }

    public static int f(gu gu2, int n2) {
        int n3;
        if ((n3 = gr.b(n2 < 100 ? gu2.b() : gu2.c(), n2)) < 0) {
            return 0;
        }
        return n3;
    }

    public static Vector a(gu gu2, gv[] gvArray, Hashtable hashtable, Vector vector, Hashtable hashtable2, int n2) {
        int n3;
        Vector<Integer> vector2 = new Vector<Integer>();
        int n4 = gvArray.length;
        Enumeration enumeration = hashtable.keys();
        while (enumeration.hasMoreElements() && vector2.size() < n4) {
            Integer n5 = (Integer)enumeration.nextElement();
            int n6 = (Integer)hashtable.get(n5) - gI.a(gvArray, n5);
            if (n6 <= 0) continue;
            gI.b(vector2, n5, n6 + 2, n4);
        }
        for (n3 = 0; n3 < vector.size() && vector2.size() < n4; ++n3) {
            String string = (String)vector.elementAt(n3);
            Integer n7 = (Integer)hashtable2.get(string);
            int n8 = gu2.o(string);
            if (n7 != null && n7 > 0 && n8 != -1) {
                int n9 = gI.j(n7, gu2.w(n8)) + 2;
                fr.B("FARM chia " + string + " (c\u00e2y " + n8 + ", 1 \u00f4 ra " + gu2.w(n8) + ") c\u1ea7n " + n7 + " -> " + n9 + " \u00f4, \u0111\u00e3 chia " + vector2.size() + "/" + n4);
                gI.b(vector2, n8, n9, n4);
                continue;
            }
            fr.B("FARM chia b\u1ecf qua " + string + ": c\u00f2n " + n7 + ", id c\u00e2y " + n8 + (n8 == -1 ? " (KH\u00d4NG RA ID C\u00c2Y)" : ""));
        }
        n3 = vector2.size();
        while (vector2.size() < n4) {
            vector2.addElement(n2);
        }
        ll = n3;
        return vector2;
    }

    public static int[] a(gv[] gvArray, Vector vector, int n2, Hashtable hashtable) {
        int n3;
        int n4 = 0;
        Hashtable<Object, Boolean> hashtable2 = new Hashtable<Object, Boolean>();
        Enumeration enumeration = hashtable.keys();
        while (enumeration.hasMoreElements()) {
            hashtable2.put(enumeration.nextElement(), Boolean.TRUE);
        }
        for (n3 = 0; n3 < n2 && n3 < vector.size(); ++n3) {
            hashtable2.put(vector.elementAt(n3), Boolean.TRUE);
        }
        for (n3 = 0; n3 < gvArray.length; ++n3) {
            if (!gI.f(gvArray[n3])) continue;
            ++n4;
        }
        n3 = n2 - n4;
        Vector<Integer> vector2 = new Vector<Integer>();
        for (int i2 = 0; i2 < gvArray.length && vector2.size() < n3; ++i2) {
            gv gv2 = gvArray[i2];
            if (gI.f(gv2) || gv2.bi >= 5 || hashtable2.containsKey(gv2.bh) || gI.g(gv2)) continue;
            vector2.addElement(i2);
        }
        int[] nArray = new int[vector2.size()];
        for (int i3 = 0; i3 < nArray.length; ++i3) {
            nArray[i3] = (Integer)vector2.elementAt(i3);
        }
        return nArray;
    }

    static int a(gv[] gvArray, int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < gvArray.length; ++i2) {
            if (gvArray[i2] == null || gvArray[i2].bh != n2 || gvArray[i2].bi >= 6) continue;
            ++n3;
        }
        return n3;
    }

    public static void a(gu gu2, int n2, int n3, Hashtable hashtable, int n4) {
        short[] sArray = gu2.a(n2);
        short[] sArray2 = gu2.b(n2);
        if (sArray != null && sArray2 != null && n3 > 0 && n4 <= 3) {
            for (int i2 = 0; i2 < sArray.length && i2 < sArray2.length; ++i2) {
                int n5 = sArray2[i2] * n3 - gI.f(gu2, sArray[i2]);
                if (n5 <= 0) continue;
                int n6 = gI.d(gu2, sArray[i2]);
                if (n6 != -1) {
                    gI.a(hashtable, n6, gI.j(n5, gu2.w(n6)));
                    continue;
                }
                int n7 = gI.e(gu2, sArray[i2]);
                if (n7 == -1 || n7 == n2) continue;
                gI.a(gu2, n7, n5, hashtable, n4 + 1);
            }
        }
    }

    static int a(gu gu2, int n2, int n3) {
        if (gr.boolean_a(gu2, n2)) {
            return n2;
        }
        if (n3 >= 3) {
            return -1;
        }
        short[] sArray = gu2.a(n2);
        short[] sArray2 = gu2.b(n2);
        for (int i2 = 0; sArray != null && sArray2 != null && i2 < sArray.length && i2 < sArray2.length; ++i2) {
            int n4;
            int n5;
            if (gI.f(gu2, sArray[i2]) >= sArray2[i2] || (n5 = gI.e(gu2, sArray[i2])) == -1 || n5 == n2 || (n4 = gI.a(gu2, n5, n3 + 1)) == -1) continue;
            return n4;
        }
        return -1;
    }

    static void b(Vector vector, int n2, int n3, int n4) {
        for (int i2 = 0; i2 < n3 && vector.size() < n4; ++i2) {
            vector.addElement(n2);
        }
    }

    public static int j(int n2, int n3) {
        if (n2 <= 0) {
            return 0;
        }
        int n4 = n3 > 0 ? n3 : 1;
        return (n2 + n4 - 1) / n4;
    }

    public static int e(gu gu2, int n2) {
        int[] nArray = gu2.int_arr_d();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (gu2.Q(nArray[i2]) != n2) continue;
            return nArray[i2];
        }
        return -1;
    }
}

