public abstract class ConsoleChannel implements NotificationChannel {
    protected abstract String getContact(User user);

    @Override
    public final void send(User user, String message) throws NotificationDeliveryException {
        String contact = getContact(user);

        if (contact == null || contact.isBlank()) {
            throw new NotificationDeliveryException("не указан адрес доставки");
        }

        System.out.printf("%s | %s | %s | %s%n", user.getName(), getType(), contact, message);
    }
}
