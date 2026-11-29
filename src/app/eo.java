package app;
/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.media.Manager
 *  javax.microedition.media.MediaException
 *  javax.microedition.media.Player
 *  javax.microedition.media.control.VolumeControl
 */
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class eo {
    private Vector S;
    int ac = -1;
    private Player var_javax_microedition_media_Player_a;
    public static eo var_eo_a;
    private int ad;
    private Vector aC;

    static {
        var_eo_a = new eo();
    }

    public final void b(String string, byte by2) {
        if (this.ac != 0) {
            eG eG2 = new eG(this, by2);
            if (this.ac == 1) {
                eG2.aT();
                return;
            }
            Vector<G> vector = new Vector<G>();
            if (dp.aE) {
                dK.a().ar(dK.a().fv / 10);
                eG2.aT();
                return;
            }
            vector.addElement(new G(et.v[1], new eF(this, eG2)));
            vector.addElement(new G(et.v[2], new eE(this, eG2)));
            vector.addElement(new G(et.aq, new eK(this)));
            vector.addElement(new G(et.v[0], new eJ(this, eG2)));
            fd.a(string, vector);
        }
    }

    public final void aI(int n2) {
        if (this.var_javax_microedition_media_Player_a != null && this.var_javax_microedition_media_Player_a.getState() != 0) {
            try {
                if (n2 > 0) {
                    this.var_javax_microedition_media_Player_a.start();
                    ((VolumeControl)this.var_javax_microedition_media_Player_a.getControl("VolumeControl")).setLevel(n2 * 20);
                } else {
                    this.var_javax_microedition_media_Player_a.stop();
                }
            }
            catch (MediaException mediaException) {
                mediaException.printStackTrace();
            }
        }
        this.ad = n2;
    }

    static Vector a(eo eo2) {
        return eo2.S;
    }

    public final void o(byte[] byArray) {
        this.dQ();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            this.var_javax_microedition_media_Player_a = Manager.createPlayer((InputStream)byteArrayInputStream, (String)"audio/midi");
            this.var_javax_microedition_media_Player_a.setLoopCount(1);
            byteArrayInputStream.close();
            if (this.ad > 0) {
                this.var_javax_microedition_media_Player_a.start();
                ((VolumeControl)this.var_javax_microedition_media_Player_a.getControl("VolumeControl")).setLevel(this.ad * 20);
                return;
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void a(byte[] byArray, byte by2) {
        if (this.S == null) {
            this.S = new Vector();
            this.aC = new Vector();
        }
        try {
            this.aC.addElement(String.valueOf(by2));
            this.S.addElement(byArray);
            var_eo_a.o(byArray);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final int c(String string) {
        if (this.aC == null) {
            this.aC = new Vector();
        }
        for (int i2 = 0; i2 < this.aC.size(); ++i2) {
            if (!((String)this.aC.elementAt(i2)).equals(string)) continue;
            return i2;
        }
        return -1;
    }

    public final void dQ() {
        if (this.var_javax_microedition_media_Player_a != null) {
            if (this.var_javax_microedition_media_Player_a.getState() == 400) {
                try {
                    this.var_javax_microedition_media_Player_a.stop();
                }
                catch (MediaException mediaException) {
                    mediaException.printStackTrace();
                }
            }
            this.var_javax_microedition_media_Player_a.close();
        }
    }
}

