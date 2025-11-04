package com.jspider.demo;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSet;
public class Login {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/userapp";
    private static final String username = "root";
    private static final String password = "Root@123";
    static final Scanner sc = new Scanner(System.in);
    static String user,pass;
    static String sql;
    public static void input()
    {
        System.out.println("Enter username");
        user = sc.nextLine();
        System.out.println("Enter password");
        pass = sc.next();
        sql = "select * from userapp.user where name = ? and password = ?";
    }
    public static void loginuser()
    {
        System.out.println("Program start.....");
        try{
            Connection connection = DriverManager.getConnection(dbUrl,username,password);
            System.out.println("Connection Established.....");
            input();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,user);
            preparedStatement.setString(2,pass);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next())
            {
                System.out.println("user login successful");
                int userId = resultSet.getInt("userid");
                String userName = resultSet.getString("name");
                String userMob = resultSet.getString("mobile");
                String userPass = resultSet.getString("password");
                System.out.println(userId+" "+userName+" "+userMob+" "+userPass);
            }
            else {
                System.out.println("username or password is incrroect");
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println("Unable to connect database");
        }

    }
    public static void main(String [] args)
    {
        loginuser();
    }
}
