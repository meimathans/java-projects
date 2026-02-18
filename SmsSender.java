import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public static void SmsSender (String to, String message) {
    try {
        if (!to.startsWith("+")) {
            to = "+91" + to;  // add India code automatically
        }

        // Uncomment below if using real Twilio
        // Message.creator(new PhoneNumber(to), new PhoneNumber(FROM_PHONE_NUMBER), message).create();

        // Simulate in console
        System.out.println("---------------------------------------------------");
        System.out.println(" Simulated SMS sent!");
        System.out.println("To: " + to);
        System.out.println("Message: " + message);
        System.out.println("---------------------------------------------------");
    } catch (Exception e) {
        System.out.println(" Error sending SMS: " + e.getMessage());
    }
}
