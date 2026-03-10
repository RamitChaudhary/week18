package wk18;
import javax.swing.*;

/**
 * Write a description of class ValidationForm here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ValidationForm
{
    public static void main(String[] args)
    {
        String name = JOptionPane.showInputDialog("Enter Name:");
        String ageStr = JOptionPane.showInputDialog("Enter Age:");
        String phone = JOptionPane.showInputDialog("Enter Phone:");

        if(name == null || name.trim().isEmpty())
        {
            JOptionPane.showMessageDialog(null,"Name cannot be empty");
            return;
        }
        int age;
        try
        {
            age = Integer.parseInt(ageStr);
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(null,"Age must be a number");
            return;
        }

        if(age < 18 || age > 60)
        {
            JOptionPane.showMessageDialog(null,"Age must be between 18 and 60");
            return;
        }

        if(!phone.matches("\\d{10}"))
        {
            JOptionPane.showMessageDialog(null,"Phone number must be 10 digits");
            return;
        }

        JOptionPane.showMessageDialog(null,"All inputs are valid");
    }

}