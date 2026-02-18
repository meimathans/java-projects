import java.sql.*;
import java.util.Scanner;

public class FoodDonation {
    public static void addDonation() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter donor name: ");
        String name = sc.nextLine();
        System.out.print("Enter donor phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter food item: ");
        String food = sc.nextLine();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter location: ");
        String loc = sc.nextLine();

        try (Connection conn = DBConnect.getConnection()) {
            if (conn == null) {
                System.out.println("DB connection failed!");
                return;
            }

            String sql = "INSERT INTO food_donations (donor_name, donor_phone, food_item, quantity, location, status) VALUES (?, ?, ?, ?, ?, 'Available')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, food);
            ps.setInt(4, qty);
            ps.setString(5, loc);
            ps.executeUpdate();

            System.out.println(" Food donation added successfully!");

            // Send SMS to all registered users
            notifyUsers(conn, food, qty, loc);
        } catch (SQLException e) {
            System.out.println(" Error adding donation: " + e.getMessage());
        }
    }

    private static void notifyUsers(Connection conn, String food, int qty, String loc) {
        try {
            String sql = "SELECT phone_number FROM users";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                String phone = rs.getString("phone_number");
                String msg = "New food available: " + food + " (" + qty + " units) at " + loc;
                SmsSender.sendSMS(phone, msg);
            }
        } catch (SQLException e) {
            System.out.println(" Error notifying users: " + e.getMessage());
        }
    }
}
