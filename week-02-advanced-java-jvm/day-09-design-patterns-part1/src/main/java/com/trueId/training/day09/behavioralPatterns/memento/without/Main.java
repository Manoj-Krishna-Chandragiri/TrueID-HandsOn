package com.trueId.training.day09.behavioralPatterns.Memento.without;

// Without Memento: external code must know and manage the object's state.
class TextEditor {
    String text = "";
}

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.text = "First version";
        String backup = editor.text; // Caller handles internal state.
        editor.text = "Changed text";
        editor.text = backup;
        System.out.println(editor.text);
    }
}
