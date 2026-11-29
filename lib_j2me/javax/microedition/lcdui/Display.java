package javax.microedition.lcdui;
import javax.microedition.midlet.MIDlet;
public class Display {
    public static Display getDisplay(MIDlet m) { return new Display(); }
    public void setCurrent(Displayable nextDisplayable) {}
    public void setCurrent(Alert alert, Displayable nextDisplayable) {}
    public Displayable getCurrent() { return null; }
    public boolean vibrate(int duration) { return false; }
}
