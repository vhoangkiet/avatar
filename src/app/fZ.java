package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class fZ
implements be {
    private final int jx;
    private fZ(int n2) {
        this.jx = n2;
    }

    static {
    }

    @Override
    public final void aT() {
        switch (this.jx) {
            case 0: {
                fY.eQ();
                return;
            }
            case 1: {
                if (fV.fV_a() != null) {
                    fi.eL();
                    fV.fS();
                    fL.J("Tắt auto");
                    return;
                }
                fV.aD();
                return;
            }
            case 2: {
                int n2 = fX.k(fW.b.q());
                fL.K("Đã xóa dữ liệu cache hôm nay (" + n2 + " mục)");
            }
        }
    }

    public static void eQ() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Cài đặt nhiệm vụ", new fZ(0)));
        vector.addElement(new G(fV.fV_a() != null ? "Tắt Auto" : "Bật Auto", new fZ(1)));
        vector.addElement(new G("Xóa dữ liệu cache", new fZ(2)));
        dr.a().a(vector, 0);
    }
}

