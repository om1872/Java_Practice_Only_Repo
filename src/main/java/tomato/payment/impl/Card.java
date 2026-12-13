package tomato.payment.impl;

import tomato.payment.PaymentMethod;

public class Card implements PaymentMethod {
    @Override
    public void pay(String orderId, Double amount) {
        System.out.println("Payment done for amount=" + amount + " via CARD for orderId: " + orderId);
    }
}
