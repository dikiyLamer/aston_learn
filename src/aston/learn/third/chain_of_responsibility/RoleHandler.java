package aston.learn.third.chain_of_responsibility;

public class RoleHandler extends Handler {
    @Override
    public void handle(String request) {
        if ("admin".equals(request)) {
            System.out.println("[Role] Права администратора подтверждены.");
            super.handle(request);
        } else {
            System.out.println("[Role] Недостаточно прав!");
        }
    }
}
