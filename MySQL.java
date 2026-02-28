import java.sql.*;
import java.util.Scanner;

public class StudentDB {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String username = "root";
        String password = "your_password"; // change this

        Scanner sc = new Scanner(System.in);

        try {
            // Connect to database
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database!");

            // Take input
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            // Insert data
            String insertQuery = "INSERT INTO students(name, age) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setString(1, name);
            ps.setInt(2, age);

            ps.executeUpdate();
            System.out.println("Data inserted successfully!");

            // Retrieve data
            String selectQuery = "SELECT * FROM students";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(selectQuery);

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Age: " + rs.getInt("age"));
            }

            // Close connections
            con.close();
            sc.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}