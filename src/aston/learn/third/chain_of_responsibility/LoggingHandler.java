package aston.learn.third.chain_of_responsibility;

public class LoggingHandler extends Handler {
    @Override
    public void handle(String request) {
        System.out.println("[Log] Запрос обработан: " + request);
    }
}
