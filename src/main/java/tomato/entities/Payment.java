package tomato.entities;

import java.util.UUID;
import tomato.payment.PaymentMethod;

public class Payment {
    String id;
    Double amount;
    String orderId;
    PaymentMethod paymentMethod;

    public Payment(Double amount, String orderId) {
        this.amount = amount;
        this.orderId = orderId;
        this.id = UUID.randomUUID().toString();
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
}
