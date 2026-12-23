import java.util.List;
import java.util.Set;

public final class Main {
    private Main() {
    }

    public static void main(String[] arguments) {
        List<User> users = createUsers();
        NotificationService service = new NotificationService();
        NotificationChannel email = new EmailChannel();
        NotificationChannel sms = new SmsChannel();
        NotificationChannel push = new PushChannel();
        List<NotificationChannel> scheduleChannels = List.of(email, sms);
        List<NotificationChannel> reminderChannels = List.of(email, sms, push);

        int classroom = 304;
        String assignment = "Лабораторная № 5";
        String deadline = "13 ноября";
        Notification change = new ClassroomChangeNotification(classroom);
        Notification reminder = new DeadlineReminderNotification(assignment, deadline);

        service.broadcast(users, change, scheduleChannels);
        System.out.println();
        service.broadcast(users, reminder, reminderChannels);
    }

    private static List<User> createUsers() {
        int annaId = 1;
        String annaName = "Анна";
        String annaEmail = "anna@example.com";
        Set<String> annaChannels = Set.of(EmailChannel.TYPE, SmsChannel.TYPE);
        User anna = new Subscriber(annaId, annaName, annaEmail, null, null, annaChannels);

        int borisId = 2;
        String borisName = "Борис";
        String borisEmail = "boris@example.com";
        String borisPhone = "+79990000002";
        String borisToken = "user-2";
        Set<String> borisChannels = Set.of(SmsChannel.TYPE, PushChannel.TYPE);
        User boris = new Subscriber(borisId, borisName, borisEmail, borisPhone, borisToken, borisChannels);

        return List.of(anna, boris);
    }
}
