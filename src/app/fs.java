package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class fs
implements be,
Runnable {
    private static boolean ca;
    private final int iC;
    public fs(int n2) {
        this.iC = n2;
    }

    static {
    }

    public static boolean a(el el2) {
        String string;
        if ((string = el2.X) != null && string.length() != 0 && hX.x(string).indexOf("vinh vien") < 0) {
            for (int i2 = 0; i2 < string.length(); ++i2) {
                if (string.charAt(i2) < 48 || string.charAt(i2) > 57) continue;
                return true;
            }
            return false;
        }
        return false;
    }

    static boolean a(int n2, int[] nArray) {
        for (int i2 = 0; nArray != null && i2 < nArray.length; ++i2) {
            if (nArray[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public static Vector a(long l2) {
        int n2 = fH.b.H();
        fH.aN = null;
        fH.cl = true;
        fv.a.fh();
        fH.b.b(n2, l2);
        fH.cl = false;
        return fH.aN;
    }

    @Override
    public final void aT() {
        Class<fs> clazz = fs.class;
        synchronized (fs.class) {
            if (ca) {
                // ** MonitorExit[var1_1] (shouldn't be in output)
                return;
            }
            ca = true;
            // ** MonitorExit[var1_1] (shouldn't be in output)
            fv.a.fg();
            new Thread(this).start();
            return;
        }
    }

    public static int a(int n2, long l2) {
        Vector vector = fs.a(l2);
        int n3 = 0;
        if (vector != null) {
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                Object e2 = vector.elementAt(i2);
                if (!(e2 instanceof el) || !fs.o(n2, ((el)e2).P)) continue;
                fv.a.X(((el)e2).P, 1);
                ++n3;
                fU.f(50L);
            }
        }
        return n3;
    }

    public static boolean o(int n2, int n3) {
        switch (n2) {
            case 1: {
                if (n3 == 443 || n3 == 447 || n3 == 448) {
                    return true;
                }
                return false;
            }
            case 2: {
                if (n3 == 444 || n3 == 449 || n3 >= 451 && n3 <= 456) {
                    return true;
                }
                return false;
            }
            case 3: {
                if (n3 == 2135) {
                    return true;
                }
                return false;
            }
            case 4: {
                if (n3 == 2136) {
                    return true;
                }
                return false;
            }
            case 5: {
                if (n3 == 2135 || n3 == 2136) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static int a(Vector vector, int n2, boolean bl2) {
        int[] nArray;
        int n3 = 0;
        if (bl2) {
            int[] nArray2 = new int[1];
            nArray = nArray2;
            nArray2[0] = 4;
        } else {
            int[] nArray3 = new int[2];
            nArray3[0] = 3;
            nArray = nArray3;
            nArray3[1] = 4;
        }
        int[] nArray4 = nArray;
        for (int i2 = 0; i2 < nArray4.length; ++i2) {
            for (int i3 = 0; i3 < vector.size() && n3 < n2; ++i3) {
                Object e2 = vector.elementAt(i3);
                if (!(e2 instanceof el) || !fs.o(nArray4[i2], ((el)e2).P)) continue;
                fv.a.X(((el)e2).P, 1);
                ++n3;
                fU.f(50L);
            }
        }
        return n3;
    }

    @Override
    public final void run() {
        int n2;
        try {
            n2 = fs.a(this.iC, 5000L);
        }
        finally {
            ca = false;
            fv.a.eu();
        }
        if (fi.b() == null) {
            fL.K("\u0110\u00e3 b\u1ecf " + n2 + " v\u1eadt ph\u1ea9m");
        }
    }

    public static int a(Vector vector, int[] nArray) {
        int n2 = 0;
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof el) || !fs.a((el)e2) || fs.a((int)((el)e2).P, nArray)) continue;
            fr.B("B\u1ece \u0111\u1ed3 ng\u00e0y " + ((el)e2).P + " (" + ((el)e2).X + ")");
            fv.a.X(((el)e2).P, 1);
            ++n2;
            fU.f(50L);
        }
        return n2;
    }
}

