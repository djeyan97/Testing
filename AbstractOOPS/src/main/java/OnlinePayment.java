interface OnlinePayment {
   default void processOnlinePayment(double amount, String customerId) {
       System.out.println("Processing Payment via gateway");
   }
}

interface OfflinePayment{
    default void processOfflinePayment() {
        System.out.println("Processing Payment via offline payment");
    }
    void getname();
}


class PaymentMode implements OfflinePayment {






    public static void main(String[] args) {
        OfflinePayment offlinePayment =new PaymentMode();
        offlinePayment.getname();
        offlinePayment.processOfflinePayment();
    }

    @Override
    public void processOfflinePayment() {
        OfflinePayment.super.processOfflinePayment();
    }

    @Override
    public void getname() {

    }
}