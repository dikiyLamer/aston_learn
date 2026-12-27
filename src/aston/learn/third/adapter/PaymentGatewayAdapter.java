package aston.learn.third.adapter;

public class PaymentGatewayAdapter implements ModernPaymentProcessor {
    private LegacyPaymentGateway legacyGateway;

    public PaymentGatewayAdapter(LegacyPaymentGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public void processPayment(double amount) {
        // Преобразуем вызов нового интерфейса в вызов старого
        legacyGateway.executeTransaction(amount);
    }
}
