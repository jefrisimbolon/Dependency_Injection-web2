package dengandi.notifier;

public class UserService {
    private Notifier notifier;

    public UserService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void registerUser(String name) {
        System.out.println("User " + name + " registered.");
        notifier.sendNotification("Welcome " + name);
    }
}