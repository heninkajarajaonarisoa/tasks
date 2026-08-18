package org.example.tasksspring.databaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class databaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/tasksspring";
    private static final String USER = "postgres";
    private static final String PASSWORD = "ubuntu";

    private static Connection connection = null;

    public databaseConnection() {
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion à la base de données !");
            e.printStackTrace();
        }
        return connection;
    }
}
