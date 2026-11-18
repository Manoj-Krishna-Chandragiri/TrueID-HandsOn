
package com.trueId.training.day09.creationalPatterns.singleton.with;

public class Main {

    public static void main(String[] args) {

        DatabaseConnection db1 = DatabaseConnection.getInstance();

        DatabaseConnection db2 = DatabaseConnection.getInstance();

        DatabaseConnection db3 = DatabaseConnection.getInstance();

        db1.connect();
        db2.connect();
        db3.connect();

        System.out.println(db1 == db2);
        System.out.println(db2 == db3);
    }
}
