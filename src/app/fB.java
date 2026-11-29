package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public final class fB {
    private static long J;
    public static boolean cj;
    private static long K;
    private static final Random b;
    static {
        b = new Random();
    }

    public static boolean O() {
        fh fh2 = fi.b();
        if (cj && (fh2 == null || fh2.s())) {
            return true;
        }
        return false;
    }

    public static void fy() {
        if (fB.O()) {
            J = System.currentTimeMillis();
        }
    }

    public static void c(long l2) {
        if (fB.O() && l2 - J > K) {
            K = (1 + b.nextInt(45)) * 1000 + 15000;
            fv fv2 = fv.a;
            int n2 = fv2.z();
            int n3 = fv2.A();
            fv2.Y(n2, n3);
            fv2.c(n2, n3, 2, 0);
        }
    }
}

