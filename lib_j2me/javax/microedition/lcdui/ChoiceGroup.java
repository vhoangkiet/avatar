package javax.microedition.lcdui;
public class ChoiceGroup extends Item {
    public static final int EXCLUSIVE = 1;
    public static final int MULTIPLE = 2;
    public static final int IMPLICIT = 3;
    public static final int POPUP = 4;
    public ChoiceGroup(String label, int choiceType) {}
    public ChoiceGroup(String label, int choiceType, String[] stringElements, Image[] imageElements) {}
    public int append(String stringPart, Image imagePart) { return 0; }
    public int getSelectedIndex() { return 0; }
    public void setSelectedIndex(int elementNum, boolean selected) {}
    public boolean isSelected(int elementNum) { return false; }
    public int getSelectedFlags(boolean[] selectedArray_return) { return 0; }
    public void setSelectedFlags(boolean[] selectedArray) {}
    public int size() { return 0; }
    public String getString(int elementNum) { return ""; }
}
