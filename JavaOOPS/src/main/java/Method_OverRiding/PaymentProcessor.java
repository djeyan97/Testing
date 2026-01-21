package Method_OverRiding;

abstract class PaymentProcessor {

    public abstract void processPayment(double amount, String customerId);

}

    class UpiPayment extends PaymentProcessor {

        @Override
        public void processPayment(double amount, String customerId) {
            System.out.println("Processing UPI Payment of: Rs." + amount + " via UPI for customer: " + customerId);
        }

    }
        class CardPayment extends PaymentProcessor {

        @Override
        public void processPayment(double amount, String customerId) {
            System.out.println("Processing Card Payment of: Rs." + amount + " via UPI for customer: " + customerId);
        }

    }

        class PaymentService {
        public void executePayment(PaymentProcessor processor, double amount, String customerId) {
            processor.processPayment(amount, customerId);
        }


        public static void main(String[] args) {

            PaymentService Service = new PaymentService();
            PaymentProcessor processor = new UpiPayment();
            PaymentProcessor processor2 = new CardPayment();

            Service.executePayment(processor, 1000, "CUS-1667");
            Service.executePayment(processor2, 1000, "CUS-1987");

        }
    }




