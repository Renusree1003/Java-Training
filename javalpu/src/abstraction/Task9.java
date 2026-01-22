package abstraction;

public class Task9 {

}

interface PaymentGateway {

    void pay(double amount);

    void refund(double amount);

    String getTransactionStatus();
}

