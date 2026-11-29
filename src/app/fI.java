package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public final class fI
extends g {
    private static fI a;
    static {
    }

    static void fC() {
        Vector<G> vector = new Vector<G>();
        vector.addElement(new G("Thêm hoặc sửa TK", new fD()));
        vector.addElement(fI.a("Nhập từ file nội bộ", 5));
        vector.addElement(fI.a("Nhập từ file trên máy", 7));
        vector.addElement(fI.a("Xuất ra file text", 8));
        vector.addElement(fI.a("Xóa hết TK đã lưu", 9));
        vector.addElement(fI.a("Xóa rác dữ liệu TK", 11));
        vector.addElement(fI.a("Xuất mẫu captcha", 41));
        dr.a().a(vector, 0);
    }

    static String n() {
        return GameMidlet.l.var_java_lang_String_a;
    }

    public static void fB() {
        Vector<G> vector = new Vector<G>();
        if (!fQ.bT && !fQ.cq) {
            dl dl2 = dl.a();
            if (dl2.c.g().length() != 0 && dl2.d.g().length() != 0) {
                vector.addElement(fI.a("Lưu TK hiện tại", 1));
            }
            vector.addElement(new G("Chuyển TK", new fR()));
            vector.addElement(fI.a("Quản lý TK", 2));
        } else {
            vector.addElement(fI.a("Tắt Auto", 3));
        }
        vector.addElement(fI.a("Kiểu gõ TV", 4));
        vector.addElement(new G(et.cy, 4));
        vector.addElement(new G(et.bc, 5));
        vector.addElement(new G(et.cA, 9));
        vector.addElement(new G(et.ay, 2));
        dr.a().a(vector, 0);
    }

    public static fI a() {
        if (a == null) {
            a = new fI();
        }
        return a;
    }

    static String m() {
        if (fz.cc) {
            return "Hiện thông tin";
        }
        return "Tắt thông tin";
    }

    public static void fE() {
        Vector<G> vector = new Vector<G>();
        fh fh2 = fi.b();
        if (fh2 != null || hH.aH()) {
            vector.addElement(fI.a("Tắt Auto", 20));
        } else {
            vector.addElement(fI.a("Menu Auto", 22));
            vector.addElement(new G("Auto Nhiệm vụ", new be(){
                @Override
                public void aT() {
                    hT.gm();
                }
            }));
            vector.addElement(new G("Auto Sự kiện", new gl()));
            vector.addElement(new G("Auto Nhiệm vụ cặp đôi", new be(){
                @Override
                public void aT() {
                    fZ.eQ();
                }
            }));
            if (fr.bX) {
                vector.addElement(fI.a("Thu mẫu captcha", 42));
            }
        }
        vector.addElement(fI.a("Cài đặt up thuê", 23));
        vector.addElement(fI.a(fI.m(), 24));
        if (dk.dR == 13) {
            vector.addElement(fI.a("Bán hết cá", 25));
        }
        if (fh2 == null) {
            vector.addElement(fI.a("Chuyển map", 26));
        }
        vector.addElement(fI.a("Bỏ vật phẩm", 27));
        vector.addElement(fI.a("Giữ kết nối (" + (fB.cj ? "ON" : "OFF") + ")", 28));
        vector.addElement(fI.a("Danh sách NPC", 29));
        vector.addElement(new G("Lệnh chat", new be(){
            @Override
            public void aT() {
                fp.eY();
            }
        }));
        vector.addElement(fI.a("Kiểu gõ TV", 4));
        if (dk.dR != 25 && dp.aj != null && dp.aj.size() > 0) {
            for (int i2 = 0; i2 < dp.aj.size(); ++i2) {
                vector.addElement(new G(((er)dp.aj.elementAt((int)i2)).O, 2, i2));
            }
        }
        vector.addElement(fI.a("Đăng xuất", 30));
        if (fh2 == null) {
            vector.addElement(new G(et.ay, 2, dp.a()));
        }
        dr.a().a(vector, 0);
    }

    public static void m(Vector vector) {
        if (fi.b() != null) {
            vector.addElement(fI.a("Tắt Auto", 20));
        } else {
            vector.addElement(fI.a("Menu Auto", 22));
        }
        vector.addElement(fI.a("Cài đặt up thuê", 23));
        vector.addElement(fI.a(fI.m(), 24));
        vector.addElement(fI.a("Kiểu gõ TV", 4));
    }

    static void fG() {
        Vector<G> vector = new Vector<G>();
        int n2 = fO.s();
        for (int i2 = 0; i2 < n2; ++i2) {
            vector.addElement(new G(fO.g(i2), new a(fO.p(i2))));
        }
        if (n2 > 0) {
            vector.addElement(fI.a("Xóa hết danh sách", 40));
        }
        vector.addElement(fI.a((fO.co ? "Tắt" : "Bật") + " thu thập NPC", 39));
        dr.a().a(vector, 2);
    }

    @Override
    public final void d(int n2) {
        try {
            this.aX(n2);
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    static void fF() {
        Vector<G> vector = new Vector<G>();
        for (int i2 = 0; i2 < fE.D.length; ++i2) {
            vector.addElement(new G("ID " + fE.D[i2] + ": " + fE.Q[i2], new fE(fE.D[i2])));
        }
        dr.a().a(vector, 2);
    }

    private void aX(int n2) {
        switch (n2) {
            case 1: {
                this.fH();
                return;
            }
            case 2: {
                fI.fC();
                return;
            }
            case 3: {
                fQ.fL();
                return;
            }
            case 4: {
                fI.fD();
                return;
            }
            case 5: {
                fM.a("Mở file game này bằng WinRAR, kéo thả file acc.txt vào. Sau đó quay lại đây bấm nút bên dưới!", fI.a("Nhập dữ liệu", 6), fd.ah);
                return;
            }
            case 6: {
                ff.dl();
                String string = fu.d("/acc.txt");
                if (string != null && string.trim().length() != 0) {
                    ff.e(string);
                    fL.K("Nhập dữ liệu thành công! Cảnh báo: hãy thoát game và mở file game này bằng WinRAR xóa file acc.txt đi để tránh lộ TK");
                    return;
                }
                fL.K("Nhập dữ liệu thất bại! File acc.txt trống rỗng.");
                return;
            }
            case 7: {
                new ft(false).fb();
                return;
            }
            case 8: {
                new ft(true).fb();
                return;
            }
            case 9: {
                if (ff.s() > 0) {
                    fM.a("Cảnh báo! Thao tác này sẽ Xóa Hết danh sách tài khoản đã lưu và dữ liệu up thuê của những acc này bao gồm ngày up, xu up được,... Dữ liệu đã xóa sẽ không thể khôi phục. Bạn có chắc muốn xóa không?", fI.a("Đồng ý", 10), new G("Không", -1));
                    return;
                }
                fL.K("Hiện chưa có tài khoản nào được lưu");
                return;
            }
            case 10: {
                fd.eu();
                ff.dl();
                ff.ez();
                fL.K("Đã xóa hết danh sách tài khoản!");
                return;
            }
            case 11: {
                fM.a("Cảnh báo! Thao tác này sẽ xóa dữ liệu up thuê của những acc Không Nằm Trong danh sách tài khoản đã lưu bao gồm ngày up, xu up được,... Dữ liệu đã xóa sẽ không thể khôi phục. Bạn có chắc muốn xóa không?", fI.a("Đồng ý", 12), new G("Không", -1));
                return;
            }
            case 12: {
                fd.eu();
                ff.dl();
                int n3 = ff.t();
                fL.K("Đã xóa dữ liệu up thuê của " + n3 + " acc không nằm trong danh sách tài khoản đã lưu!");
                return;
            }
            case 14: 
            case 15: 
            case 16: {
                fT.bk(n2 - 14);
                return;
            }
            case 20: {
                hH.iV();
                hu.iV();
                hy.iV();
                fi.eL();
                gd.fS();
                fV.fS();
                fL.J("Tắt auto");
                return;
            }
            case 21: {
                fj.eR();
                return;
            }
            case 22: {
                fj.eQ();
                return;
            }
            case 23: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(fI.a("Cài xu cần up", 31));
                vector.addElement(fI.a("Cài số ngày up", 32));
                vector.addElement(fI.a("Reset dữ liệu", 33));
                dr.a().a(vector, 0);
                return;
            }
            case 24: {
                fz.cc = !fz.cc ? true : false;
                return;
            }
            case 25: {
                fv.a.fl();
                return;
            }
            case 26: {
                fI.fF();
                return;
            }
            case 27: {
                Vector<G> vector = new Vector<G>();
                vector.addElement(new G("Bỏ hết mồi câu", new fs(1)));
                vector.addElement(new G("Bỏ hết KCX", new fs(3)));
                vector.addElement(new G("Bỏ hết NHB", new fs(4)));
                dr.a().a(vector, 0);
                return;
            }
            case 28: {
                fB.cj = !fB.cj ? true : false;
                return;
            }
            case 29: {
                fI.fG();
                return;
            }
            case 30: {
                fJ.eA();
                return;
            }
            case 31: {
                fd.var_dd_a.a("Cài số xu cần up cho id (" + fI.n() + "):", new b(true), 1);
                if (fS.iQ <= 0) break;
                fd.var_dd_a.m(String.valueOf(fS.iQ));
                return;
            }
            case 32: {
                fd.var_dd_a.a("Cài số ngày cần up cho id (" + fI.n() + "):", new b(false), 1);
                if (fS.iP <= 0) break;
                fd.var_dd_a.m(String.valueOf(fS.iP));
                return;
            }
            case 33: {
                fM.a("Bạn có chắc muốn reset cài đặt cho id (" + fI.n() + ") không?", fI.a("OK", 34), new G("Không", -1));
                return;
            }
            case 34: {
                fS.bd(GameMidlet.l.var_int_arr_b[0]);
                return;
            }
            case 38: {
                fv.a.fh();
                return;
            }
            case 39: {
                fO.co = !fO.co ? true : false;
                return;
            }
            case 40: {
                fO.dR();
                return;
            }
            case 41: {
                fn.eX();
                return;
            }
            case 42: {
                fi.void_a(new fm());
            }
        }
    }

    static G a(String string, int n2) {
        return new G(string, n2, fI.a());
    }

    public static void n(Vector vector) {
        if (fi.b() != null) {
            vector.addElement(fI.a("Tắt Auto", 20));
        } else {
            vector.addElement(new G("Auto xếp KC", new fj.a(3)));
        }
        vector.addElement(new G("Auto Farm", new fj.a(5)));
        vector.addElement(new G("Auto bán đá", new fj.a(15)));
        vector.addElement(fI.a("Bỏ vật phẩm", 27));
        vector.addElement(fI.a("Rương đồ", 38));
        vector.addElement(fI.a(fI.m(), 24));
    }

    private void fH() {
        dl dl2 = dl.a();
        String string = dl2.c.g();
        String string2 = dl2.d.g();
        ff.dl();
        switch (ff.int_a(string, string2)) {
            case 0: {
                fL.K("Bạn chưa nhập tài khoản hoặc mật khẩu!");
                return;
            }
            case 1: {
                fL.K("Thêm tài khoản (" + string + ") thành công!");
                return;
            }
            case 2: {
                fL.K("Tài khoản (" + ff.b(ff.d(string)) + ") đã tồn tại!");
                return;
            }
        }
        fL.K("Sửa tài khoản (" + string + ") thành công!");
    }

    static void fD() {
        int n2 = fT.G();
        Vector<G> vector = new Vector<G>();
        vector.addElement(fI.a("Telex" + (n2 == 1 ? " (ON)" : ""), 15));
        vector.addElement(fI.a("VNI" + (n2 == 2 ? " (ON)" : ""), 16));
        vector.addElement(fI.a("Mặc định" + (n2 == 0 ? " (ON)" : ""), 14));
        dr.a().a(vector, 2);
    }

    static final class a
    implements be {
        private final int iM;
        a(int n2) {
            this.iM = n2;
        }

        @Override
        public final void aT() {
            fv.a.aU(this.iM);
        }
    }

    static final class b
    implements be {
        private final boolean cn;
        b(boolean bl2) {
            this.cn = bl2;
        }

        @Override
        public final void aT() {
            String string = fd.var_dd_a.java_lang_String_b();
            fd.var_av_a = null;
            try {
                int n2 = Integer.parseInt(string.trim());
                if (this.cn) {
                    fS.bb(n2);
                    return;
                }
                fS.bc(n2);
                return;
            }
            catch (NumberFormatException numberFormatException) {
                return;
            }
        }
    }
}

