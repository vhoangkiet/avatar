package javax.microedition.io.file;
import javax.microedition.io.StreamConnection;
import java.io.IOException;
import java.util.Enumeration;
public interface FileConnection extends StreamConnection {
    boolean exists();
    boolean isDirectory();
    void create() throws IOException;
    void mkdir() throws IOException;
    void delete() throws IOException;
    void rename(String newName) throws IOException;
    void truncate(long byteOffset) throws IOException;
    Enumeration list() throws IOException;
    Enumeration list(String filter, boolean includeHidden) throws IOException;
    long fileSize() throws IOException;
    long totalSize();
    long availableSize();
    String getURL();
    String getName();
    String getPath();
    void setReadable(boolean readable) throws IOException;
    void setWritable(boolean writable) throws IOException;
    void setHidden(boolean hidden) throws IOException;
}
