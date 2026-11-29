package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hP {
    private static int[] an;
    private static long bN;
    private static Vector bp;
    private static int[] am;
    private static String gu;
    static {
        int[] nArray = new int[5];
        nArray[0] = 16;
        nArray[1] = 36;
        nArray[2] = 42;
        nArray[3] = 10;
        nArray[4] = 106;
        am = nArray;
        int[] nArray2 = new int[5];
        nArray2[0] = 0;
        nArray2[1] = 0;
        nArray2[2] = 0;
        nArray2[3] = 1;
        nArray2[4] = 0;
        an = nArray2;
        bN = 3000L;
        bp = new Vector();
    }

    public static void jB() {
        a a2 = new a();
        fF.a(a2);
        try {
            bp.removeAllElements();
            hO hO2 = hO.a;
            for (int i2 = 0; i2 < am.length; ++i2) {
                int n2;
                gu = null;
                fr.B("GHI NPC " + am[i2] + " menu " + an[i2]);
                hO2.k(am[i2], an[i2], 0);
                fU.f(bN);
                if (am[i2] != 16 && am[i2] != 106 || (n2 = hY.J(gu == null ? "" : gu)) == -1) continue;
                fr.B("GHI trang 2 cho nhi\u1ec7m v\u1ee5 ".concat(String.valueOf(n2)));
                hO2.d(am[i2] == 106 ? 26 : 22, 0, n2, -1);
                fU.f(bN);
            }
            return;
        }
        finally {
            fF.b(a2);
        }
    }

    static void d(String string, String string2, String string3) {
        String string4 = string + " | " + string2 + " | " + string3;
        bp.addElement(string4);
        gu = string3;
        fr.B("GHI ".concat(String.valueOf(string4)));
    }

    public static void jA() {
        if (fi.b() != null) {
            fL.K("H\u00e3y t\u1eaft auto tr\u01b0\u1edbc khi ghi l\u1eddi NPC!");
            return;
        }
        fL.J("\u0110ang h\u1ecfi 5 NPC nhi\u1ec7m v\u1ee5, xem NST/mod_log_<t\u00ean nh\u00e2n v\u1eadt>.txt");
        new Thread(new Runnable(){
            @Override
            public void run() {
                hP.jB();
            }
        }).start();
    }

    static final class a
    extends fF {
        a() {
        }

        static {
        }

        @Override
        public boolean a(int n2, byte by2, String[] stringArray, String string, String string2) {
            hN.s(n2, string);
            hP.d("-59 npc " + n2 + " type " + by2, string, string2);
            return false;
        }

        @Override
        public boolean c(String string, String string2) {
            hP.d("-58", string, string2);
            return false;
        }
    }
}

