package wk18;

import java.util.ArrayList;

public class Student {
    // Attributes
    private int id;
    private String name;
    private String gender;
    private String skill;
    private String course;

    // Static ArrayList to store multiple student objects
    public static ArrayList<Student> studentList = new ArrayList<>();

    // Constructor to initialize all attributes
    public Student(int id, String name, String gender, String skill, String course) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.skill = skill;
        this.course = course;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getSkill() { return skill; }
    public String getCourse() { return course; }

    // Method to add student only if ID is unique
    public static void addStudent(Student student) {
        for (Student s : studentList) {
            if (s.getId() == student.id) {
                System.out.println("Error: Student ID must be unique.");
                return;
            }
        }
        studentList.add(student);
        System.out.println("Student added successfully.");
    }

    // Method to display all students
    public static void viewStudents() {
        for (Student s : studentList) {
            System.out.println("ID: " + s.id + ", Name: " + s.name + ", Course: " + s.course);
        }
    }

    // Method to delete student by ID
    public static void deleteStudent(int id) {
        studentList.removeIf(s -> s.id == id);
        System.out.println("Student with ID " + id + " removed.");
    }
}