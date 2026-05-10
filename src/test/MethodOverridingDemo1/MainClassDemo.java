
public class MainClassDemo {

    public static void main(String[] args) {

        PaymentDemo p ;

         p = new CashPayment();
        p.pay(5000);

        p = new CardPayment();
        p.pay(2500);

        p = new UPIPayment();
        p.pay(1500);
    }
}