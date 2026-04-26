package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDataAddingOperation {
	public void addStudents(Student s) {
		try {
			Connection con=DBConnection.getConnection();
			String sql="INSERT INTO student VALUES(?,?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setInt(3, s.age);
            ps.setString(4, s.course);
            ps.setString(5, s.email);
            ps.setString(6, s.phone_number);

            ps.executeUpdate();

            System.out.println("Student Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // 📄 VIEW ALL STUDENTS
    public void getAllStudents() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("Age: " + rs.getInt(3));
                System.out.println("Course: " + rs.getString(4));
                System.out.println("Email: " + rs.getString(5));
                System.out.println("Phone: " + rs.getString(6));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // ✏ UPDATE STUDENT
    public void updateStudent(Student s) {

        try {
            Connection con = DBConnection.getConnection();
    //add student
            String sql = "UPDATE student SET name=?, age=?, course=?, email=?, phone=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.name);
            ps.setInt(2, s.age);
            ps.setString(3, s.course);
            ps.setString(4, s.email);
            ps.setString(5, s.phone_number);
            ps.setInt(6, s.id);

            ps.executeUpdate();

            System.out.println("Student Updated Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // ❌ DELETE STUDENT
    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted Successfully!");

        } 
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}

	
