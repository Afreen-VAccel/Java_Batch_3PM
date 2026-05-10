class Demo {

    void pay(double amount) {
        System.out.println("Processing Payment: " + amount);
    }
}

class CashPayment extends Demo {

    @Override
    void pay(double amount) {
        System.out.println("Cash Payment Done: " + amount);
    }
}
class CardPayment extends Demo {

    @Override
    void pay(double amount) {
        System.out.println("Card Payment Done: " + amount);
    }
}

class UPIPayment extends Demo {

    @Override
    void pay(double amount) {
        System.out.println("UPI Payment Done: " + amount);
    }
}

 class main {

    public static void main(String[] args) {

        Demo p ;

        p = new CashPayment();
        p.pay(5000);

        p = new CardPayment();
        p.pay(2500);

        p = new UPIPayment();
        p.pay(1500);
    }
}

