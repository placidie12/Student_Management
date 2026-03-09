package Dao;

import Database.DBConnection;
import Model.Course;

import java.sql.*;

public class CourseDAO {

    public void addCourse(Course course){

        String sql = "INSERT INTO courses(course_name,course_description) VALUES(?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,course.getCourseName());
            ps.setString(2,course.getDescription());

            ps.executeUpdate();

            System.out.println("Course added");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void getAllCourses(){

        String sql = "SELECT * FROM courses";

        try(Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+" "+
                                rs.getString("course_name")+" "+
                                rs.getString("course_description")
                );
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void deleteCourse(int id){

        String sql = "DELETE FROM courses WHERE id=?";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);
            ps.executeUpdate();

            System.out.println("Course deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}