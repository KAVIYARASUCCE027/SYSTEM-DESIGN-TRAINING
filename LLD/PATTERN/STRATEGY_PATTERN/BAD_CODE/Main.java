package LLD.PATTERN.STRATEGY_PATTERN.BAD_CODE;

public class Main {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        paymentService.makePayment("UPI", 500);
        paymentService.makePayment("CARD", 1000);
        paymentService.makePayment("NETBANKING", 2000);
    }
}
