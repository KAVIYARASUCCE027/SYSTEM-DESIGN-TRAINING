package LLD.PATTERN.STRATEGY_PATTERN.BAD_CODE;

public class PaymentService {

    public void makePayment(String type, int amount) {

        if (type.equals("UPI")) {
            System.out.println("Paid ₹" + amount + " using UPI");
        } 
        else if (type.equals("CARD")) {
            System.out.println("Paid ₹" + amount + " using Credit/Debit Card");
        } 
        else if (type.equals("NETBANKING")) {
            System.out.println("Paid ₹" + amount + " using NetBanking");
        } 
        else {
            System.out.println("Invalid payment method!");
        }
    }
}
