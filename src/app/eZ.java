package app;
/*
 * Decompiled with CFR 0.152.
 */
final class eZ
implements Runnable {
    private dG a;
    eZ(dG dG2) {
        this.a = dG2;
    }

    static {
    }

    @Override
    public final void run() {
        try {
            Thread.sleep(20000L);
        }
        catch (InterruptedException interruptedException) {
            System.out.println("ERROR 1111111111");
        }
        if (this.a.c.br) {
            fr.E("qu\u00e1 20 gi\u00e2y ch\u01b0a m\u1edf xong socket (m\u00e1y \u0111ang ch\u1edd tr\u1ea3 l\u1eddi h\u1ed9p quy\u1ec1n ho\u1eb7c ch\u1ecdn \u0111i\u1ec3m truy c\u1eadp?)");
            try {
                en.javax_microedition_io_SocketConnection_a(this.a.c).close();
                ek.a(en.ek_a(this.a.c)).removeAllElements();
            }
            catch (Exception exception) {}
            en.bt = true;
            this.a.c.br = false;
            this.a.c.bq = false;
            this.a.c.var_cR_a.bH();
        }
    }
}

