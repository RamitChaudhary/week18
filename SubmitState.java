package wk18;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Write a description of class SubmitState here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SubmitState
{
     public static void main(String[] args)
    {
        JFrame f = new JFrame("Form");

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(15);

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField(5);

        JButton submit = new JButton("Submit");
        submit.setEnabled(false);
        
        KeyListener k = new KeyAdapter()
        {
            public void keyReleased(KeyEvent e)
            {
                if(!nameField.getText().trim().isEmpty() && 
                   !ageField.getText().trim().isEmpty())
                {
                    submit.setEnabled(true);
                }
                else
                {
                    submit.setEnabled(false);
                }
            }
        };

        nameField.addKeyListener(k);
        ageField.addKeyListener(k);

        f.setLayout(new FlowLayout());
        f.add(nameLabel); 
        f.add(nameField);
        f.add(ageLabel); 
        f.add(ageField);
        f.add(submit);

        f.setSize(300,200);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}