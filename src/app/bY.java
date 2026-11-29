package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

final class bY
implements be {
    private final byte[] p;
    final dj a;
    private final String z;
    private final int dB;
    private final String[] k;
    private final byte aG;

    bY(dj dj2, String string, String[] stringArray, int n2, byte by2, byte[] byArray) {
        this.a = dj2;
        this.z = string;
        this.k = stringArray;
        this.dB = n2;
        this.aG = by2;
        this.p = byArray;
    }

    static {
    }

    @Override
    public final void aT() {
        Vector<G> vector = new Vector<G>();
        if (!dj.a(this.a) && this.z.equals(dj.var_java_lang_String_E)) {
            vector.addElement(new G(et.ag, 50));
        }
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            bY bY2 = this;
            vector.addElement(new G(this.k[i2], new bZ(bY2, bY2.dB, this.aG, this.p, i2)));
        }
        dr.a().a(vector, 0);
    }
}

