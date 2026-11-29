package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public final class fj
implements be {
    private final int ip;

    private fj(int n2) {
        this.ip = n2;
    }

    static {
    }

    static void aR(int n2) {
        if (!fk.l(n2)) {
            fL.K("Chức năng này chưa làm xong, chưa dùng được.");
        }
    }

    @Override
    public final void aT() {
        fj.aR(this.ip);
    }

    static G a(String string, int n2) {
        return new G(string, fj.a(n2));
    }

    public static void eS() {
        new a(10).aT();
    }

    public static void eT() {
        new a(31).aT();
    }

    public static be a(int n2) {
        return new fj(n2);
    }

    public static void eQ() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Auto Câu Cá", new a(1)));
        vector.addElement(new G("Auto kim Cương", new a(3)));
        vector.addElement(new G("Auto Farm", new a(5)));
        vector.addElement(new G("Nông trại chuyển acc", new a(37)));
        vector.addElement(new G("Auto Anh Việt", new a(7)));
        vector.addElement(new G("Auto Tìm NPC", new a(10)));
        vector.addElement(new G("Auto Dùng Vật Phẩm", new a(12)));
        vector.addElement(new G("Auto Bán Đá", new a(15)));
        if (fd.var_dF_e == dp.a()) {
            vector.addElement(fj.a("Auto Hôn", 17));
            vector.addElement(fj.a("Auto Đánh", 18));
        }
        vector.addElement(new G("Auto TX", new a(19)));
        vector.addElement(fj.a("Auto Click", 21));
        vector.addElement(fj.a("Auto cho ăn xin", 22));
        vector.addElement(new G("Treo nick vs farm", new a(23)));
        vector.addElement(new G("Farm giúp bạn bè", new a(25)));
        if (GameMidlet.l.var_short_s != -1) {
            vector.addElement(fj.a("Farm giúp " + (GameMidlet.l.var_byte_b == 1 ? "vợ" : "chồng"), 27));
        }
        vector.addElement(new G("Auto Ai Cập", new a(28)));
        vector.addElement(fj.a("Hô phong hoán vũ", 30));
        vector.addElement(new G("Biến hình Kirby", new a(31)));
        vector.addElement(new G("Auto đua pet", new a(34)));
        dr.a().a(vector, 0);
    }

    public static void eR() {
        fj.aR(36);
    }

    static void U(int n2, int n3) {
        Vector<G> vector = new Vector<G>();
        vector.addElement(fj.a("Bật Auto", n2));
        vector.addElement(fj.a("Cài đặt", n3));
        dr.a().a(vector, 0);
    }

    static final class a
    implements be {
        private final int iq;
        a(int n2) {
            this.iq = n2;
        }

        static {
        }

        @Override
        public final void aT() {
            switch (this.iq) {
                case 7: {
                    Vector<G> vector = new Vector<G>();
                    vector.addElement(fj.a("Tiếng Anh", 7));
                    vector.addElement(fj.a("Tiếng Việt", 8));
                    vector.addElement(fj.a("Reset dữ liệu", 9));
                    dr.a().a(vector, 0);
                    return;
                }
                case 12: {
                    Vector<G> vector = new Vector<G>();
                    vector.addElement(fj.a("Bật auto", 12));
                    vector.addElement(fj.a("D.s tự dùng", 13));
                    vector.addElement(fj.a("D.s tự bỏ", 14));
                    dr.a().a(vector, 0);
                    return;
                }
                case 31: {
                    Vector<G> vector = new Vector<G>();
                    vector.addElement(fj.a("Lựa chọn", 31));
                    vector.addElement(fj.a("Xem trước", 32));
                    vector.addElement(fj.a("Quãng nghỉ: " + gT.aF, 33));
                    dr.a().a(vector, 0);
                    return;
                }
            }
            fj.U(this.iq, this.iq + 1);
        }
    }
}

