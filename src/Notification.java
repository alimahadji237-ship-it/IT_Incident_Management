import java.util.Date;

public class Notification {

    private String message;
    private Date date;

    public Notification(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }

        this.message = message;
        this.date = new Date();
    }

    public void send() {
        System.out.println("Notification: " + message);
        System.out.println("Date: " + date);
    }

    public String getMessage() {
        return message;
    }

    public Date getDate() {
        return date;
    }
}