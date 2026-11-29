package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;
import main.GameMidlet;

public final class z
extends cV
implements cS {
    public static z var_z_a;
    public static s b;
    public cS var_cS_a;
    static {
        var_z_a = new z();
    }

    @Override
    public final void void_a(du du2) {
        try {
            switch (du2.bd) {
                case 6: {
                    Vector<eh> vector = new Vector<eh>();
                    while (du2.java_io_DataInputStream_a().available() > 0) {
                        eh eh2 = new eh();
                        new eh().bG = du2.java_io_DataInputStream_a().readByte();
                        eh2.bH = du2.java_io_DataInputStream_a().readByte();
                        du2.java_io_DataInputStream_a().readByte();
                        eh2.ai = du2.java_io_DataInputStream_a().readByte();
                        vector.addElement(eh2);
                    }
                    ei.a().j(vector);
                    ei.a().S();
                    fd.eu();
                    return;
                }
                case 7: {
                    Vector<q> vector = new Vector<q>();
                    byte by2 = du2.java_io_DataInputStream_a().readByte();
                    while (du2.java_io_DataInputStream_a().available() > 0) {
                        q q2 = new q();
                        new q().O = du2.java_io_DataInputStream_a().readByte();
                        int n2 = du2.java_io_DataInputStream_a().readUnsignedByte();
                        q2.P = (byte)(n2 % 16);
                        q2.Q = (byte)(n2 / 16);
                        int n3 = du2.java_io_DataInputStream_a().readUnsignedByte();
                        q2.s = (n3 & 1) != 0 ? true : false;
                        q2.t = (n3 & 2) != 0 ? true : false;
                        q2.an = du2.java_io_DataInputStream_a().readInt();
                        q2.c = fd.a(q2.an) + et.java_lang_String_e();
                        vector.addElement(q2);
                    }
                    r.a().T = by2;
                    r.a().b(vector);
                    r.a().S();
                    r.a().ap();
                    fd.eu();
                    return;
                }
                case 8: {
                    int n4;
                    fd.cfr_renamed_1 = 0;
                    byte by3 = du2.java_io_DataInputStream_a().readByte();
                    byte by4 = du2.java_io_DataInputStream_a().readByte();
                    int n5 = du2.java_io_DataInputStream_a().readInt();
                    int n6 = du2.java_io_DataInputStream_a().readInt();
                    Vector<i> vector = new Vector<i>();
                    while (du2.java_io_DataInputStream_a().available() > 0) {
                        i i2 = new i();
                        new i().ag = du2.java_io_DataInputStream_a().readInt();
                        if (i2.ag == -1) {
                            i2.a("");
                        } else {
                            int n7;
                            if (i2.ag == GameMidlet.l.ag) {
                                i2 = GameMidlet.l;
                            }
                            i2.a(du2.java_io_DataInputStream_a().readUTF());
                            i2.f(du2.java_io_DataInputStream_a().readInt());
                            n4 = du2.java_io_DataInputStream_a().readByte();
                            for (n7 = 0; n7 < n4; ++n7) {
                                el el2 = new el(du2.java_io_DataInputStream_a().readShort());
                                if (i2.ag == GameMidlet.l.ag) continue;
                                i2.a(el2);
                            }
                            n7 = du2.java_io_DataInputStream_a().readInt();
                            i2.h(n7);
                            i2.var_boolean_g = du2.java_io_DataInputStream_a().readBoolean();
                            i2.h(n7);
                            i i3 = i2;
                            i3.f(i3.int_b());
                            i2.var_short_p = du2.java_io_DataInputStream_a().readShort();
                        }
                        vector.addElement(i2);
                    }
                    b.a(by3, by4, n5, n6, vector);
                    ev.a().bA = true;
                    s.var_boolean_v = false;
                    int n8 = vector.size();
                    for (n4 = 0; n4 < n8; ++n4) {
                        i i4 = (i)vector.elementAt(n4);
                        if (i4.ag == n5) {
                            i4.var_boolean_g = true;
                        }
                        if (i4.ag != GameMidlet.l.ag) continue;
                        GameMidlet.l.f(i4.int_b());
                    }
                    if (r.i != 0) {
                    }
                    b.av();
                    b.S();
                    ev.a();
                    ev.j(false);
                    fd.eu();
                    fd.cfr_renamed_1 = 1;
                    return;
                }
                case 9: {
                    byte by5 = du2.java_io_DataInputStream_a().readByte();
                    byte by6 = du2.java_io_DataInputStream_a().readByte();
                    int n9 = du2.java_io_DataInputStream_a().readInt();
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    if (!s.a(by5, by6)) break;
                    s.a(n9, string);
                    return;
                }
                case 11: {
                    byte by7 = du2.java_io_DataInputStream_a().readByte();
                    byte by8 = du2.java_io_DataInputStream_a().readByte();
                    int n10 = du2.java_io_DataInputStream_a().readInt();
                    fd.var_av_a = null;
                    if (!s.a(by7, by8)) break;
                    if (n10 == GameMidlet.l.ag) {
                        fd.b(et.aI, new bU(this));
                        return;
                    }
                    s.var_s_a.r(n10);
                    return;
                }
                case 12: {
                    i i5 = new i();
                    byte by9 = du2.java_io_DataInputStream_a().readByte();
                    i5.ag = du2.java_io_DataInputStream_a().readInt();
                    i5.a(du2.java_io_DataInputStream_a().readUTF());
                    i5.f(du2.java_io_DataInputStream_a().readInt());
                    byte by10 = du2.java_io_DataInputStream_a().readByte();
                    for (int i6 = 0; i6 < by10; ++i6) {
                        i5.a(new el(du2.java_io_DataInputStream_a().readShort()));
                    }
                    ((n)i5).N = (byte)0;
                    i5.h(du2.java_io_DataInputStream_a().readInt());
                    i5.var_short_p = du2.java_io_DataInputStream_a().readShort();
                    i5.var_boolean_g = false;
                    ev.a().bA = true;
                    i5.var_boolean_g = false;
                    b.a((int)by9, i5);
                    return;
                }
                case 14: {
                    int n11 = du2.java_io_DataInputStream_a().readInt();
                    int n12 = du2.java_io_DataInputStream_a().readInt();
                    if (n11 != GameMidlet.l.ag) {
                        hk.iC();
                    }
                    if (s.var_boolean_u && s.aB == 2) {
                        b.c(et.aK);
                    }
                    ev.a().bA = true;
                    s.var_s_a.r(n11);
                    s.s(n12);
                    return;
                }
                case 16: {
                    int n13 = du2.java_io_DataInputStream_a().readInt();
                    boolean bl2 = du2.java_io_DataInputStream_a().readBoolean();
                    if (n13 == GameMidlet.l.ag) {
                        fd.eu();
                    }
                    s.b(n13, bl2);
                    return;
                }
                case 19: {
                    byte by11 = du2.java_io_DataInputStream_a().readByte();
                    byte by12 = du2.java_io_DataInputStream_a().readByte();
                    int n14 = du2.java_io_DataInputStream_a().readInt();
                    if (!s.a(by11, by12)) break;
                    b.t(n14);
                    return;
                }
                case 52: {
                    du2.java_io_DataInputStream_a().readByte();
                    du2.java_io_DataInputStream_a().readByte();
                    int n15 = du2.java_io_DataInputStream_a().readInt();
                    int n16 = du2.java_io_DataInputStream_a().readInt();
                    String string = du2.java_io_DataInputStream_a().readUTF();
                    i i7 = s.i_a(n15);
                    if (n16 != 0 && i7 != null) {
                        i i8 = i7;
                        i8.f(i8.int_b() + n16);
                        if (GameMidlet.l.ag == n15) {
                            GameMidlet.l.f(i7.int_b());
                        }
                        s.a(n15, string);
                        s.j(n15, n16);
                        return;
                    }
                    return;
                }
                case 61: {
                    switch (du2.java_io_DataInputStream_a().readByte()) {
                        case 3: {
                            ew.L();
                            break;
                        }
                        case 7: {
                            dV.L();
                            break;
                        }
                        case 21: {
                            aw.aR();
                            break;
                        }
                        case 22: {
                            s.aB = 5;
                            r.i = r.S;
                            ei.a(3, m.a());
                            if (o.a == null) {
                                o.a = new o();
                            }
                            z.var_z_a.var_cS_a = o.a;
                            break;
                        }
                        default: {
                            return;
                        }
                    }
                    fd.x(et.ac);
                    A.a().aI();
                    return;
                }
                default: {
                    this.var_cS_a.void_a(du2);
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static void aH() {
        aX.a().var_cS_a = var_z_a;
    }
}

