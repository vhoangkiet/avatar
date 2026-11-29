package javax.wireless.messaging;
import javax.microedition.io.Connection;
import java.io.IOException;
public interface MessageConnection extends Connection {
    String TEXT_MESSAGE = "text";
    String BINARY_MESSAGE = "binary";
    Message newMessage(String type);
    Message newMessage(String type, String addr);
    void send(Message msg) throws IOException;
    Message receive() throws IOException;
}
