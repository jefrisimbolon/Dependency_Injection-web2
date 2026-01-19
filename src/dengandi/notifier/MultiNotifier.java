package dengandi.notifier;

import java.util.List; // Wajib ada

public class MultiNotifier implements Notifier {
    private List<Notifier> notifiers;

    public MultiNotifier(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    @Override
    public void sendNotification(String message) {
        for (Notifier n : notifiers) {
            n.sendNotification(message);
        }
    }
}