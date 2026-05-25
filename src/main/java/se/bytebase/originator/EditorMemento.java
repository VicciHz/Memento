package se.bytebase.originator;

public final class EditorMemento {
  private final String text;
  private final int cursorPosition;
  private final String clipboard;
  private final long timestamp;

  // Bara Originator (Editor) skapar och läser Mementos
  EditorMemento(String text, int cursorPosition, String clipboard) {
    this.text = text;
    this.cursorPosition = cursorPosition;
    this.clipboard = clipboard;
    this.timestamp = System.currentTimeMillis();
  }

  String getText() {
    return text;
  }

  int getCursorPosition() {
    return cursorPosition;
  }

  String getClipboard() {
    return clipboard;
  }

  @Override
  public String toString() {
    String preview = text.length() > 20 ? text.substring(0, 20) + "..." : text;
    return "Snapshot['" + preview + "' pos=" + cursorPosition + "]";
  }
}
