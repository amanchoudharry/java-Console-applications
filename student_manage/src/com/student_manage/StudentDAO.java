package com.student_manage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public static boolean insertStudentToDB(Student st){
        int rowsAffected=0;

      //JDBC code...
        try{
            Connection con = CP.createConn();
            String q = "insert into student_manage(sName,sPhone,sCity) values(?,?,?)";
            // As it is Dynamic Query -> has ?
//            PreparedStatement
//            Connection has a method that give object of prepared statement
            PreparedStatement pstmt = con.prepareStatement(q);
//            it has incomplete query -> ????
            //one by one assign values to the parameters (?'s)

            //set value of parameter
            pstmt.setString(1,st.getStName());      //setDATATYPE(x,y) - setInt(),setString() & x -> index of parameter (?) and y-> value of parameter
            pstmt.setString(2,st.getStPhone());
            pstmt.setString(3,st.getStCity());

            //Execute query
            rowsAffected =  pstmt.executeUpdate();//agar kabhi bhi query data nhi laa rhi ho aur Insert ki query hai aur data expext nhi kr rhe ho to update wala method likhenge execute.Upadate
            // pstmt.executeUpdate returns number of rows inserted

        }
        catch (Exception e){
            e.printStackTrace();
        }
        return rowsAffected>0;
    }

    public static boolean deleteFromDB(int id) {
        int rowsAffected =0;
        try{
            Connection con = CP.createConn();
            String q = "delete from student_manage where sId=?";

            PreparedStatement pstmt = con.prepareStatement(q);
            pstmt.setInt(1,id);
            //execute
            rowsAffected=pstmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rowsAffected>0;
    }

    public static List<Student> displayStudent() {
        ResultSet rs = null;
        List<Student> dataList= new ArrayList<>();
        try{
            Connection con = CP.createConn();
            String q= "select * from student_manage";

            PreparedStatement pstmt = con.prepareStatement(q);
            rs =pstmt.executeQuery(); //executeQuery() returns a ResultSet (a table-like object).

            while(rs.next()){
                int id =rs.getInt("sId");
                String name = rs.getString("sName");
                String phone = rs.getString("sPhone");
                String city = rs.getString("sCity");

                Student st = new Student(id,name,phone,city);
                dataList.add(st);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dataList;
    }

    public static boolean updateStudent(int id,String name,String phone,String city) {
        int rowsAffected =0;
        try{
            Connection conn = CP.createConn();
            String q = "UPDATE   student_manage   SET   sName   = ?,   sPhone   = ?,   sCity   = ? WHERE (  sID   = ?)";

            PreparedStatement pstmt = conn.prepareStatement(q);
            pstmt.setString(1,name);
            pstmt.setString(2,phone);
            pstmt.setString(3,city);
            pstmt.setInt(4,id);

            rowsAffected=pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowsAffected>0;
    }
}
