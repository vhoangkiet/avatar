package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class gm {
    public static int kf;
    public static String fM;
    public static int kh;
    public static int kd;
    public static int kg;
    public static String fN;
    public static int ki;
    public static int ke;
    public static String fP;
    public static int kc;
    public static String fO;
    public static boolean[] k;
    static {
        fM = "avatar/Chuc mung sinh nhat";
        fN = "";
        k = new boolean[7];
        fO = "4:8,6:8,7:8,10:5,1:5,43:14";
        fP = "50:20,54:10";
    }

    static String n(String string) {
        if (string == null) {
            return "";
        }
        return string.replace((char)59, (char)44);
    }

    public static void aa(String string) {
        String string2 = gm.u();
        boolean bl2 = fK.e("EventSettings_".concat(String.valueOf(string)), string2);
        fr.B("CAIDAT l\u01b0u Auto s\u1ef1 ki\u1ec7n c\u1ee7a \"" + string + "\" v\u00e0o kho " + fK.h("EventSettings_".concat(String.valueOf(string))) + (bl2 ? ": xong " : ": L\u1ed6I ") + string2);
    }

    public static void h() {
        kc = 0;
        kd = 0;
        ke = 0;
        kf = 0;
        kg = 0;
        fM = "avatar/Chuc mung sinh nhat";
        kh = 0;
        fN = "";
        k = new boolean[7];
        fO = "4:8,6:8,7:8,10:5,1:5,43:14";
        fP = "50:20,54:10";
        ki = 0;
    }

    public static String u() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(kc).append(59).append(kd).append(59).append(ke).append(59).append(kf).append(59).append(kg).append(59);
        stringBuffer.append(gm.n(fM)).append(59).append(kh).append(59).append(gm.n(fN)).append(59);
        for (int i2 = 0; i2 < k.length; ++i2) {
            stringBuffer.append(k[i2] ? 49 : 48);
        }
        stringBuffer.append(59).append(gm.n(fO)).append(59).append(gm.n(fP)).append(59).append(ki);
        return stringBuffer.toString();
    }

    public static void Z(String string) {
        if (string != null) {
            String[] stringArray = gm.a(string, (char)59);
            kc = gm.a(stringArray, 0, kc);
            kd = gm.a(stringArray, 1, kd);
            ke = gm.a(stringArray, 2, ke);
            kf = gm.a(stringArray, 3, kf);
            kg = gm.a(stringArray, 4, kg);
            fM = gm.a(stringArray, 5, fM);
            kh = gm.a(stringArray, 6, kh);
            fN = gm.a(stringArray, 7, fN);
            if (stringArray.length > 8) {
                boolean[] blArray = new boolean[7];
                for (int i2 = 0; i2 < blArray.length; ++i2) {
                    int n2 = i2;
                    blArray[n2] = n2 < stringArray[8].length() ? (stringArray[8].charAt(i2) == 49) : k[i2];
                }
                k = blArray;
            }
            fO = gm.a(stringArray, 9, fO);
            fP = gm.a(stringArray, 10, fP);
            ki = gm.a(stringArray, 11, ki);
        }
    }

    public static boolean X() {
        if (kh == 0) {
            return true;
        }
        return false;
    }

    public static String[] a(String string, char c2) {
        Vector<String> vector = new Vector<String>();
        int n2 = 0;
        while (true) {
            int n3;
            if ((n3 = string.indexOf(c2, n2)) < 0) {
                vector.addElement(string.substring(n2));
                String[] objectArray = new String[vector.size()];
                vector.copyInto(objectArray);
                return objectArray;
            }
            vector.addElement(string.substring(n2, n3));
            n2 = n3 + 1;
        }
    }

    static String a(String[] stringArray, int n2, String string) {
        if (n2 < stringArray.length) {
            return stringArray[n2];
        }
        return string;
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

    public static void U(String string) {
        gm.h();
        String string2 = fK.i("EventSettings_".concat(String.valueOf(string)));
        fr.B("CAIDAT n\u1ea1p Auto s\u1ef1 ki\u1ec7n c\u1ee7a \"" + string + "\" t\u1eeb kho " + fK.h("EventSettings_".concat(String.valueOf(string))) + (string2 == null ? ": ch\u01b0a c\u00f3, d\u00f9ng m\u1eb7c \u0111\u1ecbnh" : ": ".concat(String.valueOf(string2))));
        gm.Z(string2);
    }

}

