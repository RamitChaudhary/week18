package wk18;
import javax.swing.*;
import java.awt.*;

public class TableWithScroll {
    public static void main(String[] args) {
        JFrame frame = new JFrame("JTable with JScrollPane Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
    
        String[][] data = {
            {"1", "Ramit", "Computer"},
            {"2", "Sita", "Math"},
            {"3", "Hari", "Physics"},
            {"4", "Gita", "Chemistry"},
            {"5", "Laxman", "Biology"},
            {"6", "Kiran", "History"},
            {"7", "Anil", "Geography"},
            {"8", "Suman", "English"},
            {"9", "Rina", "Nepali"},
            {"10", "Binod", "Economics"}
        };
    
        String[] columnNames = {"ID", "Name", "Subject"};
        
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}