package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public final class hn {
    private static final int[] ai = new int[]{-1, -1};

    private static boolean evalBoard(short[][] board, int priorityColor, int[] outStats) {
        // outStats: [0]=score, [1]=cascades, [2]=cleared, [3]=hasExtraTurn(1/0), [4]=gemBonus
        int cascades = 0;
        int cleared = 0;
        int shapeScore = 0;
        int gemBonus = 0;
        boolean extraTurn = false;
        boolean[][] matched = new boolean[8][8];
        int[][] hLen = new int[8][8];
        int[][] vLen = new int[8][8];

        while (cascades < 10) {
            boolean found = false;
            for (int r = 0; r < 8; ++r) {
                for (int c = 0; c < 8; ++c) {
                    matched[r][c] = false;
                    hLen[r][c] = 0;
                    vLen[r][c] = 0;
                }
            }

            // Horizontal runs
            for (int r = 0; r < 8; ++r) {
                int c = 0;
                while (c < 8) {
                    short val = board[r][c];
                    int end = c + 1;
                    while (end < 8 && board[r][end] == val) {
                        ++end;
                    }
                    int len = end - c;
                    if (val >= 0 && len >= 3) {
                        found = true;
                        for (int k = c; k < end; ++k) {
                            matched[r][k] = true;
                            hLen[r][k] = len;
                        }
                        int mult = cascades == 0 ? 10 : 7;
                        if (len >= 5) {
                            shapeScore += 1800 * mult;
                            if (cascades == 0) {
                                extraTurn = true;
                            }
                        } else if (len == 4) {
                            shapeScore += 700 * mult;
                            if (cascades == 0) {
                                extraTurn = true;
                            }
                        }
                    }
                    c = end;
                }
            }

            // Vertical runs
            for (int c = 0; c < 8; ++c) {
                int r = 0;
                while (r < 8) {
                    short val = board[r][c];
                    int end = r + 1;
                    while (end < 8 && board[end][c] == val) {
                        ++end;
                    }
                    int len = end - r;
                    if (val >= 0 && len >= 3) {
                        found = true;
                        for (int k = r; k < end; ++k) {
                            matched[k][c] = true;
                            vLen[k][c] = len;
                        }
                        int mult = cascades == 0 ? 10 : 7;
                        if (len >= 5) {
                            shapeScore += 1800 * mult;
                            if (cascades == 0) {
                                extraTurn = true;
                            }
                        } else if (len == 4) {
                            shapeScore += 700 * mult;
                            if (cascades == 0) {
                                extraTurn = true;
                            }
                        }
                    }
                    r = end;
                }
            }

            if (!found) {
                break;
            }
            ++cascades;

            for (int r = 0; r < 8; ++r) {
                for (int c = 0; c < 8; ++c) {
                    if (!matched[r][c]) {
                        continue;
                    }
                    ++cleared;
                    if (hLen[r][c] >= 3 && vLen[r][c] >= 3) {
                        shapeScore += (cascades == 1 ? 9500 : 6000);
                        if (cascades == 1) {
                            extraTurn = true;
                        }
                    }
                    gemBonus += hn.gemWeight(board[r][c], priorityColor);
                }
            }

            hn.void_a(board, matched);
        }

        if (cascades == 0) {
            return false;
        }

        int score = cascades * 10000 + cleared * 250 + shapeScore + gemBonus;
        outStats[0] = score;
        outStats[1] = cascades;
        outStats[2] = cleared;
        outStats[3] = extraTurn ? 1 : 0;
        outStats[4] = gemBonus;
        return true;
    }

    private static int gemWeight(int color, int priorityColor) {
        int w = 0;
        if (priorityColor >= 0 && priorityColor <= 5 && color == priorityColor) {
            w += 350;
        }
        switch (color) {
            case 3: // Xanh lam (Kim cuong xanh / Mana)
                return w + 160;
            case 5: // Tim (Ngoc huyen bi)
                return w + 140;
            case 4: // Xanh la
                return w + 90;
            case 0: // Vang
                return w + 80;
            case 1: // Trang
                return w + 50;
            case 2: // Do
                return w + 40;
            default:
                return w;
        }
    }

    private static void copyBoard(short[][] src, short[][] dst) {
        for (int r = 0; r < 8; ++r) {
            System.arraycopy(src[r], 0, dst[r], 0, 8);
        }
    }

    private static int bestFollowUpScore(short[][] board, int priorityColor) {
        int best = 0;
        short[][] sim = new short[8][8];
        int[] stats = new int[5];
        for (int r = 0; r < 8; ++r) {
            for (int c = 0; c < 8; ++c) {
                short v = board[r][c];
                if (v < 0) {
                    continue;
                }
                if (c < 7 && board[r][c + 1] >= 0 && board[r][c + 1] != v) {
                    hn.copyBoard(board, sim);
                    sim[r][c] = board[r][c + 1];
                    sim[r][c + 1] = v;
                    if (hn.c(sim, r, c) >= 3 || hn.c(sim, r, c + 1) >= 3) {
                        if (hn.evalBoard(sim, priorityColor, stats) && stats[0] > best) {
                            best = stats[0];
                        }
                    }
                }
                if (r < 7 && board[r + 1][c] >= 0 && board[r + 1][c] != v) {
                    hn.copyBoard(board, sim);
                    sim[r][c] = board[r + 1][c];
                    sim[r + 1][c] = v;
                    if (hn.c(sim, r, c) >= 3 || hn.c(sim, r + 1, c) >= 3) {
                        if (hn.evalBoard(sim, priorityColor, stats) && stats[0] > best) {
                            best = stats[0];
                        }
                    }
                }
            }
        }
        return best;
    }

    static int a(short[][] sArray, int n2, int n3, int n4, int n5, int n6) {
        short n7 = sArray[n2][n3];
        short n8 = sArray[n4][n5];
        if (n7 < 0 || n8 < 0 || n7 == n8) {
            return -1;
        }
        short[][] sim = new short[8][8];
        hn.copyBoard(sArray, sim);
        sim[n2][n3] = n8;
        sim[n4][n5] = n7;
        int m1 = hn.c(sim, n2, n3);
        int m2 = hn.c(sim, n4, n5);
        if (m1 < 3 && m2 < 3) {
            return -1;
        }

        int[] stats = new int[5];
        if (!hn.evalBoard(sim, n6, stats)) {
            return -1;
        }
        int score = stats[0];
        // Bonus if both swapped gems simultaneously form matches
        if (m1 >= 3 && m2 >= 3) {
            score += 2500;
        }

        // 2-ply lookahead on the resulting board after gravity:
        // If we earned an extra turn (match-4 / match-5 / L-T), high follow-up is OUR bonus;
        // otherwise high follow-up is dangerous because it's the opponent's turn.
        int followUp = hn.bestFollowUpScore(sim, n6);
        if (stats[3] == 1) {
            score += (followUp * 45) / 100;
        } else {
            score -= (followUp * 35) / 100;
        }
        return score;
    }

    static boolean a(Vector vector, int n2, int n3) {
        if (vector != null && vector.contains(hn.a(n2, n3))) {
            return true;
        }
        return false;
    }

    public static Integer a(int n2, int n3) {
        return new Integer(n2 < n3 ? (n2 << 6) + n3 : (n3 << 6) + n2);
    }

    static int c(short[][] sArray, int n2, int n3) {
        int n4;
        if (sArray[n2][n3] < 0) {
            return 0;
        }
        int n5 = hn.int_a(sArray, n2, n3);
        if (n5 > (n4 = hn.b(sArray, n2, n3))) {
            return n5;
        }
        return n4;
    }

    public static boolean e(int[] nArray) {
        if (nArray != null && nArray[0] != -1 && nArray[1] != -1) {
            return true;
        }
        return false;
    }

    static int int_a(short[][] sArray, int n2, int n3) {
        int n4;
        short s2 = sArray[n2][n3];
        int n5 = 1;
        for (n4 = n3 - 1; n4 >= 0 && sArray[n2][n4] == s2; --n4) {
            ++n5;
        }
        for (n4 = n3 + 1; n4 < 8 && sArray[n2][n4] == s2; ++n4) {
            ++n5;
        }
        return n5;
    }

    static int b(short[][] sArray, int n2, int n3) {
        int n4;
        short s2 = sArray[n2][n3];
        int n5 = 1;
        for (n4 = n2 - 1; n4 >= 0 && sArray[n4][n3] == s2; --n4) {
            ++n5;
        }
        for (n4 = n2 + 1; n4 < 8 && sArray[n4][n3] == s2; ++n4) {
            ++n5;
        }
        return n5;
    }

    public static int[] a(short[] sArray, int n2, Vector vector) {
        int n3;
        short[][] sArray2 = new short[8][8];
        for (n3 = 0; n3 < 64; ++n3) {
            sArray2[n3 >> 3][n3 & 7] = sArray[n3];
        }
        int bestScore = Integer.MIN_VALUE;
        int[] nArray = ai;
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 8; ++i3) {
                int n4;
                if (i3 < 7 && !hn.a(vector, (i2 << 3) + i3, (i2 << 3) + i3 + 1)) {
                    n4 = hn.a(sArray2, i2, i3, i2, i3 + 1, n2);
                    if (n4 != -1 && n4 > bestScore) {
                        bestScore = n4;
                        nArray = new int[]{(i2 << 3) + i3, (i2 << 3) + i3 + 1};
                    }
                }
                if (i2 < 7 && !hn.a(vector, (i2 << 3) + i3, (i2 + 1 << 3) + i3)) {
                    n4 = hn.a(sArray2, i2, i3, i2 + 1, i3, n2);
                    if (n4 != -1 && n4 > bestScore) {
                        bestScore = n4;
                        nArray = new int[]{(i2 << 3) + i3, (i2 + 1 << 3) + i3};
                    }
                }
            }
        }
        return nArray;
    }

    static void void_a(short[][] sArray, boolean[][] blArray) {
        for (int i2 = 0; i2 < 8; ++i2) {
            int n2 = 7;
            for (int i3 = 7; i3 >= 0; --i3) {
                if (blArray[i3][i2]) continue;
                sArray[n2--][i2] = sArray[i3][i2];
            }
            while (n2 >= 0) {
                sArray[n2--][i2] = -1;
            }
        }
    }
}
