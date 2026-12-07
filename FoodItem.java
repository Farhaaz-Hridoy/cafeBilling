public class FoodItem extends MenuItem {
    public FoodItem(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.05; // 5% tax on food
    }

    @Override
    public String getType() {
        return "FOOD";
    }
}