package se.bytebase;

import se.bytebase.originator.TextEditor;

// TODO: No undo/redo functionality yet.
// Create an EditorMemento that stores text, cursor position and clipboard.
// Add save() and restore() to TextEditor.
// Create an UndoManager that keeps history and can undo/redo.
// BONUS: Add a peek/timestamp feature to see when a snapshot was saved.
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
  }
}
