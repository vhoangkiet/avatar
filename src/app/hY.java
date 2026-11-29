package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hY {
    private static String[] aB;
    private static String[] aC;
    private static String[] aA;

    static {
        String[] stringArray = new String[10];
        stringArray[0] = "m\u1ed9t";
        stringArray[1] = "hai";
        stringArray[2] = "ba";
        stringArray[3] = "b\u1ed1n";
        stringArray[4] = "n\u0103m";
        stringArray[5] = "s\u00e1u";
        stringArray[6] = "b\u1ea3y";
        stringArray[7] = "t\u00e1m";
        stringArray[8] = "ch\u00edn";
        stringArray[9] = "m\u01b0\u1eddi";
        aA = stringArray;
        String[] stringArray2 = new String[4];
        stringArray2[0] = "phan thuong";
        stringArray2[1] = "nhan thuong";
        stringArray2[2] = "phan qua";
        stringArray2[3] = "qua tang cua";
        aB = stringArray2;
        String[] stringArray3 = new String[5];
        stringArray3[0] = "da nhan";
        stringArray3[1] = "da hoan thanh";
        stringArray3[2] = "da xong";
        stringArray3[3] = "hoan thanh roi";
        stringArray3[4] = "da lam xong";
        aC = stringArray3;
    }

    public static String A(String string) {
        if (string == null) {
            return "";
        }
        int n2 = string.indexOf(10);
        return fy.f(n2 >= 0 ? string.substring(0, n2) : string);
    }

    static int q(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return -1;
        }
    }

    public static int H(String string) {
        for (int i2 = string.length() - 3; i2 >= 0; --i2) {
            if (string.charAt(i2) != 32 || string.charAt(i2 + 1) != 45 || string.charAt(i2 + 2) != 32) continue;
            return i2;
        }
        return -1;
    }

    public static boolean C(String string) {
        String string2 = hX.x(string);
        for (int i2 = 0; i2 < aC.length; ++i2) {
            if (string2.indexOf(aC[i2]) < 0) continue;
            return true;
        }
        return false;
    }

    public static Vector a(String string, boolean bl2) {
        String string2;
        Vector<hR> vector = new Vector<hR>();
        if (string == null) {
            return vector;
        }
        String[] stringArray = app.hY.a(string, (char)10);
        for (int i2 = 0; i2 < stringArray.length && !hY.B(string2 = stringArray[i2].trim()); ++i2) {
            String string3;
            if (!string2.startsWith("- ") || hY.C(string2)) continue;
            int n2 = hY.H(string2);
            int n3 = n2 != -1 && string2.indexOf(47) != -1 ? 1 : 0;
            hR hR2 = null;
            if (n3 != 0) {
                String string4;
                int n4;
                string3 = string2.substring(2, n2).trim();
                if ((!bl2 || string3.startsWith("Thu ho\u1ea1ch")) && (n4 = (string4 = string2.substring(n2 + 3).trim()).indexOf(47)) > 0) {
                    int n5 = hY.q(string4.substring(0, n4));
                    int n6 = hY.q(string4.substring(n4 + 1));
                    if (n6 > 0) {
                        hR2 = hY.a(string3, n5, n6);
                    }
                }
            } else if (!bl2) {
                string3 = string2.substring(2).trim();
                hR hR3 = hR2 = string3.equalsIgnoreCase("V\u1ee3 ch\u1ed3ng tr\u00f2 chuy\u1ec7n c\u00f9ng nhau") ? new hR(string3, "", 0, "", 0, 0) : hY.a(string3, 0, -1);
            }
            if (hR2 == null || hR2.gv.length() <= 0) continue;
            vector.addElement(hR2);
        }
        return vector;
    }

    public static int J(String string) {
        if (string == null) {
            return -1;
        }
        int n2 = string.length();
        for (int i2 = 0; i2 < n2 - 3; ++i2) {
            int n3;
            if (string.charAt(i2) != 45 || string.charAt(i2 + 1) != 32) continue;
            int n4 = n3 = i2 + 2;
            while (n3 < n2 && string.charAt(n3) >= 48 && string.charAt(n3) <= 57) {
                ++n3;
            }
            if (n3 <= n4 || n3 >= n2 || string.charAt(n3) != 58) continue;
            return hY.q(string.substring(n4, n3));
        }
        return -1;
    }

    public static Vector b(String string) {
        String string2;
        Vector<hR> vector = new Vector<hR>();
        if (string == null) {
            return vector;
        }
        String[] stringArray = app.hY.a(string, (char)10);
        for (int i2 = 0; i2 < stringArray.length && !hY.B(string2 = stringArray[i2].trim()); ++i2) {
            String string3;
            int n2;
            if (!string2.startsWith("- ") || hY.C(string2) || (n2 = (string3 = string2.substring(2).trim()).indexOf(47)) <= 0) continue;
            int n3 = string3.lastIndexOf(32, n2 - 1) + 1;
            int n4 = string3.indexOf(32, n2 + 1);
            if (n3 <= 0 || n4 <= n2) continue;
            String string4 = string3.substring(0, n3 - 1).trim();
            int n5 = hY.q(string3.substring(n3, n2));
            int n6 = hY.q(string3.substring(n2 + 1, n4));
            String string5 = string3.substring(n4 + 1).trim();
            if (string4.length() == 0 || string5.length() == 0 || n6 <= 0) continue;
            vector.addElement(new hR("Thu ho\u1ea1ch", string5, n6, "", n5, n6));
        }
        return vector;
    }

    public static hR a(String string, int n2, int n3) {
        String[] stringArray = app.hY.a(string, (char)32);
        int n4 = -1;
        int n5 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            n5 = hY.I(stringArray[i2]);
            if (n5 <= 0) continue;
            n4 = i2;
            break;
        }
        if (n4 == -1) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < n4; ++i3) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(32);
            }
            stringBuffer.append(stringArray[i3]);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i4 = n4 + 1; i4 < stringArray.length; ++i4) {
            if (stringBuffer2.length() > 0) {
                stringBuffer2.append(32);
            }
            stringBuffer2.append(stringArray[i4]);
        }
        if (n3 == -1) {
            n3 = n5;
        }
        return new hR(stringBuffer.toString().trim(), stringBuffer2.toString().trim(), n5, "", n2, n3);
    }

    public static boolean B(String string) {
        String string2 = hX.x(string);
        for (int i2 = 0; i2 < aB.length; ++i2) {
            if (string2.indexOf(aB[i2]) < 0) continue;
            return true;
        }
        return false;
    }

    public static int I(String string) {
        if (string == null) {
            return 0;
        }
        String string2 = string.trim().toLowerCase();
        for (int i2 = 0; i2 < aA.length; ++i2) {
            if (!aA[i2].equals(string2)) continue;
            return i2 + 1;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    public static String[] a(String string, char c2) {
        Vector<String> vector = new Vector<String>();
        if (string == null) {
            return new String[0];
        }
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

}

