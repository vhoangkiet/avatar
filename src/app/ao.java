package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

final class ao
implements be {
    private final int bI;
    private final el b;
    private final int bH;
    private final int bG;

    ao(dp dp2, el el2, int n2, int n3, int n4) {
        this.b = el2;
        this.bG = n2;
        this.bH = n3;
        this.bI = n4;
    }

    static {
    }

    @Override
    public final void aT() {
        dQ dQ2 = j.dQ_a(this.b.P);
        if (!(this.bG != GameMidlet.l.ag || j.boolean_a((int)dQ2.bk) && this.bH == 0)) {
            if (this.bH == 1) {
                ao ao2 = this;
                hH.a(this.b.P, new ap(ao2, ao2.bH, this.bI, this.b));
                return;
            }
            ao ao3 = this;
            fd.a(et.x[this.bH], new ap(ao3, ao3.bH, this.bI, this.b));
        }
    }

}

