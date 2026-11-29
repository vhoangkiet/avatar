package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

final class bf
implements be {
    private final dH a;
    bf(dk dk2, dH dH2) {
        this.a = dH2;
    }

    static {
    }

    @Override
    public final void aT() {
        if (this.a.fq != -1) {
            aY.a().U(this.a.fq);
            fd.ev();
            return;
        }
        if (this.a.Q == null || this.a.Q.equals("")) {
            GameMidlet.h(this.a.R, this.a.S);
        }
    }

}

