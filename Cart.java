import java.util.ArrayList;

public class Cart {

    ArrayList<String> items = new ArrayList<>();

    // Add item into cart
    public void addItem(String item) {
        items.add(item);
    }

    // Remove item from cart
    public boolean removeItem(String item) {
        return items.remove(item);
    }

    // Display cart items
    public void displayItems() {
        System.out.println("Cart Items: " + items);
    }

    // Regression Testing
    public static void main(String[] args) {

        Cart cart = new Cart();

        // TC001 - Test addItem()
        cart.addItem("Book");
        cart.displayItems();

        // TC002 - Test removeItem() for existing item
        boolean result1 = cart.removeItem("Book");

        if(result1) {
            System.out.println("Item removed successfully");
        } else {
            System.out.println("Item removal failed");
        }

        cart.displayItems();

        // TC003 - Test removeItem() for non-existing item
        boolean result2 = cart.removeItem("Pen");

        if(result2) {
            System.out.println("Item removed successfully");
        } else {
            System.out.println("Item not found in cart");
        }
    }
}
