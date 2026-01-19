package dengandi.notifier;

import java.util.Arrays; // Wajib ada

public class Main {
    public static void main(String[] args) {
        // 1. Kirim Email saja
        UserService service1 = new UserService(new EmailNotifier());
        service1.registerUser("Jefri");

        System.out.println("---");

        // 2. Kirim Banyak (Email & SMS)
        MultiNotifier multi = new MultiNotifier(Arrays.asList(
                new EmailNotifier(),
                new SmsNotifier()
        ));

        UserService service2 = new UserService(multi);
        service2.registerUser("Grace");
    }
}