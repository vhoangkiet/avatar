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
            return "Không đủ xu mua bánh mỳ";
        }
        if (fv2.w() != 0 && !fE.t(0)) {
            return "Không tới được Khu mặt trời để mua bánh mỳ";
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
        return "Mua bánh mỳ không thấy server trả lời";
    }

}

