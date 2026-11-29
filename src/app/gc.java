package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class gc
extends fh {
    private int jM;
    private long aq;
    static {
    }

    @Override
    protected void eB() {
        fv fv2;
        if ((fv2 = fv.a).w() != 21) {
            if (fE.t(21)) {
                this.aq = System.currentTimeMillis() + 60000L;
                return;
            }
            fU.f(5000L);
            return;
        }
        long l2 = System.currentTimeMillis();
        if (this.jM < 29 && l2 >= this.aq) {
            this.jM += 1;
            this.aq = l2 + 60000L;
            fv fv3 = fv2;
            fv3.c(fv3.z(), fv2.A(), 2, 0);
        }
    }

    @Override
    public String toString() {
        return "\u0110\u1ee3i \u1edf khu nh\u00e0 \u1edf";
    }

    @Override
    public boolean s() {
        return true;
    }
}

