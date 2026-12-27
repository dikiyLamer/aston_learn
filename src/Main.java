import aston.learn.third.chain_of_responsibility.AuthHandler;
import aston.learn.third.chain_of_responsibility.Handler;
import aston.learn.third.chain_of_responsibility.LoggingHandler;
import aston.learn.third.chain_of_responsibility.RoleHandler;
import aston.learn.third.strategy.CreditCardPayment;
import aston.learn.third.strategy.PayPalPayment;
import aston.learn.third.strategy.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        // Стратегия
        ShoppingCart cart = new ShoppingCart();
        cart.checkout(1000, new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout(2500, new PayPalPayment("user@example.com"));

        // Цепочка обязанностей
        Handler auth = new AuthHandler();
        Handler role = new RoleHandler();
        Handler log = new LoggingHandler();

        auth.setNext(role).setNext(log);

        System.out.println("--- Попытка 1 ---");
        auth.handle("admin");

        System.out.println("\n--- Попытка 2 ---");
        auth.handle("guest");
    }
}
