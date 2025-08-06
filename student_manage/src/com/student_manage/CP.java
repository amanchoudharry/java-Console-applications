package com.student_manage;
import java.sql.Connection;
import java.sql.DriverManager;
//class for Connection Provider  for JDBC(CP)
public class CP {
    static Connection conn;
    //create conn
    public static Connection createConn(){
        try{
            //load driver
            //this can give Class not found exception , so it is put in try-catch Block
            Class.forName("com.mysql.cj.jdbc.Driver");
            //create the connection
            String url="jdbc:mysql://localhost:3306/jdbc_practice";
            String user="root";
            String password="root";
            conn = DriverManager.getConnection(url,user,password);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}
