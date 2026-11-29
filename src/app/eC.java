package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
import javax.microedition.lcdui.Graphics;

public final class eC {
    private static byte an;
    private int hM;
    int hN;
    boolean bG;
    private int I;
    private int fc;
    private static byte bN;
    private int bj;
    private int H;
    private static int[][] i;

    public eC(int n2, int n3, int n4, int n5, boolean bl2) {
        this.H = n2;
        this.I = n3;
        this.fc = n4;
        this.hN = n5;
        this.bG = bl2;
        bN = (byte)50;
        an = (byte)54;
        if (g.D == 2) {
            bN = (byte)108;
            an = (byte)108;
        }
    }

    static {
        int[][] nArrayArray = new int[3][];
        int[] nArray = new int[8];
        nArray[0] = 6;
        nArray[1] = 0;
        nArray[2] = 7;
        nArray[3] = 1;
        nArray[4] = 6;
        nArray[5] = 2;
        nArray[6] = 7;
        nArray[7] = 3;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[8];
        nArray2[0] = 6;
        nArray2[1] = 5;
        nArray2[2] = 7;
        nArray2[3] = 4;
        nArray2[4] = 6;
        nArray2[5] = 3;
        nArray2[6] = 7;
        nArray2[7] = 2;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[8];
        nArray3[0] = 7;
        nArray3[1] = 4;
        nArray3[2] = 6;
        nArray3[3] = 1;
        nArray3[4] = 7;
        nArray3[5] = 3;
        nArray3[6] = 6;
        nArray3[7] = 5;
        nArrayArray[2] = nArray3;
        i = nArrayArray;
    }

    public final void K(Graphics graphics) {
        if (j.b((short)874).aD != -1) {
            int n2 = this.hM * bN;
            graphics.drawRegion(j.b((short)874).b, 0, n2, (int)an, (int)bN, 0, this.H, this.I, 17);
        }
    }

    public final void en() {
        if (!this.bG) {
            if (fd.ia % 2 == 0) {
                this.bj += 1;
                if (this.bj > i[this.fc].length - 1) {
                    this.bj = 0;
                }
            }
            this.hM = i[this.fc][this.bj];
            return;
        }
        this.hM = this.hN;
    }
}

