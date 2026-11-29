package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hJ
extends fh {
    public static boolean eK;
    private int mK;
    private final String gm;
    private long bz;
    private long bu;
    public static hz.a b;
    public static String fR;
    private static int mI;
    private int lv;
    public static int mG;
    private static int mJ;
    public static hJ.a var_fk$7_a;
    private int[] L;
    public static boolean eL;
    public static boolean eM;
    private boolean eP;
    public static int mo;
    public static int mH;
    private final String[] ao = new String[3];
    private String[] ap;
    public static boolean eN;
    private boolean cr;
    public static String gl;
    public static hJ.a var_fk$5_a;
    private boolean eO;
    private int lD;
    private boolean eQ;
    public static int mF;
    private int jW;

    public hJ() {
        this.lv = -1;
        if (fR.length() > 0) {
            this.ap = fy.b(fR);
        }
        this.L = hJ.c();
        this.gm = "avatar";
        this.ao[0] = "Chúc mừng bạn đã nhận được";
        this.ao[1] = "";
        this.ao[2] = "Số lượng";
        this.h();
    }

    static {
        fR = "santa,ba.chua.tuyet";
        mo = 0;
        mF = 9;
        eK = true;
        gl = "1,2,3,5,6,7,8,9,11,23";
        mG = 1;
        eL = true;
        mI = -1;
        mJ = -1;
        hJ.dl();
    }

    private void jm() {
        if (eM && b != null) {
            fi.b(b.c());
        }
    }

    static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("_NPCSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                fR = dataInputStream.readUTF();
                mo = dataInputStream.readInt();
                mF = dataInputStream.readInt();
                eK = dataInputStream.readBoolean();
                gl = dataInputStream.readUTF();
                mG = dataInputStream.readByte();
                eL = dataInputStream.readBoolean();
                eM = dataInputStream.readBoolean();
                mH = dataInputStream.readByte();
                eN = dataInputStream.readBoolean();
                return;
            }
            catch (Exception exception) {}
        }
    }

    static int[] c() {
        if (mG == 0) {
            int[] nArray = new int[14];
            nArray[0] = 0;
            nArray[1] = 1;
            nArray[2] = 2;
            nArray[3] = 3;
            nArray[4] = 4;
            nArray[5] = 5;
            nArray[6] = 6;
            nArray[7] = 7;
            nArray[8] = 8;
            nArray[9] = 9;
            nArray[10] = 11;
            nArray[11] = 13;
            nArray[12] = 17;
            nArray[13] = 23;
            return nArray;
        }
        if (mG == 1 && gl.length() > 0) {
            return fy.a(gl);
        }
        int[] nArray = new int[1];
        nArray[0] = fv.a.w();
        return nArray;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Khu hiện tại: " + fv.a.B(), n2);
        if (mI != -1 && mJ != -1) {
            fz.a(graphics, "Số lượng: " + mI + "/" + mJ, n2 + 14);
        }
    }

    private void a(fv fv2, n n2) {
        if (this.mK <= -3) {
            this.mK = 1;
        }
        if (this.mK <= 0) {
            int n3 = fv2.g("tự động đánh");
            if (n3 != -1) {
                this.mK -= 1;
                fv2.Z(n3, -1);
                fH.e.e(5000L);
                return;
            }
            this.mK = 1;
        }
        fv2.aU(n2.ag);
        fH.f.e(2000L);
    }

    private void h() {
        this.lD = mo;
        this.jW = 0;
        this.bu = 0L;
        this.lv = this.L.length > 0 ? this.L[0] : -1;
        this.eO = false;
        this.cr = false;
        this.eP = false;
        this.bz = 0L;
        this.eQ = false;
        this.mK = 0;
        mI = -1;
        mJ = -1;
    }

    @Override
    public void eE() {
        super.eE();
        this.eO = false;
        this.bz = 0L;
        this.eQ = false;
        this.mK = 0;
    }

    public static void aD() {
        fi.void_a(new hJ());
    }

    private void x(fv fv2) {
        int n2 = fH.g.H();
        fH.E = null;
        fH.cm = true;
        fv fv3 = fv2;
        fv3.aV(fv3.C());
        if (fH.g.b(n2, 15000L)) {
            int n3 = fH.F();
            if (n3 > 0 && (mo > n3 || mF > n3)) {
                if (mo > n3) {
                    mo = n3;
                }
                if (mF > n3) {
                    mF = n3;
                }
            }
            fH.E = null;
            this.eO = true;
        }
        fH.cm = false;
    }

    private boolean v(String string) {
        if (string.startsWith("Khu vực đã đầy")) {
            fH.a.fR();
            fv.a.eu();
            if (eK && mo != mF) {
                fL.j(150, "Khu " + this.lD + " đã đầy.");
                this.jl();
            }
            return true;
        }
        if (!string.startsWith("Đi chầm chậm thôi chứ bạn") && !string.startsWith("Bạn đã ở khu vực này")) {
            if (!fQ.bT && !fQ.cq && !fJ.L() && string.startsWith("Thành phố tạm dừng để bảo trì")) {
                fJ.eA();
                fQ.d(900000L);
                return true;
            }
            return false;
        }
        fH.a.fR();
        return true;
    }

    private void jj() {
        fv fv2 = fv.a;
        int n2 = fv2.z();
        int n3 = fv2.A();
        fv2.Y(n2, n3);
        fv2.c(n2, n3, 2, 0);
    }

    @Override
    protected synchronized void eB() {
        fv fv2 = fv.a;
        if (this.cr) {
            hJ.a var2_2 = mH == 1 ? var_fk$7_a : (mH == 2 ? var_fk$5_a : null);
            if (var2_2 != null) {
                fi.b(var2_2.c());
            } else {
                fi.eL();
                fL.K("Đã nhận đủ số quà!");
            }
            this.h();
            return;
        }
        if (this.ap == null) {
            fi.eL();
            fL.K("Chưa cài đặt danh sách nhân vật");
            return;
        }
        if (!fv2.L()) {
            if (this.lv < 0) {
                if (this.L.length < 2) {
                    fL.K("Chưa cài đặt danh sách map!");
                    fi.eL();
                    return;
                }
                this.jk();
                return;
            }
            if (fv2.H()) {
                fv2.fj();
                return;
            }
            if (fv2.F()) {
                long l2 = System.currentTimeMillis() - this.F;
                if (l2 < 2000L) {
                    fU.f(2000L - l2);
                }
                fv2.aS(5);
                fv2.T(9);
                if (fE.b(15000L)) {
                    fU.f(3000L);
                }
                return;
            }
            if (eL && !this.eP) {
                if (fv2.w() != 0) {
                    if (fE.u(0)) {
                        fU.f(1000L);
                    }
                    return;
                }
                this.eP = true;
                fv2.e(this.gm);
                fU.f(2000L);
            }
            if (fv2.w() != this.lv) {
                this.h(fv2);
                return;
            }
            this.y(fv2);
        }
    }

    private void jl() {
        if (this.lD == mF) {
            this.lD = mo;
            this.jk();
            return;
        }
        if (this.lD < mF) {
            this.lD += 1;
            return;
        }
        this.lD -= 1;
    }

    @Override
    protected boolean boolean_b(String string) {
        String string2;
        if ((string2 = string.toLowerCase().trim()).startsWith("bạn đã bật") || string2.startsWith("bạn đã tắt")) {
            if (string2.indexOf("tự động tấn công") == -1) {
                return false;
            }
            this.mK = string2.startsWith("bạn đã bật") ? 1 : 0;
            fH.e.fR();
            return true;
        }
        if (string2.equals("hihi các bạn lại gần đây nhận quà nè")) {
            return true;
        }
        if (!string2.startsWith("ném từ từ") && !string2.startsWith("bạn đánh nhanh quá")) {
            if (string2.startsWith("bạn cần") && string2.indexOf("để tấn công") != -1) {
                this.cr = true;
                this.jm();
                return false;
            }
            if (string2.startsWith("bạn đã tấn công") && string2.endsWith("vào ngày mai nhé")) {
                mJ = mI;
                this.cr = true;
                this.jm();
                return false;
            }
            if (this.t(string2)) {
                return this.u(string2);
            }
            return this.v(string);
        }
        this.eQ = false;
        fH.f.fR();
        return true;
    }

    boolean q(String string) {
        if (string != null && this.ap != null) {
            String string2 = string.toLowerCase();
            for (int i2 = 0; i2 < this.ap.length; ++i2) {
                String string3 = this.ap[i2].toLowerCase().trim();
                if (string3.length() == 0 || !string3.equals(string2)) continue;
                return true;
            }
            return false;
        }
        return false;
    }

    static void m(String string, String string2) {
        String[] stringArray;
        int n2;
        if ((n2 = string2.length() == 1 ? string.lastIndexOf(string2.charAt(0)) : string.indexOf(string2)) != -1 && (stringArray = hJ.d(string.substring(n2 + string2.length()))).length >= 2) {
            String string3 = fy.f(stringArray[0].trim());
            int n3 = stringArray[1].indexOf(41);
            String string4 = fy.f((n3 != -1 ? stringArray[1].substring(0, n3) : stringArray[1]).trim());
            try {
                mI = Integer.parseInt(string3);
                mJ = Integer.parseInt(string4);
                return;
            }
            catch (NumberFormatException numberFormatException) {
                mI = -1;
                mJ = -1;
            }
        }
    }

    boolean t(String string) {
        boolean bl2;
        String string2 = string.startsWith("chúc mừng ") ? string.substring(10).trim() : string;
        String string3 = this.ao[0].toLowerCase();
        if (string3.startsWith("chúc mừng ")) {
            string3 = string3.substring(10).trim();
        }
        boolean bl3 = bl2 = string2.startsWith(string3) || string2.startsWith("bạn nhận được") ? true : false;
        if (this.ao[1] != null && this.ao[1].length() > 0) {
            if (bl2 && string2.indexOf(this.ao[1].toLowerCase()) != -1) {
                return true;
            }
            return false;
        }
        return bl2;
    }

    private void y(fv fv2) {
        int n2;
        if (!this.eO && fv2.C() == this.lv) {
            this.x(fv2);
        }
        n n3 = null;
        Vector vector = fv2.d();
        for (n2 = 0; n2 < vector.size(); ++n2) {
            n n4 = (n)vector.elementAt(n2);
            if (n4 == null || !this.q(n4.var_java_lang_String_a)) continue;
            n3 = n4;
            if (this.aI() && this.bz <= 0L) {
                this.bz = System.currentTimeMillis();
                this.eQ = true;
            }
            if (System.currentTimeMillis() - this.bu <= 6000L) break;
            this.bu = System.currentTimeMillis();
            this.jj();
            fL.J("Đã tìm thấy IG: " + n4.var_java_lang_String_a);
            break;
        }
        if (n3 != null) {
            if (eN) {
                this.a(fv2, n3);
                return;
            }
        } else {
            if (this.eQ && this.aI() && this.bz > 0L && System.currentTimeMillis() - this.bz > 45000L) {
                this.jm();
                this.cr = true;
                return;
            }
            this.eQ = false;
            this.bz = 0L;
            if (System.currentTimeMillis() - this.bu > 30000L) {
                this.bu = System.currentTimeMillis();
                this.jj();
                fU.f(1000L);
            }
            if (!fv2.K()) {
                if (this.lD != fv2.B()) {
                    fL.j(150, "Khu " + this.lD);
                    n2 = fv2.B();
                    fv fv3 = fv2;
                    fv3.W(fv3.w(), this.lD);
                    if (hJ.a(fv2, n2, 15000L)) {
                        fU.f(3000L);
                    }
                    return;
                }
                if (mo != mF) {
                    this.jl();
                }
            }
        }
    }

    private boolean u(String string) {
        this.eQ = false;
        fH.f.fR();
        if (this.ao[2].equals("none")) {
            return false;
        }
        hJ.m(string, this.ao[2].toLowerCase());
        if (mI != -1 && mJ != -1 && mI >= mJ) {
            this.jm();
            this.cr = true;
        }
        return eN;
    }

    private static boolean a(fv fv2, int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (fv2.B() == n2) {
            if (System.currentTimeMillis() >= l3) {
                return false;
            }
            fU.f(100L);
        }
        return true;
    }

    private static String[] d(String string) {
        String[] stringArray;
        int n2;
        if ((n2 = (stringArray = ff.java_lang_String_arr_a(string, "/")).length) > 0 && stringArray[n2 - 1].length() == 0) {
            --n2;
        }
        String[] stringArray2 = new String[n2];
        System.arraycopy(stringArray, 0, stringArray2, 0, n2);
        return stringArray2;
    }

    private boolean aI() {
        if (eM || mH != 0) {
            return true;
        }
        return false;
    }

    private void h(fv fv2) {
        int n2;
        if (!fE.boolean_n(n2 = fv2.w())) {
            fv2.T(8);
            if (fE.c(15000L)) {
                fU.f(2000L);
                return;
            }
        } else {
            int[] nArray = fE.a(this.lv);
            if (nArray != null) {
                fv2.V(nArray[0], nArray[1]);
            }
            fv2.W(this.lv, -1);
            if (fE.a(n2, 15000L)) {
                fU.f(3000L);
            }
        }
    }

    private void jk() {
        if (this.L.length > 1) {
            this.jW += 1;
            if (this.jW >= this.L.length) {
                this.jW = 0;
            }
            this.lv = this.L[this.jW];
            this.eO = false;
        }
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(fR);
            dataOutputStream.writeInt(mo);
            dataOutputStream.writeInt(mF);
            dataOutputStream.writeBoolean(eK);
            dataOutputStream.writeUTF(gl);
            dataOutputStream.writeByte(mG);
            dataOutputStream.writeBoolean(eL);
            dataOutputStream.writeBoolean(eM);
            dataOutputStream.writeByte(mH);
            dataOutputStream.writeBoolean(eN);
            fK.b("_NPCSettings", byteArrayOutputStream.toByteArray());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    @Override
    public String toString() {
        return "Auto Tìm IG";
    }

    public static interface a {
        public fh c();
    }
}

