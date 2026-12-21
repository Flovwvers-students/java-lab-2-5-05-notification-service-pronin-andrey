import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public final class NotificationTests {
    private static final int FIRST_ID = 1;
    private static final int SECOND_ID = 2;
    private static final String FIRST_NAME = "Анна";
    private static final String SECOND_NAME = "Борис";
    private static final String MESSAGE = "Тест";
    private static final String TOKEN = "device";
    private static final List<NotificationChannel> CHANNELS = List.of(
            new EmailChannel(), new SmsChannel(), new PushChannel());

    private NotificationTests() {
    }

    public static void main(String[] arguments) {
        testMissingContacts();
        testBroadcast();
        System.out.println("Проверки пройдены");
    }

    private static void testMissingContacts() {
        List<String> missingContacts = Arrays.asList(null, "", "   ");
        Set<String> enabled = Set.of(EmailChannel.TYPE, SmsChannel.TYPE, PushChannel.TYPE);

        for (String contact : missingContacts) {
            User user = new Subscriber(FIRST_ID, FIRST_NAME, contact, contact, contact, enabled);

            for (NotificationChannel channel : CHANNELS) {
                expectDeliveryError(channel, user);
            }
        }
    }

    private static void expectDeliveryError(NotificationChannel channel, User user) {
        try {
            channel.send(user, MESSAGE);
            throw new AssertionError("Принят пустой контакт для " + channel.getType());
        } catch (NotificationDeliveryException exception) {
            if (exception.getMessage().isBlank()) {
                throw new AssertionError("Нет описания ошибки", exception);
            }
        }
    }

    private static void testBroadcast() {
        Set<String> firstChannels = Set.of(SmsChannel.TYPE, PushChannel.TYPE);
        Set<String> secondChannels = Set.of(EmailChannel.TYPE);
        String email = "boris@example.com";
        User first = new Subscriber(FIRST_ID, FIRST_NAME, null, null, TOKEN, firstChannels);
        User second = new Subscriber(SECOND_ID, SECOND_NAME, email, null, null, secondChannels);
        List<User> users = List.of(first, second);
        CountingNotification notification = new CountingNotification();
        int expectedCalls = 1;
        List<String> expected = List.of(
                "Анна | email | пропущено",
                "Анна | sms | ошибка — не указан адрес доставки",
                "Анна | push | device | Проверка — Тест",
                "Борис | email | boris@example.com | Проверка — Тест",
                "Борис | sms | пропущено",
                "Борис | push | пропущено");
        List<String> actual = captureBroadcast(users, notification);

        if (!expected.equals(actual)) {
            throw new AssertionError("Неожиданная последовательность рассылки " + actual);
        }

        if (notification.getCallCount() != expectedCalls) {
            throw new AssertionError("Вызовов formatBody() за рассылку " + notification.getCallCount());
        }
    }

    private static List<String> captureBroadcast(List<User> users, Notification notification) {
        NotificationService service = new NotificationService();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try (PrintStream capture = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            service.broadcast(users, notification, CHANNELS);
        } finally {
            System.setOut(original);
        }

        return output.toString(StandardCharsets.UTF_8).lines().toList();
    }
}
