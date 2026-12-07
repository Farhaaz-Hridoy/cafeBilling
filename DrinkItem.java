public class DrinkItem extends MenuItem {
    public DrinkItem(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.10; // 10% tax for drinks
    }

    @Override
    public String getType() {
        return "DRINK";
    }
}