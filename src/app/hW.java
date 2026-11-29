package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class hW
extends fh {
    private final Vector bw = new Vector();
    private final int nC;
    private long bv;
    private int aD;
    private final int nD;
    public hW(int n2, int n3) {
        this.nC = n2;
        this.nD = n3;
    }

    static {
    }

    @Override
    public void eE() {
        super.eE();
        this.bv = 0L;
        this.bw.removeAllElements();
    }

    @Override
    public void eB() {
        if (!(fv.a.L() || this.nD > 0 && this.aD >= this.nD || System.currentTimeMillis() < this.bv)) {
            i i2 = hU.a(this.nC == 0 ? this.bw : null);
            if (i2 == null) {
                if (!this.bw.isEmpty()) {
                    this.bw.removeAllElements();
                }
                this.bv = System.currentTimeMillis() + 3000L;
                return;
            }
            if (this.nC == 0) {
                this.bw.addElement(i2.var_java_lang_String_a);
                hO.a.bZ(i2.ag);
                this.bv = System.currentTimeMillis() + 2000L;
            } else {
                hO.a.u(i2.ag, 497, 1);
                this.bv = System.currentTimeMillis() + 1500L;
            }
            this.aD += 1;
            this.eG();
        }
    }

    @Override
    public String toString() {
        if (this.nC == 0) {
            return "Nhi\u1ec7m v\u1ee5: K\u1ebft b\u1ea1n";
        }
        return "Nhi\u1ec7m v\u1ee5: T\u1eb7ng qu\u00e0";
    }

    @Override
    public int int_u() {
        return this.aD;
    }

    @Override
    protected void void_a(Graphics graphics, int n2) {
        fz.a(graphics, "Ti\u1ebfn \u0111\u1ed9: " + this.aD + "/" + this.nD, n2);
    }
}

