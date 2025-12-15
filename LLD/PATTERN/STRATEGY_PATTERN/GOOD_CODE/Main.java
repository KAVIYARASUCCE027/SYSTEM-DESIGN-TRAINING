package LLD.PATTERN.STRATEGY_PATTERN.GOOD_CODE;

public class Main {
    public static void main(String[] args) {
        PaymentContext context;

        context = new PaymentContext(new UPIPayment());
        context.makePayment(500);

        context.setStrategy(new CardPayment());
        context.makePayment(1000);

        context.setStrategy(new NetBankingPayment());
        context.makePayment(3000);
    }
}
