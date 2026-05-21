public class NotificationService{
  private static NotificationService instance;
  private NotificationService(){}
  public static NotificationService getInstance(){
    if(instance == null){
      instance = new NotificationService();
    }
    return instance;
  }
  public void notifyUser(Order order){
    System.out.println("Notifying " + order.user.name + ": Your order #" + order.id + " from " + order.restaurant.name + " has been placed!");
  }
}