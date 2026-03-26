package jdbc;

import java.sql.*;

public class jdbc {


    String url  = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    String username = "root";
    String password = "Tarun@1234"; 

   
    public boolean addStudent(int id, String name, String email) {
        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO student VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);

            int rows = ps.executeUpdate();

            con.close();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

  
    public void getStudentById(int id) {
        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
            } else {
                System.out.println("Student not found");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public void getAllStudents() {
        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "SELECT * FROM student";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println("-------------------");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

 
    public boolean updateStudentEmail(int id, String newEmail) {
        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "UPDATE student SET email=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, newEmail);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            con.close();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

  
    public boolean deleteStudent(int id) {
        try {
            Connection con = DriverManager.getConnection(url, username, password);

            String query = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            con.close();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
