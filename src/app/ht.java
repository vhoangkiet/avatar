package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;

public final class ht
implements Runnable {
    private b[] var_ht$b_arr_a;
    public static boolean bT;
    public static String gh;
    private long bq;
    private int bj;
    private static ht var_ht_a;
    static volatile boolean eB;
    private static final Object b;
    public static int mf;
    private static boolean eA;
    static {
        b = new Object();
        gh = "";
        ht.dl();
    }

    public static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("AutoClickSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                mf = dataInputStream.readInt();
                gh = dataInputStream.readUTF();
                return;
            }
            catch (Exception exception) {}
        }
    }

    private void J(String string) {
        if (hE.a.V() && fv.a.w() != -1) {
            fL.j(150, string);
        }
        hE.a.ak(string);
    }

    public void gn() {
        if (bT) {
            ht.iV();
            this.J("T\u1eaft auto click");
            return;
        }
        if (hE.a.aG()) {
            if (gh.equals("")) {
                fL.K("AutoClick ch\u01b0a \u0111\u01b0\u1ee3c c\u00e0i \u0111\u1eb7t!");
                return;
            }
            b[] bArray = ht.a(gh);
            if (bArray == null) {
                fL.K("L\u1ed7i c\u00e0i \u0111\u1eb7t AutoClick. Vui l\u00f2ng ki\u1ec3m tra l\u1ea1i!");
                return;
            }
            this.var_ht$b_arr_a = bArray;
            this.bj = 0;
            this.bq = System.currentTimeMillis();
            ht.iU();
            bT = true;
            new Thread(this).start();
            this.J("B\u1eadt auto click");
        }
    }

    public static void eQ() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G(bT ? "T\u1eaft auto" : "B\u1eadt auto", new c()));
        vector.addElement(new G("C\u00e0i \u0111\u1eb7t", new a()));
        dr.a().a(vector, 0);
    }

    public static boolean O(int n2) {
        if (n2 != mf && (mf != 0 || n2 != 35)) {
            return false;
        }
        hB.a().eQ();
        return true;
    }

    @Override
    public void run() {
        while (bT) {
            if (this.bj >= this.var_ht$b_arr_a.length) {
                this.bj = 0;
            }
            b b2 = this.var_ht$b_arr_a[this.bj];
            if (System.currentTimeMillis() - this.bq >= (long)b2.mh) {
                hE.a.g(b2.mg, true);
                if (b2.mi > 0) {
                    eA = true;
                    Object object = b;
                    synchronized (object) {
                        try {
                            b.wait(b2.mi);
                        }
                        catch (InterruptedException interruptedException) {}
                    }
                }
                hE.a.g(b2.mg, false);
                this.bq = System.currentTimeMillis();
                this.bj += 1;
            }
            fU.f(100L);
        }
    }

    public static b[] a(String string) {
        Vector<b> vector = new Vector<b>();
        String[] stringArray = ff.java_lang_String_arr_a(string, ",");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string2 = stringArray[i2].trim();
            if (string2.equals("")) continue;
            String[] stringArray2 = ff.java_lang_String_arr_a(string2, ":");
            int n2 = 0;
            int n3 = -1;
            int n4 = 0;
            if (stringArray2.length >= 2) {
                try {
                    n2 = Integer.parseInt(stringArray2[0].trim());
                    n3 = Integer.parseInt(stringArray2[1].trim());
                    if (stringArray2.length > 2) {
                        n4 = Integer.parseInt(stringArray2[2].trim());
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    n3 = -1;
                }
            }
            if (n3 < 0) continue;
            vector.addElement(new b(n2, n3 * 1000, n4 < 50 ? 0 : n4));
        }
        if (vector.isEmpty()) {
            return null;
        }
        b[] objectArray = new b[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    static void iV() {
        bT = false;
        ht.iU();
    }

    public static boolean N(int n2) {
        if (eB || mf == 0 || n2 != mf) {
            return false;
        }
        ht.a().gn();
        return true;
    }

    public static synchronized ht a() {
        if (var_ht_a == null) {
            var_ht_a = new ht();
        }
        return var_ht_a;
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(mf);
            dataOutputStream.writeUTF(gh);
            dataOutputStream.flush();
            fK.b("AutoClickSettings", byteArrayOutputStream.toByteArray());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static void iU() {
        if (eA) {
            Object object = b;
            synchronized (object) {
                b.notifyAll();
            }
            eA = false;
        }
    }

    static final class c
    implements be {
        c() {
        }

        @Override
        public void aT() {
            ht.a().gn();
        }
    }

    static final class a
    implements be {
        a() {
        }

        @Override
        public void aT() {
            hB.a().eQ();
        }
    }

    public static final class b {
        public final int mg;
        public final int mh;
        public final int mi;

        b(int n2, int n3, int n4) {
            this.mg = n2;
            this.mh = n3;
            this.mi = n4;
        }
    }
}

