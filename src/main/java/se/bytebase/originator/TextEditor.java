package se.bytebase.originator;

public class TextEditor {
  private StringBuilder text = new StringBuilder();
  private int cursorPosition = 0;
  private String clipboard = "";

  public void type(String input) {
    text.insert(cursorPosition, input);
    cursorPosition += input.length();
  }

  public void moveCursor(int position) {
    this.cursorPosition = Math.max(0, Math.min(position, text.length()));
  }

  public void copy(int start, int end) {
    clipboard = text.substring(start, Math.min(end, text.length()));
  }

  public void paste() {
    text.insert(cursorPosition, clipboard);
    cursorPosition += clipboard.length();
  }

  public void delete(int start, int end) {
    text.delete(start, Math.min(end, text.length()));
    cursorPosition = Math.min(cursorPosition, text.length());
  }

  public String getText() {
    return text.toString();
  }

  public int getCursor() {
    return cursorPosition;
  }

  @Override
  public String toString() {
    return "Text: '" + text + "' | Markör: " + cursorPosition + " | Urklipp: '" + clipboard + "'";
  }
}
