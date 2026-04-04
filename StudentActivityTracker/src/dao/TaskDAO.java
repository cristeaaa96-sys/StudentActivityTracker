/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.TaskItem;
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
public class TaskDAO {
    
    public void addTask(TaskItem task){
        String sql = "INSERT INTO tasks(title, course_name, type, deadline, status) VALUES (?,?,?,?,?)";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getCourseName());
            pstmt.setString(3, task.getType());
            pstmt.setString(4, task.getDeadline());
            pstmt.setString(5, task.getStatus());
            
            pstmt.executeUpdate();
        }catch(Exception e){
            System.out.println("Error adding task. " + e.getMessage());
        }
    }
    public List<TaskItem> getAllTasks(){
        List<TaskItem> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){
            
            while(rs.next()){
                TaskItem t = new TaskItem();
                t.setId(rs.getInt("id"));
                t.setTitle(rs.getString("title"));
                t.setCourseName(rs.getString("course_name"));
                t.setType(rs.getString("type"));
                t.setDeadline(rs.getString("deadline"));
                t.setStatus(rs.getString("status"));
                
                tasks.add(t);
            }
        }catch(Exception e){
            System.out.println("Error fetching tasks: " + e.getMessage());
        }
        return tasks;
    }
    
   public void deleteTask(int id){
       String sql = "DELETE FROM tasks WHERE id =?";
       
       try (Connection conn = DatabaseConnection.connect();
           PreparedStatement pstmt = conn.prepareStatement(sql)) {
               
               pstmt.setInt(1,id);
               pstmt.executeUpdate();
           }catch (Exception e){
                   System.out.println("Error deleting task: " + e.getMessage());
                   }
   }
   
   public void updateTask(TaskItem task){
       String sql = "UPDATE tasks SET title = ?, course_name = ?, type = ?, deadline = ?, status = ? WHERE id =?";
       
       try (Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getCourseName());
            pstmt.setString(3, task.getType());
            pstmt.setString(4, task.getDeadline());
            pstmt.setString(5, task.getStatus());
            pstmt.setInt(6, task.getId());

            pstmt.executeUpdate();
       }catch (Exception e){
           System.out.println("Error updating tasks: " + e.getMessage());
       }
   }
}