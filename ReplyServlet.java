import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;

@WebServlet("/ReplyServlet")
public class ReplyServlet extends HttpServlet {

    // Twilio credentials
    public static final String ACCOUNT_SID = "YOUR_ACCOUNT_SID";
    public static final String AUTH_TOKEN = "YOUR_AUTH_TOKEN";
    public static final String FROM_NUMBER = "whatsapp:+14155238886"; // Twilio WhatsApp number

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String requestId = request.getParameter("requestId");
        String replyMessage = request.getParameter("replyMessage");

        try (Connection conn = DBConnect.getConnection()) {
            // Get the phone number of requester
            String sql = "SELECT phone FROM food_requests WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(requestId));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String toNumber = rs.getString("phone");
                
                // Send WhatsApp message via Twilio
                Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
                Message message = Message.creator(
                        new com.twilio.type.PhoneNumber("whatsapp:" + toNumber),
                        new com.twilio.type.PhoneNumber(FROM_NUMBER),
                        replyMessage
                ).create();

                // Optional: Update DB that request is replied
                String updateSql = "UPDATE food_requests SET replied=1 WHERE id=?";
                PreparedStatement updatePs = conn.prepareStatement(updateSql);
                updatePs.setInt(1, Integer.parseInt(requestId));
                updatePs.executeUpdate();

                response.getWriter().println("Reply sent successfully!");
            } else {
                response.getWriter().println("Request not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
