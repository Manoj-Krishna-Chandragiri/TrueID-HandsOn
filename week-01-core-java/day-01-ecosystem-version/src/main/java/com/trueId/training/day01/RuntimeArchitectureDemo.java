package com.trueId.training.day01;

public class RuntimeArchitectureDemo {
    public static void main(String[] args) {
        System.out.println("Java version: "+Runtime.version());
        System.out.println("Java home: "+System.getProperty("java.home"));
        System.out.println("JVM: "+System.getProperty("java.vm.name"));
        System.out.println("OS: "+System.getProperty("os.name"));
    }
}
