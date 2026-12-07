import java.util.ArrayList;
import java.util.List;

public class MenuManager {
    private List<MenuItem> menuList;

    public MenuManager() {
        this.menuList = new ArrayList<>();
    }

    public void setMenuList(List<MenuItem> items) {
        this.menuList = items;
    }

    public List<MenuItem> getMenuList() {
        return menuList;
    }

    public void addMenuItem(MenuItem item) throws InvalidOrderException {
        if (item.getName() == null || item.getName().trim().isEmpty()) {
            throw new InvalidOrderException("Item name cannot be empty.");
        }
        if (item.getPrice() <= 0) {
            throw new InvalidOrderException("Price must be greater than 0.");
        }
        menuList.add(item);
    }

    public void removeMenuItem(MenuItem item) {
        menuList.remove(item);
    }
}