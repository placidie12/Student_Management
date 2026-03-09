package Dao;

import Database.DBConnection;

import java.sql.*;

public class MarksDAO {

    public void addMark(int studentId, int courseId, float marks){

        String sql = "INSERT INTO marks(student_id,course_id,marks) VALUES(?,?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);
            ps.setFloat(3,marks);

            ps.executeUpdate();

            System.out.println("Mark added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void viewStudentMarks(int studentId){

        String sql = "SELECT * FROM marks WHERE student_id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,studentId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                System.out.println(
                        "Student: "+rs.getInt("student_id")+
                                " Course: "+rs.getInt("course_id")+
                                " Marks: "+rs.getFloat("marks")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteMark(int studentId,int courseId){

        String sql = "DELETE FROM marks WHERE student_id=? AND course_id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);

            ps.executeUpdate();

            System.out.println("Mark deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
