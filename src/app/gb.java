package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Vector;

public final class gb {
    private static String[] Z;
    static {
        String[] stringArray = new String[4];
        stringArray[0] = "con cá";
        stringArray[1] = "lần";
        stringArray[2] = "lượng";
        stringArray[3] = "xu";
        Z = stringArray;
    }

    static d a(String string, int n2, int n3) {
        for (int i2 = 0; i2 < Z.length; ++i2) {
            if (!string.endsWith(Z[i2])) continue;
            String string2 = string.substring(0, string.length() - Z[i2].length()).trim();
            int n4 = string2.lastIndexOf(32);
            if (n4 == -1) {
                return null;
            }
            try {
                int n5 = Integer.parseInt(string2.substring(n4 + 1).trim());
                return new d(string2.substring(0, n4).trim(), n5, Z[i2], n2, n3);
            }
            catch (Exception exception) {
                return null;
            }
        }
        return null;
    }

    public static b b(int n2, String string, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        if ("xu".equals(string)) {
            int n6 = n2 / 95000;
            int n7 = (n2 - n6 * 95000 + 10000 - 1) / 10000;
            int n8 = n6 * 95000 + n7 * 10000;
            if (n3 < n8) {
                return b.a("Không đủ xu để thực hiện nhiệm vụ này");
            }
            if (n6 == 0) {
                return new b(93, 1, n7, null);
            }
            b b2 = new b(430, 1, n6, null);
            new b(430, 1, n6, null).jG = 93;
            b2.jH = n7;
            return b2;
        }
        if (!"lượng".equals(string)) {
            return b.a("Không rõ đơn vị tặng \"" + string + "\"");
        }
        if (bl3) {
            if (n4 >= n2) {
                return new b(660, 2, (n2 + 4) / 5, null);
            }
            return b.a("Không đủ lượng mở để thực hiện nhiệm vụ này");
        }
        return b.a("Tặng quà bằng lượng cần bật \"Được dùng lượng mở\"");
    }

    public static int int_a(a a2) {
        for (int i2 = 0; i2 < a2.aR.size(); ++i2) {
            if (!gn.h(a2.j(i2), "Có thể nhận quà")) continue;
            return i2;
        }
        return -1;
    }

    public static a a(String string, byte[] byArray) {
        try {
            int n2;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            a a2 = new a(string);
            new a(string).p = dataInputStream.readUTF();
            a2.fq = dataInputStream.readInt();
            a2.fc = dataInputStream.readByte();
            a2.jC = dataInputStream.readByte();
            short s2 = dataInputStream.readShort();
            if (a2.fc != 0) {
                return null;
            }
            for (n2 = 0; n2 < s2; ++n2) {
                dataInputStream.readShort();
                String[] stringArray = new String[2];
                stringArray[0] = dataInputStream.readUTF();
                stringArray[1] = dataInputStream.readUTF();
                a2.aR.addElement(stringArray);
            }
            byte by2 = dataInputStream.readByte();
            n2 = by2;
            if (by2 > 0) {
                a2.aa = new String[n2];
                a2.L = new byte[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    a2.L[i2] = dataInputStream.readByte();
                    a2.aa[i2] = dataInputStream.readUTF();
                }
            }
            return a2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static Vector a(String string) {
        Vector<d> vector = new Vector<d>();
        if (string == null) {
            return vector;
        }
        String[] stringArray = ff.java_lang_String_arr_a(string, "\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            try {
                String string2 = stringArray[i2].trim();
                if (!string2.startsWith("Vợ chồng ")) continue;
                int n2 = string2.indexOf(58);
                int n3 = string2.indexOf(47);
                if (n2 != -1 && n3 != -1 && n3 > n2) {
                    int n4;
                    int n5;
                    int n6;
                    d d2;
                    String string3 = string2.substring(0, n2).trim();
                    String string4 = string2.substring(n2 + 1).trim();
                    int n7 = string4.indexOf(" - ");
                    if (n7 != -1) {
                        string4 = string4.substring(0, n7).trim();
                    }
                    vector.addElement((d2 = gb.a(string3, n6 = Integer.parseInt(string4.substring(0, n5 = string4.indexOf(47)).trim()), n4 = Integer.parseInt(string4.substring(n5 + 1).trim()))) != null ? d2 : new d(string3, 0, "", n6, n4));
                    continue;
                }
                vector.addElement(new d(string2, 0, "", 0, 0));
                continue;
            }
            catch (Exception exception) {}
        }
        return vector;
    }

    static boolean a(String string, String[] stringArray) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (string.indexOf(stringArray[i2]) < 0) continue;
            return true;
        }
        return false;
    }

    public static boolean g(String string, String string2) {
        if (string != null && gb.java_lang_String_m(string).equals(gb.java_lang_String_m(string2))) {
            return true;
        }
        return false;
    }

    public static boolean i(String string) {
        if (string != null && string.length() >= 12 && string.length() <= 8192 && string.indexOf(47) >= 0 && string.indexOf(58) >= 0) {
            String string2 = string.toLowerCase();
            if (string2.indexOf("vợ chồng") >= 0 || string2.indexOf("vo chong") >= 0 || string2.indexOf("v? ch?ng") >= 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static c a(Vector vector) {
        c c2 = new c();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            d d2 = (d)vector.elementAt(i2);
            if (d2.W()) continue;
            int n2 = gb.int_m(d2.fD);
            if (n2 < 0) {
                c2.jI += 1;
                continue;
            }
            c2.K[n2] = d2.jL - d2.jK;
            c2.ab[n2] = d2.fE;
            c2.bm(n2 == 0 ? 1 : (n2 == 1 ? 2 : (n2 == 4 ? 4 : (n2 == 6 ? 5 : 3))));
        }
        return c2;
    }

    public static boolean boolean_a(a a2) {
        if (a2 != null && ("lsnhiemvu".equalsIgnoreCase(a2.fB) || "lsnhiemvu".equalsIgnoreCase(a2.p) || a2.fq == 12)) {
            return true;
        }
        return false;
    }

    public static boolean b(a a2) {
        if (a2.aR.size() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < a2.aR.size(); ++i2) {
            if (gn.h(a2.j(i2), "Đã nhận quà")) continue;
            return false;
        }
        return true;
    }

    public static b a(int n2, String string, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        if ("xu".equals(string)) {
            if (n3 < n2) {
                return b.a("Không đủ xu để thực hiện nhiệm vụ này");
            }
            return new b(9, 1, (n2 + 49999) / 50000, null);
        }
        if (!"lượng".equals(string)) {
            return b.a("Không rõ đơn vị mua \"" + string + "\"");
        }
        if (!bl2 && !bl3) {
            return b.a("Không dùng lượng");
        }
        if (n5 + n4 < n2) {
            return b.a("Không đủ lượng");
        }
        int n6 = (n2 + 4) / 5;
        if (bl2) {
            if (n5 >= n2) {
                return new b(15, 2, n6, null);
            }
            return b.a("Không đủ lượng khóa để thực hiện nhiệm vụ này");
        }
        if (n4 >= n2) {
            return new b(15, 2, n6, null);
        }
        return b.a("Không đủ lượng mở để thực hiện nhiệm vụ này");
    }

    public static int int_m(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = string.toLowerCase().trim();
        if (string2.length() >= 3 && string2.length() <= 180) {
            String[] stringArray = new String[2];
            stringArray[0] = "câu";
            stringArray[1] = "cau ca";
            if (gb.a(string2, stringArray)) {
                return 1;
            }
            String[] stringArray2 = new String[3];
            stringArray2[0] = "đánh";
            stringArray2[1] = "danh nhau";
            stringArray2[2] = "danh ";
            if (gb.a(string2, stringArray2)) {
                return 2;
            }
            String[] stringArray3 = new String[3];
            stringArray3[0] = "hôn";
            stringArray3[1] = "hon nhau";
            stringArray3[2] = "hon ";
            if (gb.a(string2, stringArray3)) {
                return 3;
            }
            String[] stringArray4 = new String[4];
            stringArray4[0] = "chăm sóc";
            stringArray4[1] = "cham soc";
            stringArray4[2] = "giúp bạn";
            stringArray4[3] = "giup ban";
            if (gb.a(string2, stringArray4)) {
                return 4;
            }
            String[] stringArray5 = new String[1];
            stringArray5[0] = "mua";
            if (gb.a(string2, stringArray5)) {
                return 5;
            }
            String[] stringArray6 = new String[4];
            stringArray6[0] = "tặng";
            stringArray6[1] = "tang qua";
            stringArray6[2] = "quà tặng";
            stringArray6[3] = "qua tang";
            if (gb.a(string2, stringArray6)) {
                return 6;
            }
            String[] stringArray7 = new String[5];
            stringArray7[0] = "nhắn";
            stringArray7[1] = "nhan tin";
            stringArray7[2] = "trò chuyện";
            stringArray7[3] = "tro chuyen";
            stringArray7[4] = "chat";
            if (gb.a(string2, stringArray7)) {
                return 0;
            }
            return -1;
        }
        return -1;
    }

    public static int u(int n2) {
        return n2 + 5;
    }

    static String java_lang_String_m(String string) {
        String string2 = gn.o(string);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < string2.length(); ++i2) {
            char c2 = string2.charAt(i2);
            if (c2 == 32 || c2 == 46 || c2 == 95 || c2 == 45) continue;
            stringBuffer.append(c2);
        }
        return stringBuffer.toString();
    }

    public static final class d {
        public final String fD;
        private int jJ;
        public final String fE;
        public final int jL;
        public final int jK;

        d(String string, int n2, String string2, int n3, int n4) {
            this.fD = string;
            this.jJ = n2;
            this.fE = string2;
            this.jK = n3;
            this.jL = n4;
        }

        static {
        }

        public boolean W() {
            if (this.jK >= this.jL) {
                return true;
            }
            return false;
        }

    }

    public static final class c {
        public int jI;
        public final String[] ab;
        public final Vector aS = new Vector();
        public final int[] K = new int[7];
        public c() {
            String[] stringArray = new String[7];
            stringArray[0] = "";
            stringArray[1] = "";
            stringArray[2] = "";
            stringArray[3] = "";
            stringArray[4] = "";
            stringArray[5] = "";
            stringArray[6] = "";
            this.ab = stringArray;
        }

        static {
        }

        void bm(int n2) {
            Integer n3;
            if (!this.aS.contains(n3 = Integer.valueOf(n2))) {
                this.aS.addElement(n3);
            }
        }

        public int v(int n2) {
            return (Integer)this.aS.elementAt(n2);
        }
    }

    public static final class b {
        public final int jF;
        public int jG;
        public final String fC;
        public final int jE;
        public final int jD;
        public int jH;

        b(int n2, int n3, int n4, String string) {
            this.jD = n2;
            this.jE = n3;
            this.jF = n4;
            this.fC = string;
        }

        static {
        }

        public String t() {
            return this.jF + " món " + this.jD + (this.jH > 0 ? " + " + this.jH + " món " + this.jG : "");
        }

        static b a(String string) {
            return new b(0, 0, 0, string);
        }

    }

    public static final class a {
        public String p = "";
        public int fc;
        public final String fB;
        public int jC;
        public byte[] L;
        public int fq;
        public String[] aa;
        public final Vector aR = new Vector();
        a(String string) {
            this.aa = new String[0];
            this.L = new byte[0];
            this.fB = string;
        }

        static {
        }

        public String j(int n2) {
            String[] stringArray = (String[])this.aR.elementAt(n2);
            return stringArray[0] + " / " + stringArray[1];
        }

        public int b(String string, int n2) {
            for (int i2 = 0; i2 < this.aa.length; ++i2) {
                if (!gn.h(this.aa[i2], string)) continue;
                return this.L[i2];
            }
            return n2;
        }
    }
}

