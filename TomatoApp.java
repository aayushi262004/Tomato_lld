import java.util.ArrayList;

public class TomatoApp {
    private RestaurantManager restaurantManager;
    private OrderManager orderManager;
    private NotificationService notificationService;

    public TomatoApp() {
        this.restaurantManager = RestaurantManager.getInstance();
        this.orderManager = OrderManager.getInstance();
        this.notificationService = NotificationService.getInstance();
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurantManager.addRestaurant(restaurant);
        System.out.println("Restaurant added: " + restaurant.name);
    }

    public ArrayList<Restaurant> searchRestaurants(String location) {
        System.out.println("Searching restaurants in " + location + "...");
        return restaurantManager.searchByLocation(location);
    }

    public Order placeOrder(User user, Restaurant restaurant, ArrayList<MenuItem> items, IPaymentStrategy paymentStrategy, boolean isScheduled, String scheduledTime) {
        IOrderFactory factory;
        if (isScheduled) {
            factory = new ScheduledOrderFactory(scheduledTime);
        } else {
            factory = new NowOrderFactory();
        }
        Order order = factory.createOrder(user, restaurant, items, paymentStrategy);
        order.placeOrder();
        orderManager.addOrder(order);
        notificationService.notifyUser(order);
        return order;
    }

    public void showOrderHistory(User user) {
         System.out.println("Order history for " + user.name + ":");
    ArrayList<Order> orders = orderManager.getOrdersByUser(user);
    if (orders.isEmpty()) {
        System.out.println("  No orders yet.");
        return;
    }
    for (Order o : orders) {
        System.out.println("  Order #" + o.id + " | " + o.restaurant.name + " | " + o.getType() + " | " + o.status);
    }
    }
    public ArrayList<Restaurant> searchByMenuItem(String itemName) {
    System.out.println("Searching restaurants with: " + itemName);
    return restaurantManager.searchByMenuItem(itemName);
}

public void cancelOrder(int orderId) {
    orderManager.updateStatus(orderId, Order.OrderStatus.CANCELLED);
}
public void updateOrderStatus(int orderId, Order.OrderStatus newStatus) {
    orderManager.updateStatus(orderId, newStatus);
}

}