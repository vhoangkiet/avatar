package javax.microedition.lcdui;
public abstract class Item {
    public static final int LAYOUT_DEFAULT = 0;
    public void setLabel(String label) {}
    public String getLabel() { return null; }
    public void addCommand(Command cmd) {}
    public void setDefaultCommand(Command cmd) {}
}
