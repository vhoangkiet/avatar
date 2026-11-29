package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

final class dv
implements Runnable {
    private en b;
    dv(en en2) {
        this.b = en2;
    }

    static {
    }

    @Override
    public final void run() {
        try {
            while (this.b.o()) {
                int n2;
                int n3;
                int n4;
                dv dv2 = this;
                byte by2 = this.b.var_java_io_DataInputStream_b.readByte();
                if (this.b.bs) {
                    by2 = en.a(this.b, by2);
                }
                if (this.b.bs) {
                    byte by3 = this.b.var_java_io_DataInputStream_b.readByte();
                    n4 = this.b.var_java_io_DataInputStream_b.readByte();
                    n3 = (en.a(this.b, by3) & 255) << 8 | en.a(this.b, (byte)n4) & 255;
                } else {
                    n3 = this.b.var_java_io_DataInputStream_b.readUnsignedShort();
                }
                byte[] byArray = new byte[n3];
                n4 = 0;
                int n5 = 0;
                while (n4 != -1 && n5 < n3) {
                    n4 = dv2.b.var_java_io_DataInputStream_b.read(byArray, n5, n3 - n5);
                    if (n4 <= 0) continue;
                    dv2.b.aC += (n5 += n4) + 5;
                    n2 = en.a().aC + en.a().gZ;
                    dv2.b.Y = n2 / 1024 + "." + n2 % 1024 / 102 + "Kb";
                }
                if (dv2.b.bs) {
                    for (n2 = 0; n2 < byArray.length; ++n2) {
                        byArray[n2] = en.a(dv2.b, byArray[n2]);
                    }
                }
                du du2 = new du(by2, byArray);
                try {
                    if (du2.bd == -27) {
                        this.f(du2);
                        continue;
                    }
                    this.b.var_cR_a.void_a(du2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        catch (Exception exception) {}
        if (this.b.bq) {
            if (this.b.var_cR_a != null) {
                if (System.currentTimeMillis() - this.b.y > 500L) {
                    this.b.var_cR_a.bI();
                } else {
                    this.b.var_cR_a.bH();
                }
            }
            if (en.javax_microedition_io_SocketConnection_a(this.b) != null) {
                en.void_a(this.b);
            }
        }
    }

    private void f(du du2) throws IOException {
        int n2;
        byte by2 = du2.java_io_DataInputStream_a().readByte();
        this.b.z = new byte[by2];
        for (n2 = 0; n2 < by2; ++n2) {
            this.b.z[n2] = du2.java_io_DataInputStream_a().readByte();
        }
        for (n2 = 0; n2 < this.b.z.length - 1; ++n2) {
            int n3 = n2 + 1;
            this.b.z[n3] = (byte)(this.b.z[n3] ^ this.b.z[n2]);
        }
        this.b.bs = true;
    }

}

