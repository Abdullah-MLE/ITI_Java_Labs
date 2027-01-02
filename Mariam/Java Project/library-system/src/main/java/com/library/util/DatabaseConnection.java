package com.library.util;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    private static final String URL="jdbc:mysql://localhost:3306/library_system";
    private static final String USER="library_user";
    private static final String PASSWORD="mariam@sql";

    public static  Connection getConnection()throws SQLException{
         return DriverManager.getConnection(URL,USER,PASSWORD);
    }
    public static void main(String args[]){
        try(Connection connection=getConnection()){
         System.out.println("Database connected successfully!");
        }catch(SQLException e){
          System.out.println("Database connection failed!");
          e.printStackTrace();
        }
    }
}
