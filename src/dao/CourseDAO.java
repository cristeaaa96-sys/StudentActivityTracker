/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Course;
import util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP Elitebook 850 G3
 */
public class CourseDAO {
    public void addCourse(Course course){
        String sql = "INSERT INTO courses(name, type, day_of_week, start_time, end_time) VALUES(?,?,?,?,?)";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, course.getName());
            pstmt.setString(2, course.getType());
            pstmt.setString(3, course.getDayOfWeek());
            pstmt.setString(4, course.getStartTime());
            pstmt.setString(5, course.getEndTime());
            
            pstmt.executeUpdate();
        } catch(Exception e){
            System.out.println("Error adding course: " + e.getMessage());
        }
    }
    
    public void deleteCourse(int id){
        String sql = "DELETE FROM courses WHERE id = ?";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }catch(Exception e){
            System.out.println("Error deleting course: " + e.getMessage());
        }
    }
    
    public void updateCourse(Course course){
        String sql = "UPDATE courses SET name = ?, type = ?, day_of_week = ?, start_time = ?, end_time= ? WHERE id = ?";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, course.getName());
            pstmt.setString(2, course.getType());
            pstmt.setString(3, course.getDayOfWeek());
            pstmt.setString(4, course.getStartTime());
            pstmt.setString(5, course.getEndTime());
            pstmt.setInt(6, course.getId());
            
            pstmt.executeUpdate();
        } catch(Exception e){
          System.out.println("Error updating course: " + e.getMessage());  
        }
    }
   
    public List<Course> getAllCourses(){
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        
        try(Connection conn = DatabaseConnection.connect(); 
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){
                
                while(rs.next()){
                    Course c = new Course();
                    c.setId(rs.getInt("id"));
                    c.setName(rs.getString("name"));
                    c.setType(rs.getString("type"));
                    c.setDayOfWeek(rs.getString("day_of_week"));
                    c.setStartTime(rs.getString("start_time"));
                    c.setEndTime(rs.getString("end_time"));
                    
                    courses.add(c);
                }
      } catch (Exception e){
            System.out.println("Error fetching courses: " + e.getMessage());
            }
      return courses;
    }
}
