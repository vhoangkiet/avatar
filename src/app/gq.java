package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.Date;

public final class gq {
    private static long am;
    static {
        am = -1L;
    }

    public static synchronized boolean j(long l2) {
        if (am >= 0L && l2 >= am) {
            return true;
        }
        return false;
    }

    public static synchronized void x(long l2) {
        long l3;
        am = (l3 = gq.c(gp.fQ, l2)) >= 0L ? l2 + l3 : -1L;
    }

    public static long c(String string, long l2) {
        int[] nArray = gp.b();
        if (string != null) {
            nArray = fy.a(string);
        }
        long l3 = Long.MAX_VALUE;
        long l4 = Long.MAX_VALUE;
        int n2 = 0;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n3 = nArray[i2];
            if (n3 < 0 || n3 > 23) continue;
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(l2));
            calendar.set(11, n3);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long l5 = calendar.getTime().getTime();
            long l6 = l2 - l5;
            if (l6 >= 0L && l6 <= 3540000L) {
                if (l6 >= l3) continue;
                l3 = l6;
                n2 = 1;
                continue;
            }
            if (l5 <= l2) {
                l5 += 86400000L;
            }
            if (l5 - l2 >= l4) continue;
            l4 = l5 - l2;
        }
        if (n2 != 0) {
            return 0L;
        }
        if (l4 == Long.MAX_VALUE) {
            return -1L;
        }
        return l4;
    }

    public static synchronized long c(long l2) {
        if (am < 0L) {
            return 0L;
        }
        long l3 = am - l2;
        if (l3 > 0L) {
            return l3;
        }
        return 0L;
    }

    public static synchronized void fL() {
        am = -1L;
    }

    public static synchronized void y(long l2) {
        am = -1L;
    }

    public static String f(long l2) {
        long l3 = l2 / 1000L;
        long l4 = l3 / 3600L;
        long l5 = l3 % 3600L / 60L;
        long l6 = l3 % 60L;
        if (l4 > 0L) {
            return gq.h(l4) + ":" + gq.h(l5) + ":" + gq.h(l6);
        }
        return gq.h(l5) + ":" + gq.h(l6);
    }

    public static String g(long l2) {
        return gq.f(gq.c(l2));
    }

    static String h(long l2) {
        if (l2 < 10L) {
            return "0".concat(String.valueOf(l2));
        }
        return String.valueOf(l2);
    }

}

