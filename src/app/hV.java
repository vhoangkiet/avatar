package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hV {
    public static String fV;
    public static boolean[] k;
    public static int ny;
    public static String gz;
    public static boolean[] n;
    public static int kn;
    public static int lm;
    public static int nw;
    public static String fU;
    public static int jz;
    private static int nA;
    private static int nB;
    public static int nx;
    public static int nz;

    static {
        n = new boolean[7];
        k = new boolean[3];
        fV = "43";
        fU = "33";
        gz = "50:20,54:10";
        lm = 30;
        nA = -1;
        nB = -1;
    }

    public static boolean h(String string) {
        String string2 = hV.u();
        boolean bl2 = fK.e("QuestSettings_".concat(String.valueOf(string)), string2);
        fr.B("CAIDAT l\u01b0u Auto nhi\u1ec7m v\u1ee5 c\u1ee7a \"" + string + "\" v\u00e0o kho " + fK.h("QuestSettings_".concat(String.valueOf(string))) + (bl2 ? ": xong " : ": L\u1ed6I ") + string2);
        return bl2;
    }

    public static void Z(String string) {
        if (string != null) {
            String[] stringArray = app.hY.a(string, (char)59);
            n = hV.a(stringArray, 0, n);
            k = hV.a(stringArray, 1, k);
            fV = hV.a(stringArray, 2, fV);
            fU = hV.a(stringArray, 3, fU);
            gz = hV.a(stringArray, 4, gz);
            nw = hV.a(stringArray, 5, nw);
            kn = hV.a(stringArray, 6, kn);
            nx = hV.a(stringArray, 7, nx);
            lm = hV.a(stringArray, 8, lm);
            jz = hV.a(stringArray, 9, jz);
            ny = hV.a(stringArray, 10, ny);
            nz = hV.a(stringArray, 11, nz);
            nA = hV.a(stringArray, 12, nA);
            nB = hV.a(stringArray, 13, nB);
        }
    }

    static String n(String string) {
        if (string == null) {
            return "";
        }
        return string.replace((char)59, (char)44);
    }

    static void a(StringBuffer stringBuffer, boolean[] blArray) {
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            stringBuffer.append(blArray[i2] ? 49 : 48);
        }
    }

    static boolean[] a(String[] stringArray, int n2, boolean[] blArray) {
        if (n2 >= stringArray.length) {
            return blArray;
        }
        boolean[] blArray2 = new boolean[blArray.length];
        for (int i2 = 0; i2 < blArray2.length; ++i2) {
            int n3 = i2;
            blArray2[n3] = n3 < stringArray[n2].length() ? (stringArray[n2].charAt(i2) == 49) : blArray[i2];
        }
        return blArray2;
    }

    static int a(String[] stringArray, int n2, int n3) {
        if (n2 < stringArray.length) {
            try {
                return Integer.parseInt(stringArray[n2].trim());
            }
            catch (Exception exception) {}
        }
        return n3;
    }

    public static void h() {
        n = new boolean[7];
        k = new boolean[3];
        fV = "43";
        fU = "33";
        gz = "50:20,54:10";
        nw = 0;
        kn = 0;
        nx = 0;
        lm = 30;
        jz = 0;
        ny = 0;
        nz = 0;
        nA = -1;
        nB = -1;
    }

    public static boolean aV() {
        if (nz == 1) {
            return true;
        }
        return false;
    }

    public static void U(String string) {
        hV.h();
        String string2 = fK.i("QuestSettings_".concat(String.valueOf(string)));
        fr.B("CAIDAT n\u1ea1p Auto nhi\u1ec7m v\u1ee5 c\u1ee7a \"" + string + "\" t\u1eeb kho " + fK.h("QuestSettings_".concat(String.valueOf(string))) + (string2 == null ? ": ch\u01b0a c\u00f3, d\u00f9ng m\u1eb7c \u0111\u1ecbnh" : ": ".concat(String.valueOf(string2))));
        hV.Z(string2);
    }

    static String a(String[] stringArray, int n2, String string) {
        if (n2 < stringArray.length) {
            return stringArray[n2];
        }
        return string;
    }

    public static String u() {
        StringBuffer stringBuffer = new StringBuffer();
        hV.a(stringBuffer, n);
        stringBuffer.append(59);
        hV.a(stringBuffer, k);
        stringBuffer.append(59).append(hV.n(fV)).append(59).append(hV.n(fU)).append(59).append(hV.n(gz));
        stringBuffer.append(59).append(nw).append(59).append(kn).append(59).append(nx).append(59).append(lm);
        stringBuffer.append(59).append(jz).append(59).append(ny).append(59).append(nz);
        stringBuffer.append(59).append(nA).append(59).append(nB);
        return stringBuffer.toString();
    }
}

