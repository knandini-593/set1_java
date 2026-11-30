
import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db",
            "root", "root");
    }
}

public class StudentManagement {
    static Scanner sc = new Scanner(System.in);

    static void insert() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO students VALUES(?,?,?,?,?)");
        System.out.print("Enter ID, Name, Age, Department, Marks: ");
        ps.setInt(1, sc.nextInt());
        ps.setString(2, sc.next());
        ps.setInt(3, sc.nextInt());
        ps.setString(4, sc.next());
        ps.setDouble(5, sc.nextDouble());
        ps.executeUpdate();
        System.out.println("Student Added Successfully");
        con.close();
    }

    static void display() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " +
                rs.getString(2) + " " + rs.getInt(3) + " " +
                rs.getString(4) + " " + rs.getDouble(5));
        }
        con.close();
    }

    static void update() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE students SET marks=? WHERE student_id=?");
        System.out.print("Enter ID and New Marks: ");
        ps.setDouble(1, sc.nextDouble());
        ps.setInt(2, sc.nextInt());
        System.out.println(ps.executeUpdate() + " Record Updated");
        con.close();
    }

    static void delete() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM students WHERE student_id=?");
        System.out.print("Enter Student ID: ");
        ps.setInt(1, sc.nextInt());
        System.out.println(ps.executeUpdate() + " Record Deleted");
        con.close();
    }

    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("\n1.Add Student  2.View Students");
            System.out.println("3.Update Student  4.Delete Student  5.Exit");
            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1: insert(); break;
                case 2: display(); break;
                case 3: update(); break;
                case 4: delete(); break;
                case 5: System.out.println("Thank You!"); return;
                default: System.out.println("Invalid Choice");
            }
        }
    }
}
