package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Font
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public final class fP {
    private static String[] R;
    private static int[] G;
    private static boolean cp;
    private static int iN;
    private static int[] F;
    private static long O;
    private static long N;
    private static a a;
    private static long M;

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "Ae c\u1ea7n thu\u00ea phi\u00ean b\u1ea3n cho IOS c\u00f3 th\u1ec3 li\u00ean h\u1ec7 zalo: 03 789 16676";
        stringArray[1] = "Phi\u00ean b\u1ea3n IOS s\u1ebd \u1ea9n \u1ee9ng d\u1ee5ng v\u00e0 treo t\u1eaft m\u00e0n tho\u1ea3i m\u00e1i ch\u1ec9 v\u1edbi 50k / 1 th\u00e1ng";
        R = stringArray;
        a = new a(){

            @Override
            public void L(String string) {
                fd.h(string);
            }

            @Override
            public void k(int n2, String string) {
                if (fd.var_dF_e != dw.a()) {
                    dF.fo += 1;
                }
                dw.a().a(n2, "admin", string);
            }

        };
        int[] nArray = new int[3];
        nArray[0] = 16765440;
        nArray[1] = 16777215;
        nArray[2] = 7268351;
        F = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 16;
        nArray2[1] = 0;
        nArray2[2] = 8;
        G = nArray2;
    }

    static int r(int n2) {
        int[] nArray = new int[G.length];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = Font.getFont((int)0, (int)1, (int)G[i2]).stringWidth("nsotien.com");
        }
        return fP.a(n2, nArray);
    }

    public static int a(boolean bl2, boolean bl3) {
        if (bl2 && !bl3) {
            return 44;
        }
        return 15;
    }

    public static int a(int n2, int n3, boolean bl2) {
        int n4 = n2 / 2;
        int n5 = 104 + n3 / 2;
        if (bl2 && n4 < n5) {
            return Math.min(n5, n2 - 2 - n3 / 2);
        }
        return n4;
    }

    public static void fK() {
        M = 0L;
        N = 0L;
        O = 0L;
        cp = false;
    }

    public static int a(int n2, int[] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] * 5 > n2) continue;
            return G[i2];
        }
        return G[G.length - 1];
    }

    private static void aY(int n2) {
        cp = true;
        fr.B("PROMO ch\u00e8n " + R.length + " tin v\u00e0o tab admin id " + n2);
        for (int i2 = 0; i2 < R.length; ++i2) {
            a.k(n2, R[i2]);
        }
    }

    public static void c(long l2) {
        if (M == 0L) {
            M = l2;
            N = l2 + 300000L;
            fr.B("PROMO b\u1eaft \u0111\u1ea7u \u0111\u1ebfm, ch\u1eef ch\u1ea1y \u0111\u1ea7u ti\u00ean sau 300 s");
        }
        if (l2 >= N) {
            N = l2 + 300000L;
            fr.B("PROMO ph\u00e1t ch\u1eef ch\u1ea1y, isOngame=" + dI.aQ + ", h\u00e0ng ch\u1edd=" + fd.aH.size());
            a.L("Ae c\u1ea7n thu\u00ea phi\u00ean b\u1ea3n cho IOS c\u00f3 th\u1ec3 nh\u1eafn zalo: 03 789 16676");
            fr.B("PROMO sau khi ph\u00e1t, h\u00e0ng ch\u1edd=" + fd.aH.size() + ", ab=" + fd.var_byte_bP);
        }
        if (!cp) {
            if (O > 0L) {
                if (l2 - O >= 3000L) {
                    fP.aY(iN);
                    return;
                }
            } else if (l2 - M >= 30000L) {
                fP.aY(-2000000000);
            }
        }
    }

    public static void a(int n2, String string, long l2) {
        if (!cp && "admin".equals(string)) {
            iN = n2;
            O = l2;
            fr.B("PROMO th\u1ea5y tin admin id ".concat(String.valueOf(n2)));
        }
    }

    public static int a(Graphics graphics, boolean bl2, boolean bl3) {
        Font font = Font.getFont((int)0, (int)1, (int)(bl2 ? 0 : fP.r(fd.var_int_C)));
        int n2 = font.stringWidth("nsotien.com");
        if (bl2 && fd.var_int_C - ax.a().int_e() < n2 + 8) {
            return 0;
        }
        int n3 = bl2 ? fd.var_int_C - 4 : app.fP.a(fd.var_int_C, n2, fd.boolean_r() || fd.boolean_q());
        int n4 = fP.a(bl2, bl3);
        int n5 = bl2 ? 24 : 17;
        graphics.setFont(font);
        graphics.setColor(0);
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                if (i2 == 0 && i3 == 0) continue;
                graphics.drawString("nsotien.com", n3 + i2, n4 + i3, n5);
            }
        }
        graphics.setColor(fP.q(fd.ia));
        graphics.drawString("nsotien.com", n3, n4, n5);
        if (bl2) {
            return 0;
        }
        return n4 + font.getHeight();
    }

    public static int q(int n2) {
        return F[n2 / 20 % F.length];
    }

    public static interface a {
        public void L(String var1);

        public void k(int var1, String var2);
    }
}

