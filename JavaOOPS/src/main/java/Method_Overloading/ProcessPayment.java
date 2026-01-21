package Method_Overloading;

public class ProcessPayment {

    public void processPayment(double amount) {
        System.out.println("Processing Payment of : Rs." + amount);
    }

    public void processPayment(double amount, double tax) {

        double taxDeductedAmount = amount - tax;

        System.out.println("Processing Payment of : Rs." + amount + " & including of GST : Rs. 84. Total Amount to Pay: " + taxDeductedAmount);
    }
}

class BillController extends ProcessPayment{

    public static void main(String[] args) {

        BillController bill = new BillController();
        bill.processPayment(10000);
        bill.processPayment(10000, 84);


    }


}