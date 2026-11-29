package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gn {
    private static final String[] ae;
    static {
        String[] stringArray = new String[14];
        stringArray[0] = "\u00e0\u00e1\u1ea1\u1ea3\u00e3\u00e2\u1ea7\u1ea5\u1ead\u1ea9\u1eab\u0103\u1eb1\u1eaf\u1eb7\u1eb3\u1eb5";
        stringArray[1] = "a";
        stringArray[2] = "\u00e8\u00e9\u1eb9\u1ebb\u1ebd\u00ea\u1ec1\u1ebf\u1ec7\u1ec3\u1ec5";
        stringArray[3] = "e";
        stringArray[4] = "\u00ec\u00ed\u1ecb\u1ec9\u0129";
        stringArray[5] = "i";
        stringArray[6] = "\u00f2\u00f3\u1ecd\u1ecf\u00f5\u00f4\u1ed3\u1ed1\u1ed9\u1ed5\u1ed7\u01a1\u1edd\u1edb\u1ee3\u1edf\u1ee1";
        stringArray[7] = "o";
        stringArray[8] = "\u00f9\u00fa\u1ee5\u1ee7\u0169\u01b0\u1eeb\u1ee9\u1ef1\u1eed\u1eef";
        stringArray[9] = "u";
        stringArray[10] = "\u1ef3\u00fd\u1ef5\u1ef7\u1ef9";
        stringArray[11] = "y";
        stringArray[12] = "\u0111";
        stringArray[13] = "d";
        ae = stringArray;
    }

    public static boolean i(String string, String string2) {
        String string3;
        if ((string3 = gn.o(string)).length() == 0) {
            return false;
        }
        String[] stringArray = gn.c(string2);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string4 = gn.o(stringArray[i2]);
            if (string4.length() <= 0 || !string4.equals(string3)) continue;
            return true;
        }
        return false;
    }

    static char char_a(char c2) {
        char c3 = Character.toLowerCase(c2);
        for (int i2 = 0; i2 < ae.length; i2 += 2) {
            if (ae[i2].indexOf(c3) < 0) continue;
            return ae[i2 + 1].charAt(0);
        }
        return c3;
    }

    public static String o(String string) {
        if (string == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 != 10 && c2 != 13 && c2 != 9 && c2 != 46 && c2 != 32) {
                if (n2 != 0 && stringBuffer.length() > 0) {
                    stringBuffer.append(32);
                }
                n2 = 0;
                stringBuffer.append(gn.char_a(c2));
                continue;
            }
            n2 = 1;
        }
        return stringBuffer.toString();
    }

    public static String[] c(String string) {
        return gm.a(string == null ? "" : string, (char)47);
    }

    static int e(String string, int n2) {
        for (int i2 = n2; i2 < string.length(); ++i2) {
            if (!gn.boolean_a(string.charAt(i2))) continue;
            return i2;
        }
        return -1;
    }

    static boolean boolean_a(char c2) {
        if (c2 == 47 || c2 == 8260) {
            return true;
        }
        return false;
    }

    static int d(String string, int n2) {
        int n3;
        for (n3 = n2; n3 < string.length() && string.charAt(n3) >= 48 && string.charAt(n3) <= 57; ++n3) {
        }
        return n3;
    }

    public static boolean h(String string, String string2) {
        if (string != null && string2 != null && string2.trim().length() != 0) {
            if (gn.o(string).indexOf(gn.o(string2)) >= 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String p(String string) {
        if (string == null) {
            return "";
        }
        int n2 = gn.e(string, 0);
        while (n2 >= 0) {
            int n3 = gn.c(string, n2);
            int n4 = gn.d(string, n2 + 1);
            if (n3 < n2 && n4 > n2 + 1) {
                return string.substring(n3, n4);
            }
            n2 = gn.e(string, n2 + 1);
        }
        return "";
    }

    public static boolean l(String string) {
        if (string == null) {
            return false;
        }
        int n2 = gn.e(string, 0);
        while (n2 >= 0) {
            int n3 = gn.c(string, n2);
            int n4 = gn.d(string, n2 + 1);
            if (n3 < n2 && n4 > n2 + 1) {
                try {
                    int n5 = Integer.parseInt(string.substring(n3, n2));
                    int n6 = Integer.parseInt(string.substring(n2 + 1, n4));
                    if (n6 > 0 && n5 >= n6) {
                        return true;
                    }
                }
                catch (NumberFormatException numberFormatException) {}
            }
            n2 = gn.e(string, n2 + 1);
        }
        return false;
    }

    static int c(String string, int n2) {
        int n3;
        for (n3 = n2; n3 > 0 && string.charAt(n3 - 1) >= 48 && string.charAt(n3 - 1) <= 57; --n3) {
        }
        return n3;
    }
}

