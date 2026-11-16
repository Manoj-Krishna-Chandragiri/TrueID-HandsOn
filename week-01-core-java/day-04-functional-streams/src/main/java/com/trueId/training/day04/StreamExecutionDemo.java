package com.trueId.training.day04;

import java.util.List;

public class StreamExecutionDemo {
    public static void main(String[] args) {
        List<String> names = List.of("Bob", "Manoj", "SriRam", "Vinay");
        System.out.println("=== PIPELINE DEFINED (NOT EXECUTED YET) ===");
        var filteredStream = names.stream().filter(name -> {
                System.out.println("  -> [Filter] Checking: " + name);
                return name.length()>3;
        }).map(name->{
                System.out.println("  -> [Map] Uppercasing: " + name);
                return name.toUpperCase();
        });
        System.out.println("=== READY TO TRIGGER TERMINAL OPERATION ===");
        String firstMatch = filteredStream.findFirst().orElse("None");
        System.out.println("Result: " + firstMatch);
    }
}