package wk18;
import javax.swing.*;
import java.awt.event.*;

public class Accessibility
{
    public static void main(String[] args) {
        JFrame frame = new JFrame("Accessibility Example");
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        
        JButton saveButton = new JButton("Save");
        saveButton.setBounds(100, 50, 80, 30);
        saveButton.setMnemonic('S');

        saveButton.setToolTipText("Click or press Alt+S to save your data");
        
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Data Saved Successfully!");
            }
        });

        frame.add(saveButton);
        frame.setVisible(true);
    }
}