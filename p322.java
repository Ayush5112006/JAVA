import java.util.*;

@FunctionalInterface
interface Notifier {
    void send(String message);

    private static String formatMessage(String message) {
        return "[Event] " + message;
    }

    default void log(String message) {
        System.out.println("Logging: " + formatMessage(message));
    }

    static void systemCheck() {
        System.out.println("Notification system is operational");
    }
}

interface UrgentNotification {}

class EmailNotifier implements Notifier {
    public void send(String message) {
        log(message);
        System.out.println("Email sent: " + message);
    }
}

class SMSNotifier implements Notifier, UrgentNotification {
    public void send(String message) {
        log(message);
        System.out.println("SMS sent: " + message);
    }
}

class PushNotifier implements Notifier {
    public void send(String message) {
        log(message);
        System.out.println("Push Notification sent: " + message);
    }
}

public class p322 {
    public static void main(String[] args) {
        List<Notifier> notifiers = new ArrayList<>();
        notifiers.add(new EmailNotifier());
        notifiers.add(new SMSNotifier());
        notifiers.add(new PushNotifier());

        String message = "Meeting starts in 30 minutes";

        for (Notifier n : notifiers) {
            n.send(message);
            if (n instanceof UrgentNotification) {
                System.out.println("Urgent notification triggered!");
            }
        }

        Notifier.systemCheck();

        // Lambda example
        Notifier slackNotifier = msg -> System.out.println("Slack sent: " + msg);
        slackNotifier.send(message);

        System.out.println("24DCS139 Ayush Thummar");
    }
}
