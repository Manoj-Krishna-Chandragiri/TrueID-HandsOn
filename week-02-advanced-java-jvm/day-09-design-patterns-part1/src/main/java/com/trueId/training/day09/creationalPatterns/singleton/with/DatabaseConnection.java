
package com.trueId.training.day09.creationalPatterns.singleton.with;

public class DatabaseConnection {

    private static final DatabaseConnection instance = new DatabaseConnection();

    private DatabaseConnection() {
        System.out.println("Database object created");
    }

    public static DatabaseConnection getInstance() {
        return instance;
    }

    public void connect() {
        System.out.println("Connected to database");
    }
}
