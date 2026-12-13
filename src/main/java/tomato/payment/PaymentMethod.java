package tomato.payment;

public interface PaymentMethod {
    void pay(String orderId, Double amount);
}
