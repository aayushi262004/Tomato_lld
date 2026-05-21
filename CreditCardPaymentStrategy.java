public class CreditCardPaymentStrategy implements IPaymentStrategy{
  public void pay(int amount){
    System.out.println("Paid" + amount + " using Credit Card.");
  }
}