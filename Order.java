public class Order {
  public boolean placeOrder(String productId, int quantity) {
    return productId != null && quantity > 0;
  }
}
