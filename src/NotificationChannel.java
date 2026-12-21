public interface NotificationChannel {
    String getType();

    void send(User user, String message) throws NotificationDeliveryException;
}
