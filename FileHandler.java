import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileHandler {
    public void saveReceipt(String receiptText) throws InvalidOrderException {
        try {
            FileWriter writer = new FileWriter("sales_history.txt", true);
            writer.write(receiptText + "\n-------------------\n");
            writer.close();
        } catch (IOException e) {
            throw new InvalidOrderException("Could not save receipt to file.");
        }
    }

    public void saveMenu(List<MenuItem> menuList) throws InvalidOrderException {
        try {
            FileWriter writer = new FileWriter("menu.txt", false); // overwrite with updated list
            for (MenuItem item : menuList) {
                writer.write(item.getName() + "," + item.getPrice() + "," + item.getType() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            throw new InvalidOrderException("Could not save menu to file.");
        }
    }

    public List<MenuItem> loadMenu() throws InvalidOrderException {
        List<MenuItem> items = new ArrayList<>();
        File file = new File("menu.txt");
        if (!file.exists()) return items;

        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                String name = parts[0];
                double price = Double.parseDouble(parts[1]);
                String type = parts[2];

                if (type.equals("FOOD")) {
                    items.add(new FoodItem(name, price));
                } else {
                    items.add(new DrinkItem(name, price));
                }
            }
            scanner.close();
        } catch (Exception e) {
            throw new InvalidOrderException("Error reading menu.txt file.");
        }
        return items;
    }
}