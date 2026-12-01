package com.trueId.training.day09.behavioralPatterns.Iterator.with;

// With Iterator: traversal is performed through a common interface.
import java.util.Iterator;
import java.util.List;

class NameCollection implements Iterable<String> {
    private final List<String> names = List.of("Asha", "Ravi", "Neha");
    public Iterator<String> iterator() { return names.iterator(); }
}

public class Main {
    public static void main(String[] args) {
        NameCollection collection = new NameCollection();
        for (String name : collection) {
            System.out.println(name);
        }
    }
}
