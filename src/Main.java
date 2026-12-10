import aston.first.Address;
import aston.first.ImmutablePerson;
import aston.first.MutablePerson;
import aston.first.Phone;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] zips = {101000, 101001};
        String[] tags = {"home", "primary"};
        List<Phone> phones = new ArrayList<>();
        phones.add(new Phone("+7-999-111-22-33", true));
        phones.add(new Phone("+7-999-444-55-66", false));

        Address addr = new Address("Moscow", "Tverskaya", zips, tags, phones);
        MutablePerson original = new MutablePerson("Alice", addr);
        ImmutablePerson immutable = new ImmutablePerson(original);

        System.out.println("=== Исходное состояние ===");
        System.out.println(immutable);

        System.out.println("\n1: меняем исходный массив примитивов");

        System.out.println("\n=== До изменения исходного zips[0] ===");
        System.out.println("immutable zipCodes[0]: " + immutable.getAddress().getZipCodes()[0]);
        zips[0] = 999999;
        System.out.println("\n=== После изменения исходного zips[0] ===");
        System.out.println("immutable zipCodes[0]: " + immutable.getAddress().getZipCodes()[0]);

        System.out.println("\n2: меняем исходный массив объектов");
        System.out.println("\n=== До изменения исходного tags[0] ===");
        System.out.println("immutable tags[0]: " + immutable.getAddress().getTags()[0]);
        tags[0] = "hacked";
        System.out.println("\n=== После изменения исходного tags[0] ===");
        System.out.println("immutable tags[0]: " + immutable.getAddress().getTags()[0]);

        System.out.println("\n3: меняем мутабельный объект в исходном списке");
        System.out.println("\n=== До изменения исходного phones[0].number ===");
        System.out.println("immutable phones[0]: " + immutable.getAddress().getPhones().get(0).getNumber());
        phones.get(0).setNumber("hacked");
        System.out.println("\n=== После изменения исходного phones[0].number ===");
        System.out.println("immutable phones[0]: " + immutable.getAddress().getPhones().get(0).getNumber());

        System.out.println("4: через getPerson() → getAddress()");
        MutablePerson leaked = immutable.getPerson();

        System.out.println("\nДо immutable.person.name: " + immutable.getPerson().getName());
        leaked.setName("Mallory");
        System.out.println("\n После immutable.person.name: " + immutable.getPerson().getName());

        System.out.println("\nДо immutable.person.address.city: " + immutable.getPerson().getAddress().getCity());
        leaked.getAddress().setCity("Berlin");
        System.out.println("\nПосле immutable.person.address.city: " + immutable.getPerson().getAddress().getCity());

        System.out.println("\nДо immutable.person.address.street: " + immutable.getPerson().getAddress().getStreet());
        leaked.getAddress().setStreet("Unter den Linden");
        System.out.println("\nПосле immutable.person.address.street: " + immutable.getPerson().getAddress().getStreet());

        System.out.println("\nДо immutable.person.address.zipCodes: " + immutable.getPerson().getAddress().getZipCodes()[0]);
        leaked.getAddress().getZipCodes()[0] = 0;
        System.out.println("\nПосле immutable.person.address.zipCodes: " + immutable.getPerson().getAddress().getZipCodes()[0]);

        System.out.println("\nДо immutable.person.address.tags: " + immutable.getPerson().getAddress().getTags()[0]);
        leaked.getAddress().getTags()[0] = "leaked";
        System.out.println("\nПосле immutable.person.address.tags: " + immutable.getPerson().getAddress().getTags()[0]);

        System.out.println("\nДо immutable.person.address.phones[0].number: " + immutable.getPerson().getAddress().getPhones().get(0).getNumber());
        leaked.getAddress().getPhones().get(0).setNumber("leaked");
        System.out.println("\nПосле immutable.person.address.phones[0].number: " + immutable.getPerson().getAddress().getPhones().get(0).getNumber());

    }
}