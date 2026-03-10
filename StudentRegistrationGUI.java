package wk18;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentRegistrationGUI {
    private JFrame frame;
    private JTextField txtId, txtName, txtSkills;
    private JComboBox<String> courseCombo;
    private JRadioButton maleBtn, femaleBtn, otherBtn;
    private ButtonGroup genderGroup;
    private JTable table;
    private DefaultTableModel tableModel;

    public StudentRegistrationGUI() {
        // Create the frame
        frame = new JFrame("Department Administration Office - Student Registration");
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout(10, 10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- Form Panel (Left/Center) ---
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Registration Form"));

        formPanel.add(new JLabel("Student ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Course:"));
        String[] courses = {"BSc", "BBA", "BIT"};
        courseCombo = new JComboBox<>(courses);
        formPanel.add(courseCombo);

        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        otherBtn = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        genderPanel.add(otherBtn);
        formPanel.add(genderPanel);

        formPanel.add(new JLabel("Skills:"));
        txtSkills = new JTextField();
        formPanel.add(txtSkills);

        // --- Button Panel ---
        JPanel btnPanel = new JPanel();
        btnPanel.add(new JButton("Submit / Add"));
        btnPanel.add(new JButton("Reset"));
        btnPanel.add(new JButton("Search"));
        btnPanel.add(new JButton("Delete"));

        // Combine Form and Buttons
        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(formPanel, BorderLayout.CENTER);
        topContainer.add(btnPanel, BorderLayout.SOUTH);

        // --- Table View (Bottom) ---
        String[] columns = {"ID", "Name", "Course", "Gender", "Skills"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Add to frame
        frame.add(topContainer, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new StudentRegistrationGUI();
    }
}