package app;
/*
 * Decompiled with CFR 0.152.
 */
import main.GameMidlet;

final class ct
implements be {
    private aJ b;
    private final C a;
    ct(aJ aJ2, C c2) {
        this.b = aJ2;
        this.a = c2;
    }

    static {
    }

    @Override
    public final void aT() {
        ((n)GameMidlet.l).L = (byte)0;
        aJ.var_h_i.H = ((dE)this.a).H / dk.C;
        aJ.var_h_i.I = ((dE)this.a).I / dk.C;
        aJ.a(this.b, this.a);
    }

}

