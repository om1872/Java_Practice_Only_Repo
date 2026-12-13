package tomato.payment;

import tomato.entities.Payment;
import tomato.payment.impl.Card;
import tomato.payment.impl.UPI;

public class PaymentService {
    public void pay(String orderId, Double amount, String paymentMethod) {
        Payment payment = new Payment(amount, orderId);

        switch (paymentMethod) {
            case "CARD" -> payment.setPaymentMethod(new Card());
            case "UPI" -> payment.setPaymentMethod(new UPI());
            default -> throw new RuntimeException("Invalid Payment Method");
        }

        payment.getPaymentMethod().pay(orderId, amount);
    }
}
