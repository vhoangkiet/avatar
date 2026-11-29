package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class df {
    public short V;
    public byte aQ;
    public int l;
    public int[] var_int_arr_a = new int[2];
    public short az;
    public String var_java_lang_String_a = "";

    static {
    }

    public static df a(Vector vector, int n2) {
        int n3 = vector.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            df df2 = (df)vector.elementAt(i2);
            if (df2.V != n2) continue;
            return df2;
        }
        return null;
    }

}

