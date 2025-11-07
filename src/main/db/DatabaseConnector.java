package main.db;

import main.model.Employee;
import java.sql.*;

public class DatabaseConnector {
    public static Connection connect() throws SQLException {
        try {
            // 👇 Force-load the MySQL JDBC driver class
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Make sure the JAR is in your classpath.");
            e.printStackTrace();
        }

        return DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/payroll_db",
    "akash",
    "akash123"
);

    }

    public static void insertEmployee(Employee emp, double salary) {
        try (Connection con = connect()) {
            String sql = "INSERT INTO employee_payroll (id, name, salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setDouble(3, salary);
            ps.executeUpdate();
            System.out.println("Saved to DB: " + emp.getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
