package LLD.SOLIDPRINCIPLES.SINGLE_RESPONSIBILITY_PRINCIPLE.GOOD_CODE;

public class InvoiceDB {
    Invoice inv;
    public InvoiceDB(Invoice invoice){
        this.inv=invoice;
    }

    public void saveToDB(){
        System.out.println("Save to DB"+this.inv.amount);
    }
}