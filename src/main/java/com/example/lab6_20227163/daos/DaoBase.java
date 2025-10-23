package com.example.lab6_20227163.daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class DaoBase {
    
    protected static final String URL = "jdbc:mysql://localhost:3306/libreria?useSSL=false&serverTimezone=UTC";
    protected static final String USER = "root";
    protected static final String PASSWORD = "root";
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    
    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public abstract boolean crear(Object objeto);
    
    public abstract boolean eliminar(int id);
}
