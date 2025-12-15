package LLD.SOLIDPRINCIPLES.SINGLE_RESPONSIBILITY_PRINCIPLE.BAD_CODE;

class Invoice {
    private double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    public void generateInvoice() {
        System.out.println("Invoice generated for amount: " + amount);
    }

    public void saveToDatabase() {
        System.out.println("Saving invoice to DB...");
    }

    public void sendEmail() {
        System.out.println("Email sent with invoice...");
    }
}
