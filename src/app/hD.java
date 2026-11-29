package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hD
implements be {
    private final short aZ;
    private final boolean eE;
    private hD(short s2, boolean bl2) {
        this.aZ = s2;
        this.eE = bl2;
    }

    static {
    }

    public static String[] a(int n2) {
        boolean bl2 = hC.a(hC.bk, n2);
        boolean bl3 = hC.a(hC.bl, n2);
        Vector<String> vector = new Vector<String>();
        if (!bl2 && !bl3) {
            vector.addElement("Thêm vào d.s tự dùng");
            vector.addElement("Thêm vào d.s tự bỏ");
        } else {
            if (bl2) {
                vector.addElement("Xóa khỏi d.s tự dùng");
            }
            if (bl3) {
                vector.addElement("Xóa khỏi d.s tự bỏ");
            }
        }
        String[] objectArray = new String[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    @Override
    public final void aT() {
        hD.f(this.aZ, this.eE);
    }

    public static int a(short[] sArray, int[] nArray, int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < sArray.length; ++i2) {
            if (nArray[i2] == -2147483648 || nArray[i2] == 30 || nArray[i2] == 40) continue;
            if (n3 == n2) {
                return sArray[i2];
            }
            ++n3;
        }
        return -1;
    }

    public static void b(Vector vector, Vector vector2, int n2) {
        if (vector2 != null) {
            String[] stringArray;
            int n3;
            int n4 = vector2.size();
            short[] sArray = new short[n4];
            int[] nArray = new int[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                el elObj = (el)vector2.elementAt(n3);
                dQ dQ2 = j.dQ_a(elObj.P);
                sArray[n3] = elObj.P;
                nArray[n3] = dQ2 == null ? -2147483648 : dQ2.bk;
            }
            n3 = hD.a(sArray, nArray, n2);
            if (n3 >= 0) {
                stringArray = hD.a(n3);
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    boolean bl2 = stringArray[i2] == "Thêm vào d.s tự dùng" || stringArray[i2] == "Xóa khỏi d.s tự dùng" ? true : false;
                    vector.addElement(new G(stringArray[i2], new hD((short)n3, bl2)));
                }
            }
        }
    }

    public static void f(int n2, boolean bl2) {
        Vector vector = bl2 ? hC.bk : hC.bl;
        Short s2 = new Short((short)n2);
        if (hC.a(vector, n2)) {
            vector.removeElement(s2);
        } else {
            vector.addElement(s2);
        }
        if (bl2) {
            hC.ja();
            return;
        }
        hC.jb();
    }
}

