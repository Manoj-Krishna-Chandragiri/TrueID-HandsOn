package com.trueId.training.day09.behavioralPatterns.Iterator.without;

// Without Iterator: client code depends on the collection's internal storage.
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Asha", "Ravi", "Neha"));
        // Client chooses index-based traversal, which assumes list-like storage.
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }
    }
}
