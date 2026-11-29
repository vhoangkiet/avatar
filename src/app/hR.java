package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class hR {
    public final String gw;
    public int mJ;
    private String gx;
    public int nd;
    private int jJ;
    public final String gv;

    public hR(String string, String string2, int n2, String string3, int n3, int n4) {
        this.gv = string == null ? "" : string;
        this.gw = string2 == null ? "" : string2;
        this.jJ = n2;
        this.gx = string3 == null ? "" : string3;
        this.nd = n3;
        this.mJ = n4;
    }

    static {
    }

    public int as() {
        int n2;
        if ((n2 = this.mJ - this.nd) > 0) {
            return n2;
        }
        return 0;
    }

    public String F() {
        return this.gv + ": " + this.nd + "/" + this.mJ + (this.gw.length() > 0 ? " " + this.gw : "");
    }

    public boolean aP() {
        if (this.nd >= this.mJ) {
            return true;
        }
        return false;
    }

    public String toString() {
        return this.gv + " " + this.jJ + " " + this.gw + " (" + (this.gx.length() > 0 ? this.gx : "-") + ") [" + this.nd + "/" + this.mJ + "]";
    }
}

