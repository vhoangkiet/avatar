package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class gA
extends fh {
    private int kV;
    private String gc = "";
    private int jR = -1;
    private long aG;
    private boolean dk;
    private static a var_gA$1_a;
    private static gA var_gA_a;
    private static long aE;
    private long M;
    private static long aF;
    static {
        aE = 3000L;
        aF = 1000L;
        var_gA$1_a = new a(){
            @Override
            public fh c() {
                return gr.b();
            }
        };
    }

    @Override
    public void eE() {
        super.eE();
        this.M = System.currentTimeMillis();
        this.dk = false;
        this.aG = 0L;
        this.ab("vào game " + fg.a.i() + ", " + aE / 1000L + " s sau chăm farm");
    }

    int[] e() {
        String string;
        String[] stringArray;
        int n2;
        if ((n2 = fg.a(stringArray = fg.b(), string = fg.a.i(), this.jR)) < 0) {
            gA.B("dừng vì không tìm được tài khoản kế sau \"" + string + "\" trong " + stringArray.length + " tài khoản");
            fL.K("Cần ít nhất 2 tài khoản để chuyển");
            var_gA_a = null;
            fi.eL();
            return null;
        }
        this.jR = n2;
        int[] nArray = new int[2];
        nArray[0] = n2;
        nArray[1] = stringArray.length;
        return nArray;
    }

    public static gA gA_a() {
        gA gA2;
        ff.dl();
        int n2 = ff.s();
        if (n2 < 2) {
            gA.B("không bật vì danh sách tài khoản chỉ có ".concat(String.valueOf(n2)));
            fL.K("Chưa tải đủ danh sách tài khoản");
            return null;
        }
        var_gA_a = gA2 = new gA();
        gA.B("bật, " + n2 + " tài khoản, đang ở " + fg.a.i());
        fi.void_a(gA2);
        return gA2;
    }

    boolean m(String string) {
        int[] nArray;
        if ((nArray = this.e()) == null) {
            return false;
        }
        String string2 = ff.b(nArray[0]);
        String string3 = fg.a.i();
        this.kV += 1;
        this.gc = "";
        gA.B("chuyển " + string3 + " sang " + string2 + " (" + (nArray[0] + 1) + "/" + nArray[1] + ") vì " + string + ", đăng nhập sau 11 s");
        fg.a.eA();
        fg.a.i(string2, ff.c(nArray[0]));
        fg.a.a(9000L);
        return true;
    }

    static void B(String string) {
        fr.B("[CHUYENACC] ".concat(String.valueOf(string)));
    }

    public static gA b() {
        gA gA2;
        if ((gA2 = var_gA_a) != null && fi.boolean_a(gA2)) {
            return gA2;
        }
        return null;
    }

    @Override
    protected void eB() {
        long l2 = System.currentTimeMillis();
        if (!this.dk) {
            if (l2 - this.M >= aE) {
                this.dk = true;
                this.ab("đẩy Auto Farm cho " + fg.a.i());
                fi.b(var_gA$1_a.c());
                return;
            }
        } else {
            if (this.aG == 0L) {
                this.aG = l2;
                this.ab("chăm xong " + fg.a.i());
                fL.J("Chăm xong!");
            }
            if (l2 - this.aG >= aF) {
                this.m("chăm xong");
            }
        }
    }

    @Override
    public String toString() {
        return "Nông trại chuyển acc";
    }

    public static boolean n(String string) {
        gA gA2;
        if ((gA2 = gA.b()) != null && string != null && (fQ.bT || fQ.cq) && string.toLowerCase().indexOf("mật khẩu không chính xác") >= 0) {
            String string2 = fg.a.i();
            int[] nArray = gA2.e();
            if (nArray != null) {
                String string3 = ff.b(nArray[0]);
                gA2.kV += 1;
                gA.B("sai mật khẩu " + string2 + ", thử " + string3 + " (" + (nArray[0] + 1) + "/" + nArray[1] + ")");
                fg.a.i(string3, ff.c(nArray[0]));
                fg.a.b(0L);
            }
            return true;
        }
        return false;
    }

    void ab(String string) {
        if (!string.equals(this.gc)) {
            this.gc = string;
            gA.B(string);
        }
    }

    public static int int_a(Graphics graphics, int n2) {
        gA gA2;
        if ((gA2 = gA.b()) != null) {
            int n3 = ff.s();
            int n4 = ff.d(fg.a.i());
            fz.a(graphics, "Chuyển acc: TK " + (n4 + 1) + "/" + n3 + " - đã chuyển " + gA2.kV + " lần", n2);
            n2 += 14;
        }
        return n2;
    }

    public static interface a {
        public fh c();
    }
}

