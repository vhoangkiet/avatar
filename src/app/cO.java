package app;
/*
 * Decompiled with CFR 0.152.
 */
final class cO
implements be {
    cO(dx dx2) {
    }

    static {
    }

    @Override
    public final void aT() {
        eu[] euArray = new eu[4];
        for (int i2 = 0; i2 < 4; ++i2) {
            euArray[i2] = new eu();
        }
        euArray[0].aQ(0);
        euArray[1].aQ(2);
        euArray[2].aQ(2);
        euArray[3].aQ(0);
        String[][] stringArray = new String[4][];
        String[] stringArray2 = new String[2];
        stringArray2[0] = "Tên:";
        stringArray2[1] = "";
        stringArray[0] = stringArray2;
        String[] stringArray3 = new String[2];
        stringArray3[0] = "Mật khẩu:";
        stringArray3[1] = "";
        stringArray[1] = stringArray3;
        String[] stringArray4 = new String[2];
        stringArray4[0] = "Nhập lại";
        stringArray4[1] = "mật khẩu:";
        stringArray[2] = stringArray4;
        String[] stringArray5 = new String[2];
        stringArray5[0] = "Số di động";
        stringArray5[1] = "hoặc email:";
        stringArray[3] = stringArray5;
        String[][] stringArray6 = stringArray;
        de.a().a(euArray, "Đăng Ký", stringArray6, new G(et.dr, new cg(this, euArray)));
        fd.var_aF_a = de.a();
    }

}

