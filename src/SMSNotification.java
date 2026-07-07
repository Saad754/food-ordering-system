public class SMSNotification implements NotificationChannel {
    public void sendMessage(String message) {
        System.out.println(message + " (Message received using SMS)");
    }
}
