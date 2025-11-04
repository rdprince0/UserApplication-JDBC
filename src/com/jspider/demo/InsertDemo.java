package com.jspider.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDemo {
    public static void main(String [] args)
    {
        String dbUrl = "jdbc:mysql://localhost:3306/userapp";
        String username = "root";
        String password = "Root@123";
//        Connection establishing
        System.out.println("program starts....");
        try{
            Connection connection = DriverManager.getConnection(dbUrl,username,password);
            System.out.println("connection established");
            String sql= "insert into userapp.user (name,mobile,password) values ('Yuvraj', '7632827390' , 'rd080870')";
            Statement Statement = connection.createStatement();
            int rowEffected = Statement.executeUpdate(sql);
            System.out.println("row effected "+rowEffected);
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("unable to connect to database...");
        }
        System.out.println("program ends....");
    }
}

