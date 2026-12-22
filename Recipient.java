// Recipient IS-A User (inheritance)
public class Recipient extends User {
    private String studentId;   // private = encapsulation

    public Recipient(String userId, String name, String email, String studentId) {
        super(userId, name, email);   // let User set the shared fields
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    // Reserves one portion of the chosen food
    public void requestFood(FoodListing listing) {
        if (listing.getQuantity() <= 0) {
            throw new IllegalStateException(listing.getFoodName() + " is no longer available.");
        }
        listing.setQuantity(listing.getQuantity() - 1);
    }

    // Overrides User.toString() (polymorphism)
    @Override
    public String toString() {
        return "Recipient: " + getName() + " (Student ID: " + studentId + ")";
    }
}
