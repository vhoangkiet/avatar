package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

final class bx
implements be {
    private final int ds;
    final dp d;
    private final Vector T;
    private final int dt;
    bx(dp dp2, Vector vector, int n2, int n3) {
        this.d = dp2;
        this.T = vector;
        this.ds = n2;
        this.dt = n3;
    }

    static {
    }

    @Override
    public final void aT() {
        Object object;
        Vector<Object> vector = new Vector<Object>();
        for (int i2 = 0; i2 < this.T.size(); ++i2) {
            object = (el)this.T.elementAt(i2);
            dQ dQ2 = j.dQ_a(((el)object).P);
            if (dQ2 == null || dQ2.bk == 30 || dQ2.bk == 40) continue;
            vector.addElement(object);
        }
        if (eb.dO < vector.size()) {
            el el2 = (el)vector.elementAt(eb.dO);
            object = j.dQ_a(el2.P);
            if (!j.boolean_a((int)((dQ)object).bk) || this.ds == 1) {
                fd.a(et.di, new bw(this, (dQ)object, this.ds, vector, this.T, el2, this.dt));
            }
        }
    }

}

