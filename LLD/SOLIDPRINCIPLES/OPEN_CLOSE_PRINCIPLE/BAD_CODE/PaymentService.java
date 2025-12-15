package LLD.SOLIDPRINCIPLES.OPEN_CLOSE_PRINCIPLE.BAD_CODE;

public class PaymentService {
    public void pay(String paymentType,double amt){
        if(paymentType.equals("UPI")){
            System.out.println("Making payment viaUpI of amount"+amt);
        }
        else if(paymentType.equals("Debit card")){
            System.out.println("Making payment via debit card"+amt);
        }
        else{
            throw new IllegalArgumentException("Unsupported payment method");
        }
    }
}

