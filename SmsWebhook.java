import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class SmsWebhook extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String body = req.getParameter("Body");   // message text
        String from = req.getParameter("From");   // sender’s phone number

        resp.setContentType("text/xml");

        if (body == null || from == null) {
            resp.getWriter().print("<Response><Message>Error: Invalid SMS</Message></Response>");
            return;
        }

        // Process message
        FoodRequest.handleReply(body.trim(), from.trim());

        // Respond to Twilio (auto SMS back)
        resp.getWriter().print("<Response><Message>Thanks! Your message has been processed.</Message></Response>");
    }
}
