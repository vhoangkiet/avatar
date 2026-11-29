package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hF
extends fh {
    private int fc;
    private String a;
    private long bv;
    private int iK;
    private int jF;
    private static long U;
    private int mx;
    hF(int n2, String string, int n3, int n4) {
        this.iK = n2;
        this.a = string;
        this.fc = n3;
        this.jF = n4;
    }

    static {
        U = 1000L;
    }

    @Override
    public String toString() {
        return (this.fc == 101 ? "H\u00f4n " : "\u0110\u00e1nh ") + this.a + " " + this.jF + " l\u1ea7n";
    }

    @Override
    protected void eB() {
        if (this.mx >= this.jF) {
            fL.J("Xong " + this.mx + " l\u1ea7n");
            fi.eJ();
            return;
        }
        long l2 = System.currentTimeMillis();
        if (l2 >= this.bv) {
            hE.a.ae(this.iK, this.fc);
            this.mx += 1;
            this.eG();
            this.bv = l2 + U;
        }
    }

    @Override
    public int int_u() {
        return this.mx;
    }

    public static void av(int n2, int n3) {
        i i2;
        if ((i2 = hE.a.a()) == null) {
            fL.K("H\u00e3y ch\u1ecdn m\u1ed9t ng\u01b0\u1eddi tr\u01b0\u1edbc r\u1ed3i g\u00f5 l\u1ea1i l\u1ec7nh");
            return;
        }
        fi.eL();
        fi.void_a(new hF(i2.ag, i2.var_java_lang_String_a, n2, n3));
    }
}

