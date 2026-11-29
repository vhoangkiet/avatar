package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
import java.util.Vector;
import javax.microedition.rms.RecordStore;

public final class fK {
    static {
    }

    public static boolean e(String string, String string2) {
        try {
            return fK.b(string, fK.b(string2.getBytes("UTF-8")));
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static byte[] c(String string) {
        byte[] byArray;
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)fK.h(string), (boolean)false);
            byArray = recordStore.getNumRecords() > 0 ? recordStore.getRecord(1) : null;
        }
        catch (Exception exception) {
            fK.a(recordStore);
            return null;
        }
        catch (Throwable throwable) {
            fK.a(recordStore);
            throw throwable;
        }
        fK.a(recordStore);
        return byArray;
    }

    public static boolean b(String string, byte[] byArray) {
        RecordStore recordStore;
        block5: {
            recordStore = null;
            try {
                recordStore = RecordStore.openRecordStore((String)fK.h(string), (boolean)true);
                if (recordStore.getNumRecords() > 0) {
                    recordStore.setRecord(1, byArray, 0, byArray.length);
                    break block5;
                }
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            catch (Exception exception) {
                fK.a(recordStore);
                return false;
            }
            catch (Throwable throwable) {
                fK.a(recordStore);
                throw throwable;
            }
        }
        fK.a(recordStore);
        return true;
    }

    public static void I(String string) {
        try {
            RecordStore.deleteRecordStore((String)fK.h(string));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    static byte[] b(byte[] byArray) {
        byte[] byArray2 = new byte[byArray.length];
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            byArray2[i2] = (byte)(byArray[i2] ^ 255);
        }
        return byArray2;
    }

    public static String[] c() {
        String[] stringArray = RecordStore.listRecordStores();
        Vector<String> vector = new Vector<String>();
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                if (!stringArray[i2].startsWith("nst")) continue;
                vector.addElement(stringArray[i2].substring(3));
            }
        }
        String[] objectArray = new String[vector.size()];
        vector.copyInto(objectArray);
        return objectArray;
    }

    private static void a(RecordStore recordStore) {
        if (recordStore != null) {
            try {
                recordStore.closeRecordStore();
                return;
            }
            catch (Exception exception) {}
        }
    }

    public static String i(String string) {
        byte[] byArray;
        if ((byArray = fK.c(string)) == null) {
            return null;
        }
        try {
            return new String(fK.b(byArray), "UTF-8");
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static String h(String string) {
        String string2;
        if ((string2 = "nst".concat(String.valueOf(string))).length() <= 32) {
            return string2;
        }
        String string3 = Integer.toHexString(string2.hashCode());
        return string2.substring(0, 31 - string3.length()) + "~" + string3;
    }
}

