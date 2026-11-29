package app;
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;

public final class ff {
    private static boolean bS;
    private static final Vector aL;
    private static final Vector aM;
    static {
        aL = new Vector();
        aM = new Vector();
    }

    public static synchronized void z(String string) {
        ff.ey();
        int n2 = ff.d(string);
        if (n2 >= 0) {
            aL.removeElementAt(n2);
            aM.removeElementAt(n2);
        }
        ff.ex();
        fS.M(string);
    }

    public static String[] a(String string) {
        String string2;
        if ((string2 = string.trim()).length() > 0) {
            String string3 = string2;
            if (string3.charAt(string3.length() - 1) == 13) {
                string2 = string2.substring(0, string2.length() - 1);
            }
        }
        if (string2.length() == 0) {
            return null;
        }
        String string4 = string2.indexOf(45) != -1 ? "-" : (string2.indexOf(124) != -1 ? "|" : ":");
        String[] stringArray = ff.java_lang_String_arr_a(string2, string4);
        if (stringArray.length < 2) {
            return null;
        }
        String string5 = stringArray[0].trim();
        String string6 = stringArray[1].trim();
        if (string5.length() != 0 && string6.length() != 0) {
            String[] stringArray2 = new String[2];
            stringArray2[0] = string5;
            stringArray2[1] = string6;
            return stringArray2;
        }
        return null;
    }

    public static synchronized String b(int n2) {
        ff.ey();
        return (String)aL.elementAt(n2);
    }

    public static synchronized int d(String string) {
        String string2 = string.trim().toLowerCase();
        for (int i2 = 0; i2 < aL.size(); ++i2) {
            if (!((String)aL.elementAt(i2)).trim().toLowerCase().equals(string2)) continue;
            return i2;
        }
        return -1;
    }

    public static synchronized void ez() {
        ff.ey();
        String[] stringArray = fS.d();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (ff.d(stringArray[i2]) < 0) continue;
            fS.M(stringArray[i2]);
        }
        aL.removeAllElements();
        aM.removeAllElements();
        fK.I("_avlogin");
    }

    public static synchronized int e(String string) {
        ff.ey();
        if (string == null) {
            return 0;
        }
        String[] stringArray = ff.java_lang_String_arr_a(string, "\n");
        int n2 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String[] stringArray2 = ff.a(stringArray[i2]);
            if (stringArray2 == null || ff.d(stringArray2[0]) >= 0) continue;
            aL.addElement(stringArray2[0]);
            aM.addElement(stringArray2[1]);
            ++n2;
        }
        if (n2 > 0) {
            ff.ex();
        }
        return n2;
    }

    public static synchronized void ex() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(aL.size());
            for (int i2 = 0; i2 < aL.size(); ++i2) {
                dataOutputStream.writeUTF((String)aL.elementAt(i2));
                dataOutputStream.writeUTF((String)aM.elementAt(i2));
            }
            fK.b("_avlogin", fK.b(byteArrayOutputStream.toByteArray()));
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static synchronized int s() {
        ff.ey();
        return aL.size();
    }

    public static String[] java_lang_String_arr_a(String string, String string2) {
        Vector<String> vector = new Vector<String>();
        int n2 = 0;
        while (true) {
            int n3;
            if ((n3 = string.indexOf(string2, n2)) < 0) {
                vector.addElement(string.substring(n2));
                String[] objectArray = new String[vector.size()];
                vector.copyInto(objectArray);
                return objectArray;
            }
            vector.addElement(string.substring(n2, n3));
            n2 = n3 + string2.length();
        }
    }

    public static synchronized String h() {
        ff.ey();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < aL.size(); ++i2) {
            if (i2 > 0) {
                stringBuffer.append("\r\n");
            }
            stringBuffer.append(aL.elementAt(i2)).append(58).append(aM.elementAt(i2));
        }
        return stringBuffer.toString();
    }

    public static synchronized void dl() {
        aL.removeAllElements();
        aM.removeAllElements();
        bS = true;
        byte[] byArray = fK.c("_avlogin");
        if (byArray != null) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(fK.b(byArray)));
                int n2 = dataInputStream.readInt();
                for (int i2 = 0; i2 < n2; ++i2) {
                    String string = dataInputStream.readUTF();
                    String string2 = dataInputStream.readUTF();
                    if (ff.d(string) >= 0) continue;
                    aL.addElement(string);
                    aM.addElement(string2);
                }
                return;
            }
            catch (Exception exception) {}
        }
    }

    private static void ey() {
        if (!bS) {
            ff.dl();
        }
    }

    public static synchronized String c(int n2) {
        ff.ey();
        return (String)aM.elementAt(n2);
    }

    public static synchronized int t() {
        ff.ey();
        String[] stringArray = fS.d();
        int n2 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (ff.d(stringArray[i2]) >= 0) continue;
            fS.M(stringArray[i2]);
            ++n2;
        }
        return n2;
    }

    public static synchronized void b(int n2, String string, String string2) {
        ff.ey();
        String string3 = (String)aL.elementAt(n2);
        aL.setElementAt(string, n2);
        aM.setElementAt(string2, n2);
        ff.ex();
        if (!string3.trim().toLowerCase().equals(string.trim().toLowerCase())) {
            fS.M(string3);
        }
    }

    public static synchronized boolean boolean_a(String string, String string2) {
        ff.ey();
        if (ff.d(string) >= 0) {
            return false;
        }
        aL.addElement(string);
        aM.addElement(string2);
        ff.ex();
        return true;
    }

    public static synchronized int int_a(String string, String string2) {
        ff.ey();
        if (string.trim().length() != 0 && string2.length() != 0) {
            int n2 = ff.d(string);
            if (n2 < 0) {
                aL.addElement(string);
                aM.addElement(string2);
                ff.ex();
                return 1;
            }
            if (string2.equals(aM.elementAt(n2))) {
                return 2;
            }
            aL.setElementAt(string, n2);
            aM.setElementAt(string2, n2);
            ff.ex();
            return 3;
        }
        return 0;
    }
}

