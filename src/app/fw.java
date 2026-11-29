package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fw {
    static {
    }

    public static boolean d(String string) {
        int n2;
        String string2;
        if (fp.c(string)) {
            return true;
        }
        if (string.length() > 10) {
            return false;
        }
        if (string.equals("s")) {
            fw.aW(35);
            fL.J("Reset t\u1ed1c \u0111\u1ed9 game v\u1ec1 m\u1eb7c \u0111\u1ecbnh!");
            return true;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 >= 48 && c2 <= 57 || c2 == 32) {
                char c3;
                while (i2 < string.length() && (c3 = string.charAt(i2)) >= 48 && c3 <= 57) {
                    stringBuffer2.append(c3);
                    ++i2;
                }
                break;
            }
            stringBuffer.append(c2);
        }
        if (!(string2 = stringBuffer.toString().toLowerCase()).equals("s") && !string2.equals("sp")) {
            return false;
        }
        n2 = 0;
        if (stringBuffer2.length() > 0) {
            try {
                n2 = Integer.parseInt(stringBuffer2.toString());
            }
            catch (NumberFormatException numberFormatException) {}
        }
        if (n2 > 100) {
            fL.J("T\u1ed1c \u0111\u1ed9 qu\u00e1 ch\u1eadm s\u1ebd b\u1ecb lag. S\u1ed1 c\u00e0ng nh\u1ecf th\u00ec t\u1ed1c \u0111\u1ed9 c\u00e0ng nhanh!");
        } else {
            int n4 = n2 <= 0 ? 1 : n2;
            fL.J("Ch\u1ec9nh t\u1ed1c \u0111\u1ed9 game: ".concat(String.valueOf(n4)));
            fw.aW(n4);
        }
        return true;
    }

    public static long a() {
        try {
            int n2 = Integer.parseInt(fK.i("_modspeed").trim());
            if (n2 > 0) {
                return n2;
            }
        }
        catch (Exception exception) {}
        return 35L;
    }

    static void aW(int n2) {
        fd.var_long_C = n2;
        fK.e("_modspeed", String.valueOf(n2));
    }

}

