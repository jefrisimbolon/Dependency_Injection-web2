package dengandi.massagesender;

public class MessageSender {
    private Messenger messenger; // Pakai Interface

    // Constructor Injection (Kuncinya di sini)
    public MessageSender(Messenger messenger) {
        this.messenger = messenger;
    }

    public void sendInfo(String message) {
        messenger.sendMessage(message);
    }
}