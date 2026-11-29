package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.TimeZone;
import java.util.Vector;

public final class fS {
    public static int iT;
    public static int iU;
    public static int iR;
    private static long Q;
    public static int iV;
    private static int iW;
    private static long T;
    public static int iP;
    private static int iO;
    public static String fr;
    private static int iX;
    public static int iS;
    private static long S;
    public static int iQ;
    public static String fq;
    private static final Hashtable j;
    static {
        fr = "";
        iW = -1;
        iX = -1;
        j = new Hashtable();
    }

    public static synchronized void bh(int n2) {
        iV += n2;
        fS.fP();
    }

    private static void bj(int n2) {
        byte[] byArray;
        if ((byArray = fq == null ? null : fK.c(fS.l(fq))) == null) {
            fS.bi(n2);
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            iO = dataInputStream.readInt();
            Q = dataInputStream.readLong();
            iP = dataInputStream.readInt();
            iQ = dataInputStream.readInt();
            S = dataInputStream.readLong();
            fS.fN();
            return;
        }
        catch (Exception exception) {
            fK.I(fS.l(fq));
            fS.bi(n2);
            return;
        }
    }

    public static synchronized void bf(int n2) {
        iT += n2;
        fS.fP();
    }

    public static synchronized void bb(int n2) {
        iQ = n2;
        fS.fQ();
    }

    public static synchronized boolean d(long l2) {
        if (iQ > 0 && iR >= iQ || T > 0L && l2 >= T) {
            return true;
        }
        return false;
    }

    public static synchronized void ba(int n2) {
        fS.aZ(n2);
        iW = -1;
    }

    public static String[] d() {
        String[] stringArray = fK.c();
        Vector<String> vector = new Vector<String>();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string;
            String string2 = stringArray[i2];
            if (!string2.startsWith("_") || !string2.endsWith("Coin") && !string2.endsWith("Data") || (string = string2.substring(1, string2.length() - 4)).length() <= 0 || vector.contains(string)) continue;
            vector.addElement(string);
        }
        String[] objectArray = new String[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    static void fP() {
        if (fq != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeInt(iR);
                dataOutputStream.writeInt(iS);
                dataOutputStream.writeInt(iT);
                dataOutputStream.writeInt(iU);
                dataOutputStream.writeInt(iV);
                fK.b(fS.k(fq), byteArrayOutputStream.toByteArray());
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static synchronized void a(int n2, String string, int n3) {
        iW = n3;
        if (n2 != iX || fq == null || !fq.equals(string)) {
            iX = n2;
            fq = string;
            fS.fO();
            fS.bj(n3);
        }
    }

    private static void fO() {
        byte[] byArray = fq == null ? null : fK.c(fS.k(fq));
        fS.fM();
        if (byArray != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                iR = dataInputStream.readInt();
                iS = dataInputStream.readInt();
                iT = dataInputStream.readInt();
                iU = dataInputStream.readInt();
                iV = dataInputStream.readInt();
            }
            catch (Exception exception) {
                fK.I(fS.k(fq));
                fS.fM();
            }
        }
        if (fq != null && j.put(fq, Boolean.TRUE) == null) {
            iS = 0;
            iT = 0;
            iU = 0;
            fS.fP();
        }
    }

    public static synchronized void bg(int n2) {
        iU += n2;
        fS.fP();
    }

    private static void fM() {
        iR = 0;
        iS = 0;
        iT = 0;
        iU = 0;
        iV = 0;
    }

    private static void bi(int n2) {
        iO = n2;
        Q = Calendar.getInstance(TimeZone.getTimeZone("Asia/Ho_Chi_Minh")).getTime().getTime();
        iP = 0;
        iQ = 0;
        S = System.currentTimeMillis();
        fS.fQ();
        fS.fN();
    }

    public static synchronized void aZ(int n2) {
        if (n2 >= 0 && iW != -1 && n2 != iW) {
            iR += n2 - iW;
            iW = n2;
            fS.fP();
        }
    }

    public static void M(String string) {
        fK.I(fS.k(string));
        fK.I(fS.l(string));
    }

    public static synchronized void bc(int n2) {
        iP = n2;
        fS.fQ();
        fS.fN();
    }

    static String l(String string) {
        return "_" + string + "Data";
    }

    public static String a(long l2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(l2));
        return calendar.get(5) + "/" + (calendar.get(2) + 1) + "/" + calendar.get(1);
    }

    public static synchronized void bd(int n2) {
        fS.fM();
        fS.fP();
        fS.bi(n2);
    }

    public static synchronized void be(int n2) {
        iS += n2;
        fS.fP();
    }

    static void fN() {
        fS.a(Q);
        if (iP > 0) {
            T = S + (long)iP * 86400000L;
            fr = fS.a(Q + (long)iP * 86400000L);
            return;
        }
        T = 0L;
        fr = "";
    }

    static String k(String string) {
        return "_" + string + "Coin";
    }

    static void fQ() {
        if (fq != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeInt(iO);
                dataOutputStream.writeLong(Q);
                dataOutputStream.writeInt(iP);
                dataOutputStream.writeInt(iQ);
                dataOutputStream.writeLong(S);
                fK.b(fS.l(fq), byteArrayOutputStream.toByteArray());
                return;
            }
            catch (Exception exception) {}
        }
    }

}

