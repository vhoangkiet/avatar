package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import main.GameMidlet;

public final class hK
extends fh {
    private long bB;
    private final int mL;
    private static Vector bm;
    private static Vector bn;
    private static Hashtable z;
    private final int mN;
    private boolean eR;
    private final int mM;
    private final String gn;
    private int jX;
    private static final Random l;
    private int mP;
    private static final int[][] t;
    private final int mO;
    private long aM;
    private long bA;

    public hK(int n2) {
        fv fv2 = fv.a;
        this.mL = n2;
        this.aM = System.currentTimeMillis();
        this.bB = hK.n(1, 45) * 1000 + 15000;
        this.mM = fv2.w() == 6 && fv2.B() % 2 == n2 ? fv2.B() : -1;
        this.gn = fv2.y() + "-" + n2;
        Integer n3 = (Integer)z.get(this.gn);
        this.mP = n3 != null ? n3 : 0;
        this.mN = hK.n(150, 350);
        this.mO = hK.n(60, 120);
    }

    static {
        bm = new Vector();
        bn = new Vector();
        z = new Hashtable();
        t = new int[2][30];
        l = new Random();
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < 60; ++i2) {
            if (i2 % 2 == 0) {
                if (n2 < 30) {
                    hK.t[0][n2] = i2;
                }
                ++n2;
                continue;
            }
            if (n3 < 30) {
                hK.t[1][n3] = i2;
            }
            ++n3;
        }
    }

    private void z(fv fv2) {
        if (this.mM != -1 && this.mM % 2 == this.mL) {
            if (fv2.w() != 6 || fv2.B() != this.mM) {
                fv2.V(this.mN, this.mO);
                fv2.W(6, this.mM);
                return;
            }
        } else {
            int n2 = 60;
            int n3 = -1;
            int n4 = fH.g.H();
            fH.E = null;
            fH.cm = true;
            fv2.aV(9);
            if (fH.g.b(n4, 5000L)) {
                int[] nArray = fH.E;
                if (fH.E != null && nArray.length > 0) {
                    n2 = nArray.length;
                    if (this.jX >= nArray.length) {
                        this.jX = 0;
                    }
                    while (this.jX < nArray.length) {
                        if (this.jX % 2 == this.mL && nArray[this.jX] > 0 && (fv2.w() != 6 || fv2.B() != this.jX)) {
                            n3 = this.jX;
                            break;
                        }
                        this.jX += 1;
                    }
                    if (n3 == -1) {
                        fH.cm = false;
                        return;
                    }
                }
                fH.E = null;
            }
            fH.cm = false;
            fv2.V(this.mN, this.mO);
            if (n3 != -1) {
                fv2.W(6, n3);
                return;
            }
            int n5 = n2 / 2 - 1;
            if (n5 > 29) {
                n5 = 29;
            }
            int n6 = t[this.mL][hK.n(0, n5 < 0 ? 0 : n5)];
            if (fv2.w() != 6 || fv2.B() != n6) {
                fv2.W(6, n6);
            }
        }
    }

    public static void jn() {
        bm.removeAllElements();
        bn.removeAllElements();
        z.clear();
        fL.K("\u0110\u00e3 reset d\u1eef li\u1ec7u!");
    }

    public static String a(int n2, String string) {
        Vector vector = n2 == 0 ? bm : bn;
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            String[] stringArray = (String[])vector.elementAt(i2);
            if (!(n2 == 0 ? string.equals(stringArray[1]) : string.startsWith(stringArray[1]) && string.endsWith(stringArray[2]))) continue;
            return stringArray[0];
        }
        return null;
    }

    @Override
    protected void eB() {
        fv fv2 = fv.a;
        if (this.a(300000L)) {
            this.bA = 0L;
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (this.k().isEmpty()) {
            if (this.eR && this.boolean_w()) {
                fr.B("QUIZ l\u1ed7i t\u1ea3i d\u1eef li\u1ec7u c\u00e2u h\u1ecfi, tr\u1ea3 quy\u1ec1n cho " + this.fh_a());
                fL.J("L\u1ed7i t\u1ea3i d\u1eef li\u1ec7u!");
                fi.eJ();
                return;
            }
            if (this.eR) {
                fi.eL();
                fL.K("L\u1ed7i t\u1ea3i d\u1eef li\u1ec7u!");
                return;
            }
            this.eR = true;
            hK.ah(this.mL);
            return;
        }
        if (!fv2.L()) {
            if (fv2.H() && !this.aJ()) {
                fv2.fj();
                return;
            }
            if (fv2.F()) {
                long l2 = System.currentTimeMillis() - this.F;
                if (l2 < 2000L) {
                    fU.f(2000L - l2);
                }
                fv2.aS(5);
                fv2.T(9);
                if (fE.b(15000L)) {
                    fU.f(3000L);
                }
                return;
            }
            if (fv2.w() != -1 && !fE.boolean_n(fv2.w())) {
                fv2.fc();
                fU.f(2000L);
                return;
            }
            if (this.aJ() && (this.bA <= 0L || System.currentTimeMillis() - this.bA <= 5000L)) {
                if (System.currentTimeMillis() - this.aM > this.bB) {
                    this.aM = System.currentTimeMillis();
                    this.bB = hK.n(1, 45) * 1000 + 15000;
                    fv fv3 = fv2;
                    fv3.Y(fv3.z(), fv2.A());
                    fv fv4 = fv2;
                    fv4.c(fv4.z(), fv2.A(), 2, 0);
                    fU.f(1000L);
                    return;
                }
            } else {
                int n2 = fv2.B();
                int n3 = fv2.w();
                this.z(fv2);
                if (hK.a(fv2, n3, n2, 5000L)) {
                    fU.f(1000L);
                    fv2.Y(this.mN, this.mO);
                    fv2.c(this.mN, this.mO, 2, 0);
                    this.aM = System.currentTimeMillis();
                    this.bA = 0L;
                }
            }
        }
    }

    @Override
    protected void h(int n2, String string) {
        if (fv.a.w() == 6) {
            String string2 = string.toLowerCase();
            if (this.bA == 0L && this.mM == -1 && string2.startsWith("ch\u00fang ta c\u00f9ng \u0111\u1ee3i c\u00e1c b\u1ea1n")) {
                this.bA = System.currentTimeMillis();
                return;
            }
            if (this.mL == 0 && string2.indexOf(" - ") != -1) {
                String string3 = ff.java_lang_String_arr_a(string2, " - ")[0].trim();
                if (string3.length() > 0) {
                    this.eG();
                    this.bA = 0L;
                    hK.r(this.mL, string3);
                }
                return;
            }
            if (this.mL == 1 && string2.indexOf("...") != -1) {
                this.eG();
                this.bA = 0L;
                hK.r(this.mL, string2);
                return;
            }
            if (string2.startsWith("ch\u00fac m\u1eebng b\u1ea1n") && string2.indexOf(" " + hK.n().toLowerCase() + " ") != -1) {
                this.mP += 1;
                z.put(this.gn, this.mP);
            }
        }
    }

    @Override
    protected boolean boolean_b(String string) {
        if (!string.startsWith("Khu v\u1ef1c \u0111\u00e3 \u0111\u1ea7y") && !string.startsWith("B\u1ea1n \u0111\u00e3 \u1edf khu v\u1ef1c n\u00e0y")) {
            return super.boolean_b(string);
        }
        this.jX += 1;
        fH.a.fR();
        return true;
    }

    public static void ah(int n2) {
        InputStream inputStream = hK.class.getResourceAsStream("/quiz" + n2 + ".bin");
        try {
            if (inputStream != null) {
                try (DataInputStream dataInputStream = new DataInputStream(inputStream);){
                    hK.a(n2, dataInputStream);
                    return;
                }
            }
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    private static String n() {
        String string;
        if ((string = GameMidlet.l != null ? GameMidlet.l.var_java_lang_String_a : null) != null) {
            return string;
        }
        return "";
    }

    private static boolean a(fv fv2, int n2, int n3, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv2.w() == n2 && fv2.B() == n3) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Tr\u1ea3 l\u1eddi win: " + this.mP, n2);
        fz.a(graphics, "Khu hi\u1ec7n t\u1ea1i: " + fv.a.B(), n2 + 14);
    }

    static int n(int n2, int n3) {
        return n2 + l.nextInt(n3 - n2 + 1);
    }

    private Vector k() {
        if (this.mL == 0) {
            return bm;
        }
        return bn;
    }

    @Override
    public int int_u() {
        return this.mP;
    }

    static void r(int n2, String string) {
        new Thread(new Runnable(){
            private /* synthetic */ int mQ;
            private /* synthetic */ String go;
            {
                this.mQ = n2;
                this.go = string;
            }

            @Override
            public void run() {
                String string;
                if ((string = hK.a(this.mQ, this.go)) != null) {
                    fv.a.e(string);
                }
            }
        }).start();
    }

    private static String[] e(String string) {
        String[] stringArray;
        int n2;
        if ((n2 = (stringArray = ff.java_lang_String_arr_a(string, "|")).length) > 0 && stringArray[n2 - 1].length() == 0) {
            --n2;
        }
        String[] stringArray2 = new String[n2];
        System.arraycopy(stringArray, 0, stringArray2, 0, n2);
        return stringArray2;
    }

    public static void bT(int n2) {
        fi.void_a(new hK(n2));
    }

    private boolean aJ() {
        fv fv2;
        if ((fv2 = fv.a).w() == 6 && fv2.B() % 2 == this.mL) {
            return true;
        }
        return false;
    }

    public static boolean a(int n2, DataInputStream dataInputStream) throws IOException {
        if (dataInputStream.readByte() == 1) {
            int n3 = dataInputStream.readInt();
            for (int i2 = 0; i2 < n3; ++i2) {
                String[] stringArray = hK.e(dataInputStream.readUTF());
                if (n2 == 0) {
                    if (stringArray.length != 2 || stringArray[0].length() <= 0 || stringArray[1].length() <= 0) continue;
                    String[] stringArray2 = new String[2];
                    stringArray2[0] = stringArray[0];
                    stringArray2[1] = stringArray[1];
                    bm.addElement(stringArray2);
                    continue;
                }
                if (stringArray.length != 3 || stringArray[0].length() <= 0 || stringArray[1].length() <= 0 || stringArray[2].length() <= 0) continue;
                String[] stringArray3 = new String[3];
                stringArray3[0] = stringArray[0];
                stringArray3[1] = stringArray[1];
                stringArray3[2] = stringArray[2];
                bn.addElement(stringArray3);
            }
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Auto Ti\u1ebfng " + (this.mL == 0 ? "Anh" : "Vi\u1ec7t");
    }
}

