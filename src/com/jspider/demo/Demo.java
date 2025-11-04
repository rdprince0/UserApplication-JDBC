package com.jspider.demo;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class Demo {

    static final Scanner  sc = new Scanner(System.in);
    static final String dbUrl = "jdbc:mysql://localhost:3306/userapp";
    static final String username = "root";
    static final String password = "Root@123";
    public static void addUser()
    {

      System.out.println("Enter name:");
      String name = sc.nextLine();
      System.out.println("Enter mobile number:");
      String mobile = sc.next();
      System.out.println("Enter password:");
      String pass = sc.next();

        String sql = "insert into userapp.user (name,mobile,password) values ("+"'"+name+"'"+",'"+mobile+"',"+"'"+pass+"'"+");";
        try{
            Connection connection = DriverManager.getConnection(dbUrl,username,password);
            System.out.println("Connection Established");
            Statement statement = connection.createStatement();
            int rowsEffected = statement.executeUpdate(sql);
            System.out.println(rowsEffected+" rows affected");
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("Unable to establish connection");
        }
        }

    public static void addUser2()
    {

        System.out.println("enter the name of the user");
        String name = sc.nextLine();
        System.out.println("enter the mobile of the user");
        String mobile = sc.next();
        System.out.println("enter the password of the user");
        String pass = sc.next();
        String sql = "insert into userapp.user (name,mobile,password) values (?,?,?)";
        try{
            Connection connection = DriverManager.getConnection(dbUrl,username,password);
            System.out.println("connection established");
            PreparedStatement  ps = connection.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, mobile);
            ps.setString(3, pass);
            int rowEffected = ps.executeUpdate();
            System.out.println("row effected :"+rowEffected);
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("unable to establish connection");
        }

    }
    public static void updateUser() {
        System.out.println("enter current mobile number");
        String currentMobile = sc.next();
        System.out.println("Enter new mobile number");
        String newMobile = sc.next();

        String updateSql = "update userapp.user set mobile = ? where mobile = ? ";
        try {
            Connection connection = DriverManager.getConnection(dbUrl, username, password);
            System.out.println("connection established");
            PreparedStatement ps = connection.prepareStatement(updateSql);
            ps.setString(1, newMobile);
            ps.setString(2, currentMobile);
            int rowsEffected = ps.executeUpdate();
            System.out.println("rows effected :" + rowsEffected);
        } catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println("unable to establish connection");
        }
    }

    public static void main(String [] args)
    {

        System.out.println("Program starts....");
//        addUser();
//        addUser2();
        updateUser();
        System.out.println("Program ends....");
    }
}
