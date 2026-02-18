import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import java.util.*;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class DonateServlet extends HttpServlet {

    // Twilio credentials (replace with yours)
    String ACCOUNT_SID = "ACxxxxxxxxxxxxxxxxxxxx";
String AUTH_TOKEN = "xxxxxxxxxxxxxxxxxxxx";

    public static final String FROM_PHONE = "xxxxxxxxxx"; // your Twilio number

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String donorName = request.getParameter("donor_name");
        String donorPhone = request.getParameter("donor_phone");
        String foodItem = request.getParameter("food_item");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        String location = request.getParameter("location");

        try (Connection conn = DBConnect.getConnection()) {
            String sql = "INSERT INTO food_donations (donor_name, donor_phone, food_item, quantity, location, status) VALUES (?, ?, ?, ?, ?, 'Available')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, donorName);
            ps.setString(2, donorPhone);
            ps.setString(3, foodItem);
            ps.setInt(4, quantity);
            ps.setString(5, location);
            ps.executeUpdate();

            // ✅ After successful insert, notify all users
            notifyAllUsers(conn, foodItem, quantity, location);

            response.sendRedirect("index.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    private void notifyAllUsers(Connection conn, String foodItem, int quantity, String location) {
        try {
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT phone_number FROM users WHERE phone_number IS NOT NULL");

            while (rs.next()) {
                String toPhone = rs.getString("phone_number");
                String msg = "New food donation available: " + foodItem + " (" + quantity + " items) at " + location + ". Contact FoodConnect for more info.";
                
                Message.creator(
                    new PhoneNumber(toPhone),
                    new PhoneNumber(FROM_PHONE),
                    msg
                ).create();
            }
        } catch (Exception e) {
            System.out.println("SMS Error: " + e.getMessage());
        }
    }
}
