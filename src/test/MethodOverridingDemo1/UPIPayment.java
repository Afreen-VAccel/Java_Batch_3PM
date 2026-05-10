class UPIPayment extends PaymentDemo {

    @Override
    void pay(double amount) {
        System.out.println("UPI Payment Done: " + amount);
    }
}
