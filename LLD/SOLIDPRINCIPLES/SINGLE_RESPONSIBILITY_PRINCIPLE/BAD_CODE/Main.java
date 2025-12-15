package LLD.SOLIDPRINCIPLES.SINGLE_RESPONSIBILITY_PRINCIPLE.BAD_CODE;

public class Main {
    public static void main(String[] args) {
        Invoice invoice = new Invoice(100.0);
        invoice.generateInvoice();
        invoice.saveToDatabase();
        invoice.sendEmail();

        
    }
}
