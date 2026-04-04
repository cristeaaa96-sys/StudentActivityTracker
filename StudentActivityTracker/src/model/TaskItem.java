/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP Elitebook 850 G3
 */
public class TaskItem {
    private int id;
    private String title;
    private String courseName;
    private String type;
    private String deadline;
    private String status;
    
    public TaskItem(){
        
    }
    
    public TaskItem(String title, String courseName, String type, String deadline, String status){
        this.title = title;
        this.courseName = courseName;
        this.type = type;
        this.deadline = deadline;
        this.status = status;   
    }
    
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public String getTitle(){
        return title;
    }
    
    public void setTitle(String title){
        this.title = title;
    }
    
    public String getCourseName(){
        return courseName;
    }
    
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    
    public String getType(){
        return type;
    }
    
    public void setType(String type){
        this.type = type;
    }
    
    public String getDeadline(){
        return deadline;
    }
    
    public void setDeadline(String deadline){
        this.deadline = deadline;
    }
    
    public String getStatus(){
        return status;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
}
