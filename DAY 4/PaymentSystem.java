
interface Payment{
    void modeOfPayment();
    void displayMessage();
}

class UPI implements Payment{

    @Override
    public void modeOfPayment() {
        System.out.println("UPI Payment");
    }

    @Override
    public void displayMessage() {
        System.out.println("Payment done via UPI");
    }
}

class CreditCard implements Payment{

    @Override
    public void modeOfPayment() {
        System.out.println("Credit Card Payment");
    }

    @Override
    public void displayMessage() {
        System.out.println("Payment done via Credit Card");
    }
    
}

// create a class DebitCard and implement interface Payment


class PaymentSystem {
    public static void main(String[] args) {
        UPI upi = new UPI();
        upi.modeOfPayment();
        upi.displayMessage();

        CreditCard cc = new CreditCard();
        cc.modeOfPayment();
        cc.displayMessage();
    }
}
