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
            fr.E("quá 20 giây chưa mở xong socket (máy đang chờ trả lời hộp quyền hoặc chọn điểm truy cập?)");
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

