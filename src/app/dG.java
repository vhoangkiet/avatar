package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.SocketConnection
 */
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

final class dG
implements Runnable {
    private final String P;
    final en c;
    dG(en en2, String string) {
        this.c = en2;
        this.P = string;
    }

    static {
    }

    @Override
    public final void run() {
        en.bt = false;
        new Thread(new eZ(this)).start();
        this.c.br = true;
        this.c.bq = true;
        try {
            String string = this.P;
            fr.E("m\u1edf ".concat(String.valueOf(string)));
            en.a(this.c, (SocketConnection)Connector.open((String)string));
            en.a(this.c, en.javax_microedition_io_SocketConnection_a(this.c).openDataOutputStream());
            this.c.var_java_io_DataInputStream_b = en.javax_microedition_io_SocketConnection_a(this.c).openDataInputStream();
            new Thread(en.ek_a(this.c)).start();
            this.c.var_java_lang_Thread_b = new Thread(new dv(this.c));
            this.c.var_java_lang_Thread_b.start();
            this.c.y = System.currentTimeMillis();
            en.a(this.c, new du((byte)-27));
            this.c.br = false;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            fr.E("l\u1ed7i m\u1edf socket: ".concat(String.valueOf(exception2)));
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {}
            if (!en.bt && this.c.var_cR_a != null) {
                this.c.dO();
                this.c.var_cR_a.bH();
            }
            return;
        }
    }
}

