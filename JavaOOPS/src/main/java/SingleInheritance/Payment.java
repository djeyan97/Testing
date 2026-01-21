package SingleInheritance;

public class Payment {

    // initializing amount by double
    double amount;

    // using constructor
    public Payment(double amount) {
        this.amount = amount;
    }

    // step 1 : processing payment
    public void processPayment() {
        System.out.println("Processing SingleInheritance.Payment of Rs:" + amount);
    }

    //step 2 : validate the amount
    public void validateAmount() {
        if (amount > 0) {
            System.out.println("Amount Rs: " + amount + " Validated");
        } else  {
            System.out.println("Invalid Amount: " + amount );
        }

        }

        // get the amount using getter
        public double getAmount() {
        return amount;
        }


    }


