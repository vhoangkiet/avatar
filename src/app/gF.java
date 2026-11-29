package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class gF {
    private static String[] aa;
    public static boolean dn;

    static {
        aa = new String[0];
    }

    public static void bA(int n2) {
        if (n2 >= 0 && n2 < gF.s()) {
            fU.f(20L);
            gu.a.bv(n2);
        }
    }

    public static boolean c(Vector vector) {
        if (dn && fi.b() instanceof gs && gu.a.w() == 110) {
            dn = false;
            int n2 = vector == null ? 0 : vector.size();
            String[] stringArray = new String[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                G g2 = (G)vector.elementAt(i2);
                stringArray[i2] = g2 == null || g2.k == null ? "" : g2.k;
            }
            Class<gF> clazz = gF.class;
            synchronized (gF.class) {
                aa = stringArray;
                // ** MonitorExit[var3_4] (shouldn't be in output)
                gs.l.fR();
                return true;
            }
        }
        return false;
    }

    public static synchronized int s() {
        return aa.length;
    }

    public static synchronized void dR() {
        aa = new String[0];
    }

    public static synchronized int v(String string) {
        String string2 = string.toLowerCase().trim();
        for (int i2 = 0; i2 < aa.length; ++i2) {
            if (aa[i2] == null || !aa[i2].toLowerCase().trim().startsWith(string2)) continue;
            return i2;
        }
        return -1;
    }
}

