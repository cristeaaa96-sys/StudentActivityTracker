/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.AttendanceRecord;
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
public class AttendanceDAO {
    
    public void addAttendance(AttendanceRecord record){
        String sql = "INSERT INTO attendance (course_name, date, present)VALUES(?,?,?)";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, record.getCourseName());
            pstmt.setString(2, record.getDate());
            pstmt.setInt(3, record.isPresent()? 1 : 0);
            
            pstmt.executeUpdate();
        }catch(Exception e){
            System.out.println("Error adding attendance: " + e.getMessage());
        }
    }
    
    public List<AttendanceRecord> getAllAttendance(){
        List<AttendanceRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM attendance";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()){
                
                while(rs.next()){
                    AttendanceRecord r = new AttendanceRecord();
                    r.setId(rs.getInt("id"));
                    r.setCourseName(rs.getString("course_name"));
                    r.setDate(rs.getString("date"));
                    r.setPresent(rs.getInt("present") == 1);
                    
                    records.add(r);
                }
            }catch (Exception e){
                System.out.println("Error fetching attendance: " + e.getMessage());
            }
        return records; 
    }
    
    public void deleteAttendance(int id){
        String sql = "DELETE FROM attendance WHERE id = ?";
        
        try(Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }catch (Exception e){
            System.out.println("Error deleting attendance: " + e.getMessage());
        }
    }
    
    public void updateAttendance(AttendanceRecord record){
        String sql = "UPDATE attendance SET course_name = ?, date = ?, present = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            
            pstmt.setString(1, record.getCourseName());
            pstmt.setString(2, record.getDate());
            pstmt.setInt(3, record.isPresent() ? 1 : 0);
            pstmt.setInt(4, record.getId());
            
            pstmt.executeUpdate();
        
        }catch(Exception e){
            System.out.println("Error updating attendance: " + e.getMessage());
        }
    }
    
    public double getAttendancePercentage(String courseName) {
    String sql = "SELECT COUNT(*) AS total, SUM(present) AS presents FROM attendance WHERE course_name = ?";
    
    try (Connection conn = DatabaseConnection.connect();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, courseName);
        ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            int total = rs.getInt("total");
            int presents = rs.getInt("presents");

            if (total == 0) {
                return 0.0;
            }

            return (presents * 100.0) / total;
        }
        
    } catch (Exception e) {
        System.out.println("Error calculating attendance percentage: " + e.getMessage());
    }
    
    return 0.0;
    }
}
