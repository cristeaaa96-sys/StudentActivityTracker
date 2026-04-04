/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.Statement;
/**
 *
 * @author HP Elitebook 850 G3
 */
public class DatabaseInitializer {
    
    public static void initilaize(){
        String createCoursesTable = """
        CREATE TABLE IF NOT EXISTS courses (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL,
            type TEXT NOT NULL,
            day_of_week TEXT NOT NULL,
            start_time TEXT NOT NULL,
            end_time TEXT NOT NULL  
        );
        """;
        
        String createTasksTable = """
            CREATE TABLE IF NOT EXISTS tasks(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                course_name TEXT NOT NULL,
                type TEXT NOT NULL,
                deadline TEXT NOT NULL,
                status TEXT NOT NULL
                );                                                                        
                                 """;
        
        String createAttendanceTable = """
            CREATE TABLE IF NOT EXISTS attendance(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                course_name TEXT NOT NULL,
                date TEXT NOT NULL,
                present INTEGER NOT NULL
                );                           
            """;
        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement()){
            
            stmt.execute(createCoursesTable);
            stmt.execute(createTasksTable);
            stmt.execute(createAttendanceTable);
            
            System.out.println("Database initialized successfully.");
            
        }catch(Exception e){
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
