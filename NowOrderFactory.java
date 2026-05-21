public class NowOrderFactory implements IOrderFactory{
  private static int orderId = 1;
  public Order createOrder(User user, Restaurant restaurant, java.util.ArrayList<MenuItem> items, IPaymentStrategy paymentStrategy){
    System.out.println("Creating instant order...");
        return new DeliveryOrder(orderId++, user, restaurant, items, paymentStrategy, user.address);
  }
}