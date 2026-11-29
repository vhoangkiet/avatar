package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

final class ek
implements Runnable {
    private en b;
    private final Vector aB;

    public ek(en en2) {
        this.b = en2;
        this.aB = new Vector();
    }

    static {
    }

    static Vector a(ek ek2) {
        return ek2.aB;
    }

    public final void g(du du2) {
        this.aB.addElement(du2);
    }

    @Override
    public final void run() {
        while (this.b.bq) {
            if (this.b.bs) {
                while (this.aB.size() > 0) {
                    du du2 = (du)this.aB.elementAt(0);
                    this.aB.removeElementAt(0);
                    en.a(this.b, du2);
                }
            }
            try {
                Thread.sleep(10L);
            }
            catch (InterruptedException interruptedException) {}
        }
    }

}

