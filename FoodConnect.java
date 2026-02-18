import java.util.Scanner;

public class FoodConnect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n========= FOOD CONNECT SYSTEM =========");
            System.out.println("1. Donate Food");
            System.out.println("2. View Available Food Donations");
            System.out.println("3. Reply to a Donation (Accept/Reject)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    FoodDonation.addDonation();
                    break;
                case 2:
                    FoodRequest.viewRequests();
                    break;
                case 3:
                    FoodRequest.acceptDonation();
                    break;
                case 4:
                    System.out.println(" Exiting... Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
