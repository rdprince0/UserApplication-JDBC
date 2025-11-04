package com.jspider.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDemo {
    public static void main(String[] args) {


        System.out.println("program starts....");
        String dbUrl= "jdbc:mysql://localhost:3306/newbd1";
        String username = "root";
        String password = "Root@123";
        try{
            //        establishing the connection to the database
            Connection connection= DriverManager.getConnection(dbUrl,username,password);
            System.out.println("connection established...");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println("unable to connect to database");
        }
        System.out.println("program ends....");
    }
}
