class CashPayment extends PaymentDemo {

    @Override
    void pay(double amount) {
        System.out.println("Cash Payment Done: " + amount);
    }
}