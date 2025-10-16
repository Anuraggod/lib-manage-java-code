import java.sql.*;
import java.util.Scanner;

public class LibraryManagementSystem {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "SRMist@9";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Connected to Database!");

            // Create table if not exists
            Statement st = conn.createStatement();
            st.executeUpdate("CREATE TABLE IF NOT EXISTS books(" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "title VARCHAR(100)," +
                    "author VARCHAR(100)," +
                    "available BOOLEAN DEFAULT TRUE)");

            while (true) {
                System.out.println("\n--- Library Menu ---");
                System.out.println("1. Add Book");
                System.out.println("2. Issue Book");
                System.out.println("3. Return Book");
                System.out.println("4. View Books");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        PreparedStatement ps1 = conn.prepareStatement("INSERT INTO books(title, author) VALUES (?, ?)");
                        ps1.setString(1, title);
                        ps1.setString(2, author);
                        ps1.executeUpdate();
                        System.out.println("📚 Book Added Successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Book ID to Issue: ");
                        int idIssue = sc.nextInt();
                        PreparedStatement ps2 = conn.prepareStatement("UPDATE books SET available = FALSE WHERE id = ?");
                        ps2.setInt(1, idIssue);
                        ps2.executeUpdate();
                        System.out.println("📕 Book Issued Successfully!");
                        break;

                    case 3:
                        System.out.print("Enter Book ID to Return: ");
                        int idReturn = sc.nextInt();
                        PreparedStatement ps3 = conn.prepareStatement("UPDATE books SET available = TRUE WHERE id = ?");
                        ps3.setInt(1, idReturn);
                        ps3.executeUpdate();
                        System.out.println("📗 Book Returned Successfully!");
                        break;

                    case 4:
                        ResultSet rs = st.executeQuery("SELECT * FROM books");
                        System.out.println("\n--- Library Books ---");
                        while (rs.next()) {
                            System.out.printf("ID: %d | %s by %s | %s%n",
                                    rs.getInt("id"),
                                    rs.getString("title"),
                                    rs.getString("author"),
                                    rs.getBoolean("available") ? "Available" : "Issued");
                        }
                        break;

                    case 5:
                        System.out.println("👋 Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("❌ Invalid choice!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
