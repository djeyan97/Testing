package SingleInheritance;

public class InvoicePayment extends Payment {
    String invoiceNumber;

    //constructor of this class
    public InvoicePayment(double amount, String invoiceNumber) {
        super(amount);
        this.invoiceNumber = invoiceNumber;
    }

    //step 1: Applying Discount
    public void applyDiscount() {
        double discount = amount * 0.9;
        System.out.println("Original Amount: Rs." + amount + ",Discounted Amount: Rs." + discount);
    }

    // Override parent method for invoice processing
    @Override
    public void processPayment() {
        System.out.println("Processing Invoice SingleInheritance.Payment for #" + invoiceNumber);
        super.processPayment(); // reuse parents process logic
    }

    //Main class to test
    public static void main(String[] args) {
        InvoicePayment invoice = new InvoicePayment(10000, " INV001");
        invoice.validateAmount();
        invoice.applyDiscount();
        invoice.processPayment();
    }

}
