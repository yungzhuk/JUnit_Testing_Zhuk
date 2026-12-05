import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Item> items = new ArrayList<>();

    public void addItem(String name, int price, int qty) {
        if (qty <= 0 || price < 0) {
            throw new IllegalArgumentException("Некорректные данные товара");
        }
        items.add(new Item(name, price, qty));
    }

    public void removeItem(String name) {
        items.removeIf(item -> item.getName().equals(name));
    }

    public int getTotal() {
        int total = 0;
        for (Item item : items) {
            total += item.getPrice() * item.getQty();
        }
        return total;
    }

    public int getItemCount() {
        int count = 0;
        for (Item item : items) {
            count += item.getQty();
        }
        return count;
    }
}
