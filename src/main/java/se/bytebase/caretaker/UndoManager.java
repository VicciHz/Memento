
package se.bytebase.caretaker;

import java.util.ArrayDeque;
import java.util.Deque;

import se.bytebase.originator.EditorMemento;
import se.bytebase.originator.TextEditor;

public class UndoManager {
  private final Deque<EditorMemento> history = new ArrayDeque<>();
  private final Deque<EditorMemento> redoStack = new ArrayDeque<>();
  private final TextEditor editor;

  public UndoManager(TextEditor editor) {
    this.editor = editor;
  }

  public void save() {
    EditorMemento snapshot = editor.save();
    history.push(snapshot);
    redoStack.clear(); // Ny åtgärd rensar redo-historiken
    System.out.println("💾 Sparade: " + snapshot);
  }

  public void undo() {
    if (history.isEmpty()) {
      System.out.println("↩️  Inget att ångra.");
      return;
    }
    redoStack.push(editor.save()); // Spara nuläget för redo
    EditorMemento previous = history.pop();
    editor.restore(previous);
    System.out.println("↩️  Ångrade till: " + previous);
  }

  public void redo() {
    if (redoStack.isEmpty()) {
      System.out.println("↪️  Inget att göra om.");
      return;
    }
    history.push(editor.save());
    EditorMemento next = redoStack.pop();
    editor.restore(next);
    System.out.println("↪️  Gjorde om till: " + next);
  }
}
