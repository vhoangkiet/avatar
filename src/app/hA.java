package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hA {
    static {
    }

    public static String C() {
        fv fv2 = fv.a;
        if (hE.a.aj() < 2000) {
            return "Kh\u00f4ng \u0111\u1ee7 xu mua b\u00e1nh m\u1ef3";
        }
        if (fv2.w() != 0 && !fE.t(0)) {
            return "Kh\u00f4ng t\u1edbi \u0111\u01b0\u1ee3c Khu m\u1eb7t tr\u1eddi \u0111\u1ec3 mua b\u00e1nh m\u1ef3";
        }
        fU.f(1000L);
        if (fv2.z() != 480 && fv2.A() != 49) {
            fv2.Y(480, 49);
            fv2.c(480, 49, 2, 0);
            fU.f(1000L);
        }
        int n2 = fH.f.H();
        hE.a.bP(8);
        boolean bl2 = fH.f.b(n2, 15000L);
        fU.f(1500L);
        if (bl2) {
            return null;
        }
        return "Mua b\u00e1nh m\u1ef3 kh\u00f4ng th\u1ea5y server tr\u1ea3 l\u1eddi";
    }

}

