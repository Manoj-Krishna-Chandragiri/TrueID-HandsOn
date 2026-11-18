
package com.trueId.training.day09.creationalPatterns.singleton.without;

class DatabaseConnection {

    public DatabaseConnection() {
        System.out.println("Database object created");
    }

    public void connect() {
        System.out.println("Connected to database");
    }
}

public class Main {

    public static void main(String[] args) {

        DatabaseConnection db1 = new DatabaseConnection();
        DatabaseConnection db2 = new DatabaseConnection();
        DatabaseConnection db3 = new DatabaseConnection();

        db1.connect();
        db2.connect();
        db3.connect();

        System.out.println(db1 == db2);
        System.out.println(db2 == db3);
    }
}
