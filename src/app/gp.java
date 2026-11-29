package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public final class gp {
    public static int jU;
    public static String fR;
    public static int jV;
    public static String fT;
    private static boolean bS;
    public static String fS;
    public static String fQ;
    public static int kj;
    public static boolean[] l;

    static {
        fQ = "6,7,11,12,19,20";
        fR = "ten.npc";
        fS = "1,2,3,4,5,6,7,8,9";
        jU = 0;
        jV = 10;
        fT = "Ban can";
        kj = 250;
        l = new boolean[2];
    }

    public static boolean Y() {
        return l[1];
    }

    public static void dl() {
        if (!bS) {
            bS = true;
            gp.go();
        }
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(fQ);
            dataOutputStream.writeUTF(fR);
            dataOutputStream.writeUTF(fS);
            dataOutputStream.writeInt(jU);
            dataOutputStream.writeInt(jV);
            dataOutputStream.writeUTF(fT);
            dataOutputStream.writeInt(kj);
            dataOutputStream.writeBoolean(l[0]);
            dataOutputStream.writeBoolean(l[1]);
            fK.b("_EventNpcSettings", byteArrayOutputStream.toByteArray());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static int[] c() {
        return fy.a(fS);
    }

    public static int[] b() {
        return fy.a(fQ);
    }

    public static void go() {
        byte[] byArray;
        if ((byArray = fK.c("_EventNpcSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                fQ = dataInputStream.readUTF();
                fR = dataInputStream.readUTF();
                fS = dataInputStream.readUTF();
                jU = dataInputStream.readInt();
                jV = dataInputStream.readInt();
                fT = dataInputStream.readUTF();
                kj = dataInputStream.readInt();
                boolean[] blArray = new boolean[2];
                blArray[0] = dataInputStream.readBoolean();
                blArray[1] = dataInputStream.readBoolean();
                l = blArray;
                return;
            }
            catch (Exception exception) {}
        }
    }
}

