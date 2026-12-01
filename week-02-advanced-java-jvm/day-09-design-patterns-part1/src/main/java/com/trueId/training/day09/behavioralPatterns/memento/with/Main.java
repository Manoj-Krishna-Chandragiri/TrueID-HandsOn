package com.trueId.training.day09.behavioralPatterns.Memento.with;

// With Memento: the editor creates an opaque snapshot and restores it later.
class EditorMemento {
    private final String text;
    EditorMemento(String text) { this.text = text; }
    String getText() { return text; }
}

class TextEditor {
    private String text = "";
    void write(String text) { this.text = text; }
    EditorMemento save() { return new EditorMemento(text); }
    void restore(EditorMemento memento) { text = memento.getText(); }
    void show() { System.out.println(text); }
}

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.write("First version");
        EditorMemento snapshot = editor.save();
        editor.write("Changed text");
        editor.restore(snapshot);
        editor.show();
    }
}
