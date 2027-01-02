package aston.learn.third.chain_of_responsibility;

public class AuthHandler extends Handler {
    @Override
    public void handle(String request) {
        if ("admin".equals(request)) {
            System.out.println("[Auth] Успешная авторизация.");
            super.handle(request); // Передаем дальше
        } else {
            System.out.println("[Auth] Ошибка авторизации!");
        }
    }
}
