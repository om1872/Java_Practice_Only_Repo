package tomato.payment.impl;

import tomato.payment.PaymentMethod;

public class UPI implements PaymentMethod {
    @Override
    public void pay(String orderId, Double amount) {
        System.out.println("Payment done for amount=" + amount + " via UPI for orderId: " + orderId);
    }
}
