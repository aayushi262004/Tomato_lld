public class NetBankingPaymentStrategy implements IPaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Net Banking.");
    }
}