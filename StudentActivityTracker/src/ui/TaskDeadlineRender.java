/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
/**
 *
 * @author HP Elitebook 850 G3
 */
public class TaskDeadlineRender extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (isSelected) {
            return c;
        }

        c.setBackground(Color.WHITE);
        c.setForeground(Color.BLACK);

        Object deadlineValue = table.getValueAt(row, 4);

        if (deadlineValue != null) {
            try {
                LocalDate deadline = LocalDate.parse(deadlineValue.toString());
                LocalDate today = LocalDate.now();

                if (deadline.isBefore(today)) {
                    c.setBackground(new Color(255, 102, 102));
                } else if (!deadline.isAfter(today.plusDays(3))) {
                    c.setBackground(new Color(255, 255, 153));
                }
            } catch (DateTimeParseException e) {
            }
        }

        return c;
    }
}
