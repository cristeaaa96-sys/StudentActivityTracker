/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import ui.MainFrame;
import util.DatabaseInitializer;
/**
 *
 * @author HP Elitebook 850 G3
 */
public class Main {
    
    public static void main(String[] args){
        DatabaseInitializer.initilaize();
        
        java.awt.EventQueue.invokeLater(() -> {
            new MainFrame().setVisible(true);
            });
    }
}
