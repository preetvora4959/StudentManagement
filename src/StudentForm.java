import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class StudentForm extends JFrame {

    JTextField tfName, tfCourse, tfAge;
    JTextField tfSearchName, tfSearchCourse;
    JTable table;
    DefaultTableModel model;

    public StudentForm() {

        setTitle("Student Management System");
        setSize(600, 650);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(20, 30, 100, 25);
        add(l1);

        tfName = new JTextField();
        tfName.setBounds(120, 30, 200, 25);
        add(tfName);

        JLabel l2 = new JLabel("Course:");
        l2.setBounds(20, 70, 100, 25);
        add(l2);

        tfCourse = new JTextField();
        tfCourse.setBounds(120, 70, 200, 25);
        add(tfCourse);

        JLabel l3 = new JLabel("Age:");
        l3.setBounds(20, 110, 100, 25);
        add(l3);

        tfAge = new JTextField();
        tfAge.setBounds(120, 110, 200, 25);
        add(tfAge);

        JButton btnAdd = new JButton("Add Student");
        btnAdd.setBounds(20, 160, 140, 30);
        add(btnAdd);

        JButton btnView = new JButton("View All");
        btnView.setBounds(180, 160, 140, 30);
        add(btnView);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(340, 160, 140, 30);
        add(btnDelete);

        JLabel s1 = new JLabel("Search by Name:");
        s1.setBounds(20, 210, 150, 25);
        add(s1);

        tfSearchName = new JTextField();
        tfSearchName.setBounds(160, 210, 200, 25);
        add(tfSearchName);

        JButton btnSearchName = new JButton("Search Name");
        btnSearchName.setBounds(380, 210, 150, 25);
        add(btnSearchName);

        JLabel s2 = new JLabel("Search by Course:");
        s2.setBounds(20, 250, 150, 25);
        add(s2);

        tfSearchCourse = new JTextField();
        tfSearchCourse.setBounds(160, 250, 200, 25);
        add(tfSearchCourse);

        JButton btnSearchCourse = new JButton("Search Course");
        btnSearchCourse.setBounds(380, 250, 150, 25);
        add(btnSearchCourse);

        model = new DefaultTableModel(new String[]{"ID", "Name", "Course", "Age"}, 0);
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 300, 550, 300);
        add(sp);

        btnAdd.addActionListener(e -> addStudent());
        btnView.addActionListener(e -> loadStudents());
        btnDelete.addActionListener(e -> deleteStudent());
        btnSearchName.addActionListener(e -> searchByName());
        btnSearchCourse.addActionListener(e -> searchByCourse());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void addStudent() {
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:student.db");
            String sql = "INSERT INTO students(name, course, age) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tfName.getText());
            ps.setString(2, tfCourse.getText());
            ps.setInt(3, Integer.parseInt(tfAge.getText()));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Added!");
            tfName.setText("");
            tfCourse.setText("");
            tfAge.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    void loadStudents() {
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:student.db");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("age")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to delete.");
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:student.db");
            PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Deleted!");
            loadStudents();
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    void searchByName() {
        String name = tfSearchName.getText().trim();
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:student.db");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE name LIKE ?");
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("age")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    void searchByCourse() {
        String course = tfSearchCourse.getText().trim();
        try {
            Connection con = DriverManager.getConnection("jdbc:sqlite:student.db");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE course LIKE ?");
            ps.setString(1, "%" + course + "%");
            ResultSet rs = ps.executeQuery();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("age")
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.toString());
        }
    }

    public static void main(String[] args) {
        new StudentForm().setVisible(true);
    }
}
