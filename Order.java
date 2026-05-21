import java.util.ArrayList;

public class Order{

  public enum OrderStatus{
  PLACED,
  PREPARING,
  OUT_FOR_DELIVERY,
  DELIVERED,
  CANCELLED
}

  public int id;
  public User user;
  public Restaurant restaurant;
  public ArrayList<MenuItem>items;
  public IPaymentStrategy paymentStrategy;
  public OrderStatus status;

  public Order(int id, User user, Restaurant restaurant, ArrayList<MenuItem> items, IPaymentStrategy paymentStrategy) {
        this.id = id;
        this.user = user;
        this.restaurant = restaurant;
        this.items = items;
        this.paymentStrategy = paymentStrategy;
        this.status = OrderStatus.PLACED;
    }

    public String getType(){
      return "ORDER";
    }

    public void placeOrder(){
      int total = 0;
      for(MenuItem item: items){
        total += item.price;
      }
      paymentStrategy.pay(total);
      System.out.println("Order #" + id + " placed by " + user.name + " from " + restaurant.name);
      System.out.println("Order type: " + getType());
      System.out.println("Status: " + status);
    }
}