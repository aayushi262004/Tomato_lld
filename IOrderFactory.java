public interface IOrderFactory{
  Order createOrder(User user, Restaurant restaurant, java.util.ArrayList<MenuItem> items, IPaymentStrategy paymentStrategy);
}