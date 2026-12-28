// Name: Ebenezer Akrong | Student ID: 22460992 | Question 4
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567",
                "This is a short SMS notification."));
        service.add(new SmsNotification("0201234567",
                "This SMS is longer than 160 characters. "
                        + "It demonstrates that the cost increases by 5 pesewas "
                        + "for every 160 characters or part of 160 characters. "
                        + "Additional text is included to ensure this message "
                        + "is longer than the first 160 characters."));
        service.add(new EmailNotification("student@example.com", "Email notice."));
        service.add(new PushNotification("tok_1234567890", "App push notice."));
        service.add(new SmsNotification("1234567890", "This recipient is invalid."));

        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total valid notification cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-29 09:00");
    }
}
