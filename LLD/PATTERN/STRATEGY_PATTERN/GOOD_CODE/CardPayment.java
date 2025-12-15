package LLD.PATTERN.STRATEGY_PATTERN.GOOD_CODE;

public class CardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit/Debit Card");
    }
}