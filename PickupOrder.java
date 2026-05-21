public class PickupOrder extends Order{
  public String pickupAddress;

  public PickupOrder(int id, User user, Restaurant restaurant, java.util.ArrayList<MenuItem> items, IPaymentStrategy paymentStrategy, String pickupAddress){
    super(id, user, restaurant,items, paymentStrategy);
    this.pickupAddress = pickupAddress;
  }

  @Override
  public String getType(){
    return "PICKUP from " + pickupAddress;
  }
}