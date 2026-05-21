import java.util.ArrayList;

public class Cart {
    public Restaurant restaurant;
    public ArrayList<MenuItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addToCart(MenuItem item) {
        this.items.add(item);
    }

    public int totalCost() {
        int total = 0;
        for (MenuItem item : items) {
            total += item.price;
        }
        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}