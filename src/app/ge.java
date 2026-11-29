package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class ge {
    private final Vector aT = new Vector();

    static {
    }

    public synchronized String k(int n2) {
        if (n2 > 0 && n2 <= this.aT.size()) {
            return (String)this.aT.elementAt(n2 - 1);
        }
        return "";
    }

    public static a[] a(String string) {
        if (string == null) {
            return new a[0];
        }
        if ((string = string.trim()).length() == 0) {
            return new a[0];
        }
        int n2 = string.indexOf("b\u1eb1ng");
        n2 = n2 >= 0 ? (n2 += 4) : 0;
        int n3 = string.indexOf("kh\u00f4ng", n2);
        if (n3 < 0) {
            n3 = string.indexOf("(", n2);
        }
        if (n3 < 0) {
            n3 = string.length();
        }
        String[] stringArray = gm.a(string.substring(n2, n3).trim(), (char)43);
        Vector<a> vector = new Vector<a>();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string2;
            int n4;
            String string3 = stringArray[i2].trim();
            if (string3.length() == 0) continue;
            for (n4 = 0; n4 < string3.length() && string3.charAt(n4) >= 48 && string3.charAt(n4) <= 57; ++n4) {
            }
            if (n4 == 0 || (string2 = string3.substring(n4).trim()).length() <= 0) continue;
            try {
                vector.addElement(new a(Integer.parseInt(string3.substring(0, n4)), string2));
                continue;
            }
            catch (NumberFormatException numberFormatException) {}
        }
        a[] objectArray = new a[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    public synchronized int n(String string) {
        this.aT.addElement(string == null ? "" : string);
        return this.aT.size();
    }

    public a[] a(int n2) {
        return ge.a(this.k(n2));
    }

    public static final class a {
        public final String fG;
        public final int jQ;
        public a(int n2, String string) {
            this.jQ = n2;
            this.fG = string;
        }

        public String toString() {
            return this.jQ + " " + this.fG;
        }
    }
}

