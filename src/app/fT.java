package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fT {
    private static final String[] T;
    private static int hr;
    private static final String[] S;
    private static boolean bS;
    private static int iY;
    static {
        String[] stringArray = new String[2];
        stringArray[0] = "sfrxj";
        stringArray[1] = "12345";
        S = stringArray;
        String[] stringArray2 = new String[2];
        stringArray2[0] = "waeowwdWAEOWWD";
        stringArray2[1] = "86667798666779";
        T = stringArray2;
        hr = -1;
    }

    public static void bk(int n2) {
        bS = true;
        hr = n2;
        byte[] byArray = new byte[1];
        byArray[0] = (byte)n2;
        fK.b("Unicode", byArray);
    }

    private static int a(char c2) {
        return "aeoiyuăâêôơưAEOIYUĂÂÊÔƠƯ".indexOf(c2);
    }

    public static void b(eu eu2) {
        String string;
        String string2;
        int n2;
        if (!((n2 = fT.G()) != 1 && n2 != 2 || (string2 = fT.b(string = eu2.g(), n2)).equals(string))) {
            eu2.t(string2);
        }
    }

    public static int G() {
        if (!bS) {
            bS = true;
            byte[] byArray = fK.c("Unicode");
            hr = byArray != null && byArray.length > 0 ? byArray[0] : -1;
        }
        return hr;
    }

    public static String c(String string, int n2) {
        int n3;
        if ((n3 = string.length()) < 2) {
            return string;
        }
        int n4 = string.lastIndexOf(32);
        int n5 = n4 >= 0 ? n4 + 1 : 0;
        if (n5 >= n3) {
            return string;
        }
        String string2 = string.substring(n5, n3);
        int n6 = string2.length();
        if (n6 < 2) {
            return string;
        }
        int n7 = n6 - 1;
        int n8 = S[n2].indexOf(string2.charAt(n7));
        if (n8 >= 0) {
            int n9 = fT.a(string2, n7);
            if (n9 < 0) {
                return string;
            }
            char c2 = string2.charAt(n9);
            char c3 = "áàảãạéèẻẽẹóòỏõọíìỉĩịýỳỷỹỵúùủũụắằẳẵặấầẩẫậếềểễệốồổỗộớờởỡợứừửữựÁÀẢÃẠÉÈẺẼẸÓÒỎÕỌÍÌỈĨỊÝỲỶỸỴÚÙỦŨỤẮẰẲẴẶẤẦẨẪẬẾỀỂỄỆỐỒỔỖỘỚỜỞỠỢỨỪỬỮỰ".charAt(fT.a(c2) * 5 + n8);
            return string.substring(0, n5) + string2.substring(0, n7).replace(c2, c3);
        }
        String string3 = string2.substring(n6 - 2, n6);
        for (int i2 = 0; i2 < 14; ++i2) {
            if (!string3.equals("" + "aaeooudAAEOOUD".charAt(i2) + T[n2].charAt(i2))) continue;
            String string4 = String.valueOf("ăâêôơưđĂÂÊÔƠƯĐ".charAt(i2));
            if (n3 == 2) {
                return string4;
            }
            return string.substring(0, n3 - 2) + string4;
        }
        return string;
    }

    private static int a(String string, int n2) {
        if (n2 < 2) {
            if (fT.a(string.charAt(0)) >= 0) {
                return 0;
            }
            return -1;
        }
        if (fT.a(string.charAt(n2 - 1)) >= 0 && n2 <= 2) {
            for (int i2 = 0; i2 < n2; ++i2) {
                if (fT.a(string.charAt(i2)) < 0) continue;
                return i2;
            }
            return -1;
        }
        for (int i3 = n2 - 2; i3 >= 0; --i3) {
            if (fT.a(string.charAt(i3)) < 0) continue;
            return i3;
        }
        return -1;
    }

    public static String b(String string, int n2) {
        if (n2 != 1 && n2 != 2) {
            return string;
        }
        int n3 = string.length();
        if (iY == n3) {
            return string;
        }
        iY = n3;
        return fT.c(string, n2 - 1);
    }
}

