package com.jspider.demo;
import java.util.Scanner;
import java.sql.*;
public class Options {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/userapp";
    private static final String username = "root";
    private static final String password = "Root@123";
    static final Scanner sc = new Scanner(System.in);
    private static String userName,userMobile,userPassword,sql;
    private static Connection connection;
    private static PreparedStatement preStatement;
    private static ResultSet resultSet;
    private static int rowEffected;

//    Connection Method......................................................
    public static void setConnection()
    {

       try{
           connection = DriverManager.getConnection(dbUrl,username,password);
           System.out.println("connection Established");
       }
       catch(SQLException e)
       {
           e.printStackTrace();
           System.out.println("Unable to established connection");
       }
    }

//    PreparedStatement Method..............................................
    public static void stmt()
    {
        try
        {
            preStatement = connection.prepareStatement(sql);
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("Something went wrong in Statement");
        }

    }
//    Close all connections
    public static void closeConnection()
    {
        try{
            if(resultSet!=null) resultSet.close();
            if(preStatement!=null) preStatement.close();
            if(connection!=null) connection.close();
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("error while closing all connections");
        }
    }

// Create User....................................................................
    public static void createUser()
    {

        try
        {
            setConnection();
            System.out.println("Enter username");
            userName = sc.nextLine();
            System.out.println("Enter mobile number");
            userMobile = sc.next();
            System.out.println("Enter password");
            userPassword = sc.next();
            sql = "insert into userapp.user (name,mobile,password) values (?,?,?)";
            stmt();
            preStatement.setString(1,userName);
            preStatement.setString(2,userMobile);
            preStatement.setString(3,userPassword);
             rowEffected = preStatement.executeUpdate();
            if(rowEffected > 0)
            {
                System.out.println("User created successfully");
            }
            else {
                System.out.println("user already exists");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("Something went wrong in execution time");
        }
        finally {
            closeConnection();
        }

    }

//    Delete User....................................................
    public static void deleteUser()
    {

        try{
            setConnection();
            System.out.println("Enter userMobile number which you want to detele");
            userMobile = sc.next();
            sql = "delete from userapp.user where mobile = ?";
            stmt();
            preStatement.setString(1,userMobile);
            rowEffected = preStatement.executeUpdate();
            if(rowEffected > 0)
            {
                System.out.println("User deleted successfully");
            }
            else {
                System.out.println("user not exists");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("Something went wrong in execution time");
        }
        finally {
            closeConnection();
        }

    }

//    Update User.....................................................................
    public static void updateUser()
    {
        setConnection();
        String current;
        System.out.println("What do you want to update ?");
        System.out.println("1. Name");
        System.out.println("2. Mobile Number");
        System.out.println("3. Password");
        System.out.print("Enter choice : ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:

                try {
                    sc.nextLine();
                    System.out.println("Enter current name");
                    current = sc.nextLine();
                    System.out.println("Enter new name");
                    userName = sc.nextLine();
                    sql = "update userapp.user set name = ? where name = ?";
                    stmt();
                    preStatement.setString(1, userName);
                    preStatement.setString(2, current);
                    rowEffected = preStatement.executeUpdate();
                    if (rowEffected > 0)
                        System.out.println("User modified successfully");
                    else
                        System.out.println("user not exists");
                } catch (SQLException e) {
                    e.printStackTrace();
                    System.out.println("Someting went wrong in execution time");
                }
                finally {
                    closeConnection();
                }

                break;
            case 2:

                try {
                    System.out.println("Enter current mobile number");
                    current = sc.next();
                    System.out.println("Enter new mobile number");
                    userMobile = sc.next();
                    sql = "update userapp.user set mobile = ? where mobile = ?";
                    stmt();
                    preStatement.setString(1, userMobile);
                    preStatement.setString(2, current);
                    rowEffected = preStatement.executeUpdate();
                    if (rowEffected > 0)
                        System.out.println("User modified successfully");
                    else
                        System.out.println("user not exists");
                } catch (SQLException e) {
                    e.printStackTrace();
                    System.out.println("User not exixts");
                }
                finally {
                    closeConnection();
                }

                break;

            case 3:
                System.out.println("Enter mobile number");
                userMobile = sc.next();
                System.out.println("Enter curent password");
                userPassword = sc.next();
                System.out.println("Enter new password");
                current = sc.next();
                sql = "update userapp.user set password = ? where mobile = ? and password = ?";
                stmt();

                try {
                    preStatement.setString(1, current);
                    preStatement.setString(2, userMobile);
                    preStatement.setString(3, userPassword);
                    rowEffected = preStatement.executeUpdate();
                    if (rowEffected  > 0)
                        System.out.println("User modified successfully");
                    else
                        System.out.println("user not exists");
                } catch (SQLException e) {
                    e.printStackTrace();
                    System.out.println("Something went wrong in execution time");
                }
                finally {
                    closeConnection();
                }
                break;
            default:
                System.out.println("Wrong choice");
        }
    }

//    Find User......................................................
    public static void findUser()
    {
        setConnection();

        try
        {
            System.out.println("Enter mobile number");
            userMobile = sc.nextLine();
            System.out.println("Enter password");
            userPassword = sc.nextLine();
            sql = "select * from userapp.user where mobile = ? and password = ?";
            stmt();
            preStatement.setString(1,userMobile);
            preStatement.setString(2,userPassword);
            resultSet = preStatement.executeQuery();
            if(resultSet.next())
            {
                int userId = resultSet.getInt("userid");
                String name = resultSet.getString("name");
                String mobile = resultSet.getString("mobile");
                String password = resultSet.getString("password");
                System.out.println("userId = "+userId+" | "+ "UserName = "+name+" | "+" Mobile number = "+mobile+" | "+ "Password = "+password);
            }
            else{
                System.out.println("User not exists");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
            System.out.println("Something went wrong in execution time");
        }
        finally {
            closeConnection();
        }
    }

//    Menu Method

    public static void menu()
    {
        char c;
       do{
           System.out.println("Select an option");
           System.out.println("1. Create user");
           System.out.println("2. Update user");
           System.out.println("3. Delete user");
           System.out.println("4. login user");
           System.out.println("5. exit");
           System.out.print("Enter your choice : ");
           int choice = sc.nextInt();
           sc.nextLine();
           switch(choice)
           {
               case 1 -> createUser();
               case 2 -> updateUser();
               case 3 -> deleteUser();
               case 4 -> findUser();
               case 5 -> {
                   sc.close();
                   System.out.println("program terminated.............................");
                   return;
               }
               default -> System.out.println("Wrong choice");
           }
           System.out.println("If you want to continue press (Y | y) otherwise press any key");
           c = sc.next().charAt(0);
       }while(c == 'Y' || c == 'y');
    }


    public static void main(String [] args)
    {
        menu();
    }
}
