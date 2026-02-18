public class FoodDonationStruct {
    int donationId;
    int donorId;
    String foodItem;
    int quantity;
    String location;
    String status;

    // Constructor
    public FoodDonationStruct(int donationId, int donorId, String foodItem, int quantity, String location, String status) {
        this.donationId = donationId;
        this.donorId = donorId;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.location = location;
        this.status = status;
    }

    // Method to display donation
    public void displayDonation() {
        System.out.println("ID: " + donationId +
                           " | Food: " + foodItem +
                           " | Qty: " + quantity +
                           " | Location: " + location +
                           " | Status: " + status);
    }
}
