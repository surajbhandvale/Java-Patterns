package com.creational;

/**
 * Singleton class that ensures only one instance is created.
 * e.g., a configuration manager, logging service, or database connection pool.
 *  AppConfig, Logger, DatabaseConnectionPool, CacheManager, ThreadPoolManager, etc.
 */
public class Singletone {
    private static Singletone instance;

    private Singletone() {
        // Private constructor to prevent instantiation
    }

    public static synchronized Singletone getInstance() {
        if (instance == null) {
            instance = new Singletone();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }

}
