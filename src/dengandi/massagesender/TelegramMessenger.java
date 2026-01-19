package dengandi.massagesender;

public class TelegramMessenger implements Messenger {
    @Override
    public void sendMessage(String message) {
        System.out.println("Kirim Telegram: " + message);
    }
}