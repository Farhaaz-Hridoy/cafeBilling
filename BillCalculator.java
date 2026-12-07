import java.util.List;

public class BillCalculator {
    public double calculateSubtotal(List<OrderItem> cart) {
        double subtotal = 0;
        for (OrderItem order : cart) {
            subtotal += order.getMenuItem().getPrice() * order.getQuantity();
        }
        return subtotal;
    }

    public double calculateTotalTax(List<OrderItem> cart) {
        double totalTax = 0;
        for (OrderItem order : cart) {
            // Calls FoodItem or DrinkItem calculateTax() automatically
            totalTax += order.getMenuItem().calculateTax() * order.getQuantity();
        }
        return totalTax;
    }

    public double calculateFinalTotal(List<OrderItem> cart, Customer customer) {
        double total = calculateSubtotal(cart) + calculateTotalTax(cart);
        if (customer.isStudent()) {
            total = total * 0.90; // 10% student discount
        }
        return total;
    }
}