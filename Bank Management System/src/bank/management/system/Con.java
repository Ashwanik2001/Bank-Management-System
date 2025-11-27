package bank.management.system;

import  java.sql.*;
public class Con {
    Connection connection;

    Statement statement;
    public Con() {
        try {
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3307/bankSystem","root","Ashwani@2001");
            statement=connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}