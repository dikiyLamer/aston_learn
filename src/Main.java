import aston.learn.third.adapter.LegacyPaymentGateway;
import aston.learn.third.adapter.ModernPaymentProcessor;
import aston.learn.third.adapter.PaymentGatewayAdapter;
import aston.learn.third.builder.Computer;
import aston.learn.third.chain_of_responsibility.AuthHandler;
import aston.learn.third.chain_of_responsibility.Handler;
import aston.learn.third.chain_of_responsibility.LoggingHandler;
import aston.learn.third.chain_of_responsibility.RoleHandler;
import aston.learn.third.decorator.Beverage;
import aston.learn.third.decorator.MilkDecorator;
import aston.learn.third.decorator.SimpleCoffee;
import aston.learn.third.decorator.SugarDecorator;
import aston.learn.third.proxy.Image;
import aston.learn.third.proxy.ImageProxy;
import aston.learn.third.strategy.CreditCardPayment;
import aston.learn.third.strategy.PayPalPayment;
import aston.learn.third.strategy.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        System.out.println("================Стратегия=================");

        ShoppingCart cart = new ShoppingCart();
        cart.checkout(1000, new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout(2500, new PayPalPayment("user@example.com"));

        System.out.println("================Цепочка обязанностей=================");

        Handler auth = new AuthHandler();
        Handler role = new RoleHandler();
        Handler log = new LoggingHandler();

        auth.setNext(role).setNext(log);

        System.out.println("--- Попытка 1 ---");
        auth.handle("admin");

        System.out.println("\n--- Попытка 2 ---");
        auth.handle("guest");

        System.out.println("================Builder=================");

        Computer gamingPC = Computer.builder()
                .cpu("Intel Core i9")
                .ram("32GB DDR5")
                .storage("2TB NVMe SSD")
                .gpu("RTX 4090")
                .os("Windows 11 Pro")
                .build();

        Computer officePC = Computer.builder()
                .cpu("Intel Core i3")
                .ram("8GB DDR4")
                .storage("256GB SSD")
                .build();

        System.out.println(gamingPC);
        System.out.println(officePC);



        System.out.println("================Прокси=================");

        Image img1 = new ImageProxy("photo1.jpg");
        Image img2 = new ImageProxy("photo2.jpg");

        System.out.println("Объекты созданы, но файлы еще не загружены.");

        System.out.println("\nЗапрашиваем отображение первого фото:");
        img1.display();

        System.out.println("\nЗапрашиваем отображение первого фото повторно:");
        img1.display();

        System.out.println("================Декоратор=================");

        Beverage coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " | Цена: " + coffee.getCost());

        Beverage latte = new MilkDecorator(coffee);
        System.out.println(latte.getDescription() + " | Цена: " + latte.getCost());

        Beverage sweetLatte = new SugarDecorator(new MilkDecorator(coffee));
        System.out.println(sweetLatte.getDescription() + " | Цена: " + sweetLatte.getCost());

        System.out.println("================Адаптер=================");

        LegacyPaymentGateway oldSystem = new LegacyPaymentGateway();
        ModernPaymentProcessor adapter = new PaymentGatewayAdapter(oldSystem);
        adapter.processPayment(5000.00);
    }
}
