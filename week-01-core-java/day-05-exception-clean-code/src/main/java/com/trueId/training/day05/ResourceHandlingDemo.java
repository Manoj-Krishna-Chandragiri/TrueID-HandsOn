package com.trueId.training.day05;

import java.io.BufferedReader;
import java.io.StringReader;
import java.io.IOException;

public class ResourceHandlingDemo {
    public static void main(String[] args) {
        String input="Employee payroll\nWeek one practice";
        try(BufferedReader reader=new BufferedReader(new StringReader(input))) {
            reader.lines().forEach(System.out::println);
        } catch(IOException exception) {
            throw new IllegalStateException("Could not read input",exception);
        }
    }
}
