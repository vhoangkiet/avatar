package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fE
implements be,
Runnable {
    private static long L;
    public static final int[] D;
    private static final int[][] m;
    private final int iK;
    public static final String[] Q;
    public fE(int n2) {
        this.iK = n2;
    }

    static {
        m = new int[59][];
        int[] nArray = new int[32];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        nArray[3] = 3;
        nArray[4] = 4;
        nArray[5] = 5;
        nArray[6] = 6;
        nArray[7] = 7;
        nArray[8] = 8;
        nArray[9] = 9;
        nArray[10] = 10;
        nArray[11] = 11;
        nArray[12] = 12;
        nArray[13] = 13;
        nArray[14] = 14;
        nArray[15] = 15;
        nArray[16] = 16;
        nArray[17] = 17;
        nArray[18] = 18;
        nArray[19] = 21;
        nArray[20] = 23;
        nArray[21] = 25;
        nArray[22] = 27;
        nArray[23] = 28;
        nArray[24] = 29;
        nArray[25] = 30;
        nArray[26] = 33;
        nArray[27] = 34;
        nArray[28] = 55;
        nArray[29] = 56;
        nArray[30] = 57;
        nArray[31] = 58;
        D = nArray;
        String[] stringArray = new String[32];
        stringArray[0] = "Khu m\u1eb7t tr\u1eddi";
        stringArray[1] = "Khu quay s\u1ed1 c\u0169";
        stringArray[2] = "Khu \u0111\u1ea5u gi\u00e1 c\u0169";
        stringArray[3] = "Khu \u0103n xin tr\u00e1i";
        stringArray[4] = "Khu c\u01b0\u1edbi clan";
        stringArray[5] = "Khu t\u00e0i x\u1ec9u";
        stringArray[6] = "Khu c\u00f4 gi\u00e1o";
        stringArray[7] = "D\u01b0\u1edbi khu c\u00f4 gi\u00e1o";
        stringArray[8] = "Khu 4 con v\u1ecbt";
        stringArray[9] = "Khu gi\u1ea3i tr\u00ed";
        stringArray[10] = "Khu l\u1ec5 \u0111\u01b0\u1eddng";
        stringArray[11] = "Khu c\u00f4ng vi\u00ean";
        stringArray[12] = "Khu tr\u1ed1ng";
        stringArray[13] = "Khu sinh th\u00e1i";
        stringArray[14] = "Khu c\u00e1 r\u00f4";
        stringArray[15] = "Khu c\u00e1 l\u00f3c";
        stringArray[16] = "Khu c\u00e1 m\u1eadp";
        stringArray[17] = "Khu ngo\u1ea1i \u00f4";
        stringArray[18] = "Khu nh\u00e0 t\u00f9";
        stringArray[19] = "Khu nh\u00e0 \u1edf";
        stringArray[20] = "Khu mua s\u1eafm";
        stringArray[21] = "N\u00f4ng tr\u1ea1i";
        stringArray[22] = "\u0110\u1ea3o Hawai";
        stringArray[23] = "Bi\u1ec3n Hawai";
        stringArray[24] = "Bi\u1ec3n Hawai tr\u00e1i";
        stringArray[25] = "Bi\u1ec3n Hawai ph\u1ea3i";
        stringArray[26] = "Ai c\u1eadp";
        stringArray[27] = "Sa m\u1ea1c";
        stringArray[28] = "V\u0110B\u0110";
        stringArray[29] = "Map ph\u00f9 th\u1ee7y";
        stringArray[30] = "Tr\u00e1i ph\u00f9 th\u1ee7y";
        stringArray[31] = "Ph\u1ea3i ph\u00f9 th\u1ee7y";
        Q = stringArray;
        L = 30000L;
        fE.m(0, 36, 97);
        fE.m(1, 300, 97);
        fE.m(2, 168, 157);
        fE.m(3, 192, 153);
        fE.m(4, 336, 157);
        fE.m(5, 360, 157);
        fE.m(6, 264, 157);
        fE.m(7, 36, 97);
        fE.m(8, 264, 157);
        fE.m(9, 258, 156);
        fE.m(10, 336, 181);
        fE.m(11, 474, 156);
        fE.m(12, 594, 156);
        fE.m(13, 114, 156);
        fE.m(14, 468, 97);
        fE.m(15, 36, 97);
        fE.m(16, 324, 157);
        fE.m(17, 282, 108);
        fE.m(18, 108, 205);
        fE.m(21, 546, 132);
        fE.m(23, 594, 156);
        fE.m(25, 186, 108);
        fE.m(27, 354, 132);
        fE.m(28, 360, 157);
        fE.m(29, 348, 133);
        fE.m(30, 36, 133);
        fE.m(33, 282, 156);
        fE.m(34, 276, 133);
        fE.m(55, 282, 108);
        fE.m(56, 348, 325);
        fE.m(57, 468, 169);
        fE.m(58, 36, 217);
    }

    @Override
    public final void aT() {
        fh fh2;
        if ((fh2 = fi.b()) != null) {
            fL.J("Kh\u00f4ng th\u1ec3 chuy\u1ec3n map khi \u0111ang b\u1eadt: " + fh2.toString());
            return;
        }
        if (fv.a.w() == this.iK) {
            fL.J("B\u1ea1n \u0111ang \u1edf map n\u00e0y r\u1ed3i!");
            return;
        }
        if (!fE.boolean_m(this.iK)) {
            fL.J("Map id " + this.iK + " ch\u01b0a \u0111\u01b0\u1ee3c h\u1ed7 tr\u1ee3 di chuy\u1ec3n nhanh!");
            return;
        }
        fv.a.fg();
        new Thread(this).start();
    }

    public static boolean a(int n2, int n3, int n4) {
        fv fv2;
        int n5;
        if ((n5 = (fv2 = fv.a).w()) == n2) {
            return true;
        }
        if (n2 == 110) {
            if (n5 != 21) {
                if (!fE.u(21)) {
                    return false;
                }
                fU.f(3500L);
            }
            if (fv2.w() == 21) {
                int n6 = fv2.w();
                fv2.fd();
                fE.a(n6, L);
            }
            if (fv2.w() == 110) {
                return true;
            }
            return false;
        }
        if (!fE.boolean_m(n2)) {
            return false;
        }
        if (fE.r(n5) && (fv2.x() == 2 || fv2.x() == 13)) {
            fv2.ff();
            fU.f(1000L);
        }
        if (fE.boolean_n(n2)) {
            return fE.b(n2, n3, n4);
        }
        if (n2 == 25) {
            return fE.Q();
        }
        if (n2 == 21) {
            return fE.R();
        }
        if (!(fE.o(n2) || fE.p(n2) || fE.q(n2))) {
            return false;
        }
        if (fE.q(n2, fv2.w())) {
            return fE.v(n2);
        }
        return fE.w(n2);
    }

    public static boolean p(int n2) {
        if (n2 == 33 || n2 == 34) {
            return true;
        }
        return false;
    }

    public static boolean u(int n2) {
        return fE.a(n2, -1, -1);
    }

    public static int[] a(int n2) {
        if (fE.boolean_m(n2)) {
            return m[n2];
        }
        return null;
    }

    public static boolean r(int n2) {
        if (n2 >= 14 && n2 <= 16) {
            return true;
        }
        return false;
    }

    public static boolean a(int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv.a.w() == n2) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    static boolean q(int n2, int n3) {
        if (fE.o(n2) && fE.o(n3) || fE.p(n2) && fE.p(n3) || fE.q(n2) && fE.q(n3)) {
            return true;
        }
        return false;
    }

    public static boolean boolean_m(int n2) {
        if (n2 >= 0 && n2 <= 58 && m[n2] != null) {
            return true;
        }
        return false;
    }

    private static boolean w(int n2) {
        fv fv2 = fv.a;
        if (!fE.P()) {
            return false;
        }
        if (fv2.D()) {
            fv2.aS(2);
            fv2.T(9);
            if (!fE.b(L)) {
                return false;
            }
            fU.f(500L);
            int n3 = fv2.w();
            fv2.k(5, 0, fE.int_n(n2));
            if (!fE.a(n3, L)) {
                return false;
            }
            if (fv2.w() == n2) {
                return true;
            }
            fU.f(4000L);
        }
        if (fv2.w() == n2 || fE.v(n2)) {
            return true;
        }
        return false;
    }

    private static boolean R() {
        fv fv2 = fv.a;
        if (!fE.P()) {
            return false;
        }
        if (fv2.D()) {
            fv2.aS(0);
            fv2.T(11);
            if (!fE.b(L)) {
                return false;
            }
        }
        return true;
    }

    private static boolean Q() {
        fv fv2;
        int n2;
        if ((n2 = (fv2 = fv.a).w()) == 24 || n2 == 53) {
            fv2.fe();
            if (!fE.a(n2, L)) {
                return false;
            }
            if (fv2.w() == 25) {
                return true;
            }
        }
        if (!fE.P()) {
            return false;
        }
        if (fv2.E()) {
            fv2.eu();
        }
        if (fv2.D()) {
            fv2.F(et.bK);
            fv2.aS(7);
            fv2.T(10);
            if (!fE.b(L << 1)) {
                fv2.eu();
                return false;
            }
        }
        fv2.eu();
        return true;
    }

    public static boolean c(long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (!fv.a.D()) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    public static boolean q(int n2) {
        if (n2 >= 55 && n2 <= 58) {
            return true;
        }
        return false;
    }

    public static boolean b(long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv.a.D()) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    static boolean s(int n2) {
        if (n2 >= 0 && n2 <= 8 || n2 == 10 || n2 == 11) {
            return true;
        }
        return false;
    }

    private static void m(int n2, int n3, int n4) {
        int[] nArray = new int[2];
        nArray[0] = n3;
        nArray[1] = n4;
        fE.m[n2] = nArray;
    }

    public static boolean boolean_n(int n2) {
        if (n2 >= 0 && n2 <= 18 || n2 == 23) {
            return true;
        }
        return false;
    }

    public static boolean a(int n2, int n3, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv.a.w() == n2 && fv.a.B() == n3) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    private static boolean v(int n2) {
        fv fv2 = fv.a;
        int[] nArray = m[n2];
        int n3 = fv2.w();
        fv2.V(nArray[0], nArray[1]);
        fv2.aT(fE.int_m(n2));
        return fE.a(n3, L);
    }

    private static boolean b(int n2, int n3, int n4) {
        fv fv2;
        if (!((fv2 = fv.a).D() || fE.boolean_n(fv2.w()) || fE.P())) {
            return false;
        }
        if (fv2.D()) {
            int n5 = n2 == 13 ? 1 : (n2 == 9 ? 3 : (n2 == 23 ? 4 : (fE.s(n2) ? 5 : 6)));
            fv2.aS(n5);
            fv2.T(9);
            if (!fE.b(L)) {
                return false;
            }
            if (fv2.w() == n2) {
                return true;
            }
            fU.f(3500L);
        }
        if (fv2.w() != n2) {
            int[] nArray = m[n2];
            int n6 = fv2.w();
            fv2.V(n3 >= 0 ? n3 : nArray[0], n4 >= 0 ? n4 : nArray[1]);
            fv2.W(n2, -1);
            if (!fE.a(n6, L)) {
                return false;
            }
        }
        return true;
    }

    private static boolean P() {
        fv fv2;
        if (!(fv2 = fv.a).D()) {
            fv2.fc();
            if (!fv2.D()) {
                return false;
            }
            fU.f(1000L);
        }
        return true;
    }

    static int int_m(int n2) {
        if (n2 == 27 || n2 == 33 || n2 == 55) {
            return 17;
        }
        if (n2 == 28 || n2 == 34 || n2 == 56) {
            return 18;
        }
        if (n2 != 29 && n2 != 57) {
            return 20;
        }
        return 19;
    }

    static int int_n(int n2) {
        if (fE.o(n2)) {
            return 0;
        }
        if (fE.p(n2)) {
            return 1;
        }
        return 2;
    }

    public static boolean o(int n2) {
        if (n2 >= 27 && n2 <= 30) {
            return true;
        }
        return false;
    }

    public static boolean t(int n2) {
        int n3;
        fv fv2;
        if ((fv2 = fv.a).H()) {
            fv2.fj();
        }
        if (fv2.G()) {
            fv2.fi();
        }
        if (fv2.J()) {
            n3 = fv2.w();
            fv2.aN();
            if (fE.a(n3, L)) {
                fU.f(2000L);
            }
        }
        if (fv2.I()) {
            n3 = fv2.w();
            fv2.V(258, 156);
            fv2.fk();
            if (fE.a(n3, L)) {
                fU.f(3500L);
            }
        }
        return fE.u(n2);
    }

    @Override
    public final void run() {
        try {
            if (!fE.u(this.iK)) {
                fL.J("Kh\u00f4ng th\u1ec3 chuy\u1ec3n map!");
            }
            return;
        }
        finally {
            fv.a.eu();
        }
    }
}

