package wk18;
import javax.swing.*;
import java.awt.*;

public class RegistrationForm
{
    public static void main(String[] args)
    {
        JFrame f = new JFrame("Student Registration");

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(15);

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField(5);

        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField(10);

        JLabel deptLabel = new JLabel("Department:");
        String dept[] = {"IT","CS","SE","BBA","MBA","BHM","Nursing","Law","Education","Arts","Science","Math"};
        JComboBox deptBox = new JComboBox(dept);

        JLabel genderLabel = new JLabel("Gender:");
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        JRadioButton other = new JRadioButton("Other");

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);
        bg.add(other);

        JLabel hobbyLabel = new JLabel("Hobbies:");
        JCheckBox h1 = new JCheckBox("Music");
        JCheckBox h2 = new JCheckBox("Sports");
        JCheckBox h3 = new JCheckBox("Reading");

        f.setLayout(new FlowLayout());

        f.add(nameLabel); f.add(nameField);
        f.add(ageLabel); f.add(ageField);
        f.add(phoneLabel); f.add(phoneField);
        f.add(deptLabel); f.add(deptBox);
        f.add(genderLabel); f.add(male); f.add(female); f.add(other);
        f.add(hobbyLabel); f.add(h1); f.add(h2); f.add(h3);

        f.setSize(400,400);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}