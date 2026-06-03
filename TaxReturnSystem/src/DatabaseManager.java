import java.sql.*;

public class DatabaseManager {

    // Database details
    private String url = "jdbc:mysql://localhost:3306/taxdb";
    private String username = "root";
    private String password = "";

    private Connection conn;

    //  Connect to database
    public void connect() {
        try {
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connected to database");
        } catch (Exception e) {
            System.out.println("Connection failed");
        }
    }

    // Insert record
    public void insertRecord(String name, String address, String contact,
                             String employment, double income,
                             double ex1, double ex2, double tax) {

        try {
            String sql = "INSERT INTO tax (name, address, contact, employment, income, ex1, ex2, tax) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, contact);
            ps.setString(4, employment);
            ps.setDouble(5, income);
            ps.setDouble(6, ex1);
            ps.setDouble(7, ex2);
            ps.setDouble(8, tax);

            ps.executeUpdate();

            System.out.println("Record inserted");

        } catch (Exception e) {
            System.out.println("Insert failed");
        }
    }

    //  Retrieve records
    public void displayRecords() {

        try {
            String sql = "SELECT * FROM tax";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getString("name") + " " +
                                rs.getDouble("tax")
                );
            }

        } catch (Exception e) {
            System.out.println("Error retrieving data");
        }
    }

    // Close connection
    public void close() {
        try {
            conn.close();
        } catch (Exception e) {
            System.out.println("Error closing connection");
        }
    }
}