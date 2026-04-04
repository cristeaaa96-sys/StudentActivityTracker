/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author HP Elitebook 850 G3
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:student_tracker.db";
    
    public static Connection connect(){
        try{
            return DriverManager.getConnection(URL);
        } catch(SQLException e){
            System.out.println("Database connectin error: " + e.getMessage());
            return null;
        }
    }
}
