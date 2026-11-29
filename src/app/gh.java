package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Vector;

public final class gh {
    public volatile boolean cD;
    private static String[] ac;
    private final Vector aV;
    private Hashtable n;
    private int jS;
    private static String[] ad;
    private static long av;
    private static long aw;
    private int jO;
    private final Vector aX;
    private final Vector aW;
    private gv[] a;
    private int jT;
    private int cU = 0;
    private int jR;
    private String fH = "";
    private static long au;
    private final Vector aU;

    public gh() {
        this.n = new Hashtable();
        this.aU = new Vector();
        this.aV = new Vector();
        this.aW = new Vector();
        this.aX = new Vector();
        this.a = new gv[0];
    }

    static {
        String[] stringArray = new String[5];
        stringArray[0] = "Tr\u1ee9ng g\u00e0";
        stringArray[1] = "Tr\u1ee9ng v\u1ecbt";
        stringArray[2] = "S\u1eefa b\u00f2";
        stringArray[3] = "S\u1eefa d\u00ea";
        stringArray[4] = "L\u00f4ng c\u1eebu";
        ac = stringArray;
        String[] stringArray2 = new String[5];
        stringArray2[0] = "50:20,54:10";
        stringArray2[1] = "56:20,54:10";
        stringArray2[2] = "51:7,54:10";
        stringArray2[3] = "60:7,54:10";
        stringArray2[4] = "55:10,54:10";
        ad = stringArray2;
        au = 15000L;
        av = 5000L;
        aw = 500L;
    }

    int z(int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < this.aV.size(); ++i2) {
            if (gh.b(this.aV, i2) != n2) continue;
            n3 += gh.b(this.aW, i2);
        }
        return n3;
    }

    void b(gu gu2, ge ge2) {
        fL.J("Ph\u00e2n b\u1ed5 c\u00e2y tr\u1ed3ng v\u00e0 mua h\u1ea1t gi\u1ed1ng");
        this.a = gu2.gv_arr_a();
        int n2 = this.a.length;
        this.aV.removeAllElements();
        this.aW.removeAllElements();
        if (gm.kc == 0) {
            gh.a(gm.fO, this.aV, this.aW);
        } else {
            gh.a(ge2 == null ? new ge.a[0] : ge2.a(gm.kc), n2, this.aV, this.aW);
        }
        gh.a(n2, this.aV, this.aW, this.n);
        this.bn(3);
    }

    public static int D(int n2) {
        if (n2 != 51 && n2 != 53 && n2 != 55 && n2 != 60) {
            return 1;
        }
        return 2;
    }

    public static void a(int n2, Vector vector, Vector vector2, Hashtable hashtable) {
        hashtable.clear();
        int n3 = 0;
        for (int i2 = 0; i2 < vector.size() && n3 < n2; ++i2) {
            for (int i3 = 0; i3 < gh.b(vector2, i2) && n3 < n2; ++i3) {
                hashtable.put(new Integer(n3++), vector.elementAt(i2));
            }
        }
        if (vector.size() > 0) {
            while (n3 < n2) {
                hashtable.put(new Integer(n3++), vector.elementAt(0));
            }
        }
    }

    int y(int n2) {
        for (int i2 = 0; i2 < this.aV.size(); ++i2) {
            if (gh.b(this.aV, i2) != n2) continue;
            return i2;
        }
        return -1;
    }

    public static boolean b(gv gv2) {
        if (gh.a(gv2) && gv2.gP >= gv2.k * 60) {
            return true;
        }
        return false;
    }

    public static void a(ge.a[] aArray, int n2, Vector vector, Vector vector2) {
        vector.removeAllElements();
        vector2.removeAllElements();
        Vector<Integer> vector3 = new Vector<Integer>();
        int n3 = 0;
        for (int i2 = 0; i2 < aArray.length; ++i2) {
            int n4;
            int n5;
            ge.a a2 = aArray[i2];
            if (gh.p(a2.fG) >= 0 || (n5 = gf.a.o(a2.fG)) == -1 || (n4 = gf.a.w(n5)) <= 0) continue;
            int n6 = a2.jQ > 0 ? gh.g(a2.jQ, n4) : 0;
            if (n6 < 0) {
                n6 = 0;
            }
            vector.addElement(n5);
            vector2.addElement(n6);
            vector3.addElement(n6);
            n3 += n6;
        }
        if (vector.size() != 0) {
            if (n2 >= n3) {
                gh.a(vector2, vector3, n2 - n3);
                return;
            }
            gh.a(vector2, vector3, n2, n3);
        }
    }

    void h(gu gu2) {
        if (this.jR == 0) {
            this.a = gu2.gv_arr_a();
            this.aU.removeAllElements();
        }
        if (this.jR >= this.a.length) {
            this.bn(5);
            return;
        }
        gv gv2 = this.a[this.jR];
        int n2 = this.jR;
        this.jR = n2 + 1;
        int n3 = n2;
        if (gv2.bh != -1 && gv2.gP >= 0 && gv2.bi < 6) {
            if (gh.b(gv2)) {
                gu2.bs(n3);
                this.aU.addElement(n3);
                return;
            }
        } else {
            this.aU.addElement(n3);
        }
    }

    public static boolean boolean_a(gu gu2, int n2) {
        short[] sArray = gu2.a(n2);
        short[] sArray2 = gu2.b(n2);
        if (sArray != null && sArray2 != null) {
            for (int i2 = 0; i2 < sArray.length && i2 < sArray2.length; ++i2) {
                if (gh.int_a(gu2, (int)sArray[i2]) >= sArray2[i2]) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    void i(gu gu2) {
        if (this.jR >= this.aU.size()) {
            this.bn(6);
            return;
        }
        int n2 = this.jR;
        this.jR = n2 + 1;
        gu2.ah(gh.b(this.aU, n2), -1);
        gd.t(100L);
    }

    public static int a(gy[] gyArray, int n2) {
        int n3 = 0;
        if (gyArray != null) {
            for (int i2 = 0; i2 < gyArray.length; ++i2) {
                if (gyArray[i2] == null || gyArray[i2].fq != n2) continue;
                n3 += gyArray[i2].l;
            }
        }
        return n3;
    }

    void bn(int n2) {
        this.cU = n2;
        this.jR = 0;
        this.jO = 0;
    }

    static int b(Vector vector, int n2) {
        if (n2 >= 0 && n2 < vector.size()) {
            return (Integer)vector.elementAt(n2);
        }
        return 0;
    }

    public static boolean a(gv gv2) {
        if (gv2 != null && gv2.bh != -1 && gv2.k >= 0) {
            if (gv2.bi == 5) {
                return true;
            }
            if (gv2.bi < 5 && gv2.gP >= gv2.k * 60 && !gv2.G && !gv2.H) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean boolean_a(gu gu2, ge ge2) {
        switch (this.cU) {
            case 0: {
                this.void_a(gu2, ge2);
                break;
            }
            case 1: {
                this.e(gu2);
                break;
            }
            case 2: {
                this.b(gu2, ge2);
                break;
            }
            case 3: {
                this.g(gu2);
                break;
            }
            case 4: {
                this.h(gu2);
                break;
            }
            case 5: {
                this.i(gu2);
                break;
            }
            case 6: {
                this.j(gu2);
                break;
            }
            case 7: {
                this.k(gu2);
                break;
            }
            case 8: {
                this.l(gu2);
                break;
            }
            case 9: {
                this.n(gu2);
                break;
            }
            case 12: {
                this.m(gu2);
                break;
            }
            case 10: {
                this.o(gu2);
                break;
            }
            default: {
                fL.J("Ch\u0103m xong!");
                return true;
            }
        }
        return false;
    }

    public static void a(Vector vector, Vector vector2, int n2, int n3) {
        int n4;
        int n5;
        int n6 = vector.size();
        int n7 = 0;
        for (n5 = 0; n5 < n6; ++n5) {
            n4 = n3 <= 0 ? 0 : n2 * gh.b(vector2, n5) / n3;
            vector.setElementAt(n4, n5);
            n7 += n4;
        }
        n5 = 0;
        for (n4 = n2 - n7; n4 > 0; --n4) {
            vector.setElementAt(new Integer(gh.b(vector, n5) + 1), n5);
            n5 = (n5 + 1) % n6;
        }
    }

    void g(gu gu2) {
        gy[] gyArray;
        if ((gyArray = gu2.gy_arr_d()) == null) {
            this.bn(4);
            return;
        }
        if (this.jR >= this.aV.size()) {
            this.bn(4);
            return;
        }
        int n2 = gh.b(this.aV, this.jR);
        int n3 = this.z(n2);
        this.jR += 1;
        if (this.y(n2) == this.jR - 1) {
            int n4 = gh.a(gyArray, n2);
            if (n2 >= 0 && n4 < n3) {
                int n5 = n3 - n4;
                int n6 = 99 - n4;
                if (n5 > n6) {
                    n5 = n6;
                }
                if (n5 > 0) {
                    gd.t(500L);
                    gu2.p(n2, n5, gh.C(n2));
                    gd.t(1000L);
                }
            }
        }
    }

    void n(gu gu2) {
        int n2;
        gt[] gtArray = gu2.gt_arr_a();
        if (this.jR == 0) {
            this.jR = gtArray.length;
        }
        if ((n2 = this.jR - 1) < 0 || n2 >= gtArray.length) {
            this.bn(12);
            return;
        }
        this.jR = n2;
        gt gt2 = gtArray[n2];
        if (gt2.h > 0) {
            gd.t(100L);
            gu2.bt(gt2.kQ);
        }
        if (gh.c(gt2.kR, gt2.f, gu2.N(gt2.kR))) {
            gu2.bu(gt2.kQ);
        }
        if (n2 == 0) {
            this.bn(12);
        }
    }

    void l(gu gu2) {
        fL.J("Ch\u0103m s\u00f3c v\u1eadt nu\u00f4i");
        gt[] gtArray = gu2.gt_arr_a();
        for (int i2 = 0; i2 < gtArray.length; ++i2) {
            gt gt2 = gtArray[i2];
            if (gt2.g < 100) {
                gd.t(1000L);
                gu2.aj(gt2.kQ, 122);
                break;
            }
            if (gt2.di) {
                gd.t(1000L);
                gu2.aj(gt2.kQ, 121);
                break;
            }
            if (!gt2.dj) continue;
            gd.t(1000L);
            gu2.aj(gt2.kQ, 120);
            break;
        }
        this.bn(9);
    }

    public static int C(int n2) {
        if (n2 != 31 && n2 != 46) {
            return 1;
        }
        return 2;
    }

    public void a(gu gu2, String[] stringArray) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            int n2;
            String string = stringArray[i2].trim();
            if (string.length() == 0) continue;
            int n3 = 32000;
            try {
                int n4 = string.indexOf(58);
                if (n4 != -1) {
                    n2 = Integer.parseInt(string.substring(0, n4).trim());
                    n3 = Integer.parseInt(string.substring(n4 + 1).trim());
                } else {
                    n2 = Integer.parseInt(string);
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            gu gu3 = gu2;
            if (gh.int_a(gu3, gu3.Q(n2)) >= n3 || !gh.boolean_a(gu2, n2) || n2 < 0) continue;
            gd.t(1000L);
            gu2.bo(n2);
            return;
        }
    }

    public static int B(int n2) {
        if (n2 != 50 && n2 != 56 && n2 != 61) {
            if (n2 != 51 && n2 != 55) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    public static int A(int n2) {
        switch (n2) {
            case 50: 
            case 56: {
                return 10080;
            }
            case 51: {
                return 43200;
            }
            case 55: 
            case 60: {
                return 14400;
            }
        }
        return -1;
    }

    public static void b(String string, Vector vector, Vector vector2) {
        vector.removeAllElements();
        vector2.removeAllElements();
        if (string != null) {
            String[] stringArray = gm.a(string, (char)44);
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                int n2;
                String string2 = stringArray[i2].trim();
                if (string2.length() == 0 || (n2 = string2.indexOf(58)) < 0) continue;
                try {
                    int n3 = Integer.parseInt(string2.substring(0, n2).trim());
                    int n4 = Integer.parseInt(string2.substring(n2 + 1).trim());
                    if (n3 < 0 || n4 <= 0) continue;
                    vector.addElement(n3);
                    vector2.addElement(n4);
                    continue;
                }
                catch (NumberFormatException numberFormatException) {}
            }
        }
    }

    void j(gu gu2) {
        if (this.jR >= this.aU.size()) {
            this.bn(7);
            return;
        }
        int n2 = this.jR;
        this.jR = n2 + 1;
        int n3 = gh.b(this.aU, n2);
        Integer n4 = (Integer)this.n.get(n3);
        if (n4 != null) {
            gu2.ah(n3, n4);
            gd.t(100L);
        }
    }

    void m(gu gu2) {
        short[] sArray = gr.short_arr_a();
        if (gr.kn <= 0 || sArray.length == 0 || gu2.S() != gu2.y()) {
            this.jT = 0;
            this.bn(10);
            return;
        }
        while (this.jT < sArray.length) {
            gy[] gyArray;
            gy[] gyArray2 = gyArray = this.jO == 0 ? gu2.b() : gu2.c();
            while (gyArray != null && this.jR < gyArray.length) {
                int n2 = this.jR;
                this.jR = n2 + 1;
                gy gy2 = gyArray[n2];
                if (gy2 == null || !gr.b(gu2, gy2, this.jO == 0, sArray[this.jT])) continue;
                this.a(gu2, gy2);
                return;
            }
            this.jR = 0;
            if (this.jO == 0) {
                this.jO = 1;
                continue;
            }
            this.jO = 0;
            this.jT += 1;
        }
        this.jT = 0;
        this.bn(10);
    }

    public static void a(Vector vector, Vector vector2, int n2) {
        if (n2 > 0) {
            int n3;
            int n4;
            int n5 = vector.size();
            int n6 = 0;
            for (n4 = 0; n4 < n5; ++n4) {
                n6 += gh.b(vector2, n4);
            }
            if (n6 == 0) {
                vector.setElementAt(new Integer(gh.b(vector, 0) + n2), 0);
                return;
            }
            int n7 = 0;
            for (n4 = 0; n4 < n5; ++n4) {
                n3 = n2 * gh.b(vector2, n4) / n6;
                vector.setElementAt(new Integer(gh.b(vector, n4) + n3), n4);
                n7 += n3;
            }
            n4 = 0;
            for (n3 = n2 - n7; n3 > 0; --n3) {
                vector.setElementAt(new Integer(gh.b(vector, n4) + 1), n4);
                n4 = (n4 + 1) % n5;
            }
        }
    }

    public static int int_a(gu gu2, int n2) {
        if (n2 < 0) {
            return 0;
        }
        return gh.a(gu2.gy_arr_a(), n2) + gh.a(gu2.b(), n2) + gh.a(gu2.c(), n2);
    }

    public static int g(int n2, int n3) {
        if (n3 <= 0) {
            return 0;
        }
        return (n2 + n3 - 1) / n3;
    }

    public static void a(String string, Vector vector, Vector vector2) {
        vector.removeAllElements();
        vector2.removeAllElements();
        if (string != null && string.trim().length() != 0) {
            String[] stringArray = gm.a(string, (char)44);
            int n2 = 0;
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                String string2 = stringArray[i2].trim();
                if (string2.length() == 0) continue;
                int n3 = string2.indexOf(58);
                if (n3 < 0) {
                    n2 = 1;
                    continue;
                }
                try {
                    int n4 = Integer.parseInt(string2.substring(0, n3).trim());
                    int n5 = Integer.parseInt(string2.substring(n3 + 1).trim());
                    if (n4 >= 0 && n5 > 0) {
                        vector.addElement(n4);
                        vector2.addElement(n5);
                        continue;
                    }
                    n2 = 1;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    n2 = 1;
                }
            }
            if (vector.size() == 0 || n2 != 0) {
                fL.J("C\u00e2y tr\u1ed3ng \u0111ang nh\u1eadp sai \u0111\u1ecbnh d\u1ea1ng");
            }
            return;
        }
        fL.J("C\u00e2y tr\u1ed3ng tr\u1ed1ng, kh\u00f4ng tr\u1ed3ng c\u00e2y n\u00e0o.");
    }

    public void h() {
        this.cU = 0;
        this.jR = 0;
        this.jO = 0;
        this.jS = 0;
        this.n.clear();
        this.aU.removeAllElements();
        this.aV.removeAllElements();
        this.aW.removeAllElements();
        this.aX.removeAllElements();
        this.a = new gv[0];
    }

    void f(gu gu2) {
        long l2 = System.currentTimeMillis() + 5000L;
        while (!gu2.G() && System.currentTimeMillis() < l2) {
            gd.t(100L);
        }
        gd.t(500L);
    }

    void e(gu gu2) {
        String[] stringArray = gm.a(gm.fN, (char)44);
        if (gu2.S() != gu2.y()) {
            this.bn(2);
            return;
        }
        if (gu2.X() > 0 && gu2.Y() != 0) {
            this.bn(2);
            return;
        }
        if (gu2.X() <= 0 && gm.fN.trim().length() == 0) {
            this.bn(2);
            return;
        }
        gu2.gz();
        this.f(gu2);
        if (gu2.X() > 0 && gu2.Y() == 0) {
            gu2.gA();
            gd.t(1000L);
        }
        this.a(gu2, stringArray);
        gu2.fi();
        this.bn(2);
    }

    void a(gu gu2, gy gy2) {
        int n2 = gr.kn > gy2.l ? gy2.l : gr.kn;
        this.cD = true;
        try {
            int n3 = gw.r.H();
            gu2.bq(gy2.fq);
            if (!gw.r.b(n3, au)) {
                fr.B("SK b\u00e1n " + gy2.fq + ": kh\u00f4ng th\u1ea5y h\u1ed9p nh\u1eadp s\u1ed1 l\u01b0\u1ee3ng, b\u1ecf qua");
                return;
            }
            gd.t(aw);
            int n4 = gw.o.H();
            gu2.b(28, (byte)0, String.valueOf(n2));
            boolean bl2 = gw.o.b(n4, av);
            fr.B("SK b\u00e1n " + gy2.fq + ": c\u00f3 " + gy2.l + ", b\u00e1n " + n2 + (bl2 ? "" : ", ch\u01b0a th\u1ea5y b\u00e1o \u0111\u00e3 b\u00e1n"));
            gd.t(aw);
            return;
        }
        finally {
            this.cD = false;
        }
    }

    public static int p(String string) {
        for (int i2 = 0; i2 < ac.length; ++i2) {
            if (!gn.o(ac[i2]).equals(gn.o(string))) continue;
            return i2;
        }
        return -1;
    }

    void void_a(gu gu2, ge ge2) {
        if (this.jO == 0) {
            this.jO = 1;
            this.fH = gm.fP;
            if (gm.kc > 0 && ge2 != null) {
                ge.a[] aArray = ge2.a(gm.kc);
                for (int i2 = 0; i2 < aArray.length; ++i2) {
                    int n2 = gh.p(aArray[i2].fG);
                    if (n2 < 0) continue;
                    this.fH = ad[n2];
                }
            }
        }
        if (gu2.w() == 24 && gu2.ab()) {
            this.bn(1);
            return;
        }
        int n3 = this.jS;
        this.jS = n3 + 1;
        if (n3 > 6) {
            this.bn(11);
            return;
        }
        gu gu3 = gu2;
        gu3.bp(gu3.y());
        gu2.c(24, 15000L);
        gd.t(1000L);
    }

    void o(gu gu2) {
        if (this.jO == 0) {
            int n2;
            this.jO = 1;
            this.aX.removeAllElements();
            gt[] gtArray = gu2.gt_arr_a();
            int n3 = gf.a.O() + 10;
            int n4 = gf.a.P() + 2;
            for (n2 = 0; n2 < gtArray.length; ++n2) {
                if (gf.a.x(gtArray[n2].kR) == 4) {
                    --n4;
                    continue;
                }
                n3 -= gh.B(gtArray[n2].kR);
            }
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            gh.b(this.fH, vector, vector2);
            for (n2 = 0; n2 < vector.size(); ++n2) {
                int n5;
                int n6 = gh.b(vector, n2);
                int n7 = gh.b(vector2, n2) - gh.a(gtArray, n6);
                if (n7 <= 0) continue;
                if (gf.a.x(n6) == 4) {
                    for (n5 = 0; n5 < n7 && n4 > 0; --n4, ++n5) {
                        this.aX.addElement(n6);
                    }
                    continue;
                }
                n5 = gh.B(n6);
                for (int i2 = 0; i2 < n7 && n3 >= n5; n3 -= n5, ++i2) {
                    this.aX.addElement(n6);
                }
            }
        }
        if (this.jR >= this.aX.size()) {
            this.bn(11);
            return;
        }
        int n8 = this.jR;
        this.jR = n8 + 1;
        int n9 = gh.b(this.aX, n8);
        gd.t(500L);
        int n10 = n9;
        gu2.ak(n10, gh.D(n10));
        gd.t(500L);
    }

    public static boolean c(int n2, int n3, int n4) {
        int n5;
        if ((n5 = gh.A(n2)) < 0) {
            if (n4 >= 0 && n3 > n4 * 60) {
                return true;
            }
            return false;
        }
        if (n2 != 55) {
            if (n2 == 60) {
                if (n3 > n5 - 230) {
                    return true;
                }
                return false;
            }
            if (n3 > n5 - 350) {
                return true;
            }
            return false;
        }
        if (n3 > n5 - 710) {
            return true;
        }
        return false;
    }

    void k(gu gu2) {
        gv[] gvArray = gu2.gv_arr_a();
        for (int i2 = 0; i2 < gvArray.length; ++i2) {
            gv gv2 = gvArray[i2];
            if (gv2.kS < 100) {
                gd.t(1000L);
                gu2.ai(i2, 111);
                break;
            }
            if (gv2.G) {
                gd.t(1000L);
                gu2.ai(i2, 124);
                break;
            }
            if (!gv2.H) continue;
            gd.t(1000L);
            gu2.ai(i2, 123);
            break;
        }
        this.bn(8);
    }

    public static int a(gt[] gtArray, int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < gtArray.length; ++i2) {
            if (gtArray[i2].kR != n2) continue;
            ++n3;
        }
        return n3;
    }
}

