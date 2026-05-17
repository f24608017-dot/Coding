public class BookingSystem {

    // Booking method
    public String bookTicket(String name) {

        // Check null input
        if(name == null) {
            return "Booking failed";
        }

        // Remove extra spaces
        name = name.trim();

        // Check empty name
        if(name.length() > 0) {
            return "Booking confirmed for " + name;
        }

        return "Booking failed";
    }

    // Main method for exploratory testing
    public static void main(String[] args) {

        BookingSystem booking = new BookingSystem();

        // TC008 - Valid name
        System.out.println("Test Case 1:");
        System.out.println(booking.bookTicket("Humna"));

        // TC009 - Blank name
        System.out.println("\nTest Case 2:");
        System.out.println(booking.bookTicket(""));

        // TC010 - Very long name
        System.out.println("\nTest Case 3:");
        System.out.println(
            booking.bookTicket(
                "Humnaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
            )
        );

        // TC011 - Special characters
        System.out.println("\nTest Case 4:");
        System.out.println(booking.bookTicket("@Humn!#123"));
    }
}
