package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fy {
    static {
    }

    public static int[] a(String string) {
        String[] stringArray;
        int n2;
        if ((n2 = (stringArray = ff.java_lang_String_arr_a(string.replace((char)59, (char)44), ",")).length) > 0 && stringArray[n2 - 1].trim().length() == 0) {
            --n2;
        }
        int[] nArray = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                nArray[i2] = Integer.parseInt(stringArray[i2].trim());
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nArray[i2] = -1;
            }
        }
        return nArray;
    }

    public static String f(String string) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (c2 < 48 || c2 > 57) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }

    public static String[] b(String string) {
        String[] stringArray;
        int n2;
        if ((n2 = (stringArray = ff.java_lang_String_arr_a(string, ",")).length) > 0 && stringArray[n2 - 1].length() == 0) {
            --n2;
        }
        String[] stringArray2 = new String[n2];
        System.arraycopy(stringArray, 0, stringArray2, 0, n2);
        return stringArray2;
    }

    public static String e(String string) {
        if (string == null || string.length() == 0) {
            return "";
        }
        int[] nArray = fy.a(string);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] == -1) continue;
            int n2 = 0;
            for (int i3 = 0; i3 < i2; ++i3) {
                if (nArray[i3] == -1 || nArray[i3] != nArray[i2]) continue;
                n2 = 1;
                break;
            }
            if (n2 != 0) continue;
            if (stringBuffer.length() > 0) {
                stringBuffer.append(44);
            }
            stringBuffer.append(nArray[i2]);
        }
        return stringBuffer.toString();
    }

}

