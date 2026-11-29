package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.file.FileConnection
 *  javax.microedition.io.file.FileSystemRegistry
 */
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import javax.microedition.io.Connector;
import javax.microedition.io.file.FileConnection;
import javax.microedition.io.file.FileSystemRegistry;

public final class fu {
    static {
    }

    public static String c(String string) {
        String string2;
        InputStream inputStream;
        FileConnection fileConnection;
        fileConnection = null;
        inputStream = null;
        try {
            fileConnection = (FileConnection)Connector.open((String)string, (int)1);
            if (!fileConnection.exists()) {
                fu.a((InputStream)null);
                fu.a(fileConnection);
                return null;
            }
            int n2;
            int n3;
            int n4 = (int)fileConnection.fileSize();
            byte[] byArray = new byte[n4];
            inputStream = fileConnection.openInputStream();
            for (n2 = 0; n2 < n4 && (n3 = inputStream.read(byArray, n2, n4 - n2)) >= 0; n2 += n3) {
            }
            string2 = new String(byArray, 0, n2, "UTF-8");
        }
        catch (Throwable throwable) {
            fu.a(inputStream);
            fu.a(fileConnection);
            return null;
        }
        fu.a(inputStream);
        fu.a(fileConnection);
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(String string, byte[] byArray) {
        FileConnection fileConnection;
        block19: {
            block18: {
                FileConnection fileConnection2 = null;
                try {
                    fileConnection2 = (FileConnection)Connector.open((String)string.substring(0, string.lastIndexOf(47) + 1), (int)3);
                    if (!fileConnection2.exists()) {
                        fileConnection2.mkdir();
                    }
                }
                catch (Throwable throwable) {
                    fu.a(fileConnection2);
                    break block18;
                }
                fu.a(fileConnection2);
            }
            fileConnection = null;
            OutputStream outputStream = null;
            try {
                fileConnection = (FileConnection)Connector.open((String)string, (int)3);
                if (fileConnection.exists()) {
                    fileConnection.truncate(0L);
                } else {
                    fileConnection.create();
                }
                outputStream = fileConnection.openOutputStream();
                outputStream.write(byArray);
                outputStream.flush();
                if (outputStream == null) break block19;
            }
            catch (Throwable throwable) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    }
                    catch (Throwable throwable2) {}
                }
                fu.a(fileConnection);
                return false;
            }
            try {
                outputStream.close();
            }
            catch (Throwable throwable) {}
        }
        fu.a(fileConnection);
        return true;
    }

    public static String k() {
        String string = fu.j();
        return string.substring(0, string.lastIndexOf(47) + 1);
    }

    public static boolean b(String string, String string2) {
        try {
            return fu.a(string, string2.getBytes("UTF-8"));
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
                return;
            }
            catch (Throwable throwable) {}
        }
    }

    public static String d(String string) {
        String string2;
        InputStream inputStream;
        block6: {
            inputStream = null;
            inputStream = fu.class.getResourceAsStream(string);
            if (inputStream != null) break block6;
            fu.a(inputStream);
            return null;
        }
        try {
            int n2;
            StringBuffer stringBuffer = new StringBuffer();
            while ((n2 = inputStream.read()) != -1) {
                stringBuffer.append((char)n2);
            }
            string2 = stringBuffer.toString();
        }
        catch (Throwable throwable) {
            fu.a(inputStream);
            return null;
        }
        fu.a(inputStream);
        return string2;
    }

    public static String j() {
        String string;
        Enumeration enumeration;
        String string2 = null;
        try {
            enumeration = FileSystemRegistry.listRoots();
            while (enumeration.hasMoreElements()) {
                string = (String)enumeration.nextElement();
                if (!string.endsWith("/")) continue;
                string2 = string;
                break;
            }
        }
        catch (Throwable throwable) {}
        if (string2 == null) {
            return "file:///c/acc.txt";
        }
        FileConnection fc = null;
        try {
            fc = (FileConnection)Connector.open((String)("file:///" + string2 + "NST/"));
            if (!fc.exists()) {
                fc.mkdir();
            }
            string = "file:///" + string2 + "NST/acc.txt";
            return string;
        }
        catch (Throwable throwable) {
            String string3 = "file:///" + string2 + "acc.txt";
            return string3;
        }
        finally {
            fu.a(fc);
        }
    }

    private static void a(FileConnection fileConnection) {
        if (fileConnection != null) {
            try {
                fileConnection.close();
                return;
            }
            catch (Throwable throwable) {}
        }
    }
}

