package dengandi.massagesender;

public class Main {
    public static void main(String[] args) {
        // Coba pakai WA
        Messenger wa = new WhatsAppMessenger();
        MessageSender sender1 = new MessageSender(wa);
        sender1.sendInfo("Halo Jefri (via WA)");

        // Coba pakai Telegram
        Messenger tele = new TelegramMessenger();
        MessageSender sender2 = new MessageSender(tele);
        sender2.sendInfo("Halo Jefri (via Telegram)");
    }
}