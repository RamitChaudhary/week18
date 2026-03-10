package wk18;
import javax.swing.*;
import javax.swing.ListSelectionModel;

public class JTableDisplay
{
    public static void main(String[] args)
    {
        String[] columns = {"ID", "Name", "Course"};

        Object[][] data = {
            {101, "Ram", "Computing"},
            {102, "Sita", "Networking"},
            {103, "Hari", "Multimedia"},
            {104, "Gita", "Cyber Security"}
        };
        
        JTable table = new JTable(data, columns);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultEditor(Object.class, null);

        JScrollPane scrollPane = new JScrollPane(table);

        
        JFrame frame = new JFrame("Student Records");
        frame.add(scrollPane);
        frame.setSize(400,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        
        int row = table.getSelectedRow();
        if(row != -1)
        {
            Object id = table.getValueAt(row,0);
            Object name = table.getValueAt(row,1);
            System.out.println("Selected: " + id + " " + name);
        }
    }
}