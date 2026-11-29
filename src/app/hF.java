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
        return (this.fc == 101 ? "Hôn " : "Đánh ") + this.a + " " + this.jF + " lần";
    }

    @Override
    protected void eB() {
        if (this.mx >= this.jF) {
            fL.J("Xong " + this.mx + " lần");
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
            fL.K("Hãy chọn một người trước rồi gõ lại lệnh");
            return;
        }
        fi.eL();
        fi.void_a(new hF(i2.ag, i2.var_java_lang_String_a, n2, n3));
    }
}

