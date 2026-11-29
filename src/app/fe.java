package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.wireless.messaging.Message
 *  javax.wireless.messaging.MessageConnection
 *  javax.wireless.messaging.TextMessage
 */
import javax.microedition.io.Connector;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class fe
implements Runnable {
    private final String fl;
    private final String fk;

    public fe(String string, String string2) {
        this.fk = string;
        this.fl = string2;
    }

    static {
    }

    @Override
    public final void run() {
        try {
            MessageConnection messageConnection = (MessageConnection)Connector.open((String)this.fk);
            TextMessage textMessage = (TextMessage)messageConnection.newMessage("text");
            textMessage.setAddress(this.fk);
            textMessage.setPayloadText(this.fl);
            messageConnection.send((Message)textMessage);
            fd.w(et.dm);
            return;
        }
        catch (Exception exception) {
            fd.w(et.dn);
            return;
        }
    }
}

