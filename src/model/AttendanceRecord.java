/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP Elitebook 850 G3
 */
public class AttendanceRecord {
    private int id;
    private String courseName;
    private String date;
    private boolean present;
    
    public AttendanceRecord(){
    }
    
    public AttendanceRecord(String courseName, String date, boolean present){
        this.courseName = courseName;
        this.date = date;
        this.present = present;
    }
    
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id= id;
    }
    
    public String getCourseName(){
        return courseName;
    }
    
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    
    public String getDate(){
        return date;
    }
    
    public void setDate(String date){
        this.date = date;
    }
    
    public boolean isPresent(){
        return present;
    }
    
    public void setPresent(boolean present){
        this.present = present;
    }
}
