/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HP Elitebook 850 G3
 */
public class Course {
    private int id;
    private String name;
    private String type;
    private String dayOfWeek;
    private String startTime;
    private String endTime;

public Course(){
}

public Course(String name, String type, String dayOfWeek, String startTime, String endTime){
    this.name = name;
    this.type = type;
    this.dayOfWeek = dayOfWeek;
    this.startTime = startTime;
    this.endTime = endTime;
}

public int getId(){
    return id;
}

public void setId(int id){
    this.id = id;
}

public String getName(){
    return name;
}

public void setName(String name){
    this.name = name;
}

public String getType(){
    return type;
}

public void setType(String type){
    this.type = type;
}

public String getDayOfWeek(){
    return dayOfWeek;
}

public void setDayOfWeek(String dayOfWeek){
    this.dayOfWeek = dayOfWeek;
}

public String getStartTime(){
    return startTime;
}

public void setStartTime(String startTime){
    this.startTime = startTime;
}

public String getEndTime(){
    return endTime;
}

public void setEndTime(String endTime){
    this.endTime = endTime;
}
}