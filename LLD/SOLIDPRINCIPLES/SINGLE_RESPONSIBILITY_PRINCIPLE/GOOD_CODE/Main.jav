//package LLD.SOLIDPRINCIPLES.SINGLE_RESPONSIBILITY_PRINCIPLE.GOOD_CODE;

public class Main {
    public static void main(String[] args){
        Invoice inv=new Invoice();
    inv.generateInvoice(22.90);

    InvoiceDB invDB=new InvoiceDB(inv);
    invDB.saveToDatabase();
    }
    
}