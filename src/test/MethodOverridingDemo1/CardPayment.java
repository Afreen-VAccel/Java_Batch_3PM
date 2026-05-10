class CardPayment extends PaymentDemo {

    @Override
    void pay(double amount) {
        System.out.println("Card Payment Done: " + amount);
    }
}