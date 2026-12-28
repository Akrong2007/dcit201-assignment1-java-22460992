// Name: Ebenezer Akrong | Student ID: 22460992 | Question 4
import java.util.Locale;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: invalid recipient for " + getChannel() + ": " + recipient;
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format(Locale.US, "%s to %s: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
