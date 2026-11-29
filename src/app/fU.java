package app;
/*
 * Decompiled with CFR 0.152.
 */
public final class fU {
    private int iZ;

    static {
    }

    public static void f(long l2) {
        if (l2 > 0L) {
            try {
                Thread.sleep(l2);
                return;
            }
            catch (InterruptedException interruptedException) {}
        }
    }

    public final boolean e(long l2) {
        fU fU2 = this;
        return fU2.b(fU2.H(), l2);
    }

    public final synchronized boolean b(int n2, long l2) {
        long l3 = System.currentTimeMillis() + l2;
        while (this.iZ == n2) {
            long l4 = l3 - System.currentTimeMillis();
            if (l4 <= 0L) {
                return false;
            }
            try {
                this.wait(l4);
            }
            catch (InterruptedException interruptedException) {
                if (this.iZ != n2) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final synchronized int H() {
        return this.iZ;
    }

    public final synchronized void fR() {
        this.iZ += 1;
        this.notifyAll();
    }
}

