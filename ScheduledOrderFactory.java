public class ScheduledOrderFactory implements IOrderFactory {
    private static int orderId = 100;
    private String scheduledTime;

    public ScheduledOrderFactory(String scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public Order createOrder(User user, Restaurant restaurant, java.util.ArrayList<MenuItem> items, IPaymentStrategy paymentStrategy) {
        System.out.println("Creating scheduled order for " + scheduledTime + "...");
        return new DeliveryOrder(orderId++, user, restaurant, items, paymentStrategy, user.address);
    }
}