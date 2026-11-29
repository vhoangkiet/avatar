package app;
/*
 * Decompiled with CFR 0.152.
 */
final class cd
implements be {
    cd(dp dp2) {
    }

    static {
    }

    @Override
    public final void aT() {
        int n2 = dx.a().aS;
        if (fd.k(8)) {
            if (n2 == 0) {
                n2 = 5;
            } else if (n2 == 1) {
                n2 = 4;
            } else if (n2 == 3) {
                n2 = 6;
            } else if (n2 == 2) {
                n2 = 7;
            } else if (n2 == 4) {
                n2 = 7;
            }
            dx.a().aM = true;
        } else if (fd.k(2)) {
            if (n2 == 4) {
                n2 = 1;
            } else if (n2 == 5) {
                n2 = 0;
            } else if (n2 == 6) {
                n2 = 3;
            } else if (n2 == 7) {
                n2 = 4;
            } else if (n2 == 3) {
                n2 = 0;
            }
            dx.a().aM = true;
        } else if (fd.k(6)) {
            if (n2 == 0) {
                n2 = 3;
            } else if (n2 == 1) {
                n2 = 2;
            } else if (n2 == 3) {
                n2 = 4;
            } else if (n2 == 4) {
                n2 = 2;
            } else if (n2 == 6) {
                n2 = 7;
            } else if (n2 == 5) {
                n2 = 3;
            }
            dx.a().aM = true;
        } else if (fd.k(4)) {
            if (n2 == 1) {
                n2 = 3;
            } else if (n2 == 2) {
                n2 = 1;
            } else if (n2 == 3) {
                n2 = 0;
            } else if (n2 == 6) {
                n2 = 5;
            } else if (n2 == 7) {
                n2 = 6;
            } else if (n2 == 4) {
                n2 = 3;
            }
            dx.a().aM = true;
        }
        if (dx.a().aM) {
            dx.a().aS = n2;
        }
    }

}

