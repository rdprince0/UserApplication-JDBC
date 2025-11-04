package com.jspider.demo;
import java.sql.*;
import java.util.Scanner;

public class ResultDemo {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/userapp";
    private static final String username = "root";
    private static final String password = "Root@123";
    public static void getUser()
    {
        System.out.println("Program Starts.......");
        String sql = "select * from userapp.user";

        try{
            Connection Connection = DriverManager.getConnection(dbUrl, username, password);
            System.out.println("Connected to database successfully");
            Statement statement = Connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            boolean b1 = resultSet.next();
//            System.out.println(b1);
            int userid= resultSet.getInt("userid");
            String name = resultSet.getString("name");
            String mobile = resultSet.getString("mobile");
            String pass = resultSet.getString("password");
            System.out.println(userid+" "+name+" "+mobile+" "+pass);

            resultSet.next();
            resultSet.getString("name");
            resultSet.getString("mobile");
            resultSet.getString("password");
            System.out.println(userid+" "+name+" "+mobile+" "+pass);
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("Unable to connect to database");
        }
        System.out.println("Program Ends.......");
    }
    public static void getUser1()
    {
        String sql = "select * from userapp.user";

        try {
            Connection Connection = DriverManager.getConnection(dbUrl, username, password);
            System.out.println("Connected to database successfully");
            Statement statement = Connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next())
            {
                int userid= resultSet.getInt("userid");
                String name = resultSet.getString("name");
                String mobile = resultSet.getString("mobile");
                String pass = resultSet.getString("password");
                System.out.println(userid+" "+name+" "+mobile+" "+pass);
            }
        }
        catch(SQLException e)
            {
            e.printStackTrace();
            System.out.println("Unable to connect to database");
            }
    }
    public static void getUser2()
    {
        System.out.println("Programs starts.........");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter mobile no:");
        String mobile = sc.next();
        String sql = "select * from userapp.user where mobile = ?";
        try{
            Connection connection = DriverManager.getConnection(dbUrl,username, password);
            System.out.println("Connected to database successfully");
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, mobile);
            ResultSet resultSet = preparedStatement.executeQuery();
           if(resultSet.next())
           {
               int i = resultSet.getInt("userid");
               String n = resultSet.getString("name");
               String m = resultSet.getString("mobile");
               String pass = resultSet.getString("password");
               System.out.println(i+" "+n+" "+m+" "+pass);
           }
           else{
               System.out.println("No such mobile number");
           }


        }
        catch(SQLException e)
            {
            e.printStackTrace();
            System.out.println("Unable to connect to database");
            }
        System.out.println("Programs ends.....");
    }
    public static void main(String[] args) {
//        getUser();
//        getUser1();
        getUser2();
    }
}
