package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

final class bw
implements be {
    private final el var_el_d;
    private final int dr;
    private final dQ var_dQ_d;
    private bx a;
    private final Vector S;
    private final Vector R;
    private final int dq;

    bw(bx bx2, dQ dQ2, int n2, Vector vector, Vector vector2, el el2, int n3) {
        this.a = bx2;
        this.var_dQ_d = dQ2;
        this.dq = n2;
        this.R = vector;
        this.S = vector2;
        this.var_el_d = el2;
        this.dr = n3;
    }

    @Override
    public final void aT() {
        aY.a().E(this.var_dQ_d.aH, this.dq);
        this.R.removeElementAt(eb.dO);
        this.S.removeElement(this.var_el_d);
        if (this.dr == 0) {
            if (dm.a().az) {
                dm.a();
                dm.cD();
                return;
            }
            this.a.d.cP();
            return;
        }
        bb.bb_a().bU();
    }
}

