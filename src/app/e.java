package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class e
extends aA {
    private int l;
    private Vector var_java_util_Vector_a;
    private static int o;
    private static aT var_aT_a;
    public int m;
    private static int q;
    private static int p;
    private int n;
    private static aT b;
    private byte i = (byte)0;

    public e(int n2, int n3) {
        dZ dZ2;
        this.l = 0;
        this.var_java_util_Vector_a = new Vector();
        this.i = (byte)n2;
        this.l = n3 * 10;
        if (g.D == 1) {
            this.l = n3 * 5;
        }
        this.n = (int)(System.currentTimeMillis() / 1000L);
        switch (n2) {
            case 0: {
                this.l = fd.var_int_C * fd.aF / 1000 + 50;
                break;
            }
            case 1: {
                this.l = 30;
                if (var_aT_a == null) {
                    aL.i(et.bw);
                    var_aT_a = aT.a("cobay", 16 * g.D, 10 * g.D);
                    aL.h();
                }
            }
            default: {
                break;
            }
            case 3: {
                this.l = fd.var_int_C * fd.aF / 1000;
                aL.i(et.bw);
                aT.a("tuyet", 5 * g.D, 5 * g.D);
                aL.h();
                b = var_aT_a;
            }
        }
        for (n3 = 0; n3 < this.l; ++n3) {
            dZ2 = new dZ(0, (f.a().s - (fd.aF << 1) + v.g(fd.aF << 1)) * 10);
            new dZ(0, (f.a().s - (fd.aF << 1) + v.g(fd.aF << 1)) * 10).H = (-fd.var_int_C / 2 + v.g(dk.aB * dk.C + fd.var_int_C)) * 10;
            dZ2.aF = n2 != 3 && this.i != 2 ? v.g(4) : v.g(3);
            dZ2.gc = 16 + (v.g(3) << 2);
            dZ2.am = v.b(-1, 1);
            dZ2.gb = v.g(dZ2.gc);
            dZ2.bs = (byte)v.g(20);
            this.var_java_util_Vector_a.addElement(dZ2);
        }
        if (n2 == 2) {
            for (n3 = 0; n3 < this.var_java_util_Vector_a.size() - 1; ++n3) {
                dZ2 = (dZ)this.var_java_util_Vector_a.elementAt(n3);
                for (n2 = n3 + 1; n2 < this.var_java_util_Vector_a.size(); ++n2) {
                    dZ dZ3 = (dZ)this.var_java_util_Vector_a.elementAt(n2);
                    if (dZ2.aF <= dZ3.aF) continue;
                    this.var_java_util_Vector_a.setElementAt(dZ2, n2);
                    this.var_java_util_Vector_a.setElementAt(dZ3, n3);
                    dZ2 = dZ3;
                }
            }
        }
    }

    static {
        o = 5;
        q = v.b(1, -1);
    }

    @Override
    public final void paint(Graphics graphics) {
        fd.N(graphics);
        graphics.translate(-f.a().r, -f.a().s);
        switch (this.i) {
            case 0: {
                Graphics graphics2 = graphics;
                e e2 = this;
                graphics.setColor(14540253);
                for (int i2 = 0; i2 < e2.l; ++i2) {
                    dZ dZ2 = (dZ)e2.var_java_util_Vector_a.elementAt(i2);
                    int n2 = 2 - dZ2.aF;
                    int n3 = f.a().r * n2 * 20 / 120;
                    graphics2.fillRect(n3 + dZ2.H / 10, dZ2.I / 10, 1, dZ2.aF + 1);
                }
                return;
            }
            case 1: {
                Graphics graphics3 = graphics;
                e e3 = this;
                for (int i3 = 0; i3 < e3.l; ++i3) {
                    dZ dZ3 = (dZ)e3.var_java_util_Vector_a.elementAt(i3);
                    if (dZ3.H * g.D / 10 <= f.a().r || dZ3.H * g.D / 10 >= f.a().r + fd.var_int_C || dZ3.I * g.D / 10 <= f.a().s) continue;
                    var_aT_a.a(dZ3.gb / (dZ3.gc / 4), dZ3.H * g.D / 10, dZ3.I * g.D / 10, 0, 3, graphics3);
                }
                return;
            }
            case 2: {
                if (this.U == -1) {
                    return;
                }
                aB aB2 = j.aB_a(this.U);
                for (int i4 = 0; i4 < this.l; ++i4) {
                    dZ dZ4 = (dZ)this.var_java_util_Vector_a.elementAt(i4);
                    dZ4.gd += 1;
                    if (dZ4.H * g.D / 10 <= f.a().r || dZ4.H * g.D / 10 >= f.a().r + fd.var_int_C || dZ4.I * g.D / 10 <= f.a().s || dZ4.I * g.D / 10 >= f.a().s + fd.id) continue;
                    if (aB2 != null) {
                        if (dZ4.gd >= aB2.f_g.length) {
                            dZ4.gd = 0;
                        }
                        aB2.a(graphics, dZ4.H / 10, dZ4.I / 10, dZ4.gd);
                    }
                    dZ4.bs = (byte)(dZ4.bs + 1);
                    if (dZ4.bs < 20) continue;
                    dZ4.bs = (byte)0;
                }
                return;
            }
            case 3: {
                for (int i5 = 0; i5 < this.l; ++i5) {
                    dZ dZ5 = (dZ)this.var_java_util_Vector_a.elementAt(i5);
                    if (dZ5.H * g.D / 10 <= f.a().r || dZ5.H * g.D / 10 >= f.a().r + fd.var_int_C || dZ5.I * g.D / 10 <= f.a().s) continue;
                    b.a(2 - dZ5.aF, dZ5.H * g.D / 10, dZ5.I * g.D / 10, 0, graphics);
                }
                break;
            }
        }
    }

    @Override
    public final void j() {
        int n2 = 1;
        if (fd.ia % 6 == 3) {
            n2 = v.g(15);
        }
        if (n2 == 0 && o == 5) {
            o = 5 + v.g(20);
            p = 50 + v.g(100);
        }
        if (p > 0) {
            p -= 1;
        }
        if (p == 0 && o > 5 && fd.ia % 4 == 2) {
            o -= 1;
        }
        switch (this.i) {
            case 0: {
                e e2 = this;
                for (int i2 = 0; i2 < e2.l; ++i2) {
                    int n3;
                    int n4;
                    dZ dZ2 = (dZ)e2.var_java_util_Vector_a.elementAt(i2);
                    dZ2.I += (dZ2.aF + 1) * 15 + (3 - dZ2.aF) * 3;
                    dZ2.aC += 1;
                    dZ2.H += dZ2.aF + 1 << 2;
                    if (dZ2.I / 10 > f.a().s + fd.aF - (4 - dZ2.aF) * 50) {
                        e2.a(dZ2);
                    }
                    if (dZ2.H / 10 + (n4 = f.a().r * (n3 = 2 - dZ2.aF) * 20 / 120) < f.a().r - 10) {
                        dZ2.H += (fd.var_int_C + 20) * 10;
                    }
                    if (dZ2.H / 10 + n4 <= f.a().r + fd.var_int_C + 10) continue;
                    dZ2.H -= (fd.var_int_C + 20) * 10;
                }
                return;
            }
            case 1: {
                e e3 = this;
                for (int i3 = 0; i3 < e3.l; ++i3) {
                    dZ dZ3 = (dZ)e3.var_java_util_Vector_a.elementAt(i3);
                    dZ3.I += 10;
                    dZ3.H += dZ3.am * 10 + o * q;
                    dZ3.gb += 1;
                    if (dZ3.gb >= dZ3.gc) {
                        dZ3.gb = 0;
                    }
                    if (dZ3.I / 10 <= dk.aC * dk.C - (4 - dZ3.aF) * 20) continue;
                    e3.a(dZ3);
                }
                return;
            }
            case 2: {
                int n5;
                e e4 = this;
                if (System.currentTimeMillis() / 1000L - (long)this.n > (long)this.m) {
                    this.m += 1;
                    for (n5 = 0; n5 < 5; ++n5) {
                        e4.var_java_util_Vector_a.removeElementAt(0);
                        e4.l = e4.var_java_util_Vector_a.size();
                        if (e4.l != 0) continue;
                        e4.i();
                        return;
                    }
                }
                for (n5 = 0; n5 < e4.l; ++n5) {
                    dZ dZ4 = (dZ)e4.var_java_util_Vector_a.elementAt(n5);
                    dZ4.I += (dZ4.aF + 2) * 5;
                    dZ4.H += (dZ4.aF + 1 << 1) + o * q;
                    if (dZ4.I / 10 <= dk.aC * dk.C - (4 - dZ4.aF) * 20) continue;
                    e4.a(dZ4);
                }
                return;
            }
            case 3: {
                e e5 = this;
                for (int i4 = 0; i4 < e5.l; ++i4) {
                    dZ dZ5 = (dZ)e5.var_java_util_Vector_a.elementAt(i4);
                    dZ5.I += (dZ5.aF + 4) * 3;
                    dZ5.H += (dZ5.aF + 1 << 1) + o * q;
                    if (dZ5.I / 10 <= dk.aC * dk.C - (4 - dZ5.aF) * 20) continue;
                    e5.a(dZ5);
                }
                break;
            }
        }
    }

    private void a(dZ dZ2) {
        if (this.V) {
            this.var_java_util_Vector_a.removeElement(dZ2);
            this.l = this.var_java_util_Vector_a.size();
            if (this.var_java_util_Vector_a.size() == 0) {
                super.i();
                return;
            }
        } else {
            dZ2.I = (f.a().s - fd.ic + v.g(fd.aF << 1)) * 10;
            dZ2.H = (-fd.var_int_C / 2 + v.g(dk.aB * dk.C + fd.var_int_C)) * 10;
        }
    }

    @Override
    public final void i() {
        super.i();
    }
}

