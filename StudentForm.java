import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.sql.*;

public class StudentForm extends JFrame {

    private JTextField txtId, txtName, txtCourse, txtMarks;
    private JButton btnAdd, btnUpdate, btnDelete, btnView;
    private JTable table;
    private DefaultTableModel model;
    private ArrayList<Student> studentList = new ArrayList<>();
    private StudentDBHelper db;

    public StudentForm() {
        db = new StudentDBHelper();
        setTitle("Student Record Management System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("Student ID:");
        JLabel lblName = new JLabel("Name:");
        JLabel lblCourse = new JLabel("Course:");
        JLabel lblMarks = new JLabel("Marks:");

        txtId = new JTextField();
        txtName = new JTextField();
        txtCourse = new JTextField();
        txtMarks = new JTextField();

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnView = new JButton("View All");

        model = new DefaultTableModel(new String[]{"ID", "Name", "Course", "Marks"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Set bounds
        lblId.setBounds(30, 30, 100, 25);
        txtId.setBounds(120, 30, 150, 25);
        lblName.setBounds(30, 70, 100, 25);
        txtName.setBounds(120, 70, 150, 25);
        lblCourse.setBounds(30, 110, 100, 25);
        txtCourse.setBounds(120, 110, 150, 25);
        lblMarks.setBounds(30, 150, 100, 25);
        txtMarks.setBounds(120, 150, 150, 25);

        btnAdd.setBounds(300, 30, 100, 25);
        btnUpdate.setBounds(300, 70, 100, 25);
        btnDelete.setBounds(300, 110, 100, 25);
        btnView.setBounds(300, 150, 100, 25);
        scrollPane.setBounds(30, 200, 620, 200);

        add(lblId); add(txtId);
        add(lblName); add(txtName);
        add(lblCourse); add(txtCourse);
        add(lblMarks); add(txtMarks);
        add(btnAdd); add(btnUpdate);
        add(btnDelete); add(btnView);
        add(scrollPane);

        // Button actions
        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnView.addActionListener(e -> loadStudents());

        setVisible(true);
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String course = txtCourse.getText();
            double marks = Double.parseDouble(txtMarks.getText());

            Student s = new Student(id, name, course, marks);
            studentList.add(s);
            db.insertStudent(s);
            JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            clearFields();
            loadStudents();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input: " + ex.getMessage());
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String course = txtCourse.getText();
            double marks = Double.parseDouble(txtMarks.getText());

            db.updateStudent(id, name, course, marks);
            JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
            loadStudents();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating: " + ex.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            db.deleteStudent(id);
            JOptionPane.showMessageDialog(this, "Student Deleted!");
            loadStudents();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting: " + ex.getMessage());
        }
    }

    private void loadStudents() {
        model.setRowCount(0);
        for (Student s : db.getAllStudents()) {
            model.addRow(new Object[]{s.id, s.name, s.course, s.marks});
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtCourse.setText("");
        txtMarks.setText("");
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}

// Simple Student class
class Student {
    int id;
    String name;
    String course;
    double marks;

    Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }
}
