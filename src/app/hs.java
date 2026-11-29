package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hs
extends fh {
    private long bp;
    private static hs a;
    public static final fU C;
    private int me;
    private int gS;
    static {
        C = new fU();
    }

    @Override
    public String toString() {
        return "Auto cho ăn xin";
    }

    @Override
    protected void eB() {
        fv fv2 = fv.a;
        if (this.gS > 0 && this.me >= this.gS) {
            fi.eL();
            fU.f(1500L);
            fL.K("Đã cho ăn xin: " + this.me + " / " + this.gS + " lần!");
            return;
        }
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        if (!fv2.L()) {
            if (hE.a.aj() < 100 && this.boolean_w()) {
                fr.B("ĂN XIN không đủ xu, trả quyền cho " + this.fh_a());
                fL.J("Không đủ xu cho ăn xin");
                fi.eJ();
                return;
            }
            if (hE.a.aj() < 100) {
                fi.eL();
                fU.f(1500L);
                fL.K("Không đủ xu!\nSố lẫn đã cho: " + this.me + " / " + (this.gS > 0 ? String.valueOf(this.gS) : "KGH") + " lần!");
                return;
            }
            if (fv2.w() == 23) {
                this.p(fv2);
                return;
            }
            long l2 = System.currentTimeMillis() - this.F;
            if (fv2.D() && l2 < 2000L) {
                fU.f(2000L - l2);
            }
            if (fE.t(23)) {
                fU.f(3500L);
                this.b(fv2);
            }
        }
    }

    public static void hS() {
        fd.var_dd_a.a("Nhập số lần (để trống: KGH)", new a(), 1);
    }

    private boolean b(fv fv2) {
        n n2;
        if ((n2 = hs.a(fv2)) == null) {
            return false;
        }
        fv2.Y(n2.H + 15, ((dE)n2).I);
        fv2.c(n2.H + 15, ((dE)n2).I, 2, 0);
        fU.f(1000L);
        return true;
    }

    public void aR(int n2) {
        this.gS = n2;
        this.me = 0;
        this.bp = 0L;
        fi.void_a(this);
    }

    private void p(fv fv2) {
        if (System.currentTimeMillis() > this.bp) {
            this.bp = System.currentTimeMillis() + 5000L;
            if (hs.a(fv2) != null) {
                int n2 = C.H();
                fv2.e("cho");
                if (C.b(n2, 5000L)) {
                    this.me += 1;
                    this.bp = System.currentTimeMillis() + 5000L;
                    this.eG();
                    return;
                }
                this.q(fv2);
            }
        }
    }

    public static synchronized hs hs_a() {
        if (a == null) {
            a = new hs();
        }
        return a;
    }

    private void q(fv fv2) {
        int n2;
        if ((n2 = fv2.B() + 1) > 9) {
            n2 = 0;
        }
        fv2.W(23, n2);
        if (hw.a(fv2, n2, 5000L)) {
            fU.f(3500L);
            if (this.b(fv2)) {
                this.eG();
            }
        }
    }

    static n a(fv fv2) {
        Vector vector = fv2.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof n)) continue;
            n n2 = (n)e2;
            if (n2.var_java_lang_String_a == null || !n2.var_java_lang_String_a.toLowerCase().equals("an.xin")) continue;
            return n2;
        }
        return null;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, this.B(), n2);
        fz.a(graphics, "Khu hiện tại: " + fv.a.B(), n2 + 14);
    }

    public String B() {
        return "Số lần cho: " + this.me + " / " + (this.gS > 0 ? String.valueOf(this.gS) : "KGH");
    }

    static final class a
    implements be {
        a() {
        }

        static {
        }

        @Override
        public void aT() {
            String string = fd.var_dd_a.java_lang_String_b().trim();
            fd.var_av_a = null;
            int n2 = 0;
            if (string.length() > 0) {
                try {
                    n2 = Integer.parseInt(string);
                }
                catch (NumberFormatException numberFormatException) {
                    n2 = -1;
                }
            }
            if (n2 >= 0) {
                hs.hs_a().aR(n2);
                return;
            }
            Vector<G> vector = new Vector<G>();
            vector.addElement(new G("OK", new b()));
            fd.a("Nhập số lần cho hoặc để trống để cho không giới hạn!", vector);
        }

    }

    static final class b
    implements be {
        b() {
        }

        @Override
        public void aT() {
            hs.hS();
        }
    }
}

