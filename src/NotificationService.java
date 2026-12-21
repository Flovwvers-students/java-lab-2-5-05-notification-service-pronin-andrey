import java.util.List;

public final class NotificationService {
    public void broadcast(List<User> users, Notification notification, List<NotificationChannel> channels) {
        broadcast(users, notification.format(), channels);
    }

    public void broadcast(List<User> users, String message, List<NotificationChannel> channels) {
        for (User user : users) {
            for (NotificationChannel channel : channels) {
                String type = channel.getType();

                if (!user.isNotificationEnabled(type)) {
                    System.out.printf("%s | %s | пропущено%n", user.getName(), type);
                    continue;
                }

                try {
                    channel.send(user, message);
                } catch (NotificationDeliveryException exception) {
                    System.out.printf("%s | %s | ошибка — %s%n", user.getName(), type, exception.getMessage());
                }
            }
        }
    }
}
