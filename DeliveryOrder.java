public class DeliveryOrder extends Order{
  public String deliveryAddress;

  public DeliveryOrder(int id, User user, Restaurant restaurant, java.util.ArrayList<MenuItem>items, IPaymentStrategy paymentStrategy, String deliveryAddress){
    super(id, user, restaurant, items, paymentStrategy);
    this.deliveryAddress = deliveryAddress;
  }
  @Override
  public String getType(){
    return "DELIVERY to " + deliveryAddress;
  }
}