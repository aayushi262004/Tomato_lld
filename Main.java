import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        TomatoApp app = new TomatoApp();

        Restaurant r1 = new Restaurant("R01", "Burger Palace", "Bengaluru");
        r1.addMenuItem(new MenuItem("B01", "Burger", 120));
        r1.addMenuItem(new MenuItem("F01", "Fries", 60));

        Restaurant r2 = new Restaurant("R02", "Pizza Hub", "Bengaluru");
        r2.addMenuItem(new MenuItem("P01", "Margherita", 200));
        r2.addMenuItem(new MenuItem("B02", "Burger Pizza", 220));

        app.addRestaurant(r1);
        app.addRestaurant(r2);

        System.out.println("---");

        User user = new User(1, "Rahul", "HSR Layout, Bengaluru");

        Cart cart = new Cart();
        cart.restaurant = r1;
        cart.addToCart(r1.menu.get(0));
        cart.addToCart(r1.menu.get(1));

        Order order1 = app.placeOrder(user, r1, cart.items, new UpiPaymentStrategy(), false, null);

        System.out.println("---");

        ArrayList<MenuItem> pizzaItems = new ArrayList<>();
        pizzaItems.add(r2.menu.get(0));
        Order order2 = app.placeOrder(user, r2, pizzaItems, new CreditCardPaymentStrategy(), true, "8:00 PM");

        System.out.println("---");

        // simulate order lifecycle
        app.updateOrderStatus(order1.id, Order.OrderStatus.PREPARING);
        app.updateOrderStatus(order1.id, Order.OrderStatus.OUT_FOR_DELIVERY);
        app.updateOrderStatus(order1.id, Order.OrderStatus.DELIVERED);

        System.out.println("---");

        // cancel second order
        app.cancelOrder(order2.id);

        System.out.println("---");

        app.showOrderHistory(user);
    }
}