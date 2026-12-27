package aston.learn.third.adapter;

public class LegacyPaymentGateway {
    public void executeTransaction(double amount) {
        System.out.println("[Legacy API] Транзакция на сумму " + amount + " выполнена через старый шлюз.");
    }
}
