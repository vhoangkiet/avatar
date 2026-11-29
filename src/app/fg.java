package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fg {
    public static a a;
    static {
        a = new a(){
            @Override
            public String i() {
                return dl.a().c.g();
            }

            @Override
            public void i(String string, String string2) {
                dl dl2 = dl.a();
                dl2.c.t(string);
                dl2.d.t(string2 == null ? "" : string2);
            }

            @Override
            public void b(long l2) {
                fQ.b(l2);
            }

            @Override
            public void a(long l2) {
                fQ.d(l2);
            }

            @Override
            public void eA() {
                fJ.eA();
            }
        };
    }

    public static String[] b() {
        ff.dl();
        int n2 = ff.s();
        String[] stringArray = new String[n2];
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3++;
            stringArray[n4] = ff.b(n4);
        }
        return stringArray;
    }

    public static int a(String[] stringArray, String string, int n2) {
        int n3;
        if ((n3 = stringArray.length) < 2) {
            return -1;
        }
        String string2 = string == null ? "" : string.trim().toLowerCase();
        int n4 = n2;
        if (string2.length() > 0) {
            n4 = -1;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (stringArray[i2] == null || !stringArray[i2].trim().toLowerCase().equals(string2)) continue;
                n4 = i2;
                break;
            }
            if (n4 < 0) {
                return -1;
            }
        }
        if (n4 < 0) {
            return 0;
        }
        return (n4 + 1) % n3;
    }

    public static interface a {
        public void eA();

        public String i();

        public void b(long var1);

        public void a(long var1);

        public void i(String var1, String var2);
    }
}

