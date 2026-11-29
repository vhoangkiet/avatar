package javax.microedition.lcdui;
public class List extends Displayable {
    public static final int EXCLUSIVE = 1;
    public static final int MULTIPLE = 2;
    public static final int IMPLICIT = 3;
    public static final Command SELECT_COMMAND = new Command("", Command.SCREEN, 0);
    public List(String title, int listType) {}
    public List(String title, int listType, String[] stringElements, Image[] imageElements) {}
    public int append(String stringPart, Image imagePart) { return 0; }
    public int getSelectedIndex() { return 0; }
    public void setSelectedIndex(int elementNum, boolean selected) {}
    public String getString(int elementNum) { return ""; }
    public int size() { return 0; }
    public boolean isSelected(int elementNum) { return false; }
    public void delete(int elementNum) {}
    public void deleteAll() {}
}
