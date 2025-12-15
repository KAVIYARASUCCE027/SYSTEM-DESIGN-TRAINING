package LLD.SOLIDPRINCIPLES.SINGLE_RESPONSIBILITY_PRINCIPLE.GOOD_CODE;

public class Invoice {
    public double amount;

    public Invoice(double amt){
        this.amount = amt;
    }

    public void generateInvoice(){
        System.out.println("Invoice generated of amount " + amount);
    }  
}
