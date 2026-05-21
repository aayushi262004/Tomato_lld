import java.util.ArrayList;

public class OrderManager {
    private static OrderManager instance;
    private ArrayList<Order> orders;

    private OrderManager() {
        this.orders = new ArrayList<>();
    }

    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public ArrayList<Order> getAllOrders() {
        return orders;
    }

    public ArrayList<Order> getOrdersByUser(User user) {
        ArrayList<Order> result = new ArrayList<>();

        for (Order o : orders) {
            if (o.user.userId == user.userId) {
                result.add(o);
            }
        }

        return result;
    }

    public boolean cancelOrder(int orderId) {
        for (Order o : orders) {
            if (o.id == orderId) {
                o.status = Order.OrderStatus.CANCELLED;

                System.out.println("Order #" + orderId + " cancelled.");
                return true;
            }
        }

        System.out.println("Order #" + orderId + " not found.");
        return false;
    }

    public void updateStatus(int orderId, Order.OrderStatus newStatus) {
        for (Order o : orders) {
            if (o.id == orderId) {
                o.status = newStatus;

                System.out.println("Order #" + orderId +
                                   " status updated to: " + newStatus);
                return;
            }
        }

        System.out.println("Order #" + orderId + " not found.");
    }
}