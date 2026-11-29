package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;

public final class gQ
extends fh {
    public static float b;
    private static long aM;
    public static float a;
    private static boolean dE;
    private static int jN;
    private static int lw;
    private static int lx;
    private static int jm;
    private static float c;
    public gQ() {
        gQ.h();
    }

    static {
        a = 10000.0f;
        b = 2.1f;
        jm = -1;
        gQ.dl();
    }

    private void h(fv fv2) {
        long l2;
        if (fv2.D() && (l2 = System.currentTimeMillis() - this.F) < 3000L) {
            fU.f(3000L - l2);
        }
        if (fE.a(5, 260, 120)) {
            aM = System.currentTimeMillis();
            fU.f(3000L);
            return;
        }
        fU.f(2000L);
    }

    private static i c(int n2) {
        Vector vector = fv.a.d();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            Object e2 = vector.elementAt(i2);
            if (!(e2 instanceof i) || ((n)e2).ag != n2) continue;
            return (i)e2;
        }
        return null;
    }

    static void h() {
        c = a;
        lw = 0;
        lx = 0;
        jN = 0;
        jm = -1;
        dE = false;
    }

    public static void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt((int)a);
            dataOutputStream.writeFloat(b);
            dataOutputStream.flush();
            fK.b("TXSettings", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    @Override
    protected void eB() {
        if (this.a(180000L)) {
            fJ.eA();
            fQ.d(16000L);
            return;
        }
        fv fv2 = fv.a;
        if (!fv2.L()) {
            if (fv2.H() && fv2.w() != 5) {
                fv2.fj();
                return;
            }
            if (!fv2.D() && fv2.w() == 5) {
                if (gS.a.aj() <= 50000) {
                    fi.eL();
                    fL.K("H\u1ebft xu r\u00f9i b\u1ea1n ey! Gi\u1eef l\u1ea1i ch\u00fat v\u1ed1n ch\u0103m farm :(");
                    return;
                }
                if (jm == -1) {
                    jm = fO.h("than.tai.xiu");
                }
                if (jN == 2) {
                    if (jm >= 2000000000 && lx > 0) {
                        float f2 = gS.a.aj() - 50000;
                        if (c > f2) {
                            c = f2;
                        }
                        if (c > 3.0E7f) {
                            c = 3.0E7f;
                        }
                        this.eG();
                        gS.a.a(20, lx, String.valueOf((int)Math.ceil(c)));
                    } else {
                        gQ.h();
                    }
                    jN = 1;
                }
                if (System.currentTimeMillis() - aM > 30000L) {
                    aM = System.currentTimeMillis();
                    fv2.Y(260, 120);
                    fv2.c(260, 120, 2, 0);
                    return;
                }
            } else {
                this.h(fv2);
            }
        }
    }

    public static void aD() {
        fi.void_a(new gQ());
        fL.J("B\u1eadt auto t\u00e0i x\u1ec9u");
    }

    static void dl() {
        byte[] byArray;
        if ((byArray = fK.c("TXSettings")) != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
                a = dataInputStream.readInt();
                b = dataInputStream.readFloat();
                dataInputStream.close();
                return;
            }
            catch (Exception exception) {
                fK.I("TXSettings");
            }
        }
    }

    @Override
    public String toString() {
        return "Auto t\u00e0i x\u1ec9u";
    }

    public static String a(float f2, float f3, int n2) {
        int n3;
        float f4 = f2;
        int n4 = n3 = (int)f2;
        if (n2 >= 2) {
            for (int i2 = 2; i2 <= n2; ++i2) {
                n3 = (int)Math.ceil(f4 *= f3);
                n4 += n3;
            }
        } else {
            n2 = 1;
        }
        return "- Xu kh\u1edfi \u0111i\u1ec3m:  " + fd.a((int)f2) + "\n- T\u1ef7 l\u1ec7 nh\u00e2n:   x" + f3 + "\n- L\u1ea7n \u0111\u1eb7t th\u1ee9 " + n2 + ":  " + fd.a(n3) + "\n- T\u1ed5ng xu c\u01b0\u1ee3c:  " + fd.a(n4) + "\n- N\u1ebfu \u0111\u01b0\u1ee3c \u0103n:  " + fd.a((int)((double)n3 + (double)n3 * 0.95));
    }

    @Override
    protected void h(int n2, String string) {
        i i2;
        if (jm == -1 && (i2 = gQ.c(n2)) != null && "than.tai.xiu".equals(i2.var_java_lang_String_a)) {
            jm = n2;
        }
        if (jN == 0) {
            if (string.startsWith("V\u00e1n \u0111ang di\u1ec5n ra")) {
                jN = 2;
                dE = false;
                return;
            }
            if (!dE) {
                jN = 1;
                return;
            }
        } else if (jN == 1 && string.startsWith("K\u1ebft qu\u1ea3")) {
            dE = true;
            int n3 = string.lastIndexOf(58) + 2;
            String string2 = n3 > 0 && n3 <= string.length() ? string.substring(n3) : "";
            if (string2.equalsIgnoreCase("X\u1ec9u")) {
                if (lx == 2) {
                    lw = 0;
                    c = a;
                } else if (lx == 1) {
                    lw += 1;
                }
                lx = 2;
            } else if (string2.equalsIgnoreCase("T\u00e0i")) {
                if (lx == 1) {
                    lw = 0;
                    c = a;
                } else if (lx == 2) {
                    lw += 1;
                }
                lx = 1;
            } else {
                lx = 0;
            }
            if (lw > 0) {
                c *= b;
            }
            jN = 0;
        }
    }
}

