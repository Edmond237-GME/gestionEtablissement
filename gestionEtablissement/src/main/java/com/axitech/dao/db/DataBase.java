package com.axitech.dao.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBase {
    private String url = "jdbc:mysql://localhost:3306/gestion_etablissement";
    private String username = "root";
    private String password = "root";
    
    private Connection connection;
    
    public DataBase() {
        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connexion a la bd réussie");
        } catch (Exception e) {
            System.out.println("erreur de connexion a la bd :" + e.getMessage());
        }
    }
    
    public Connection getConnection() {
        return connection;
    }
}