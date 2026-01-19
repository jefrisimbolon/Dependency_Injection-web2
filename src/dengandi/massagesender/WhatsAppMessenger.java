package dengandi.massagesender;

public class WhatsAppMessenger implements Messenger {
    @Override
    public void sendMessage(String message) {
        System.out.println("Kirim WA: " + message);
    }
}