package se.bytebase;

import se.bytebase.originator.TextEditor;

// Goal: Refactor to use the Memento pattern
public class Main {
  public static void main(String[] args) {
    TextEditor editor = new TextEditor();

    editor.type("Hej världen!");
    System.out.println("Efter type: " + editor);

    editor.copy(4, 11);
    editor.moveCursor(editor.getText().length());
    editor.paste();
    System.out.println("Efter paste: " + editor);

    editor.delete(0, 4);
    System.out.println("Efter delete: " + editor);

    // TODO: Implement undo/redo using Memento pattern
  }
}
