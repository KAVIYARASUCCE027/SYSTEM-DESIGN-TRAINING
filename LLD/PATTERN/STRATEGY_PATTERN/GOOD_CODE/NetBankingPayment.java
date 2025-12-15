package LLD.PATTERN.STRATEGY_PATTERN.GOOD_CODE;

public class NetBankingPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using NetBanking");
    }
}
