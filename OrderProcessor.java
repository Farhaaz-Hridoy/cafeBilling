import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    private List<OrderItem> cart;

    public OrderProcessor() {
        this.cart = new ArrayList<>();
    }

    public void addToCart(MenuItem item, int quantity) throws InvalidOrderException {
        if (item == null) {
            throw new InvalidOrderException("Please select a menu item first.");
        }
        if (quantity <= 0) {
            throw new InvalidOrderException("Quantity must be at least 1.");
        }
        cart.add(new OrderItem(item, quantity));
    }

    public List<OrderItem> getCart() {
        return cart;
    }

    public void clearCart() {
        cart.clear();
    }

    public String generateReceipt(Customer customer, BillCalculator calculator) throws InvalidOrderException {
        if (cart.isEmpty()) {
            throw new InvalidOrderException("Cannot checkout an empty cart.");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Customer: ").append(customer.getName());
        sb.append(customer.isStudent() ? " (Student - 10% Off)\n" : " (Regular)\n");

        for (OrderItem item : cart) {
            sb.append("  ").append(item.toString()).append("\n");
        }

        double finalAmount = calculator.calculateFinalTotal(cart, customer);
        sb.append("Total Paid: $").append(String.format("%.2f", finalAmount));
        return sb.toString();
    }
}