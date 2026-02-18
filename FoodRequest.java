import java.sql.*;

public class FoodRequest {

    // Handle reply from NGO (yes/no)
    public static void handleReply(String body, String from) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Get the most recent pending donation
            String getDonationQuery = "SELECT donation_id, donor_phone FROM food_donations WHERE status = 'Pending' ORDER BY donation_id DESC LIMIT 1";
            stmt = conn.prepareStatement(getDonationQuery);
            rs = stmt.executeQuery();

            if (rs.next()) {
                int donationId = rs.getInt("donation_id");
                String donorPhone = rs.getString("donor_phone");

                // Determine status from reply
                String status;
                if (body.equalsIgnoreCase("yes")) {
                    status = "Accepted";
                } else if (body.equalsIgnoreCase("no")) {
                    status = "Rejected";
                } else {
                    System.out.println(" Invalid reply. Please reply with YES or NO.");
                    return;
                }

                // Update DB with new status
                String updateQuery = "UPDATE food_donations SET status = ? WHERE donation_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
                updateStmt.setString(1, status);
                updateStmt.setInt(2, donationId);
                updateStmt.executeUpdate();

                System.out.println(" Donation #" + donationId + " marked as " + status + ".");

                // Notify the donor about the reply
                String message = (status.equals("Accepted"))
                        ? "Your food donation #" + donationId + " has been accepted by an NGO. Thank you!"
                        : "Your food donation #" + donationId + " was rejected. Thank you for contributing!";

                SmsSender.sendSMS(donorPhone, message);
            } else {
                System.out.println(" No pending donations found.");
            }

        } catch (Exception e) {
            System.out.println(" Error handling reply: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (stmt != null) stmt.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }
    }
}
