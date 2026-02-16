package org.example.Database_Connection;

import java.security.spec.ECField;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnect {


    private  static  final String url="jdbc:mysql://localhost:3306/doctor_appointment_system";
    private  static  final  String password="kkr2025";
    private  static  final  String username="root";

  private static  Connection connection;

  public  static  Connection getConnection(){

      try {
          if(connection==null||connection.isClosed()){
              connection=DriverManager.getConnection(url,username,password);
              System.out.println("database conneted succesfully");
          }
      }catch (SQLException e){
          e.printStackTrace();
      }
      return connection;
  }



}
