package se.bytebase;

import se.bytebase.caretaker.UndoManager;
import se.bytebase.originator.TextEditor;

public class Main {
  public static void main(String[] args) {
    TextEditor editor = new TextEditor();
    UndoManager manager = new UndoManager(editor);

    manager.save(); // Spara tomt initialtillstånd

    editor.type("Hej världen!");
    System.out.println("Efter type: " + editor);
    manager.save();

    editor.copy(4, 11); // Kopiera "världen"
    editor.moveCursor(editor.getText().length());
    editor.paste();
    System.out.println("Efter paste: " + editor);
    manager.save();

    editor.delete(0, 4); // Ta bort "Hej "
    System.out.println("Efter delete: " + editor);
    manager.save();

    System.out.println("\n--- Ångrar ---");
    manager.undo();
    System.out.println("Nu: " + editor);

    manager.undo();
    System.out.println("Nu: " + editor);

    System.out.println("\n--- Gör om ---");
    manager.redo();
    System.out.println("Nu: " + editor);
  }
}
